package edu.uml.group8.tasktracker.fragments;

import android.os.Bundle;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import edu.uml.group8.tasktracker.R;

public class SubmitFragment extends Fragment {
//    private SubmitFragmentBinding binding;
    private int originTab;
    private String taskID, taskTitle, leagueTitle;
    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        return inflater.inflate(R.layout.fragment_submit, container, false);
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);
        // Load navigation args
        if (getArguments() != null) {
            SubmitFragmentArgs args = SubmitFragmentArgs.fromBundle(getArguments());
            originTab = args.getOriginTab();
            taskID = args.getTaskID();
            taskTitle = args.getTaskTitle();
            leagueTitle = args.getLeagueName();
        }
        // Toolbar setup
        AppCompatActivity activity = (AppCompatActivity) requireActivity();
        if (activity.getSupportActionBar() != null) {
            activity.getSupportActionBar().setSubtitle(String.format("%s", taskTitle));
        }
    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        // remove subtitle from fragment once left
        AppCompatActivity activity = (AppCompatActivity) requireActivity();
        if (activity.getSupportActionBar() != null) {
            activity.getSupportActionBar().setSubtitle(null);
        }
    }

}