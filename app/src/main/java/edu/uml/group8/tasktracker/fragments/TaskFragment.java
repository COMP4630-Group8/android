package edu.uml.group8.tasktracker.fragments;

import android.os.Bundle;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.navigation.NavDirections;
import androidx.navigation.Navigation;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import org.json.JSONException;

import java.io.IOException;
import java.util.List;

import edu.uml.group8.tasktracker.adapters.SubmissionsAdapter;
import edu.uml.group8.tasktracker.adapters.OnSubmissionsListener;
import edu.uml.group8.tasktracker.api.Client;
import edu.uml.group8.tasktracker.api.models.Submission;
import edu.uml.group8.tasktracker.api.models.Task;
import edu.uml.group8.tasktracker.databinding.FragmentTaskBinding;
import edu.uml.group8.tasktracker.ui.TaskCard;

public class TaskFragment extends Fragment {

    // UI elements
    private RecyclerView recyclerView;
    private TaskCard taskCard;

    // Data Values
    private FragmentTaskBinding binding;
    private String taskID, leagueID;
    private Task task;
    private List<Submission> submissions;
    int originTab;

    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        binding = FragmentTaskBinding.inflate(inflater, container, false);
        return binding.getRoot();
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {

        if (getArguments() != null) {
            TaskFragmentArgs args = TaskFragmentArgs.fromBundle(getArguments());
            originTab = args.getOriginTab();
        }

        // View Bindings
        // TODO: find a way to remove the "View Task Details Button" from the card
        recyclerView = binding.rvTaskSubmissions;
        recyclerView.setLayoutManager(new LinearLayoutManager(getContext()));

        taskCard = binding.taskTC;
        taskCard.setOnTaskCardActionListener(new TaskCard.OnTaskCardActionListener() {
            @Override
            public void onSubmitButtonClicked(TaskCard card) {
                NavDirections action =
                        TaskFragmentDirections.actionTaskFragmentToSubmitFragment(
                                task.getId(),
                                originTab,
                                task.getTitle(),
                                task.getLeagueTitle(),
                                task.isAcceptsImage()
                        );
                Navigation.findNavController(card).navigate(action);
            }
        });

        // Load Task ID passed from previous fragment
        if (getArguments() != null) {
            Client api = new Client(getContext());
            TaskFragmentArgs args = TaskFragmentArgs.fromBundle(getArguments());
            taskID = args.getTaskID();
            leagueID = args.getLeagueID();
            try {
                task = api.getTask(leagueID, taskID);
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
            taskCard.setup(task);
            SubmissionsAdapter adapter = new SubmissionsAdapter(
                    submissions,
                    SubmissionsAdapter.Mode.TaskDetails, new OnSubmissionsListener() {
                @Override
                public void onViewTaskClicked(int position) {
                    if (getView() != null) {}
                }
            });
            recyclerView.setAdapter(adapter);
        }
    }

}