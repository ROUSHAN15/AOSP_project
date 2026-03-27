package com.example.notescontentproviderapp;


import android.content.ContentProvider;
import android.content.ContentValues;
import android.database.Cursor;
import android.database.MatrixCursor;
import android.net.Uri;
import android.util.Log;

import java.util.ArrayList;

public class MyContentProvider extends ContentProvider {

    public static final String AUTHORITY = "com.example.notesprovider.provider";
    public static final Uri CONTENT_URI = Uri.parse("content://" + AUTHORITY + "/notes");

    private ArrayList<String> notes;

    @Override
    public boolean onCreate() {
        notes = new ArrayList<>();
        Log.d("PROVIDER_DEMO", "Provider Created");
        return true;
    }

    @Override
    public Uri insert(Uri uri, ContentValues values) {
        String note = values.getAsString("note");
        notes.add(note);

        Log.d("PROVIDER_DEMO", "Inserted: " + note);

        return uri;
    }

    @Override
    public Cursor query(Uri uri, String[] projection, String selection,
                        String[] selectionArgs, String sortOrder) {

        MatrixCursor cursor = new MatrixCursor(new String[]{"note"});

        for (String note : notes) {
            cursor.addRow(new Object[]{note});
        }

        Log.d("PROVIDER_DEMO", "Query executed");

        return cursor;
    }

    @Override
    public int delete(Uri uri, String selection, String[] selectionArgs) {
        notes.clear();
        Log.d("PROVIDER_DEMO", "All notes deleted");
        return 1;
    }

    @Override
    public int update(Uri uri, ContentValues values, String selection,
                      String[] selectionArgs) {
        return 0;
    }

    @Override
    public String getType(Uri uri) {
        return null;
    }
}
