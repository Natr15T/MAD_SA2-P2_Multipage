package com.example.mad_sa2_p2;

import android.os.Bundle;
import android.widget.Button;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class SettingsActivity extends AppCompatActivity {

    PrefManager prefManager;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_settings);

        // Edge-to-edge padding system (KEEP THIS)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        // ✅ YOUR PREF MANAGER (ADDED)
        prefManager = new PrefManager(this);

        // Buttons
        Button btn12 = findViewById(R.id.btn12h);
        Button btn24 = findViewById(R.id.btn24h);

        // Save 12-hour format
        btn12.setOnClickListener(v -> prefManager.setTimeFormat("12h"));

        // Save 24-hour format
        btn24.setOnClickListener(v -> prefManager.setTimeFormat("24h"));
    }
}