package com.petersoboyejo.tasktracker.api;

import android.os.Build;
import android.util.Log;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

import java.text.SimpleDateFormat;
import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.Calendar;
import java.util.Locale;
import java.util.TimeZone;

public class Utils {
    public static long getDaysAgo(LocalDate ld) {
        LocalDate today = null;
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
            today = LocalDate.now();
        }
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
            return ChronoUnit.DAYS.between(ld, today);
        }
        return 0;
    }
    public static String toISODate(Calendar cal) {
        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ssXXX", Locale.US);
        sdf.setTimeZone(TimeZone.getTimeZone("UTC"));
        return sdf.format(cal.getTime());
    }

    // For debugging use
    public static void logJson(String tag, String jsonString) {
        if (jsonString == null || jsonString.trim().isEmpty()) {
            Log.d(tag, "Empty or null JSON string");
            return;
        }
        try {
            String trimmed = jsonString.trim();
            String prettyJson;
            if (trimmed.startsWith("{")) {
                prettyJson = new JSONObject(trimmed).toString(4);
            } else if (trimmed.startsWith("[")) {
                prettyJson = new JSONArray(trimmed).toString(4);
            } else {
                prettyJson = jsonString;
            }
            Log.d(tag, prettyJson);
        } catch (JSONException e) {
            Log.e(tag, "Invalid JSON: " + jsonString, e);
        }
    }
}
