package com.unity3d.player;

/* loaded from: classes2.dex */
final class e1 implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    final /* synthetic */ i1 f248a;

    e1(i1 i1Var) {
        this.f248a = i1Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f248a.f259a.onPause();
    }
}
