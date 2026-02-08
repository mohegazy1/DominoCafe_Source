package com.unity3d.player;

import android.window.OnBackInvokedCallback;

/* renamed from: com.unity3d.player.d, reason: case insensitive filesystem */
/* loaded from: classes2.dex */
final class C0100d implements OnBackInvokedCallback {

    /* renamed from: a, reason: collision with root package name */
    final /* synthetic */ com.unity3d.player.a.c f245a;

    C0100d(com.unity3d.player.a.c cVar) {
        this.f245a = cVar;
    }

    @Override // android.window.OnBackInvokedCallback
    public final void onBackInvoked() {
        Runnable runnable = ((B) this.f245a).f189a;
        if (runnable != null) {
            runnable.run();
        }
    }
}
