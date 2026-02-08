package com.google.android.gms.internal.gtm;

/* compiled from: com.google.android.gms:play-services-analytics-impl@@18.0.4 */
/* loaded from: classes2.dex */
public final class zzabo extends zzxv implements zzzh {
    private static final zzyb zza = new zzyb<Integer, zzaby>() { // from class: com.google.android.gms.internal.gtm.zzabo.1
        @Override // com.google.android.gms.internal.gtm.zzyb
        public /* bridge */ /* synthetic */ zzaby zzb(Integer num) {
            throw null;
        }
    };
    private static final zzabo zzd;
    private zzya zze = zzag();

    static {
        zzabo zzaboVar = new zzabo();
        zzd = zzaboVar;
        zzxv.zzan(zzabo.class, zzaboVar);
    }

    private zzabo() {
    }

    public static zzabo zze() {
        return zzd;
    }

    @Override // com.google.android.gms.internal.gtm.zzxv
    protected final Object zzb(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return zzak(zzd, "\u0001\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001ࠞ", new Object[]{"zze", zzabx.zza});
        }
        if (i2 == 3) {
            return new zzabo();
        }
        zzabl zzablVar = null;
        if (i2 == 4) {
            return new zzabp(zzablVar);
        }
        if (i2 != 5) {
            return null;
        }
        return zzd;
    }
}
