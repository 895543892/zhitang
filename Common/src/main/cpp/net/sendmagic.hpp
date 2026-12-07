/*      This file is part of Zhitang (知糖), a proprietary Android CGM application.   */
/*      Copyright (c) zkcarl. All rights reserved.                                   */
/*                                                                                   */
#include "sendmagicinit.h"
constexpr const unsigned char sendmagic[] = sendmagicinit;
extern std::array<unsigned char,sizeof(sendmagic)>  sendmagicspec;
