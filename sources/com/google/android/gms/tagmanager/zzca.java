package com.google.android.gms.tagmanager;

/* compiled from: com.google.android.gms:play-services-tagmanager-v4-impl@@18.0.4 */
/* loaded from: classes2.dex */
final class zzca implements Runnable {
    final /* synthetic */ long zza;
    final /* synthetic */ String zzb;
    final /* synthetic */ zzcb zzc;
    final /* synthetic */ zzcb zzd;

    zzca(zzcb zzcbVar, zzcb zzcbVar2, long j, String str) {
        this.zzc = zzcbVar;
        this.zzd = zzcbVar2;
        this.zza = j;
        this.zzb = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (this.zzc.zze == null) {
            zzcb zzcbVar = this.zzc;
            zzcb zzcbVar2 = this.zzd;
            zzfe zzfeVarZzg = zzfe.zzg();
            zzfeVarZzg.zzl(zzcbVar.zzf, zzcbVar2);
            this.zzc.zze = zzfeVarZzg.zzf();
        }
        zzcb zzcbVar3 = this.zzc;
        zzcbVar3.zze.zzb(this.zza, this.zzb);
    }
}
