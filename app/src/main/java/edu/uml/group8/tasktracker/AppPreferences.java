package edu.uml.group8.tasktracker;

import android.content.Context;
import android.content.SharedPreferences;

public final class AppPreferences {

    private static final String PREF_NAME = "AppSettings";

    // Keys
    private static final String AUTH_TOKEN = "auth_token";
    private static final String AUTH_EXP = "auth_exp";

    private AppPreferences() {}

    private static SharedPreferences getPrefs(Context context) {
        return context.getSharedPreferences(PREF_NAME, Context.MODE_PRIVATE);
    }

    public static String getAuthToken(Context context) {
        return getPrefs(context).getString(AUTH_TOKEN, null);
    }

    public static void setAuthToken(Context context, String key) {
        getPrefs(context).edit().putString(AUTH_TOKEN, key).apply();
    }

    public static String getAuthExp(Context context) {
        return getPrefs(context).getString(AUTH_EXP, null);
    }

    public static void setAuthExp(Context context, String exp) {
        getPrefs(context).edit().putString(AUTH_EXP, exp).apply();
    }

}
