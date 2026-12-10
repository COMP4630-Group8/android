package edu.uml.group8.tasktracker.adapters;

import android.annotation.SuppressLint;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.google.android.material.chip.Chip;
import com.google.android.material.progressindicator.LinearProgressIndicator;

import java.util.Collections;
import java.util.List;

import edu.uml.group8.tasktracker.R;
import edu.uml.group8.tasktracker.api.models.Participant;

public class ParticipantsAdapter extends RecyclerView.Adapter<ParticipantsAdapter.ParticipantsHolder> {

    private static List<Participant> participants = Collections.emptyList();
    private static int total_tasks;
    private Context context;

    public ParticipantsAdapter(List<Participant> participants, int total_tasks) {
        this.participants = participants;
        this.total_tasks = total_tasks;
    }

    @NonNull
    @Override
    public ParticipantsHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.participants_card_item, parent, false);
        return new ParticipantsHolder(view);
    }

    @SuppressLint("SetTextI18n")
    @Override
    public void onBindViewHolder(@NonNull ParticipantsHolder holder, int position) {
        if (holder.itemView.getContext() != null)
            context = holder.itemView.getContext();

        Participant participant = participants.get(position);
        int completed = participant.getTasksCompleted();
        int progressPercent = 0;
        if (total_tasks > 0) {
            progressPercent = (int) Math.round((completed * 100.0) / total_tasks);
        }
        holder.participantName.setText(participant.getUser().getDisplayName());
        holder.participantRewardChip.setText(context.getString(R.string.participants_card_item_points,
                participant.getPoints()));
        holder.participantProgressTV.setText(context.getString(R.string.participants_card_item_progress,
                participant.getTasksCompleted(), total_tasks));
        holder.participantProgressPercentTV.setText(context.getString(R.string.card_percent_progress,
                progressPercent));
        holder.participantProgressBar.setProgress(progressPercent);
    }

    @Override
    public int getItemCount() {
        return participants.size();
    }

    static class ParticipantsHolder extends RecyclerView.ViewHolder {
        TextView participantName, participantProgressTV, participantProgressPercentTV;
        LinearProgressIndicator participantProgressBar;
        Chip participantRewardChip;
        public ParticipantsHolder(@NonNull View itemView) {
            super(itemView);
            participantName = itemView.findViewById(R.id.participantName);
            participantProgressTV = itemView.findViewById(R.id.participantProgressTV);
            participantProgressPercentTV = itemView.findViewById(R.id.participantProgressPercentTV);
            participantRewardChip = itemView.findViewById(R.id.participantRewardChip);
            participantProgressBar = itemView.findViewById(R.id.participantProgressBar);
        }
    }

}
