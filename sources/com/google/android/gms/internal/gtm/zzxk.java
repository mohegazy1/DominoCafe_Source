package com.google.android.gms.internal.gtm;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* compiled from: com.google.android.gms:play-services-analytics-impl@@18.0.4 */
/* loaded from: classes2.dex */
final class zzxk {
    private static final zzxk zzb = new zzxk(true);
    final zzaag zza = new zzzw(16);
    private boolean zzc;
    private boolean zzd;

    private zzxk() {
    }

    static int zza(zzaba zzabaVar, int i, Object obj) {
        int iZzd;
        int iZzD;
        int i2 = zzuq.zzf;
        int iZzD2 = zzuq.zzD(i << 3);
        if (zzabaVar == zzaba.GROUP) {
            zzzg zzzgVar = (zzzg) obj;
            byte[] bArr = zzye.zzd;
            if (zzzgVar instanceof zztm) {
                throw null;
            }
            iZzD2 += iZzD2;
        }
        zzabb zzabbVar = zzabb.INT;
        int iZzE = 4;
        switch (zzabaVar) {
            case DOUBLE:
                ((Double) obj).doubleValue();
                iZzE = 8;
                return iZzD2 + iZzE;
            case FLOAT:
                ((Float) obj).floatValue();
                return iZzD2 + iZzE;
            case INT64:
                iZzE = zzuq.zzE(((Long) obj).longValue());
                return iZzD2 + iZzE;
            case UINT64:
                iZzE = zzuq.zzE(((Long) obj).longValue());
                return iZzD2 + iZzE;
            case INT32:
                iZzE = zzuq.zzz(((Integer) obj).intValue());
                return iZzD2 + iZzE;
            case FIXED64:
                ((Long) obj).longValue();
                iZzE = 8;
                return iZzD2 + iZzE;
            case FIXED32:
                ((Integer) obj).intValue();
                return iZzD2 + iZzE;
            case BOOL:
                ((Boolean) obj).booleanValue();
                iZzE = 1;
                return iZzD2 + iZzE;
            case STRING:
                if (!(obj instanceof zzud)) {
                    iZzE = zzuq.zzC((String) obj);
                    return iZzD2 + iZzE;
                }
                iZzd = ((zzud) obj).zzd();
                iZzD = zzuq.zzD(iZzd);
                iZzE = iZzD + iZzd;
                return iZzD2 + iZzE;
            case GROUP:
                iZzE = ((zzzg) obj).zzX();
                return iZzD2 + iZzE;
            case MESSAGE:
                if (!(obj instanceof zzyl)) {
                    iZzE = zzuq.zzA((zzzg) obj);
                    return iZzD2 + iZzE;
                }
                iZzd = ((zzyl) obj).zza();
                iZzD = zzuq.zzD(iZzd);
                iZzE = iZzD + iZzd;
                return iZzD2 + iZzE;
            case BYTES:
                if (obj instanceof zzud) {
                    iZzd = ((zzud) obj).zzd();
                    iZzD = zzuq.zzD(iZzd);
                } else {
                    iZzd = ((byte[]) obj).length;
                    iZzD = zzuq.zzD(iZzd);
                }
                iZzE = iZzD + iZzd;
                return iZzD2 + iZzE;
            case UINT32:
                iZzE = zzuq.zzD(((Integer) obj).intValue());
                return iZzD2 + iZzE;
            case ENUM:
                iZzE = obj instanceof zzxx ? zzuq.zzz(((zzxx) obj).zza()) : zzuq.zzz(((Integer) obj).intValue());
                return iZzD2 + iZzE;
            case SFIXED32:
                ((Integer) obj).intValue();
                return iZzD2 + iZzE;
            case SFIXED64:
                ((Long) obj).longValue();
                iZzE = 8;
                return iZzD2 + iZzE;
            case SINT32:
                int iIntValue = ((Integer) obj).intValue();
                iZzE = zzuq.zzD((iIntValue >> 31) ^ (iIntValue + iIntValue));
                return iZzD2 + iZzE;
            case SINT64:
                long jLongValue = ((Long) obj).longValue();
                iZzE = zzuq.zzE((jLongValue >> 63) ^ (jLongValue + jLongValue));
                return iZzD2 + iZzE;
            default:
                throw new RuntimeException("There is no way to get here, but the compiler thinks otherwise.");
        }
    }

