package edu.uml.group8.tasktracker.api.models;

import org.json.JSONException;
import org.json.JSONObject;

public class Participant {
    private final int points, tasksCompleted;
    private final User user;
    public Participant(String json) throws JSONException {
        JSONObject obj = new JSONObject(json);
        JSONObject userObj = obj.getJSONObject("user");
        this.points = obj.optInt("points");
        this.tasksCompleted = obj.optInt("tasks_completed");
        this.user = new User(userObj.toString());
    }

    public int getPoints() {
        return points;
    }

    public int getTasksCompleted() {
        return tasksCompleted;
    }

    public User getUser() {
        return user;
    }

}
