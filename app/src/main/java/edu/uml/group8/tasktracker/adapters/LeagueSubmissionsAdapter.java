package edu.uml.group8.tasktracker.adapters;

import android.annotation.SuppressLint;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.google.android.material.chip.Chip;
import edu.uml.group8.tasktracker.R;
import edu.uml.group8.tasktracker.api.models.Submission;

import java.util.Collections;
import java.util.List;

public class LeagueSubmissionsAdapter extends RecyclerView.Adapter<LeagueSubmissionsAdapter.LeagueSubmissionsHolder> {

    private static List<Submission> submissions = Collections.emptyList();
    private final OnLeagueSubmissionsListener listener;
    public LeagueSubmissionsAdapter(List<Submission> submissions, OnLeagueSubmissionsListener listener) {
        this.submissions = submissions;
        this.listener = listener;
    }

    @NonNull
    @Override
    public LeagueSubmissionsHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.submission_card, parent, false);
        return new LeagueSubmissionsHolder(view, listener);
    }

    @SuppressLint("SetTextI18n")
    @Override
    public void onBindViewHolder(@NonNull LeagueSubmissionsHolder holder, int position) {
        Submission submission = submissions.get(position);
        holder.submissionPosterTV.setText(submission.getUser().getDisplayName());
        holder.submissionTaskTitleTV.setText(submission.getTask().getTitle());
        holder.submissionTimeTV.setText("Submitted 1hr ago");
        holder.submissionText.setText(submission.getSummary());
        holder.submissionReward.setText("+ " + submission.getTask().getPoints() + "pts");
    }

    @Override
    public int getItemCount() {
        return submissions.size();
    }

    static class LeagueSubmissionsHolder extends RecyclerView.ViewHolder {
        TextView submissionPosterTV, submissionTaskTitleTV, submissionTimeTV, submissionText;
        Chip submissionReward;
        Button viewTaskButton;
        public LeagueSubmissionsHolder(@NonNull View itemView, OnLeagueSubmissionsListener listener) {
            super(itemView);
            submissionPosterTV = itemView.findViewById(R.id.leagueDetailsTitleTV);
            submissionTaskTitleTV = itemView.findViewById(R.id.leagueDetailsHostTV);
            submissionTimeTV = itemView.findViewById(R.id.submissionTime);
            submissionText = itemView.findViewById(R.id.submissionText);
            submissionReward = itemView.findViewById(R.id.submissionReward);
            viewTaskButton = itemView.findViewById(R.id.viewTaskDetailsButton);
            // Button Listeners
            viewTaskButton.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    int currentPosition = getBindingAdapterPosition();
                    if (currentPosition != RecyclerView.NO_POSITION && listener != null) {
                        listener.onViewTaskClicked(currentPosition);
                    }
                }
            });
        }

    }

}
