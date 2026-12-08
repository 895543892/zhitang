#ifndef WEAROS
/*      This file is part of Zhitang (知糖), a proprietary Android CGM application.   */
/*      Copyright (c) zkcarl. All rights reserved.                                   */
/*                                                                                   */
#include <jni.h>

#include "fromjava.h"

// WatchDrip graph path removed; JNI kept as a no-op for binary compatibility.
extern "C" JNIEXPORT jboolean JNICALL fromjava(mkWearIntgraph)(
        JNIEnv *, jclass, jlong, jlong, jobject, jobject, jobject) {
    return JNI_FALSE;
}
#endif
