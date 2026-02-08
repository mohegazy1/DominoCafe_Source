package com.unity3d.player;

/* loaded from: classes2.dex */
final class X0 implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    final /* synthetic */ a1 f233a;

    X0(a1 a1Var) {
        this.f233a = a1Var;
    }

    @Override // java.lang.Runnable
    public final void run() throws IllegalStateException {
        this.f233a.destroyPlayer();
        this.f233a.a(3);
    }
}
