package edu.uml.group8.tasktracker.fragments;

import android.os.Bundle;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.Fragment;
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

public class FeedFragment extends Fragment {

    private List<Submission> submissions;
    private FragmentFeedBinding binding;

    // UI elements
    private RecyclerView rvFeedSubmissions;

    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        binding = FragmentFeedBinding.inflate(inflater, container, false);
        return binding.getRoot();
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle  savedInstanceState) {

        // Bindings and RV setup
        rvFeedSubmissions = binding.rvFeedSubmissions;
        rvFeedSubmissions.setLayoutManager(new LinearLayoutManager(getContext()));

        // Fetch
        try {
            Client api = new Client(getContext());
            submissions = api.getSubmissionsFeed();
            updateUI();
        } catch (JSONException | IOException e) {
            throw new RuntimeException(e);
        }

        updateUI();

    }

    private void updateUI() {
        SubmissionsAdapter adapter = new SubmissionsAdapter(submissions, SubmissionsAdapter.Mode.Feed, new OnSubmissionsListener() {
            @Override
            public void onViewTaskClicked(int position) {
                Submission submission = submissions.get(position);
                String taskID = submission.getTask().getId();
                edu.uml.group8.tasktracker.fragments.FeedFragmentDirections.ActionFeedFragmentToTaskFragment action =
                        FeedFragmentDirections.actionFeedFragmentToTaskFragment(taskID, R.id.feedFragment, submission.getTask().getId());
                if (isAdded() && getView() != null) {
                    Navigation.findNavController(getView()).navigate(action);
                }
            }
        });
        rvFeedSubmissions.setAdapter(adapter);
    }

}