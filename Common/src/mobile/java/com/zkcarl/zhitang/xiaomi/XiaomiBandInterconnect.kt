package com.zkcarl.zhitang.xiaomi

import android.content.Context
import com.xiaomi.xms.wearable.Wearable
import com.xiaomi.xms.wearable.auth.AuthApi
import com.xiaomi.xms.wearable.auth.Permission
import com.xiaomi.xms.wearable.message.MessageApi
import com.xiaomi.xms.wearable.node.Node
import com.xiaomi.xms.wearable.node.NodeApi
import com.zkcarl.zhitang.Log
import java.nio.charset.StandardCharsets
import java.util.concurrent.atomic.AtomicBoolean

/**
 * Thin wrapper around Xiaomi `xms-wearable-lib` MessageApi.
 *
 * Flow (same as community Vela companions): connectedNodes → DEVICE_MANAGER auth →
 * optional launchWearApp → sendMessage(UTF-8 JSON bytes).
 *
 * Package name + signing cert of the phone APK must match the band RPK or the
 * SDK fails with fingerprint / signature verify errors.
 */
object XiaomiBandInterconnect {
    private const val LOG_ID = "XiaomiBandIC"

    @Volatile private var appContext: Context? = null
    @Volatile private var nodeApi: NodeApi? = null
    @Volatile private var authApi: AuthApi? = null
    @Volatile private var messageApi: MessageApi? = null
    @Volatile private var currentNode: Node? = null
    @Volatile private var sdkReady: Boolean = false

    private val connecting = AtomicBoolean(false)
    private val authRequested = AtomicBoolean(false)

    fun init(context: Context) {
        val app = context.applicationContext
        appContext = app
        if (sdkReady) return
        try {
            nodeApi = Wearable.getNodeApi(app)
            authApi = Wearable.getAuthApi(app)
            messageApi = Wearable.getMessageApi(app)
            sdkReady = true
            Log.i(LOG_ID, "xms-wearable init ok")
        } catch (th: Throwable) {
            if (th is VirtualMachineError) throw th
            sdkReady = false
            Log.stack(LOG_ID, "xms-wearable init failed", th)
        }
    }

    fun isReady(): Boolean = sdkReady && messageApi != null

    /**
     * Discover a Mi Fitness–connected node, request auth if needed, then send.
     * @param launchApp when true, try to bring the band RPK to the foreground.
     */
    fun sendJson(frame: String, launchApp: Boolean = false) {
        if (!sdkReady) {
            appContext?.let { init(it) }
        }
        val nodeApi = nodeApi
        val messageApi = messageApi
        if (nodeApi == null || messageApi == null) {
            Log.i(LOG_ID, "send skipped: sdk not ready")
            return
        }
        val existing = currentNode
        if (existing != null) {
            maybeAuthAndSend(existing, frame, launchApp)
            return
        }
        if (!connecting.compareAndSet(false, true)) {
            // Another discover in flight; drop this frame (next reading retries).
            return
        }
        try {
            nodeApi.connectedNodes
                .addOnSuccessListener { nodes ->
                    connecting.set(false)
                    if (nodes.isNullOrEmpty()) {
                        currentNode = null
                        Log.i(LOG_ID, "no connected Xiaomi wear node (is Mi Fitness paired?)")
                        return@addOnSuccessListener
                    }
                    val node = nodes[0]
                    currentNode = node
                    Log.i(LOG_ID, "node ${node.name} / ${node.id}")
                    maybeAuthAndSend(node, frame, launchApp)
                }
                .addOnFailureListener { e ->
                    connecting.set(false)
                    Log.stack(LOG_ID, "connectedNodes failed", e)
                }
        } catch (th: Throwable) {
            connecting.set(false)
            if (th is VirtualMachineError) throw th
            Log.stack(LOG_ID, "connectedNodes threw", th)
        }
    }

    private fun maybeAuthAndSend(node: Node, frame: String, launchApp: Boolean) {
        val authApi = authApi
        if (authApi == null) {
            doSend(node, frame, launchApp)
            return
        }
        try {
            authApi.checkPermission(node.id, Permission.DEVICE_MANAGER)
                .addOnSuccessListener { granted ->
                    if (granted == true) {
                        doSend(node, frame, launchApp)
                    } else if (authRequested.compareAndSet(false, true)) {
                        Log.i(LOG_ID, "requesting DEVICE_MANAGER via Mi Fitness")
                        authApi.requestPermission(node.id, Permission.DEVICE_MANAGER)
                            .addOnSuccessListener {
                                doSend(node, frame, launchApp)
                            }
                            .addOnFailureListener { e ->
                                Log.stack(LOG_ID, "requestPermission failed", e)
                                // Still try send — some firmware allows after partial auth.
                                doSend(node, frame, launchApp)
                            }
                    } else {
                        doSend(node, frame, launchApp)
                    }
                }
                .addOnFailureListener { e ->
                    Log.stack(LOG_ID, "checkPermission failed", e)
                    doSend(node, frame, launchApp)
                }
        } catch (th: Throwable) {
            if (th is VirtualMachineError) throw th
            Log.stack(LOG_ID, "auth threw", th)
            doSend(node, frame, launchApp)
        }
    }

    private fun doSend(node: Node, frame: String, launchApp: Boolean) {
        val nodeApi = nodeApi
        val messageApi = messageApi ?: return
        if (launchApp && nodeApi != null) {
            try {
                nodeApi.launchWearApp(node.id, XiaomiBandProtocol.WEAR_ENTRY_ROUTE)
                    .addOnFailureListener { e ->
                        Log.i(LOG_ID, "launchWearApp: ${e.message}")
                    }
            } catch (th: Throwable) {
                if (th is VirtualMachineError) throw th
                Log.stack(LOG_ID, "launchWearApp threw", th)
            }
        }
        val bytes = frame.toByteArray(StandardCharsets.UTF_8)
        try {
            messageApi.sendMessage(node.id, bytes)
                .addOnSuccessListener {
                    Log.i(LOG_ID, "send ok ${bytes.size}B")
                }
                .addOnFailureListener { e ->
                    val msg = e.message.orEmpty()
                    if (msg.contains("fingerprint", ignoreCase = true) ||
                        msg.contains("Signature", ignoreCase = true)
                    ) {
                        Log.e(
                            LOG_ID,
                            "signature mismatch: APK and band RPK must share package " +
                                "com.zkcarl.zhitang AND the same signing cert. " +
                                "Re-sign/rebuild RPK from everyone.keystore (see vela-band9pro README)."
                        )
                    }
                    Log.stack(LOG_ID, "sendMessage failed", e)
                    // Drop cached node so the next push re-discovers.
                    if (msg.contains("node", ignoreCase = true)) {
                        currentNode = null
                    }
                }
        } catch (th: Throwable) {
            if (th is VirtualMachineError) throw th
            Log.stack(LOG_ID, "sendMessage threw", th)
        }
    }

    fun release() {
        currentNode = null
        authRequested.set(false)
        connecting.set(false)
    }
}
