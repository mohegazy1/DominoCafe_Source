package com.google.android.play.core.assetpacks;

import android.os.Bundle;
import android.os.Handler;
import android.os.ResultReceiver;
import com.google.android.gms.tasks.TaskCompletionSource;

/* compiled from: com.google.android.play:asset-delivery@@2.2.2 */
/* loaded from: classes2.dex */
final class k extends ResultReceiver {

    /* renamed from: a, reason: collision with root package name */
    final /* synthetic */ TaskCompletionSource f169a;
    final /* synthetic */ l b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    k(l lVar, Handler handler, TaskCompletionSource taskCompletionSource) {
        super(handler);
        this.f169a = taskCompletionSource;
        this.b = lVar;
    }

    @Override // android.os.ResultReceiver
    public final void onReceiveResult(int i, Bundle bundle) {
        if (i == 1) {
            this.f169a.trySetResult(-1);
            this.b.g.b(null);
        } else if (i != 2) {
            this.f169a.trySetException(new AssetPackException(-100));
        } else {
            this.f169a.trySetResult(0);
        }
    }
}
