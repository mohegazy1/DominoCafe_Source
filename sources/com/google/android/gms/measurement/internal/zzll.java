package com.google.android.gms.measurement.internal;

/* compiled from: com.google.android.gms:play-services-measurement-impl@@22.1.0 */
/* loaded from: classes2.dex */
final class zzll implements Runnable {
    private final /* synthetic */ zzlg zza;

    zzll(zzlg zzlgVar) {
        this.zza = zzlgVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        zzlg zzlgVar = this.zza;
        zzlgVar.zza = zzlgVar.zzh;
    }
}
