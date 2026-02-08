package com.google.android.play.core.assetpacks.internal;

import android.content.ComponentName;
import android.content.ServiceConnection;
import android.os.IBinder;

/* compiled from: com.google.android.play:asset-delivery@@2.2.2 */
/* loaded from: classes2.dex */
final class y implements ServiceConnection {

    /* renamed from: a, reason: collision with root package name */
    final /* synthetic */ z f167a;

    /* synthetic */ y(z zVar, x xVar) {
        this.f167a = zVar;
    }

    @Override // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        this.f167a.c.d("ServiceConnectionImpl.onServiceConnected(%s)", componentName);
        this.f167a.c().post(new v(this, iBinder));
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName) {
        this.f167a.c.d("ServiceConnectionImpl.onServiceDisconnected(%s)", componentName);
        this.f167a.c().post(new w(this));
    }
}
