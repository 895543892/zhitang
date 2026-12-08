/*      This file is part of Zhitang (知糖), a proprietary Android CGM application.   */
/*      Copyright (c) zkcarl. All rights reserved.                                   */
/*                                                                                   */
package com.zkcarl.zhitang;


import android.nfc.Tag;

import static com.zkcarl.zhitang.BuildConfig.libreVersion;
import static com.zkcarl.zhitang.Log.doLog;
import static com.zkcarl.zhitang.Log.showbytes;

public class  Libre3 {
private static final String LOG_ID="Libre3";
public static byte[] firstnfc(Tag tag) {
	final byte[] firstcom={(byte)0x02,(byte)0xA1,(byte)0x7A};
         var res=AlgNfcV.wholenfccmd(tag,firstcom );
	 {if(doLog){showbytes("NFC res: ",res);};}
	return res;
	 }

public static	long   	libre3NFC(Tag tag) {
	byte[] res = firstnfc(tag);
	if(res == null) {
		{if(doLog) {Log.i(LOG_ID,"firstnfc==null");};};
		return 2L;
		}
	if(libreVersion == 3) {
		long streamptr=com.zkcarl.zhitang.libre3.NFC.second(res,tag);
//		SensorBluetooth.resetDevice(streamptr);
		{if(doLog) {Log.i(LOG_ID,"streamptr="+streamptr);};};
		return streamptr;
		}
	{if(doLog) {Log.i(LOG_ID,"libreVersion!=3");};};
	return 1L;
  	}

}
