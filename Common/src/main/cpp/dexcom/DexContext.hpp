/*      This file is part of Zhitang (知糖), a proprietary Android CGM application.   */
/*      Copyright (c) zkcarl. All rights reserved.                                   */
/*                                                                                   */
#ifdef DEXCOM
#pragma once
#include "ecJPake.hpp"
class SensorGlucoseData;
struct DexContext {
   BIGNUM *pin;
   KeyPair key[2];
   PCert certs[3];
public:
explicit    DexContext(SensorGlucoseData *sens);
    ~DexContext();
};
#endif
