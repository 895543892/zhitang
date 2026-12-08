/*      This file is part of Zhitang (知糖), a proprietary Android CGM application.   */
/*      Copyright (c) zkcarl. All rights reserved.                                   */
/*                                                                                   */
package com.zkcarl.zhitang.settings;

import com.zkcarl.zhitang.Applic;
import com.zkcarl.zhitang.GlucoseCurve;
import com.zkcarl.zhitang.Log;

import static com.zkcarl.zhitang.Log.doLog;
import static com.zkcarl.zhitang.VariantBootstrapAccess.useCloseButton;

import android.view.View;
import android.view.ViewGroup;

import com.zkcarl.zhitang.MainActivity;
import com.zkcarl.zhitang.Natives;
import com.zkcarl.zhitang.LegacyScreensAccess;
import yuku.ambilwarna.AmbilWarnaDialog;

import static android.view.ViewGroup.LayoutParams.WRAP_CONTENT;
import static com.zkcarl.zhitang.Applic.usedlocale;
import static com.zkcarl.zhitang.settings.Settings.removeContentView;
import static com.zkcarl.zhitang.util.getbutton;

public class WearSetColors implements com.zkcarl.zhitang.SetColorsScreen {
private static final String LOG_ID="SetColors";
    @Override
    public void show(MainActivity act) {

   act.lightBars(!Natives.getInvertColors( ));
    int initialColor= 0xfff7f022;
    int width=GlucoseCurve.getwidth();
    int height=GlucoseCurve.getheight();
    AmbilWarnaDialog dialog = new AmbilWarnaDialog(act, initialColor,c-> {
        {if(doLog) {Log.i(LOG_ID,String.format(usedlocale,"col=%x",c));};};
            Natives.setlastcolor(c);
            com.zkcarl.zhitang.Applic.app.redraw();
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
         int h=v.getMeasuredHeight();
         int w=v.getMeasuredWidth();    
         v.setX((int)(width*.97)-w);
         v.setY((height-h)*.5f);
        }
    );
    View view=dialog.getview();
    view.setBackgroundColor(Applic.backgroundcolor);
    act.addContentView(view, new ViewGroup.LayoutParams((int)(width*0.65), (int)(height*0.65)));
    var ok=useCloseButton()?getbutton(act,"Ok"):null;
    if(ok!=null) {
        ok.setOnClickListener(v->MainActivity.doonback());
        act.addContentView(ok, new ViewGroup.LayoutParams(WRAP_CONTENT,WRAP_CONTENT));
        ok.setX((int)(width*.45));
        int padx=(int)(width*.04f);
        int pady=(int)(width*.015f);
        ok.setPadding(padx,pady,padx,pady);
        }


    MainActivity.setonback(()-> {
        removeContentView(view);
        if(ok!=null)
            removeContentView(ok);
        if(LegacyScreensAccess.getMenusOn())
            LegacyScreensAccess.get().openMenus(act);
            
    });
}

}
