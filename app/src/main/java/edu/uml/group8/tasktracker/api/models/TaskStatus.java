package edu.uml.group8.tasktracker.api.models;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

import java.util.ArrayList;
import java.util.List;

public class TaskStatus {
    private final boolean completed;
    private final List<User> completedBy;
    public TaskStatus(String json) throws JSONException {
        JSONObject obj = new JSONObject(json);
        this.completed = obj.optBoolean("completed");
        this.completedBy = new ArrayList<User>();
        JSONArray completedArr = obj.optJSONArray("completed_by");
        if (completedArr != null) {
            for (int i = 0; i < completedArr.length(); i++) {
                JSONObject userObj = (JSONObject) completedArr.get(i);
                this.completedBy.add(new User(userObj.toString()));
            }
        }
    }

    public boolean isCompleted() {
        return completed;
    }

    public List<User> getCompletedBy() {
        return completedBy;
    }

}
