/*      This file is part of Zhitang (知糖), a proprietary Android CGM application.   */
/*      Copyright (c) zkcarl. All rights reserved.                                   */
/*                                                                                   */
#include <stdint.h>
/*
struct ingredient_t {
	int unit;
	int used;
	float carb;
	std::array<char,40> name;
	};
typedef std::array<ingredient_t,410> ingredients_t;
typedef std::array<char,20> ingredientunit_t;
typedef std::array<ingredientunit_t,40>  units_ingredient_t;
struct mealdata {
        uint32_t unitnr,ingredientnr;
        uint32_t mealnr;
        uint32_t mealindex;
	units_ingredient_t units;
	ingredients_t ingredients;
	struct meal {
		uint32_t ingr;
		union {
			float amount;
			uint32_t numindex;
			};
		};
	meal   meals[];





};
	*/
	#include "Meal.hpp"
#include <iostream>
using namespace std;
int main() {
cout<<"units:"<<offsetof(mealdata,units)<<endl;
cout<<"ingredients:"<<offsetof(mealdata,ingredients)<<endl;
cout<<"meals:"<<offsetof(mealdata,meals)<<endl;
cout<<"size="<<sizeof(mealdata)<<endl;
}
