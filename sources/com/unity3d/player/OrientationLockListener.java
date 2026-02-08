package com.unity3d.player;

import android.content.Context;
import android.provider.Settings;

/* loaded from: classes2.dex */
public class OrientationLockListener implements InterfaceC0101d0 {

    /* renamed from: a, reason: collision with root package name */
    private C0105f0 f216a;
    private Context b;

    OrientationLockListener(Context context) {
        this.b = context;
        this.f216a = new C0105f0(context);
        nativeUpdateOrientationLockState(Settings.System.getInt(context.getContentResolver(), "accelerometer_rotation", 0));
        this.f216a.a(this);
    }

    public final void a() {
        this.f216a.a();
        this.f216a = null;
    }

    public final void b() {
        nativeUpdateOrientationLockState(Settings.System.getInt(this.b.getContentResolver(), "accelerometer_rotation", 0));
    }

    public final native void nativeUpdateOrientationLockState(int i);
}
