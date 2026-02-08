package com.unity3d.player;

import android.graphics.SurfaceTexture;

/* renamed from: com.unity3d.player.v, reason: case insensitive filesystem */
/* loaded from: classes2.dex */
final class C0135v implements SurfaceTexture.OnFrameAvailableListener {

    /* renamed from: a, reason: collision with root package name */
    final /* synthetic */ C0137w f283a;

    C0135v(C0137w c0137w) {
        this.f283a = c0137w;
    }

    @Override // android.graphics.SurfaceTexture.OnFrameAvailableListener
    public final void onFrameAvailable(SurfaceTexture surfaceTexture) {
        ((Camera2Wrapper) this.f283a.f284a).a(surfaceTexture);
    }
}
