package com.unity3d.player;

/* renamed from: com.unity3d.player.k0, reason: case insensitive filesystem */
/* loaded from: classes2.dex */
final class RunnableC0115k0 implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    final /* synthetic */ UnityPlayer f263a;

    RunnableC0115k0(UnityPlayer unityPlayer) {
        this.f263a = unityPlayer;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f263a.nativeResume();
    }
}
