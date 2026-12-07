/*      This file is part of Zhitang (知糖), a proprietary Android CGM application.   */
/*      Copyright (c) zkcarl. All rights reserved.                                   */
/*                                                                                   */
#include <iostream>
#include  <cmath>
#include <string>
#include <vector>
#include "database.hpp"
int main(int argc,char **argv) {
Nutrients nuts;

int nr=nuts.compnr();
for(int i=0;i<nr;i++)
	cout<<nuts.complabel(i)<<" "<<nuts.compunit(i)<<endl;
}

