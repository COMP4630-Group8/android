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
import android.widget.TextView;

import com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton;

import edu.uml.group8.tasktracker.adapters.LeagueSubmissionsAdapter;
import edu.uml.group8.tasktracker.adapters.LeaguesAdapter;
import edu.uml.group8.tasktracker.adapters.OnLeagueSubmissionsListener;
import edu.uml.group8.tasktracker.adapters.OnLeaguesListener;
import edu.uml.group8.tasktracker.api.Client;
import edu.uml.group8.tasktracker.api.models.League;
import edu.uml.group8.tasktracker.api.models.Submission;
import edu.uml.group8.tasktracker.databinding.FragmentLeagueDetailsBinding;
import edu.uml.group8.tasktracker.databinding.FragmentLeaguesBinding;

import org.json.JSONException;

import java.io.IOException;
import java.util.List;


public class LeagueDetailsFragment extends Fragment {

    FragmentLeagueDetailsBinding binding;

    public LeagueDetailsFragment() {}

    public static LeaguesFragment newInstance(String param1, String param2) {
        LeaguesFragment fragment = new LeaguesFragment();
        Bundle args = new Bundle();
        fragment.setArguments(args);
        return fragment;
    }

    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        binding = null;
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {

        RecyclerView recyclerView = binding.rvGroupSubmissions;
        recyclerView.setLayoutManager(new LinearLayoutManager(getContext()));
        Client api = new Client(getContext()); // API for HTTP requests


        try {
            List<Submission> submissions = api.getLeagueSubmissions("...");
            LeagueSubmissionsAdapter adapter = new LeagueSubmissionsAdapter(submissions, new OnLeagueSubmissionsListener() {
                @Override
                public void onViewTaskClicked(int position) {
                    // TODO: Move to task fragment
                }
            });
            recyclerView.setAdapter(adapter);
        } catch (JSONException | IOException e) {
            // TODO: Have a toast display error and display failed to fetch or something like that
            throw new RuntimeException(e);
        }
    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        binding = FragmentLeagueDetailsBinding.inflate(inflater, container, false);
        return binding.getRoot();
    }

}