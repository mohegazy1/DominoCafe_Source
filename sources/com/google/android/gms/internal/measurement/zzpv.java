package com.google.android.gms.internal.measurement;

import com.google.common.base.Supplier;
import com.google.common.base.Suppliers;
import org.checkerframework.dataflow.qual.SideEffectFree;

/* compiled from: com.google.android.gms:play-services-measurement-impl@@22.1.0 */
/* loaded from: classes2.dex */
public final class zzpv implements Supplier<zzpy> {
    private static zzpv zza = new zzpv();
    private final Supplier<zzpy> zzb = Suppliers.ofInstance(new zzpx());

    @Override // com.google.common.base.Supplier
    public final /* synthetic */ zzpy get() {
        return this.zzb.get();
    }

    @SideEffectFree
    public static boolean zza() {
        return ((zzpy) zza.get()).zza();
    }

    @SideEffectFree
    public static boolean zzb() {
        return ((zzpy) zza.get()).zzb();
    }

    @SideEffectFree
    public static boolean zzc() {
        return ((zzpy) zza.get()).zzc();
    }
}
