package com.example.activitytraceapp;

import android.os.Bundle;
import android.util.Log;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

public class SecondActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        Log.d("AOSP_TRACE", "SecondActivity onCreate");

        // 🔹 Add simple UI
        TextView tv = new TextView(this);
        tv.setText("This is Second Activity");
        tv.setTextSize(20);

        setContentView(tv);
    }

    @Override
    protected void onStart() {
        super.onStart();
        Log.d("AOSP_TRACE", "SecondActivity onStart");
    }

    @Override
    protected void onResume() {
        super.onResume();
        Log.d("AOSP_TRACE", "SecondActivity onResume");
    }
}