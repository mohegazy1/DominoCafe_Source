package com.gme.av.utils;

import android.content.Context;
import android.media.AudioManager;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.os.Build;
import android.telephony.PhoneStateListener;
import android.telephony.TelephonyManager;
import android.util.DisplayMetrics;
import com.gme.kapalaiadapter.ReflecterHelper;

/* loaded from: classes.dex */
public class PhoneStatusTools {
    static final String TAG = "PhoneStatusTools";

    public static boolean isHardCodeTabletDevice() {
        return false;
    }

    public static boolean isRingerSilent(Context context) {
        AudioManager audioManager = (AudioManager) context.getSystemService("audio");
        return audioManager != null && audioManager.getRingerMode() == 0;
    }

    public static boolean isRingerVibrate(Context context) {
        AudioManager audioManager = (AudioManager) context.getSystemService("audio");
        return audioManager != null && audioManager.getRingerMode() == 1;
    }

    public static boolean isRingerNormal(Context context) {
        AudioManager audioManager = (AudioManager) context.getSystemService("audio");
        return audioManager != null && audioManager.getRingerMode() == 2;
    }

    public static boolean isRingEqualsZero(Context context) {
        AudioManager audioManager = (AudioManager) context.getSystemService("audio");
        return audioManager != null && audioManager.getStreamVolume(2) == 0;
    }

    public static void listen(Context context, PhoneStateListener phoneStateListener, int i) {
        TelephonyManager telephonyManager;
        TelephonyManager telephonyManager2 = (TelephonyManager) context.getSystemService("phone");
        if (telephonyManager2 != null) {
            try {
                ReflecterHelper.invokeMethod(telephonyManager2, "listen", new Class[]{PhoneStateListener.class, Integer.TYPE}, new Object[]{phoneStateListener, Integer.valueOf(i)});
                Class cls = Integer.TYPE;
                ReflecterHelper.invokeMethod(telephonyManager2, "listenGemini", new Class[]{cls, PhoneStateListener.class, cls}, new Object[]{0, phoneStateListener, Integer.valueOf(i)});
                Class cls2 = Integer.TYPE;
                ReflecterHelper.invokeMethod(telephonyManager2, "listenGemini", new Class[]{cls2, PhoneStateListener.class, cls2}, new Object[]{1, phoneStateListener, Integer.valueOf(i)});
            } catch (Exception unused) {
            }
        }
        try {
            telephonyManager = (TelephonyManager) context.getSystemService("phone2");
        } catch (Exception unused2) {
            telephonyManager = null;
        }
        if (telephonyManager != null) {
            try {
                ReflecterHelper.invokeMethod(telephonyManager, "listen", new Class[]{PhoneStateListener.class, Integer.TYPE}, new Object[]{phoneStateListener, Integer.valueOf(i)});
                Class cls3 = Integer.TYPE;
                ReflecterHelper.invokeMethod(telephonyManager, "listenGemini", new Class[]{cls3, PhoneStateListener.class, cls3}, new Object[]{0, phoneStateListener, Integer.valueOf(i)});
                Class cls4 = Integer.TYPE;
                ReflecterHelper.invokeMethod(telephonyManager, "listenGemini", new Class[]{cls4, PhoneStateListener.class, cls4}, new Object[]{1, phoneStateListener, Integer.valueOf(i)});
            } catch (Exception unused3) {
            }
        }
        try {
            ReflecterHelper.invokeMethod(ReflecterHelper.invokeStaticMethod("android.telephony.MSimTelephonyManager", "getDefault", null, null), "listen", new Class[]{PhoneStateListener.class, Integer.TYPE}, new Object[]{phoneStateListener, Integer.valueOf(i)});
        } catch (Exception unused4) {
        }
    }

