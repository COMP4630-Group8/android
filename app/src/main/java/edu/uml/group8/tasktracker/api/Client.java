package edu.uml.group8.tasktracker.api;

import android.content.Context;
import android.net.Uri;

import androidx.annotation.Nullable;

import edu.uml.group8.tasktracker.api.models.CreateLeagueRequest;
import edu.uml.group8.tasktracker.api.models.League;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;

import edu.uml.group8.tasktracker.api.models.Participant;
import edu.uml.group8.tasktracker.api.models.Submission;
import edu.uml.group8.tasktracker.api.models.Task;
import okhttp3.MediaType;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.RequestBody;
import okhttp3.Response;

public class Client {
    private static final String BASE_URL = "http://127.0.0.1:8080";
    private final OkHttpClient client;
    private final Context context;
    public Client(Context context) {
        this.context = context;
        this.client = new OkHttpClient();
    }

    // League requests
    public List<League> getLeagues() throws JSONException {
        List<League> events = new ArrayList<>();
        String responseExample = loadJSONFromAsset(context, "leagues.json");
        JSONArray jsonArray = new JSONArray(responseExample);
        for (int i = 0; i < jsonArray.length(); i++) {
            League event = new League(jsonArray.get(i).toString());
            events.add(event);
        }
        return events;
    }

    public League getLeague(String id) throws JSONException, IOException {
        String responseExample = loadJSONFromAsset(context, "leagues.json");
        JSONArray jsonArray = new JSONArray(responseExample);
        for (int i = 0; i < jsonArray.length(); i++) {
            JSONObject obj = (JSONObject) jsonArray.get(i);
            String leagueID = obj.optString("id");
            if (leagueID.equals(id))   {
                return new League(obj.toString());
            }
        }
        throw new IOException("Could not find a league with the ID provided");
    }

    public League createLeague(CreateLeagueRequest req) throws JSONException {
        JSONObject data;
        String payload = req.toJSON().toString();
        RequestBody body = RequestBody.create(payload, MediaType.get("application/json; charset=utf-8"));
        Request request = new Request.Builder().url(BASE_URL + "/leagues/create").post(body).build();
        try {
            Response response = client.newCall(request).execute();
            if (!response.isSuccessful()) {
                throw new IOException("Error: Failed to complete request.");
            }
            data = new JSONObject(response.body().string()).optJSONObject("data");
            if (data == null) {
                throw new IOException("Failed to parse response");
            }
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
        return new League(data.toString());
    }

    // Task requests

    public Task getTask(String leagueID, String id) throws JSONException, IOException {
        String responseExample = loadJSONFromAsset(context, "tasks.json");
        JSONArray jsonArray = new JSONArray(responseExample);
        for (int i = 0; i < jsonArray.length(); i++) {
            JSONObject obj = (JSONObject) jsonArray.get(i);
            String taskID = obj.optString("id");
            if (taskID.equals(id))   {
                return new Task(obj.toString());
            }
        }
        throw new IOException("Could not find a task with the ID provided");
    }

    public List<Task> getTasks(String leagueID) throws JSONException, IOException {
        List<Task> tasks = new ArrayList<Task>();
        String responseExample = loadJSONFromAsset(context, "tasks.json");
        JSONArray jsonArr = new JSONArray(responseExample);
        for (int i = 0; i < jsonArr.length(); i++) {
            JSONObject obj = (JSONObject) jsonArr.get(i);
            tasks.add(new Task(obj.toString()));
        }
        return tasks;
    }

    public List<Task> getAgenda() throws JSONException, IOException {
        List<Task> tasks = new ArrayList<Task>();
        String responseExample = loadJSONFromAsset(context, "tasks.json");
        JSONArray jsonArr = new JSONArray(responseExample);
        for (int i = 0; i < jsonArr.length(); i++) {
            JSONObject obj = (JSONObject) jsonArr.get(i);
            Task task = new Task(obj.toString());
            if (!task.isCompleted()) tasks.add(task);
        }
        return tasks;
    }

    // Submission Requests

    public List<Submission> getLeagueSubmissions(String leagueID) throws JSONException, IOException {
        List<Submission> submissions = new ArrayList<>();
        String responseExample = loadJSONFromAsset(context, "league_submissions.json");
        JSONArray jsonArray = new JSONArray(responseExample);
        for (int i = 0; i < jsonArray.length(); i++) {
            Submission submission = new Submission(jsonArray.get(i).toString());
            submissions.add(submission);
        }
        return submissions;
    }

    public List<Submission> getLeagueSubmissions(String leagueID, String taskID) throws JSONException, IOException {
        List<Submission> submissions = new ArrayList<>();
        String responseExample = loadJSONFromAsset(context, "league_submissions.json");
        JSONArray jsonArray = new JSONArray(responseExample);
        for (int i = 0; i < jsonArray.length(); i++) {
            Submission submission = new Submission(jsonArray.get(i).toString());
            submissions.add(submission);
        }
        return submissions;
    }

    public Submission createSubmission(String leagueID, String taskID, String notes, @Nullable Uri imageUri) throws JSONException, IOException {
        JSONObject data;
        JSONObject req = new JSONObject(); // TODO: Form HTTP request
        String payload = req.toString();
        RequestBody body = RequestBody.create(payload, MediaType.get("application/json; charset=utf-8"));
        Request request = new Request.Builder().url(BASE_URL + "/leagues/create").post(body).build();
        try {
            Response response = client.newCall(request).execute();
            if (!response.isSuccessful()) {
                throw new IOException("Error: Failed to complete request.");
            }
            data = new JSONObject(response.body().string()).optJSONObject("data");
            if (data == null) {
                throw new IOException("Failed to parse response");
            }
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
        return new Submission(data.toString());
    }

    public List<Submission> getSubmissionsFeed() throws JSONException, IOException {
        List<Submission> submissions = new ArrayList<>();
        String responseExample = loadJSONFromAsset(context, "league_submissions.json");
        JSONArray jsonArray = new JSONArray(responseExample);
        for (int i = 0; i < jsonArray.length(); i++) {
            Submission submission = new Submission(jsonArray.get(i).toString());
            submissions.add(submission);
        }
        return submissions;
    }

    // Participants requests
    public List<Participant> getParticipants(String leagueID) throws JSONException {
        List<Participant> participants = new ArrayList<>();
        String responseExample = loadJSONFromAsset(context, "participants.json");
        JSONArray jsonArray = new JSONArray(responseExample);
        for (int i = 0; i < jsonArray.length(); i++) {
            Participant p = new Participant(jsonArray.get(i).toString());
            participants.add(p);
        }
        return participants;
    }

    // Used from testing and debugging
    private String loadJSONFromAsset(Context context, String fileName) {
        String json = null;
        try {
            InputStream is = context.getAssets().open(fileName);
            int size = is.available();
            byte[] buffer = new byte[size];
            is.read(buffer);
            is.close();
            json = new String(buffer, StandardCharsets.UTF_8);
        } catch (IOException ex) {
            ex.printStackTrace();
            return null;
        }
        return json;
    }

}
