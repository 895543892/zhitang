#pragma once
/*      This file is part of Zhitang (知糖), a proprietary Android CGM application.   */
/*      Copyright (c) zkcarl. All rights reserved.                                   */
/*                                                                                   */
//#define USE_HEBREW 1
//#define USE_RUSSIAN 1
//#define SPANISH 1
#define quotes(x) #x
#undef NDEBUG
#ifndef NDK_DEBUG
#define NDEBUG 1
#endif


//#define DATALIB 1


#define HASP1 1
#define CARRY_LIBS 1
#define NEWUS 1

#ifndef APPSUFFIX
#define APPSUFFIX ""
#endif

#ifdef APPID 
	#define BASEDIR "/data/data/" APPID APPSUFFIX "/files"
#else
	#ifndef BASEDIR
		#if RELEASEDIR==1
			#define BASEDIR "/data/data/com.zkcarl.zhitang/files"
		#else
			#ifdef INSDCARD
			#define BASEDIR "/sdcard/glucodata/"
			#else
			#define BASEDIR "/data/data/com.zkcarl.zhitang.debug/files"
			#endif
		#endif
	#endif
#endif
#define FILESDIR BASEDIR
//#define CHANGECODE=1
#define REALPATH 1


#if defined(NEWUS) 
	#ifdef ALWAYSPATH 
	#define NEEDSPATH 1
	#endif
#endif

#if defined(LIBRE3)
#define NEEDSPATH 1
#endif
//#ifndef NOLOG
//#define SIHISTORY 1
//#endif
#ifdef WEAROS
//#define DONTTALK 1
#endif

//#define DONTTALK false 
#define NOTCHINESE 1
#define USE_PROCESS 1
//#define ENCRYPTMESSAGES 1

//#define ADD_ConnectDecodeResult

#define MENUARROWS 1
#define PERCENTILES 1

#define USE_RUSSIAN 1 
#ifndef ZHITANG_APP
#define DONTTALK  
#endif
