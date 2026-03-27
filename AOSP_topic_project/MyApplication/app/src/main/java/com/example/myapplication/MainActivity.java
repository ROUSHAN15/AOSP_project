package com.example.memoryapp;
import com.example.myapplication.R;

import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import java.util.ArrayList;
import java.util.List;

public class MainActivity extends AppCompatActivity {

    private TextView tvMemory;

    // List to hold allocated memory
    private final List<byte[]> memoryBlocks = new ArrayList<>();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        tvMemory = findViewById(R.id.tvMemory);
        Button btnIncrease = findViewById(R.id.btnIncrease);
        Button btnRelease = findViewById(R.id.btnRelease);

        updateMemoryInfo();

        // Increase memory by 10 MB
        btnIncrease.setOnClickListener(v -> {
            memoryBlocks.add(new byte[10 * 1024 * 1024]); // 10 MB
            updateMemoryInfo();
        });

        // Release memory
        btnRelease.setOnClickListener(v -> {
            memoryBlocks.clear();
            System.gc();   // request garbage collection
            updateMemoryInfo();
        });
    }

    private void updateMemoryInfo() {
        Runtime runtime = Runtime.getRuntime();

        long usedMemory =
                (runtime.totalMemory() - runtime.freeMemory()) / (1024 * 1024);
        long freeMemory =
                runtime.freeMemory() / (1024 * 1024);
        long maxMemory =
                runtime.maxMemory() / (1024 * 1024);

        String info =
                "Used Memory : " + usedMemory + " MB\n" +
                        "Free Memory : " + freeMemory + " MB\n" +
                        "Max Memory  : " + maxMemory + " MB";

        tvMemory.setText(info);
    }
}
