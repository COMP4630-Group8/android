package edu.uml.group8.tasktracker.api.models;

import android.os.Build;

import org.json.JSONException;
import org.json.JSONObject;

import java.time.Instant;
import java.time.LocalDate;
import java.time.ZoneId;

public class User {
    LocalDate dateCreated;
    int pointsEarned;
    public String id, displayName, fullName;
    public User(String json) throws JSONException {
        JSONObject obj = new JSONObject(json);
        this.id = obj.optString("id");
        this.displayName = obj.optString("display_name");
        this.fullName = obj.optString("full_name");
        this.pointsEarned = obj.optInt("points_earned");
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
            this.dateCreated = Instant.parse(obj.optString("date_created")).atZone(ZoneId.systemDefault()).toLocalDate();
        }
    }

    public String getFullName() {
        return fullName;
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
