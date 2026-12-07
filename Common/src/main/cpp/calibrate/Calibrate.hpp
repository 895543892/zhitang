/*      This file is part of Zhitang (知糖), a proprietary Android CGM application.   */
/*      Copyright (c) zkcarl. All rights reserved.                                   */
/*                                                                                   */
#pragma once
#include "calibrateValue.hpp"
#include "SensorGlucoseData.hpp"
class Calibrate {
    const CaliPara *cali;
   protected: 
    const bool past;
    const int nr;
    int iter;

    Calibrate(const SensorGlucoseData *sens): cali(sens->getinfo()->caliPara),past(settings->data()->CalibratePast),nr(sens->getinfo()->caliNr)
        {
        }
    public:
    int size() const {
        return nr;
        }
    double backvalue(uint32_t time,int mgdL) { 
        if(!past) {
            while(cali[iter].time>=time) {
                --iter;
                if(iter<0)
                    return NAN;
                }
             }
         else {
                if(iter<0)
                    return NAN;
                }
        return calibrateValue(cali[iter],time,mgdL);
        }
    double backvalue(const ScanData &el) { 
        return backvalue(el.gettime(),el.getmgdL());
        }
    double value(uint32_t time,int mgdL) { 
        if(!past) {
            if(cali[iter].time>=time)
                    return NAN;
            int it=iter+1;
            for(;it<nr&&cali[it].time<time;++it) {
                }
           iter=it-1;
           }
         else {
                if(iter<0)
                    return NAN;
                }
        return calibrateValue(cali[iter],time,mgdL);
        }
    double value(const ScanData &el) { 
        return value(el.gettime(),el.getmgdL());
        }

    };
class CalibrateForward: public Calibrate {
public:
CalibrateForward(const SensorGlucoseData *sens):Calibrate(sens) { 
    if(past)
        iter=nr-1;
     else
        iter=0;
    };
 };
class CalibrateBackward: public Calibrate {
public:
CalibrateBackward(const SensorGlucoseData *sens):Calibrate(sens) {
    iter=nr-1;
    }

};
