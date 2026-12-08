/*      This file is part of Zhitang (知糖), a proprietary Android CGM application.   */
/*      Copyright (c) zkcarl. All rights reserved.                                   */
/*                                                                                   */
package com.zkcarl.zhitang;

import static com.zkcarl.zhitang.Log.doLog;

import android.content.Context;
import android.os.Environment;
import android.os.StatFs;

import java.io.File;

class DiskSpace {


static boolean check(Context context) {
	StatFs sta;
	try {
		String datadir= Environment.getDataDirectory().getAbsolutePath();
//		context.getDataDir().getAbsolutePath();
		sta=new StatFs(datadir);
		}
	catch(Throwable th) {
		File files=context.getFilesDir();
		String filespath=files.getAbsolutePath();
		if(!files.isDirectory())  {
			if(!files.mkdirs()) {
				throw new RuntimeException("Can't access "+filespath);
				}
			}
		sta=new StatFs(filespath);
		}
	var available=sta.getAvailableBytes();
	{if(doLog) {Log.i("Available:",""+available);};};
	return available>(6*1024*1024L);
//	return false;
	}

}
