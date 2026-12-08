/*      This file is part of Zhitang (知糖), a proprietary Android CGM application.   */
/*      Copyright (c) zkcarl. All rights reserved.                                   */
/*                                                                                   */
package com.zkcarl.zhitang.nums;

import androidx.appcompat.app.AlertDialog;
import android.content.ComponentName;
import android.content.Context;
import android.content.pm.PackageManager;


import com.garmin.android.connectiq.ConnectIQ;

import com.zkcarl.zhitang.Log;
import com.zkcarl.zhitang.MainActivity;
import com.zkcarl.zhitang.Natives;

import static android.content.pm.PackageManager.COMPONENT_ENABLED_STATE_DISABLED;
import static android.content.pm.PackageManager.COMPONENT_ENABLED_STATE_ENABLED;
import static android.content.pm.PackageManager.DONT_KILL_APP;
import static com.zkcarl.zhitang.Log.doLog;

public class MyConnectIQListener implements ConnectIQ.ConnectIQListener {
    private  final String LOG_ID = "MyConnectIQListener";
	String init_error="";
	Context context;
	private boolean mSdkReady = false;
	public boolean sdkready() {
		return mSdkReady;
		}
	public MyConnectIQListener(Context context) {
		this.context=context;
		}

        @Override
        public void onInitializeError(ConnectIQ.IQSdkErrorStatus errStatus) {
	
	    setdata();
            init_error=com.zkcarl.zhitang.R.string.garmin_initialization_error + errStatus.name();
            {if(doLog) {Log.v(LOG_ID, init_error);};};

            mSdkReady = false;
            String message;
            switch(errStatus) {
                case GCM_NOT_INSTALLED:
		boolean hasgarmin=Natives.gethasgarmin();
		Natives.sethasgarmin(false);
		if(hasgarmin) {
			message="Garmin Connect Mobile needs to be installed"; 
			break;
			}
		else
	    		{if(doLog) {Log.i(LOG_ID,"GCM_NOT_INSTALLED");};};
			return;
                case GCM_UPGRADE_NEEDED: message="Garmin Connect Mobile needs to be upgraded";break;
                case SERVICE_ERROR: message="Service Error";break;
                default: message="Some Error";
            };
	    {if(doLog) {Log.i(LOG_ID,message);};};
            AlertDialog.Builder dialog = new AlertDialog.Builder(context);
            dialog.setTitle(errStatus.name());
            dialog.setMessage(message);
            dialog.setPositiveButton(android.R.string.ok, null);
            dialog.show().setCanceledOnTouchOutside(false);
        }
	void setdata() {
		AllData numdata=AllDataAccess.phone();
		if(numdata!=null) numdata.loadDevices(context);
//	    if(context instanceof DeviceActivity) ((DeviceActivity)context).usedev();
	}
        @Override
        public void onSdkReady() {
	     Natives.sethasgarmin(true);
            {if(doLog) {Log.v(LOG_ID, "ConnectIQ Ready");};};
/*        	PackageManager manage = context.getPackageManager();
		manage.setComponentEnabledSetting(new ComponentName(context.getApplicationContext(), "com.zkcarl.zhitang.garmin"), COMPONENT_ENABLED_STATE_ENABLED, DONT_KILL_APP);

 */
            mSdkReady = true;
	    setdata();
        }

        @Override
        public void onSdkShutDown() {
            {if(doLog) {Log.v(LOG_ID, "ConnectIQ ShutDown");};};
            mSdkReady = false;
        }

    };

