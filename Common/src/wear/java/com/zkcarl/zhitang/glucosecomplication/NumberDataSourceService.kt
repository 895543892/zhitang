/*      This file is part of Zhitang (知糖), a proprietary Android CGM application.   */
/*      Copyright (c) zkcarl. All rights reserved.                                   */
/*                                                                                   */
package com.zkcarl.zhitang.glucosecomplication


import android.content.ComponentName
import android.graphics.drawable.Icon
import androidx.wear.watchface.complications.data.ComplicationData
import androidx.wear.watchface.complications.data.ComplicationType
import androidx.wear.watchface.complications.data.PlainComplicationText
import androidx.wear.watchface.complications.data.SmallImage
import androidx.wear.watchface.complications.data.SmallImageComplicationData
import androidx.wear.watchface.complications.data.SmallImageType
import androidx.wear.watchface.complications.datasource.ComplicationDataSourceUpdateRequester
import androidx.wear.watchface.complications.datasource.ComplicationRequest
import androidx.wear.watchface.complications.datasource.SuspendingComplicationDataSourceService
import com.zkcarl.zhitang.Log

class NumberDataSourceService: SuspendingComplicationDataSourceService()  {
    /**
     * The reading's time as this complication's icon. Its text field carries the
     * value, so the time is what distinguishes it from Glucose value small in
     * whichever form a slot chooses to render.
     */
    private fun timeIcon(reading: GlucoseComplicationData.Reading?): android.graphics.drawable.Icon? {
        val at = reading?.timeMillis?.takeIf { it > 0L } ?: return null
        return android.graphics.drawable.Icon.createWithBitmap(
            ComplicationRenderer.timeBitmap(TIME_ICON_PX, at, ComplicationRenderer.ICON_TINT),
        )
    }

private val glview= WearComplicationValue(100,100)

    override fun onComplicationActivated( complicationInstanceId: Int, type: ComplicationType) {
        Log.d(LOG_ID, "onComplicationActivated(): $complicationInstanceId")
    }
    override fun onComplicationDeactivated(complicationInstanceId: Int) {
        Log.d(LOG_ID, "onComplicationDeactivated(): $complicationInstanceId")
    }

    override fun getPreviewData(type: ComplicationType): ComplicationData {
        val reading = GlucoseComplicationData.previewReading()
        val tapAction = GlucoseComplicationData.tapAction()
        return when (type) {
            ComplicationType.SMALL_IMAGE -> {
                SmallImageComplicationData.Builder(
                    smallImage = SmallImage.Builder(
                        Icon.createWithBitmap(
                            glview.getNumberBitmap(
                                reading.text,
                                reading.timeMillis,
                                reading.index,
                                System.currentTimeMillis(),
                            ),
                        ),
                        SmallImageType.PHOTO,
                    ).build(),
                    contentDescription = PlainComplicationText.Builder(text = "Glucose Value").build(),
                )
                    .setTapAction(tapAction)
                    .build()
            }
            ComplicationType.LONG_TEXT -> GlucoseComplicationData.longTextData(
                reading,
                "Glucose Value",
                tapAction,
            )
            ComplicationType.SHORT_TEXT -> GlucoseComplicationData.shortValueData(
                reading,
                "Glucose Value",
                tapAction,
                timeIcon(reading),
            )
            ComplicationType.RANGED_VALUE -> GlucoseComplicationData.rangedValueData(
                reading,
                "Glucose Value",
                tapAction,
                timeIcon(reading),
            )
            else -> GlucoseComplicationData.shortValueData(null, "Glucose Value", tapAction)
        }
    }

    override suspend fun onComplicationRequest(request: ComplicationRequest): ComplicationData? {
        Log.d(LOG_ID, "onComplicationRequest() id: ${request.complicationInstanceId}")

        val complicationPendingIntent = GlucoseComplicationData.tapAction()
        val glucose = GlucoseComplicationData.currentReading()

        return when (request.complicationType) {
            ComplicationType.SMALL_IMAGE-> {
	      var image=
	      if(glucose==null) {
		 Log.i(LOG_ID,"glucose==null")
		  ComplicationRenderer.noValueBitmap(VALUE_PX)
		 }
	      else {
		    Log.i(LOG_ID,"glucose==${glucose.text}")
		   // Value over its time, through the shared renderer: this is the
		   // form that shows when the reading was taken.
		   ComplicationRenderer.valueWithTimeBitmap(
		       VALUE_PX, glucose.text, glucose.value, glucose.timeMillis,
		       ComplicationRenderer.isMmol(),
		   )
		  }
                SmallImageComplicationData.Builder( SmallImage.Builder( Icon.createWithBitmap(image), SmallImageType.PHOTO).build(), contentDescription = PlainComplicationText.Builder("Glucose Number").build()).setTapAction(complicationPendingIntent).build()
		}
            ComplicationType.LONG_TEXT -> GlucoseComplicationData.longTextData(
                glucose,
                "Glucose Number",
                complicationPendingIntent,
            )
            ComplicationType.SHORT_TEXT -> GlucoseComplicationData.shortValueData(
                glucose,
                "Glucose Number",
                complicationPendingIntent,
                timeIcon(glucose),
            )
            ComplicationType.RANGED_VALUE -> GlucoseComplicationData.rangedValueData(
                glucose,
                "Glucose Number",
                complicationPendingIntent,
            )

            else -> {
                Log.w(LOG_ID, "Unexpected complication type ${request.complicationType}")
                null
            }
        }
    }


    companion object {
        private const val LOG_ID = "NumberDataSourceService"
        private const val VALUE_PX = 320
        private const val TIME_ICON_PX = 192
   private val complicationDataSourceUpdateRequester = ComplicationDataSourceUpdateRequester.create( context=com.zkcarl.zhitang.Applic.app, complicationDataSourceComponent = ComponentName(com.zkcarl.zhitang.Applic.app,
       NumberDataSourceService::class.java
   ))

        public fun update() {
            complicationDataSourceUpdateRequester.requestUpdateAll()
        }
    }
}
