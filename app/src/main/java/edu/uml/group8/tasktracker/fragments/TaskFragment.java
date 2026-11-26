package edu.uml.group8.tasktracker.fragments;

import android.os.Bundle;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProvider;
import androidx.navigation.NavDirections;
import androidx.navigation.Navigation;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Toast;

import java.util.List;

import edu.uml.group8.tasktracker.R;
import edu.uml.group8.tasktracker.adapters.SubmissionsAdapter;
import edu.uml.group8.tasktracker.api.models.Submission;
import edu.uml.group8.tasktracker.api.models.Task;
import edu.uml.group8.tasktracker.databinding.FragmentTaskBinding;
import edu.uml.group8.tasktracker.dialogs.LoadingDialog;
import edu.uml.group8.tasktracker.models.SubmissionViewModel;
import edu.uml.group8.tasktracker.models.TaskViewModel;
import edu.uml.group8.tasktracker.ui.TaskCard;

public class TaskFragment extends Fragment {

    // UI elements
    private RecyclerView recyclerView;
    private TaskCard taskCard;
    private LoadingDialog loadingDialog;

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

        // Load Fragment Args
        if (getArguments() != null) {
            TaskFragmentArgs args = TaskFragmentArgs.fromBundle(getArguments());
            originTab = args.getOriginTab();
            taskID = args.getTaskID();
            leagueID = args.getLeagueID();
        }

        loadingDialog = new LoadingDialog(getContext(), R.color.brand_primary_emerald);
        loadingDialog.show();

        // View Model Setup
        TaskViewModel taskVM = new ViewModelProvider(this).get(TaskViewModel.class);
        taskVM.getTask().observe(getViewLifecycleOwner(), task -> {
            this.task = task;
            if (this.task != null && this.submissions != null) {
                loadingDialog.dismiss();
            }
            updateUI();
        });
        taskVM.getErrorMessage().observe(getViewLifecycleOwner(), message -> {
            loadingDialog.dismiss();
            if (message != null) {
                Toast.makeText(requireContext(), message, Toast.LENGTH_SHORT).show();
            }
        });

        SubmissionViewModel submissionVM = new ViewModelProvider(this).get(SubmissionViewModel.class);
        submissionVM.getSubmissions().observe(getViewLifecycleOwner(), submissions -> {
            this.submissions = submissions;
            if (this.task != null && this.submissions != null) {
                loadingDialog.dismiss();
            }
            updateUI();
        });
        submissionVM.getErrorMessage().observe(getViewLifecycleOwner(), message -> {
            loadingDialog.dismiss();
            if (message != null) {
                Toast.makeText(requireContext(), message, Toast.LENGTH_SHORT).show();
            }
        });

        // View Bindings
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
                                task.isAcceptsImage(),
                                leagueID
                        );
                Navigation.findNavController(card).navigate(action);
            }
        });

        // Fetch via View Models
        submissionVM.loadSubmissions(leagueID, taskID);
        taskVM.loadTask(leagueID, taskID);

    }

    private void updateUI() {
        if (task != null && submissions != null) {
            taskCard.setup(task);
            SubmissionsAdapter adapter = new SubmissionsAdapter(
                    submissions,
                    SubmissionsAdapter.Mode.TaskDetails, null);
            recyclerView.setAdapter(adapter);
        }
    }

}