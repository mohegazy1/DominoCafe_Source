package com.google.android.gms.measurement.internal;

/* compiled from: com.google.android.gms:play-services-measurement-impl@@22.1.0 */
/* loaded from: classes2.dex */
final class zzmt implements Runnable {
    private final /* synthetic */ zzmm zza;

    zzmt(zzmm zzmmVar) {
        this.zza = zzmmVar;
    }

    @Override // java.lang.Runnable
    public final void run() throws IllegalStateException {
        this.zza.zza.zzb = null;
        this.zza.zza.zzaq();
    }
}
