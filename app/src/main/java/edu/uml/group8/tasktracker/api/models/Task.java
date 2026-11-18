package edu.uml.group8.tasktracker.api.models;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

import java.io.IOException;

public class Task {
    private final String id, title, points, description, leagueID;
    private final boolean acceptsImage;
    private final TaskStatus status;
    public Task(String json) throws JSONException, IOException {
        JSONObject obj = new JSONObject(json);
        this.id = obj.optString("id");
        this.title = obj.optString("title");
        this.points = obj.optString("points");
        this.leagueID = obj.optString("league_id");
        this.description = obj.optString("description");
        this.acceptsImage = obj.optBoolean("accepts_image");
        JSONObject statusObj = obj.optJSONObject("status");
        if (statusObj != null) {
            this.status = new TaskStatus(statusObj.toString());
        } else {
            throw new IOException("Unable to parse status data from Task");
        }
    }

    public String getId() {
        return id;
    }

    public String getTitle() {
        return title;
    }

    public String getPoints() {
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
