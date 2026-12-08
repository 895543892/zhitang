package com.zkcarl.zhitang.settings;

import static android.view.View.GONE;
import static android.view.View.VISIBLE;
import android.view.ViewGroup.LayoutParams;
import static android.view.ViewGroup.LayoutParams.WRAP_CONTENT;
import static android.view.ViewGroup.LayoutParams.MATCH_PARENT;
import static com.zkcarl.zhitang.Applic.isWearable;
import static com.zkcarl.zhitang.Log.doLog;
import static com.zkcarl.zhitang.settings.Settings.removeContentView;
import static com.zkcarl.zhitang.util.getbutton;
import static com.zkcarl.zhitang.util.getcheckbox;
import static com.zkcarl.zhitang.util.getlabel;

import android.content.Intent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ScrollView;

import com.zkcarl.zhitang.Applic;
import com.zkcarl.zhitang.GlucoseCurve;
import com.zkcarl.zhitang.Layout;
import com.zkcarl.zhitang.Log;
import com.zkcarl.zhitang.MainActivity;
import com.zkcarl.zhitang.Natives;
import com.zkcarl.zhitang.R;

class LogConfig {
   final private static String LOG_ID="LogConfig" ;


private static void saveRequest(MainActivity context,String filename,int request) {
    if(doLog) {
        Log.i(LOG_ID,"saveRequest "+filename);
        Intent intent = new Intent(Intent.ACTION_CREATE_DOCUMENT);
        intent.addCategory(Intent.CATEGORY_OPENABLE);
        intent.setType("*/*");
        intent.putExtra(Intent.EXTRA_TITLE, filename);
        intent.putExtra(Intent.EXTRA_LOCAL_ONLY, true);
        try {
            context.startActivityForResult(intent, request);
            } catch(Throwable th) {
                Log.stack(LOG_ID,"ACTION_CREATE_DOCUMENT",th);
              }
         }
    }
private static void savefile(MainActivity context) {
    if(doLog) {
        saveRequest(context,"trace.log", MainActivity.REQUEST_SAVE_LOG);
           }
    }
private static void savelogcat(MainActivity context) {
    if(doLog) {
        saveRequest(context,"logcat.txt", MainActivity.REQUEST_SAVE_LOGCAT);
           }
    }

static void make(MainActivity act,View parent) {
    if(doLog) {
       parent.setVisibility(GONE);
       final   int subpad=(int)(com.zkcarl.zhitang.GlucoseCurve.metrics.density*7.0);
        var trace=getlabel(act,"trace.log");
        trace.setPadding(subpad,0,0,0);
        var sizelabel=getlabel(act,R.string.filesize);
        sizelabel.setPadding(0,0,subpad,0);
        var size=getlabel(act,Long.toString(Natives.getLogfilesize()));
        var delete=getbutton(act,R.string.delete);
        var save=getbutton(act,R.string.save);
       save.setOnClickListener(v-> savefile(act));
        var log=getcheckbox(act,R.string.logging, Natives.islogging());
        log.setOnCheckedChangeListener( (buttonView,  isChecked) -> { Natives.dolog(isChecked); com.zkcarl.zhitang.Log.refreshDoLog(); });
        log.setPadding(0,0,subpad,0);

        var logcat=getlabel(act,"logcat");
        logcat.setPadding(subpad,0,0,0);
        var logcaton=getcheckbox(act,R.string.logging, Natives.islogcat());
        logcaton.setOnCheckedChangeListener( (buttonView,  isChecked) -> Natives.dologcat(isChecked));
        logcaton.setPadding(0,0,subpad,0);
        var sizelabel2=getlabel(act,R.string.filesize);
        var logcatsize=getlabel(act,Long.toString(Natives.getLogcatfilesize()));
        var deletelogcat=getbutton(act,R.string.delete);
        var savelogcat=getbutton(act,R.string.save);
       savelogcat.setOnClickListener(v->savelogcat(act));
       // var email=getbutton(act,"E-Mail");
        var close=getbutton(act,R.string.closename);
        View[] closerow;
       int pararg;
       ViewGroup alllayout;
        if(isWearable) {
            closerow=new View[]{close};
            Layout layout = new Layout(act, (l, w, h) -> {
                int[] ret={w,h};
                return ret;
                },new View[]{trace},new View[]{delete,save},new View[]{log},new View[] {sizelabel,size},new View[]{logcat},
                new View[]{deletelogcat,savelogcat},new View[]{logcaton},new View[] {sizelabel2,logcatsize},
                closerow);
            var scroll=new ScrollView(act);
            scroll.addView(layout);
            scroll.setFillViewport(true);
            scroll.setSmoothScrollingEnabled(false);
           scroll.setScrollbarFadingEnabled(true);
           scroll.setVerticalScrollBarEnabled(Applic.scrollbar);
            alllayout=scroll;
            layout.setBackgroundColor(Applic.backgroundcolor);
            pararg=MATCH_PARENT;
           final   int pad=(int)(com.zkcarl.zhitang.GlucoseCurve.metrics.density*15.0);
           layout.setPadding(pad,pad,pad,pad);
            }
        else {
            var help=getbutton(act, R.string.helpname);
            help.setOnClickListener(v-> {
                com.zkcarl.zhitang.help.help(R.string.loghelp,act);
            });
            closerow=new View[]{help,close};
             var width= GlucoseCurve.getwidth();
             var height=GlucoseCurve.getheight();
            Layout layout = new Layout(act, (l, w, h) -> {
                 l.setX((width-w)*.5f);
                 l.setY((height-h)*.33f);
                int[] ret={w,h};
                return ret;
                },new View[]{trace,delete,save},new View[] {log,sizelabel,size},
                new View[]{logcat,deletelogcat,savelogcat},new View[] {logcaton,sizelabel2,logcatsize},
                closerow);
            alllayout=layout;
            layout.setBackgroundResource(R.drawable.dialogbackground);
            pararg= WRAP_CONTENT;
           final   int pad=(int)(com.zkcarl.zhitang.GlucoseCurve.metrics.density*9.0);
           layout.setPadding(pad,pad,pad,pad);
            }

        act.addContentView(alllayout, new ViewGroup.LayoutParams(pararg,pararg));
        delete.setOnClickListener(v-> {
            Natives.zeroLog();
            MainActivity.poponback();
            removeContentView(alllayout) ;
            make(act,parent);
        });
        deletelogcat.setOnClickListener(v-> {
            Natives.zeroLogcat();
            MainActivity.poponback();
            removeContentView(alllayout) ;
            make(act,parent);
        });
        MainActivity.setonback(() -> {
            removeContentView(alllayout) ;
            parent.setVisibility(VISIBLE);
            });

       close.setOnClickListener(v-> MainActivity.doonback());
        }
   }

};
