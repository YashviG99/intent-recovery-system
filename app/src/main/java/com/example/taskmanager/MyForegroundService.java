package com.example.taskmanager;

import android.annotation.SuppressLint;
import android.app.*;
import android.content.Intent;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.content.pm.ServiceInfo;
import android.os.*;
import android.util.Log;

import androidx.core.app.NotificationCompat;

import java.util.*;

public class MyForegroundService extends Service {

    private Handler handler = new Handler(Looper.getMainLooper());
    private String lastApp = "";
    private long lastPopupTime = 0;

    // 🔥 Distracting apps
    Set<String> distractingApps = new HashSet<>(Arrays.asList(
            "com.instagram.android",
            "com.whatsapp",
            "com.google.android.youtube",
            "com.android.chrome"
    ));

    // 🔥 Messages
    Map<String, String> appMessages = new HashMap<String, String>() {{
        put("com.instagram.android", "⚠️ Instagram is distracting you!\nGo back to study 💪");
        put("com.whatsapp", "📱 WhatsApp can wait. Focus now!");
        put("com.google.android.youtube", "🎥 YouTube later, success first!");
        put("com.android.chrome", "🌐 Are you studying or scrolling?");
    }};

    @Override
    public int onStartCommand(Intent intent, int flags, int startId) {
        startMyForeground();
        handler.post(runnable);
        return START_STICKY;
    }

    @SuppressLint("ForegroundServiceType")
    private void startMyForeground() {

        String channelId = "focus_channel";

        NotificationManager manager =
                (NotificationManager) getSystemService(NOTIFICATION_SERVICE);

        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
            NotificationChannel channel = new NotificationChannel(
                    channelId,
                    "Focus Service",
                    NotificationManager.IMPORTANCE_LOW
            );
            manager.createNotificationChannel(channel);
        }

        Notification notification = new NotificationCompat.Builder(this, channelId)
                .setContentTitle("Intent Recovery Running")
                .setContentText("Tracking apps...")
                .setSmallIcon(android.R.drawable.ic_dialog_info)
                .build();

        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.Q) {
            startForeground(1, notification, ServiceInfo.FOREGROUND_SERVICE_TYPE_DATA_SYNC);
        } else {
            startForeground(1, notification);
        }
    }

    private Runnable runnable = new Runnable() {
        @Override
        public void run() {

            try {
                String currentApp = UsageStatsHelper.getCurrentApp(getApplicationContext());

                Log.d("DEBUG_APP", "Detected: " + currentApp);

                if (currentApp != null && !currentApp.isEmpty()) {

                    // Update last app (for tracking only)
                    if (!currentApp.equals(lastApp)) {
                        lastApp = currentApp;
                    }

                    // 🔥 MAIN LOGIC (NO app-change restriction)
                    if (distractingApps.contains(currentApp)) {

                        long currentTime = System.currentTimeMillis();

                        // ⏱️ Cooldown: 5 seconds
                        if (currentTime - lastPopupTime > 5000) {

                            lastPopupTime = currentTime;

                            PackageManager pm = getPackageManager();
                            ApplicationInfo appInfo = pm.getApplicationInfo(currentApp, 0);
                            String appName = pm.getApplicationLabel(appInfo).toString();

                            String message = appMessages.getOrDefault(
                                    currentApp,
                                    "⚠️ " + appName + " is distracting you!\nStay focused!"
                            );

                            Intent intent = new Intent(getApplicationContext(), PopupActivity.class);
                            intent.putExtra("msg", message);
                            intent.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK);
                            startActivity(intent);
                        }
                    }
                }

            } catch (Exception e) {
                e.printStackTrace();
            }

            handler.postDelayed(this, 2000);
        }
    };

    @Override
    public IBinder onBind(Intent intent) {
        return null;
    }
}