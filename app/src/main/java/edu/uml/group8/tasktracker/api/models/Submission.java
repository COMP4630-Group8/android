package edu.uml.group8.tasktracker.api.models;

import android.os.Build;

import org.json.JSONException;
import org.json.JSONObject;

import java.io.IOException;
import java.time.Instant;
import java.time.LocalDate;
import java.time.ZoneId;

public class Submission {
    private final String id, summary, imageURL;
    private final User user;
    private final Task task;
    private LocalDate dateCreated;

    public Submission(String json) throws JSONException, IOException {
        JSONObject obj = new JSONObject(json);
        JSONObject userObj = obj.optJSONObject("created_by");
        JSONObject taskObj = obj.optJSONObject("task");

        this.id = obj.optString("id");
        this.summary = obj.isNull("summary") ? null : obj.optString("summary", null);
        this.imageURL = obj.isNull("image_url") ? null : obj.optString("image_url", null);

        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
            this.dateCreated = Instant.parse(obj.optString("date_created")).atZone(ZoneId.systemDefault()).toLocalDate();
        }

        if (userObj != null && taskObj != null) {
            this.user = new User(userObj.toString());
            this.task = new Task(taskObj.toString());
        } else {
            throw new IOException("Could not parse user object from response");
        }
    }

    public LocalDate getDateCreated() {
        return dateCreated;
    }

    public String getImageURL() {
        return imageURL;
    }

    public String getSummary() {
        return summary;
    }

    public Task getTask() {
        return task;
    }

    public String getId() {
        return id;
    }
    public User getUser() {
        return user;
    }

    @Override
    public String toString() {
        return "Submission{" +
                "id='" + id + '\'' +
                ", summary='" + summary + '\'' +
                ", user=" + user +
                ", task=" + task +
                ", dateCreated=" + dateCreated +
                '}';
    }
}
