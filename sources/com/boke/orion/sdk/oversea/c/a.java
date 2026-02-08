package com.boke.orion.sdk.oversea.c;

import android.util.Log;

/* loaded from: classes.dex */
public class a {

    /* renamed from: a, reason: collision with root package name */
    private static boolean f12a = false;
    private static String b = "OrionOversea";

    public static void a(Exception exc) {
        if (!f12a || exc == null) {
            return;
        }
        exc.printStackTrace();
    }

    public static void a(String str) {
        if (f12a) {
            Log.d(b, str);
        }
    }

    public static void a(boolean z) {
        f12a = z;
    }

    public static boolean a() {
        return f12a;
    }

    public static void b(String str) {
        Log.e(b, str);
    }

    public static void c(String str) {
        Log.i(b, str);
    }

    public static void d(String str) {
        Log.w(b, str);
    }
}
