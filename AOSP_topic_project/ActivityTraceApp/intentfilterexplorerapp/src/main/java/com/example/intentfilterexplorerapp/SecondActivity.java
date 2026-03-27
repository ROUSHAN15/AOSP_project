package com.example.intentfilterexplorerapp;

import android.os.Bundle;
import android.util.Log;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

public class SecondActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        String msg = getIntent().getStringExtra("msg");

        TextView tv = new TextView(this);
        tv.setText(msg);
        tv.setTextSize(18);

        Log.d("INTENT_DEMO", "Received: " + msg);

        setContentView(tv);
    }
}