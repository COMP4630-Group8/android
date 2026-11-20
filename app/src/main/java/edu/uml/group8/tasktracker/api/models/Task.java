package edu.uml.group8.tasktracker.api.models;

import org.json.JSONException;
import org.json.JSONObject;

import java.io.IOException;

public class Task {
    private final String id, title, description, leagueID, leagueTitle;
    private final int points;
    private final boolean completed;
    private final boolean acceptsImage;
    private final TaskStatus status;
    public Task(String json) throws JSONException, IOException {
        JSONObject obj = new JSONObject(json);
        this.id = obj.optString("id");
        this.title = obj.optString("title");
        this.points = obj.optInt("points");
        this.leagueID = obj.optString("league_id");
        this.leagueTitle = obj.optString("league_title");
        this.description = obj.optString("description");
        this.acceptsImage = obj.optBoolean("accepts_image");
        this.completed = obj.optBoolean("completed");
        JSONObject statusObj = obj.optJSONObject("status");
        if (statusObj != null) {
            this.status = new TaskStatus(statusObj.toString());
        } else {
            throw new IOException("Unable to parse status data from Task");
        }
    }

    public String getLeagueTitle() {
        return leagueTitle;
    }

    public boolean isCompleted() {
        return completed;
    }

    public String getId() {
        return id;
    }

    public String getTitle() {
        return title;
    }

    public int getPoints() {
        return points;
    }

    public String getDescription() {
        return description;
    }
    public boolean isAcceptsImage() {
        return acceptsImage;
    }

    public String getLeagueID() {
        return leagueID;
    }

    public TaskStatus getStatus() {
        return status;
    }

}
