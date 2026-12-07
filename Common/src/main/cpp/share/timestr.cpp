/*      This file is part of Zhitang (知糖), a proprietary Android CGM application.   */
/*      Copyright (c) zkcarl. All rights reserved.                                   */
/*                                                                                   */
#include <time.h>
#include <stdio.h>
#include <string.h>


int    timestr(char *buf,time_t tim) {
	struct tm tmbuf;	
	if(localtime_r(&tim,&tmbuf))
		return sprintf(buf,"%d-%02d-%02d-%02d:%02d:%02d",1900+tmbuf.tm_year,tmbuf.tm_mon+1,tmbuf.tm_mday,tmbuf.tm_hour,tmbuf.tm_min,tmbuf.tm_sec);
	else {
		const char fout[]="localtime-failed!!!";
		memcpy(buf,fout,sizeof(fout));
		return sizeof(fout)-1;
		}
    }
//    #define MAIN
#ifdef MAIN
#include <iostream>
#include <string.h>
using namespace std;
int main(void) {
    char buf[500];
	strcpy(buf+timestr(buf),"-raw.dat");
	cout<<buf<<endl;
    }
#endif
