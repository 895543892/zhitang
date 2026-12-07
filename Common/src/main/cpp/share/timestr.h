/*      This file is part of Zhitang (知糖), a proprietary Android CGM application.   */
/*      Copyright (c) zkcarl. All rights reserved.                                   */
/*                                                                                   */
#include <time.h>
inline constexpr int timestrlen=19;
extern int    timestr(char *buf,time_t tim=time(nullptr));
