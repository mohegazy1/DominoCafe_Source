package com.unity3d.player;

import android.view.SurfaceHolder;

/* renamed from: com.unity3d.player.h0, reason: case insensitive filesystem */
/* loaded from: classes2.dex */
final class SurfaceHolderCallbackC0109h0 implements SurfaceHolder.Callback {

    /* renamed from: a, reason: collision with root package name */
    final /* synthetic */ C0111i0 f256a;

    SurfaceHolderCallbackC0109h0(C0111i0 c0111i0) {
        this.f256a = c0111i0;
    }

    @Override // android.view.SurfaceHolder.Callback
    public final void surfaceChanged(SurfaceHolder surfaceHolder, int i, int i2, int i3) {
        this.f256a.b.updateGLDisplay(0, surfaceHolder.getSurface());
        this.f256a.b.sendSurfaceChangedEvent();
    }

    @Override // android.view.SurfaceHolder.Callback
    public final void surfaceCreated(SurfaceHolder surfaceHolder) {
        this.f256a.b.updateGLDisplay(0, surfaceHolder.getSurface());
        C0111i0 c0111i0 = this.f256a;
        K k = c0111i0.c;
        UnityPlayer unityPlayer = c0111i0.b;
        J j = k.b;
        if (j == null || j.getParent() != null) {
            return;
        }
        unityPlayer.addView(k.b);
        unityPlayer.bringChildToFront(k.b);
    }

    @Override // android.view.SurfaceHolder.Callback
    public final void surfaceDestroyed(SurfaceHolder surfaceHolder) {
        C0111i0 c0111i0 = this.f256a;
        K k = c0111i0.c;
        C0104f c0104f = c0111i0.f258a;
        k.getClass();
        if (PlatformSupport.NOUGAT_SUPPORT && k.f205a != null) {
            if (k.b == null) {
                k.b = new J(k.f205a);
            }
            k.b.a(c0104f);
        }
        this.f256a.b.updateGLDisplay(0, null);
    }
}
