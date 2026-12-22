
package com.example.campuseventmanager;

import android.os.Bundle;
import android.content.Intent;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class AdminDashboardActivity extends AppCompatActivity {

    Button btnAddEvent, btnManageEvents;
    Button btnStudents, btnAttendance, btnLogout;

    TextView tvAdminWelcome;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_admin_dashboard);

        tvAdminWelcome = findViewById(R.id.tvAdminWelcome);

        btnAddEvent = findViewById(R.id.btnAddEvent);
        btnManageEvents = findViewById(R.id.btnManageEvents);
        btnStudents = findViewById(R.id.btnStudents);
        btnAttendance = findViewById(R.id.btnAttendance);
        btnLogout = findViewById(R.id.btnLogout);

        tvAdminWelcome.setText("Welcome, Admin!");

        btnAddEvent.setOnClickListener(v -> {
            Toast.makeText(this,
                    "Add Event module coming next",
                    Toast.LENGTH_SHORT).show();
        });

        btnManageEvents.setOnClickListener(v -> {
            Toast.makeText(this,
                    "Manage Events module coming next",
                    Toast.LENGTH_SHORT).show();
        });

        btnStudents.setOnClickListener(v -> {
            Toast.makeText(this,
                    "Registered Students module coming next",
                    Toast.LENGTH_SHORT).show();
        });

        btnAttendance.setOnClickListener(v -> {
            Toast.makeText(this,
                    "Attendance module coming next",
                    Toast.LENGTH_SHORT).show();
        });

        btnLogout.setOnClickListener(v -> {
            startActivity(new Intent(
                    AdminDashboardActivity.this,
                    LoginActivity.class
            ));
            finish();
        });
    }
}
