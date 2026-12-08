/*      This file is part of Zhitang (知糖), a proprietary Android CGM application.   */
/*      Copyright (c) zkcarl. All rights reserved.                                   */
/*                                                                                   */
package com.zkcarl.zhitang;
import androidx.annotation.Keep;

@Keep
public final class strGlucose {
	public	long time;
	public	String value;
	public	String sensorid;
	public	float rate;
   public int index;
   public int sensorgen2;
   public int trend;
	public strGlucose(long time,String value,String sensorid,float rate,int index,int gen) {
		this(time, value, sensorid, rate, index, gen, 0);
		};
	public strGlucose(long time,String value,String sensorid,float rate,int index,int gen,int trend) {
		this.time=time;
		this.value=value;
		this.sensorid=sensorid;
		this.rate=rate;
		this.index=index;
        this.sensorgen2=gen;
        this.trend=trend;
		};
};
