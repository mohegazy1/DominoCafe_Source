package com.unity3d.player;

import android.hardware.camera2.CameraAccessException;
import android.hardware.camera2.CameraCaptureSession;
import android.hardware.camera2.CaptureRequest;

/* renamed from: com.unity3d.player.s, reason: case insensitive filesystem */
/* loaded from: classes2.dex */
final class C0129s extends CameraCaptureSession.StateCallback {

    /* renamed from: a, reason: collision with root package name */
    final /* synthetic */ C0137w f277a;

    C0129s(C0137w c0137w) {
        this.f277a = c0137w;
    }

    @Override // android.hardware.camera2.CameraCaptureSession.StateCallback
    public final void onConfigureFailed(CameraCaptureSession cameraCaptureSession) {
        AbstractC0143z.Log(6, "Camera2: CaptureSession configuration failed.");
    }

    @Override // android.hardware.camera2.CameraCaptureSession.StateCallback
    public void onConfigured(CameraCaptureSession cameraCaptureSession) {
        String str;
        C0137w c0137w = this.f277a;
        if (c0137w.b == null) {
            return;
        }
        synchronized (c0137w.s) {
            C0137w c0137w2 = this.f277a;
            c0137w2.r = cameraCaptureSession;
            try {
                c0137w2.q = c0137w2.b.createCaptureRequest(1);
                C0137w c0137w3 = this.f277a;
                c0137w3.q.addTarget(c0137w3.v);
                C0137w c0137w4 = this.f277a;
                c0137w4.q.set(CaptureRequest.CONTROL_AE_TARGET_FPS_RANGE, c0137w4.n);
                this.f277a.g();
            } catch (CameraAccessException e) {
                str = "Camera2: CameraAccessException " + e;
                AbstractC0143z.Log(6, str);
            } catch (IllegalStateException e2) {
                str = "Camera2: IllegalStateException " + e2;
                AbstractC0143z.Log(6, str);
            }
        }
    }
}
