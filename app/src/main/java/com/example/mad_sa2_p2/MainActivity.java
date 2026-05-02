package com.example.mad_sa2_p2;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.widget.Button;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    SharedPreferences prefs;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        prefs = getSharedPreferences("TimePrefs", MODE_PRIVATE);

        Button clock = findViewById(R.id.btnClock);
        Button stopwatch = findViewById(R.id.btnStopwatch);
        Button timer = findViewById(R.id.btnTimer);

        // ✅ ADD SETTINGS BUTTON (STEP 3)
        Button settings = findViewById(R.id.btnSettings);

        clock.setOnClickListener(v -> {
            save("clock");
            startActivity(new Intent(this, WorldClockActivity.class));
        });

        stopwatch.setOnClickListener(v -> {
            save("stopwatch");
            startActivity(new Intent(this, StopwatchActivity.class));
        });

        timer.setOnClickListener(v -> {
            save("timer");
            startActivity(new Intent(this, TimerActivity.class));
        });

        // ✅ SETTINGS PAGE NAVIGATION
        settings.setOnClickListener(v -> startActivity(new Intent(this, SettingsActivity.class)));
    }

    private void save(String page) {
        SharedPreferences.Editor editor = prefs.edit();
        editor.putString("last_page", page);
        editor.apply();
    }
}