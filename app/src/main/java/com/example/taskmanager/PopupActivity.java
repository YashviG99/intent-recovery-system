package com.example.taskmanager;

import android.app.Activity;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.graphics.Color;
import android.os.Bundle;
import android.view.Gravity;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;

public class PopupActivity extends Activity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {

        overridePendingTransition(R.anim.popup_enter, android.R.anim.fade_out);

        super.onCreate(savedInstanceState);

        SharedPreferences prefs = getSharedPreferences("MyPrefs", MODE_PRIVATE);
        String lastApp = prefs.getString("lastFocusedApp", "");
        String displayName = "Work App";

        try {
            PackageManager pm = getPackageManager();
            ApplicationInfo ai = pm.getApplicationInfo(lastApp, 0);
            displayName = pm.getApplicationLabel(ai).toString();
        } catch (Exception e) { e.printStackTrace(); }

        // --- UI Setup ---
        LinearLayout mainLayout = new LinearLayout(this);
        mainLayout.setOrientation(LinearLayout.VERTICAL);
        mainLayout.setGravity(Gravity.CENTER);
        mainLayout.setBackgroundColor(0xCC000000);

        LinearLayout popupBox = new LinearLayout(this);
        popupBox.setOrientation(LinearLayout.VERTICAL);
        popupBox.setPadding(60, 60, 60, 60);
        popupBox.setBackgroundColor(Color.WHITE);
        popupBox.setLayoutParams(new LinearLayout.LayoutParams(850, ViewGroup.LayoutParams.WRAP_CONTENT));

        TextView title = new TextView(this);
        title.setText("⚠ Distraction Detected\nReturn to: " + displayName);
        title.setGravity(Gravity.CENTER);
        title.setTextColor(Color.BLACK);

        Button goBackBtn = new Button(this);
        goBackBtn.setText("Go Back");

        popupBox.addView(title);
        popupBox.addView(goBackBtn);
        mainLayout.addView(popupBox);
        setContentView(mainLayout);

        // --- THE FIX: Enhanced Flag Logic ---
        goBackBtn.setOnClickListener(v -> {
            if (!lastApp.isEmpty()) {
                Intent launchIntent = getPackageManager().getLaunchIntentForPackage(lastApp);
                if (launchIntent != null) {
                    launchIntent.addFlags(
                            Intent.FLAG_ACTIVITY_NEW_TASK |
                                    Intent.FLAG_ACTIVITY_REORDER_TO_FRONT |
                                    Intent.FLAG_ACTIVITY_SINGLE_TOP |
                                    Intent.FLAG_ACTIVITY_CLEAR_TOP
                    );
                    startActivity(launchIntent);
                }
            }
            finish();
            overridePendingTransition(0, 0);
        });
    }
}