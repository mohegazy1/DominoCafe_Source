package com.unity3d.player;

/* renamed from: com.unity3d.player.p0, reason: case insensitive filesystem */
/* loaded from: classes2.dex */
final class C0125p0 implements G {

    /* renamed from: a, reason: collision with root package name */
    final /* synthetic */ RunnableC0127q0 f272a;

    C0125p0(RunnableC0127q0 runnableC0127q0) {
        this.f272a = runnableC0127q0;
    }

    public final void a() {
        RunnableC0127q0 runnableC0127q0 = this.f272a;
        runnableC0127q0.f274a = true;
        if (runnableC0127q0.b) {
            runnableC0127q0.c.release();
        }
    }
}
