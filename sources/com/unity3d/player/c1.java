package com.unity3d.player;

/* loaded from: classes2.dex */
final class c1 implements Y0 {

    /* renamed from: a, reason: collision with root package name */
    final /* synthetic */ d1 f244a;

    c1(d1 d1Var) {
        this.f244a = d1Var;
    }

    public final void a(int i) {
        this.f244a.h.e.lock();
        i1 i1Var = this.f244a.h;
        i1Var.g = i;
        if (i == 3 && i1Var.i) {
            i1Var.runOnUiThread(new b1(this));
        }
        if (i != 0) {
            this.f244a.h.d.release();
        }
        this.f244a.h.e.unlock();
    }
}