    public static int getNetWorkType(Context context) {
        NetworkInfo networkInfo;
        ConnectivityManager connectivityManager = (ConnectivityManager) context.getSystemService("connectivity");
        NetworkInfo activeNetworkInfo = connectivityManager.getActiveNetworkInfo();
        if (activeNetworkInfo != null && activeNetworkInfo.isConnected()) {
            String typeName = activeNetworkInfo.getTypeName();
            if (typeName.equalsIgnoreCase("WIFI")) {
                return 2;
            }
            if (typeName.equalsIgnoreCase("MOBILE") && (networkInfo = connectivityManager.getNetworkInfo(0)) != null && networkInfo.getType() == 0) {
                switch (networkInfo.getSubtype()) {
                }
                return 0;
            }
        }
        return 0;
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x005f  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x00a0 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static boolean isCalling(android.content.Context r10) {
        /*
            java.lang.String r0 = "getCallState"
            java.lang.String r1 = "PhoneStatusTools"
            r2 = 0
            java.lang.Integer r3 = java.lang.Integer.valueOf(r2)
            if (r10 != 0) goto L11
            java.lang.String r10 = "context is null"
            com.gme.av.utils.QLog.d(r1, r10)
            return r2
        L11:
            java.lang.String r4 = "phone"
            java.lang.Object r4 = r10.getSystemService(r4)
            android.telephony.TelephonyManager r4 = (android.telephony.TelephonyManager) r4
            java.lang.String r5 = "getCallStateGemini"
            r6 = 1
            if (r4 == 0) goto L5f
            int r7 = r4.getCallState()
            if (r7 == 0) goto L27
        L24:
            r2 = 1
            goto Ld2
        L27:
            java.lang.Class[] r7 = new java.lang.Class[r6]     // Catch: java.lang.Exception -> L59
            java.lang.Class r8 = java.lang.Integer.TYPE     // Catch: java.lang.Exception -> L59
            r7[r2] = r8     // Catch: java.lang.Exception -> L59
            java.lang.Object[] r8 = new java.lang.Object[r6]     // Catch: java.lang.Exception -> L59
            r8[r2] = r3     // Catch: java.lang.Exception -> L59
            java.lang.Object r7 = com.gme.kapalaiadapter.ReflecterHelper.invokeMethod(r4, r5, r7, r8)     // Catch: java.lang.Exception -> L59
            java.lang.Integer r7 = (java.lang.Integer) r7     // Catch: java.lang.Exception -> L59
            int r7 = r7.intValue()     // Catch: java.lang.Exception -> L59
            if (r7 == 0) goto L3e
            goto L24
        L3e:
            java.lang.Class[] r7 = new java.lang.Class[r6]     // Catch: java.lang.Exception -> L59
            java.lang.Class r8 = java.lang.Integer.TYPE     // Catch: java.lang.Exception -> L59
            r7[r2] = r8     // Catch: java.lang.Exception -> L59
            java.lang.Integer r8 = java.lang.Integer.valueOf(r6)     // Catch: java.lang.Exception -> L59
            java.lang.Object[] r9 = new java.lang.Object[r6]     // Catch: java.lang.Exception -> L59
            r9[r2] = r8     // Catch: java.lang.Exception -> L59
            java.lang.Object r4 = com.gme.kapalaiadapter.ReflecterHelper.invokeMethod(r4, r5, r7, r9)     // Catch: java.lang.Exception -> L59
            java.lang.Integer r4 = (java.lang.Integer) r4     // Catch: java.lang.Exception -> L59
            int r4 = r4.intValue()     // Catch: java.lang.Exception -> L59
            if (r4 == 0) goto L5f
            goto L24
        L59:
            r4 = move-exception
            java.lang.String r7 = "1 isCalling Exception"
            com.gme.av.utils.QLog.d(r1, r7, r4)
        L5f:
            r4 = 0
            java.lang.String r7 = "phone2"
            java.lang.Object r10 = r10.getSystemService(r7)     // Catch: java.lang.Exception -> L69
            android.telephony.TelephonyManager r10 = (android.telephony.TelephonyManager) r10     // Catch: java.lang.Exception -> L69
            goto L6b
        L69:
            r10 = r4
        L6b:
            if (r10 == 0) goto La0
            int r7 = r10.getCallState()
            if (r7 == 0) goto L74
            goto L24
        L74:
            java.lang.Object[] r7 = new java.lang.Object[r6]     // Catch: java.lang.Exception -> L9a
            r7[r2] = r3     // Catch: java.lang.Exception -> L9a
            java.lang.Object r7 = com.gme.kapalaiadapter.ReflecterHelper.invokeMethod(r10, r5, r7)     // Catch: java.lang.Exception -> L9a
            java.lang.Integer r7 = (java.lang.Integer) r7     // Catch: java.lang.Exception -> L9a
            int r7 = r7.intValue()     // Catch: java.lang.Exception -> L9a
            if (r7 == 0) goto L85
            goto L24
        L85:
            java.lang.Integer r7 = java.lang.Integer.valueOf(r6)     // Catch: java.lang.Exception -> L9a
            java.lang.Object[] r8 = new java.lang.Object[r6]     // Catch: java.lang.Exception -> L9a
            r8[r2] = r7     // Catch: java.lang.Exception -> L9a
            java.lang.Object r10 = com.gme.kapalaiadapter.ReflecterHelper.invokeMethod(r10, r5, r8)     // Catch: java.lang.Exception -> L9a
            java.lang.Integer r10 = (java.lang.Integer) r10     // Catch: java.lang.Exception -> L9a
            int r10 = r10.intValue()     // Catch: java.lang.Exception -> L9a
            if (r10 == 0) goto La0
            goto L24
        L9a:
            r10 = move-exception
            java.lang.String r5 = "2 isCalling Exception"
            com.gme.av.utils.QLog.d(r1, r5, r10)
        La0:
            java.lang.String r10 = "android.telephony.MSimTelephonyManager"
            java.lang.String r5 = "getDefault"
            java.lang.Object r10 = com.gme.kapalaiadapter.ReflecterHelper.invokeStaticMethod(r10, r5, r4, r4)     // Catch: java.lang.Exception -> Ld2
            if (r10 == 0) goto Ld2
            java.lang.Object[] r4 = new java.lang.Object[r6]     // Catch: java.lang.Exception -> Ld2
            r4[r2] = r3     // Catch: java.lang.Exception -> Ld2
            java.lang.Object r3 = com.gme.kapalaiadapter.ReflecterHelper.invokeMethod(r10, r0, r4)     // Catch: java.lang.Exception -> Ld2
            java.lang.Integer r3 = (java.lang.Integer) r3     // Catch: java.lang.Exception -> Ld2
            int r3 = r3.intValue()     // Catch: java.lang.Exception -> Ld2
            if (r3 == 0) goto Lbc
            goto L24
        Lbc:
            java.lang.Integer r3 = java.lang.Integer.valueOf(r6)     // Catch: java.lang.Exception -> Ld2
            java.lang.Object[] r4 = new java.lang.Object[r6]     // Catch: java.lang.Exception -> Ld2
            r4[r2] = r3     // Catch: java.lang.Exception -> Ld2
            java.lang.Object r10 = com.gme.kapalaiadapter.ReflecterHelper.invokeMethod(r10, r0, r4)     // Catch: java.lang.Exception -> Ld2
            java.lang.Integer r10 = (java.lang.Integer) r10     // Catch: java.lang.Exception -> Ld2
            int r10 = r10.intValue()     // Catch: java.lang.Exception -> Ld2
            if (r10 == 0) goto Ld2
            goto L24
        Ld2:
            java.lang.StringBuilder r10 = new java.lang.StringBuilder
            java.lang.String r0 = "isCalling: "
            r10.<init>(r0)
            r10.append(r2)
            java.lang.String r10 = r10.toString()
            com.gme.av.utils.QLog.d(r1, r10)
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.gme.av.utils.PhoneStatusTools.isCalling(android.content.Context):boolean");
    }

    public static boolean isWifiEnv(Context context) {
        NetworkInfo netWorkInfo = getNetWorkInfo(context);
        return netWorkInfo != null && netWorkInfo.getType() == 1;
    }

    public static NetworkInfo getNetWorkInfo(Context context) {
        ConnectivityManager connectivityManager = (ConnectivityManager) context.getSystemService("connectivity");
        if (connectivityManager != null) {
            return connectivityManager.getActiveNetworkInfo();
        }
        return null;
    }

    public static boolean isHardCodePhoneDevice() {
        String str = Build.MODEL;
        String str2 = Build.MANUFACTURER;
        if ((str2.equalsIgnoreCase("samsung") && str.equalsIgnoreCase("SM-T230")) || str2.equalsIgnoreCase("SF101")) {
            return true;
        }
        return str2.equalsIgnoreCase("htc") && str.equalsIgnoreCase("Nexus 9");
    }

    public static boolean isTablet(Context context) {
        double dSqrt;
        if (isHardCodePhoneDevice()) {
            return false;
        }
        if (isHardCodeTabletDevice()) {
            return true;
        }
        try {
            DisplayMetrics displayMetrics = context.getResources().getDisplayMetrics();
            dSqrt = Math.sqrt(Math.pow(displayMetrics.widthPixels / displayMetrics.xdpi, 2.0d) + Math.pow(displayMetrics.heightPixels / displayMetrics.ydpi, 2.0d));
        } catch (Throwable unused) {
            dSqrt = 0.0d;
        }
        try {
        } catch (Exception e) {
            e.printStackTrace();
        }
        boolean z = ((TelephonyManager) context.getSystemService("phone")).getPhoneType() != 0;
        QLog.d(TAG, "device size : " + dSqrt + ", hasTelephone : " + z);
        return dSqrt > 6.5d && !z;
    }
}
