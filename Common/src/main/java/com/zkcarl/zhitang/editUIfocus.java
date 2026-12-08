/*      This file is part of Zhitang (知糖), a proprietary Android CGM application.   */
/*      Copyright (c) zkcarl. All rights reserved.                                   */
/*                                                                                   */
package com.zkcarl.zhitang;

import android.view.View;


public class editUIfocus implements View.OnFocusChangeListener {
//public static Editable edit;
//final private String LOG_ID="editUIfocus";
    @Override

    public void onFocusChange(View v, boolean hasFocus) {
	MainActivity act= (MainActivity) v.getContext();
	/*
	DisplayMetrics metrics=act.getResources().getDisplayMetrics();
	int width=GlucoseCurve.getwidth();	
	*/
	if(hasFocus) {
//		{if(doLog) {Log.i(LOG_ID,"focus1 width="+metrics.widthPixels+" "+width);};};
//		v.requestLayout();
		act.showui=true;
	        act.showSystemUI();
//		{if(doLog) {Log.i(LOG_ID,"focus2 width="+metrics.widthPixels+" "+width);};};
	}
	
	else {
//		{if(doLog) {Log.i(LOG_ID,"nofucos1 width="+metrics.  widthPixels+" "+width);};};
		act.showui=false;
	       act.hideSystemUI();
	      help.hidekeyboard(act);
//		{if(doLog) {Log.i(LOG_ID,"nofucos2 width="+ metrics.  widthPixels+" "+width);};};
	   }
    }
}
