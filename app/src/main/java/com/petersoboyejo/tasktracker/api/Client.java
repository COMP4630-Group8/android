package com.petersoboyejo.tasktracker.api;

import android.content.Context;

import com.petersoboyejo.tasktracker.api.models.LeagueListItem;

import org.json.JSONArray;
import org.json.JSONException;

import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;

public class Client {
    private static final String BASE_URL = "http://127.0.0.1:8080";
    private final Context context;
    public Client(Context context) {
        this.context = context;
    }

    public List<LeagueListItem> getEvents() throws JSONException {
        List<LeagueListItem> events = new ArrayList<>();
        String responseExample = loadJSONFromAsset(context, "events.json");
        JSONArray jsonArray = new JSONArray(responseExample);
        for (int i = 0; i < jsonArray.length(); i++) {
            LeagueListItem event = new LeagueListItem(jsonArray.get(i).toString());
            events.add(event);
        }
        return events;
    }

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
