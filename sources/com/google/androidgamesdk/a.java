package com.google.androidgamesdk;

import android.view.Choreographer;

/* loaded from: classes2.dex */
final class a implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    final /* synthetic */ ChoreographerCallback f181a;

    a(ChoreographerCallback choreographerCallback) {
        this.f181a = choreographerCallback;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Choreographer.getInstance().postFrameCallback(this.f181a);
    }
}
