/*      This file is part of Zhitang (知糖), a proprietary Android CGM application.   */
/*      Copyright (c) zkcarl. All rights reserved.                                   */
/*                                                                                   */
package com.zkcarl.zhitang;

import android.app.Activity;
import android.content.Context;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.EditText;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.TextView;
import android.widget.Toast;
import androidx.recyclerview.widget.RecyclerView;
import com.zkcarl.zhitang.Applic;
import com.zkcarl.zhitang.GlucoseCurve;
import com.zkcarl.zhitang.MainActivity;
import com.zkcarl.zhitang.Natives;
import com.zkcarl.zhitang.R;
import com.zkcarl.zhitang.measuredgrid;

import static android.view.View.GONE;
import static android.view.View.INVISIBLE;
import static android.view.View.VISIBLE;
import static android.view.ViewGroup.LayoutParams.MATCH_PARENT;
import static android.view.ViewGroup.LayoutParams.WRAP_CONTENT;
import static com.zkcarl.zhitang.GlucoseCurve.getheight;
import static com.zkcarl.zhitang.GlucoseCurve.getwidth;
import static com.zkcarl.zhitang.Layout.getMargins;
import static com.zkcarl.zhitang.MainActivity.systembarBottom;
import static com.zkcarl.zhitang.MainActivity.systembarLeft;
import static com.zkcarl.zhitang.MainActivity.systembarRight;
import static com.zkcarl.zhitang.MainActivity.systembarTop;
import static com.zkcarl.zhitang.Natives.canSendNumbers;
import static com.zkcarl.zhitang.Natives.getInsulinType;
import static com.zkcarl.zhitang.Natives.setInsulinType;
import static com.zkcarl.zhitang.Natives.setlibrenum;
import static com.zkcarl.zhitang.RingTones.EnableControls;
import static com.zkcarl.zhitang.help.hidekeyboard;
import static com.zkcarl.zhitang.settings.Settings.edit2float;
import static com.zkcarl.zhitang.settings.Settings.editoptions;
import static com.zkcarl.zhitang.settings.Settings.float2string;
import static com.zkcarl.zhitang.settings.Settings.removeContentView;
import static com.zkcarl.zhitang.util.getbutton;
import static com.zkcarl.zhitang.util.getlabel;

import java.util.ArrayList;


public class InsulinTypeHolder extends RecyclerView.ViewHolder {

public static RadioButton getradiobutton(Context context, int res, int id) {
         var radio=new RadioButton(context);
         radio.setText(res);
         radio.setId(id);
         return radio;
         }

private static void settype(MainActivity act, IOB.InsulinTypeAdapter adapter, int index,String name) {
    var group=new RadioGroup(act);
    int id=0;
    group.addView(getradiobutton(act,R.string.not,id++));
    group.addView(getradiobutton(act,R.string.humaninsulin,id++));
    group.addView(getradiobutton(act,R.string.aspart,id++));
    group.addView(getradiobutton(act,R.string.lispro,id++));
    group.addView(getradiobutton(act,R.string.glulisine,id++));
    group.addView(getradiobutton(act,R.string.fiasp,id++));
    group.addView(getradiobutton(act,R.string.urli,id++));
    group.addView(getradiobutton(act,R.string.afrezza,id));

    group.check(getInsulinType(index));

    group.setOnCheckedChangeListener( (g,i)-> {
        setInsulinType(index,i);
         });
//    onCheckedChanged (RadioGroup group, int checkedId)
  var nameview=getlabel(act,name);
   nameview.setTextSize(TypedValue.COMPLEX_UNIT_PX,Applic.headfontsize*.3f);
   var ok=getbutton(act, R.string.ok);
   var butlay=new Layout(act,(x,w,h)->{
      /*  x.setX(0);
        x.setY(0); */
         return new int[] {w,h};
           },new View[]{nameview},new View[]{ok});
    var mar=getMargins(ok);
   var density= com.zkcarl.zhitang.GlucoseCurve.metrics.density;
    mar.topMargin=(int)(getheight()*.3f);
    mar.bottomMargin=(int)(density*30.0f);
    butlay.usebaseline=false;
   var lay=new Layout(act,(x,w,h)->{
         return new int[] {w,h};
           },new View[]{butlay,group});
    lay.usebaseline=false;
    lay.setBackgroundColor(Applic.backgroundcolor);
   MainActivity.setonback(() -> {
      removeContentView(lay);
      adapter.notifyItemChanged(index);
      });
   ok.setOnClickListener(v-> {
        MainActivity.doonback();
        });
   lay.setPadding(MainActivity.systembarLeft+(int)(15.0*density),MainActivity.systembarTop+(int)(4.0*density),MainActivity.systembarRight+(int)(18.0*density),(int)(4.0*density)+MainActivity.systembarBottom);

    act.addContentView(lay, new ViewGroup.LayoutParams(MATCH_PARENT, MATCH_PARENT));
    }


    public InsulinTypeHolder(View labelview, MainActivity act, IOB.InsulinTypeAdapter adapter, ArrayList<String > labels) {
    super(labelview);
    labelview.setOnClickListener(v -> {
        int pos=getAbsoluteAdapterPosition();
        settype(act, adapter,pos,labels.get(pos));
        });

    }

}


