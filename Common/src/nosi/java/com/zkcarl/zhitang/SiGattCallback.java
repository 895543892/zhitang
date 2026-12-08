/*      This file is part of Zhitang (知糖), a proprietary Android CGM application.   */
/*      Copyright (c) zkcarl. All rights reserved.                                   */
/*                                                                                   */
package com.zkcarl.zhitang;


public class SiGattCallback extends SuperGattCallback {
	boolean doReset=false;

	public SiGattCallback(String SerialNumber, long dataptr) {
		super(SerialNumber,dataptr,0x10);
	   }

}
