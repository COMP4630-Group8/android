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
import edu.uml.group8.tasktracker.ui.SubmissionCard;

import java.util.Collections;
import java.util.List;

public class SubmissionsAdapter extends RecyclerView.Adapter<SubmissionsAdapter.LeagueSubmissionsHolder> {

    // Enum is used to determine what to display depending on where the Adapter is being used
    public enum Mode {
        Feed, LeaguesDetails, TaskDetails
    }

    private static List<Submission> submissions = Collections.emptyList();
    private final OnSubmissionsListener listener;
    private final Mode mode;


    public SubmissionsAdapter(List<Submission> submissions, Mode mode, @Nullable OnSubmissionsListener listener) {
        this.submissions = submissions;
        this.listener = listener;
        this.mode = mode;
    }

    @NonNull
    @Override
    public LeagueSubmissionsHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.submission_card_item, parent, false);
        return new LeagueSubmissionsHolder(view, listener);
    }

    @SuppressLint("SetTextI18n")
    @Override
    public void onBindViewHolder(@NonNull LeagueSubmissionsHolder holder, int position) {
        Submission submission = submissions.get(position);
        holder.sc.setup(submission);
        // Conditional Viewing based on Mode
        if (mode == Mode.TaskDetails) {
            holder.sc.showReward(false);
            holder.sc.showTaskDetailsButton(false);
        } else if (mode == Mode.LeaguesDetails) {
            holder.sc.showReward(false);
            holder.sc.showTaskDetailsButton(true);
        } else if (mode == Mode.Feed) {
            // Feed Page
            holder.sc.showReward(true);
            holder.sc.showTaskDetailsButton(true);
            holder.sc.showLeagueName(true);
        }
    }

    @Override
    public int getItemCount() {
        return submissions.size();
    }

    static class LeagueSubmissionsHolder extends RecyclerView.ViewHolder {
        SubmissionCard sc;
        public LeagueSubmissionsHolder(@NonNull View itemView, OnSubmissionsListener listener) {
            super(itemView);
            sc = itemView.findViewById(R.id.submissionCard);
            if (listener != null) {
                sc.setOnSubmissionCardActionListener(new SubmissionCard.OnSubmissionCardActionListener() {
                    @Override
                    public void onViewTaskButtonClicked(SubmissionCard card) {
                        int currentPosition = getBindingAdapterPosition();
                        if (currentPosition != RecyclerView.NO_POSITION) {
                            listener.onViewTaskClicked(currentPosition);
                        }
                    }
                });
            }
        }

    }

}
