package com.unity3d.player;

import android.util.Log;

/* renamed from: com.unity3d.player.z, reason: case insensitive filesystem */
/* loaded from: classes2.dex */
abstract class AbstractC0143z {

    /* renamed from: a, reason: collision with root package name */
    protected static boolean f286a = false;

    protected static void Log(int i, String str) {
        if (f286a) {
            return;
        }
        if (i == 6) {
            Log.e("Unity", str);
        }
        if (i == 5) {
            Log.w("Unity", str);
        }
    }
}
