package edu.uml.group8.tasktracker.api;

import android.content.ContentResolver;
import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import android.provider.OpenableColumns;
import android.webkit.MimeTypeMap;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

import edu.uml.group8.tasktracker.AppPreferences;
import edu.uml.group8.tasktracker.api.models.CreateLeagueRequest;
import edu.uml.group8.tasktracker.api.models.League;
import edu.uml.group8.tasktracker.api.models.Participant;
import edu.uml.group8.tasktracker.api.models.Submission;
import edu.uml.group8.tasktracker.api.models.Task;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

import edu.uml.group8.tasktracker.api.models.UserSummary;
import okhttp3.MediaType;
import okhttp3.MultipartBody;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.RequestBody;
import okhttp3.Response;
import okio.BufferedSink;
import okio.Okio;
import okio.Source;

public class Client {
    private static final String BASE_URL = "https://tracker.petersoboyejo.com/api";
//    private static final String TEST_KEY = "eyJhbGciOiJIUzI1NiIsInR5cCI6IkpXVCJ9.eyJpZCI6IjZiMDY3YzlkZDcxNWIzNzAwY2I4NjJjNyIsImlhdCI6MTc5NTU4NzIyOSwiZXhwIjoxNzk4MTc5MjI5fQ.lPNRS6ENFMLIMR12dNzsRG5XHMdqnNuPH0p2ApecBck";
    private final OkHttpClient client;
    private final Context context;
    
    private final String authKey;

    public Client(Context context) {
        this.context = context;
        this.client = new OkHttpClient();
        this.authKey = AppPreferences.getAuthToken(context);
    }

    public List<League> getLeagues() throws JSONException {
        JSONArray data;
        List<League> leagues = new ArrayList<>();
        Request request = new Request.Builder()
                .url(BASE_URL + "/leagues/")
                .addHeader("Accept", "application/json")
                .addHeader("Authorization", authKey)
                .build();
        try {
            Response response = client.newCall(request).execute();
            if (!response.isSuccessful()) {
                JSONObject responseObject = new JSONObject(response.body().string());
                if (responseObject.has("message")) {
                    String errorResponse = responseObject.optString("message");
                    throw new IOException(errorResponse);
                } else {
                    throw new IOException("Internal Server Error");
                }
            }
            data = new JSONObject(response.body().string()).optJSONArray("data");
            if (data == null) {
                throw new IOException("Failed to parse response");
            }
            for (int i = 0; i < data.length(); i++) {
                JSONObject obj = (JSONObject) data.get(i);
                League league = new League(obj.toString());
                leagues.add(league);
            }
        } catch (IOException e) {
            throw new RuntimeException(e.getMessage());
        }
        return leagues;
    }

    public League joinLeague(String code) throws JSONException {
        League league;
        JSONObject data;
        Request request = new Request.Builder()
                .url(BASE_URL + "/leagues/join?code=" + code)
                .addHeader("Accept", "application/json")
                .addHeader("Authorization", authKey)
                .put(RequestBody.create(new byte[0], null)) // empty body
                .build();
        try {
            Response response = client.newCall(request).execute();
            if (!response.isSuccessful()) {
                JSONObject responseObject = new JSONObject(response.body().string());
                if (responseObject.has("message")) {
                    String errorResponse = responseObject.optString("message");
                    throw new IOException(errorResponse);
                } else {
                    throw new IOException("Internal Server Error");
                }
            }
            data = new JSONObject(response.body().string()).optJSONObject("data");
            if (data == null) {
                throw new IOException("Failed to parse response");
            }
            league = new League(data.toString());
        } catch (IOException e) {
            throw new RuntimeException(e.getMessage());
        }
        return league;
    }

    public League getLeague(String leagueID) throws JSONException, IOException {
        League league;
        JSONObject data;
        Request request = new Request.Builder()
                .url(BASE_URL + "/leagues/" + leagueID)
                .addHeader("Accept", "application/json")
                .addHeader("Authorization", authKey)
                .build();
        try {
            Response response = client.newCall(request).execute();
            if (!response.isSuccessful()) {
                JSONObject responseObject = new JSONObject(response.body().string());
                if (responseObject.has("message")) {
                    String errorResponse = responseObject.optString("message");
                    throw new IOException(errorResponse);
                } else {
                    throw new IOException("Internal Server Error");
                }
            }
            data = new JSONObject(response.body().string()).optJSONObject("data");
            if (data == null) {
                throw new IOException("Failed to parse response");
            }
            league = new League(data.toString());
        } catch (IOException e) {
            throw new RuntimeException(e.getMessage());
        }
        return league;
    }

