/*      This file is part of Zhitang (知糖), a proprietary Android CGM application.   */
/*      Copyright (c) zkcarl. All rights reserved.                                   */
/*                                                                                   */
#pragma once
#include <algorithm>
#include <math.h>
#include <numeric>
#include <span>
#include <string_view>
#ifndef LOGGERN
#include "logs.hpp"
#endif
constexpr inline auto square(const auto x) { return x * x; }
template <typename Cont>
auto getNumeratorA(const Cont &w, const Cont &x, const Cont &y, const int nr) {
  const int n1 = nr - 1;
  long double res{};
  for (int i = 0; i < n1; ++i) {
    const auto xi = x[i];
    const auto yi = y[i];
    long double term{};
    for (int j = i + 1; j < nr; ++j) {
      term += w[j] * (xi - x[j]) * (yi - y[j]);
    }
    res += w[i] * term;
  }
  return res;
}
template <typename Cont>
auto getDenominatorA(const Cont &w, const Cont &x, const int nr) {
  const int n1 = nr - 1;
  long double res{};
  for (int i = 0; i < n1; ++i) {
    long double term{};
    const auto xi = x[i];
    for (int j = i + 1; j < nr; ++j) {
      term += w[j] * square(xi - x[j]);
    }
    res += w[i] * term;
  }
  return res;
}
template <typename Cont> auto getA(Cont &w, Cont &x, Cont &y, int nr) {
  return getNumeratorA(w, x, y, nr) / getDenominatorA(w, x, nr);
}

template <typename Cont>
auto getNumeratorB(const Cont &w, const Cont &x, const Cont &y, const int nr) {
  const int n1 = nr - 1;
  long double res{};
  for (int i = 0; i < n1; ++i) {
    const auto xi = x[i];
    const auto yi = y[i];
    long double term{};
    for (int j = i + 1; j < nr; ++j) {
      term += w[j] * (xi - x[j]) * (xi * y[j] - x[j] * yi);
    }
    res += w[i] * term;
  }
  return res;
}

template <typename Cont>
auto getDenominatorB(const Cont &w, const Cont &x, const int nr) {
  const int n1 = nr - 1;
  long double res{};
  for (int i = 0; i < n1; ++i) {
    long double term{};
    const auto xi = x[i];
    for (int j = i + 1; j < nr; ++j) {
      term += w[j] * square(xi - x[j]);
    }
    res += w[i] * term;
  }
  return res;
}
template <typename Cont> auto getB(Cont &w, Cont &x, Cont &y, int nr) {
  return getNumeratorB(w, x, y, nr) / getDenominatorB(w, x, nr);
}

/*constexpr double moderateA(double a,int n,double mod) {
    return (n*a + mod)/(n + mod);
    } */
constexpr double moderateA(double a, double n, double mod) {
  return a - (a - 1) * exp(-(n / mod));
}
/*
constexpr double moderateB(double b,int n,double mod) {
return b*n/(n+mod);
} */
constexpr double moderateB(double b, double n, double mod) {
  return b * (1.0 - exp(-n / mod));
}
template <typename Cont> auto distance(Cont &w, Cont &x, Cont &y, int nr) {
  long double tot{};
  for (int i = 0; i < nr; ++i) {
    tot += w[i] * (y[i] - x[i]);
  }
  return tot;
}
template <typename Cont>
inline static void printvector(std::string_view name, Cont &x) {
#ifndef NOLOG
  constexpr const int maxbuf = 1024;
  int index = 0;
  char buf[maxbuf];
  index += snprintf(buf + index, maxbuf - index, "%s= ", name.data());
  for (auto el : x) {
    index += snprintf(buf + index, maxbuf - index, "%.2f ", el);
  }
  LOGGERN(buf, index);
#endif
}

template <typename DT> inline auto valid(DT &el) { return el.valid(); }

template <typename DT> inline auto getmgdL(DT &el) { return el.getmgdL(); }

inline auto valid(double el) { return true; }

inline auto getmgdL(double el) { return el; }
template <typename Cont>
inline std::pair<long double, int> mean_mgdL(Cont &data) {
  double long sum{};
  int count{};
  for (const auto &el : data) {
    if (valid(el)) {
      ++count;
      sum += getmgdL(el);
    }
  }
  return {sum / count, count};
}

template <typename Cont>
inline long double variance_mgdL(long double mean, int countMin1, Cont &data) {
  double long sum{};
  for (const auto &el : data) {
    if (valid(el)) {
      sum += square(getmgdL(el) - mean);
    }
  }
  return sum / countMin1;
}
template <typename Cont>
inline long double sd_mgdL(long double mean, int countMin1, Cont &data) {
  return sqrt(variance_mgdL(mean, countMin1, data));
}
