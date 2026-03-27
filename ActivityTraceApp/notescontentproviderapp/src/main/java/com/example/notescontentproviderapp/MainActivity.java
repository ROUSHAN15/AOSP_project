package com.example.notescontentproviderapp;

//package com.example.notesprovider;

import android.content.ContentValues;
import android.database.Cursor;
import android.net.Uri;
import android.os.Bundle;
import android.util.Log;
import android.widget.Button;
import android.widget.LinearLayout;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    Uri uri = MyContentProvider.CONTENT_URI;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        LinearLayout layout = new LinearLayout(this);
        layout.setOrientation(LinearLayout.VERTICAL);

        // Insert Button
        Button insertBtn = new Button(this);
        insertBtn.setText("Insert Note");

        insertBtn.setOnClickListener(v -> {
            ContentValues values = new ContentValues();
            values.put("note", "Hello Note " + System.currentTimeMillis());

            getContentResolver().insert(uri, values);
        });

        // Query Button
        Button queryBtn = new Button(this);
        queryBtn.setText("Query Notes");

        queryBtn.setOnClickListener(v -> {
            Cursor cursor = getContentResolver().query(uri, null, null, null, null);

            if (cursor != null) {
                while (cursor.moveToNext()) {
                    String note = cursor.getString(0);
                    Log.d("PROVIDER_DEMO", "Note: " + note);
                }
                cursor.close();
            }
        });

        layout.addView(insertBtn);
        layout.addView(queryBtn);

        setContentView(layout);
    }
}