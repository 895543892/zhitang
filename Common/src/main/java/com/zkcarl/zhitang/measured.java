/*      This file is part of Zhitang (知糖), a proprietary Android CGM application.   */
/*      Copyright (c) zkcarl. All rights reserved.                                   */
/*                                                                                   */
package com.zkcarl.zhitang;

import android.view.View;

@FunctionalInterface
public interface measured {
   //public int[]  measure(View view, int width, int height);
   public void measure(View view, int width, int height);
}
