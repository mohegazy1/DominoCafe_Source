package com.unity3d.player;

import android.app.Activity;

/* loaded from: classes2.dex */
final class B0 implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    final /* synthetic */ UnityPlayer f190a;

    B0(UnityPlayer unityPlayer) {
        this.f190a = unityPlayer;
    }

    @Override // java.lang.Runnable
    public final void run() {
        UnityPlayer unityPlayer;
        Activity activity;
        if (!this.f190a.nativeIsAutorotationOn() || (activity = (unityPlayer = this.f190a).mActivity) == null) {
            return;
        }
        activity.setRequestedOrientation(unityPlayer.mInitialScreenOrientation);
    }
}
