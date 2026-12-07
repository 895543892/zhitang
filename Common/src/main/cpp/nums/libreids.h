/*      This file is part of Zhitang (知糖), a proprietary Android CGM application.   */
/*      Copyright (c) zkcarl. All rights reserved.                                   */
/*                                                                                   */
#pragma once
#include <cstdint>
struct Libreids {
	int32_t nr;
	int32_t reserved:31;
	bool modified:1;
	};

