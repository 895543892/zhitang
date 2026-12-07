/*      This file is part of Zhitang (知糖), a proprietary Android CGM application.   */
/*      Copyright (c) zkcarl. All rights reserved.                                   */
/*                                                                                   */
#ifndef ALG_H
#define ALG_H
#include <stdint.h>
#include <iostream>
    #include <sys/types.h>
       #include <sys/stat.h>
       #include <fcntl.h>
    #include <sys/mman.h>
  #include <string.h>
       #include <errno.h>
             #include <unistd.h>
//#include "history.h"
#include "logs.hpp"
#ifndef ANDROID__APP
#warning "ANDROID__APP not defined"
//#define  ANDROID__APP
#endif


#ifndef outf
#define outf(...) LOGGER(__VA_ARGS__)
#endif
#ifndef out
#define out(x) outf("%s\n",x)
#endif
using namespace std;
#endif
