package com.example.systemeventlistenerapp;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Bundle;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    MyReceiver receiver;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        // Simple UI
        TextView tv = new TextView(this);
        tv.setText("Toggle Airplane Mode to see logs");
        tv.setTextSize(18);
        setContentView(tv);

        receiver = new MyReceiver();
    }

    @Override
    protected void onResume() {
        super.onResume();

        // 🔥 Register receiver
        IntentFilter filter = new IntentFilter(Intent.ACTION_AIRPLANE_MODE_CHANGED);
        registerReceiver(receiver, filter);
    }

    @Override
    protected void onPause() {
        super.onPause();

        // 🔥 Unregister receiver
        unregisterReceiver(receiver);
    }
}