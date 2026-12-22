
package com.example.campuseventmanager;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class AddEventActivity extends AppCompatActivity {

    EditText etEventTitle, etEventDescription;
    EditText etEventCategory, etEventDate, etEventTime;
    EditText etEventVenue, etMaxParticipants;
    EditText etRegistrationFee;

    Button btnAddEvent;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_add_event);

        etEventTitle = findViewById(R.id.etEventTitle);
        etEventDescription = findViewById(R.id.etEventDescription);
        etEventCategory = findViewById(R.id.etEventCategory);
        etEventDate = findViewById(R.id.etEventDate);
        etEventTime = findViewById(R.id.etEventTime);
        etEventVenue = findViewById(R.id.etEventVenue);
        etMaxParticipants = findViewById(R.id.etMaxParticipants);
        etRegistrationFee = findViewById(R.id.etRegistrationFee);

        btnAddEvent = findViewById(R.id.btnAddEvent);

        btnAddEvent.setOnClickListener(v -> saveEvent());
    }

    private void saveEvent() {

        String title = etEventTitle.getText().toString().trim();
        String description = etEventDescription.getText().toString().trim();
        String category = etEventCategory.getText().toString().trim();
        String date = etEventDate.getText().toString().trim();
        String time = etEventTime.getText().toString().trim();
        String venue = etEventVenue.getText().toString().trim();
        String capacity = etMaxParticipants.getText().toString().trim();
        String fee = etRegistrationFee.getText().toString().trim();

        if (title.isEmpty() || description.isEmpty()
                || category.isEmpty() || date.isEmpty()
                || time.isEmpty() || venue.isEmpty()
                || capacity.isEmpty() || fee.isEmpty()) {

            Toast.makeText(this,
                    "Please fill all fields",
                    Toast.LENGTH_SHORT).show();
            return;
        }

        try {
            int seats = Integer.parseInt(capacity);
            double registrationFee = Double.parseDouble(fee);

            if (seats <= 0 || registrationFee < 0) {
                Toast.makeText(this,
                        "Enter valid capacity and fee",
                        Toast.LENGTH_SHORT).show();
                return;
            }

        } catch (NumberFormatException e) {
            Toast.makeText(this,
                    "Enter valid numeric values",
                    Toast.LENGTH_SHORT).show();
            return;
        }

        Toast.makeText(this,
                "Event details validated successfully!",
                Toast.LENGTH_LONG).show();

        // MySQL Flask API integration will be added next.
    }
}
