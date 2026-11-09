package com.petersoboyejo.tasktracker.adapters;

import android.annotation.SuppressLint;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.google.android.material.progressindicator.LinearProgressIndicator;
import com.petersoboyejo.tasktracker.R;
import com.petersoboyejo.tasktracker.api.models.LeagueListItem;

import java.util.List;

public class LeaguesAdapter extends RecyclerView.Adapter<LeaguesAdapter.ActiveEventsHolder> {

    private final List<LeagueListItem> eventsList;
    public LeaguesAdapter(List<LeagueListItem> eventsList) {
        this.eventsList = eventsList;
    }

    @NonNull
    @Override
    public ActiveEventsHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_league_card, parent, false);
        return new ActiveEventsHolder(view);
    }

    @SuppressLint("SetTextI18n")
    @Override
    public void onBindViewHolder(@NonNull ActiveEventsHolder holder, int position) {
        LeagueListItem event = eventsList.get(position);
        holder.eventTitle.setText(event.getTitle());
        holder.hostName.setText("Hosted by " + event.getHost().getDisplayName());
        holder.participants.setText(event.getParticipantCount() + " Participants");
        holder.timeStarted.setText("Started " + event.getStartDateAsDays() + "d ago");
        holder.timeEnds.setText("Ends in " + event.getEndDateAsDays() + " days");
        holder.progressIndicator.setProgress(event.getProgress());
        holder.progressTV.setText("Your progress ("+ event.getTasksCompleted() + "/" + event.getTotalTasks() +")");
        holder.progressPercentageTV.setText(event.getProgress() + "%");
    }

    @Override
    public int getItemCount() {
        return eventsList.size();
    }

    static class ActiveEventsHolder extends RecyclerView.ViewHolder {
        TextView eventTitle, hostName, timeStarted, timeEnds, participants;
        TextView progressTV, progressPercentageTV;
        LinearProgressIndicator progressIndicator;
        public ActiveEventsHolder(@NonNull View itemView) {
            super(itemView);
            eventTitle = itemView.findViewById(R.id.tvEventTitle);
            hostName = itemView.findViewById(R.id.tvEventHost);
            timeStarted = itemView.findViewById(R.id.tvStarted);
            timeEnds = itemView.findViewById(R.id.tvEndsIn);
            participants = itemView.findViewById(R.id.tvParticipants);
            progressIndicator = itemView.findViewById(R.id.progressTasks);
            progressTV = itemView.findViewById(R.id.progressTV);
            progressPercentageTV = itemView.findViewById(R.id.progressPercentTV);

        }
    }

}
