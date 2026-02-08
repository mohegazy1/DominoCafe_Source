package com.google.android.gms.internal.gtm;

import android.os.Looper;

/* compiled from: com.google.android.gms:play-services-analytics-impl@@18.0.4 */
/* loaded from: classes2.dex */
final class zzcx implements Runnable {
    final /* synthetic */ zzcy zza;

    zzcx(zzcy zzcyVar) {
        this.zza = zzcyVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (Looper.myLooper() == Looper.getMainLooper()) {
            this.zza.zzb.zzd().zzi(this);
            return;
        }
        zzcy zzcyVar = this.zza;
        boolean zZzh = zzcyVar.zzh();
        zzcyVar.zzd = 0L;
        if (zZzh) {
            this.zza.zza();
        }
    }
}
