/*      This file is part of Zhitang (知糖), a proprietary Android CGM application.   */
/*      Copyright (c) zkcarl. All rights reserved.                                   */
/*                                                                                   */
package tk.glucodata.libre3;

import static tk.glucodata.Log.doLog;
import static tk.glucodata.Natives.getlibreAccountIDnumber;
import static tk.glucodata.Natives.interpret3NFC2;
import static tk.glucodata.Log.showbytes;

import android.nfc.Tag;

import tk.glucodata.AlgNfcV;
import tk.glucodata.Applic;
import tk.glucodata.Libre3NfcSettings;
import tk.glucodata.Log;
import tk.glucodata.Natives;
import tk.glucodata.R;


public class NFC {


private static final String LOG_ID="NFC";
private static final int SOURCE_ACTIVATION = 0;
private static final int ESTABLISHED_ACTIVATION_FALLBACK = 1;
public static	long   	second(byte[] nfc1,Tag tag) {
	long nowsec=(long)Math.round(System.currentTimeMillis()/1000.0);
//	long nowsec=Natives.getLibre3secs(nfc1);
//	if(nowsec==0L) return 0L;
	long accountId=getlibreAccountIDnumber();
	{if(doLog) {Log.i(LOG_ID,"accountId="+accountId);};};
	byte[] metcrc=new byte[10];// 8C 42 86 62 8D 6D 41 1F BC 93
	final int activationResult=Natives.startTimeIDsum(metcrc, nowsec, accountId);
	if(activationResult == ESTABLISHED_ACTIVATION_FALLBACK) {
		Applic.Toaster(R.string.libre3_activation_legacy_fallback);
		}
	else if(activationResult != SOURCE_ACTIVATION) {
		Log.e(LOG_ID, "startTimeIDsum failed");
		return 0L;
		}
	{if(doLog){showbytes("After startTimeIDsum",metcrc);};}
	final byte commandByte = Libre3NfcSettings.getCommandByte(nfc1);
	final byte[] secstart={(byte)0x02,commandByte,(byte)0x7A};
//		02 A8 7A
//activate	02 A0 7A
	byte[] command = new byte[secstart.length + metcrc.length];
        System.arraycopy(secstart, 0, command, 0, secstart.length);
        System.arraycopy(metcrc, 0, command, secstart.length, metcrc.length);
	{if(doLog){showbytes("NFC command2: ",command);};}
        var second= AlgNfcV.wholenfccmd(tag,command);
	return interpret3NFC2(nfc1,second,nowsec);
	}


}
