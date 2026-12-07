/*      This file is part of Zhitang (知糖), a proprietary Android CGM application.   */
/*      Copyright (c) zkcarl. All rights reserved.                                   */
/*                                                                                   */
package tk.glucodata.settings;

import androidx.appcompat.app.AlertDialog;
import android.content.DialogInterface;

import tk.glucodata.Applic;
import tk.glucodata.GlucoseCurve;
import tk.glucodata.Log;

import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;

import tk.glucodata.MainActivity;
import tk.glucodata.Natives;
import tk.glucodata.R;
import tk.glucodata.LegacyScreensAccess;
import yuku.ambilwarna.AmbilWarnaDialog;

import static android.view.View.GONE;
import static android.view.View.VISIBLE;
import static android.view.ViewGroup.LayoutParams.WRAP_CONTENT;
import static tk.glucodata.Applic.isWearable;
import static tk.glucodata.Applic.usedlocale;
import static tk.glucodata.Log.doLog;
import static tk.glucodata.settings.Settings.removeContentView;

public class MobileSetColors implements tk.glucodata.SetColorsScreen {
private static final String LOG_ID="SetColors";
//   AmbilWarnaDialog(Context context, int color, boolean supportsAlpha, OnAmbilWarnaListener listener)
/*
static View theview=null;
public static void endcolors(MainActivity act) {
    View view=theview;
    if(view!=null) {
        theview=null;
        removeContentView(view);
        act.poponback();
        }
    } */
    @Override
    public void show(MainActivity act) {

   act.lightBars(!Natives.getInvertColors( ));
    int initialColor= 0xfff7f022;
//    Natives.getlastcolor();
    int width=GlucoseCurve.getwidth();
    int height=GlucoseCurve.getheight();
    AmbilWarnaDialog dialog = new AmbilWarnaDialog(act, initialColor,c-> {
        {if(doLog) {Log.i(LOG_ID,String.format(usedlocale,"col=%x",c));};};
            Natives.setlastcolor(c);
            tk.glucodata.Applic.app.redraw();
        }, v-> {
    int afx,afy;
    if(Natives.getsystemUI()) {
         afy= MainActivity.systembarTop;
         afx= MainActivity.systembarLeft;
         }
     else {
        afx=afy=0;
         }
     {if(doLog) {Log.i(LOG_ID, "Color systembarTop="+afy);};};
     {if(doLog) {Log.i(LOG_ID, "Color systembarLeft="+afx);};};
     if(isWearable) {
         int h=v.getMeasuredHeight();    
         int w=v.getMeasuredWidth();    
         v.setX((int)(width*.97)-w);
    //     v.setY((height-h)/2);
        }
      else  {
           v.setY(afy);
           v.setX(afx);
         }
        }
    );
    View view=dialog.getview();
    view.setBackgroundColor(Applic.backgroundcolor);

    if(isWearable) {
        act.addContentView(view, new ViewGroup.LayoutParams((int)(width*0.65), (int)(height*0.65)));
//        act.addContentView(view, new ViewGroup.LayoutParams((int)(width*0.65), (int)(height*0.75)));
        }
    else {
        act.addContentView(view, new ViewGroup.LayoutParams(WRAP_CONTENT,WRAP_CONTENT));
        Button close= act.findViewById(R.id.closeambi);
        Button help= act.findViewById(R.id.helpambi);
        if(close!=null) {
                close.setOnClickListener(v->{
                    removeContentView(view);
                    act.poponback();
                    if(LegacyScreensAccess.getMenusOn())
                        LegacyScreensAccess.get().openMenus(act);
                            });
                help.setOnClickListener(v->{
                    tk.glucodata.help.helplight(R.string.colorhelp,act);
                    });
            }
        else Log.e(LOG_ID,"findViewbByid failed");
        }

    act.setonback(()-> {
        removeContentView(view);
        if(LegacyScreensAccess.getMenusOn())
            LegacyScreensAccess.get().openMenus(act);
            
    });
}

/*
static void show(MainActivity act, int initialColor ) {
    {if(doLog) {Log.i(LOG_ID,"show");};};
    String mess="Hallo";
        AlertDialog.Builder builder = new AlertDialog.Builder(act);
        builder.setTitle("Niets?").
     setMessage(mess).
           setPositiveButton(R.string.ok, new DialogInterface.OnClickListener() {
                    public void onClick(DialogInterface dialog, int id) {
                }
                }) .setNegativeButton(R.string.cancel, new DialogInterface.OnClickListener() {
            public void onClick(DialogInterface dialog, int id) {
            }
        }).show();
    }
*/
}
