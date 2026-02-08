package com.unity3d.player;

import java.util.concurrent.Semaphore;

/* loaded from: classes2.dex */
final class O0 implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    final /* synthetic */ Semaphore f215a;
    final /* synthetic */ UnityPlayer b;

    O0(UnityPlayer unityPlayer, Semaphore semaphore) {
        this.b = unityPlayer;
        this.f215a = semaphore;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.b.shutdown();
        this.f215a.release();
    }
}
