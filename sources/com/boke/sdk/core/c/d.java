package com.boke.sdk.core.c;

import android.util.Log;

/* loaded from: classes.dex */
public class d {

    /* renamed from: a, reason: collision with root package name */
    private static boolean f39a = false;
    private static String b = "BokeCore";

    public static void a(Exception exc) {
        if (!f39a || exc == null) {
            return;
        }
        exc.printStackTrace();
    }

    public static void a(String str) {
        Log.e(b, str);
    }

    public static void a(boolean z) {
        f39a = z;
    }

    public static void b(String str) {
        Log.w(b, str);
    }
}
