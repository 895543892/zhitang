/*      This file is part of Zhitang (知糖), a proprietary Android CGM application.   */
/*      Copyright (c) zkcarl. All rights reserved.                                   */
/*                                                                                   */
#pragma once

#define curveNID NID_X9_62_prime256v1
typedef struct bignum_st BIGNUM;
typedef struct ec_point_st EC_POINT;
inline const EC_GROUP* getgroup() {
	static const EC_GROUP* ec_group = EC_GROUP_new_by_curve_name(curveNID);
	return ec_group;
	}
struct Point {
   EC_POINT* data;
   Point(): data(EC_POINT_new(getgroup())) { }
explicit   Point(EC_POINT* in):data(in) {}
   Point(const Point &in):data(EC_POINT_dup(in,getgroup())) { }
   Point(Point &&in) {
   	std::swap(in.data,data);
   	}
static const Point getconst(const EC_POINT* in) {
	return Point(const_cast<EC_POINT*>(in));
	}
operator EC_POINT*() {
	return data;
	}
operator const EC_POINT*() const {
	return data;
	}
     ~Point() {
	EC_POINT_free(data);
     	}
    };
template <typename BN>
struct GenNumber {
static_assert(std::is_same<const BN,const BIGNUM>::value);
   BN* data;
   GenNumber(): data(BN_new()) {
   	};
 explicit   GenNumber(BN* in): data(in) { };
   GenNumber(const GenNumber &in): data(BN_dup(in)) { };
   GenNumber(GenNumber &&in) {
   	std::swap(in.data,data);
	}

operator BN*() {
	return data;
	}
operator const BN*() const {
	return data;
	}
   ~GenNumber(){
	   BN_free(const_cast<BIGNUM*>(data));
	};
   };
typedef GenNumber<BIGNUM> Number;
typedef GenNumber<const BIGNUM> ConstNumber;
