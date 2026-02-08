package com.google.android.gms.internal.gtm;

import java.io.IOException;
import java.util.Arrays;

/* compiled from: com.google.android.gms:play-services-analytics-impl@@18.0.4 */
/* loaded from: classes2.dex */
public final class zzaal {
    private static final zzaal zza = new zzaal(0, new int[0], new Object[0], false);
    private int zzb;
    private int[] zzc;
    private Object[] zzd;
    private int zze;
    private boolean zzf;

    private zzaal() {
        this(0, new int[8], new Object[8], true);
    }

    private zzaal(int i, int[] iArr, Object[] objArr, boolean z) {
        this.zze = -1;
        this.zzb = i;
        this.zzc = iArr;
        this.zzd = objArr;
        this.zzf = z;
    }

    public static zzaal zzc() {
        return zza;
    }

    static zzaal zze(zzaal zzaalVar, zzaal zzaalVar2) {
        int i = zzaalVar.zzb + zzaalVar2.zzb;
        int[] iArrCopyOf = Arrays.copyOf(zzaalVar.zzc, i);
        System.arraycopy(zzaalVar2.zzc, 0, iArrCopyOf, zzaalVar.zzb, zzaalVar2.zzb);
        Object[] objArrCopyOf = Arrays.copyOf(zzaalVar.zzd, i);
        System.arraycopy(zzaalVar2.zzd, 0, objArrCopyOf, zzaalVar.zzb, zzaalVar2.zzb);
        return new zzaal(i, iArrCopyOf, objArrCopyOf, true);
    }

    static zzaal zzf() {
        return new zzaal(0, new int[8], new Object[8], true);
    }

