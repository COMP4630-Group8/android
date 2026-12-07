package edu.uml.group8.tasktracker.api.models;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class UserSummary extends User {
    List<Summary> summaries = new ArrayList<>();
    public UserSummary(String json) throws JSONException, IOException {
        super(json);
        JSONObject obj = new JSONObject(json);
        JSONArray summariesArr = new JSONArray(obj.optJSONArray("summaries"));
        for (int i = 0; i < summariesArr.length(); i++) {
            Summary s = new Summary(summariesArr.get(i).toString());
            this.summaries.add(s);
        }
    }
}
