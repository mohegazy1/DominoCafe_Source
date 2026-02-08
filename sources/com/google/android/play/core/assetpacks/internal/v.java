package com.google.android.play.core.assetpacks.internal;

import android.os.IBinder;
import android.os.RemoteException;
import java.util.Iterator;

/* compiled from: com.google.android.play:asset-delivery@@2.2.2 */
/* loaded from: classes2.dex */
final class v extends p {

    /* renamed from: a, reason: collision with root package name */
    final /* synthetic */ IBinder f165a;
    final /* synthetic */ y b;

    v(y yVar, IBinder iBinder) {
        this.f165a = iBinder;
        this.b = yVar;
    }

    @Override // com.google.android.play.core.assetpacks.internal.p
    public final void a() throws RemoteException {
        this.b.f167a.n = e.b(this.f165a);
        z.q(this.b.f167a);
        this.b.f167a.h = false;
        Iterator it = this.b.f167a.e.iterator();
        while (it.hasNext()) {
            ((Runnable) it.next()).run();
        }
        this.b.f167a.e.clear();
    }
}
