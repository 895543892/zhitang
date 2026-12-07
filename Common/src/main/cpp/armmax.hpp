/*      This file is part of Zhitang (知糖), a proprietary Android CGM application.   */
/*      Copyright (c) zkcarl. All rights reserved.                                   */
/*                                                                                   */
constexpr const int armmax=std::max({
#ifdef __ARM_NR_BASE
 __ARM_NR_BASE,
#endif
#ifdef __ARM_NR_breakpoint
 __ARM_NR_breakpoint,
#endif
#ifdef __ARM_NR_cacheflush
 __ARM_NR_cacheflush,
#endif
#ifdef __ARM_NR_usr26
 __ARM_NR_usr26,
#endif
#ifdef __ARM_NR_usr32
 __ARM_NR_usr32,
#endif
#ifdef __ARM_NR_set_tls
 __ARM_NR_set_tls,
#endif
#ifdef __ARM_NR_get_tls
 __ARM_NR_get_tls,
#endif
0})+1-__ARM_NR_BASE;
