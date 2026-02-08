package com.google.android.play.core.assetpacks;

import android.os.Bundle;
import com.facebook.internal.NativeProtocol;
import com.google.android.gms.tasks.TaskCompletionSource;

/* compiled from: com.google.android.play:asset-delivery@@2.2.2 */
/* loaded from: classes2.dex */
final class ap extends al {
    final /* synthetic */ aw c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    ap(aw awVar, TaskCompletionSource taskCompletionSource) {
        super(awVar, taskCompletionSource);
        this.c = awVar;
    }

    @Override // com.google.android.play.core.assetpacks.al, com.google.android.play.core.assetpacks.internal.h
    public final void d(Bundle bundle) {
        this.c.g.u(this.f54a);
        int i = bundle.getInt(NativeProtocol.BRIDGE_ARG_ERROR_CODE);
        aw.f55a.b("onError(%d)", Integer.valueOf(i));
        this.f54a.trySetException(new AssetPackException(i));
    }

    @Override // com.google.android.play.core.assetpacks.al, com.google.android.play.core.assetpacks.internal.h
    public final void h(Bundle bundle, Bundle bundle2) {
        super.h(bundle, bundle2);
        if (!this.c.h.compareAndSet(true, false)) {
            aw.f55a.e("Expected keepingAlive to be true, but was false.", new Object[0]);
        }
        if (bundle.getBoolean("keep_alive")) {
            this.c.f();
        }
    }
}
