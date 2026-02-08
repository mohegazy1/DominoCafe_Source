package com.unity3d.player;

/* renamed from: com.unity3d.player.n0, reason: case insensitive filesystem */
/* loaded from: classes2.dex */
final class RunnableC0121n0 implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    final /* synthetic */ UnityPlayer f269a;

    RunnableC0121n0(UnityPlayer unityPlayer) {
        this.f269a = unityPlayer;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C0111i0 c0111i0 = this.f269a.mGlView;
        if (c0111i0 != null) {
            c0111i0.b();
        }
    }
}
