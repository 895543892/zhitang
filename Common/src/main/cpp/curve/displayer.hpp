/*      This file is part of Zhitang (知糖), a proprietary Android CGM application.   */
/*      Copyright (c) zkcarl. All rights reserved.                                   */
/*                                                                                   */
#pragma once
struct NVGcontext;
class Displayer {
 public:
 virtual int display(NVGcontext* avg)=0; 
 virtual ~Displayer(){};
};

