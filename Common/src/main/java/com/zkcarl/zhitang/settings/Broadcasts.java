/*      This file is part of Zhitang (知糖), a proprietary Android CGM application.   */
/*      Copyright (c) zkcarl. All rights reserved.                                   */
/*                                                                                   */
package com.zkcarl.zhitang.settings;

import static android.view.View.GONE;
import static android.view.View.INVISIBLE;
import static android.view.ViewGroup.LayoutParams.MATCH_PARENT;
import static android.view.ViewGroup.LayoutParams.WRAP_CONTENT;
import static com.zkcarl.zhitang.Applic.isWearable;
import static com.zkcarl.zhitang.MainActivity.getscreenheight;
import static com.zkcarl.zhitang.MainActivity.getscreenwidth;
import static com.zkcarl.zhitang.Natives.getZhitangBroadcast;
import static com.zkcarl.zhitang.RingTones.EnableControls;
import static com.zkcarl.zhitang.settings.Settings.removeContentView;
import static com.zkcarl.zhitang.util.getbutton;
import static com.zkcarl.zhitang.util.getcheckbox;
import static com.zkcarl.zhitang.util.getlabel;

import android.content.Context;
import android.content.Intent;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.LinearInterpolator;
import android.widget.CheckBox;
import android.widget.ScrollView;
import android.widget.Scroller;
import android.widget.Space;
import android.widget.Toast;

import java.util.ArrayList;

import com.zkcarl.zhitang.Applic;
import com.zkcarl.zhitang.Consumer;
import com.zkcarl.zhitang.GlucoseCurve;
import com.zkcarl.zhitang.ZhitangSend;
import com.zkcarl.zhitang.Layout;
import com.zkcarl.zhitang.MainActivity;
import com.zkcarl.zhitang.Natives;
import com.zkcarl.zhitang.R;
import com.zkcarl.zhitang.SendLikexDrip;
import com.zkcarl.zhitang.XInfuus;

