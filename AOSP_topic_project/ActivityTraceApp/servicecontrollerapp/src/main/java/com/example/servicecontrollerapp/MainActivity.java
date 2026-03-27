package com.example.servicecontrollerapp;

import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.widget.Button;
import android.widget.LinearLayout;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        LinearLayout layout = new LinearLayout(this);
        layout.setOrientation(LinearLayout.VERTICAL);

        // Start Service
        Button startBtn = new Button(this);
        startBtn.setText("Start Service");
        startBtn.setOnClickListener(v -> {
            Log.d("SERVICE_DEMO", "Start clicked");
            startService(new Intent(this, MyService.class));
        });

        // Stop Service
        Button stopBtn = new Button(this);
        stopBtn.setText("Stop Service");
        stopBtn.setOnClickListener(v -> {
            Log.d("SERVICE_DEMO", "Stop clicked");
            stopService(new Intent(this, MyService.class));
        });

        // Restart Service
        Button restartBtn = new Button(this);
        restartBtn.setText("Restart Service");
        restartBtn.setOnClickListener(v -> {
            Log.d("SERVICE_DEMO", "Restart clicked");
            stopService(new Intent(this, MyService.class));
            startService(new Intent(this, MyService.class));
        });

        layout.addView(startBtn);
        layout.addView(stopBtn);
        layout.addView(restartBtn);

        setContentView(layout);
    }
}