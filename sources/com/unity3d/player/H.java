package com.unity3d.player;

/* loaded from: classes2.dex */
final class H implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    final /* synthetic */ String[] f198a;
    final /* synthetic */ PermissionFragment b;

    H(PermissionFragment permissionFragment, String[] strArr) {
        this.b = permissionFragment;
        this.f198a = strArr;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.b.reportAllDenied(this.f198a);
    }
}
