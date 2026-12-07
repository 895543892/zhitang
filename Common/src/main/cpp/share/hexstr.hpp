/*      This file is part of Zhitang (知糖), a proprietary Android CGM application.   */
/*      Copyright (c) zkcarl. All rights reserved.                                   */
/*                                                                                   */
#pragma once
#include <stdio.h>
#include "inout.hpp"
class hexstr {
char *strbuf;
int len;
public:
	hexstr(const uint8_t *ar ,const int arlen): strbuf(new char[arlen*2+1]) {
                int uitlen=0;
                for(int i=0;i<arlen;i++) {
                        uitlen+=sprintf(strbuf+uitlen,"%02X",ar[i]);
                        }
		strbuf[uitlen]='\0';
		len=uitlen;
		}
    template <typename T> hexstr(const T *data):hexstr(reinterpret_cast<const uint8_t *>(data),sizeof(T)) { }
    template <typename T> hexstr(const T &data):hexstr(&data) { }
	hexstr(const data_t *data):hexstr((const uint8_t*)data->data(),data->size()) {
		}
	~hexstr() {
		delete[] strbuf;
		}
const char *str() const {	
	return strbuf;
	}
int size() const {
	return len;
	}
	};
