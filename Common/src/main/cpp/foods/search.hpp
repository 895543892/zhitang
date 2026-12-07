/*      This file is part of Zhitang (知糖), a proprietary Android CGM application.   */
/*      Copyright (c) zkcarl. All rights reserved.                                   */
/*                                                                                   */
#ifndef SEARCH_H
#define SEARCH_H
#include <regex>
#include <algorithm>
#include "logs.hpp"
template <class InputIt, class OutputIt, class Reg,typename LABEL> OutputIt matches(InputIt first,InputIt last,OutputIt res,const Reg &match, LABEL label) {
    try {
        std::regex zoek(match, std::regex_constants::icase);
        return std::copy_if(first,last, res, [&zoek,label](int el){return std::regex_search(label(el),label(el+1),zoek);} );
        }
    catch (const std::regex_error& e) {
        LOGGER( "exception std::regex %s\n", e.what());
        return res;    
        }
    }
/*
template <class Input, class Output, class Reg,typename LABEL>  auto matches(Input &inp,Output &res,const Reg &match,LABEL label ) {
    return  matches(begin(inp),end(inp),back_inserter(res),match,label);
    }
*/
#include "nummer.hpp"
template <typename Ret,typename Mat,typename LABEL> 
auto matches(int mini,int maxi,Ret got,const Mat &reg,LABEL label) {
    return matches(nummer(mini),nummer(maxi),got,reg ,label);
    }
#endif
