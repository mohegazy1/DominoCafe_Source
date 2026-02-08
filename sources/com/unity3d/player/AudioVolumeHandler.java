package com.unity3d.player;

import android.content.Context;

/* loaded from: classes2.dex */
public class AudioVolumeHandler implements InterfaceC0124p {

    /* renamed from: a, reason: collision with root package name */
    private C0126q f188a;

    AudioVolumeHandler(Context context) {
        C0126q c0126q = new C0126q(context);
        this.f188a = c0126q;
        c0126q.a(this);
    }

    public final void a() {
        this.f188a.a();
        this.f188a = null;
    }

    @Override // com.unity3d.player.InterfaceC0124p
    public final native void onAudioVolumeChanged(int i);
}
