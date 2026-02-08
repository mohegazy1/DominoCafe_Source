package com.google.android.play.core.assetpacks;

import java.util.HashMap;
import java.util.Map;

/* compiled from: com.google.android.play:asset-delivery@@2.2.2 */
/* loaded from: classes2.dex */
final class co {

    /* renamed from: a, reason: collision with root package name */
    private final Map f91a = new HashMap();

    co() {
    }

    final synchronized double a(String str) {
        Double d = (Double) this.f91a.get(str);
        if (d == null) {
            return 0.0d;
        }
        return d.doubleValue();
    }

    final synchronized double b(String str, dg dgVar) {
        double d;
        d = (((ce) dgVar).f + 1.0d) / ((ce) dgVar).g;
        this.f91a.put(str, Double.valueOf(d));
        return d;
    }

    final synchronized void c(String str) {
        this.f91a.put(str, Double.valueOf(0.0d));
    }
}
