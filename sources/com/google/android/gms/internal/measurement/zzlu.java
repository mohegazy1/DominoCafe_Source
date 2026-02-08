package com.google.android.gms.internal.measurement;

import java.util.List;

/* compiled from: com.google.android.gms:play-services-measurement-base@@22.1.0 */
/* loaded from: classes2.dex */
final class zzlu implements zzlv {
    private static <E> zzll<E> zzc(Object obj, long j) {
        return (zzll) zzny.zze(obj, j);
    }

    @Override // com.google.android.gms.internal.measurement.zzlv
    public final <L> List<L> zza(Object obj, long j) {
        zzll zzllVarZzc = zzc(obj, j);
        if (zzllVarZzc.zzc()) {
            return zzllVarZzc;
        }
        int size = zzllVarZzc.size();
        zzll zzllVarZza = zzllVarZzc.zza(size == 0 ? 10 : size << 1);
        zzny.zza(obj, j, zzllVarZza);
        return zzllVarZza;
    }

    zzlu() {
    }

    @Override // com.google.android.gms.internal.measurement.zzlv
    public final void zzb(Object obj, long j) {
        zzc(obj, j).zzb();
    }

    @Override // com.google.android.gms.internal.measurement.zzlv
    public final <E> void zza(Object obj, Object obj2, long j) {
        zzll zzllVarZzc = zzc(obj, j);
        zzll zzllVarZzc2 = zzc(obj2, j);
        int size = zzllVarZzc.size();
        int size2 = zzllVarZzc2.size();
        if (size > 0 && size2 > 0) {
            if (!zzllVarZzc.zzc()) {
                zzllVarZzc = zzllVarZzc.zza(size2 + size);
            }
            zzllVarZzc.addAll(zzllVarZzc2);
        }
        if (size > 0) {
            zzllVarZzc2 = zzllVarZzc;
        }
        zzny.zza(obj, j, zzllVarZzc2);
    }
}
