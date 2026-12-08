/*      This file is part of Zhitang (知糖), a proprietary Android CGM application.   */
/*      Copyright (c) zkcarl. All rights reserved.                                   */
/*                                                                                   */
package com.zkcarl.zhitang;


import android.widget.RadioButton;
import android.content.Context;
import android.graphics.Color;
import android.os.Build;
import android.text.method.LinkMovementMethod;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.TextView;

import java.text.DateFormat;
import java.util.Date;
import java.util.Locale;

import static android.text.Html.TO_HTML_PARAGRAPH_LINES_CONSECUTIVE;
import static android.text.Html.fromHtml;

import static com.zkcarl.zhitang.Log.doLog;

import androidx.appcompat.app.AppCompatDelegate;

public class util {
private	static DateFormat dformat;
static void mkdataFormat() {
    dformat = DateFormat.getDateTimeInstance(DateFormat.DEFAULT,DateFormat.DEFAULT);
    };
static {
    mkdataFormat(); 
    };
static public String timestring(long tim) {
		return dformat.format(new Date(tim));
		}
public static CheckBox getcheckbox(Context context, String label, boolean val) {
	var check=new CheckBox(context);
	check.setText(label);
	check.setChecked(val);
	return check;
	}
	public static CheckBox getcheckbox(Context context,int res, boolean val) {
		return getcheckbox(context, context.getString(res),val);
	}
public static TextView getlabel(Context act, String text) {
	TextView label=new TextView(act);
	label.setText(text);
	return label;
	}
public static TextView getlabel(Context act, int res) {
	return getlabel(act,act.getString(res));

	}
public static Button getbutton(Context act, String text) {
	Button label=new Button(act);
	label.setText(text);
	return label;
	}


public static Button getbutton(Context act, int res) {
	return getbutton(act,act.getString(res));

	}
	@SuppressWarnings("deprecation")
static void sethtml(TextView view, String text) {
    if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.N) {
        view.setText(fromHtml(text,TO_HTML_PARAGRAPH_LINES_CONSECUTIVE));
    }
    else view.setText(fromHtml(text));
      view.setTextIsSelectable(true);
           view.setTextColor(Color.WHITE);


	view.setLinksClickable(true);
	view.setMovementMethod(LinkMovementMethod.getInstance());
    }

static void sethtml(TextView view,int res) {
	sethtml(view,view.getContext().getString(res));
	}
static  Locale getReslocale() {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.N){
            return Applic.app.getResources().getConfiguration().getLocales().get(0);
        } else{
            //noinspection deprecation
            return Applic.app.getResources().getConfiguration().locale;
        }
    }
static public Locale getlocale() {
	final var locales= AppCompatDelegate.getApplicationLocales();
	if(locales.isEmpty())  {
//		final var lang=Locale.getDefault();
		final var lang=getReslocale();
		{if(doLog) {Log.i("getlocale","Locale.getDefault()="+lang);};};
		return lang;
		}
	final var lang2=locales.get(0);
	{if(doLog) {Log.i("getlocale" ,"getApplicationLocales()="+lang2);};};
	return lang2;

	}

public static  RadioButton getradiobutton(Context context, int res) {
         var radio=new RadioButton(context);
         radio.setText(res);
         return radio;
         }
	/*
static public String getlanguage(Context context) {
	return context.getString(R.string.language);
	} */
        
static void sleep(long mmsec) {
   try {
       Thread.sleep(mmsec);
   } catch (InterruptedException ie) {
       Thread.currentThread().interrupt();
   }
}
}
