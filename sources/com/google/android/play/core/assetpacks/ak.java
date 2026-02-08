package com.google.android.play.core.assetpacks;

import android.os.RemoteException;
import com.google.android.gms.tasks.TaskCompletionSource;

/* compiled from: com.google.android.play:asset-delivery@@2.2.2 */
/* loaded from: classes2.dex */
final class ak extends com.google.android.play.core.assetpacks.internal.p {

    /* renamed from: a, reason: collision with root package name */
    final /* synthetic */ TaskCompletionSource f53a;
    final /* synthetic */ aw b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    ak(aw awVar, TaskCompletionSource taskCompletionSource, TaskCompletionSource taskCompletionSource2) {
        super(taskCompletionSource);
        this.f53a = taskCompletionSource2;
        this.b = awVar;
    }

    /* JADX WARN: Type inference failed for: r0v3, types: [android.os.IInterface, com.google.android.play.core.assetpacks.internal.f] */
    @Override // com.google.android.play.core.assetpacks.internal.p
    protected final void a() {
        try {
            this.b.g.e().f(this.b.c, aw.A(), new ap(this.b, this.f53a));
        } catch (RemoteException e) {
            aw.f55a.c(e, "keepAlive", new Object[0]);
        }
    }
}
