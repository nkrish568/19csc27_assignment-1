package com.example.railwaytrackingapp;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;

import java.util.ArrayList;

public class DatabaseManager {
    private DatabaseHelper dbHelper;
    private SQLiteDatabase db;

    public DatabaseManager(Context context) {
        dbHelper = new DatabaseHelper(context);
    }

    // Open database
    public void open() {
        db = dbHelper.getWritableDatabase();
    }

    // Close database
    public void close() {
        dbHelper.close();
    }

    // Insert new user
    public boolean registerUser(String username, String password) {
        ContentValues values = new ContentValues();
        values.put(DatabaseHelper.COL_USERNAME, username);
        values.put(DatabaseHelper.COL_PASSWORD, password);

        long result = db.insert(DatabaseHelper.TABLE_USERS, null, values);
        return result != -1; // true if inserted successfully
    }

    // Check login
    public boolean loginUser(String username, String password) {
        Cursor cursor = db.query(
                DatabaseHelper.TABLE_USERS,
                null,
                DatabaseHelper.COL_USERNAME + "=? AND " + DatabaseHelper.COL_PASSWORD + "=?",
                new String[]{username, password},
                null, null, null
        );
        boolean exists = cursor.getCount() > 0;
        cursor.close();
        return exists;
    }
    // ---------- BOOKING FUNCTIONS ----------
    public boolean addBooking(String trainNumber, String passengerName) {
        ContentValues values = new ContentValues();
        values.put(DatabaseHelper.COL_TRAIN_NUMBER, trainNumber);
        values.put(DatabaseHelper.COL_PASSENGER_NAME, passengerName);
        long result = db.insert(DatabaseHelper.TABLE_BOOKINGS, null, values);
        return result != -1;
    }
    public ArrayList<String> getAllBookings() {
        ArrayList<String> bookings = new ArrayList<>();
        Cursor cursor = db.query(DatabaseHelper.TABLE_BOOKINGS,
                null, null, null, null, null, DatabaseHelper.COL_BOOKING_ID + " DESC");

        if (cursor.moveToFirst()) {
            do {
                String trainNo = cursor.getString(cursor.getColumnIndexOrThrow(DatabaseHelper.COL_TRAIN_NUMBER));
                String name = cursor.getString(cursor.getColumnIndexOrThrow(DatabaseHelper.COL_PASSENGER_NAME));
                bookings.add("Train: " + trainNo + " | Passenger: " + name);
            } while (cursor.moveToNext());
        }
        cursor.close();
        return bookings;
    }
}
