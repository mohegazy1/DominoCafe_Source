package com.google.androidgamesdk;

import android.view.Window;
import android.view.WindowManager;

/* loaded from: classes2.dex */
final class c implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    final /* synthetic */ int f183a;
    final /* synthetic */ SwappyDisplayManager b;

    c(SwappyDisplayManager swappyDisplayManager, int i) {
        this.b = swappyDisplayManager;
        this.f183a = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Window window = this.b.mActivity.getWindow();
        WindowManager.LayoutParams attributes = window.getAttributes();
        attributes.preferredDisplayModeId = this.f183a;
        window.setAttributes(attributes);
    }
}
