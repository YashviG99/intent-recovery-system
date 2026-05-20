package com.example.taskmanager;

import android.accessibilityservice.AccessibilityService;
import android.content.Intent;
import android.content.SharedPreferences;
import android.util.Log;
import android.view.accessibility.AccessibilityEvent;

public class MyAccessibilityService extends AccessibilityService {

    private String lastApp = "";
    private long lastPopupTime = 0;

    @Override
    public void onAccessibilityEvent(AccessibilityEvent event) {
        if (event == null || event.getPackageName() == null) return;
        if (event.getEventType() != AccessibilityEvent.TYPE_WINDOW_STATE_CHANGED) return;

        String packageName = event.getPackageName().toString();

        if (packageName.equals(lastApp) || packageName.equals(getPackageName())) return;
        lastApp = packageName;

        SharedPreferences prefs = getSharedPreferences("MyPrefs", MODE_PRIVATE);
        String currentIntent = prefs.getString("selectedIntent", "Focus");

        // 1. DISTRACTION CHECK
        String message = null;
        if (packageName.contains("instagram")) message = "⚠ Instagram is distracting you!";
        else if (packageName.contains("facebook")) message = "📱 Facebook can wait!";
        else if (packageName.contains("youtube")) message = "🎥 YouTube later!";
        else if (packageName.contains("snapchat")) message = "👻 Stay focused!";
        else if (packageName.contains("chrome")) message = "🌐 Studying or scrolling?";

        // 2. PRODUCTIVE APP SAVING (With Comprehensive Filter)
        if (message == null) {
            boolean isSystemApp =
                    packageName.contains("motorola") || packageName.contains("systemui") ||
                            packageName.contains("launcher") || packageName.contains("googlequicksearchbox") ||
                            packageName.contains("settings") || packageName.contains("android") ||
                            packageName.contains("permissioncontroller") || packageName.contains("inputmethod") ||
                            packageName.contains("accessibility") || packageName.contains("overlay") ||
                            packageName.contains("widget") || packageName.contains("provider") ||
                            packageName.contains("service");

            if (!isSystemApp) {
                Intent testIntent = getPackageManager().getLaunchIntentForPackage(packageName);
                if (testIntent != null) {
                    prefs.edit().putString("lastFocusedApp", packageName).apply();
                    Log.d("FOCUS_SAVE", "✅ Saved: " + packageName);
                }
            }
            return;
        }

        // 3. INTERVENTION
        if (currentIntent.equals("Break")) return;

        long currentTime = System.currentTimeMillis();
        if (currentTime - lastPopupTime < 4000) return;
        lastPopupTime = currentTime;

        Intent popupIntent = new Intent(this, PopupActivity.class);
        popupIntent.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK);
        popupIntent.putExtra("msg", message);
        startActivity(popupIntent);
    }

    @Override public void onInterrupt() {}
}