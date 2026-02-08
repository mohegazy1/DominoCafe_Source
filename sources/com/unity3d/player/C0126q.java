package com.unity3d.player;

import android.content.Context;
import android.media.AudioManager;
import android.os.Handler;
import android.os.Looper;
import android.provider.Settings;

/* renamed from: com.unity3d.player.q, reason: case insensitive filesystem */
/* loaded from: classes2.dex */
final class C0126q {

    /* renamed from: a, reason: collision with root package name */
    private final Context f273a;
    private final AudioManager b;
    private C0122o c;

    public C0126q(Context context) {
        this.f273a = context;
        this.b = (AudioManager) context.getSystemService("audio");
    }

    public final void a() {
        if (this.c != null) {
            this.f273a.getContentResolver().unregisterContentObserver(this.c);
            this.c = null;
        }
    }

    public final void a(InterfaceC0124p interfaceC0124p) {
        this.c = new C0122o(new Handler(Looper.getMainLooper()), this.b, interfaceC0124p);
        this.f273a.getContentResolver().registerContentObserver(Settings.System.CONTENT_URI, true, this.c);
    }
}
