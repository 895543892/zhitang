/*      This file is part of Zhitang (知糖), a proprietary Android CGM application.   */
/*      Copyright (c) zkcarl. All rights reserved.                                   */
/*                                                                                   */
#pragma once
#include <jni.h>
#include <vector>
struct jniHistory;
struct GlucoseValue;
#include "glucose.hpp"
struct scandata;
#include "scanstate.hpp"
struct jniHistory:std::vector<GlucoseValue*> {
	const GlucoseValue &get(int i) const {return *operator[](i);}
	}; /*How to use a forward declaration in libre2.h without mentioning vector?*/
struct AlgorithmResults {
    const jniHistory *hist;
    const GlucoseNow *glu;
/*    const int trendArrow;
    const float rateOfChange;
    */
     const int alarm;
    const jboolean isActionable;
    const int esaMinutesToWait;
    const jboolean lsaDetected;
    bool inserted,removed;
    void setremoved(int rem) {
    	removed=rem;
    	}
    void setinserted(int ins) {
    	inserted=ins;
    	}

void showresults(FILE *stream,scandata *dat) const;
    const jniHistory &history() const {return *hist;}
   const GlucoseNow &currentglucose() const {
	return *glu;
	}
   const jboolean getlsaDetected() const {
   	return lsaDetected;
   	}
   int	trend() const {
	return glu->trendArrow;
	}
  float	RateOfChange() const {
    	return  glu->rateOfChange;
	}
~AlgorithmResults();
};

