package com.unity3d.player;

import android.view.ViewTreeObserver;

/* loaded from: classes2.dex */
final class Z implements ViewTreeObserver.OnGlobalLayoutListener {

    /* renamed from: a, reason: collision with root package name */
    final /* synthetic */ C0099c0 f235a;

    Z(C0099c0 c0099c0) {
        this.f235a = c0099c0;
    }

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public final void onGlobalLayout() {
        this.f235a.reportSoftInputArea();
        this.f235a.h.b();
    }
}
