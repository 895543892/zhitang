/*      This file is part of Zhitang (知糖), a proprietary Android CGM application.   */
/*      Copyright (c) zkcarl. All rights reserved.                                   */
/*                                                                                   */
#include <stdint.h>
#include <stdio.h>
struct RequestData {
        int8_t kind[2];
        int8_t arg;
        int32_t from;
        } __attribute__ ((packed));
struct ControlHistory:RequestData {
	ControlHistory(int8_t arg,int32_t from): RequestData({{1,0},arg,from}) {}
        };
struct ClinicalControl:RequestData {
	ClinicalControl(int8_t arg,int32_t from): RequestData({{1,1},arg,from}) {}
        };

extern withres(int get);
void test(int arg,int from) {
        ClinicalControl con(arg,from);
	return kind[0
	}
/*
int main() {
	test(4,5);
	}*/