    private final void zzm(int i) {
        int[] iArr = this.zzc;
        if (i > iArr.length) {
            int i2 = this.zzb;
            int i3 = i2 + (i2 / 2);
            if (i3 >= i) {
                i = i3;
            }
            if (i < 8) {
                i = 8;
            }
            this.zzc = Arrays.copyOf(iArr, i);
            this.zzd = Arrays.copyOf(this.zzd, i);
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof zzaal)) {
            return false;
        }
        zzaal zzaalVar = (zzaal) obj;
        int i = this.zzb;
        if (i == zzaalVar.zzb) {
            int[] iArr = this.zzc;
            int[] iArr2 = zzaalVar.zzc;
            int i2 = 0;
            while (true) {
                if (i2 >= i) {
                    Object[] objArr = this.zzd;
                    Object[] objArr2 = zzaalVar.zzd;
                    int i3 = this.zzb;
                    for (int i4 = 0; i4 < i3; i4++) {
                        if (objArr[i4].equals(objArr2[i4])) {
                        }
                    }
                    return true;
                }
                if (iArr[i2] != iArr2[i2]) {
                    break;
                }
                i2++;
            }
        }
        return false;
    }

    public final int hashCode() {
        int i = this.zzb;
        int i2 = i + 527;
        int[] iArr = this.zzc;
        int iHashCode = 17;
        int i3 = 17;
        for (int i4 = 0; i4 < i; i4++) {
            i3 = (i3 * 31) + iArr[i4];
        }
        int i5 = ((i2 * 31) + i3) * 31;
        Object[] objArr = this.zzd;
        int i6 = this.zzb;
        for (int i7 = 0; i7 < i6; i7++) {
            iHashCode = (iHashCode * 31) + objArr[i7].hashCode();
        }
        return i5 + iHashCode;
    }

    public final int zza() {
        int iZzE;
        int iZzD;
        int iZzD2;
        int i = this.zze;
        if (i != -1) {
            return i;
        }
        int i2 = 0;
        for (int i3 = 0; i3 < this.zzb; i3++) {
            int i4 = this.zzc[i3];
            int i5 = i4 >>> 3;
            int i6 = i4 & 7;
            if (i6 != 0) {
                if (i6 == 1) {
                    ((Long) this.zzd[i3]).longValue();
                    iZzD2 = zzuq.zzD(i5 << 3) + 8;
                } else if (i6 == 2) {
                    int i7 = i5 << 3;
                    zzud zzudVar = (zzud) this.zzd[i3];
                    int i8 = zzuq.zzf;
                    int iZzd = zzudVar.zzd();
                    iZzD2 = zzuq.zzD(i7) + zzuq.zzD(iZzd) + iZzd;
                } else if (i6 == 3) {
                    int i9 = i5 << 3;
                    int i10 = zzuq.zzf;
                    iZzE = ((zzaal) this.zzd[i3]).zza();
                    int iZzD3 = zzuq.zzD(i9);
                    iZzD = iZzD3 + iZzD3;
                } else {
                    if (i6 != 5) {
                        throw new IllegalStateException(zzyg.zza());
                    }
                    ((Integer) this.zzd[i3]).intValue();
                    iZzD2 = zzuq.zzD(i5 << 3) + 4;
                }
                i2 += iZzD2;
            } else {
                int i11 = i5 << 3;
                iZzE = zzuq.zzE(((Long) this.zzd[i3]).longValue());
                iZzD = zzuq.zzD(i11);
            }
            iZzD2 = iZzD + iZzE;
            i2 += iZzD2;
        }
        this.zze = i2;
        return i2;
    }

    public final int zzb() {
        int i = this.zze;
        if (i != -1) {
            return i;
        }
        int iZzD = 0;
        for (int i2 = 0; i2 < this.zzb; i2++) {
            int i3 = this.zzc[i2] >>> 3;
            zzud zzudVar = (zzud) this.zzd[i2];
            int i4 = zzuq.zzf;
            int iZzd = zzudVar.zzd();
            int iZzD2 = zzuq.zzD(iZzd) + iZzd;
            int iZzD3 = zzuq.zzD(16);
            int iZzD4 = zzuq.zzD(i3);
            int iZzD5 = zzuq.zzD(8);
            iZzD += iZzD5 + iZzD5 + iZzD3 + iZzD4 + zzuq.zzD(24) + iZzD2;
        }
        this.zze = iZzD;
        return iZzD;
    }

    final zzaal zzd(zzaal zzaalVar) {
        if (zzaalVar.equals(zza)) {
            return this;
        }
        zzg();
        int i = this.zzb + zzaalVar.zzb;
        zzm(i);
        System.arraycopy(zzaalVar.zzc, 0, this.zzc, this.zzb, zzaalVar.zzb);
        System.arraycopy(zzaalVar.zzd, 0, this.zzd, this.zzb, zzaalVar.zzb);
        this.zzb = i;
        return this;
    }

    final void zzg() {
        if (!this.zzf) {
            throw new UnsupportedOperationException();
        }
    }

    public final void zzh() {
        if (this.zzf) {
            this.zzf = false;
        }
    }

    final void zzi(StringBuilder sb, int i) {
        for (int i2 = 0; i2 < this.zzb; i2++) {
            zzzi.zzb(sb, i, String.valueOf(this.zzc[i2] >>> 3), this.zzd[i2]);
        }
    }

    final void zzj(int i, Object obj) {
        zzg();
        zzm(this.zzb + 1);
        int[] iArr = this.zzc;
        int i2 = this.zzb;
        iArr[i2] = i;
        this.zzd[i2] = obj;
        this.zzb = i2 + 1;
    }

    final void zzk(zzur zzurVar) throws IOException {
        for (int i = 0; i < this.zzb; i++) {
            zzurVar.zzw(this.zzc[i] >>> 3, this.zzd[i]);
        }
    }

    public final void zzl(zzur zzurVar) throws IOException {
        if (this.zzb != 0) {
            for (int i = 0; i < this.zzb; i++) {
                int i2 = this.zzc[i];
                Object obj = this.zzd[i];
                int i3 = i2 & 7;
                int i4 = i2 >>> 3;
                if (i3 == 0) {
                    zzurVar.zzt(i4, ((Long) obj).longValue());
                } else if (i3 == 1) {
                    zzurVar.zzm(i4, ((Long) obj).longValue());
                } else if (i3 == 2) {
                    zzurVar.zzd(i4, (zzud) obj);
                } else if (i3 == 3) {
                    zzurVar.zzF(i4);
                    ((zzaal) obj).zzl(zzurVar);
                    zzurVar.zzh(i4);
                } else {
                    if (i3 != 5) {
                        throw new RuntimeException(zzyg.zza());
                    }
                    zzurVar.zzk(i4, ((Integer) obj).intValue());
                }
            }
        }
    }
}
