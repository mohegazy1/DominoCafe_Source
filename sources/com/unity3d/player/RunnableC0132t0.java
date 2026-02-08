package com.unity3d.player;

/* renamed from: com.unity3d.player.t0, reason: case insensitive filesystem */
/* loaded from: classes2.dex */
final class RunnableC0132t0 implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    final /* synthetic */ boolean f280a;
    final /* synthetic */ UnityPlayer b;

    RunnableC0132t0(UnityPlayer unityPlayer, boolean z) {
        this.b = unityPlayer;
        this.f280a = z;
    }

    @Override // java.lang.Runnable
    public final void run() {
        S s = this.b.mSoftInput;
        if (s != null) {
            s.a(this.f280a);
        }
    }
}
