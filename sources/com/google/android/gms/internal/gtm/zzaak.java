package com.google.android.gms.internal.gtm;

import java.io.IOException;

/* compiled from: com.google.android.gms:play-services-analytics-impl@@18.0.4 */
/* loaded from: classes2.dex */
abstract class zzaak {
    zzaak() {
    }

    abstract int zza(Object obj);

    abstract int zzb(Object obj);

    abstract Object zzc(Object obj);

    abstract Object zzd(Object obj);

    abstract Object zze(Object obj, Object obj2);

    abstract Object zzf();

    abstract Object zzg(Object obj);

    abstract void zzh(Object obj, int i, int i2);

    abstract void zzi(Object obj, int i, long j);

    abstract void zzj(Object obj, int i, Object obj2);

    abstract void zzk(Object obj, int i, zzud zzudVar);

    abstract void zzl(Object obj, int i, long j);

    abstract void zzm(Object obj);

    abstract void zzn(Object obj, Object obj2);

    abstract void zzo(Object obj, Object obj2);

    abstract boolean zzq(zzzs zzzsVar);

    abstract void zzr(Object obj, zzur zzurVar) throws IOException;

    abstract void zzs(Object obj, zzur zzurVar) throws IOException;

    final boolean zzp(Object obj, zzzs zzzsVar) throws IOException {
        int iZzd = zzzsVar.zzd();
        int i = iZzd >>> 3;
        int i2 = iZzd & 7;
        if (i2 == 0) {
            zzl(obj, i, zzzsVar.zzl());
            return true;
        }
        if (i2 == 1) {
            zzi(obj, i, zzzsVar.zzk());
            return true;
        }
        if (i2 == 2) {
            zzk(obj, i, zzzsVar.zzp());
            return true;
        }
        if (i2 != 3) {
            if (i2 == 4) {
                return false;
            }
            if (i2 != 5) {
                throw zzyg.zza();
            }
            zzh(obj, i, zzzsVar.zzf());
            return true;
        }
        Object objZzf = zzf();
        int i3 = i << 3;
        while (zzzsVar.zzc() != Integer.MAX_VALUE && zzp(objZzf, zzzsVar)) {
        }
        if ((4 | i3) != zzzsVar.zzd()) {
            throw zzyg.zzb();
        }
        zzg(objZzf);
        zzj(obj, i, objZzf);
        return true;
    }
}
