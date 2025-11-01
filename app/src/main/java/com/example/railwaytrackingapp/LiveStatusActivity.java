package com.example.railwaytrackingapp;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class LiveStatusActivity extends AppCompatActivity {

    private EditText etTrainNumber;
    private Button btnCheckStatus;
    private TextView tvResult;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_live_status);

        etTrainNumber = findViewById(R.id.etTrainNumber);
        btnCheckStatus = findViewById(R.id.btnCheckStatus);
        tvResult = findViewById(R.id.tvResult);

        btnCheckStatus.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String trainNumber = etTrainNumber.getText().toString().trim();

                if (trainNumber.isEmpty()) {
                    Toast.makeText(LiveStatusActivity.this, "Please enter a train number", Toast.LENGTH_SHORT).show();
                    return;
                }

                // Simulated response (you can later connect to a real API)
                String status = getLiveTrainStatus(trainNumber);
                tvResult.setText(status);
            }
        });
    }

    // Dummy method to simulate train status (you can replace it with a real API call)
    private String getLiveTrainStatus(String trainNumber) {
        switch (trainNumber) {
            case "12623":
                return "Train 12623 - Chennai-Trivandrum Mail Express\nStatus: On Time\nLast Location: Chennai Central\nETA: 10:30 AM";
            case "12007":
                return "Train 12007 - Chennai-Mysore Shatabdi Express\nStatus: Delayed by 15 mins\nLast Location: Katpadi Junction\nETA: 11:45 AM";
            case "16236":
                return "Train 16236 - Mysore-Tuticorin Express\nStatus: Delayed by 6 mins\nLast Location: Virudhunagar Junction\nETA: 11:45 AM";
            default:
                return "Train " + trainNumber + " - Data not available.\nPlease check the train number.";
        }
    }
}
