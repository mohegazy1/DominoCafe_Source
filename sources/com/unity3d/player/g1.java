package com.unity3d.player;

/* loaded from: classes2.dex */
final class g1 implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    final /* synthetic */ i1 f254a;

    g1(i1 i1Var) {
        this.f254a = i1Var;
    }

    @Override // java.lang.Runnable
    public final void run() throws IllegalStateException {
        i1 i1Var = this.f254a;
        a1 a1Var = i1Var.f;
        if (a1Var != null) {
            i1Var.f259a.removeViewFromPlayer(a1Var);
            i1Var.i = false;
            i1Var.f.destroyPlayer();
            i1Var.f = null;
            h1 h1Var = i1Var.c;
            if (h1Var != null) {
                ((A0) h1Var).a();
            }
        }
        this.f254a.f259a.onResume();
    }
}
