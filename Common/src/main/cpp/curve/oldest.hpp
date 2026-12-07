/*      This file is part of Zhitang (知糖), a proprietary Android CGM application.   */
/*      Copyright (c) zkcarl. All rights reserved.                                   */
/*                                                                                   */
#pragma once
#include "nums/numdata.hpp"

extern vector<NumDisplay*> numdatas;
//extern NumIter<Num> *numiters;
inline void setpageoldest(const int i,const Num * const el) {
	appcurve.extrums[i].first=el;
	}
inline const Num *getpageoldest(const int i) {
	return appcurve.extrums[i].first;
	}
inline void setpagenewest(const int i,const Num *const el) {
       appcurve.extrums[i].second=el;
	}
inline const Num *getpagenewest(const int i) {
	return  appcurve.extrums[i].second;
	}

