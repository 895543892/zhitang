package com.zkcarl.zhitang.hyperos

import android.app.Notification
import android.app.NotificationManager
import android.app.Service
import android.content.Context
import android.graphics.drawable.Icon
import android.os.Bundle
import com.zkcarl.zhitang.Applic
import com.zkcarl.zhitang.ForegroundNoticeHide
import com.zkcarl.zhitang.Log
import com.zkcarl.zhitang.Natives
import com.zkcarl.zhitang.shizuku.ShizukuAccess
import kotlinx.coroutines.runBlocking
import org.json.JSONObject
import java.util.concurrent.Executors

/**
 * When the user turns off 常驻通知, Android still requires a foreground-service
 * notification. On HyperOS that leftover "正在后台保持传感器连接" row can be
 * removed from the shade with Focus `isShowNotification=false` +
 * `dismissIsland=true`, gated by the same Shizuku XMSF bypass as island hide-shade.
 */
object HyperOsForegroundHide : ForegroundNoticeHide {
    private const val LOG_ID = "HyperOsFgsHide"
    private const val PIC = HyperOsIslandPayload.PIC_GLUCOSE
    private val hideExecutor = Executors.newSingleThreadExecutor { r ->
        Thread(r, "ZhitangFgsHide").apply { isDaemon = true }
    }

    @JvmStatic
    fun shouldHide(): Boolean {
        return try {
            !Natives.getshowalways() &&
                HyperOsIslandCapability.isXiaomiDevice() &&
                !HyperOsIslandSettings.isEnabled()
        } catch (_: Throwable) {
            false
        }
    }

    override fun decorate(context: Context?, notification: Notification?): Notification? {
        if (notification == null || context == null || !shouldHide()) return notification
        return try {
            val builder = Notification.Builder.recoverBuilder(context, notification)
            builder.addExtras(hideExtras(context))
            builder.build().also { it.flags = notification.flags }
        } catch (t: Throwable) {
            Log.w(LOG_ID, "decorate failed: ${t.message}")
            notification
        }
    }

    override fun publish(
        context: Context?,
        service: Service?,
        manager: NotificationManager?,
        id: Int,
        notification: Notification?,
    ) {
        if (notification == null) return
        val app = context ?: Applic.app ?: return
        val posted = decorate(app, notification) ?: notification
        postNow(service, manager, id, posted)
        if (!shouldHide() || !ShizukuAccess.isReady()) return
        hideExecutor.execute {
            try {
                runBlocking {
                    HyperOsIslandCnBypass.withBypass(app) {
                        postNow(service, manager, id, posted)
                    }
                }
            } catch (t: Throwable) {
                Log.w(LOG_ID, "hide republish failed: ${t.message}")
            }
        }
    }

    private fun postNow(
        service: Service?,
        manager: NotificationManager?,
        id: Int,
        notification: Notification,
    ) {
        if (service != null) {
            service.startForeground(id, notification)
        } else {
            manager?.notify(id, notification)
        }
    }

    private fun hideExtras(context: Context): Bundle {
        val pic = JSONObject().put("type", 1).put("pic", PIC)
        val island = JSONObject()
            .put("islandProperty", 1)
            .put("dismissIsland", false)
            .put("smallIslandArea", JSONObject().put("picInfo", pic))
            .put(
                "bigIslandArea",
                JSONObject().put(
                    "imageTextInfoLeft",
                    JSONObject()
                        .put("type", 1)
                        .put("picInfo", pic)
                        .put("textInfo", JSONObject().put("title", " ").put("content", " ")),
                ),
            )
        val param = JSONObject()
            .put("protocol", 1)
            .put("business", "zhitang_fgs_hide")
            .put("enableFloat", false)
            .put("updatable", true)
            .put("isShowNotification", false)
            .put("timeout", 720)
            .put("param_island", island)
        val pics = Bundle().apply {
            putParcelable(PIC, Icon.createWithResource(context, com.zkcarl.zhitang.R.drawable.hyperos_island_icon))
        }
        return Bundle().apply {
            putString(HyperOsIslandPayload.FOCUS_PARAM, JSONObject().put("param_v2", param).toString())
            putBundle(HyperOsIslandPayload.FOCUS_PICS, pics)
        }
    }
}
