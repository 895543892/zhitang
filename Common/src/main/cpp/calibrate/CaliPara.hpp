/*      This file is part of Zhitang (知糖), a proprietary Android CGM application.   */
/*      Copyright (c) zkcarl. All rights reserved.                                   */
/*                                                                                   */
#include <stdint.h>
#include "settings/float_t.hpp"

#pragma once
struct CaliPara {
    uint32_t time;
    float32_t weight;
    float64_t  a;
    float64_t  b;
//    CaliPara(uint32_t time,float64_t a, float64_t b):time(time),a(a),b(b) {}
    };
