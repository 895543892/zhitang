/*      This file is part of Zhitang (知糖), a proprietary Android CGM application.   */
/*      Copyright (c) zkcarl. All rights reserved.                                   */
/*                                                                                   */
package com.zkcarl.zhitang;


import static com.zkcarl.zhitang.Log.doLog;

import android.text.Editable;

import android.view.View;
import android.widget.EditText;


class editclosefocus implements View.OnFocusChangeListener {
@Override
public void onFocusChange(View v, boolean hasFocus) {
    EditText ed= (EditText)v;
    {if(doLog) {Log.v("editclosefocus","onfocuschange "+hasFocus);};};
    if(hasFocus) {
        NumberView.closekeyboard(ed);
        MainActivity act= (MainActivity) ed.getContext();
        help.hidekeyboard(act);
        act.hideSystemUI();
        editfocus.setedittext(ed);
       }
    }

static public Editable getedit() {
    return editfocus.getedit();
    }
}
