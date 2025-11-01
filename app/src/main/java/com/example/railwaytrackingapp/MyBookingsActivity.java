package com.example.railwaytrackingapp;

import android.content.Context;
import android.database.Cursor;
import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.ListView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import java.util.ArrayList;

public class MyBookingsActivity extends AppCompatActivity {

    private ListView listViewBookings;
    private DatabaseManager dbManager;
    private ArrayList<String> bookingList;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_my_bookings);

        listViewBookings = findViewById(R.id.listViewBookings);

        dbManager = new DatabaseManager(this);
        dbManager.open();

        // Fetch bookings from database
        bookingList = dbManager.getAllBookings();

        if (bookingList.isEmpty()) {
            Toast.makeText(this, "No bookings found!", Toast.LENGTH_SHORT).show();
        } else {
            ArrayAdapter<String> adapter = new ArrayAdapter<>(
                    this,
                    android.R.layout.simple_list_item_1,
                    bookingList
            );
            listViewBookings.setAdapter(adapter);
        }

        dbManager.close();
    }
}