    public Task getTask(String leagueID, String taskID) throws JSONException, IOException {
        Task task;
        JSONObject data;
        Request request = new Request.Builder()
                .url(BASE_URL + "/leagues/" + leagueID + "/tasks/" + taskID)
                .addHeader("Accept", "application/json")
                .addHeader("Authorization", authKey)
                .build();
        try {
            Response response = client.newCall(request).execute();
            if (!response.isSuccessful()) {
                JSONObject responseObject = new JSONObject(response.body().string());
                if (responseObject.has("message")) {
                    String errorResponse = responseObject.optString("message");
                    throw new IOException(errorResponse);
                } else {
                    throw new IOException("Internal Server Error");
                }
            }
            data = new JSONObject(response.body().string()).optJSONObject("data");
            if (data == null) {
                throw new IOException("Failed to parse response");
            }
            task = new Task(data.toString());
        } catch (IOException e) {
            throw new RuntimeException(e.getMessage());
        }
        return task;
    }

    public List<Task> getTasks(String leagueID) throws JSONException, IOException {
        JSONArray data;
        List<Task> tasks = new ArrayList<>();
        Request request = new Request.Builder()
                .url(BASE_URL + "/leagues/" + leagueID + "/tasks")
                .addHeader("Accept", "application/json")
                .addHeader("Authorization", authKey)
                .build();
        try {
            Response response = client.newCall(request).execute();
            if (!response.isSuccessful()) {
                JSONObject responseObject = new JSONObject(response.body().string());
                if (responseObject.has("message")) {
                    String errorResponse = responseObject.optString("message");
                    throw new IOException(errorResponse);
                } else {
                    throw new IOException("Internal Server Error");
                }
            }
            data = new JSONObject(response.body().string()).optJSONArray("data");
            if (data == null) {
                throw new IOException("Failed to parse response");
            }
            for (int i = 0; i < data.length(); i++) {
                JSONObject obj = (JSONObject) data.get(i);
                Task task = new Task(obj.toString());
                tasks.add(task);
            }
        } catch (IOException e) {
            throw new RuntimeException(e.getMessage());
        }
        return tasks;
    }

    public List<Task> getAgenda() throws JSONException, IOException {
        JSONArray data;
        List<Task> tasks = new ArrayList<>();
        Request request = new Request.Builder()
                .url(BASE_URL + "/user/agenda")
                .addHeader("Accept", "application/json")
                .addHeader("Authorization", authKey)
                .build();
        try {
            Response response = client.newCall(request).execute();
            if (!response.isSuccessful()) {
                JSONObject responseObject = new JSONObject(response.body().string());
                if (responseObject.has("message")) {
                    String errorResponse = responseObject.optString("message");
                    throw new IOException(errorResponse);
                } else {
                    throw new IOException("Internal Server Error");
                }
            }
            data = new JSONObject(response.body().string()).optJSONArray("data");
            if (data == null) {
                throw new IOException("Failed to parse response");
            }
            for (int i = 0; i < data.length(); i++) {
                JSONObject obj = (JSONObject) data.get(i);
                Task task = new Task(obj.toString());
                tasks.add(task);
            }
        } catch (IOException e) {
            throw new RuntimeException(e.getMessage());
        }
        return tasks;
    }

    public List<Submission> getLeagueSubmissions(String leagueID) throws JSONException {
        JSONArray data;
        List<Submission> submissions = new ArrayList<>();
        Request request = new Request.Builder()
                .url(BASE_URL + "/leagues/" + leagueID + "/submissions")
                .addHeader("Accept", "application/json")
                .addHeader("Authorization", authKey)
                .build();
        try {
            Response response = client.newCall(request).execute();
            if (!response.isSuccessful()) {
                JSONObject responseObject = new JSONObject(response.body().string());
                if (responseObject.has("message")) {
                    String errorResponse = responseObject.optString("message");
                    throw new IOException(errorResponse);
                } else {
                    throw new IOException("Internal Server Error");
                }
            }
            data = new JSONObject(response.body().string()).optJSONArray("data");
            if (data == null) {
                throw new IOException("Failed to parse response");
            }
            for (int i = 0; i < data.length(); i++) {
                JSONObject obj = (JSONObject) data.get(i);
                Submission submission = new Submission(obj.toString());
                submissions.add(submission);
            }
        } catch (IOException e) {
            throw new RuntimeException(e.getMessage());
        }
        return submissions;
    }

