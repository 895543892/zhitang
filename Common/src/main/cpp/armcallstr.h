/*      This file is part of Zhitang (知糖), a proprietary Android CGM application.   */
/*      Copyright (c) zkcarl. All rights reserved.                                   */
/*                                                                                   */
#ifdef __ARM_NR_BASE
armcallstr[__ARM_NR_BASE-__ARM_NR_BASE]="BASE";
#endif
#ifdef __ARM_NR_breakpoint
armcallstr[__ARM_NR_breakpoint-__ARM_NR_BASE]="breakpoint";
#endif
#ifdef __ARM_NR_cacheflush
armcallstr[__ARM_NR_cacheflush-__ARM_NR_BASE]="cacheflush";
#endif
#ifdef __ARM_NR_usr26
armcallstr[__ARM_NR_usr26-__ARM_NR_BASE]="usr26";
#endif
#ifdef __ARM_NR_usr32
armcallstr[__ARM_NR_usr32-__ARM_NR_BASE]="usr32";
#endif
#ifdef __ARM_NR_set_tls
armcallstr[__ARM_NR_set_tls-__ARM_NR_BASE]="set_tls";
#endif
#ifdef __ARM_NR_get_tls
armcallstr[__ARM_NR_get_tls-__ARM_NR_BASE]="get_tls";
#endif
