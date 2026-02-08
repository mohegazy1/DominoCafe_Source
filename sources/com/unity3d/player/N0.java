package com.unity3d.player;

/* loaded from: classes2.dex */
final class N0 implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    final /* synthetic */ UnityPlayer f212a;

    N0(UnityPlayer unityPlayer) {
        this.f212a = unityPlayer;
    }

    @Override // java.lang.Runnable
    public final void run() throws InterruptedException {
        this.f212a.destroy();
    }
}
