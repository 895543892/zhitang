/*      This file is part of Zhitang (知糖), a proprietary Android CGM application.   */
/*      Copyright (c) zkcarl. All rights reserved.                                   */
/*                                                                                   */
package com.zkcarl.zhitang;

import static android.graphics.Color.BLACK;
import static android.graphics.Color.WHITE;
import static android.graphics.Color.BLUE;
import static android.graphics.Color.RED;
import static com.zkcarl.zhitang.Applic.isWearable;

import android.content.Context;
import android.database.DataSetObserver;
import android.view.Gravity;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.SpinnerAdapter;
import android.widget.TextView;

import java.util.List;


public class RangeAdapter<T> implements SpinnerAdapter {
private final String LOG_ID="RangeAdapter";
    private final LayoutInflater mInflater;
final private Function<T,String> dist;
    private List<T> ar;
    public RangeAdapter(List<T> ar,Context context, Function<T,String> dist) {
        this.ar=ar;
           mInflater = (LayoutInflater)context.getSystemService(Context.LAYOUT_INFLATER_SERVICE);
    this.dist=dist;

    }
public void    setarray(List<T> arin)  {
    ar=arin;
    }
    @Override
    public View getDropDownView(int position, View convertView, ViewGroup parent) {
        if (convertView == null) {
            convertView = mInflater.inflate(android.R.layout.simple_spinner_dropdown_item, parent, false);
           if(isWearable) convertView.setBackgroundColor(BLACK);
//                convertView.setBackgroundColor(BLUE);
        }

    if(ar!=null&&position>=0&&position<ar.size()) {
        T str=ar.get(position);
        var text=(TextView)(convertView.findViewById(android.R.id.text1));
        text.setText(dist.apply(str));
        text.setTextColor(WHITE);
        if(isWearable) {
            text.setGravity(Gravity.CENTER);
            }
        }
        return convertView;

    }

    @Override
    public void registerDataSetObserver(DataSetObserver observer) { }

    @Override
    public void unregisterDataSetObserver(DataSetObserver observer) { }

    @Override
    public int getCount() {
        if(ar==null)
            return 0;
        return ar.size();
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
        if(convertView == null) {
            convertView = mInflater.inflate(android.R.layout.simple_spinner_item, parent, false);
//            parent.setBackgroundColor(RED);
            }
        if(ar!=null&&position>=0&&position<ar.size()) {
            T str=ar.get(position);
            TextView thetext=convertView.findViewById(android.R.id.text1);
             thetext.setTextColor(WHITE);
            thetext.setText(dist.apply(str));
            }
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
        return getCount()==0;
    }
}
