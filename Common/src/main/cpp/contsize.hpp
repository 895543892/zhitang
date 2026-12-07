/*      This file is part of Zhitang (知糖), a proprietary Android CGM application.   */
/*      Copyright (c) zkcarl. All rights reserved.                                   */
/*                                                                                   */
#pragma once

template <class C> 
constexpr auto contsize(const C& c) -> decltype(c.size())
{
//   	LOGGER("contsize: container %s\n",c.data());
    return c.size();
}
template <class C> 
constexpr auto contsize(const C* c) -> decltype(c->size())
{
//   	LOGGER("contsize: container %s\n",c.data());
    return c->size();
}
template <class T, std::size_t N>
constexpr std::size_t contsize(const T (&array)[N]) noexcept
{
//LOGGER("contsize: const array %s\n",array);
    return N;
}
template <class T, std::size_t N>
constexpr std::size_t contsize(T (&array)[N]) noexcept
{
    return N;
}


