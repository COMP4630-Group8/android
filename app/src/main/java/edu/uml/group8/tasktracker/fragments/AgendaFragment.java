package edu.uml.group8.tasktracker.fragments;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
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

public class AgendaFragment extends Fragment {

    private List<Task> tasks;
    private FragmentAgendaBinding binding;
    private RecyclerView rvAgenda;

    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        binding = FragmentAgendaBinding.inflate(inflater, container, false);
        return binding.getRoot();
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle  savedInstanceState) {
        // Bindings
        rvAgenda = binding.rvAgenda;
        // RecyclerView setup
        rvAgenda.setLayoutManager(new LinearLayoutManager(getContext()));
        // Fetch
        try {
            Client api = new Client(getContext());
            tasks = api.getAgenda();
            updateUI();
        } catch (JSONException | IOException e) {
            throw new RuntimeException(e);
        }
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
                                    task.isAcceptsImage()
                            );
                    Navigation.findNavController(getView()).navigate(action);
                }
            }
        });
        rvAgenda.setAdapter(adapter);
    }

}