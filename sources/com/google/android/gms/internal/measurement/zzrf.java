package com.google.android.gms.internal.measurement;

import com.google.common.base.Supplier;
import com.google.common.base.Suppliers;
import org.checkerframework.dataflow.qual.SideEffectFree;

/* compiled from: com.google.android.gms:play-services-measurement-impl@@22.1.0 */
/* loaded from: classes2.dex */
public final class zzrf implements Supplier<zzri> {
    private static zzrf zza = new zzrf();
    private final Supplier<zzri> zzb = Suppliers.ofInstance(new zzrh());

    @SideEffectFree
    public static double zza() {
        return ((zzri) zza.get()).zza();
    }

    @SideEffectFree
    public static long zzb() {
        return ((zzri) zza.get()).zzb();
    }

    @SideEffectFree
    public static long zzc() {
        return ((zzri) zza.get()).zzc();
    }

    @SideEffectFree
    public static long zzd() {
        return ((zzri) zza.get()).zzd();
    }

    @Override // com.google.common.base.Supplier
    public final /* synthetic */ zzri get() {
        return this.zzb.get();
    }

    @SideEffectFree
    public static String zze() {
        return ((zzri) zza.get()).zze();
    }

    @SideEffectFree
    public static boolean zzf() {
        return ((zzri) zza.get()).zzf();
    }
}
