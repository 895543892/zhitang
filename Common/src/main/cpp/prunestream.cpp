/*      This file is part of Zhitang (知糖), a proprietary Android CGM application.   */
/*      Copyright (c) zkcarl. All rights reserved.                                   */
/*                                                                                   */
#include "SensorGlucoseData.hpp"


void SensorGlucoseData::prunestream() { 
	struct ScanData *pollsdata=polls.data();
	struct ScanData *scansdata=scans.data();
	int len=pollcount();
	int scount=scancount();
	LOGGER("prunestream %d\n",len);
	for(int i=len-2;i>=0;i--) {
		if(pollsdata[i].t>pollsdata[i+1].t) {
#ifndef NOLOG
			time_t tim=pollsdata[i].t;
			LOGGER("%d's wrong stream wrong: id=%d %.1f %s",i,pollsdata[i].id,pollsdata[i].getmgdL()/convfactordL,ctime(&tim));
#endif
			if(i<scount&&scansdata[i].t==0&&scansdata[i].id==0) {
				if((i==(scount-1)||pollsdata[i].t<scansdata[i+1].t)&&(i==0||pollsdata[i].t>scansdata[i-1].t)) {
					LOGSTRING("move to scans\n");
					scansdata[i]=pollsdata[i];
					}
				}
		      pollsdata[i]={.t=pollsdata[i+1].t-45,.id=pollsdata[i+1].id-1,.g=0};
		       LOGGER("changed to id=%d %.1f %s",pollsdata[i].id,pollsdata[i].getmgdL()/convfactordL,ctime(&tim));
			}
		}
	}
void SensorGlucoseData::prunescans() { 
	struct ScanData *scansdata=scans.data();
	int iter=scancount()-1;
	for(;iter>=0&&!scansdata[iter].t;--iter) 
		;
	getinfo()->scancount=iter+1;
	for(int i=iter-1;i>=0;i--) {
		if(!scansdata[i].t) {
			scansdata[i].t=scansdata[i+1].t-1;
			scansdata[i].id=scansdata[i+1].id-1;
			scansdata[i].g=0;
			}
		}
	}

void SensorGlucoseData::prunescansonly() { 
	struct ScanData *scansdata=scans.data();
	struct ScanData *pollsdata=polls.data();
	int scountmin=scancount()-1;
	for(int i=scountmin;i>=0;i--) {
		if(!scansdata[i].t) {
			if(pollsdata[i].valid()&&(i==scountmin||pollsdata[i].t<scansdata[i+1].t)&&(i==0||pollsdata[i].t>scansdata[i-1].t)) {
				LOGSTRING("move to scans\n");
				scansdata[i]=pollsdata[i];
				}
			else {
				if(i==scountmin) {
					--scountmin;
					}
				else {
					scansdata[i].t=scansdata[i+1].t-1;
					scansdata[i].id=scansdata[i+1].id-1;
					scansdata[i].g=0;
					}
				}
		}
	}
   getinfo()->scancount=scountmin+1;
	}
void SensorGlucoseData::prunedata() {
	if(scancount()>0) {
		if(pollcount()) {
			prunestream();
			prunescans();
			}
		else {
				if(polls.size()>=scans.size()) 
					prunescansonly();
				else
					prunescans();
			}
		}
	}
