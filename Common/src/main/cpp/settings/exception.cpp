/*      This file is part of Zhitang (知糖), a proprietary Android CGM application.   */
/*      Copyright (c) zkcarl. All rights reserved.                                   */
/*                                                                                   */
#include <jni.h>
#include "logs.hpp"
void thrownull(JNIEnv * env,const char *message) {
	LOGGER("nullptr %s\n",message);
#ifdef JUGGLUCO_APP
	jclass newExcCls = env->FindClass("java/lang/NullPointerException");
	if(newExcCls == NULL) {
		return;
		}
	env->ThrowNew(newExcCls, message);
#endif
	}