    public static int zzb(zzxj zzxjVar, Object obj) {
        zzaba zzabaVarZzd = zzxjVar.zzd();
        int iZza = zzxjVar.zza();
        if (!zzxjVar.zzg()) {
            return zza(zzabaVarZzd, iZza, obj);
        }
        zzxjVar.zzf();
        Iterator it = ((List) obj).iterator();
        int iZza2 = 0;
        while (it.hasNext()) {
            iZza2 += zza(zzabaVarZzd, iZza, it.next());
        }
        return iZza2;
    }

    public static zzxk zze() {
        return zzb;
    }

    private static Object zzn(Object obj) {
        if (obj instanceof zzzl) {
            return ((zzzl) obj).zzc();
        }
        if (!(obj instanceof byte[])) {
            return obj;
        }
        byte[] bArr = (byte[]) obj;
        int length = bArr.length;
        byte[] bArr2 = new byte[length];
        System.arraycopy(bArr, 0, bArr2, 0, length);
        return bArr2;
    }

    private final void zzo(Map.Entry entry) {
        zzzg zzzgVarZzD;
        zzxj zzxjVar = (zzxj) entry.getKey();
        Object value = entry.getValue();
        if (value instanceof zzyl) {
            throw null;
        }
        if (zzxjVar.zzg()) {
            Object objZzf = zzf(zzxjVar);
            if (objZzf == null) {
                objZzf = new ArrayList();
            }
            Iterator it = ((List) value).iterator();
            while (it.hasNext()) {
                ((List) objZzf).add(zzn(it.next()));
            }
            this.zza.put(zzxjVar, objZzf);
            return;
        }
        if (zzxjVar.zze() != zzabb.MESSAGE) {
            this.zza.put(zzxjVar, zzn(value));
            return;
        }
        Object objZzf2 = zzf(zzxjVar);
        if (objZzf2 == null) {
            this.zza.put(zzxjVar, zzn(value));
            return;
        }
        if (objZzf2 instanceof zzzl) {
            zzzgVarZzD = zzxjVar.zzc((zzzl) objZzf2, (zzzl) value);
        } else {
            zzzf zzzfVarZzav = ((zzzg) objZzf2).zzav();
            zzxjVar.zzb(zzzfVarZzav, (zzzg) value);
            zzzgVarZzD = zzzfVarZzav.zzD();
        }
        this.zza.put(zzxjVar, zzzgVarZzD);
    }

    private static boolean zzp(Map.Entry entry) {
        zzxj zzxjVar = (zzxj) entry.getKey();
        if (zzxjVar.zze() != zzabb.MESSAGE) {
            return true;
        }
        if (!zzxjVar.zzg()) {
            return zzq(entry.getValue());
        }
        Iterator it = ((List) entry.getValue()).iterator();
        while (it.hasNext()) {
            if (!zzq(it.next())) {
                return false;
            }
        }
        return true;
    }

    private static boolean zzq(Object obj) {
        if (obj instanceof zzzh) {
            return ((zzzh) obj).zzay();
        }
        if (obj instanceof zzyl) {
            return true;
        }
        throw new IllegalArgumentException("Wrong object type used with protocol message reflection.");
    }

