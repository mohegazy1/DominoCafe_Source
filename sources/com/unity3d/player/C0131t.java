package com.unity3d.player;

import android.hardware.camera2.CameraDevice;

/* renamed from: com.unity3d.player.t, reason: case insensitive filesystem */
/* loaded from: classes2.dex */
final class C0131t extends CameraDevice.StateCallback {

    /* renamed from: a, reason: collision with root package name */
    final /* synthetic */ C0137w f279a;

    C0131t(C0137w c0137w) {
        this.f279a = c0137w;
    }

    @Override // android.hardware.camera2.CameraDevice.StateCallback
    public final void onClosed(CameraDevice cameraDevice) {
        C0137w.D.release();
    }

    @Override // android.hardware.camera2.CameraDevice.StateCallback
    public final void onDisconnected(CameraDevice cameraDevice) {
        AbstractC0143z.Log(5, "Camera2: CameraDevice disconnected.");
        this.f279a.a(cameraDevice);
        C0137w.D.release();
    }

    @Override // android.hardware.camera2.CameraDevice.StateCallback
    public final void onError(CameraDevice cameraDevice, int i) {
        AbstractC0143z.Log(6, "Camera2: Error opeining CameraDevice " + i);
        this.f279a.a(cameraDevice);
        C0137w.D.release();
    }

    @Override // android.hardware.camera2.CameraDevice.StateCallback
    public final void onOpened(CameraDevice cameraDevice) {
        this.f279a.b = cameraDevice;
        C0137w.D.release();
    }
}
