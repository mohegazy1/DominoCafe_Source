package com.google.android.play.core.assetpacks;

import com.google.firebase.sessions.settings.RemoteSettings;

/* compiled from: com.google.android.play:asset-delivery@@2.2.2 */
/* loaded from: classes2.dex */
abstract class es {
    es() {
    }

    abstract int a();

    abstract long b();

    abstract String c();

    abstract boolean d();

    abstract boolean e();

    abstract byte[] f();

    final boolean g() {
        if (c() == null) {
            return false;
        }
        return c().endsWith(RemoteSettings.FORWARD_SLASH_STRING);
    }

    final boolean h() {
        return a() == 0;
    }
}
