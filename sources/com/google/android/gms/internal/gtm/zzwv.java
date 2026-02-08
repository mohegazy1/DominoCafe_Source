package com.google.android.gms.internal.gtm;

/* compiled from: com.google.android.gms:play-services-analytics-impl@@18.0.4 */
/* loaded from: classes2.dex */
public final class zzwv extends zzxr implements zzzh {
    private static final zzwv zzd;
    private boolean zzA;
    private boolean zzB;
    private boolean zzC;
    private boolean zzL;
    private boolean zzN;
    private zzvy zzO;
    private int zze;
    private int zzf;
    private boolean zzn;
    private boolean zzp;
    private boolean zzq;
    private boolean zzr;
    private boolean zzy;
    private boolean zzz;
    private byte zzQ = 2;
    private int zzg = 2;
    private boolean zzh = true;
    private String zzi = "";
    private int zzj = 2;
    private boolean zzk = true;
    private boolean zzl = true;
    private String zzm = "";
    private String zzo = "";
    private String zzs = "";
    private int zzt = 1;
    private String zzu = "";
    private String zzv = "";
    private String zzw = "";
    private int zzx = 2;
    private boolean zzD = true;
    private String zzE = "";
    private String zzF = "";
    private String zzG = "";
    private String zzH = "";
    private String zzI = "";
    private String zzJ = "";
    private String zzK = "";
    private boolean zzM = true;
    private zzyd zzP = zzzq.zze();

    static {
        zzwv zzwvVar = new zzwv();
        zzd = zzwvVar;
        zzxv.zzan(zzwv.class, zzwvVar);
    }

    private zzwv() {
    }

    public static zzwv zze() {
        return zzd;
    }

    @Override // com.google.android.gms.internal.gtm.zzxv
    protected final Object zzb(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 == 0) {
            return Byte.valueOf(this.zzQ);
        }
        if (i2 == 2) {
            return new zzzr(zzd, "\u0001$\u0000\u0002\u0001ϧ$\u0000\u0001\u0002\u0001ဈ\u0002\u0002င\u0000\u0005င\u0003\u0006ဇ\u0004\u0007ဇ\u0005\bဈ\b\t᠌\r\nဇ\t\u000bဈ\u000e\fဈ\u0010\u000eင\u0011\u0010ဇ\u0012\u0011ဇ\u0013\u0012ဇ\u0014\u0013ဈ\u0006\u0017ဇ\u0016\u0018ဇ\u0001\u001aဇ\u0007\u001bဇ\n\u001cဇ\u000b\u001dဈ\f\u001fဇ\u0017$ဈ\u0018%ဈ\u0019'ဈ\u001a(ဈ\u001b)ဈ\u001c*ဇ\u0015,ဈ\u001d-ဈ\u001e.ဈ\u000f/ဇ\u001f0ဇ 1ဇ!2ᐉ\"ϧЛ", new Object[]{"zze", "zzf", "zzi", "zzg", "zzj", "zzk", "zzl", "zzo", "zzt", zzwt.zza, "zzp", "zzu", "zzw", "zzx", "zzy", "zzz", "zzA", "zzm", "zzC", "zzh", "zzn", "zzq", "zzr", "zzs", "zzD", "zzE", "zzF", "zzG", "zzH", "zzI", "zzB", "zzJ", "zzK", "zzv", "zzL", "zzM", "zzN", "zzO", "zzP", zzxb.class});
        }
        if (i2 == 3) {
            return new zzwv();
        }
        zzus zzusVar = null;
        if (i2 == 4) {
            return new zzwr(zzusVar);
        }
        if (i2 == 5) {
            return zzd;
        }
        this.zzQ = obj == null ? (byte) 0 : (byte) 1;
        return null;
    }
}
