package edu.uml.group8.tasktracker.fragments;

import android.os.Bundle;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProvider;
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
import edu.uml.group8.tasktracker.adapters.OnSubmissionsListener;
import edu.uml.group8.tasktracker.adapters.SubmissionsAdapter;
import edu.uml.group8.tasktracker.adapters.TasksAdapter;
import edu.uml.group8.tasktracker.api.Client;
import edu.uml.group8.tasktracker.api.models.Submission;
import edu.uml.group8.tasktracker.api.models.Task;
import edu.uml.group8.tasktracker.databinding.FragmentFeedBinding;
import edu.uml.group8.tasktracker.dialogs.LoadingDialog;
import edu.uml.group8.tasktracker.models.SubmissionViewModel;

public class FeedFragment extends Fragment {

    private List<Submission> submissions;
    private FragmentFeedBinding binding;

    // UI elements
    private RecyclerView rvFeedSubmissions;
    private LinearLayout emptyFeedFragmentLL;
    private LoadingDialog loadingDialog;

    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        binding = FragmentFeedBinding.inflate(inflater, container, false);
        return binding.getRoot();
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle  savedInstanceState) {

        // Loading Dialog
        loadingDialog = new LoadingDialog(getContext(), R.color.brand_primary_emerald);
        loadingDialog.show();

        // Bindings and RV setup
        rvFeedSubmissions = binding.rvFeedSubmissions;
        emptyFeedFragmentLL = binding.emptyFeedFragmentLL;
        rvFeedSubmissions.setLayoutManager(new LinearLayoutManager(getContext()));

        // View Model Setup
        SubmissionViewModel viewModel = new ViewModelProvider(this).get(SubmissionViewModel.class);

        // Listen for submissions fetch
        viewModel.getSubmissionFeed().observe(getViewLifecycleOwner(), submissions -> {
            this.submissions = submissions;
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

        viewModel.loadSubmissionFeed();

    }

    private void updateUI() {
        SubmissionsAdapter adapter = new SubmissionsAdapter(submissions, SubmissionsAdapter.Mode.Feed, new OnSubmissionsListener() {
            @Override
            public void onViewTaskClicked(int position) {
                Submission submission = submissions.get(position);
                edu.uml.group8.tasktracker.fragments.FeedFragmentDirections.ActionFeedFragmentToTaskFragment action =
                        FeedFragmentDirections.actionFeedFragmentToTaskFragment(submission.getTask().getId(), R.id.feedFragment, submission.getTask().getLeagueID());
                if (isAdded() && getView() != null) {
                    Navigation.findNavController(getView()).navigate(action);
                }
            }
        });
        rvFeedSubmissions.setAdapter(adapter);
        // Handle Empty RV
        if (submissions.isEmpty()) {
            emptyFeedFragmentLL.setVisibility(View.VISIBLE);
            rvFeedSubmissions.setVisibility(View.GONE);
        } else {
            emptyFeedFragmentLL.setVisibility(View.GONE);
            rvFeedSubmissions.setVisibility(View.VISIBLE);
        }
    }

}