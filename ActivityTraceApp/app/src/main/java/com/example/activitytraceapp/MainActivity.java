package com.example.activitytraceapp;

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

        Log.d("AOSP_TRACE", "MainActivity onCreate");

        // 🔹 Create Layout
        LinearLayout layout = new LinearLayout(this);
        layout.setOrientation(LinearLayout.VERTICAL);

        // 🔹 Button 1: Open Second Activity
        Button btnOpen = new Button(this);
        btnOpen.setText("ButtonClicked");

        btnOpen.setOnClickListener(v -> {
            Log.d("AOSP_TRACE", "ButtonClicked pressed");
            Intent intent = new Intent(this, SecondActivity.class);
            startActivity(intent);
        });

        // 🔹 Button 2: Abort Activity
        Button btnAbort = new Button(this);
        btnAbort.setText("Abort");

        btnAbort.setOnClickListener(v -> {
            Log.d("AOSP_TRACE", "Abort button pressed");
            finish(); // 🔥 triggers lifecycle end
        });

        // Add buttons to layout
        layout.addView(btnOpen);
        layout.addView(btnAbort);

        setContentView(layout);
    }

    @Override
    protected void onStart() {
        super.onStart();
        Log.d("AOSP_TRACE", "MainActivity onStart");
    }

    @Override
    protected void onResume() {
        super.onResume();
        Log.d("AOSP_TRACE", "MainActivity onResume");
    }

    @Override
    protected void onPause() {
        super.onPause();
        Log.d("AOSP_TRACE", "MainActivity onPause");
    }

    @Override
    protected void onStop() {
        super.onStop();
        Log.d("AOSP_TRACE", "MainActivity onStop");
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        Log.d("AOSP_TRACE", "MainActivity onDestroy");
    }


}