public class Broadcasts {
static private  ArrayList<String> actionListeners(String action) {
        final Context context= Applic.app;
        Intent intent = new Intent(action);
   	var receivers = context.getPackageManager().queryBroadcastReceivers(intent, 0);
	ArrayList<String> names=new ArrayList<String>();
	for(var resolveInfo : receivers) {
	   	String name=resolveInfo.activityInfo.packageName;
		if(name!=null) {
			names.add(name);
		      }
	   	}
	return names;
	}


static private boolean isElement(String name,String[] strs) {
	if(strs==null)
		return false;
	for(var s:strs) {
		if(name.equals(s))
			return true;
		}
	return false;
	}


static private void  getselected(MainActivity context, View parent,String title,String[] selected, ArrayList<String> names, Consumer<String[]> saveproc) {

	int len= names.size();
	if(len==0) {
		Applic.argToaster(context, context.getString(R.string.noapplisteningto)+title, Toast.LENGTH_SHORT);
		String[] niets=new String[0];
		saveproc.accept(niets);
		return;
		}
	var views=new View[len+2][];
	final int startids=1;
	final int endlen=len+startids;
	views[0]=new View[]{getlabel(context,title)};
	boolean onechecked=false;

	for(int i=0;i<len;i++) {
		final var name=names.get(i);
		final var checked=isElement(name,selected);
		onechecked=onechecked||checked;
                var box=getcheckbox(context,name,checked);
//                 box.setScroller(new Scroller(context, new LinearInterpolator()));
//                 box.setScroller(new Scroller(context));
 //               box.setHorizontallyScrolling(true);
		views[i+startids]=new View[]{box};
		}
	final boolean finalonechecked=onechecked;
	var save=getbutton(context, R.string.save);

	var cancel=getbutton(context, R.string.cancel);
        if(isWearable)
           views[endlen]=new View[]{new Space(context),cancel,save,new Space(context)};
        else
           views[endlen]=new View[]{cancel,save};

        var layout = new Layout(context,
                (l, w, h) -> {
			if(!isWearable) {
				var width=getscreenwidth(context);
				var height=getscreenheight(context);
				if(width>w)
					  l.setX(( width- w)/2);
				if(height>h)
					  l.setY(( height- h)/5);
					 }
			return new int[] {w,h};
                }, views);
	if(len==0)
		save.setVisibility(GONE);
	View theview;
	if(!isWearable) {
	   layout.setBackgroundResource(R.drawable.dialogbackground);
	   int pad=(int)(com.zkcarl.zhitang.GlucoseCurve.metrics.density*5.0);
	   layout.setPadding(pad,pad,pad*2,pad);
	   theview=layout;
	   }
	  else {
/*	   	int pad=(int)(getscreenwidth(context)*.16);
		if(len>0) {
			cancel.setPadding(pad,cancel.getPaddingTop(),cancel.getPaddingRight(),cancel.getPaddingBottom());
			save.setPadding(save.getPaddingLeft(),save.getPaddingTop(),pad,save.getPaddingBottom());
			} */

                var bottom=(int)(GlucoseCurve.getheight()*.11);
	        layout.setPadding((int)(GlucoseCurve.getheight()*.064),(int)com.zkcarl.zhitang.GlucoseCurve.metrics.density,(int)(GlucoseCurve.getheight()*.086),bottom);

        	layout.setBackgroundColor(Applic.backgroundcolor);
		final var scroll=new ScrollView(context);
		scroll.addView(layout);
		scroll.setFillViewport(true);
		scroll.setSmoothScrollingEnabled(false);
		scroll.setVerticalScrollBarEnabled(Applic.scrollbar);
		theview=scroll;
	  	}
	var laysize=isWearable?MATCH_PARENT:WRAP_CONTENT;
        context.addContentView(theview, new ViewGroup.LayoutParams(laysize,laysize));
	Runnable closerun=()-> {
		if(!isWearable)	EnableControls(parent,true);
		removeContentView(theview) ;
		if(selected.length!=0&&!finalonechecked) {
			saveproc.accept(new String[0]);
			}
		else
			saveproc.accept(null);
		};
	context.setonback(closerun);
	save.setOnClickListener(v->{
		if(!isWearable)	EnableControls(parent,true);
		int checked=0;
		for(int i=startids;i<endlen;i++) {
			CheckBox box=(CheckBox)views[i][0];
			if(box.isChecked())
				++checked;
			}
		int uititer=0;
		String[] newselect=new String[checked];
		for(int i=startids;i<endlen;i++) {
			CheckBox box=(CheckBox)views[i][0];
			if(box.isChecked()) {
				newselect[uititer++]=box.getText().toString();
				}
			}
		removeContentView(theview) ;
		context.poponback();
		saveproc.accept(newselect);
		});
	cancel.setOnClickListener(v->{
		context.doonback();
		});
	if(!isWearable)	
		EnableControls(parent,false);
	}

static public void setlibrereceivers(MainActivity context,View settingsview,CheckBox box,boolean[] dont) {
	var selected= Natives.librelinkRecepters();
	var all=actionListeners(XInfuus.glucoseaction);
	getselected(context,settingsview,"Patched Libre",selected, all,newselected-> {
			if(newselected!=null) {
				Natives.setlibrelinkRecepters(newselected);
				XInfuus.setlibrenames();
				box.setChecked(newselected.length>0);
				}
			dont[0]=false;
			}
		);
	
	}
static public void setxdripreceivers(MainActivity context,View settingsview,CheckBox box,boolean[] dont) {
	var selected= Natives.xdripRecepters();
	var all=actionListeners(SendLikexDrip.ACTION);
 	getselected(context,settingsview,"xDrip",selected, all,newselected-> {
			if(newselected!=null) {
				Natives.setxdripRecepters(newselected);
				SendLikexDrip.setreceivers();
				box.setChecked(newselected.length>0);
				}
			dont[0]=false;
			}
		);
	}

static public void setglucodatareceivers(MainActivity context,View settingsview,CheckBox box,boolean[] dont) {
	var all=actionListeners(ZhitangSend.ACTION);
	var selected= Natives.glucodataRecepters();
 	getselected(context,settingsview,"Zhitang",selected, all,newselected-> {
			if(newselected!=null) {
				Natives.setglucodataRecepters(newselected);
				ZhitangSend.setreceivers();
				box.setChecked(newselected.length>0);
				}
			dont[0]=false;
			}
		);
	}

static public void updateall() {
	if(Natives.getxbroadcast()) {
		var xlis=actionListeners(SendLikexDrip.ACTION);
		Natives.setxdripRecepters(xlis.toArray(new String[xlis.size()]));
		}
	if(getZhitangBroadcast()) {
		var juglis=actionListeners(ZhitangSend.ACTION);
		Natives.setglucodataRecepters(juglis.toArray(new String[juglis.size()]));
		}
	}
}
