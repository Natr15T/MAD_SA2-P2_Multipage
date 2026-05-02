package com.example.mad_sa2_p2;

import android.os.Bundle;
import android.os.CountDownTimer;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

public class TimerActivity extends AppCompatActivity {

    TextView timerText;
    EditText input;
    // Declare PrefManager
    PrefManager prefManager;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_timer);

        // Initialize PrefManager and set the last page
        prefManager = new PrefManager(this);
        prefManager.setLastPage("timer");

        timerText = findViewById(R.id.timerText);
        input = findViewById(R.id.input);

        Button start = findViewById(R.id.startTimer);

        start.setOnClickListener(v -> {
            String inputStr = input.getText().toString();
            if (inputStr.isEmpty()) {
                input.setError(getString(R.string.enter_seconds_error));
                return;
            }
            int seconds = Integer.parseInt(inputStr);

            new CountDownTimer(seconds * 1000L, 1000) {

                public void onTick(long ms) {
                    timerText.setText(getString(R.string.timer_format, ms / 1000));
                }

                public void onFinish() {
                    timerText.setText(R.string.timer_done);
                }

            }.start();
        });
    }
}