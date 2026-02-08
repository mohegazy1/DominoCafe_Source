package com.google.android.play.core.assetpacks;

import android.content.Context;

/* compiled from: com.google.android.play:asset-delivery@@2.2.2 */
/* loaded from: classes2.dex */
public final class d {

    /* renamed from: a, reason: collision with root package name */
    private static a f102a;

    static synchronized a a(Context context) {
        if (f102a == null) {
            cd cdVar = new cd(null);
            cdVar.b(new p(com.google.android.play.core.assetpacks.internal.ag.a(context)));
            f102a = cdVar.a();
        }
        return f102a;
    }
}
