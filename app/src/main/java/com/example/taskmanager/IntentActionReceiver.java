package com.example.taskmanager;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.widget.Toast;

public class IntentActionReceiver extends BroadcastReceiver {

    @Override
    public void onReceive(Context context, Intent intent) {

        String task = intent.getStringExtra("task");

        // 🔥 SAVE TASK
        SharedPreferences prefs =
                context.getSharedPreferences(
                        "IntentData",
                        Context.MODE_PRIVATE
                );

        prefs.edit()
                .putString("current_intent", task)
                .apply();

        Toast.makeText(
                context,
                "Saved: " + task,
                Toast.LENGTH_SHORT
        ).show();
    }
}