    // Fetch Task Submissions by League ID and Task ID - HTTP GET  /api/leagues/:league_id/submissions?task=:task_id
    public List<Submission> getTaskSubmissions(String leagueID, String taskID) throws JSONException, IOException {
        JSONArray data;
        List<Submission> submissions = new ArrayList<>();
        Request request = new Request.Builder()
                .url(BASE_URL + "/leagues/" + leagueID + "/submissions?task=" + taskID)
                .addHeader("Accept", "application/json")
                .addHeader("Authorization", authKey)
                .build();
        try {
            Response response = client.newCall(request).execute();
            if (!response.isSuccessful()) {
                JSONObject responseObject = new JSONObject(response.body().string());
                if (responseObject.has("message")) {
                    String errorResponse = responseObject.optString("message");
                    throw new IOException(errorResponse);
                } else {
                    throw new IOException("Internal Server Error");
                }
            }
            data = new JSONObject(response.body().string()).optJSONArray("data");
            if (data == null) {
                throw new IOException("Failed to parse response");
            }
            for (int i = 0; i < data.length(); i++) {
                JSONObject obj = (JSONObject) data.get(i);
                Submission submission = new Submission(obj.toString());
                submissions.add(submission);
            }
        } catch (IOException e) {
            throw new RuntimeException(e.getMessage());
        }
        return submissions;
    }

    // Fetch Feed - HTTP GET  /api/user/feed
    public List<Submission> getSubmissionsFeed() throws JSONException, IOException {
        List<Submission> submissions = new ArrayList<>();
        JSONArray data;
        Request request = new Request.Builder()
                .url(BASE_URL + "/user/feed")
                .addHeader("Accept", "application/json")
                .addHeader("Authorization", authKey)
                .build();
        try {
            Response response = client.newCall(request).execute();
            if (!response.isSuccessful()) {
                throw new IOException("Failed to complete request.");
            }
            data = new JSONObject(response.body().string()).optJSONArray("data");
            if (data == null) {
                throw new IOException("Failed to parse response");
            }
            for (int i = 0; i < data.length(); i++) {
                Submission submission = new Submission(data.get(i).toString());
                submissions.add(submission);
            }
        } catch (IOException e) {
            throw new RuntimeException(e.getMessage());
        }
        return submissions;
    }

    // Create League - HTTP POST (JSON Body) /api/leagues/create
    public League createLeague(CreateLeagueRequest req) throws JSONException {
        JSONObject data;
        String payload = req.toJSON().toString();
        RequestBody body = RequestBody.create(payload, MediaType.get("application/json; charset=utf-8"));
        Request request = new Request.Builder()
                .url(BASE_URL + "/leagues/create")
                .addHeader("Accept", "application/json")
                .addHeader("Authorization", authKey)
                .post(body)
                .build();
        try {
            Response response = client.newCall(request).execute();
            if (!response.isSuccessful()) {
                throw new IOException("Failed to complete request.");
            }
            data = new JSONObject(response.body().string()).optJSONObject("data");
            if (data == null) {
                throw new IOException("Failed to parse response");
            }
        } catch (IOException e) {
            throw new RuntimeException(e.getMessage());
        }
        return new League(data.toString());
    }

    // Submit Proof (Text Only or Image) - HTTP POST (Multi-Part Body) /api/leagues/:league_id/submit
    public Submission createSubmission(String leagueID, String taskID, String summary, @Nullable Uri image) throws JSONException, IOException {
        Response response;
        JSONObject jsonResponse;
        RequestBody body;

        if (image != null) {
            String fileName = generateFileName(image);
            RequestBody imageBody = createRequestBodyFromUri(context, image);
            body = new MultipartBody.Builder().setType(MultipartBody.FORM)
                    .addFormDataPart("summary", summary)
                    .addFormDataPart("task_id", taskID)
                    .addFormDataPart("image", fileName, imageBody)
                    .build();
        } else {
            body = new MultipartBody.Builder().setType(MultipartBody.FORM)
                    .addFormDataPart("summary", summary)
                    .addFormDataPart("task_id", taskID)
                    .build();
        }

        Request request = new Request.Builder()
                .url(BASE_URL + "/leagues/" + leagueID + "/submit")
                .post(body)
                .addHeader("Authorization", authKey)
                .build();

        try {
            response = client.newCall(request).execute();
            jsonResponse = new JSONObject(response.body().string());
            if (!response.isSuccessful()) {
                throw new IOException(jsonResponse.optString("message"));
            }
        } catch (IOException e) {
            throw new RuntimeException(e.getMessage());
        }
        JSONObject data = jsonResponse.optJSONObject("data");
        if (data == null) {
            throw new IOException("Internal Server Error");
        }

        return new Submission(data.toString());

    }

