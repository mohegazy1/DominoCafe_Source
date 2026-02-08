package com.google.android.play.core.assetpacks.internal;

/* compiled from: com.google.android.play:asset-delivery@@2.2.2 */
/* loaded from: classes2.dex */
final class t extends p {

    /* renamed from: a, reason: collision with root package name */
    final /* synthetic */ z f164a;

    t(z zVar) {
        this.f164a = zVar;
    }

    @Override // com.google.android.play.core.assetpacks.internal.p
    public final void a() {
        synchronized (this.f164a.g) {
            if (this.f164a.l.get() > 0 && this.f164a.l.decrementAndGet() > 0) {
                this.f164a.c.d("Leaving the connection open for other ongoing calls.", new Object[0]);
                return;
            }
            z zVar = this.f164a;
            if (zVar.n != null) {
                zVar.c.d("Unbind from service.", new Object[0]);
                z zVar2 = this.f164a;
                zVar2.b.unbindService(zVar2.m);
                this.f164a.h = false;
                this.f164a.n = null;
                this.f164a.m = null;
            }
            this.f164a.w();
        }
    }
}