    private static final int zzr(Map.Entry entry) {
        zzxj zzxjVar = (zzxj) entry.getKey();
        Object value = entry.getValue();
        if (zzxjVar.zze() != zzabb.MESSAGE || zzxjVar.zzg()) {
            return zzb(zzxjVar, value);
        }
        zzxjVar.zzf();
        if (!(value instanceof zzyl)) {
            int iZzD = zzuq.zzD(((zzxj) entry.getKey()).zza());
            int iZzD2 = zzuq.zzD(24) + zzuq.zzA((zzzg) value);
            int iZzD3 = zzuq.zzD(16);
            int iZzD4 = zzuq.zzD(8);
            return iZzD4 + iZzD4 + iZzD3 + iZzD + iZzD2;
        }
        int iZzD5 = zzuq.zzD(((zzxj) entry.getKey()).zza());
        int iZza = ((zzyl) value).zza();
        int iZzD6 = zzuq.zzD(iZza) + iZza;
        int iZzD7 = zzuq.zzD(24);
        int iZzD8 = zzuq.zzD(16);
        int iZzD9 = zzuq.zzD(8);
        return iZzD9 + iZzD9 + iZzD8 + iZzD5 + iZzD7 + iZzD6;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:32:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private static final void zzs(com.google.android.gms.internal.gtm.zzxj r4, java.lang.Object r5) {
        /*
            com.google.android.gms.internal.gtm.zzaba r0 = r4.zzd()
            byte[] r1 = com.google.android.gms.internal.gtm.zzye.zzd
            r5.getClass()
            com.google.android.gms.internal.gtm.zzaba r1 = com.google.android.gms.internal.gtm.zzaba.DOUBLE
            com.google.android.gms.internal.gtm.zzabb r1 = com.google.android.gms.internal.gtm.zzabb.INT
            com.google.android.gms.internal.gtm.zzabb r0 = r0.zza()
            int r0 = r0.ordinal()
            switch(r0) {
                case 0: goto L43;
                case 1: goto L40;
                case 2: goto L3d;
                case 3: goto L3a;
                case 4: goto L37;
                case 5: goto L34;
                case 6: goto L2b;
                case 7: goto L22;
                case 8: goto L19;
                default: goto L18;
            }
        L18:
            goto L48
        L19:
            boolean r0 = r5 instanceof com.google.android.gms.internal.gtm.zzzg
            if (r0 != 0) goto L47
            boolean r0 = r5 instanceof com.google.android.gms.internal.gtm.zzyl
            if (r0 == 0) goto L48
            goto L47
        L22:
            boolean r0 = r5 instanceof java.lang.Integer
            if (r0 != 0) goto L47
            boolean r0 = r5 instanceof com.google.android.gms.internal.gtm.zzxx
            if (r0 == 0) goto L48
            goto L47
        L2b:
            boolean r0 = r5 instanceof com.google.android.gms.internal.gtm.zzud
            if (r0 != 0) goto L47
            boolean r0 = r5 instanceof byte[]
            if (r0 == 0) goto L48
            goto L47
        L34:
            boolean r0 = r5 instanceof java.lang.String
            goto L45
        L37:
            boolean r0 = r5 instanceof java.lang.Boolean
            goto L45
        L3a:
            boolean r0 = r5 instanceof java.lang.Double
            goto L45
        L3d:
            boolean r0 = r5 instanceof java.lang.Float
            goto L45
        L40:
            boolean r0 = r5 instanceof java.lang.Long
            goto L45
        L43:
            boolean r0 = r5 instanceof java.lang.Integer
        L45:
            if (r0 == 0) goto L48
        L47:
            return
        L48:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            int r1 = r4.zza()
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
            com.google.android.gms.internal.gtm.zzaba r4 = r4.zzd()
            com.google.android.gms.internal.gtm.zzabb r4 = r4.zza()
            java.lang.Class r5 = r5.getClass()
            java.lang.String r5 = r5.getName()
            r2 = 3
            java.lang.Object[] r2 = new java.lang.Object[r2]
            r3 = 0
            r2[r3] = r1
            r1 = 1
            r2[r1] = r4
            r4 = 2
            r2[r4] = r5
            java.lang.String r4 = "Wrong object type used with protocol message reflection.\nField number: %d, field java type: %s, value type: %s\n"
            java.lang.String r4 = java.lang.String.format(r4, r2)
            r0.<init>(r4)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.gtm.zzxk.zzs(com.google.android.gms.internal.gtm.zzxj, java.lang.Object):void");
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof zzxk) {
            return this.zza.equals(((zzxk) obj).zza);
        }
        return false;
    }

    public final int hashCode() {
        return this.zza.hashCode();
    }

    public final int zzc() {
        int iZzr = 0;
        for (int i = 0; i < this.zza.zzb(); i++) {
            iZzr += zzr(this.zza.zzg(i));
        }
        Iterator it = this.zza.zzc().iterator();
        while (it.hasNext()) {
            iZzr += zzr((Map.Entry) it.next());
        }
        return iZzr;
    }

    /* renamed from: zzd, reason: merged with bridge method [inline-methods] */
    public final zzxk clone() {
        zzxk zzxkVar = new zzxk();
        for (int i = 0; i < this.zza.zzb(); i++) {
            Map.Entry entryZzg = this.zza.zzg(i);
            zzxkVar.zzk((zzxj) entryZzg.getKey(), entryZzg.getValue());
        }
        for (Map.Entry entry : this.zza.zzc()) {
            zzxkVar.zzk((zzxj) entry.getKey(), entry.getValue());
        }
        zzxkVar.zzd = this.zzd;
        return zzxkVar;
    }

    public final Object zzf(zzxj zzxjVar) {
        Object obj = this.zza.get(zzxjVar);
        if (!(obj instanceof zzyl)) {
            return obj;
        }
        throw null;
    }

    public final Iterator zzg() {
        return this.zzd ? new zzyk(this.zza.entrySet().iterator()) : this.zza.entrySet().iterator();
    }

    public final void zzh(zzxj zzxjVar, Object obj) {
        List arrayList;
        if (!((zzxs) zzxjVar).zzd) {
            throw new IllegalArgumentException("addRepeatedField() can only be called on repeated fields.");
        }
        zzs(zzxjVar, obj);
        Object objZzf = zzf(zzxjVar);
        if (objZzf == null) {
            arrayList = new ArrayList();
            this.zza.put(zzxjVar, arrayList);
        } else {
            arrayList = (List) objZzf;
        }
        arrayList.add(obj);
    }

    public final void zzi() {
        if (this.zzc) {
            return;
        }
        for (int i = 0; i < this.zza.zzb(); i++) {
            Map.Entry entryZzg = this.zza.zzg(i);
            if (entryZzg.getValue() instanceof zzxv) {
                ((zzxv) entryZzg.getValue()).zzal();
            }
        }
        this.zza.zza();
        this.zzc = true;
    }

    public final void zzj(zzxk zzxkVar) {
        for (int i = 0; i < zzxkVar.zza.zzb(); i++) {
            zzo(zzxkVar.zza.zzg(i));
        }
        Iterator it = zzxkVar.zza.zzc().iterator();
        while (it.hasNext()) {
            zzo((Map.Entry) it.next());
        }
    }

    public final void zzk(zzxj zzxjVar, Object obj) {
        if (!zzxjVar.zzg()) {
            zzs(zzxjVar, obj);
        } else {
            if (!(obj instanceof List)) {
                throw new IllegalArgumentException("Wrong object type used with protocol message reflection.");
            }
            ArrayList arrayList = new ArrayList();
            arrayList.addAll((List) obj);
            int size = arrayList.size();
            for (int i = 0; i < size; i++) {
                zzs(zzxjVar, arrayList.get(i));
            }
            obj = arrayList;
        }
        if (obj instanceof zzyl) {
            this.zzd = true;
        }
        this.zza.put(zzxjVar, obj);
    }

    public final boolean zzl() {
        return this.zzc;
    }

    public final boolean zzm() {
        for (int i = 0; i < this.zza.zzb(); i++) {
            if (!zzp(this.zza.zzg(i))) {
                return false;
            }
        }
        Iterator it = this.zza.zzc().iterator();
        while (it.hasNext()) {
            if (!zzp((Map.Entry) it.next())) {
                return false;
            }
        }
        return true;
    }

    private zzxk(boolean z) {
        zzi();
        zzi();
    }
}
