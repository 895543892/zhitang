/*      This file is part of Zhitang (知糖), a proprietary Android CGM application.   */
/*      Copyright (c) zkcarl. All rights reserved.                                   */
/*                                                                                   */
package com.zkcarl.zhitang;

@FunctionalInterface
public interface Placer {
    int[] place(Layout  lay, int width,int height);
}
