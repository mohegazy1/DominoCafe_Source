package com.boke.sdk.core.c;

import android.content.Context;
import android.os.Build;

/* loaded from: classes.dex */
public class g {
    public static boolean a(Context context, String str) {
        if (context == null) {
            return false;
        }
        try {
            return (Build.VERSION.SDK_INT >= 23 ? context.checkSelfPermission(str) : context.getPackageManager().checkPermission(str, context.getPackageName())) == 0;
        } catch (Exception e) {
            d.a(e);
            return false;
        }
    }

    public static boolean a(Context context, String... strArr) {
        if (context == null) {
            d.b("PermissionsUtil checkPermissions context is null");
            return false;
        }
        if (strArr.length == 0) {
            return false;
        }
        try {
            for (String str : strArr) {
                if ((Build.VERSION.SDK_INT >= 23 ? context.checkSelfPermission(str) : context.getPackageManager().checkPermission(str, context.getPackageName())) != 0) {
                    return false;
                }
            }
            return true;
        } catch (Exception e) {
            d.a(e);
            return false;
        }
    }
}
