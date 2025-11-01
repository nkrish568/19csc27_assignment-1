package com.example.railwaytrackingapp;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

public class BookTicketActivity extends AppCompatActivity {

    EditText etTrainNumber, etPassengerName;
    Button btnBook;
    DatabaseManager dbManager; // ✅ Added database manager reference

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_book_ticket);

        // Initialize UI components
        etTrainNumber = findViewById(R.id.etTrainNumber);
        etPassengerName = findViewById(R.id.etPassengerName);
        btnBook = findViewById(R.id.btnBook);

        // Initialize Database Manager
        dbManager = new DatabaseManager(this);

        // Handle booking button click
        btnBook.setOnClickListener(v -> {
            String trainNumber = etTrainNumber.getText().toString().trim();
            String passengerName = etPassengerName.getText().toString().trim();

            if (trainNumber.isEmpty() || passengerName.isEmpty()) {
                Toast.makeText(BookTicketActivity.this, "Please fill all fields", Toast.LENGTH_SHORT).show();
                return;
            }

            dbManager.open();
            boolean success = dbManager.addBooking(trainNumber, passengerName);
            dbManager.close();

            if (success) {
                Toast.makeText(BookTicketActivity.this,
                        "🎟 Ticket booked successfully for " + passengerName + " on Train " + trainNumber,
                        Toast.LENGTH_LONG).show();

                // Clear inputs
                etTrainNumber.setText("");
                etPassengerName.setText("");
            } else {
                Toast.makeText(BookTicketActivity.this, "❌ Booking failed!", Toast.LENGTH_SHORT).show();
            }
        });
    }
}
