/*      This file is part of Zhitang (知糖), a proprietary Android CGM application.   */
/*      Copyright (c) zkcarl. All rights reserved.                                   */
/*                                                                                   */
package com.zkcarl.zhitang;

import static com.zkcarl.zhitang.Log.doLog;

import android.content.Context;
import android.content.Intent;
import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkCapabilities;
import android.net.NetworkRequest;

import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;

class UseWifi {
private static UseWifi thisone=null;
	final static private String LOG_ID="UseWifi";
private	final ConnectivityManager connectivityManager = (ConnectivityManager) Applic.app.getSystemService(Context.CONNECTIVITY_SERVICE);
private ScheduledFuture<?> wifinotused=null;
private void disusewifi() {
	{if(doLog) {Log.i(LOG_ID,"disusewifi");};};
    try {
        connectivityManager.bindProcessToNetwork(null);
        connectivityManager.unregisterNetworkCallback(WiFiCallback);
        }
     catch(Throwable th) {
        Log.stack(LOG_ID,"disusewifi",th);
        }
	}
private	final ConnectivityManager.NetworkCallback WiFiCallback = new ConnectivityManager.NetworkCallback() {
		public void onAvailable(Network network) {
			super.onAvailable(network);
   			Natives.resetnetwork();
			{if(doLog) {Log.i(LOG_ID," WiFiCallback onAvailable(network) ");};};
			if(wifinotused!=null) {
				wifinotused.cancel(false);
				wifinotused=null;
				}
			connectivityManager.bindProcessToNetwork(network);
   			Applic.wakemirrors();
//			Applic.scheduler.schedule(()-> { disusewifi(); }, 120, TimeUnit.MINUTES);
		}

		public void onLost(Network network) {
			super.onLost(network);
			{if(doLog) {Log.i(LOG_ID," WiFiCallback onLost(network) ");};};
		}
	};


private void wifinotstarted() {
	wifinotused=null;
	{if(doLog) {Log.i(LOG_ID,"start network settings");};};
	var main=MainActivity.thisone;
	if( main!=null) {
		try {
		main.startActivity(new Intent("com.google.android.clockwork.settings.connectivity.wifi.ADD_NETWORK_SETTINGS"));
		} catch(Throwable th) {
			Log.stack(LOG_ID,"ADD_NETWORK_SETTINGS",th);
			}
		}
	else
		wifinotused=Applic.scheduler.schedule(()-> { wifinotstarted(); }, 4, TimeUnit.SECONDS);
	}
private void startusewifi() {
	{if(doLog) {Log.i(LOG_ID,"usewifi");};};
	if(wifinotused==null) {
		try {
			connectivityManager.requestNetwork(new NetworkRequest.Builder().addTransportType(NetworkCapabilities.TRANSPORT_WIFI).build(), WiFiCallback);
			wifinotused=Applic.scheduler.schedule(()-> { wifinotstarted(); }, 4, TimeUnit.SECONDS);
			}
		catch(Throwable th) {
			Log.stack("wifinotstarted",th);
			}
		}
	};
static void usewifi() {
	if(!Applic.isWearable) {
		// Keeping Wi-Fi bound to the app is a watch behaviour; the phone's copy
		// was a no-op stub. One class now, with the flavour difference here.
		return;
		}
	thisone=new UseWifi();
	thisone.startusewifi();
	}
	/*
static boolean usingWifi() {
	return thisone!=null;
	} */
static void stopusewifi() {
	if(!Applic.isWearable)
		return;
	if(thisone!=null) {
		thisone.disusewifi();
		thisone=null;
			}
		}
	}
