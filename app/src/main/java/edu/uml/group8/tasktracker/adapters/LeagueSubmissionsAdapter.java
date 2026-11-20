package edu.uml.group8.tasktracker.adapters;

import android.annotation.SuppressLint;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.recyclerview.widget.RecyclerView;

import com.google.android.material.chip.Chip;
import edu.uml.group8.tasktracker.R;
import edu.uml.group8.tasktracker.api.models.Submission;

import java.util.Collections;
import java.util.List;

public class LeagueSubmissionsAdapter extends RecyclerView.Adapter<LeagueSubmissionsAdapter.LeagueSubmissionsHolder> {

    // Enum is used to determine what to display depending on where the Adapter is being used
    public enum Mode {
        Feed, LeaguesDetails, TaskDetails
    }

    private static List<Submission> submissions = Collections.emptyList();
    private final OnLeagueSubmissionsListener listener;
    private final Mode mode;


    public LeagueSubmissionsAdapter(List<Submission> submissions, Mode mode, @Nullable OnLeagueSubmissionsListener listener) {
        this.submissions = submissions;
        this.listener = listener;
        this.mode = mode;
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

        if (mode == Mode.TaskDetails) {
            holder.submissionReward.setVisibility(View.GONE);
            holder.viewTaskButton.setVisibility(View.GONE);
            holder.completedLL.setVisibility(View.GONE);
        }

    }

    @Override
    public int getItemCount() {
        return submissions.size();
    }

    static class LeagueSubmissionsHolder extends RecyclerView.ViewHolder {

        LinearLayout completedLL;
        TextView submissionPosterTV, submissionTaskTitleTV, submissionTimeTV, submissionText;
        Chip submissionReward;
        Button viewTaskButton;

        public LeagueSubmissionsHolder(@NonNull View itemView, OnLeagueSubmissionsListener listener) {
            super(itemView);
            submissionPosterTV = itemView.findViewById(R.id.submissionUserNameTV);
            submissionTaskTitleTV = itemView.findViewById(R.id.submissionTaskNameTV);
            submissionTimeTV = itemView.findViewById(R.id.submissionTimeTV);
            submissionText = itemView.findViewById(R.id.submissionSummaryTV);
            submissionReward = itemView.findViewById(R.id.submissionRewardChip);
            viewTaskButton = itemView.findViewById(R.id.submissionViewTaskButton);
            completedLL = itemView.findViewById(R.id.completedLL);
            // Button Listeners
            if (listener != null) {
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

}
