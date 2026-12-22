package com.example.campuseventmanager;

import android.os.Bundle;
import android.content.Intent;
import android.widget.TextView;
import android.widget.Toast;
import android.widget.Button;

import androidx.appcompat.app.AppCompatActivity;

public class StudentDashboardActivity extends AppCompatActivity {

    TextView tvWelcome, tvViewEvents, tvMyEvents;
    Button btnBrowseEvents, btnMyEvents, btnProfile, btnLogout;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_student_dashboard);

        tvWelcome = findViewById(R.id.tvWelcome);
        tvViewEvents = findViewById(R.id.tvViewEvents);
        tvMyEvents = findViewById(R.id.tvMyEvents);

        btnBrowseEvents = findViewById(R.id.btnBrowseEvents);
        btnMyEvents = findViewById(R.id.btnMyEvents);
        btnProfile = findViewById(R.id.btnProfile);
        btnLogout = findViewById(R.id.btnLogout);

        tvWelcome.setText("Welcome, Student!");

        btnBrowseEvents.setOnClickListener(v -> {
            Toast.makeText(this,
                    "Events module coming next",
                    Toast.LENGTH_SHORT).show();
        });

        btnMyEvents.setOnClickListener(v -> {
            Toast.makeText(this,
                    "My Events module coming next",
                    Toast.LENGTH_SHORT).show();
        });

        btnProfile.setOnClickListener(v -> {
            Toast.makeText(this,
                    "Profile module coming next",
                    Toast.LENGTH_SHORT).show();
        });

        btnLogout.setOnClickListener(v -> {
            // Final logout will clear the authenticated server session.
            startActivity(new Intent(
                    StudentDashboardActivity.this,
                    LoginActivity.class
            ));
            finish();
        });
    }
}
