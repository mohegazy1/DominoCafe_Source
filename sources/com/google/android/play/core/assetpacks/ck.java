package com.google.android.play.core.assetpacks;

/* compiled from: com.google.android.play:asset-delivery@@2.2.2 */
/* loaded from: classes2.dex */
final class ck extends RuntimeException {

    /* renamed from: a, reason: collision with root package name */
    final int f87a;

    ck(String str) {
        super(str);
        this.f87a = -1;
    }

    ck(String str, int i) {
        super(str);
        this.f87a = i;
    }

    ck(String str, Exception exc) {
        super(str, exc);
        this.f87a = -1;
    }

    ck(String str, Exception exc, int i) {
        super(str, exc);
        this.f87a = i;
    }
}
