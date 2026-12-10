package edu.uml.group8.tasktracker.adapters;

import android.annotation.SuppressLint;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.google.android.material.progressindicator.LinearProgressIndicator;
import edu.uml.group8.tasktracker.R;
import edu.uml.group8.tasktracker.api.models.League;

import java.util.Collections;
import java.util.List;

public class LeaguesAdapter extends RecyclerView.Adapter<LeaguesAdapter.ActiveEventsHolder> {

    private static List<League> eventsList = Collections.emptyList();
    private final OnLeaguesListener listener;
    private Context context;
    public LeaguesAdapter(List<League> eventsList, OnLeaguesListener listener) {
        this.eventsList = eventsList;
        this.listener = listener;
    }

    @NonNull
    @Override
    public ActiveEventsHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.league_card_item, parent, false);
        return new ActiveEventsHolder(view, listener);
    }

    @SuppressLint("SetTextI18n")
    @Override
    public void onBindViewHolder(@NonNull ActiveEventsHolder holder, int position) {
        if (holder.itemView.getContext() != null)
            context = holder.itemView.getContext();

        League event = eventsList.get(position);
        holder.eventTitle.setText(event.getTitle());
        holder.hostName.setText(context.getString(R.string.card_event_host,
                event.getHost().getDisplayName()));
        holder.participants.setText(context.getString(R.string.card_num_participants,
                event.getParticipantCount()));
        holder.timeStarted.setText(context.getString(R.string.card_num_days_active,
                event.getStartDateAsDays()));
        holder.timeEnds.setText(context.getString(R.string.card_num_days_left, event.getEndDateAsDays()));
        holder.progressIndicator.setProgress(event.getProgress());
        holder.progressTV.setText(context.getString(R.string.card_progress, event.getTasksCompleted(),
                event.getTotalTasks()));
        holder.progressPercentageTV.setText(context.getString(R.string.card_percent_progress,
                event.getProgress()));
    }

    @Override
    public int getItemCount() {
        return eventsList.size();
    }

    static class ActiveEventsHolder extends RecyclerView.ViewHolder {
        TextView eventTitle, hostName, timeStarted, timeEnds, participants;
        TextView progressTV, progressPercentageTV;
        LinearProgressIndicator progressIndicator;
        Button viewLeagueButton;
        public ActiveEventsHolder(@NonNull View itemView, OnLeaguesListener listener) {
            super(itemView);
            eventTitle = itemView.findViewById(R.id.submissionUserNameTV);
            hostName = itemView.findViewById(R.id.submissionTaskNameTV);
            timeStarted = itemView.findViewById(R.id.leagueDetailsStartDateTV);
            timeEnds = itemView.findViewById(R.id.leagueDetailsEndDateTV);
            participants = itemView.findViewById(R.id.tvParticipants);
            progressIndicator = itemView.findViewById(R.id.leagueDetailsProgressBar);
            progressTV = itemView.findViewById(R.id.leagueDetailsProgressTV);
            progressPercentageTV = itemView.findViewById(R.id.leagueDetailsProgressPercentTV);
            viewLeagueButton = itemView.findViewById(R.id.viewLeagueButton);

            // Button Listeners
            viewLeagueButton.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    int currentPosition = getBindingAdapterPosition();
                    if (currentPosition != RecyclerView.NO_POSITION && listener != null) {
                        listener.onViewEventClicked(currentPosition);
                    }
                }
            });

        }
    }

}
