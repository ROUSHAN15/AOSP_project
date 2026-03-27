package com.example.systemeventlistenerapp;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.util.Log;

public class MyReceiver extends BroadcastReceiver {

    @Override
    public void onReceive(Context context, Intent intent) {

        String action = intent.getAction();

        if (Intent.ACTION_AIRPLANE_MODE_CHANGED.equals(action)) {
            boolean isOn = intent.getBooleanExtra("state", false);
            Log.d("BROADCAST_DEMO", "Airplane Mode is " + (isOn ? "ON ✈️" : "OFF"));
        }
    }
}