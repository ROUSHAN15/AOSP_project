package com.example.roushan_app;

import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import java.util.ArrayList;

public class MainActivity extends AppCompatActivity {

    private TextView memoryText;
    private final ArrayList<byte[]> memoryList = new ArrayList<>();

    private final int START_MEMORY_MB = 5;
    private final int INCREASE_MEMORY_MB = 10;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        memoryText = findViewById(R.id.memoryText);
        Button btnIncrease = findViewById(R.id.btnIncrease);
        Button btnRelease = findViewById(R.id.btnRelease);

        // Allocate starting 5MB
        allocateMemory(START_MEMORY_MB);
        updateDisplay();

        btnIncrease.setOnClickListener(v -> {
            allocateMemory(INCREASE_MEMORY_MB);
            updateDisplay();
        });

        btnRelease.setOnClickListener(v -> {
            memoryList.clear();
            System.gc();

            // Allocate again only 5MB
            allocateMemory(START_MEMORY_MB);
            updateDisplay();
        });
    }

    private void allocateMemory(int mb) {
        memoryList.add(new byte[mb * 1024 * 1024]);
    }

    private void updateDisplay() {
        int totalMB = memoryList.size() == 0 ? 0 :
                (START_MEMORY_MB + (memoryList.size() - 1) * INCREASE_MEMORY_MB);

        memoryText.setText("Allocated Memory: " + totalMB + " MB");
    }
}
