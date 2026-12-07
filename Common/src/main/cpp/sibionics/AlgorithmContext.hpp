#ifdef SIBIONICS
/*      This file is part of Zhitang (知糖), a proprietary Android CGM application.   */
/*      Copyright (c) zkcarl. All rights reserved.                                   */
/*                                                                                   */
#pragma once
#include <jni.h>
struct AlgorithmContext {
    int currentWarning;
    int glucoseWarning;
    double ig_data;
    jlong mNativeContext;
    int ig_trend;
    int temperatureWarning;
    };
#endif
