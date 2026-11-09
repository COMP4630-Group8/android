package com.petersoboyejo.tasktracker.api.models;

import org.json.JSONException;
import org.json.JSONObject;

import java.time.Instant;
import java.time.LocalDate;
import java.time.ZoneId;

public class User {
    LocalDate dateCreated;
    int pointsEarned;
    public String id, displayName;
    public User(String json) throws JSONException {
        JSONObject obj = new JSONObject(json);
        this.id = obj.optString("id");
        this.displayName = obj.optString("display_name");
        this.pointsEarned = obj.optInt("points_earned");
        this.dateCreated = Instant.parse(obj.optString("date_created")).atZone(ZoneId.systemDefault()).toLocalDate();
    }

    public LocalDate getDateCreated() {
        return dateCreated;
    }

    public String getId() {
        return id;
    }

    public String getDisplayName() {
        return displayName;
    }

    public int getPointsEarned() {
        return pointsEarned;
    }
}
