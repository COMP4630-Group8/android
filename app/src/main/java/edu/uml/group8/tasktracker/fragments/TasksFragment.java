package edu.uml.group8.tasktracker.fragments;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import org.json.JSONException;

import java.io.IOException;
import java.util.List;

import edu.uml.group8.tasktracker.R;
import edu.uml.group8.tasktracker.adapters.LeagueSubmissionsAdapter;
import edu.uml.group8.tasktracker.adapters.OnLeagueSubmissionsListener;
import edu.uml.group8.tasktracker.adapters.TasksAdapter;
import edu.uml.group8.tasktracker.api.Client;
import edu.uml.group8.tasktracker.api.models.Task;
import edu.uml.group8.tasktracker.databinding.FragmentTaskBinding;
import edu.uml.group8.tasktracker.databinding.FragmentTasksBinding;

public class TasksFragment extends Fragment {

    private String leagueID;
    private List<Task> tasks;
    private FragmentTasksBinding binding;

    // UI elements
    private RecyclerView rvTasks;


    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        binding = FragmentTasksBinding.inflate(inflater, container, false);
        return binding.getRoot();
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle  savedInstanceState) {
        rvTasks = binding.rvTasks;
        rvTasks.setLayoutManager(new LinearLayoutManager(getContext()));
        if (getArguments() != null) {
            Client api = new Client(getContext());
            TasksFragmentArgs args = TasksFragmentArgs.fromBundle(getArguments());
            leagueID = args.getLeagueID();
            try {
                tasks = api.getTasks(leagueID);
                updateUI();
            } catch (JSONException | IOException e) {
                throw new RuntimeException(e);
            }
        }
    }

    private void updateUI() {
        if (tasks != null && leagueID != null) {
            TasksAdapter adapter = new TasksAdapter(tasks, null, new TasksAdapter.OnTasksListener() {
                @Override
                public void onPostSubmissionClicked(int position) {
                    // TODO: Move to appropriate fragment
                }
            });
            rvTasks.setAdapter(adapter);
        }
    }

}