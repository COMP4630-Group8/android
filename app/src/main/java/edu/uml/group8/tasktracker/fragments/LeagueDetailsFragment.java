package edu.uml.group8.tasktracker.fragments;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProvider;
import androidx.navigation.NavDirections;
import androidx.navigation.Navigation;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;

import com.google.android.material.progressindicator.LinearProgressIndicator;

import edu.uml.group8.tasktracker.R;
import edu.uml.group8.tasktracker.adapters.SubmissionsAdapter;
import edu.uml.group8.tasktracker.adapters.OnSubmissionsListener;
import edu.uml.group8.tasktracker.api.Client;
import edu.uml.group8.tasktracker.api.Utils;
import edu.uml.group8.tasktracker.api.models.League;
import edu.uml.group8.tasktracker.api.models.Submission;
import edu.uml.group8.tasktracker.api.models.Task;
import edu.uml.group8.tasktracker.databinding.FragmentLeagueDetailsBinding;
import edu.uml.group8.tasktracker.dialogs.LoadingDialog;
import edu.uml.group8.tasktracker.models.LeagueViewModel;
import edu.uml.group8.tasktracker.models.SubmissionViewModel;
import edu.uml.group8.tasktracker.ui.NavigationButton;

import org.json.JSONException;

import java.io.IOException;
import java.util.List;


public class LeagueDetailsFragment extends Fragment {

    // UI elements
    private FragmentLeagueDetailsBinding binding;
    private NavigationButton viewTasksButton, viewMembersButton;
    private TextView titleTV, hostTV, startTV, endTV, progressTV, progressPercentTV;
    private Button shareButton;
    private LinearProgressIndicator progressBar;
    private RecyclerView recyclerView;
    private LoadingDialog loadingDialog;
    private LinearLayout emptyLeagueSubmissionsLL;

    // Loaded and fetched via API
    private String leagueID;
    private League league;
    private List<Submission> submissions;
    private int originTab;

    // Context
    private Context context;

    public LeagueDetailsFragment() {}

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

        // Get context
        if (getContext() != null)
            context = getContext();

        // Load ID passed from previous fragment
        if (getArguments() != null) {
            LeagueDetailsFragmentArgs args = LeagueDetailsFragmentArgs.fromBundle(getArguments());
            leagueID = args.getId();
            originTab = args.getOriginTab();
        }

        // Loading Dialog
        loadingDialog = new LoadingDialog(getContext(), R.color.brand_primary_emerald);
        loadingDialog.show();

        // Get context
        if (getContext() != null)
            context = getContext();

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
        emptyLeagueSubmissionsLL = binding.emptyLeagueSubmissionsLL;

        recyclerView = binding.rvGroupSubmissions;
        recyclerView.setLayoutManager(new LinearLayoutManager(getContext()));
        Client api = new Client(getContext()); // API for HTTP requests

        // Button Listeners

        viewTasksButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                NavDirections action =
                        LeagueDetailsFragmentDirections.actionLeagueDetailsFragmentToTasksFragment(league.getId(), originTab);
                Navigation.findNavController(v).navigate(action);
            }
        });

        shareButton.setOnClickListener((new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (league.getInviteCode() != null) {
                    Intent sendIntent = new Intent(Intent.ACTION_SEND);
                    sendIntent.setType("text/plain");
                    sendIntent.putExtra(Intent.EXTRA_SUBJECT, R.string.league_details_invite_notification);
                        sendIntent.putExtra(Intent.EXTRA_TEXT, context.getString(
                                R.string.league_details_invite_code, league.getInviteCode()));
                    Intent shareIntent = Intent.createChooser(sendIntent,
                            context.getString(R.string.league_details_share));
                    startActivity(shareIntent);
                }
            }
        }));

        viewMembersButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                NavDirections action =
                        LeagueDetailsFragmentDirections.actionLeagueDetailsFragmentToLeagueParticipantsFragment(league.getId(), league.getTotalTasks(), originTab);
                Navigation.findNavController(v).navigate(action);
            }
        });

        // View Model Setup

        SubmissionViewModel submissionVM = new ViewModelProvider(this).get(SubmissionViewModel.class);
        submissionVM.getSubmissions().observe(getViewLifecycleOwner(), submissions -> {
            this.submissions = submissions;
            loadingDialog.dismiss();
            updateUI();
        });
        submissionVM.getErrorMessage().observe(getViewLifecycleOwner(), message -> {
            loadingDialog.dismiss();
            if (message != null) {
                Toast.makeText(requireContext(), message, Toast.LENGTH_SHORT).show();
            }
        });

        LeagueViewModel leagueViewModel = new ViewModelProvider(this).get(LeagueViewModel.class);
        leagueViewModel.getLeague().observe(getViewLifecycleOwner(), league -> {
            this.league = league;
            loadingDialog.dismiss();
            updateUI();
        });
        leagueViewModel.getErrorMessage().observe(getViewLifecycleOwner(), message -> {
            loadingDialog.dismiss();
            if (message != null) {
                Toast.makeText(requireContext(), message, Toast.LENGTH_SHORT).show();
            }
        });
        leagueViewModel.loadLeague(leagueID);
        submissionVM.loadSubmissions(leagueID);
    }

    @SuppressLint({"SetTextI18n", "DefaultLocale"})
    private void updateUI() {
        if (league != null) {
            titleTV.setText(league.getTitle());
            hostTV.setText(context.getString(R.string.card_event_host,
                    league.getHost().getDisplayName()));
            startTV.setText(context.getString(R.string.card_num_days_active, Utils.getDaysAgo(
                    league.getStartDate())));
            endTV.setText(context.getString(R.string.card_num_days_left, Math.abs(Utils.getDaysAgo(
                    league.getEndDate()))));
            progressTV.setText(context.getString(R.string.card_progress, league.getTasksCompleted(),
                    league.getTotalTasks()));
            progressPercentTV.setText(context.getString(R.string.card_percent_progress,
                    league.getProgress()));
            viewTasksButton.setSubtitle(context.getString(R.string.navigation_button_num_tasks,
                    league.getTotalTasks()));
            viewMembersButton.setSubtitle(context.getString(R.string.submission_card_submitted_hrs_ago,
                    league.getParticipantCount()));
            progressBar.setProgress(league.getProgress());
        }

        if (submissions != null) {
            SubmissionsAdapter adapter = new SubmissionsAdapter(
                    submissions,
                    SubmissionsAdapter.Mode.LeaguesDetails, new OnSubmissionsListener() {
                @Override
                public void onViewTaskClicked(int position) {
                    if (getView() != null) {
                        Task task = submissions.get(position).getTask();
                        NavDirections action =
                                LeagueDetailsFragmentDirections.actionLeagueDetailsFragmentToTaskFragment(task.getId(), originTab, task.getLeagueID());
                        Navigation.findNavController(getView()).navigate(action);
                    }
                }
            });
            recyclerView.setAdapter(adapter);
            // Handle Empty RV
            if (submissions.isEmpty()) {
                emptyLeagueSubmissionsLL.setVisibility(View.VISIBLE);
                recyclerView.setVisibility(View.GONE);
            } else {
                emptyLeagueSubmissionsLL.setVisibility(View.GONE);
                recyclerView.setVisibility(View.VISIBLE);
            }
        }
    }


    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        binding = FragmentLeagueDetailsBinding.inflate(inflater, container, false);
        return binding.getRoot();
    }

}