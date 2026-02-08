package com.unity3d.player;

/* loaded from: classes2.dex */
final class f1 implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    final /* synthetic */ i1 f251a;

    f1(i1 i1Var) {
        this.f251a = i1Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        i1 i1Var = this.f251a;
        a1 a1Var = i1Var.f;
        if (a1Var != null) {
            i1Var.f259a.addViewToPlayer(a1Var, true);
            i1 i1Var2 = this.f251a;
            i1Var2.i = true;
            i1Var2.f.requestFocus();
        }
    }
}
