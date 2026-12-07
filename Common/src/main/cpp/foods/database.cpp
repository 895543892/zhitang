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
/*
	const HierarchyT *hi=nuts.gethierarchy();
	auto ro=hi->root();
	for(auto el:ro) {
		hi->printhier(cout,el,0);
		}*/

	std::vector<uint32_t> vect;
	nuts.matches(vect,argv[1]);
//	std::vector<uint32_t> vect;
//	nuts.matches(vecttus,vect,argv[2]);
//	for(int i=0;i<nuts.compnr();i++) cout<<nuts.complabel(i)<<" "<<nuts.compunit(i)<<std::endl;

	for(auto v:vect) {
		cout<<nuts.foodlabel(v)<<endl;
		const int32_t *comps =reinterpret_cast<const int32_t *>(nuts.getcomponents(v)) ;
		for(int i=0;i<nuts.compnr();i++) {
			int32_t co=comps[i];
			if(co==-1)
				continue;
			cout<<nuts.complabel(i)<<" ";
			switch(co) {
				case -2:cout<<"unknown"<<endl;break;
				case -3:cout<<"trace amounts"<<endl;break;
				default: double val=co/1000.0;
				cout<<val<<" "<<nuts.compunit(i)<<std::endl;break;
				};
			}
		}

}

