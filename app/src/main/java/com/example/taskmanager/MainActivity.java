package com.example.taskmanager;

import android.animation.ObjectAnimator;
import android.app.AppOpsManager;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.provider.Settings;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    Button startButton;
    TextView statusText;
    View pulseRing;

    ObjectAnimator scaleAnim;
    ObjectAnimator alphaAnim;

    boolean isTracking = false;

    @Override
    protected void onCreate(Bundle savedInstanceState) {

        super.onCreate(savedInstanceState);

        setContentView(R.layout.activity_main);

        startButton = findViewById(R.id.startButton);
        statusText = findViewById(R.id.statusText);
        pulseRing = findViewById(R.id.pulseRing);

        startButton.setOnClickListener(v -> {

            if (!hasUsageStatsPermission(this)) {

                Toast.makeText(
                        this,
                        "Allow Usage Access First",
                        Toast.LENGTH_SHORT
                ).show();

                startActivity(
                        new Intent(
                                Settings.ACTION_USAGE_ACCESS_SETTINGS
                        )
                );

                return;
            }

            isTracking = !isTracking;

            if (isTracking) {

                startButton.setText("STOP");

                statusText.setText(
                        "FOCUS MODE ON 🔥"
                );

                startPulseAnimation();

                Intent serviceIntent =
                        new Intent(
                                this,
                                MyForegroundService.class
                        );

                startService(serviceIntent);

            } else {

                startButton.setText("START");

                statusText.setText(
                        "FOCUS MODE OFF ❌"
                );

                stopPulseAnimation();

                stopService(
                        new Intent(
                                this,
                                MyForegroundService.class
                        )
                );
            }
        });
    }

    private void startPulseAnimation() {

        pulseRing.setVisibility(View.VISIBLE);

        scaleAnim =
                ObjectAnimator.ofFloat(
                        pulseRing,
                        "scaleX",
                        1f,
                        1.5f
                );

        scaleAnim.setDuration(1000);

        scaleAnim.setRepeatCount(
                ObjectAnimator.INFINITE
        );

        alphaAnim =
                ObjectAnimator.ofFloat(
                        pulseRing,
                        "alpha",
                        1f,
                        0f
                );

        alphaAnim.setDuration(1000);

        alphaAnim.setRepeatCount(
                ObjectAnimator.INFINITE
        );

        scaleAnim.start();

        alphaAnim.start();
    }

    private void stopPulseAnimation() {

        pulseRing.setVisibility(View.GONE);

        if (scaleAnim != null) {
            scaleAnim.cancel();
        }

        if (alphaAnim != null) {
            alphaAnim.cancel();
        }
    }

    public boolean hasUsageStatsPermission(
            Context context
    ) {

        AppOpsManager appOps =
                (AppOpsManager)
                        context.getSystemService(
                                Context.APP_OPS_SERVICE
                        );

        int mode =
                appOps.checkOpNoThrow(
                        AppOpsManager.OPSTR_GET_USAGE_STATS,
                        android.os.Process.myUid(),
                        context.getPackageName()
                );

        return mode ==
                AppOpsManager.MODE_ALLOWED;
    }
}