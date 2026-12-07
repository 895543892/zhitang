/*      This file is part of Zhitang (知糖), a proprietary Android CGM application.   */
/*      Copyright (c) zkcarl. All rights reserved.                                   */
/*                                                                                   */
#ifndef LOGGER
       #include <errno.h>
       #include <stdarg.h>
       #include <string.h>
#include <stdio.h>
#define LOGGER(...)   fprintf(stderr,__VA_ARGS__)
#define LOGSTRING(...)   fprintf(stderr,__VA_ARGS__)
inline void lerror(const char *str) {
        LOGGER("%s: %s\n",(char *)str,strerror(errno));
        }
inline void flerror(const char* fmt, ...) {
	constexpr const int maxbuf=80;
	char buf[maxbuf];
        va_list args;
        va_start(args, fmt);
	vsnprintf(buf,maxbuf, fmt, args);
	va_end(args);
	LOGGER("%s: %s\n",buf,strerror(errno));
	}
#endif



