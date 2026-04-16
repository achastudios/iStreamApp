package com.example.istreamapp;

// This import is needed for SharedPreferences
import android.content.Context;
import android.content.SharedPreferences;

// This class stores the logged-in user session
public class SessionManager {

    // These are the shared preference details
    private static final String PREF_NAME = "istream_session";
    private static final String USER_ID_KEY = "user_id";

    // This saves the logged-in user id
    public static void saveUserId(Context context, int userId) {
        SharedPreferences preferences = context.getSharedPreferences(PREF_NAME, Context.MODE_PRIVATE);
        preferences.edit().putInt(USER_ID_KEY, userId).apply();
    }

    // This gets the logged-in user id
    public static int getUserId(Context context) {
        SharedPreferences preferences = context.getSharedPreferences(PREF_NAME, Context.MODE_PRIVATE);
        return preferences.getInt(USER_ID_KEY, -1);
    }

    // This clears the user session on logout
    public static void logout(Context context) {
        SharedPreferences preferences = context.getSharedPreferences(PREF_NAME, Context.MODE_PRIVATE);
        preferences.edit().clear().apply();
    }
}