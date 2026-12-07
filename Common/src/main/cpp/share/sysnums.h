/*      This file is part of Zhitang (知糖), a proprietary Android CGM application.   */
/*      Copyright (c) zkcarl. All rights reserved.                                   */
/*                                                                                   */
#pragma once
#if defined(__aarch64__) 
#include "sysnums-arm64.h"
#elif defined(__arm__) 
#include "sysnums-arm.h"
#elif defined(__x86_64__) 
#elif defined(__i386__)
#else
#endif
