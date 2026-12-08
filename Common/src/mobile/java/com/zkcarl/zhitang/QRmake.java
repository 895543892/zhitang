/*      This file is part of Zhitang (知糖), a proprietary Android CGM application.   */
/*      Copyright (c) zkcarl. All rights reserved.                                   */
/*                                                                                   */
package com.zkcarl.zhitang;

import static android.view.ViewGroup.LayoutParams.MATCH_PARENT;
import static android.view.ViewGroup.LayoutParams.WRAP_CONTENT;
import static com.zkcarl.zhitang.help.help;
import static com.zkcarl.zhitang.settings.Settings.removeContentView;
import static com.zkcarl.zhitang.util.getbutton;

import android.graphics.Bitmap;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;

import com.google.zxing.BarcodeFormat;
import com.google.zxing.MultiFormatWriter;
import com.google.zxing.WriterException;
import com.google.zxing.common.BitMatrix;
import com.journeyapps.barcodescanner.BarcodeEncoder;

import com.zkcarl.zhitang.GlucoseCurve;
import com.zkcarl.zhitang.Layout;
import com.zkcarl.zhitang.MainActivity;
import com.zkcarl.zhitang.R;

/*
import androidx.compose.ui.graphics.ImageBitmap
import androidx.compose.ui.graphics.asImageBitmap
*/
public class QRmake {
static private final String LOG_ID="QRmake";
private  static Bitmap bitmap(String myStringToEncode,int width,int height) throws WriterException {
            MultiFormatWriter multiFormatWriter = new MultiFormatWriter();
            BitMatrix bitMatrix = multiFormatWriter.encode(myStringToEncode, BarcodeFormat.QR_CODE,width,height);
            BarcodeEncoder barcodeEncoder = new BarcodeEncoder();
            return barcodeEncoder.createBitmap(bitMatrix);
            }
/*
 public   static ImageBitmap imagebitmap(String myStringToEncode) throws WriterException {
        return bitmap(name).asImageBitmap();
        } */
public static void show(MainActivity act, String code) {
     var image=new ImageView(act);
     int height= GlucoseCurve.getheight()-MainActivity.systembarTop-MainActivity.systembarBottom;
     int width=GlucoseCurve.getwidth()-MainActivity.systembarLeft-MainActivity.systembarRight;
     int qrWidth=(int)(width*.7f);
     int qrHeight=Math.min(qrWidth,height);

//     int qrWidth=(int)(width*.7f);
     try {
         image.setImageBitmap(bitmap(code,qrHeight,qrHeight));
         }
     catch(Throwable th) {
        Log.stack(LOG_ID,"setImageBitmap",th);
        }
     var close=getbutton(act, R.string.closename);
     close.setOnClickListener(v -> {
        MainActivity.doonback();
        });
   final var help=getbutton(act,R.string.helpname);
   help.setOnClickListener(v-> help(R.string.QRmirror,act));
   var buttonlayout=new Layout(act,(x, w, h)->{
         return new int[] {w,h};
           },new View[]{help},new View[]{close});

     buttonlayout.setLayoutParams(new ViewGroup.LayoutParams(MATCH_PARENT , MATCH_PARENT));
     Layout.getMargins(close).bottomMargin=(int)(height*.35f);
     Layout.getMargins(help).topMargin=(int)(height*.15f);
     var layout=new Layout(act,(x, w, h)->{
         return new int[] {w,h};
           },new View[]{image,buttonlayout});
      layout.setBackgroundColor( Applic.backgroundcolor);
    layout.usebaseline=false;
      var hor=(int)((height-qrHeight)*.5f);
      var ver =(int)((width-qrWidth)*.4f);

      layout.setPadding(MainActivity.systembarLeft+ver,MainActivity.systembarTop+hor,MainActivity.systembarRight+ver,MainActivity.systembarBottom+hor);
      act.addContentView(layout, new ViewGroup.LayoutParams(MATCH_PARENT, MATCH_PARENT));
      MainActivity.setonback(()-> removeContentView(layout));
      }

   }
