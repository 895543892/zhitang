/*      This file is part of Zhitang (知糖), a proprietary Android CGM application.   */
/*      Copyright (c) zkcarl. All rights reserved.                                   */
/*                                                                                   */
#pragma once
struct recdata {
	char *allbuf=nullptr;
	const char *start;
	int len;
/*	~recdata() {
                LOGGER("~recdata() %p\n",allbuf);
		delete[] allbuf;
		}*/
	const char *data() const {
		return start;
		}
	int size() const {
		return len;
		}
		
	};
