/*      This file is part of Zhitang (知糖), a proprietary Android CGM application.   */
/*      Copyright (c) zkcarl. All rights reserved.                                   */
/*                                                                                   */
#ifndef GROUPTYPE_H
#define GROUPTYPE_H
#if __cplusplus < 201703L
#define cpluspluschange
#pragma push_macro("__cplusplus")
#undef __cplusplus  
#define __cplusplus  201703L
#endif // _cplusplus 

#include <string_view>

#ifdef cpluspluschange
#pragma pop_macro("__cplusplus")
#undef cpluspluschange
#endif

#define Pragmessage(x) _Pragma (#x)
#define  message(x)  Pragmessage(message #x)

#ifdef ARRAY_VIEW1D
using Grouptype= array_view1d<const uint32_t>;
#warning use array_view1d
#else
#ifdef EXPERIMENTAL
message("std::experimental::basic_string_view")  

using Grouptype= std::experimental::basic_string_view<const uint32_t>;
#else
//#warning use  basic_string_view
using Grouptype= std::basic_string_view<const uint32_t>;
#endif // EXPERIMENTAL
#endif //ARRAY_VIEW1D
#endif // GROUPTYPE_H
