package edu.uml.group8.tasktracker.api.models;

import org.json.JSONException;
import org.json.JSONObject;

public class Task {
    private final String id, title, points, description;
    public Task(String json) throws JSONException {
        JSONObject obj = new JSONObject(json);
        this.id = obj.optString("id");
        this.title = obj.optString("title");
        this.points = obj.optString("points");
        this.description = obj.optString("description");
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

}
