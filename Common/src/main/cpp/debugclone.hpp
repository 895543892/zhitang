/*      This file is part of Zhitang (知糖), a proprietary Android CGM application.   */
/*      Copyright (c) zkcarl. All rights reserved.                                   */
/*                                                                                   */
#pragma once
#ifdef NDEBUGCLONE
#define debugclone() 
#else
extern
#ifdef __cplusplus
 "C" 
#endif
 pid_t debugclone(bool val=false,int version=2) ;
class usedebug {
public:
pid_t pid;
    usedebug(bool val=false,int version=2): pid(debugclone(val,version)){
    }
};

#if defined(__aarch64__) 
#define archname "arm64"
#elif defined(__arm__) 
#define archname "thumbv7a"
#elif defined(__x86_64__) 
#define archname R"(x86_64)"
#elif defined(__i386__)
#define archname "i386"
#else
#define debugclone() 
#endif



#endif
