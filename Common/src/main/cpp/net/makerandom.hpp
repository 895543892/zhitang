/*      This file is part of Zhitang (知糖), a proprietary Android CGM application.   */
/*      Copyright (c) zkcarl. All rights reserved.                                   */
/*                                                                                   */
#pragma once
#if defined(__ANDROID_API__) && __ANDROID_API__ < 28
#include <stdlib.h>
#else
#include <sys/random.h>
#endif
#include "logs.hpp"

inline bool makerandom(void *buf,size_t len) {
	#if defined(__ANDROID_API__) && __ANDROID_API__ < 28
	arc4random_buf(buf,len);
	#else
      if(getrandom(buf, len, 0)!=len) {
       		lerror("getrandom");
		return false;
		}
	#endif
	return true;
	}
//template <class cl> inline bool makerandom(cl ) {
