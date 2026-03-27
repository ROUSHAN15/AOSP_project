package com.example.intentfilterexplorerapp;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.widget.Button;
import android.widget.LinearLayout;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        LinearLayout layout = new LinearLayout(this);
        layout.setOrientation(LinearLayout.VERTICAL);

        // 🔹 Explicit Intent
        Button btnExplicit = new Button(this);
        btnExplicit.setText("Open Second Activity");

        btnExplicit.setOnClickListener(v -> {
            Intent intent = new Intent(this, SecondActivity.class);
            intent.putExtra("msg", "Hello from MainActivity");
            startActivity(intent);
        });

        // 🔹 Implicit Intent (Browser)
        Button btnBrowser = new Button(this);
        btnBrowser.setText("Open Google");

        btnBrowser.setOnClickListener(v -> {
            Intent intent = new Intent(Intent.ACTION_VIEW);
            intent.setData(Uri.parse("https://www.google.com"));
            startActivity(intent);
        });

        // 🔹 Custom Intent (Intent Filter)
        Button btnCustom = new Button(this);
        btnCustom.setText("Trigger Custom Intent");

        btnCustom.setOnClickListener(v -> {
            Intent intent = new Intent("com.example.CUSTOM_ACTION");
            intent.putExtra("data", "Custom Intent Triggered!");
            startActivity(intent);
        });

        layout.addView(btnExplicit);
        layout.addView(btnBrowser);
        layout.addView(btnCustom);

        setContentView(layout);
    }
}