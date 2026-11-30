package edu.uml.group8.tasktracker.fragments;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProvider;
import androidx.navigation.Navigation;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import org.json.JSONException;

import java.io.IOException;
import java.util.List;

import edu.uml.group8.tasktracker.R;
import edu.uml.group8.tasktracker.adapters.TasksAdapter;
import edu.uml.group8.tasktracker.api.Client;
import edu.uml.group8.tasktracker.api.models.Task;
import edu.uml.group8.tasktracker.databinding.FragmentAgendaBinding;
import edu.uml.group8.tasktracker.dialogs.LoadingDialog;
import edu.uml.group8.tasktracker.models.SubmissionViewModel;
import edu.uml.group8.tasktracker.models.TaskViewModel;

public class AgendaFragment extends Fragment {

    private List<Task> tasks;
    private FragmentAgendaBinding binding;
    private LoadingDialog loadingDialog;
    private RecyclerView rvAgenda;
    private LinearLayout emptyAgendaFragmentLL;

    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        binding = FragmentAgendaBinding.inflate(inflater, container, false);
        return binding.getRoot();
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle  savedInstanceState) {

        // Loading Dialog
        loadingDialog = new LoadingDialog(getContext(), R.color.brand_primary_emerald);
        loadingDialog.show();

        // Bindings
        rvAgenda = binding.rvAgenda;
        emptyAgendaFragmentLL = binding.emptyAgendaFragmentLL;
        // RecyclerView setup
        rvAgenda.setLayoutManager(new LinearLayoutManager(getContext()));

        // View Model Setup
        TaskViewModel viewModel = new ViewModelProvider(this).get(TaskViewModel.class);

        // Listen for submissions fetch
        viewModel.getAgenda().observe(getViewLifecycleOwner(), tasks -> {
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

        viewModel.loadAgenda();
    }

    private void updateUI() {
        boolean showLeagueName = true;
        TasksAdapter adapter = new TasksAdapter(tasks, showLeagueName, new TasksAdapter.OnTasksListener() {
            @Override
            public void onPostSubmissionClicked(int position) {
                Task task = tasks.get(position);
                if (getView() != null) {
                    AgendaFragmentDirections.ActionAgendaFragmentToSubmitFragment action =
                            AgendaFragmentDirections.actionAgendaFragmentToSubmitFragment(
                                    task.getId(),
                                    R.id.agendaFragment,
                                    task.getTitle(),
                                    task.getLeagueTitle(),
                                    task.isAcceptsImage(),
                                    task.getLeagueID()
                            );
                    Navigation.findNavController(getView()).navigate(action);
                }
            }
        });
        rvAgenda.setAdapter(adapter);
        // Handle empty RV
        if (tasks.isEmpty()) {
            emptyAgendaFragmentLL.setVisibility(View.VISIBLE);
            rvAgenda.setVisibility(View.GONE);
        } else {
            emptyAgendaFragmentLL.setVisibility(View.GONE);
            rvAgenda.setVisibility(View.VISIBLE);
        }
    }

}