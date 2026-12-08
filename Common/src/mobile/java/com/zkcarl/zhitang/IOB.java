/*      This file is part of Zhitang (知糖), a proprietary Android CGM application.   */
/*      Copyright (c) zkcarl. All rights reserved.                                   */
/*                                                                                   */
package com.zkcarl.zhitang;


import static android.view.ViewGroup.LayoutParams.MATCH_PARENT;
import static com.zkcarl.zhitang.Applic.isWearable;
import static com.zkcarl.zhitang.Layout.getMargins;
import static com.zkcarl.zhitang.Natives.getInsulinType;
import static com.zkcarl.zhitang.Natives.setInsulinType;
import static com.zkcarl.zhitang.RingTones.EnableControls;
import static com.zkcarl.zhitang.help.help;
import static com.zkcarl.zhitang.settings.Settings.removeContentView;
import static com.zkcarl.zhitang.util.getbutton;
import static com.zkcarl.zhitang.util.getcheckbox;
import static com.zkcarl.zhitang.util.getradiobutton;

import android.annotation.SuppressLint;
import android.content.Context;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;

import com.zkcarl.zhitang.InsulinTypeHolder;

public class IOB {


static public class InsulinTypeAdapter extends RecyclerView.Adapter<InsulinTypeHolder> {
    ArrayList<String > labels=Natives.getLabels();

    MainActivity act;;

    InsulinTypeAdapter(MainActivity act) {
    
        this.act=act;

        }

    @NonNull
    @Override
    public InsulinTypeHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        Button view=new Button( act);

        view.setTransformationMethod(null);
   //     view.setTextSize(TypedValue.COMPLEX_UNIT_SP, 24f);
       if(!isWearable)
               view.setTextSize(TypedValue.COMPLEX_UNIT_PX,Applic.largefontsize);
        view.setLayoutParams(new ViewGroup.LayoutParams(  ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT));

        return new InsulinTypeHolder(view,act,this,labels);
    }

    @Override
    public void onBindViewHolder(final InsulinTypeHolder holder, int pos) {
        TextView text=(TextView)holder.itemView;
        var type=getInsulinType(pos);
        text.setText(labels.get(pos)+(type!=0?(": "+type):""));
        }
        @Override
        public int getItemCount() {
                return labels.size()-1;

        }

}


public static void mkview(MainActivity act) {
    RecyclerView recycle = new RecyclerView(act);
    recycle.setHasFixedSize(true);
    GridLayoutManager lin=new GridLayoutManager(act,3);
    recycle.setLayoutManager(lin);
    recycle.setLayoutParams(new ViewGroup.LayoutParams(   ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.MATCH_PARENT));
    var adapt = new InsulinTypeAdapter(act);
    recycle.setAdapter(adapt);
    var iob=getcheckbox(act,"IOB",Natives.getIOB());
    var help=getbutton(act, R.string.helpname);
   help.setOnClickListener(v-> help(R.string.IOBhelp,act));
    var ok=getbutton(act, R.string.ok);
   var lay=new Layout(act,(x,w,h)->{
         return new int[] {w,h};
           },new View[]{recycle},new View[]{help,iob,ok});
   lay.setBackgroundColor(Applic.backgroundcolor);
   final var density= com.zkcarl.zhitang.GlucoseCurve.metrics.density;
   getMargins(help).leftMargin=getMargins(ok).rightMargin=(int)(0.15f*GlucoseCurve.getwidth());
   lay.setPadding(MainActivity.systembarLeft+(int)(density*10.0f),MainActivity.systembarTop,MainActivity.systembarRight+(int)(density*10.0f),MainActivity.systembarBottom);
    iob.setOnCheckedChangeListener( (buttonView,  isChecked) -> {
            if(!Natives.setIOB(isChecked)) {
                iob.setChecked(false);
                EnableControls(lay,false);
                help(R.string.IOBhelp,act,l->EnableControls(lay,true) );
                }
            }
        ); 
    act.addContentView(lay, new ViewGroup.LayoutParams(MATCH_PARENT, MATCH_PARENT));
   ok.setOnClickListener(v-> {
        MainActivity.doonback();
        });
    MainActivity.setonback(()-> removeContentView(lay));
    }

}
