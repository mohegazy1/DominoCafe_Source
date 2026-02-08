package com.google.android.gms.internal.gtm;

/* compiled from: com.google.android.gms:play-services-analytics-impl@@18.0.4 */
/* loaded from: classes2.dex */
final class zzzc {
    private static final zzzb zza;
    private static final zzzb zzb;

    static {
        zzzb zzzbVar = null;
        try {
            zzzbVar = (zzzb) Class.forName("com.google.protobuf.MapFieldSchemaFull").getDeclaredConstructor(null).newInstance(null);
        } catch (Exception unused) {
        }
        zza = zzzbVar;
        zzb = new zzzb();
    }

    static zzzb zza() {
        return zza;
    }

    static zzzb zzb() {
        return zzb;
    }
}
