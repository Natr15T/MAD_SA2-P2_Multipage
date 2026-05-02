package com.example.mad_sa2_p2;

import android.content.Context;
import android.content.SharedPreferences;

public class PrefManager {

    SharedPreferences prefs;

    public PrefManager(Context context) {
        prefs = context.getSharedPreferences("TimePrefs", Context.MODE_PRIVATE);
    }

    // Save last opened page
    public void setLastPage(String page) {
        prefs.edit().putString("last_page", page).apply();
    }

    public String getLastPage() {
        return prefs.getString("last_page", "none");
    }

    // Save time format
    public void setTimeFormat(String format) {
        prefs.edit().putString("time_format", format).apply();
    }

    public String getTimeFormat() {
        return prefs.getString("time_format", "24h");
    }
}