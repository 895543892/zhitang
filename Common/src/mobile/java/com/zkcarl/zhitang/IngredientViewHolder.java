/*      This file is part of Zhitang (知糖), a proprietary Android CGM application.   */
/*      Copyright (c) zkcarl. All rights reserved.                                   */
/*                                                                                   */
package com.zkcarl.zhitang;

import android.view.View;

import androidx.recyclerview.widget.RecyclerView;


public class IngredientViewHolder extends RecyclerView.ViewHolder {

    public IngredientViewHolder(View view, Meal.IngredientViewAdapter adapt) {
       super(view);
       view.setOnClickListener(v -> {
           var pos=getAbsoluteAdapterPosition();
           var res=adapt.results;
           adapt.ingrindex.cons.accept(res==null?pos:res[pos]);
           });
    }

}

