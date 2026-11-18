package edu.uml.group8.tasktracker.fragments;

import android.os.Bundle;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import org.json.JSONException;

import java.io.IOException;

import edu.uml.group8.tasktracker.R;
import edu.uml.group8.tasktracker.api.Client;
import edu.uml.group8.tasktracker.api.models.Task;
import edu.uml.group8.tasktracker.databinding.FragmentLeagueDetailsBinding;
import edu.uml.group8.tasktracker.databinding.FragmentTaskBinding;

public class TaskFragment extends Fragment {

    private FragmentTaskBinding binding;
    private String taskID;
    private Task task;

    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        binding = FragmentTaskBinding.inflate(inflater, container, false);
        return binding.getRoot();
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        // View Bindings
        // ..

        
        // Load Task ID passed from previous fragment
        if (getArguments() != null) {
            Client api = new Client(getContext());
            TaskFragmentArgs args = TaskFragmentArgs.fromBundle(getArguments());
            taskID = args.getTaskID();
            try {
                task = api.getTask(taskID);
                updateUI();
            } catch (JSONException | IOException e) {
                // TODO: Have a toast display error and display failed to fetch or something like that
                throw new RuntimeException(e);
            }
        }
    }

    private void updateUI() {
        if (task != null) {

        }
    }

}