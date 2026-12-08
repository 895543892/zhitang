/*      This file is part of Zhitang (知糖), a proprietary Android CGM application.   */
/*      Copyright (c) zkcarl. All rights reserved.                                   */
/*                                                                                   */
package com.zkcarl.zhitang;

import android.view.View;

import androidx.recyclerview.widget.RecyclerView;


public class MealItemViewHolder extends RecyclerView.ViewHolder {
    public MealItemViewHolder(View view,Consptr itemsel) {
	
    super(view);
    view.setOnClickListener(v -> {
	itemsel.cons.accept(getAbsoluteAdapterPosition());
	});
    }

}

