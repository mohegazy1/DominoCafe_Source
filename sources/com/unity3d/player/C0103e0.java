package com.unity3d.player;

import android.database.ContentObserver;
import android.os.Handler;

/* renamed from: com.unity3d.player.e0, reason: case insensitive filesystem */
/* loaded from: classes2.dex */
final class C0103e0 extends ContentObserver {

    /* renamed from: a, reason: collision with root package name */
    private InterfaceC0101d0 f247a;

    public C0103e0(Handler handler, InterfaceC0101d0 interfaceC0101d0) {
        super(handler);
        this.f247a = interfaceC0101d0;
    }

    @Override // android.database.ContentObserver
    public final boolean deliverSelfNotifications() {
        return super.deliverSelfNotifications();
    }

    @Override // android.database.ContentObserver
    public final void onChange(boolean z) {
        InterfaceC0101d0 interfaceC0101d0 = this.f247a;
        if (interfaceC0101d0 != null) {
            ((OrientationLockListener) interfaceC0101d0).b();
        }
    }
}
