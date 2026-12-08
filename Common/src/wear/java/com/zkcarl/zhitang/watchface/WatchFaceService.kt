/*      This file is part of Zhitang (知糖), a proprietary Android CGM application.   */
/*      Copyright (c) zkcarl. All rights reserved.                                   */
/*                                                                                   */
package com.zkcarl.zhitang.watchface

import com.zkcarl.zhitang.Log
import android.view.SurfaceHolder
import androidx.annotation.UiThread
//import androidx.annotation.Keep
import androidx.wear.watchface.*
import androidx.wear.watchface.WatchFaceService
import androidx.wear.watchface.style.CurrentUserStyleRepository
import androidx.wear.watchface.style.UserStyleSchema
import com.zkcarl.zhitang.Applic
import com.zkcarl.zhitang.MainActivity
import com.zkcarl.zhitang.watchface.utils.createComplicationSlotManager
import com.zkcarl.zhitang.watchface.utils.createUserStyleSchema

/**
 * Handles much of the boilerplate needed to implement a watch face (minus rendering code; see
 * [WatchRenderer]) including the complications and settings (styles user can change on
 * the watch face).
 */
//class ZhitangWatchFaceService : WatchFaceService() {
//@Keep
class WatchFaceService : WatchFaceService() {

    // Used by Watch Face APIs to construct user setting options and repository.
    override fun createUserStyleSchema(): UserStyleSchema = createUserStyleSchema(context = applicationContext)

    // Creates all complication user settings and adds them to the existing user settings
    // repository.
    override fun createComplicationSlotsManager(
        currentUserStyleRepository: CurrentUserStyleRepository
    ): ComplicationSlotsManager = createComplicationSlotManager(
        context = applicationContext,
        currentUserStyleRepository = currentUserStyleRepository
    )

class Mytaplistener: WatchFace.TapListener {
        val xtapmax:Int;val ytapmin:Int;val ytapmax:Int;
    init {
//        xtapmin=(MainActivity.screenwidth*.35).toInt()
//        xtapmax=(MainActivity.screenwidth*.65).toInt()
        xtapmax=(MainActivity.screenwidth*.30).toInt()
        ytapmin=(MainActivity.screenheight*.48).toInt()
        ytapmax=(MainActivity.screenheight*.70).toInt()
        Log.i(LOG_ID,"init xtapmax=$xtapmax ytapmin=$ytapmin ytapmax=$ytapmax ")
        }
	@UiThread
	override fun onTapEvent(
        tapType: Int,
        tapEvent: TapEvent,
        complicationSlot: ComplicationSlot?
	) {
	if(com.zkcarl.zhitang.Natives.turnoffalarm()) com.zkcarl.zhitang.Notify.stopalarm();
	Log.d(LOG_ID,"Tap ${tapEvent.xPos} ${tapEvent.yPos}")
    if(tapEvent.xPos <xtapmax &&tapEvent.yPos>=ytapmin&&tapEvent.yPos<ytapmax) {
        Applic.RunOnUiThread { Applic.startMain() }
    }

	}

}

    override suspend fun createWatchFace(
        surfaceHolder: SurfaceHolder,
        watchState: WatchState,
        complicationSlotsManager: ComplicationSlotsManager,
        currentUserStyleRepository: CurrentUserStyleRepository
    ): WatchFace {
        Log.d(LOG_ID, "createWatchFace()")

        // Creates class that renders the watch face.
        val renderer = WatchRenderer(
            context = applicationContext,
            surfaceHolder = surfaceHolder,
            watchState = watchState,
            complicationSlotsManager = complicationSlotsManager,
            currentUserStyleRepository = currentUserStyleRepository,
            canvasType = CanvasType.HARDWARE
        )
        // Creates the watch face.
        return WatchFace(
            watchFaceType = WatchFaceType.DIGITAL,
            renderer = renderer
        ).setTapListener(Mytaplistener())
    }

    companion object {
        const val LOG_ID = "WatchFaceService"
    }
}
