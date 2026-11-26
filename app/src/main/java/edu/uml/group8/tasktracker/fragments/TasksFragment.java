package edu.uml.group8.tasktracker.fragments;

import android.os.Bundle;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProvider;
import androidx.navigation.NavDirections;
import androidx.navigation.Navigation;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.google.android.material.chip.Chip;
import com.google.android.material.chip.ChipGroup;

import org.json.JSONException;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

import edu.uml.group8.tasktracker.R;
import edu.uml.group8.tasktracker.adapters.TasksAdapter;
import edu.uml.group8.tasktracker.api.Client;
import edu.uml.group8.tasktracker.api.models.Task;
import edu.uml.group8.tasktracker.databinding.FragmentTasksBinding;
import edu.uml.group8.tasktracker.dialogs.LoadingDialog;
import edu.uml.group8.tasktracker.models.SubmissionViewModel;
import edu.uml.group8.tasktracker.models.TaskViewModel;

public class TasksFragment extends Fragment {

    private enum TaskFilter {
        All, Incomplete, Complete
    }

    private String leagueID;
    private List<Task> tasks;
    private FragmentTasksBinding binding;
    private int originTab;

    // UI elements
    private RecyclerView rvTasks;
    private ChipGroup cg;
    private TaskFilter currentFilter;
    private LoadingDialog loadingDialog;


    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        binding = FragmentTasksBinding.inflate(inflater, container, false);
        return binding.getRoot();
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle  savedInstanceState) {

        if (getArguments() != null) {
            TasksFragmentArgs args = TasksFragmentArgs.fromBundle(getArguments());
            originTab = args.getOriginTab();
            leagueID = args.getLeagueID();
        }

        // Loading Dialog
        loadingDialog = new LoadingDialog(getContext(), R.color.brand_primary_emerald);
        loadingDialog.show();

        // Bindings
        rvTasks = binding.rvTasks;
        cg = binding.taskChipGroup;

        // RecyclerView setup
        rvTasks.setLayoutManager(new LinearLayoutManager(getContext()));

        // Chip Group Listener
        cg.setOnCheckedStateChangeListener(new ChipGroup.OnCheckedStateChangeListener() {
            @Override
            public void onCheckedChanged(@NonNull ChipGroup chipGroup, @NonNull List<Integer> list) {
                if (!list.isEmpty()) {
                    int selectedId = list.get(0);
                    updateFilter(selectedId);
                }
            }
        });

        // Set all chip to default/inital state
        updateFilter(R.id.allTasksChip);

        // View Model Setup
        TaskViewModel viewModel = new ViewModelProvider(this).get(TaskViewModel.class);
        viewModel.getTasks().observe(getViewLifecycleOwner(), tasks -> {
            this.tasks = tasks;
            loadingDialog.dismiss();
            updateUI();
        });

        // Handle Fetch Error
        viewModel.getErrorMessage().observe(getViewLifecycleOwner(), message -> {
            loadingDialog.dismiss();
            if (message != null) {
                Toast.makeText(requireContext(), message, Toast.LENGTH_SHORT).show();
            }
        });

        viewModel.loadTasks(leagueID);

    }

    private void updateFilter(int chipID) {
        Log.d("TaskFrag Test", "Updating Filter");
        if (chipID == R.id.completeTasksChip) {
            currentFilter = TaskFilter.Complete;
        } else if (chipID == R.id.incompleteTasksChip) {
            currentFilter = TaskFilter.Incomplete;
        } else {
            currentFilter = TaskFilter.All;
        }
        // Update each chip in the group afterward
        for (int i = 0; i < cg.getChildCount(); i++) {
            Chip c = (Chip) cg.getChildAt(i);
            c.setChecked(c.getId() == chipID);
            setChipMode(c);
        }
        updateUI();
    }

    private void setChipMode(Chip chip) {
        if (getContext() != null) {
            if (chip.isChecked()) {
                chip.setChipBackgroundColorResource(R.color.md_theme_dark_onSurfaceVariant);
                chip.setTextColor(ContextCompat.getColor(getContext(), R.color.md_theme_dark_surfaceContainerLow));
                chip.setChipIconTintResource(R.color.md_grey_900);
            } else {
                chip.setChipBackgroundColorResource(R.color.md_grey_900);
                chip.setTextColor(ContextCompat.getColor(getContext(), R.color.md_theme_dark_onSurfaceVariant));
                chip.setChipIconTintResource(R.color.md_theme_dark_onSurfaceVariant);
            }
        }
    }

    private void updateUI() {
        if (tasks != null && leagueID != null) {
            boolean showLeagueName = false;
            TasksAdapter adapter = new TasksAdapter(
                    filterTasks(currentFilter),
                    showLeagueName, new TasksAdapter.OnTasksListener() {
                @Override
                public void onPostSubmissionClicked(int position) {
                    Task task = filterTasks(currentFilter).get(position);
                    NavDirections action =
                            TasksFragmentDirections.actionTasksFragmentToSubmitFragment(
                                    task.getId(),
                                    originTab,
                                    task.getTitle(),
                                    task.getLeagueTitle(),
                                    task.isAcceptsImage(),
                                    leagueID
                            );
                    if (isAdded() && getView() != null) {
                        Navigation.findNavController(getView()).navigate(action);
                    }
                }
            });
            rvTasks.setAdapter(adapter);
        }
    }

    private List<Task> filterTasks(@Nullable TaskFilter option) {
        List<Task> filteredTasks = new ArrayList<Task>();
        for (int i = 0; i < tasks.size(); i++) {
            Task task = tasks.get(i);
            if (option == TaskFilter.Complete && task.isCompleted()) {
                filteredTasks.add(task);
            } else if (option == TaskFilter.Incomplete && !task.isCompleted()) {
                filteredTasks.add(task);
            } else if (option == TaskFilter.All) {
                filteredTasks.add(task);
            }
        }
        return filteredTasks;
    }

}