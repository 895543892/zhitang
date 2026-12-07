/*      This file is part of Zhitang (知糖), a proprietary Android CGM application.   */
/*      Copyright (c) zkcarl. All rights reserved.                                   */
/*                                                                                   */
#pragma once
#include <cstdint>
#include <cstring>
template <int maxrecepts=10> struct BroadcastListeners {
	int8_t nr;
	char name[maxrecepts][100];
	void add(const char *n) {
		if(nr<maxrecepts) {
			++nr;
			}
		strcpy(name+nr-1,n);
		}
	const char *get(const int index) {
		return name[index];
		}
	int getmax() const {
		return maxrecepts;
		}
		/*
	void remove(int index) {
		memmove
		} */
	};

