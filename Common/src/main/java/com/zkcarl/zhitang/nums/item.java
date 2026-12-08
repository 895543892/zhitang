/*      This file is part of Zhitang (知糖), a proprietary Android CGM application.   */
/*      Copyright (c) zkcarl. All rights reserved.                                   */
/*                                                                                   */
package com.zkcarl.zhitang.nums;

import androidx.annotation.Keep;

@Keep
public final class item {
 @Keep public long time;
 @Keep public  int mealptr;
 @Keep public float value;
 @Keep public  int label;
 @Keep public item(long time,int meal,float value,int label) {
 	this.time=time;
	this.mealptr=meal;
 	this.value=value;
 	this.label=label;
 	}	
  };
