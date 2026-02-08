package com.unity3d.player;

/* loaded from: classes2.dex */
final class K0 implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    final /* synthetic */ UnityPlayer f206a;

    K0(UnityPlayer unityPlayer) {
        this.f206a = unityPlayer;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f206a.nativeSendSurfaceChangedEvent();
    }
}
