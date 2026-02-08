package com.google.android.gms.measurement.internal;

/* compiled from: com.google.android.gms:play-services-measurement-impl@@22.1.0 */
/* loaded from: classes2.dex */
public final class zzfz<V> {
    private static final Object zza = new Object();
    private final String zzb;
    private final zzfx<V> zzc;
    private final V zzd;
    private final Object zze;
    private volatile V zzf;
    private volatile V zzg;

    public final V zza(V v) {
        synchronized (this.zze) {
        }
        if (v != null) {
            return v;
        }
        if (zzfw.zza == null) {
            return this.zzd;
        }
        synchronized (zza) {
            if (zzac.zza()) {
                return this.zzg == null ? this.zzd : this.zzg;
            }
            try {
                for (zzfz zzfzVar : zzbj.zzdo) {
                    if (zzac.zza()) {
                        throw new IllegalStateException("Refreshing flag cache must be done on a worker thread.");
                    }
                    V vZza = null;
                    try {
                        zzfx<V> zzfxVar = zzfzVar.zzc;
                        if (zzfxVar != null) {
                            vZza = zzfxVar.zza();
                        }
                    } catch (IllegalStateException unused) {
                    }
                    synchronized (zza) {
                        zzfzVar.zzg = vZza;
                    }
                }
            } catch (SecurityException unused2) {
            }
            zzfx<V> zzfxVar2 = this.zzc;
            if (zzfxVar2 == null) {
                return this.zzd;
            }
            try {
                return zzfxVar2.zza();
            } catch (IllegalStateException unused3) {
                return this.zzd;
            } catch (SecurityException unused4) {
                return this.zzd;
            }
        }
    }

    public final String zza() {
        return this.zzb;
    }

    private zzfz(String str, V v, V v2, zzfx<V> zzfxVar, boolean z) {
        this.zze = new Object();
        this.zzf = null;
        this.zzg = null;
        this.zzb = str;
        this.zzd = v;
        this.zzc = zzfxVar;
    }
}
