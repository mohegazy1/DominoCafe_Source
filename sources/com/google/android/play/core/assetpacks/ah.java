package com.google.android.play.core.assetpacks;

import android.os.RemoteException;
import com.google.android.gms.tasks.TaskCompletionSource;

/* compiled from: com.google.android.play:asset-delivery@@2.2.2 */
/* loaded from: classes2.dex */
final class ah extends com.google.android.play.core.assetpacks.internal.p {

    /* renamed from: a, reason: collision with root package name */
    final /* synthetic */ int f50a;
    final /* synthetic */ String b;
    final /* synthetic */ TaskCompletionSource c;
    final /* synthetic */ int d;
    final /* synthetic */ aw e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    ah(aw awVar, TaskCompletionSource taskCompletionSource, int i, String str, TaskCompletionSource taskCompletionSource2, int i2) {
        super(taskCompletionSource);
        this.f50a = i;
        this.b = str;
        this.c = taskCompletionSource2;
        this.d = i2;
        this.e = awVar;
    }

    /* JADX WARN: Type inference failed for: r0v3, types: [android.os.IInterface, com.google.android.play.core.assetpacks.internal.f] */
    @Override // com.google.android.play.core.assetpacks.internal.p
    protected final void a() {
        try {
            this.e.f.e().h(this.e.c, aw.z(this.f50a, this.b), aw.A(), new ar(this.e, this.c, this.f50a, this.b, this.d));
        } catch (RemoteException e) {
            aw.f55a.c(e, "notifyModuleCompleted", new Object[0]);
        }
    }
}
