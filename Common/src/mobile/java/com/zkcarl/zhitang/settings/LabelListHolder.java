/*      This file is part of Zhitang (知糖), a proprietary Android CGM application.   */
/*      Copyright (c) zkcarl. All rights reserved.                                   */
/*                                                                                   */
package com.zkcarl.zhitang.settings;

import android.app.Activity;
import android.view.View;
import android.widget.TextView;
import android.widget.Toast;

import androidx.recyclerview.widget.RecyclerView;
import com.zkcarl.zhitang.MainActivity;
import com.zkcarl.zhitang.Natives;

import static com.zkcarl.zhitang.settings.Settings.float2string;

public class LabelListHolder extends RecyclerView.ViewHolder {

    public LabelListHolder(View view,LabelsClass set,Runnable onsave,View parent) {
        super(view);
       view.setOnClickListener(v -> {
		int pos=getAbsoluteAdapterPosition();

		set.mkchangelabel((MainActivity) v.getContext(),onsave,parent); //USE
		set.label.setText(set.labels.get(pos));
		if(set.garminwatch)
			set.labelprec.setText(float2string(Natives.getprec(pos)));
		set.labelweight.setText(float2string(Natives.getweight(pos)));
		   set.labelpos=pos;
		});

    }

}

