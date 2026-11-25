package edu.uml.group8.tasktracker.api.models;

import edu.uml.group8.tasktracker.api.Utils;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

import java.util.Calendar;
import java.util.List;

public class CreateLeagueRequest {
    String title;
    Calendar start, end;
    List<TaskCreationItem> tasks;
    public CreateLeagueRequest(String title, Calendar start, Calendar end, List<TaskCreationItem> tasks) {
        this.title = title;
        this.start = start;
        this.end = end;
        this.tasks = tasks;
    }

    public JSONObject toJSON() throws JSONException {
        JSONObject obj = new JSONObject();
        obj.put("title", title);
        obj.put("start_date", Utils.toISODate(start));
        obj.put("end_date", Utils.toISODate(end));
        JSONArray tasksArr = new JSONArray();
        for (int i = 0; i < tasks.size(); i++) {
            TaskCreationItem task = (TaskCreationItem) tasks.get(i);
            JSONObject taskObj = new JSONObject();
            taskObj.put("title", task.getTitle());
            taskObj.put("description", task.getDescription());
            taskObj.put("points", task.getPoints());
            taskObj.put("accepts_image", task.isAcceptsImage());
            tasksArr.put(taskObj);
        }
        obj.put("tasks", tasksArr);
        return obj;
    }

}
