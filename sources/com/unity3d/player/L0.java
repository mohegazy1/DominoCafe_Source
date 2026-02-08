package com.unity3d.player;

import android.view.Surface;
import java.util.concurrent.Semaphore;

/* loaded from: classes2.dex */
final class L0 implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    final /* synthetic */ int f208a;
    final /* synthetic */ Surface b;
    final /* synthetic */ Semaphore c;
    final /* synthetic */ UnityPlayer d;

    L0(UnityPlayer unityPlayer, int i, Surface surface, Semaphore semaphore) {
        this.d = unityPlayer;
        this.f208a = i;
        this.b = surface;
        this.c = semaphore;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.d.nativeRecreateGfxState(this.f208a, this.b);
        this.c.release();
    }
}