    // Get League Members - HTTP GET /api/leagues/:league_id/members
    public List<Participant> getParticipants(String leagueID) throws JSONException {
        List<Participant> participants = new ArrayList<>();
        JSONArray data;
        Request request = new Request.Builder()
                .url(BASE_URL + "/leagues/" + leagueID + "/members")
                .addHeader("Accept", "application/json")
                .addHeader("Authorization", authKey)
                .build();
        try {
            Response response = client.newCall(request).execute();
            if (!response.isSuccessful()) {
                throw new IOException("Failed to complete request.");
            }
            data = new JSONObject(response.body().string()).optJSONArray("data");
            if (data == null) {
                throw new IOException("Failed to parse response");
            }
            for (int i = 0; i < data.length(); i++) {
                Participant participant = new Participant(data.get(i).toString());
                participants.add(participant);
            }
        } catch (IOException e) {
            throw new RuntimeException(e.getMessage());
        }
        return participants;
    }

    public UserSummary getUserSummary() throws JSONException {
        UserSummary um;
        JSONObject responseData;
        Request request = new Request.Builder()
                .url(BASE_URL + "/user/summary")
                .addHeader("Accept", "application/json")
                .addHeader("Authorization", authKey)
                .build();
        try {
            Response response = client.newCall(request).execute();
            if (!response.isSuccessful()) {
                String errorMessage = new JSONObject(response.body().string()).optString("message", null);
                throw new IOException(errorMessage);
            }
            responseData = new JSONObject(response.body().string()).optJSONObject("data");
            if (responseData == null) {
                throw new IOException("Failed to parse response");
            }
            um = new UserSummary(responseData.toString());
        } catch (IOException e) {
            throw new RuntimeException(e.getMessage());
        }
        return um;
    }

    // Register Account
    public String register(String displayName, String fullName) throws JSONException {
        String key;
        JSONObject responseData;
        JSONObject requestData = new JSONObject();
        requestData.put("display_name", displayName);
        requestData.put("full_name", fullName);
        RequestBody body = RequestBody.create(requestData.toString(), MediaType.get("application/json; charset=utf-8"));
        Request request = new Request.Builder()
                .url(BASE_URL + "/auth/register")
                .addHeader("Accept", "application/json")
                .post(body)
                .build();
        try {
            Response response = client.newCall(request).execute();
            if (!response.isSuccessful()) {
                String errorMessage = new JSONObject(response.body().string()).optString("message", null);
                throw new IOException(errorMessage);
            }
            responseData = new JSONObject(response.body().string()).optJSONObject("data");
            if (responseData != null) {
                AppPreferences.setAuthToken(context, responseData.optString("jwt_token"));
                AppPreferences.setAuthExp(context, responseData.optString("expires"));
                key = responseData.optString("key");
            } else {
                throw new IOException("Failed to parse response");
            }
        } catch (IOException e) {
            throw new RuntimeException(e.getMessage());
        }
        return key;
    }

    public void login(String displayName, String secretKey) throws JSONException {
        JSONObject responseData;
        JSONObject requestData = new JSONObject();
        requestData.put("display_name", displayName);
        requestData.put("key", secretKey);
        RequestBody body = RequestBody.create(requestData.toString(), MediaType.get("application/json; charset=utf-8"));
        Request request = new Request.Builder()
                .url(BASE_URL + "/auth/signin")
                .addHeader("Accept", "application/json")
                .post(body)
                .build();
        try {
            Response response = client.newCall(request).execute();
            if (!response.isSuccessful()) {
                String errorMessage = new JSONObject(response.body().string()).optString("message", null);
                throw new IOException(errorMessage);
            }
            responseData = new JSONObject(response.body().string()).optJSONObject("data");
            if (responseData != null) {
                AppPreferences.setAuthToken(context, responseData.optString("jwt_token"));
                AppPreferences.setAuthExp(context, responseData.optString("expires"));
            } else {
                throw new IOException("Failed to parse response");
            }
        } catch (IOException e) {
            throw new RuntimeException(e.getMessage());
        }
    }

    private String generateFileName(Uri uri) {
        ContentResolver resolver = context.getContentResolver();
        String mimeType = resolver.getType(uri);
        String extension = MimeTypeMap.getSingleton().getExtensionFromMimeType(mimeType);
        if (extension == null || extension.isEmpty()) {
            extension = "jpg";
        }
        return UUID.randomUUID().toString() + "." + extension;
    }

    private static RequestBody createRequestBodyFromUri(Context context, Uri uri) throws IOException {
        ContentResolver resolver = context.getContentResolver();
        String mimeType = resolver.getType(uri);
        MediaType mediaType = MediaType.parse(mimeType != null ? mimeType : "application/octet-stream");
        return new RequestBody() {
            @Override
            public MediaType contentType() {
                return mediaType;
            }
            @Override
            public void writeTo(@NonNull BufferedSink sink) throws IOException {
                try (InputStream inputStream = resolver.openInputStream(uri)) {
                    if (inputStream == null) {
                        throw new IOException("Unable to open input stream for URI: " + uri);
                    }
                    try (Source source = Okio.source(inputStream)) {
                        sink.writeAll(source);
                    }
                }
            }
        };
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