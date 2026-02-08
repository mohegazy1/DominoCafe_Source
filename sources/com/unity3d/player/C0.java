package com.unity3d.player;

/* loaded from: classes2.dex */
final class C0 implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    final /* synthetic */ UnityPlayer f192a;

    C0(UnityPlayer unityPlayer) {
        this.f192a = unityPlayer;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f192a.setupUnityToBePaused();
        this.f192a.windowFocusChanged(false);
        this.f192a.m_UnityPlayerLifecycleEvents.onUnityPlayerUnloaded();
    }
}
