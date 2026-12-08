/*      This file is part of Zhitang (知糖), a proprietary Android CGM application.   */
/*      Copyright (c) zkcarl. All rights reserved.                                   */
/*                                                                                   */
package com.zkcarl.zhitang.glucosecomplication


import android.content.ComponentName
import android.graphics.drawable.Icon
import androidx.wear.watchface.complications.data.ComplicationData
import androidx.wear.watchface.complications.data.ComplicationText
import androidx.wear.watchface.complications.data.ComplicationType
import androidx.wear.watchface.complications.data.ComplicationType.*
import androidx.wear.watchface.complications.data.MonochromaticImage
import androidx.wear.watchface.complications.data.MonochromaticImageComplicationData
import androidx.wear.watchface.complications.data.PhotoImageComplicationData
import androidx.wear.watchface.complications.data.SmallImage
import androidx.wear.watchface.complications.data.PlainComplicationText
import androidx.wear.watchface.complications.data.ShortTextComplicationData
import androidx.wear.watchface.complications.data.SmallImageComplicationData
import androidx.wear.watchface.complications.data.SmallImageType
import androidx.wear.watchface.complications.datasource.ComplicationDataSourceUpdateRequester
import androidx.wear.watchface.complications.datasource.ComplicationRequest
import androidx.wear.watchface.complications.datasource.SuspendingComplicationDataSourceService
import com.zkcarl.zhitang.Applic
import com.zkcarl.zhitang.CurrentDisplaySource
import com.zkcarl.zhitang.Log
import com.zkcarl.zhitang.MainActivity
import com.zkcarl.zhitang.Notify
import com.zkcarl.zhitang.R
import java.lang.Math.min

class IconValueDataSourceService: SuspendingComplicationDataSourceService()  {
    /** The number, drawn with the app's palette rather than the legacy colours. */
    private fun valueBitmap(text: String, timeMillis: Long): android.graphics.Bitmap {
        val isMmol = ComplicationRenderer.isMmol()
        val value = GlucoseComplicationData.currentReading()?.value ?: Float.NaN
        // ICON slots are tinted by the face, so the mask is drawn white; the
        // SHORT_TEXT and RANGED_VALUE forms carry the value as text instead.
        return ComplicationRenderer.valueBitmap(
            256, text, value, isMmol, ComplicationRenderer.ICON_TINT,
        )
    }

private var glview: WearComplicationValue? =null

    override fun onComplicationActivated( complicationInstanceId: Int, type: ComplicationType) {
        Log.d(LOG_ID, "onComplicationActivated(): $complicationInstanceId")
    }
    override fun onComplicationDeactivated(complicationInstanceId: Int) {
        Log.d(LOG_ID, "onComplicationDeactivated(): $complicationInstanceId")
    }
fun getview(type: ComplicationType):WearComplicationValue {
     if(glview==null) {
        val width:Int = 150
        val height:Int = 150
         glview= WearComplicationValue(width,height)
         }
      return glview as WearComplicationValue;
      }
    override fun getPreviewData(type: ComplicationType): ComplicationData {
        val reading = GlucoseComplicationData.previewReading()
        val tapAction = GlucoseComplicationData.tapAction()
        val now = System.currentTimeMillis()
        return when (type) {
            MONOCHROMATIC_IMAGE -> {
                MonochromaticImageComplicationData.Builder(
                    MonochromaticImage.Builder(
                        Icon.createWithBitmap(
                            valueBitmap(reading.text, reading.timeMillis),
                        ),
                    ).build(),
                    contentDescription = PlainComplicationText.Builder(text = "Glucose Value").build(),
                )
                    .setTapAction(tapAction)
                    .build()
            }
            SHORT_TEXT -> GlucoseComplicationData.shortValueData(
                reading,
                "Glucose Value",
                tapAction,
            )
            RANGED_VALUE -> GlucoseComplicationData.rangedValueData(
                reading,
                "Glucose Value",
                tapAction,
            )
            else -> GlucoseComplicationData.shortValueData(null, "Glucose Value", tapAction)
        }
    }

    override suspend fun onComplicationRequest(request: ComplicationRequest): ComplicationData? {
        Log.d(LOG_ID, "onComplicationRequest() id: ${request.complicationInstanceId}")
        val type=        request.complicationType
        val glucose = GlucoseComplicationData.currentReading()
    if(type== MONOCHROMATIC_IMAGE) {
            val now = System.currentTimeMillis()
            val bitmap= if(glucose==null ||(now-glucose.timeMillis)>=com.zkcarl.zhitang.Notify.glucosetimeout){
                  Log.i(LOG_ID,"MonochromaticImage novalue")
                 getview(type).getnovalue()
                 } else {
                     Log.i(LOG_ID,"MonochromaticImage ${glucose.text}")
                    valueBitmap(glucose.text, glucose.timeMillis)
                     }
             val image=Icon.createWithBitmap(bitmap)
             val complicationPendingIntent = GlucoseComplicationData.tapAction()
            return MonochromaticImageComplicationData.Builder(
                    MonochromaticImage.Builder(image).build(), contentDescription = PlainComplicationText.Builder("Glucose Value").build()).setTapAction(complicationPendingIntent).build()
            } 
    else if (type == SHORT_TEXT) {
            return GlucoseComplicationData.shortValueData(
                glucose,
                "Glucose Value",
                GlucoseComplicationData.tapAction(),
            )
            }
    else if (type == RANGED_VALUE) {
            return GlucoseComplicationData.rangedValueData(
                glucose,
                "Glucose Value",
                GlucoseComplicationData.tapAction(),
            )
            }
    else {
                Log.w(LOG_ID, "Unexpected complication type ${request.complicationType}")
                return null
           }
    }

    companion object {
        private const val LOG_ID = "IconValueDataSourceService"
   private val complicationDataSourceUpdateRequester = ComplicationDataSourceUpdateRequester.create( context=com.zkcarl.zhitang.Applic.app, complicationDataSourceComponent = ComponentName(com.zkcarl.zhitang.Applic.app, IconValueDataSourceService::class.java))

        public fun update() {
            complicationDataSourceUpdateRequester.requestUpdateAll()
        }
    }
}
