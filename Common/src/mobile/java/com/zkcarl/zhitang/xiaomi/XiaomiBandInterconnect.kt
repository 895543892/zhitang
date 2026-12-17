package com.zkcarl.zhitang.xiaomi

import android.content.Context
import com.xiaomi.xms.wearable.Wearable
import com.xiaomi.xms.wearable.auth.AuthApi
import com.xiaomi.xms.wearable.auth.Permission
import com.xiaomi.xms.wearable.message.MessageApi
import com.xiaomi.xms.wearable.node.Node
import com.xiaomi.xms.wearable.node.NodeApi
import com.xiaomi.xms.wearable.service.OnServiceConnectionListener
import com.xiaomi.xms.wearable.service.ServiceApi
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
    @Volatile private var serviceApi: ServiceApi? = null
    @Volatile private var currentNode: Node? = null
    @Volatile private var sdkReady: Boolean = false

    private val connecting = AtomicBoolean(false)
    private val authRequested = AtomicBoolean(false)
    private val serviceListenerRegistered = AtomicBoolean(false)

    /** Latest frame to send once discover finishes (discover used to drop frames). */
    @Volatile private var pendingDuringDiscover: Pending? = null

    /** Invoked when Mi Fitness bridge reconnects (node cache cleared → flush). */
    @Volatile var onBridgeReady: (() -> Unit)? = null

    private data class Pending(
        val frame: String,
        val launchApp: Boolean,
        val onResult: ((Boolean) -> Unit)?,
    )

    private val serviceListener = object : OnServiceConnectionListener {
        override fun onServiceConnected() {
            Log.i(LOG_ID, "Mi Fitness service connected")
            currentNode = null
            authRequested.set(false)
            onBridgeReady?.invoke()
        }

        override fun onServiceDisconnected() {
            Log.i(LOG_ID, "Mi Fitness service disconnected")
            currentNode = null
            authRequested.set(false)
        }
    }

    fun init(context: Context) {
        val app = context.applicationContext
        appContext = app
        if (sdkReady) {
            ensureServiceListener()
            return
        }
        try {
            nodeApi = Wearable.getNodeApi(app)
            authApi = Wearable.getAuthApi(app)
            messageApi = Wearable.getMessageApi(app)
            serviceApi = Wearable.getServiceApi(app)
            sdkReady = true
            Log.i(LOG_ID, "xms-wearable init ok")
            ensureServiceListener()
        } catch (th: Throwable) {
            if (th is VirtualMachineError) throw th
            sdkReady = false
            Log.stack(LOG_ID, "xms-wearable init failed", th)
        }
    }

    private fun ensureServiceListener() {
        val api = serviceApi ?: return
        if (!serviceListenerRegistered.compareAndSet(false, true)) return
        try {
            api.registerServiceConnectionListener(serviceListener)
            Log.i(LOG_ID, "service connection listener registered")
        } catch (th: Throwable) {
            if (th is VirtualMachineError) throw th
            serviceListenerRegistered.set(false)
            Log.stack(LOG_ID, "registerServiceConnectionListener failed", th)
        }
    }

    fun isReady(): Boolean = sdkReady && messageApi != null

    /** Drop cached node so the next send re-discovers (e.g. after send failure). */
    fun invalidateNode(reason: String) {
        if (currentNode != null) {
            Log.i(LOG_ID, "invalidate node ($reason)")
        }
        currentNode = null
    }

    /**
     * Discover a Mi Fitness–connected node, request auth if needed, then send.
     * @param launchApp when true, try to bring the band RPK to the foreground first.
     * @param onResult true only when sendMessage succeeded.
     */
    fun sendJson(
        frame: String,
        launchApp: Boolean = false,
        onResult: ((Boolean) -> Unit)? = null,
    ) {
        if (!sdkReady) {
            appContext?.let { init(it) }
        }
        val nodeApi = nodeApi
        val messageApi = messageApi
        if (nodeApi == null || messageApi == null) {
            Log.i(LOG_ID, "send skipped: sdk not ready")
            onResult?.invoke(false)
            return
        }
        val existing = currentNode
        if (existing != null) {
            maybeAuthAndSend(existing, frame, launchApp, onResult)
            return
        }
        pendingDuringDiscover = Pending(frame, launchApp, onResult)
        if (!connecting.compareAndSet(false, true)) {
            // Another discover in flight; pendingDuringDiscover keeps the newest frame.
            Log.i(LOG_ID, "discover in flight; queued latest frame")
            return
        }
        try {
            nodeApi.connectedNodes
                .addOnSuccessListener { nodes ->
                    connecting.set(false)
                    val pending = pendingDuringDiscover
                    pendingDuringDiscover = null
                    if (nodes.isNullOrEmpty()) {
                        currentNode = null
                        Log.i(LOG_ID, "no connected Xiaomi wear node (is Mi Fitness paired?)")
                        pending?.onResult?.invoke(false)
                        return@addOnSuccessListener
                    }
                    val node = nodes[0]
                    currentNode = node
                    Log.i(LOG_ID, "node ${node.name} / ${node.id}")
                    if (pending != null) {
                        maybeAuthAndSend(node, pending.frame, pending.launchApp, pending.onResult)
                    }
                }
                .addOnFailureListener { e ->
                    connecting.set(false)
                    val pending = pendingDuringDiscover
                    pendingDuringDiscover = null
                    Log.stack(LOG_ID, "connectedNodes failed", e)
                    pending?.onResult?.invoke(false)
                }
        } catch (th: Throwable) {
            connecting.set(false)
            val pending = pendingDuringDiscover
            pendingDuringDiscover = null
            if (th is VirtualMachineError) throw th
            Log.stack(LOG_ID, "connectedNodes threw", th)
            pending?.onResult?.invoke(false)
        }
    }

    private fun maybeAuthAndSend(
        node: Node,
        frame: String,
        launchApp: Boolean,
        onResult: ((Boolean) -> Unit)?,
    ) {
        val authApi = authApi
        if (authApi == null) {
            doSend(node, frame, launchApp, onResult)
            return
        }
        try {
            authApi.checkPermission(node.id, Permission.DEVICE_MANAGER)
                .addOnSuccessListener { granted ->
                    if (granted == true) {
                        doSend(node, frame, launchApp, onResult)
                    } else if (authRequested.compareAndSet(false, true)) {
                        Log.i(LOG_ID, "requesting DEVICE_MANAGER via Mi Fitness")
                        authApi.requestPermission(node.id, Permission.DEVICE_MANAGER)
                            .addOnSuccessListener {
                                doSend(node, frame, launchApp, onResult)
                            }
                            .addOnFailureListener { e ->
                                Log.stack(LOG_ID, "requestPermission failed", e)
                                // Still try send — some firmware allows after partial auth.
                                doSend(node, frame, launchApp, onResult)
                            }
                    } else {
                        doSend(node, frame, launchApp, onResult)
                    }
                }
                .addOnFailureListener { e ->
                    Log.stack(LOG_ID, "checkPermission failed", e)
                    doSend(node, frame, launchApp, onResult)
                }
        } catch (th: Throwable) {
            if (th is VirtualMachineError) throw th
            Log.stack(LOG_ID, "auth threw", th)
            doSend(node, frame, launchApp, onResult)
        }
    }

    private fun doSend(
        node: Node,
        frame: String,
        launchApp: Boolean,
        onResult: ((Boolean) -> Unit)?,
    ) {
        val nodeApi = nodeApi
        val messageApi = messageApi ?: run {
            onResult?.invoke(false)
            return
        }
        if (launchApp && nodeApi != null) {
            try {
                nodeApi.launchWearApp(node.id, XiaomiBandProtocol.WEAR_ENTRY_ROUTE)
                    .addOnSuccessListener {
                        Log.i(LOG_ID, "launchWearApp ok → send")
                        sendBytes(node, frame, messageApi, onResult)
                    }
                    .addOnFailureListener { e ->
                        // RPK may already be reachable; still attempt send.
                        Log.i(LOG_ID, "launchWearApp failed (${e.message}); send anyway")
                        sendBytes(node, frame, messageApi, onResult)
                    }
                return
            } catch (th: Throwable) {
                if (th is VirtualMachineError) throw th
                Log.stack(LOG_ID, "launchWearApp threw", th)
            }
        }
        sendBytes(node, frame, messageApi, onResult)
    }

    private fun sendBytes(
        node: Node,
        frame: String,
        messageApi: MessageApi,
        onResult: ((Boolean) -> Unit)?,
    ) {
        val bytes = frame.toByteArray(StandardCharsets.UTF_8)
        try {
            messageApi.sendMessage(node.id, bytes)
                .addOnSuccessListener {
                    Log.i(LOG_ID, "send ok ${bytes.size}B")
                    onResult?.invoke(true)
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
                    currentNode = null
                    onResult?.invoke(false)
                }
        } catch (th: Throwable) {
            if (th is VirtualMachineError) throw th
            Log.stack(LOG_ID, "sendMessage threw", th)
            currentNode = null
            onResult?.invoke(false)
        }
    }

    fun release() {
        currentNode = null
        authRequested.set(false)
        connecting.set(false)
        pendingDuringDiscover = null
        onBridgeReady = null
        val api = serviceApi
        if (serviceListenerRegistered.compareAndSet(true, false) && api != null) {
            try {
                api.unregisterServiceConnectionListener(serviceListener)
            } catch (th: Throwable) {
                if (th is VirtualMachineError) throw th
            }
        }
    }
}
