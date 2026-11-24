package edu.uml.group8.tasktracker.fragments;

import android.os.Bundle;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Toast;

import org.json.JSONException;

import java.io.IOException;
import java.util.List;

import edu.uml.group8.tasktracker.R;
import edu.uml.group8.tasktracker.adapters.ParticipantsAdapter;
import edu.uml.group8.tasktracker.api.Client;
import edu.uml.group8.tasktracker.api.models.Participant;
import edu.uml.group8.tasktracker.api.models.Task;
import edu.uml.group8.tasktracker.databinding.FragmentLeagueParticipantsBinding;
import edu.uml.group8.tasktracker.dialogs.LoadingDialog;
import edu.uml.group8.tasktracker.models.ParticipantViewModel;
import edu.uml.group8.tasktracker.models.SubmissionViewModel;

public class LeagueParticipantsFragment extends Fragment {
    // Misc
    private String leagueID;
    private int taskCount;
    private List<Participant> participants;
    private FragmentLeagueParticipantsBinding binding;

    // UI elements
    private RecyclerView rvParticipants;
    private LoadingDialog loadingDialog;

    private int originTab;

    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        binding = FragmentLeagueParticipantsBinding.inflate(inflater, container, false);
        return binding.getRoot();
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {

        // Load ID passed from previous fragment
        if (getArguments() != null) {
            LeagueParticipantsFragmentArgs args = LeagueParticipantsFragmentArgs.fromBundle(getArguments());
            originTab = args.getOriginTab();
            leagueID = args.getLeagueID();
            taskCount = args.getTaskCount();
        }

        // Loading Dialog
        loadingDialog = new LoadingDialog(getContext(), R.color.brand_primary_emerald);
        loadingDialog.show();

        rvParticipants = binding.rvParticipants;
        rvParticipants.setLayoutManager(new LinearLayoutManager(getContext()));

        // View Model Setup
        ParticipantViewModel viewModel = new ViewModelProvider(this).get(ParticipantViewModel.class);
        viewModel.getParticipants().observe(getViewLifecycleOwner(), participants -> {
            this.participants = participants;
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

        viewModel.loadParticipant(leagueID);
    }

    private void updateUI() {
        if (leagueID != null && taskCount >= 0) {
            ParticipantsAdapter adapter = new ParticipantsAdapter(participants, taskCount);
            rvParticipants.setAdapter(adapter);
        }
    }

}