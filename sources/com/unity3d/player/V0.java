package com.unity3d.player;

/* loaded from: classes2.dex */
abstract class V0 implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    final /* synthetic */ UnityPlayer f230a;

    private V0(UnityPlayer unityPlayer) {
        this.f230a = unityPlayer;
    }

    public abstract void a();

    @Override // java.lang.Runnable
    public final void run() {
        if (this.f230a.isFinishing()) {
            return;
        }
        a();
    }
}
