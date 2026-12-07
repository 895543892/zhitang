/*      This file is part of Zhitang (知糖), a proprietary Android CGM application.   */
/*      Copyright (c) zkcarl. All rights reserved.                                   */
/*                                                                                   */
struct color_t {
	union {
		float rgba[4];
		struct {
			float r,g,b,a;
		};
	};
	};
