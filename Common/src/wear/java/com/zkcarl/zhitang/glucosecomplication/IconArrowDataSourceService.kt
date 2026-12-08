/*      This file is part of Zhitang (知糖), a proprietary Android CGM application.   */
/*      Copyright (c) zkcarl. All rights reserved.                                   */
/*                                                                                   */
package com.zkcarl.zhitang.glucosecomplication


import android.content.ComponentName
import android.graphics.drawable.Icon
import androidx.wear.watchface.complications.data.ComplicationData
import androidx.wear.watchface.complications.data.ComplicationType
import androidx.wear.watchface.complications.data.ComplicationType.*
import androidx.wear.watchface.complications.data.MonochromaticImage
import androidx.wear.watchface.complications.data.MonochromaticImageComplicationData
import androidx.wear.watchface.complications.data.PlainComplicationText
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

class IconArrowDataSourceService: SuspendingComplicationDataSourceService()  {
    /**
     * Arrow plus the reading's time, drawn by ComplicationRenderer so the angle
     * and colour match the app rather than the legacy geometry.
     */
    private fun arrowTimeBitmap(rate: Float, timeMillis: Long): android.graphics.Bitmap =
        // Drawn as a mask: the watch face tints an ICON, so a range colour here
        // came out off-tone beside every other complication on the face.
        ComplicationRenderer.arrowWithTimeBitmap(
            ICON_PX, rate, timeMillis, ComplicationRenderer.ICON_TINT,
        )

    private val ICON_PX = 256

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
      val glucose=CurrentDisplaySource.resolveCurrent(Notify.glucosetimeout)
      val time:Long
      val rate:Float
      if(glucose==null) {
          rate=1.0f
          time= System.currentTimeMillis();

          }
      else  {
                time=glucose.timeMillis
                rate= glucose.rate
                }
      return MonochromaticImageComplicationData.Builder(
//          MonochromaticImage.Builder( Icon.createWithBitmap(getview(type).getArrowBitmap(rate))).build(),
          MonochromaticImage.Builder( Icon.createWithBitmap(arrowTimeBitmap(rate, time))).build(),

            contentDescription = PlainComplicationText.Builder(text = "Glucose Arrow").build() )
            .setTapAction(GlucoseComplicationData.tapAction())
            .build()
    }

    override suspend fun onComplicationRequest(request: ComplicationRequest): ComplicationData? {
        Log.d(LOG_ID, "onComplicationRequest() id: ${request.complicationInstanceId}")
        val type=        request.complicationType
    if(type== MONOCHROMATIC_IMAGE) {
            val glucose = CurrentDisplaySource.resolveCurrent(Notify.glucosetimeout)
            val now = System.currentTimeMillis()
            val bitmap= if(glucose==null ||(now-glucose.timeMillis)>=com.zkcarl.zhitang.Notify.glucosetimeout){
                 Log.i(LOG_ID,"MonochromaticImage novalue")
                 getview(type).getnovalue()
                 } else {
                     Log.i(LOG_ID,"MonochromaticImage rate: ${glucose.rate}")
//                    getview(type).getArrowBitmap(glucose.rate)
                      arrowTimeBitmap(glucose.rate, glucose.timeMillis);
                     }
             val image=Icon.createWithBitmap(bitmap)
             val complicationPendingIntent = GlucoseComplicationData.tapAction()
            return MonochromaticImageComplicationData.Builder(
                    MonochromaticImage.Builder(image).build(), contentDescription = PlainComplicationText.Builder("Glucose Arrow").build()).setTapAction(complicationPendingIntent).build()
            } 
    else {
                Log.w(LOG_ID, "Unexpected complication type ${request.complicationType}")
                return null
           }
    }

    companion object {
        private const val LOG_ID = "IconArrowDataSourceService"
   private val complicationDataSourceUpdateRequester = ComplicationDataSourceUpdateRequester.create( context=com.zkcarl.zhitang.Applic.app, complicationDataSourceComponent = ComponentName(com.zkcarl.zhitang.Applic.app, IconArrowDataSourceService::class.java))

        public fun update() {
            complicationDataSourceUpdateRequester.requestUpdateAll()
        }
    }
}
