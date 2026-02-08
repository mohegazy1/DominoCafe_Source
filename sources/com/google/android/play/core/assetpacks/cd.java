package com.google.android.play.core.assetpacks;

/* compiled from: com.google.android.play:asset-delivery@@2.2.2 */
/* loaded from: classes2.dex */
public final class cd {

    /* renamed from: a, reason: collision with root package name */
    private p f80a;

    private cd() {
        throw null;
    }

    /* synthetic */ cd(cc ccVar) {
    }

    public final cd b(p pVar) {
        this.f80a = pVar;
        return this;
    }

    public final a a() {
        p pVar = this.f80a;
        if (pVar != null) {
            return new cb(pVar, null);
        }
        throw new IllegalStateException(String.valueOf(p.class.getCanonicalName()).concat(" must be set"));
    }
}
