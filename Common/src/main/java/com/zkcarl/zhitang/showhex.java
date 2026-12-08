/*      This file is part of Zhitang (知糖), a proprietary Android CGM application.   */
/*      Copyright (c) zkcarl. All rights reserved.                                   */
/*                                                                                   */
package com.zkcarl.zhitang;
final class showhex {

private static char  bchar(byte b) {
	return (char)(b>=0xA?(b-0xA+(byte)'A'):b+(byte)'0');
	}
public static char[] hexstr(final byte[] bytes,int start,int len) {
	char[] chars=new char[len*2];	
	for(int i=0;i<len;i++) {
		byte by=bytes[start+i];
		chars[i*2]=bchar((byte)((by>>4)&(byte)0xF));
		chars[i*2+1]=bchar((byte)(by&(byte)0xF));
		}
	return chars;
	}
	/*
public static void main(String args[]) {
	byte[] by={(byte)0x98,(byte)0xab,(byte)0xcd,(byte)0xef};	
	char[] ch=hexstr( by,0,4);
	System.out.println(ch);
	}
	*/
public static String showbytes(byte[] key) {
	return new String(showhex.hexstr(key, 0, key.length));
	}
}
