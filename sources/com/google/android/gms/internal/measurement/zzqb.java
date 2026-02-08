package com.google.android.gms.internal.measurement;

import com.google.common.base.Supplier;
import com.google.common.base.Suppliers;
import org.checkerframework.dataflow.qual.SideEffectFree;

/* compiled from: com.google.android.gms:play-services-measurement-impl@@22.1.0 */
/* loaded from: classes2.dex */
public final class zzqb implements Supplier<zzqe> {
    private static zzqb zza = new zzqb();
    private final Supplier<zzqe> zzb = Suppliers.ofInstance(new zzqd());

    @Override // com.google.common.base.Supplier
    public final /* synthetic */ zzqe get() {
        return this.zzb.get();
    }

    @SideEffectFree
    public static boolean zza() {
        return ((zzqe) zza.get()).zza();
    }

    @SideEffectFree
    public static boolean zzb() {
        return ((zzqe) zza.get()).zzb();
    }

    @SideEffectFree
    public static boolean zzc() {
        return ((zzqe) zza.get()).zzc();
    }

    @SideEffectFree
    public static boolean zzd() {
        return ((zzqe) zza.get()).zzd();
    }
}
