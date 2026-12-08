/*      This file is part of Zhitang (知糖), a proprietary Android CGM application.   */
/*      Copyright (c) zkcarl. All rights reserved.                                   */
/*                                                                                   */
package com.zkcarl.zhitang;

/*kind of ArrayAdapter when you don't want to show the last item */

import android.content.Context;
import android.database.DataSetObserver;
import android.view.Gravity;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.SpinnerAdapter;
import android.widget.TextView;

import java.util.List;

import static android.graphics.Color.BLACK;
import static android.graphics.Color.BLUE;
import static android.graphics.Color.RED;
import static com.zkcarl.zhitang.Applic.isWearable;

public class LabelAdapter<T> implements SpinnerAdapter {
    private final LayoutInflater mInflater;
//private static final String LOG_ID="LabelAdapter";
    private List<T> ar;
    private final int eraf;
public void setarray(List<T> inar) {
    ar=inar;
    }
public List<T>  getarray() {
    return ar;
    }
    public LabelAdapter(Context context, List<T> ar,final int eraf) {
        this.ar=ar;
    this.eraf=eraf;
        mInflater = (LayoutInflater)context.getSystemService(Context.LAYOUT_INFLATER_SERVICE);

    }

@Override
public View getDropDownView(int position, View convertView, ViewGroup parent) {
      //{if(doLog) {Log.i(LOG_ID,"getDropDownView "+position);};};
        if (convertView == null) {
            convertView = mInflater.inflate(android.R.layout.simple_spinner_dropdown_item, parent, false);
           //  convertView.setBackgroundColor(Applic.backgroundcolor);
           if(isWearable)
                convertView.setBackgroundColor(BLACK);
        }
    
    TextView text= ((TextView)(convertView.findViewById(android.R.id.text1)));
    if(position<ar.size()) {
        T str=ar.get(position);
        text.setText(str.toString());
        }
    else
        text.setText("Error!!");
    if(isWearable) {
        text.setGravity(Gravity.CENTER);
        }
    return convertView;

    }

    @Override
    public void registerDataSetObserver(DataSetObserver observer) {

    }

    @Override
    public void unregisterDataSetObserver(DataSetObserver observer) {

    }

    @Override
    public int getCount() {
        return ar.size()-eraf;
    }

    @Override
    public Object getItem(int position) {
        return position;
    }

    @Override
    public long getItemId(int position) {
        return position;
    }

    @Override
    public boolean hasStableIds() {
        return true;
    }

@Override
public View getView(int position, View convertView, ViewGroup parent) {
    if (convertView == null) {
         convertView = mInflater.inflate(android.R.layout.simple_spinner_item, parent, false);
//    convertView.setBackgroundColor(0xFF1565C0);
       }
    var text=((TextView)(convertView.findViewById(android.R.id.text1)));
//    if(isWearable) { text.setGravity(Gravity.CENTER); }
    if(position<ar.size()) {
        T str=ar.get(position);
        text.setText(str.toString());
        }
    else {
        text.setText("Error!!");
        }
//    text.setBackgroundColor(RED);
        return convertView;
        }



    @Override
    public int getItemViewType(int position) {
        return 0;
    }

    @Override
    public int getViewTypeCount() {
        return 1;
    }

    @Override
    public boolean isEmpty() {
        return ar.size()==eraf;
    }
}
