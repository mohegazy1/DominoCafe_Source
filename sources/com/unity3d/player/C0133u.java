package com.unity3d.player;

import android.media.Image;
import android.media.ImageReader;

/* renamed from: com.unity3d.player.u, reason: case insensitive filesystem */
/* loaded from: classes2.dex */
final class C0133u implements ImageReader.OnImageAvailableListener {

    /* renamed from: a, reason: collision with root package name */
    final /* synthetic */ C0137w f281a;

    C0133u(C0137w c0137w) {
        this.f281a = c0137w;
    }

    @Override // android.media.ImageReader.OnImageAvailableListener
    public final void onImageAvailable(ImageReader imageReader) {
        if (C0137w.D.tryAcquire()) {
            Image imageAcquireNextImage = imageReader.acquireNextImage();
            if (imageAcquireNextImage != null) {
                Image.Plane[] planes = imageAcquireNextImage.getPlanes();
                if (imageAcquireNextImage.getFormat() == 35 && planes != null && planes.length == 3) {
                    ((Camera2Wrapper) this.f281a.f284a).a(planes[0].getBuffer(), planes[1].getBuffer(), planes[2].getBuffer(), planes[0].getRowStride(), planes[1].getRowStride(), planes[1].getPixelStride());
                } else {
                    AbstractC0143z.Log(6, "Camera2: Wrong image format.");
                }
                Image image = this.f281a.p;
                if (image != null) {
                    image.close();
                }
                this.f281a.p = imageAcquireNextImage;
            }
            C0137w.D.release();
        }
    }
}
