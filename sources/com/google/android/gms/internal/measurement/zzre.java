package com.google.android.gms.internal.measurement;

import com.google.common.base.Supplier;
import com.google.common.base.Suppliers;
import org.checkerframework.dataflow.qual.SideEffectFree;

/* compiled from: com.google.android.gms:play-services-measurement-impl@@22.1.0 */
/* loaded from: classes2.dex */
public final class zzre implements Supplier<zzrd> {
    private static zzre zza = new zzre();
    private final Supplier<zzrd> zzb = Suppliers.ofInstance(new zzrg());

    @Override // com.google.common.base.Supplier
    public final /* synthetic */ zzrd get() {
        return this.zzb.get();
    }

    @SideEffectFree
    public static boolean zza() {
        return ((zzrd) zza.get()).zza();
    }
}
