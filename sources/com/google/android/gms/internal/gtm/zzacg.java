package com.google.android.gms.internal.gtm;

/* compiled from: com.google.android.gms:play-services-analytics-impl@@18.0.4 */
/* loaded from: classes2.dex */
public final class zzacg extends zzxv implements zzzh {
    private static final zzacg zza;
    private byte zze = 2;
    private zzyd zzd = zzah();

    static {
        zzacg zzacgVar = new zzacg();
        zza = zzacgVar;
        zzxv.zzan(zzacg.class, zzacgVar);
    }

    private zzacg() {
    }

    public static zzacg zze() {
        return zza;
    }

    @Override // com.google.android.gms.internal.gtm.zzxv
    protected final Object zzb(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 == 0) {
            return Byte.valueOf(this.zze);
        }
        if (i2 == 2) {
            return zzak(zza, "\u0001\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0001\u0001Л", new Object[]{"zzd", zzacf.class});
        }
        if (i2 == 3) {
            return new zzacg();
        }
        zzaca zzacaVar = null;
        if (i2 == 4) {
            return new zzacd(zzacaVar);
        }
        if (i2 == 5) {
            return zza;
        }
        this.zze = obj == null ? (byte) 0 : (byte) 1;
        return null;
    }
}
