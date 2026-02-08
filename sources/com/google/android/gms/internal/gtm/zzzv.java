package com.google.android.gms.internal.gtm;

import java.io.IOException;
import java.util.Iterator;
import java.util.List;
import java.util.RandomAccess;

/* compiled from: com.google.android.gms:play-services-analytics-impl@@18.0.4 */
/* loaded from: classes2.dex */
final class zzzv {
    public static final /* synthetic */ int zza = 0;
    private static final Class zzb;
    private static final zzaak zzc;
    private static final zzaak zzd;

    static {
        Class<?> cls;
        Class<?> cls2;
        zzaak zzaakVar = null;
        try {
            cls = Class.forName("com.google.protobuf.GeneratedMessage");
        } catch (Throwable unused) {
            cls = null;
        }
        zzb = cls;
        try {
            cls2 = Class.forName("com.google.protobuf.UnknownFieldSetSchema");
        } catch (Throwable unused2) {
            cls2 = null;
        }
        if (cls2 != null) {
            try {
                zzaakVar = (zzaak) cls2.getConstructor(null).newInstance(null);
            } catch (Throwable unused3) {
            }
        }
        zzc = zzaakVar;
        zzd = new zzaam();
    }

    public static void zzA(int i, List list, zzur zzurVar, boolean z) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzurVar.zzp(i, list, z);
    }

    public static void zzB(int i, List list, zzur zzurVar, zzzt zzztVar) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        for (int i2 = 0; i2 < list.size(); i2++) {
            zzurVar.zzq(i, list.get(i2), zzztVar);
        }
    }

    public static void zzC(int i, List list, zzur zzurVar, boolean z) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzurVar.zzs(i, list, z);
    }

    public static void zzD(int i, List list, zzur zzurVar, boolean z) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzurVar.zzu(i, list, z);
    }

    public static void zzE(int i, List list, zzur zzurVar, zzzt zzztVar) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        for (int i2 = 0; i2 < list.size(); i2++) {
            zzurVar.zzv(i, list.get(i2), zzztVar);
        }
    }

    public static void zzF(int i, List list, zzur zzurVar, boolean z) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzurVar.zzy(i, list, z);
    }

    public static void zzG(int i, List list, zzur zzurVar, boolean z) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzurVar.zzA(i, list, z);
    }

    public static void zzH(int i, List list, zzur zzurVar, boolean z) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzurVar.zzC(i, list, z);
    }

    public static void zzI(int i, List list, zzur zzurVar, boolean z) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzurVar.zzE(i, list, z);
    }

    public static void zzJ(int i, List list, zzur zzurVar) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzurVar.zzH(i, list);
    }

    public static void zzK(int i, List list, zzur zzurVar, boolean z) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzurVar.zzJ(i, list, z);
    }

    public static void zzL(int i, List list, zzur zzurVar, boolean z) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzurVar.zzL(i, list, z);
    }

    static int zza(List list) {
        int iZzz;
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof zzxw) {
            zzxw zzxwVar = (zzxw) list;
            iZzz = 0;
            while (i < size) {
                iZzz += zzuq.zzz(zzxwVar.zze(i));
                i++;
            }
        } else {
            iZzz = 0;
            while (i < size) {
                iZzz += zzuq.zzz(((Integer) list.get(i)).intValue());
                i++;
            }
        }
        return iZzz;
    }

    static int zzb(int i, List list, boolean z) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return size * (zzuq.zzD(i << 3) + 4);
    }

    static int zzc(List list) {
        return list.size() * 4;
    }

    static int zzd(int i, List list, boolean z) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return size * (zzuq.zzD(i << 3) + 8);
    }

    static int zze(List list) {
        return list.size() * 8;
    }

    static int zzf(List list) {
        int iZzz;
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof zzxw) {
            zzxw zzxwVar = (zzxw) list;
            iZzz = 0;
            while (i < size) {
                iZzz += zzuq.zzz(zzxwVar.zze(i));
                i++;
            }
        } else {
            iZzz = 0;
            while (i < size) {
                iZzz += zzuq.zzz(((Integer) list.get(i)).intValue());
                i++;
            }
        }
        return iZzz;
    }

    static int zzg(List list) {
        int iZzE;
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof zzyv) {
            zzyv zzyvVar = (zzyv) list;
            iZzE = 0;
            while (i < size) {
                iZzE += zzuq.zzE(zzyvVar.zze(i));
                i++;
            }
        } else {
            iZzE = 0;
            while (i < size) {
                iZzE += zzuq.zzE(((Long) list.get(i)).longValue());
                i++;
            }
        }
        return iZzE;
    }

    static int zzh(int i, Object obj, zzzt zzztVar) {
        int i2 = i << 3;
        if (!(obj instanceof zzym)) {
            return zzuq.zzD(i2) + zzuq.zzB((zzzg) obj, zzztVar);
        }
        int i3 = zzuq.zzf;
        int iZza = ((zzym) obj).zza();
        return zzuq.zzD(i2) + zzuq.zzD(iZza) + iZza;
    }

    static int zzi(List list) {
        int iZzD;
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof zzxw) {
            zzxw zzxwVar = (zzxw) list;
            iZzD = 0;
            while (i < size) {
                int iZze = zzxwVar.zze(i);
                iZzD += zzuq.zzD((iZze >> 31) ^ (iZze + iZze));
                i++;
            }
        } else {
            iZzD = 0;
            while (i < size) {
                int iIntValue = ((Integer) list.get(i)).intValue();
                iZzD += zzuq.zzD((iIntValue >> 31) ^ (iIntValue + iIntValue));
                i++;
            }
        }
        return iZzD;
    }

    static int zzj(List list) {
        int iZzE;
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof zzyv) {
            zzyv zzyvVar = (zzyv) list;
            iZzE = 0;
            while (i < size) {
                long jZze = zzyvVar.zze(i);
                iZzE += zzuq.zzE((jZze >> 63) ^ (jZze + jZze));
                i++;
            }
        } else {
            iZzE = 0;
            while (i < size) {
                long jLongValue = ((Long) list.get(i)).longValue();
                iZzE += zzuq.zzE((jLongValue >> 63) ^ (jLongValue + jLongValue));
                i++;
            }
        }
        return iZzE;
    }

    static int zzk(List list) {
        int iZzD;
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof zzxw) {
            zzxw zzxwVar = (zzxw) list;
            iZzD = 0;
            while (i < size) {
                iZzD += zzuq.zzD(zzxwVar.zze(i));
                i++;
            }
        } else {
            iZzD = 0;
            while (i < size) {
                iZzD += zzuq.zzD(((Integer) list.get(i)).intValue());
                i++;
            }
        }
        return iZzD;
    }

    static int zzl(List list) {
        int iZzE;
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof zzyv) {
            zzyv zzyvVar = (zzyv) list;
            iZzE = 0;
            while (i < size) {
                iZzE += zzuq.zzE(zzyvVar.zze(i));
                i++;
            }
        } else {
            iZzE = 0;
            while (i < size) {
                iZzE += zzuq.zzE(((Long) list.get(i)).longValue());
                i++;
            }
        }
        return iZzE;
    }

    public static zzaak zzm() {
        return zzc;
    }

    public static zzaak zzn() {
        return zzd;
    }

    static Object zzo(Object obj, int i, List list, zzxz zzxzVar, Object obj2, zzaak zzaakVar) {
        if (zzxzVar == null) {
            return obj2;
        }
        if (list instanceof RandomAccess) {
            int size = list.size();
            int i2 = 0;
            for (int i3 = 0; i3 < size; i3++) {
                Integer num = (Integer) list.get(i3);
                int iIntValue = num.intValue();
                if (zzxzVar.zza(iIntValue)) {
                    if (i3 != i2) {
                        list.set(i2, num);
                    }
                    i2++;
                } else {
                    obj2 = zzp(obj, i, iIntValue, obj2, zzaakVar);
                }
            }
            if (i2 != size) {
                list.subList(i2, size).clear();
                return obj2;
            }
        } else {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                int iIntValue2 = ((Integer) it.next()).intValue();
                if (!zzxzVar.zza(iIntValue2)) {
                    obj2 = zzp(obj, i, iIntValue2, obj2, zzaakVar);
                    it.remove();
                }
            }
        }
        return obj2;
    }

    static Object zzp(Object obj, int i, int i2, Object obj2, zzaak zzaakVar) {
        if (obj2 == null) {
            obj2 = zzaakVar.zzc(obj);
        }
        zzaakVar.zzl(obj2, i, i2);
        return obj2;
    }

    static void zzq(zzxg zzxgVar, Object obj, Object obj2) {
        zzxk zzxkVarZzb = zzxgVar.zzb(obj2);
        if (zzxkVarZzb.zza.isEmpty()) {
            return;
        }
        zzxgVar.zzc(obj).zzj(zzxkVarZzb);
    }

    static void zzr(zzaak zzaakVar, Object obj, Object obj2) {
        zzaakVar.zzo(obj, zzaakVar.zze(zzaakVar.zzd(obj), zzaakVar.zzd(obj2)));
    }

    public static void zzs(Class cls) {
        Class cls2;
        if (!zzxv.class.isAssignableFrom(cls) && (cls2 = zzb) != null && !cls2.isAssignableFrom(cls)) {
            throw new IllegalArgumentException("Message classes must extend GeneratedMessage or GeneratedMessageLite");
        }
    }

    static boolean zzt(Object obj, Object obj2) {
        if (obj != obj2) {
            return obj != null && obj.equals(obj2);
        }
        return true;
    }

    public static void zzu(int i, List list, zzur zzurVar, boolean z) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzurVar.zzc(i, list, z);
    }

    public static void zzv(int i, List list, zzur zzurVar) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzurVar.zze(i, list);
    }

    public static void zzw(int i, List list, zzur zzurVar, boolean z) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzurVar.zzg(i, list, z);
    }

    public static void zzx(int i, List list, zzur zzurVar, boolean z) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzurVar.zzj(i, list, z);
    }

    public static void zzy(int i, List list, zzur zzurVar, boolean z) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzurVar.zzl(i, list, z);
    }

    public static void zzz(int i, List list, zzur zzurVar, boolean z) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzurVar.zzn(i, list, z);
    }
}
