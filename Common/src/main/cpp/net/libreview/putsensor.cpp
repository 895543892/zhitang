/*      This file is part of Zhitang (知糖), a proprietary Android CGM application.   */
/*      Copyright (c) zkcarl. All rights reserved.                                   */
/*                                                                                   */
#include <jni.h>
#include <cstdio>
#include <cstring>
#include "settings/settings.hpp"
#include "settings/mixpass.hpp"

jbyteArray  getlibre3puttext(JNIEnv *env, const char *sensorname) {
	LOGGER("getlibre3puttext(%s)\n",sensorname);
static const char puttextstart[]=R"({
  "DateOfBirth": "%d",
  "DomainData": "{\n \"activeSensor\" : \"%s\"\n}",
  "FirstName": "%s",
  "GuardianFirstName": "%s",
  "GuardianLastName": "%s",
  "LastName": "%s",
  "UserToken": ")";
static const char puttextend[]=R"(",
  "Domain": "Libreview",
  "GatewayType": "FSLibreLink3.Android"
})";

const int tokenlen=settings->data()->tokensize3;
char puttext[512+tokenlen];
int endpos=sprintf(puttext,puttextstart,
		settings->data()->DateOfBirth,sensorname,
		getFirstName().data(),
		getGuardianFirstName().data(),
		getGuardianLastName().data(),
		getLastName().data());
	memcpy(puttext+endpos,settings->data()->libreviewUserToken3,tokenlen);
	endpos+=tokenlen;
	int endlen=sizeof(puttextend)-1;
	memcpy(puttext+endpos,puttextend,endlen);
	endpos+=endlen;
	logwriter(puttext,endpos);
	jbyteArray uit=env->NewByteArray(endpos);
        env->SetByteArrayRegion(uit, 0, endpos,(const jbyte *)puttext);
	return uit;
	}
#ifdef NOLOG
#define EXTRA 50
#else
#define EXTRA 0
#endif
jbyteArray getlibre2puttext(JNIEnv *env, const char *sensorname) {
	LOGGER("getlibre2puttext(%s)\n",sensorname);
	static constexpr const char putlibre2start[]=R"({"DomainData":"{\"activeSensor\":\"%s\"}","UserToken":")";
	static constexpr const char putlibre2end[]=R"(","Domain":"Libreview","GatewayType":"FSLibreLink.Android"})";

	const int tokenlen=settings->data()->tokensize;
	char puttext[sizeof(putlibre2start)+ sizeof(putlibre2end)+tokenlen+16-1+EXTRA];
	int endpos=sprintf(puttext, putlibre2start,sensorname);
	memcpy(puttext+endpos,settings->data()->libreviewUserToken,tokenlen);
	endpos+=tokenlen;
	constexpr const int endlen=sizeof(putlibre2end)-1;
	memcpy(puttext+endpos, putlibre2end,endlen);
	endpos+=endlen;
	logwriter(puttext,endpos);
	jbyteArray uit=env->NewByteArray(endpos);
        env->SetByteArrayRegion(uit, 0, endpos,(const jbyte *)puttext);
	return uit;
	}
