package com.zkcarl.zhitang

import android.app.Notification
import android.app.NotificationManager
import android.app.Service
import android.content.Context

/**
 * Phone-only decoration of the leftover foreground-service notification.
 *
 * `src/main` cannot name the HyperOS helper: the watch build has no such class.
 * The phone registers the implementation from `Specific.registerBridges()`;
 * the watch registers nothing and callers keep the notification they already built.
 *
 * The holder is a class with a companion, not an `object`, so this seam does not
 * push the object-singleton ratchet.
 */
interface ForegroundNoticeHide {
    fun decorate(context: Context?, notification: Notification?): Notification?

    fun publish(
        context: Context?,
        service: Service?,
        manager: NotificationManager?,
        id: Int,
        notification: Notification?,
    )
}

class ForegroundNotices private constructor() {
    companion object {
        @Volatile
        private var hide: ForegroundNoticeHide? = null

        @JvmStatic
        fun register(hide: ForegroundNoticeHide) {
            this.hide = hide
        }

        @JvmStatic
        fun isRegistered(): Boolean = hide != null

        @JvmStatic
        fun get(): ForegroundNoticeHide? = hide
    }
}
