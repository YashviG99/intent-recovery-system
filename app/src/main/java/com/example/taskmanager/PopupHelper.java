package com.example.taskmanager;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.widget.Toast;

public class PopupHelper {

    public static void showPopup(Context context, String message) {

        Handler mainHandler = new Handler(Looper.getMainLooper());

        mainHandler.post(() -> {
            Toast.makeText(context.getApplicationContext(), message, Toast.LENGTH_LONG).show();
        });
    }
}

//package com.example.taskmanager;
//
//import android.content.Context;
//import android.graphics.Color;
//import android.graphics.PixelFormat;
//import android.os.Build;
//import android.os.Handler;
//import android.os.Looper;
//import android.provider.Settings;
//import android.view.Gravity;
//import android.view.WindowManager;
//import android.widget.TextView;
//
//public class PopupHelper {
//
//    public static void showPopup(Context context, String message) {
//        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.M) {
//            if (!Settings.canDrawOverlays(context)) {
//                return;
//            }
//        }
//
//        new Handler(Looper.getMainLooper()).post(() -> {
//
//            try {
//                WindowManager windowManager =
//                        (WindowManager) context.getSystemService(Context.WINDOW_SERVICE);
//
//                if (windowManager == null) return;
//
//                TextView textView = new TextView(context);
//                textView.setText(message);
//                textView.setTextSize(20);
//                textView.setTextColor(Color.WHITE);
//                textView.setBackgroundColor(Color.RED); // 🔥 HIGH VISIBILITY
//                textView.setPadding(50, 100, 50, 100);
//
//                int type = (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O)
//                        ? WindowManager.LayoutParams.TYPE_APPLICATION_OVERLAY
//                        : WindowManager.LayoutParams.TYPE_PHONE;
//
//                WindowManager.LayoutParams params = new WindowManager.LayoutParams(
//                        WindowManager.LayoutParams.MATCH_PARENT,
//                        WindowManager.LayoutParams.WRAP_CONTENT,
//                        type,
//                        WindowManager.LayoutParams.FLAG_NOT_FOCUSABLE
//                                | WindowManager.LayoutParams.FLAG_LAYOUT_IN_SCREEN,
//                        PixelFormat.TRANSLUCENT
//                );
//
//                params.gravity = Gravity.TOP; // 🔥 NOT CENTER (important)
//
//                windowManager.addView(textView, params);
//
//                new Handler(Looper.getMainLooper()).postDelayed(() -> {
//                    try {
//                        windowManager.removeView(textView);
//                    } catch (Exception ignored) {}
//                }, 3000);
//
//            } catch (Exception e) {
//                e.printStackTrace();
//            }
//        });
//    }
//}