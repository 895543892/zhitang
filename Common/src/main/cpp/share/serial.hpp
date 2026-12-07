/*      This file is part of Zhitang (知糖), a proprietary Android CGM application.   */
/*      Copyright (c) zkcarl. All rights reserved.                                   */
/*                                                                                   */
#ifndef SERIAL_H
#define SERIAL_H
#include <string_view>
#include <string>
#include <array>


extern std::string getserial(int fam, const unsigned char *byte) ;
extern std::array<unsigned char,8> unserial(const char * const str) ;

inline  unsigned char unalf(char ch) {
// 0123456789 A CDEFGH JKLMN PQR TUVWXYZ;
	ch=toupper(ch);
	if(ch=='B')
		ch='8';
	if(ch=='I')
		ch='1';
	if(ch=='O')
		ch='0';
	if(ch=='S')
		ch='5';
	if(ch<='9')	
		return ch-'0';
	if(ch=='A')
		return 10;
	if(ch<='H')
		return ch-'A'+9;
	if(ch<='N')
		return ch-'A'+8;
	if(ch<='R')
		return ch-'A'+7;
	return ch-'A'+6;
	}
#endif
