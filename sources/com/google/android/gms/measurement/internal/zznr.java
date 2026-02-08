package com.google.android.gms.measurement.internal;

/* compiled from: com.google.android.gms:play-services-measurement@@22.1.0 */
/* loaded from: classes2.dex */
abstract class zznr extends zzno {
    private boolean zza;

    zznr(zznv zznvVar) {
        super(zznvVar);
        this.zzg.zzu();
    }

    protected abstract boolean zzc();

    protected final void zzal() {
        if (!zzan()) {
            throw new IllegalStateException("Not initialized");
        }
    }

    public final void zzam() {
        if (this.zza) {
            throw new IllegalStateException("Can't initialize twice");
        }
        zzc();
        this.zzg.zzt();
        this.zza = true;
    }

    final boolean zzan() {
        return this.zza;
    }
}
