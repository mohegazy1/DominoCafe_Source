package com.unity3d.player;

/* loaded from: classes2.dex */
class C {
    protected Runnable b;

    /* renamed from: a, reason: collision with root package name */
    protected com.unity3d.player.a.c f191a = null;
    protected boolean c = true;

    protected C(Runnable runnable) {
        this.b = runnable;
    }

    protected void registerOnBackPressedCallback() {
        if (this.f191a != null) {
            return;
        }
        this.f191a = new B(this.b);
    }

    protected void unregisterOnBackPressedCallback() {
        this.f191a = null;
    }
}
