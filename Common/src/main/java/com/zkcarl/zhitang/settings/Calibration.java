
package com.zkcarl.zhitang.settings;

import static android.view.View.GONE;
import static android.view.View.VISIBLE;
import static android.view.ViewGroup.LayoutParams.MATCH_PARENT;
import static android.view.ViewGroup.LayoutParams.WRAP_CONTENT;
import static com.zkcarl.zhitang.Applic.backgroundcolor;
import static com.zkcarl.zhitang.Applic.isWearable;
import static com.zkcarl.zhitang.Natives.setshowcalibrated;
import static com.zkcarl.zhitang.Natives.setshowstream;
import static com.zkcarl.zhitang.NumberView.avoidSpinnerDropdownFocus;
import static com.zkcarl.zhitang.settings.Settings.removeContentView;
import static com.zkcarl.zhitang.util.getbutton;
import static com.zkcarl.zhitang.util.getcheckbox;
import static com.zkcarl.zhitang.util.getlabel;

import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.ScrollView;
import android.widget.Spinner;

import com.zkcarl.zhitang.Applic;
import com.zkcarl.zhitang.GlucoseCurve;
import com.zkcarl.zhitang.LabelAdapter;
import com.zkcarl.zhitang.Layout;
import com.zkcarl.zhitang.MainActivity;
import com.zkcarl.zhitang.Natives;
import com.zkcarl.zhitang.R;

public class Calibration  {


static public void show(MainActivity act,View parent) {
    if(parent!=null)
           parent.setVisibility(GONE);
    Spinner spinner=new Spinner(act);
    avoidSpinnerDropdownFocus(spinner);
    LabelAdapter<String> numspinadapt=new LabelAdapter<String>(act, Natives.getLabels(),0);
    spinner.setAdapter(numspinadapt);
    spinner.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
        @Override
        public  void onItemSelected (AdapterView<?> parent, View view, int position, long id) {
            Natives.setbloodvar((byte)position);
            }
        @Override
        public  void onNothingSelected (AdapterView<?> parent) {

        } });
   spinner.setSelection(Natives.getbloodvar());
   var bloodvar=getlabel(act,R.string.bloodvar);
    float density=GlucoseCurve.metrics.density;
   bloodvar.setPadding((int)(density*10),0,(int)(4*density),0);
   var close=getbutton(act, R.string.closename);
   var allvalues=getcheckbox(act,act.getString(R.string.allvalues),Natives.getAllValues());
   allvalues.setOnCheckedChangeListener( (buttonView,  isChecked)-> {
          Natives.setAllValues(isChecked);
          act.requestRender();
          });
   var docalibrate=getcheckbox(act,act.getString(R.string.active),Natives.getDoCalibrate());
   docalibrate.setOnCheckedChangeListener( (buttonView,  isChecked)-> {
          Natives.setDoCalibrate(isChecked);
          if(isChecked) {
            setshowcalibrated(true);
            }
          act.requestRender();
          });
   var calibratepast=getcheckbox(act,act.getString(R.string.calibratepast),Natives.getCalibratePast());
   calibratepast.setOnCheckedChangeListener( (buttonView,  isChecked)-> {
          Natives.setCalibratePast(isChecked);
          act.requestRender();
          });
   var calibrateA=getcheckbox(act,act.getString(R.string.calibrate_a),Natives.getCalibrateA());
   calibrateA.setOnCheckedChangeListener( (buttonView,  isChecked)-> {
          Natives.setCalibrateA(isChecked);
          });
  View[][] views;
  if(isWearable) {
        var buttons=new View[]{docalibrate,close};
        views=new View[][]{new View[]{calibrateA},
       new View[]{bloodvar,spinner},buttons,new View[]{calibratepast},new View[]{allvalues}} ;
    }
    else {
       var help=getbutton(act, R.string.helpname);
        help.setOnClickListener(v->{
             com.zkcarl.zhitang.help.help(R.string.calibrationhelp,act);
            });
         var  buttons=new View[]{help,docalibrate,close};
         var lastrow=new View[]{allvalues,calibratepast} ;
        views=new View[][]{new View[]{calibrateA}, new View[]{bloodvar,spinner},buttons,     lastrow};
        };
    ViewGroup  layout=new Layout(act, (lay, w, h) -> { return new int[] {w,h};},views );
  if(isWearable) {
    layout.setBackgroundColor(backgroundcolor);
    var height=    GlucoseCurve.getheight();
//    layout.setPadding((int)(height*.02f),(int)(height*.11f), (int)(height*.05f), (int)(height*.11f));
    layout.setPadding((int)(height*.02f),(int)(height*.105f), (int)(height*.05f), 0);
    //Layout.getMargins(allvalues);
    //pasmarg.leftMargin=(int)(height*.07f);
    var pasmarg=Layout.getMargins(allvalues);
    pasmarg.bottomMargin=(int)(height*.06f);
        var scroll=new ScrollView(act);
        scroll.addView(layout);
        scroll.setFillViewport(true);
        scroll.setSmoothScrollingEnabled(false);
       scroll.setScrollbarFadingEnabled(true);
       scroll.setVerticalScrollBarEnabled(Applic.scrollbar);


    act.addContentView(scroll, new ViewGroup.LayoutParams(MATCH_PARENT, MATCH_PARENT));
    layout=scroll;

  }
  else {
     layout.setBackgroundResource(R.drawable.dialogbackground);
    layout.measure(WRAP_CONTENT, WRAP_CONTENT);
    layout.setX( (GlucoseCurve.getwidth()-layout.getMeasuredWidth())*.5f);
    layout.setY( (GlucoseCurve.getheight()-layout.getMeasuredHeight())*.5f);
    act.addContentView(layout, new ViewGroup.LayoutParams(WRAP_CONTENT, WRAP_CONTENT));
    int pad=(int)(density*5.0f);
    layout.setPadding(pad,pad,pad,pad);

    }
    final ViewGroup flayout=layout;
    MainActivity.setonback( () -> {
      if(parent!=null)
            parent.setVisibility(VISIBLE);
        removeContentView(flayout);
        });

    close.setOnClickListener(v->{
    	MainActivity.doonback();
    	});
   }


};
