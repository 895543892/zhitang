/*      This file is part of Zhitang (知糖), a proprietary Android CGM application.   */
/*      Copyright (c) zkcarl. All rights reserved.                                   */
/*                                                                                   */
package com.zkcarl.zhitang.glucosecomplication


import android.content.ComponentName
import android.graphics.drawable.Icon
import androidx.wear.watchface.complications.data.ComplicationData
import androidx.wear.watchface.complications.data.ComplicationType
import androidx.wear.watchface.complications.data.MonochromaticImage
import androidx.wear.watchface.complications.data.MonochromaticImageComplicationData
import androidx.wear.watchface.complications.data.SmallImage
import androidx.wear.watchface.complications.data.PlainComplicationText
import androidx.wear.watchface.complications.data.ShortTextComplicationData
import androidx.wear.watchface.complications.data.SmallImageComplicationData
import androidx.wear.watchface.complications.data.SmallImageType
import androidx.wear.watchface.complications.datasource.ComplicationDataSourceUpdateRequester
import androidx.wear.watchface.complications.datasource.ComplicationRequest
import androidx.wear.watchface.complications.datasource.SuspendingComplicationDataSourceService
import com.zkcarl.zhitang.CurrentDisplaySource
import com.zkcarl.zhitang.Log
import com.zkcarl.zhitang.Notify

class ArrowDataSourceService: SuspendingComplicationDataSourceService()  {
    // Rendered through ComplicationRenderer, so the angle is the app's own
    // TrendArrowAngle rather than the legacy geometry that pointed elsewhere.
    /**
     * A white-on-transparent arrow for the watch face to tint.
     *
     * This slot used to be a PHOTO SmallImage, which faces render verbatim: the
     * arrow stayed white while every neighbouring complication took the face's
     * own colour, and looked like it belonged to a different app. A
     * MonochromaticImage is tinted by the face, so it matches whatever theme
     * the user has picked.
     */
    private fun arrowIcon(rate: Float): Icon =
        Icon.createWithBitmap(ComplicationRenderer.arrowBitmap(ICON_SIZE, rate, MONOCHROME))

    override fun onComplicationActivated( complicationInstanceId: Int, type: ComplicationType) {
        Log.d(LOG_ID, "onComplicationActivated(): $complicationInstanceId")
    }
    override fun onComplicationDeactivated(complicationInstanceId: Int) {
        Log.d(LOG_ID, "onComplicationDeactivated(): $complicationInstanceId")
    }

    override fun getPreviewData(type: ComplicationType): ComplicationData {
      val rate = CurrentDisplaySource.resolveCurrent(Notify.glucosetimeout)?.rate?:1.0f
        return MonochromaticImageComplicationData.Builder(
            monochromaticImage = MonochromaticImage.Builder(arrowIcon(rate)).build(),
            contentDescription = PlainComplicationText.Builder(text = "Glucose Arrow").build() )
            .setTapAction(GlucoseComplicationData.tapAction())
            .build()
    }


    override suspend fun onComplicationRequest(request: ComplicationRequest): ComplicationData? {
        Log.d(LOG_ID, "onComplicationRequest() id: ${request.complicationInstanceId}")

        val complicationPendingIntent = GlucoseComplicationData.tapAction()
        val rate = GlucoseComplicationData.currentReading()?.rate ?: Float.NaN
        return when (request.complicationType) {
            ComplicationType.MONOCHROMATIC_IMAGE -> {
                MonochromaticImageComplicationData.Builder(
                    MonochromaticImage.Builder(arrowIcon(rate)).build(),
                    contentDescription = PlainComplicationText.Builder("Glucose Arrow").build(),
                ).setTapAction(complicationPendingIntent).build()
                }
            ComplicationType.SMALL_IMAGE-> {
                SmallImageComplicationData.Builder(
                    SmallImage.Builder(arrowIcon(rate), SmallImageType.ICON).build(),
                    contentDescription = PlainComplicationText.Builder("Glucose Arrow").build(),
                ).setTapAction(complicationPendingIntent).build()
            	}
            else -> {
                Log.w(LOG_ID, "Unexpected complication type ${request.complicationType}")
                null
            }
        }
    }


    companion object {
        private const val LOG_ID = "ArrowDataSourceService"
        private const val ICON_SIZE = 256

        /** Tinted by the watch face, so the drawn colour is only a mask. */
        private val MONOCHROME = ComplicationRenderer.ICON_TINT
   val complicationDataSourceUpdateRequester = ComplicationDataSourceUpdateRequester.create( context=com.zkcarl.zhitang.Applic.app, complicationDataSourceComponent = ComponentName(com.zkcarl.zhitang.Applic.app,
       ArrowDataSourceService::class.java
   ))

        public fun update() {
            complicationDataSourceUpdateRequester.requestUpdateAll()
        }
    }
}
