/*      This file is part of Zhitang (知糖), a proprietary Android CGM application.   */
/*      Copyright (c) zkcarl. All rights reserved.                                   */
/*                                                                                   */
bool savehistory(const AlgorithmResults *res,time_t nutime,const nfcdata *nfcptr,SensorGlucoseData &save) {
		decltype(auto) gl=res->currentglucose();
		int gid=gl.getId();
		decltype(auto) reshist=res->history();
extern bool saveSputnik_PG2(const jniHistory &hist,time_t nutime,int nuid,const nfcdata  *nfcptr, SensorGlucoseData &save) ;
		saveSputnik_PG2(reshist,nutime,gid, nfcptr, save); 
		if(newnu<(nutime-60*3)) {
//			lastscan=nullptr;
			LOGGER("%s: newnu=%zd nutime=%zd\n",serial.data(),newnu,nutime);
			senso->finished=1;
			void setusedsensors() ;
			setusedsensors();
			}
		else {
			senso->finished=0;
			hist->saveglucose(data,newnu,gid,gl.getValue(),res->trend(),res->RateOfChange()); 
			auto last= hist->getScandata();
//			lastscan=&last.back();

			newstate->makelink();
			state->removefile();
			delete state;
			state=newstate;
			return {res,&last.back()};
			}

		}
