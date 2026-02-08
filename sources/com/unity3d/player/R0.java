package com.unity3d.player;

import android.telephony.PhoneStateListener;

/* loaded from: classes2.dex */
final class R0 extends PhoneStateListener {

    /* renamed from: a, reason: collision with root package name */
    final /* synthetic */ UnityPlayer f221a;

    private R0(UnityPlayer unityPlayer) {
        this.f221a = unityPlayer;
    }

    @Override // android.telephony.PhoneStateListener
    public final void onCallStateChanged(int i, String str) {
        this.f221a.nativeMuteMasterAudio(i == 1);
    }
}
