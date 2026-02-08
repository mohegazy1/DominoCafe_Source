package com.boke.orion.sdk.oversea.a.a.a;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;

/* loaded from: classes.dex */
public class b {

    /* renamed from: a, reason: collision with root package name */
    private static String f7a = "OrionOversea";
    private static SharedPreferences b;

    public static String a(String str, String str2) {
        return a() ? b.getString(str, str2) : str2;
    }

    public static void a(Context context) {
        if (context == null) {
            return;
        }
        try {
            if (b == null) {
                b = context.getSharedPreferences(f7a, 0);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static void a(String str, Object obj) {
        String string;
        if (TextUtils.isEmpty(str) || obj == null || !a()) {
            return;
        }
        SharedPreferences.Editor editorEdit = b.edit();
        if (!(obj instanceof String)) {
            if (obj instanceof Integer) {
                editorEdit.putInt(str, ((Integer) obj).intValue());
            } else if (obj instanceof Boolean) {
                editorEdit.putBoolean(str, ((Boolean) obj).booleanValue());
            } else if (obj instanceof Float) {
                editorEdit.putFloat(str, ((Float) obj).floatValue());
            } else if (obj instanceof Long) {
                editorEdit.putLong(str, ((Long) obj).longValue());
            } else {
                string = obj.toString();
            }
            editorEdit.apply();
        }
        string = (String) obj;
        editorEdit.putString(str, string);
        editorEdit.apply();
    }

    private static boolean a() {
        return b != null;
    }

    public static boolean a(String str) {
        return a() && b.contains(str);
    }

    public static void b(String str) {
        if (a()) {
            b.edit().remove(str).apply();
        }
    }
}
