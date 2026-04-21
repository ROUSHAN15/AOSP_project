package com.example.aidlserverapp;

import static android.content.ContentValues.TAG;

import android.content.ComponentName;
import android.content.Intent;
import android.content.ServiceConnection;
import android.nfc.Tag;
import android.os.Bundle;
import android.os.IBinder;
import android.util.Log;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.example.aidlclientapp.R;

public class MainActivity extends AppCompatActivity {
   IAIDLColorInterface  iAIDLColorService;

   public static final String TAG="MainActivity";

   private ServiceConnection mConnection=new ServiceConnection() {
       @Override
       public void onServiceConnected(ComponentName name, IBinder iBinder) {
           iAIDLColorService = IAIDLColorInterface.Stub.asInterface(iBinder);
           Log.d(TAG,"service connected");
       }

       @Override
       public void onServiceDisconnected(ComponentName name) {

       }
   }
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        iAIDLColorService.getColor();

        Intent intent =new Intent("AIDLColorService")

    }


}