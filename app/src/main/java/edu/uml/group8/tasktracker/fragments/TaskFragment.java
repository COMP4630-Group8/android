package edu.uml.group8.tasktracker.fragments;

import android.os.Bundle;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.Fragment;
import androidx.navigation.NavDirections;
import androidx.navigation.Navigation;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;

import com.google.android.material.chip.Chip;

import org.json.JSONException;

import java.io.IOException;
import java.util.List;

import edu.uml.group8.tasktracker.R;
import edu.uml.group8.tasktracker.adapters.LeagueSubmissionsAdapter;
import edu.uml.group8.tasktracker.adapters.OnLeagueSubmissionsListener;
import edu.uml.group8.tasktracker.api.Client;
import edu.uml.group8.tasktracker.api.models.Submission;
import edu.uml.group8.tasktracker.api.models.Task;
import edu.uml.group8.tasktracker.databinding.FragmentLeagueDetailsBinding;
import edu.uml.group8.tasktracker.databinding.FragmentTaskBinding;
import edu.uml.group8.tasktracker.ui.TaskCard;

public class TaskFragment extends Fragment {

    // UI elements
    private RecyclerView recyclerView;
    private TaskCard taskCard;

    // Data Values
    private FragmentTaskBinding binding;
    private String taskID, leagueName;
    private Task task;
    private List<Submission> submissions;

    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        binding = FragmentTaskBinding.inflate(inflater, container, false);
        return binding.getRoot();
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        // View Bindings

        // TODO: find a way to remove the "View Task Details Button" from the card
        recyclerView = binding.rvTaskSubmissions;
        recyclerView.setLayoutManager(new LinearLayoutManager(getContext()));

        taskCard = binding.taskTC;
        taskCard.setOnTaskCardActionListener(new TaskCard.OnTaskCardActionListener() {
            @Override
            public void onSubmitButtonClicked(TaskCard card) {
                // TODO: Navigate to upload fragment
            }
        });

        // Load Task ID passed from previous fragment
        if (getArguments() != null) {
            Client api = new Client(getContext());
            TaskFragmentArgs args = TaskFragmentArgs.fromBundle(getArguments());
            taskID = args.getTaskID();
            leagueName = args.getLeagueName();
            try {
                task = api.getTask(taskID);
                submissions = api.getLeagueSubmissions(task.getLeagueID(), task.getId());
                updateUI();
            } catch (JSONException | IOException e) {
                // TODO: Have a toast display error and display failed to fetch or something like that
                throw new RuntimeException(e);
            }
        }
    }

    private void updateUI() {
        if (task != null && submissions != null) {
            taskCard.setup(task, leagueName);
            LeagueSubmissionsAdapter adapter = new LeagueSubmissionsAdapter(
                    submissions,
                    LeagueSubmissionsAdapter.Mode.TaskDetails, new OnLeagueSubmissionsListener() {
                @Override
                public void onViewTaskClicked(int position) {
                    if (getView() != null) {}
                }
            });
            recyclerView.setAdapter(adapter);
        }
    }

}