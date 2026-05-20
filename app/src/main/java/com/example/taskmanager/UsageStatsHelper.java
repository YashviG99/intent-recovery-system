package com.example.taskmanager;

import android.app.usage.UsageStats;
import android.app.usage.UsageStatsManager;
import android.content.Context;

import java.util.List;
import java.util.SortedMap;
import java.util.TreeMap;

public class UsageStatsHelper {

    public static String getCurrentApp(Context context) {

        UsageStatsManager usm =
                (UsageStatsManager) context.getSystemService(Context.USAGE_STATS_SERVICE);

        if (usm == null) return "";

        long time = System.currentTimeMillis();

        List<UsageStats> stats = usm.queryUsageStats(
                UsageStatsManager.INTERVAL_DAILY,
                time - 1000 * 10,
                time
        );

        if (stats == null || stats.isEmpty()) return "";

        SortedMap<Long, UsageStats> sortedMap = new TreeMap<>();

        for (UsageStats usageStats : stats) {

            // ❌ Ignore your app
            if (usageStats.getPackageName().equals(context.getPackageName())) continue;

            // ❌ Ignore launcher
            if (usageStats.getPackageName().contains("launcher")) continue;

            sortedMap.put(usageStats.getLastTimeUsed(), usageStats);
        }

        if (!sortedMap.isEmpty()) {
            return sortedMap.get(sortedMap.lastKey()).getPackageName();
        }

        return "";
    }
}