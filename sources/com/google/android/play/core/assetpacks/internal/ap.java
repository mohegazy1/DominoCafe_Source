package com.google.android.play.core.assetpacks.internal;

/* compiled from: com.google.android.play:asset-delivery@@2.2.2 */
/* loaded from: classes2.dex */
public final class ap implements as {

    /* renamed from: a, reason: collision with root package name */
    private as f153a;

    public static void b(as asVar, as asVar2) {
        ap apVar = (ap) asVar;
        if (apVar.f153a != null) {
            throw new IllegalStateException();
        }
        apVar.f153a = asVar2;
    }

    @Override // com.google.android.play.core.assetpacks.internal.av
    public final Object a() {
        as asVar = this.f153a;
        if (asVar != null) {
            return asVar.a();
        }
        throw new IllegalStateException();
    }
}
