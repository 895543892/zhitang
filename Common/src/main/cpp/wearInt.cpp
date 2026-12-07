#ifndef WEAROS
/*      This file is part of Zhitang (知糖), a proprietary Android CGM application.   */
/*      Copyright (c) zkcarl. All rights reserved.                                   */
/*                                                                                   */
#include <jni.h>

#include "fromjava.h"
#include "settings/settings.hpp"
#include "net/watchserver/getitems.hpp"

constexpr const int FUZZER=30;

extern "C" JNIEXPORT jboolean JNICALL fromjava(mkWearIntgraph)(JNIEnv *env, jclass thiz, jlong startin,jlong endin,jobject low,jobject within, jobject high) {
char *notused;
uint32_t start=startin/1000;
uint32_t end=endin/1000;
int duration=end-start;
int datnr=180;
int interval=duration/datnr;
LOGGER("start=%ud end=%ud duration=%d interval=%d\n",start,end,duration,interval);
	const auto targetlow=settings->data()->tlow;
	const auto targethigh=settings->data()->thigh;
 return getitems(notused,datnr,start,end,true, interval,[env,targetlow,targethigh,low,within,high](char *outiter,int datit, const ScanData *iter,const sensorname_t *sensorname,const time_t starttime) {
 	const static       jmethodID jadd=env->GetMethodID(env->FindClass("com/eveningoutpost/dexdrip/services/broadcastservice/models/GraphLine"),"add","(FF)V");
	const auto valuemgL=iter->getsputnik();
	const jobject jlist=(valuemgL<targetlow)?low:(valuemgL>targethigh?high:within);
	const float time= (float)((double)iter->gettime()/FUZZER);
	const float value= gconvert(valuemgL);
	LOGGER("add(%f,%f)\n",time,value);
	 env->CallVoidMethod(jlist,jadd,time,value);
	 return outiter;
	});
   }
#endif
