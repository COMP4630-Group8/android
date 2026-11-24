package edu.uml.group8.tasktracker.fragments;

import android.os.Bundle;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import org.json.JSONException;

import java.io.IOException;
import java.util.List;

import edu.uml.group8.tasktracker.adapters.ParticipantsAdapter;
import edu.uml.group8.tasktracker.api.Client;
import edu.uml.group8.tasktracker.api.models.Participant;
import edu.uml.group8.tasktracker.api.models.Task;
import edu.uml.group8.tasktracker.databinding.FragmentLeagueParticipantsBinding;

public class LeagueParticipantsFragment extends Fragment {
    private String leagueID;
    private int taskCount;
    private List<Participant> participants;

    private FragmentLeagueParticipantsBinding binding;
    private RecyclerView rvParticipants;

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
        }

        rvParticipants = binding.rvParticipants;
        rvParticipants.setLayoutManager(new LinearLayoutManager(getContext()));
        // Fetch Data
        if (getArguments() != null) {
            Client api = new Client(getContext());
            LeagueParticipantsFragmentArgs args = LeagueParticipantsFragmentArgs.fromBundle(getArguments());
            leagueID = args.getLeagueID();
            taskCount = args.getTaskCount();
            try {
                participants = api.getParticipants(leagueID);
                updateUI();
            } catch (JSONException e) {
                throw new RuntimeException(e);
            }
        }
    }

    private void updateUI() {
        if (leagueID != null && taskCount >= 0) {
            ParticipantsAdapter adapter = new ParticipantsAdapter(participants, taskCount);
            rvParticipants.setAdapter(adapter);
        }
    }

}