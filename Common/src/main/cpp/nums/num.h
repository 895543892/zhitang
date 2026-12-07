/*      This file is part of Zhitang (知糖), a proprietary Android CGM application.   */
/*      Copyright (c) zkcarl. All rights reserved.                                   */
/*                                                                                   */
#include <stdint.h>
#pragma once
typedef float float32_t;
struct Num {
  uint32_t time;
  union {
      uint32_t mealptr;
      uint32_t librenr;
      struct {
        uint32_t calibration:31;
        bool exclude:1;
        };
      };
  float32_t value;
  uint32_t type;
 const uint32_t gettime() const {
     return time;
    };
  bool calibrator(int t) const {
        return t==type&&!exclude;
        }
  bool nearprevious() const {
        const Num *prev=this-1;
        return prev->type==type&&prev->value==value&&((time-prev->time)<3*60);
        }
  };
