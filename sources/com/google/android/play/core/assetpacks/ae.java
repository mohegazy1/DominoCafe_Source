package com.google.android.play.core.assetpacks;

import android.os.RemoteException;
import com.google.android.gms.tasks.TaskCompletionSource;
import java.util.Map;

/* compiled from: com.google.android.play:asset-delivery@@2.2.2 */
/* loaded from: classes2.dex */
final class ae extends com.google.android.play.core.assetpacks.internal.p {

    /* renamed from: a, reason: collision with root package name */
    final /* synthetic */ Map f47a;
    final /* synthetic */ TaskCompletionSource b;
    final /* synthetic */ aw c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    ae(aw awVar, TaskCompletionSource taskCompletionSource, Map map, TaskCompletionSource taskCompletionSource2) {
        super(taskCompletionSource);
        this.f47a = map;
        this.b = taskCompletionSource2;
        this.c = awVar;
    }

    /* JADX WARN: Type inference failed for: r0v3, types: [android.os.IInterface, com.google.android.play.core.assetpacks.internal.f] */
    @Override // com.google.android.play.core.assetpacks.internal.p
    protected final void a() {
        try {
            this.c.f.e().e(this.c.c, aw.n(this.f47a), new ao(this.c, this.b));
        } catch (RemoteException e) {
            aw.f55a.c(e, "syncPacks", new Object[0]);
            this.b.trySetException(new RuntimeException(e));
        }
    }
}
