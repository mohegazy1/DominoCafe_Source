package com.unity3d.player;

import android.os.Build;

/* loaded from: classes2.dex */
final class I implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    private IPermissionRequestCallbacks f202a;
    private String b;
    private int c;
    private boolean d;

    I(IPermissionRequestCallbacks iPermissionRequestCallbacks, String str, int i, boolean z) {
        this.f202a = iPermissionRequestCallbacks;
        this.b = str;
        this.c = i;
        this.d = z;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.c;
        if (i != -1) {
            if (i == 0) {
                this.f202a.onPermissionGranted(this.b);
            }
        } else if (Build.VERSION.SDK_INT >= 30 || this.d) {
            this.f202a.onPermissionDenied(this.b);
        } else {
            this.f202a.onPermissionDeniedAndDontAskAgain(this.b);
        }
    }
}
