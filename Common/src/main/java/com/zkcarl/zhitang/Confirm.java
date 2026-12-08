/*      This file is part of Zhitang (知糖), a proprietary Android CGM application.   */
/*      Copyright (c) zkcarl. All rights reserved.                                   */
/*                                                                                   */
package com.zkcarl.zhitang;

import androidx.appcompat.app.AlertDialog;
import android.content.Context;
import android.content.DialogInterface;

public final class Confirm {
static public void    message(Context context, String title, String mess, Runnable okproc) {
        AlertDialog.Builder builder = new AlertDialog.Builder(context);
        builder.setTitle(title).
        setMessage(mess).
        setPositiveButton(R.string.ok, new DialogInterface.OnClickListener() {
                    public void onClick(DialogInterface dialog, int id) {
                        okproc.run();
                    }
                }) .show().setCanceledOnTouchOutside(false);
    }
static public void    ask(Context context, String title, String mess, Runnable okproc) {
        AlertDialog.Builder builder = new AlertDialog.Builder(context);
        builder.setTitle(title).
        setMessage(mess).
           setPositiveButton(R.string.ok, new DialogInterface.OnClickListener() {
                 public void onClick(DialogInterface dialog, int id) {
                     okproc.run();
                    }
                }) .setNegativeButton(R.string.cancel, new DialogInterface.OnClickListener() {
                public void onClick(DialogInterface dialog, int id) {
            }
        }).show().setCanceledOnTouchOutside(false);
    }
static public void    ask2(Context context, String title, String mess, Runnable okproc,Runnable cancelproc) {
        AlertDialog.Builder builder = new AlertDialog.Builder(context);
        builder.setTitle(title).
     setMessage(mess).
           setPositiveButton(R.string.ok, new DialogInterface.OnClickListener() {
                    public void onClick(DialogInterface dialog, int id) {
                okproc.run();
                    }
                }) .setNegativeButton(R.string.cancel, new DialogInterface.OnClickListener() {
            public void onClick(DialogInterface dialog, int id) {
                cancelproc.run();
            }
        }).show().setCanceledOnTouchOutside(false);
    }
}
