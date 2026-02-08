package com.google.android.play.core.assetpacks;

import android.content.Context;
import java.io.File;

/* compiled from: com.google.android.play:asset-delivery@@2.2.2 */
/* loaded from: classes2.dex */
public final class dp implements com.google.android.play.core.assetpacks.internal.as {

    /* renamed from: a, reason: collision with root package name */
    private final com.google.android.play.core.assetpacks.internal.av f116a;
    private final com.google.android.play.core.assetpacks.internal.av b;
    private final com.google.android.play.core.assetpacks.internal.av c;
    private final com.google.android.play.core.assetpacks.internal.av d;
    private final com.google.android.play.core.assetpacks.internal.av e;
    private final com.google.android.play.core.assetpacks.internal.av f;
    private final com.google.android.play.core.assetpacks.internal.av g;

    public dp(com.google.android.play.core.assetpacks.internal.av avVar, com.google.android.play.core.assetpacks.internal.av avVar2, com.google.android.play.core.assetpacks.internal.av avVar3, com.google.android.play.core.assetpacks.internal.av avVar4, com.google.android.play.core.assetpacks.internal.av avVar5, com.google.android.play.core.assetpacks.internal.av avVar6, com.google.android.play.core.assetpacks.internal.av avVar7) {
        this.f116a = avVar;
        this.b = avVar2;
        this.c = avVar3;
        this.d = avVar4;
        this.e = avVar5;
        this.f = avVar6;
        this.g = avVar7;
    }

    @Override // com.google.android.play.core.assetpacks.internal.av
    public final /* bridge */ /* synthetic */ Object a() {
        String str = (String) this.f116a.a();
        Object objA = this.b.a();
        Object objA2 = this.c.a();
        Context contextB = ((u) this.d).b();
        Object objA3 = this.e.a();
        return new Cdo(str != null ? new File(contextB.getExternalFilesDir(null), str) : contextB.getExternalFilesDir(null), (bb) objA, (co) objA2, contextB, (ec) objA3, com.google.android.play.core.assetpacks.internal.aq.c(com.google.android.play.core.assetpacks.internal.au.a(this.f)), (ea) this.g.a());
    }
}
