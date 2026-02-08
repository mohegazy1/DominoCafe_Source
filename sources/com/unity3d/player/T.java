package com.unity3d.player;

/* loaded from: classes2.dex */
final class T implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    final /* synthetic */ U f225a;

    T(U u) {
        this.f225a = u;
    }

    @Override // java.lang.Runnable
    public final void run() {
        S s = this.f225a.d;
        s.a(s.b(), true);
    }
}
