package com.google.android.play.core.assetpacks;

import android.os.RemoteException;
import com.google.android.gms.tasks.TaskCompletionSource;
import java.util.List;

/* compiled from: com.google.android.play:asset-delivery@@2.2.2 */
/* loaded from: classes2.dex */
final class ad extends com.google.android.play.core.assetpacks.internal.p {

    /* renamed from: a, reason: collision with root package name */
    final /* synthetic */ List f46a;
    final /* synthetic */ TaskCompletionSource b;
    final /* synthetic */ aw c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    ad(aw awVar, TaskCompletionSource taskCompletionSource, List list, TaskCompletionSource taskCompletionSource2) {
        super(taskCompletionSource);
        this.f46a = list;
        this.b = taskCompletionSource2;
        this.c = awVar;
    }

    /* JADX WARN: Type inference failed for: r1v4, types: [android.os.IInterface, com.google.android.play.core.assetpacks.internal.f] */
    @Override // com.google.android.play.core.assetpacks.internal.p
    protected final void a() {
        try {
            this.c.f.e().c(this.c.c, aw.v(this.f46a), aw.A(), new am(this.c, this.b));
        } catch (RemoteException e) {
            aw.f55a.c(e, "cancelDownloads(%s)", this.f46a);
        }
    }
}
