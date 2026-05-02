package com.example.mad_sa2_p2;

import android.os.Bundle;
import android.os.SystemClock;
import android.widget.Button;
import android.widget.Chronometer;
import androidx.appcompat.app.AppCompatActivity;

public class StopwatchActivity extends AppCompatActivity {

    Chronometer chronometer;
    boolean running;
    long pauseOffset;
    // Declare PrefManager
    PrefManager prefManager;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_stopwatch);

        // Initialize PrefManager and set the last page
        prefManager = new PrefManager(this);
        prefManager.setLastPage("stopwatch");

        chronometer = findViewById(R.id.chrono);

        Button start = findViewById(R.id.startBtn);
        Button stop = findViewById(R.id.stopBtn);
        Button reset = findViewById(R.id.resetBtn);

        start.setOnClickListener(v -> {
            if (!running) {
                chronometer.setBase(SystemClock.elapsedRealtime() - pauseOffset);
                chronometer.start();
                running = true;
            }
        });

        stop.setOnClickListener(v -> {
            if (running) {
                chronometer.stop();
                pauseOffset = SystemClock.elapsedRealtime() - chronometer.getBase();
                running = false;
            }
        });

        reset.setOnClickListener(v -> {
            chronometer.setBase(SystemClock.elapsedRealtime());
            pauseOffset = 0;
        });
    }
}