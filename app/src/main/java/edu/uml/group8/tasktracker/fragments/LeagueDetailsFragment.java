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
import android.widget.Button;
import android.widget.TextView;

import com.google.android.material.progressindicator.LinearProgressIndicator;

import edu.uml.group8.tasktracker.adapters.LeagueSubmissionsAdapter;
import edu.uml.group8.tasktracker.adapters.OnLeagueSubmissionsListener;
import edu.uml.group8.tasktracker.api.Client;
import edu.uml.group8.tasktracker.api.Utils;
import edu.uml.group8.tasktracker.api.models.League;
import edu.uml.group8.tasktracker.api.models.Submission;
import edu.uml.group8.tasktracker.databinding.FragmentLeagueDetailsBinding;
import edu.uml.group8.tasktracker.ui.NavigationButton;

import org.json.JSONException;

import java.io.IOException;
import java.util.List;


public class LeagueDetailsFragment extends Fragment {

    // UI elements
    private NavigationButton viewTasksButton, viewMembersButton;
    private TextView titleTV, hostTV, startTV, endTV, progressTV, progressPercentTV;
    private Button shareButton;
    private LinearProgressIndicator progressBar;
    private RecyclerView recyclerView;

    private FragmentLeagueDetailsBinding binding;
    private String leagueID;

    // Loaded and fetched via API
    private League league;
    private List<Submission> submissions;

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

        // Load ID passed from previous fragment
        if (getArguments() != null) {
            LeagueDetailsFragmentArgs args = LeagueDetailsFragmentArgs.fromBundle(getArguments());
            leagueID = args.getId();
        }

        // View Bindings
        viewTasksButton = binding.viewTasksButton;
        viewMembersButton = binding.viewMembersButton;
        shareButton = binding.shareLeagueButton;
        titleTV = binding.leagueDetailsTitleTV;
        hostTV = binding.leagueDetailsHostTV;
        startTV = binding.leagueDetailsStartDateTV;
        endTV = binding.leagueDetailsEndDateTV;
        progressTV = binding.leagueDetailsProgressTV;
        progressPercentTV = binding.leagueDetailsProgressPercentTV;
        progressBar = binding.leagueDetailsProgressBar;

        recyclerView = binding.rvGroupSubmissions;
        recyclerView.setLayoutManager(new LinearLayoutManager(getContext()));
        Client api = new Client(getContext()); // API for HTTP requests

        // Button Listeners

        viewTasksButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                NavDirections action =
                        LeagueDetailsFragmentDirections.actionLeagueDetailsFragmentToTasksFragment("...");
                Navigation.findNavController(v).navigate(action);
            }
        });

        viewMembersButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                NavDirections action =
                        LeagueDetailsFragmentDirections.actionLeagueDetailsFragmentToLeagueParticipantsFragment("...");
                Navigation.findNavController(v).navigate(action);
            }
        });

        // Fetch
        if (leagueID != null) {
            try {
                league = api.getLeague(leagueID); // Fetch League Data
                submissions = api.getLeagueSubmissions("..."); // Fetch all submissions
                updateUI();
            } catch (JSONException | IOException e) {
                // TODO: Have a toast display error and display failed to fetch or something like that
                throw new RuntimeException(e);
            }
        }
    }

    private void updateUI() {
        titleTV.setText(league.getTitle());
        hostTV.setText("Hosted by " + league.getHost().getDisplayName());
        startTV.setText("Started " + Utils.getDaysAgo(league.getStartDate()) + "days ago");
        endTV.setText("Ends in " + Utils.getDaysAgo(league.getEndDate()) + "days");
        progressTV.setText(String.format("Your progress (%d/%d)", league.getTasksCompleted(), league.getTotalTasks()));
        progressPercentTV.setText(league.getProgress() + "%");
        progressBar.setProgress(league.getProgress());
        LeagueSubmissionsAdapter adapter = new LeagueSubmissionsAdapter(submissions, new OnLeagueSubmissionsListener() {
            @Override
            public void onViewTaskClicked(int position) {
                if (getView() != null) {
                    NavDirections action =
                            LeagueDetailsFragmentDirections.actionLeagueDetailsFragmentToTaskFragment("...");
                    Navigation.findNavController(getView()).navigate(action);
                }
            }
        });
        recyclerView.setAdapter(adapter);
    }


    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        binding = FragmentLeagueDetailsBinding.inflate(inflater, container, false);
        return binding.getRoot();
    }

}