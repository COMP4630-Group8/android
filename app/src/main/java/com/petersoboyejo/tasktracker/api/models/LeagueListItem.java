package com.petersoboyejo.tasktracker.api.models;

import static com.petersoboyejo.tasktracker.api.Utils.getDaysAgo;

import org.json.JSONException;
import org.json.JSONObject;

import java.time.Instant;
import java.time.LocalDate;
import java.time.ZoneId;

public class LeagueListItem {
    LocalDate dateCreated, startDate, endDate;
    String id, title, inviteCode;
    User host;
    int participantCount, progress, totalTasks, tasksCompleted;
    public LeagueListItem(String json) throws JSONException {
        JSONObject obj = new JSONObject(json);
        this.id = obj.optString("id");
        this.title = obj.optString("title");
        this.totalTasks = obj.optInt("total_tasks");
        this.tasksCompleted = obj.optInt("tasks_completed");
        this.inviteCode = obj.optString("invite_code");
        this.participantCount = obj.optInt("participant_count", -1);
        this.progress = obj.optInt("progress");
        this.dateCreated = Instant.parse(obj.optString("date_created")).atZone(ZoneId.systemDefault()).toLocalDate();
        this.startDate = Instant.parse(obj.optString("start_date")).atZone(ZoneId.systemDefault()).toLocalDate();
        this.endDate = Instant.parse(obj.optString("end_date")).atZone(ZoneId.systemDefault()).toLocalDate();
        this.host = new User(obj.getJSONObject("host").toString());
    }

    public LocalDate getDateCreated() {
        return dateCreated;
    }

    public LocalDate getStartDate() {
        return startDate;
    }

    public long getStartDateAsDays() {
        return getDaysAgo(startDate);
    }

    public LocalDate getEndDate() {
        return endDate;
    }

    public long getEndDateAsDays() {
        return getDaysAgo(endDate);
    }

    public String getId() {
        return id;
    }

    public String getTitle() {
        return title;
    }

    public String getInviteCode() {
        return inviteCode;
    }

    public User getHost() {
        return host;
    }

    public int getParticipantCount() {
        return participantCount;
    }

    public int getProgress() {
        return progress;
    }

    public int getTotalTasks() {
        return totalTasks;
    }

    public int getTasksCompleted() {
        return tasksCompleted;
    }
}
