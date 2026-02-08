package com.unity3d.player;

/* loaded from: classes2.dex */
final class J0 implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    final /* synthetic */ UnityPlayer f204a;

    J0(UnityPlayer unityPlayer) {
        this.f204a = unityPlayer;
    }

    @Override // java.lang.Runnable
    public final void run() {
        UnityPlayer unityPlayer = this.f204a;
        unityPlayer.removeView(unityPlayer.m_SplashScreen);
        this.f204a.m_SplashScreen = null;
    }
}
