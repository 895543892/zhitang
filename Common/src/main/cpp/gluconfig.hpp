/*      This file is part of Zhitang (知糖), a proprietary Android CGM application.   */
/*      Copyright (c) zkcarl. All rights reserved.                                   */
/*                                                                                   */
#pragma once
constexpr int32_t glucoselowest=40;
constexpr int32_t glucoselowestmgL=400;
//constexpr int32_t glucosehighest=500;

inline bool glnearnull(float rate) {
	auto the=settings->data()->threshold;
//	return rate<.8f&&rate>-.8f;
	return fabsf(rate)<the;
	}
