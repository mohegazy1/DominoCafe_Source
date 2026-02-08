package com.big.ludocafe.Calendar;

import android.app.Activity;
import android.content.ActivityNotFoundException;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ResolveInfo;
import android.net.Uri;
import android.provider.CalendarContract;
import android.util.Log;
import android.widget.Toast;
import androidx.core.app.ActivityCompat;
import androidx.core.content.ContextCompat;
import com.facebook.share.internal.ShareConstants;
import com.google.firebase.analytics.FirebaseAnalytics;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.List;
import java.util.Locale;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes.dex */
public class CalendarManager {
    private static final int PERMISSION_REQUEST_CODE = 8888;
    private static final String TAG = "CalendarManager";
    private static final String TIME_FORMAT = "yyyy-MM-dd_HH:mm:ss";
    private static Activity pendingActivity;
    private static String pendingJsonParams;

    public static void openCalendarEventForm(Activity activity, String str) {
        if (!isCalendarAppAvailable(activity)) {
            Toast.makeText(activity, "No calendar app found", 0).show();
        } else {
            if (ContextCompat.checkSelfPermission(activity, "android.permission.WRITE_CALENDAR") == 0) {
                openCalendarInternal(activity, str);
                return;
            }
            pendingJsonParams = str;
            pendingActivity = activity;
            ActivityCompat.requestPermissions(activity, new String[]{"android.permission.WRITE_CALENDAR"}, PERMISSION_REQUEST_CODE);
        }
    }

    public static void onRequestPermissionsResult(int i, String[] strArr, int[] iArr) {
        String str;
        if (i == PERMISSION_REQUEST_CODE && iArr.length > 0 && iArr[0] == 0) {
            Activity activity = pendingActivity;
            if (activity != null && (str = pendingJsonParams) != null) {
                openCalendarInternal(activity, str);
            }
        } else {
            Log.w(TAG, "日历权限被拒绝");
            Activity activity2 = pendingActivity;
            if (activity2 != null) {
                Toast.makeText(activity2, "Calendar permission is required", 0).show();
            }
        }
        pendingJsonParams = null;
        pendingActivity = null;
    }

    private static void openCalendarInternal(Context context, String str) {
        try {
            JSONObject jSONObject = new JSONObject(str);
            long localTimeString = parseLocalTimeString(jSONObject.getString("startTime"));
            long localTimeString2 = parseLocalTimeString(jSONObject.getString("endTime"));
            if (localTimeString != -1 && localTimeString2 != -1) {
                if (localTimeString >= localTimeString2) {
                    Toast.makeText(context, "End time must be later than start time", 0).show();
                    return;
                }
                Intent intentPutExtra = new Intent("android.intent.action.INSERT").setData(CalendarContract.Events.CONTENT_URI).putExtra(ShareConstants.WEB_DIALOG_PARAM_TITLE, jSONObject.optString(ShareConstants.WEB_DIALOG_PARAM_TITLE, "New Events")).putExtra("beginTime", localTimeString).putExtra("endTime", localTimeString2).putExtra("description", jSONObject.optString("description", "")).putExtra("eventLocation", jSONObject.optString(FirebaseAnalytics.Param.LOCATION, ""));
                if (jSONObject.has("reminderMinutes") && jSONObject.optInt("reminderMinutes", 0) > 0) {
                    intentPutExtra.putExtra("hasAlarm", true);
                }
                if (jSONObject.has("allDay")) {
                    intentPutExtra.putExtra("allDay", jSONObject.getBoolean("allDay"));
                }
                try {
                    context.startActivity(intentPutExtra);
                    return;
                } catch (ActivityNotFoundException unused) {
                    Log.e(TAG, "未找到日历应用，尝试备选方案");
                    openCalendarFallback(context, intentPutExtra);
                    return;
                }
            }
            Toast.makeText(context, "Time format error, need: yyyy-MM-dd_HH:mm:ss", 0).show();
        } catch (JSONException e) {
            Log.e(TAG, "JSON解析错误: " + e.getMessage());
            Toast.makeText(context, "Event parameter format error", 0).show();
        } catch (Exception e2) {
            Log.e(TAG, "打开日历错误: " + e2.getMessage());
            Toast.makeText(context, "Can't open calendar app", 0).show();
        }
    }

    private static void openCalendarFallback(Context context, Intent intent) {
        try {
            Intent data = new Intent("android.intent.action.VIEW").setData(CalendarContract.Events.CONTENT_URI);
            if (data.resolveActivity(context.getPackageManager()) != null) {
                context.startActivity(data);
            } else {
                Toast.makeText(context, "Calendar app not found, please install Google Calendar or another calendar app", 1).show();
                try {
                    context.startActivity(new Intent("android.intent.action.VIEW").setData(Uri.parse("market://details?id=com.google.android.calendar")));
                } catch (ActivityNotFoundException unused) {
                    context.startActivity(new Intent("android.intent.action.VIEW").setData(Uri.parse("https://play.google.com/store/apps/details?id=com.google.android.calendar")));
                }
            }
        } catch (Exception e) {
            Log.e(TAG, "备选方案也失败: " + e.getMessage());
            Toast.makeText(context, "Unable to open calendar, please check if calendar app is installed", 1).show();
        }
    }

    private static long parseLocalTimeString(String str) {
        try {
            return new SimpleDateFormat(TIME_FORMAT, Locale.getDefault()).parse(str).getTime();
        } catch (ParseException unused) {
            Log.e(TAG, "时间解析错误: " + str);
            return -1L;
        }
    }

    public static String getCurrentFormattedTime() {
        return new SimpleDateFormat(TIME_FORMAT, Locale.getDefault()).format(Long.valueOf(System.currentTimeMillis()));
    }

    private static boolean isCalendarAppAvailable(Context context) {
        List<ResolveInfo> listQueryIntentActivities = context.getPackageManager().queryIntentActivities(new Intent("android.intent.action.INSERT").setData(CalendarContract.Events.CONTENT_URI), 0);
        return (listQueryIntentActivities == null || listQueryIntentActivities.isEmpty()) ? false : true;
    }
}
