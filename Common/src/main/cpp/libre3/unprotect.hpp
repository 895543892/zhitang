/*      This file is part of Zhitang (知糖), a proprietary Android CGM application.   */
/*      Copyright (c) zkcarl. All rights reserved.                                   */
/*                                                                                   */
#pragma once
#include <unistd.h>
#include <sys/mman.h>

class Unprotect {
inline static const	auto pagesize=sysconf(_SC_PAGE_SIZE);
inline static const 	unsigned long above=~(pagesize-1);
void * const start;
const size_t psize ;
public:
template <class T>
 Unprotect(T *addre,int size=pagesize): Unprotect((void *)addre,size) {}
 Unprotect(void *addre,int size=pagesize): start((void *) ( (unsigned long)addre & above)), psize(((int8_t*)addre-(int8_t*)start+size+pagesize-1)&above) {
	mprotect(start, psize, PROT_READ | PROT_WRITE);
	}
bool destruct=true;
 ~Unprotect() {
 	if(destruct)
		mprotect(start, psize, PROT_READ|PROT_EXEC);
	}
};
