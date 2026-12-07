/*      This file is part of Zhitang (知糖), a proprietary Android CGM application.   */
/*      Copyright (c) zkcarl. All rights reserved.                                   */
/*                                                                                   */
#include "maxsendtohost.h"

extern pid_t getTid();

#pragma once
struct mirrorstatus_t {
	struct {
		int sendmessage=-1;
		int runs=0;
		bool recv=false;
		void running(bool on) {
			if(on) {
				++runs;
				sendmessage=-1;
				recv=false;
				}
			else
				--runs;
			
			}
		} toblue[2];
	struct {
		pid_t tid=0;
		bool activereceivethread=false;
	 	bool ininterpret=false;
		bool ingetcom() {
			return tid!=0;
			}
		void running(bool on) {
			if(on) {
				tid=getTid();
				ininterpret=false;
				}
			else
				tid=0;
			};
		} receive;

	struct {
		bool running=false;
		bool locked=false;
		void start() {
			running=true;
			}
		void stop() {
			running=false;
			}
		} sender;
	};
extern mirrorstatus_t mirrorstatus[maxallhosts];
