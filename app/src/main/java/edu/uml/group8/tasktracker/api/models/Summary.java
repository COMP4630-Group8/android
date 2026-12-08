package edu.uml.group8.tasktracker.api.models;

import org.json.JSONException;
import org.json.JSONObject;

import java.io.IOException;

public class Summary {

    private final String id;
    private final int ranking, tasksCompleted;
    private final int pointsEarned;
    private final League league;

    public Summary(String json) throws JSONException, IOException {
        JSONObject obj = new JSONObject(json);
        this.id = obj.optString("id");
        this.ranking = obj.optInt("ranking");
        this.pointsEarned = obj.optInt("points_earned");
        this.tasksCompleted = obj.optInt("tasks_completed");

        JSONObject leagueObj = obj.optJSONObject("league");
        if (leagueObj != null) {
            this.league = new League(leagueObj.toString());
        } else {
            throw new IOException("Failed to parse league data from Summary");
        }
    }

    public int getTasksCompleted() {
        return tasksCompleted;
    }

    public String getId() {
        return id;
    }

    public int getRanking() {
        return ranking;
    }

    public int getPointsEarned() {
        return pointsEarned;
    }

    public League getLeague() {
        return league;
    }

}
