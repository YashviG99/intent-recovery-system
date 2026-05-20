package com.example.taskmanager;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.util.Log;
import android.widget.Toast;

public class UnlockReceiver extends BroadcastReceiver {

    @Override
    public void onReceive(Context context, Intent intent) {

        if (Intent.ACTION_USER_PRESENT.equals(intent.getAction())) {

            Log.d("MY_APP_UNLOCK", "Phone Unlocked!");

            Toast.makeText(context,
                    "Phone Unlocked!",
                    Toast.LENGTH_SHORT).show();
        }
    }
}