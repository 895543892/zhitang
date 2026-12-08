/*      This file is part of Zhitang (知糖), a proprietary Android CGM application.   */
/*      Copyright (c) zkcarl. All rights reserved.                                   */
/*                                                                                   */
package com.zkcarl.zhitang;

import static com.zkcarl.zhitang.Log.doLog;

import android.text.Editable;

import android.view.View;
import android.widget.EditText;


class editfocus implements View.OnFocusChangeListener {
//public static Editable edit;
public static EditText editview;
@Override
public void onFocusChange(View v, boolean hasFocus) {
    EditText ed= (EditText)v;
    {if(doLog) {Log.v("editfocus","onfocuschange "+hasFocus);};};
    if(hasFocus) {
        editview=ed;
      }
    }
static   public void setedittext(EditText view) {
    editview = view;
    }
static public EditText getedittext() {
   return editview;
   }
static public Editable getedit() {
   return editview.getText();
   }
}
