/*      This file is part of Zhitang (知糖), a proprietary Android CGM application.   */
/*      Copyright (c) zkcarl. All rights reserved.                                   */
/*                                                                                   */
package com.zkcarl.zhitang.settings;

import android.app.Activity;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.TextView;

import java.util.ArrayList;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.zkcarl.zhitang.Applic;
import com.zkcarl.zhitang.Layout;
import com.zkcarl.zhitang.Log;
import com.zkcarl.zhitang.MainActivity;
import com.zkcarl.zhitang.Natives;
import com.zkcarl.zhitang.R;

import static android.view.View.INVISIBLE;
import static android.view.View.VISIBLE;
import static android.view.ViewGroup.LayoutParams.MATCH_PARENT;
import static com.zkcarl.zhitang.Applic.isWearable;
import static com.zkcarl.zhitang.MainActivity.poponback;
import static com.zkcarl.zhitang.MainActivity.setonback;
import static com.zkcarl.zhitang.Natives.canSendNumbers;
import static com.zkcarl.zhitang.RingTones.EnableControls;
import static com.zkcarl.zhitang.help.hidekeyboard;
import static com.zkcarl.zhitang.settings.Settings.hideSystemUI;
import static com.zkcarl.zhitang.settings.Settings.removeContentView;
import static com.zkcarl.zhitang.util.getbutton;
import static com.zkcarl.zhitang.util.getcheckbox;

public class LibreNumbers  {
private final static String LOG_ID="LibreNumbers";


static public class LibreNumberAdapter extends RecyclerView.Adapter<LibreNumberHolder> {
	ArrayList<String > 	labels=Natives.getLabels();

	ViewGroup layout;
	View sendnumbers;
	int night;

    LibreNumberAdapter(ViewGroup layout,View sendnumbers,int night) {
    	this.layout=layout;
    	this.sendnumbers=sendnumbers;
    	this.night=night;

    	}

    @NonNull
	@Override
    public LibreNumberHolder onCreateViewHolder(ViewGroup parent, int viewType) {
    	Button view=new Button( parent.getContext());

	view.setTransformationMethod(null);
   //     view.setTextSize(TypedValue.COMPLEX_UNIT_SP, 24f);
   if(!isWearable)
           view.setTextSize(TypedValue.COMPLEX_UNIT_PX,Applic.largefontsize);
	view.setLayoutParams(new ViewGroup.LayoutParams(  ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT));

        return new LibreNumberHolder(view,layout,sendnumbers,night);

    }

	@Override
	public void onBindViewHolder(final LibreNumberHolder holder, int pos) {
		TextView text=(TextView)holder.itemView;
		text.setText(labels.get(pos));
	    }
        @Override
        public int getItemCount() {
                return labels.size()-1;

        }

}





public static void    mklayout(Activity context, int night, CheckBox donum, int[] donothing, View parent) {
	parent.setVisibility(INVISIBLE);
	Button close = new Button(context);
	close.setText(R.string.closename);
	RecyclerView recycle = new RecyclerView(context);
	recycle.setHasFixedSize(true);
	GridLayoutManager lin=new GridLayoutManager(context,3);
	recycle.setLayoutManager(lin);
	var help=getbutton(context,R.string.helpname);

	var sendnumbers=getcheckbox(context,donum.getText().toString(),donum.isChecked());
	var remark=new TextView(context);
	if(!canSendNumbers(night)) {
		sendnumbers.setEnabled(false);
		remark.setText(R.string.libresetalllabels);
		}

	recycle.setLayoutParams(new ViewGroup.LayoutParams(   ViewGroup.LayoutParams.WRAP_CONTENT, ViewGroup.LayoutParams.MATCH_PARENT));
    final ViewGroup  librenumlayout=new Layout(context,(x,w,h)->{ hideSystemUI(); return new int[] {w,h}; },new View[] {recycle},new View[]{remark},new View[]{help,sendnumbers,close});

	librenumlayout.setPadding(MainActivity.systembarLeft,MainActivity.systembarTop,MainActivity.systembarRight,MainActivity.systembarBottom);
	var adapt = new LibreNumberAdapter(librenumlayout,sendnumbers,night);
	recycle.setAdapter(adapt);

	Runnable closerun=()-> {
		hidekeyboard(context);
		removeContentView(librenumlayout) ;
		final var checked= sendnumbers.isChecked();
		parent.setVisibility(VISIBLE);
		donothing[0]=2;
		donum.setChecked(checked);
		donothing[0]=0;
		};
    setonback(closerun);
    close.setOnClickListener(v->{
	    poponback();
    	   closerun.run();
    });

        librenumlayout.setBackgroundColor(Applic.backgroundcolor);
        context.addContentView(librenumlayout, new ViewGroup.LayoutParams(MATCH_PARENT, MATCH_PARENT));
	help.setOnClickListener(v->{
		EnableControls(librenumlayout,false);
		com.zkcarl.zhitang.help.help(context.getString(night==1?R.string.nightnumhelp:R.string.librenumhelp),context,l-> {
			Log.i(LOG_ID,"librenumhelp callback");	
			EnableControls(librenumlayout,true); 
			if(!canSendNumbers(night)) { 
				sendnumbers.setEnabled(false);
				}
			} );

		});

	}

}
