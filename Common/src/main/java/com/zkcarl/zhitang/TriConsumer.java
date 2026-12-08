/*      This file is part of Zhitang (知糖), a proprietary Android CGM application.   */
/*      Copyright (c) zkcarl. All rights reserved.                                   */
/*                                                                                   */
package com.zkcarl.zhitang;
@FunctionalInterface
public interface TriConsumer<T,U,V> {
    void accept(T t, U u,V v);

}
