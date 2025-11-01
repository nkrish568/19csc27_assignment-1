package com.example.railwaytrackingapp;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    Button btnLiveStatus, btnBookTicket, btnMyBookings;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // Linking buttons with XML
        btnLiveStatus = findViewById(R.id.btnLiveStatus);
        btnBookTicket = findViewById(R.id.btnBookTicket);
        btnMyBookings = findViewById(R.id.btnMyBookings);

        // When Live Status button is clicked
        btnLiveStatus.setOnClickListener(v -> {
            // In future, open Live Status Activity
            // For now, just show message
            Intent intent = new Intent(MainActivity.this, LiveStatusActivity.class);
            startActivity(intent);
        });

        // When Book Ticket button is clicked
        btnBookTicket.setOnClickListener(v -> {
            // In future, open Booking Activity
            Intent intent = new Intent(MainActivity.this, BookTicketActivity.class);
            startActivity(intent);
        });
        btnMyBookings.setOnClickListener(v -> {
            // In future, open Booking Activity
            Intent intent = new Intent(MainActivity.this, MyBookingsActivity.class);
            startActivity(intent);
        });
    }
}
