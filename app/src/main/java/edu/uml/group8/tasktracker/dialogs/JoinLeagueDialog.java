package edu.uml.group8.tasktracker.dialogs;

import android.app.AlertDialog;
import android.app.Dialog;
import android.graphics.Color;
import android.os.Bundle;
import android.view.View;
import android.widget.EditText;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.DialogFragment;

import com.google.android.material.dialog.MaterialAlertDialogBuilder;

import edu.uml.group8.tasktracker.R;

public class JoinLeagueDialog extends DialogFragment {
    public interface OnJoinLeagueDialogListener {
        void onSubmit(String code);
    }

    private OnJoinLeagueDialogListener listener;

    @NonNull
    @Override
    public Dialog onCreateDialog(@Nullable Bundle savedInstanceState) {
        View view = getLayoutInflater().inflate(R.layout.join_league_dialog, null);
        EditText editText = view.findViewById(R.id.et_dialog_input);
        return new MaterialAlertDialogBuilder(requireContext())
                .setView(view)
                .setBackground(ContextCompat.getDrawable(requireContext(), R.drawable.rounded_edittext))
                .setPositiveButton("Join", (dialog, which) -> {
                    if (listener != null) {
                        listener.onSubmit(editText.getText().toString().trim());
                    }
                })
                .setNegativeButton("Cancel", (dialog, which) -> dismiss())
                .create();
    }

    public void setOnJoinLeagueDialogListener(OnJoinLeagueDialogListener listener) {
        this.listener = listener;
    }

}
