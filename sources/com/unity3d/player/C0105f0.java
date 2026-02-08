package com.unity3d.player;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.provider.Settings;

/* renamed from: com.unity3d.player.f0, reason: case insensitive filesystem */
/* loaded from: classes2.dex */
final class C0105f0 {

    /* renamed from: a, reason: collision with root package name */
    private Context f250a;
    private C0103e0 b;

    public C0105f0(Context context) {
        this.f250a = context;
    }

    public final void a() {
        if (this.b != null) {
            this.f250a.getContentResolver().unregisterContentObserver(this.b);
            this.b = null;
        }
    }

    public final void a(InterfaceC0101d0 interfaceC0101d0) {
        this.b = new C0103e0(new Handler(Looper.getMainLooper()), interfaceC0101d0);
        this.f250a.getContentResolver().registerContentObserver(Settings.System.getUriFor("accelerometer_rotation"), true, this.b);
    }
}
