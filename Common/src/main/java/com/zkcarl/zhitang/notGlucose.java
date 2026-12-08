/*      This file is part of Zhitang (知糖), a proprietary Android CGM application.   */
/*      Copyright (c) zkcarl. All rights reserved.                                   */
/*                                                                                   */
package com.zkcarl.zhitang;

public final class notGlucose {
	public	long time; //mmsec
	public	String value;
	public	float rate;
        public int sensorgen2;
	public notGlucose(long time,String value,float rate,int gen) {
		this.time=time;
		this.value=value;
		this.rate=rate;
		this.sensorgen2=gen;
		};
};
