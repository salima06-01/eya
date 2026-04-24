package com.example.sweetdish;

import android.content.Context;
import android.content.SharedPreferences;

public class SessionManager {

    private static final String PREF_NAME = "SweetDishSession";
    private static final String KEY_USER_ID = "user_id";
    private static final String KEY_USER_EMAIL = "user_email";
    private static final String KEY_USER_NAME = "user_name";
    private static final String KEY_IS_LOGIN = "is_login";

    private SharedPreferences sharedPreferences;
    private SharedPreferences.Editor editor;

    public SessionManager(Context context) {
        sharedPreferences = context.getSharedPreferences(PREF_NAME, Context.MODE_PRIVATE);
        editor = sharedPreferences.edit();
    }

    public void saveLogin(int userId, String email, String name) {
        editor.putInt(KEY_USER_ID, userId);
        editor.putString(KEY_USER_EMAIL, email);
        editor.putString(KEY_USER_NAME, name);
        editor.putBoolean(KEY_IS_LOGIN, true);
        editor.apply();
    }

    public boolean isLoggedIn() {
        return sharedPreferences.getBoolean(KEY_IS_LOGIN, false);
    }

    public String getLoggedInUserEmail() {
        return sharedPreferences.getString(KEY_USER_EMAIL, null);
    }

    public int getLoggedInUserId() {
        return sharedPreferences.getInt(KEY_USER_ID, -1);
    }

    public String getLoggedInUserName() {
        return sharedPreferences.getString(KEY_USER_NAME, "User");
    }

    public void logout() {
        editor.clear();
        editor.apply();
    }
}