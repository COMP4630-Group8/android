package com.petersoboyejo.tasktracker.dialogs;

import android.app.AlertDialog;
import android.content.Context;
import android.widget.ProgressBar;

import androidx.core.content.ContextCompat;

public class LoadingDialog {
    private AlertDialog dialog;
    public LoadingDialog(Context context, int color) {
        ProgressBar progressBar = new ProgressBar(context);
        if (progressBar.getIndeterminateDrawable() != null) {
            progressBar.getIndeterminateDrawable()
                    .mutate()
                    .setColorFilter(
                            ContextCompat.getColor(context, color),
                            android.graphics.PorterDuff.Mode.SRC_IN
                    );
        }
        progressBar.setIndeterminate(true);
        this.dialog = new AlertDialog.Builder(context)
                .setView(progressBar)
                .setCancelable(false)
                .create();
        if (this.dialog.getWindow() != null) {
            this.dialog.getWindow().setBackgroundDrawableResource(android.R.color.transparent);
        }
    }

    public void show() {
        this.dialog.show();
    }

    public void dismiss() {
        if (this.dialog != null && this.dialog.isShowing()) {
            this.dialog.dismiss();
        }
    }

}
