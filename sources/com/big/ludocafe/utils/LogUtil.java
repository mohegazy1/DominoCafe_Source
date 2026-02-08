package com.big.ludocafe.utils;

import android.util.Log;
import com.big.ludocafe.enums.LogType;

/* loaded from: classes.dex */
public class LogUtil {
    public static void error(String str) {
        Log.e(getTag(), str);
    }

    public static void info(String str) {
        Log.i(getTag(), str);
    }

    public static void debug(String str) {
        Log.d(getTag(), str);
    }

    private static String getTag() {
        return LogType.TAG.getTypeValue();
    }
}
