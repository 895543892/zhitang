/*      This file is part of Zhitang (知糖), a proprietary Android CGM application.   */
/*      Copyright (c) zkcarl. All rights reserved.                                   */
/*                                                                                   */
package com.zkcarl.zhitang;

import android.content.Context;
import android.os.Build;
import android.util.AttributeSet;
import android.widget.GridLayout;

import androidx.annotation.RequiresApi;

public class measuredgrid extends GridLayout {


    public measuredgrid(Context context) {
        super(context);
    }

    public measuredgrid(Context context, AttributeSet attrs) {
        super(context, attrs);
    }

    public measuredgrid(Context context, AttributeSet attrs, int defStyleAttr) {
        super(context, attrs, defStyleAttr);
    }

    @RequiresApi(api = Build.VERSION_CODES.LOLLIPOP)
    public measuredgrid(Context context, AttributeSet attrs, int defStyleAttr, int defStyleRes) {
            super(context, attrs, defStyleAttr, defStyleRes);
    }
    private measured measure=null;
public void setmeasure(measured mea) {
	measure=mea;
	}
    @Override
    protected void onMeasure(int widthSpec, int heightSpec) {
        super.onMeasure(widthSpec,heightSpec);
     int height= getMeasuredHeight(); //also possible in callback
        int width= getMeasuredWidth();
	if(measure!=null) {
        measure.measure(this,width,height);
	/*
        int[] make=measure.measure(this,width,height);
      if(make!=null&&make.length==2)
         setMeasuredDimension(make[0],make[1]);
      else
         setMeasuredDimension(width,height);*/
      }

    }



};
