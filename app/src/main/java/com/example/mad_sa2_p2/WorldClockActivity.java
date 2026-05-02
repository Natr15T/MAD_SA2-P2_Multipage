package com.example.mad_sa2_p2;

import android.os.Bundle;
import android.os.Handler;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;
import java.util.Objects;

public class WorldClockActivity extends AppCompatActivity {

    TextView timeText;
    Handler handler = new Handler();
    // Added PrefManager variable
    PrefManager prefManager;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_world_clock);

        timeText = findViewById(R.id.timeText);

        // Initialize PrefManager and save state
        prefManager = new PrefManager(this);
        prefManager.setLastPage("clock");

        handler.post(new Runnable() {
            @Override
            public void run() {
                // Fetch user preference for time format
                String format = prefManager.getTimeFormat();

                // Determine pattern based on preference
                String pattern = Objects.equals(format, "12h")
                        ? "hh:mm:ss a"
                        : "HH:mm:ss";

                String time = new SimpleDateFormat(pattern, Locale.getDefault())
                        .format(new Date());

                timeText.setText(time);

                // Refresh every second
                handler.postDelayed(this, 1000);
            }
        });
    }
}