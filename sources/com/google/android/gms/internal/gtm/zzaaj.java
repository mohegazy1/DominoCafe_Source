package com.google.android.gms.internal.gtm;

/* compiled from: com.google.android.gms:play-services-analytics-impl@@18.0.4 */
/* loaded from: classes2.dex */
public final class zzaaj extends RuntimeException {
    public zzaaj(zzzg zzzgVar) {
        super("Message was missing required fields.  (Lite runtime could not determine which fields were missing).");
    }

    public final zzyg zza() {
        return new zzyg(getMessage());
    }
}
