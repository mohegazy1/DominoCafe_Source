package com.unity3d.player;

/* renamed from: com.unity3d.player.j0, reason: case insensitive filesystem */
/* loaded from: classes2.dex */
final class RunnableC0113j0 implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    final /* synthetic */ UnityPlayer f261a;

    RunnableC0113j0(UnityPlayer unityPlayer) {
        this.f261a = unityPlayer;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f261a.nativeLowMemory();
    }
}
