package com.google.android.gms.internal.measurement;

import com.google.android.gms.internal.measurement.zzkx;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* compiled from: com.google.android.gms:play-services-measurement-base@@22.1.0 */
/* loaded from: classes2.dex */
final class zzkv<T extends zzkx<T>> {
    private static final zzkv<?> zzb = new zzkv<>(true);
    final zzne<T, Object> zza;
    private boolean zzc;
    private boolean zzd;

    static int zza(zzof zzofVar, int i, Object obj) {
        int iZzi = zzkl.zzi(i);
        if (zzofVar == zzof.zzj) {
            zzle.zza((zzml) obj);
            iZzi <<= 1;
        }
        return iZzi + zza(zzofVar, obj);
    }

    private static int zza(zzof zzofVar, Object obj) {
        switch (zzku.zzb[zzofVar.ordinal()]) {
            case 1:
                return zzkl.zza(((Double) obj).doubleValue());
            case 2:
                return zzkl.zza(((Float) obj).floatValue());
            case 3:
                return zzkl.zzd(((Long) obj).longValue());
            case 4:
                return zzkl.zzg(((Long) obj).longValue());
            case 5:
                return zzkl.zzf(((Integer) obj).intValue());
            case 6:
                return zzkl.zzc(((Long) obj).longValue());
            case 7:
                return zzkl.zze(((Integer) obj).intValue());
            case 8:
                return zzkl.zza(((Boolean) obj).booleanValue());
            case 9:
                return zzkl.zzb((zzml) obj);
            case 10:
                if (obj instanceof zzlp) {
                    return zzkl.zza((zzlp) obj);
                }
                return zzkl.zzc((zzml) obj);
            case 11:
                if (obj instanceof zzjs) {
                    return zzkl.zzb((zzjs) obj);
                }
                return zzkl.zzb((String) obj);
            case 12:
                if (obj instanceof zzjs) {
                    return zzkl.zzb((zzjs) obj);
                }
                return zzkl.zza((byte[]) obj);
            case 13:
                return zzkl.zzj(((Integer) obj).intValue());
            case 14:
                return zzkl.zzg(((Integer) obj).intValue());
            case 15:
                return zzkl.zze(((Long) obj).longValue());
            case 16:
                return zzkl.zzh(((Integer) obj).intValue());
            case 17:
                return zzkl.zzf(((Long) obj).longValue());
            case 18:
                if (obj instanceof zzlh) {
                    return zzkl.zzd(((zzlh) obj).zza());
                }
                return zzkl.zzd(((Integer) obj).intValue());
            default:
                throw new RuntimeException("There is no way to get here, but the compiler thinks otherwise.");
        }
    }

    public static int zza(zzkx<?> zzkxVar, Object obj) {
        zzof zzofVarZzb = zzkxVar.zzb();
        int iZza = zzkxVar.zza();
        if (zzkxVar.zze()) {
            List list = (List) obj;
            int size = list.size();
            int i = 0;
            if (!zzkxVar.zzd()) {
                int iZza2 = 0;
                while (i < size) {
                    iZza2 += zza(zzofVarZzb, iZza, list.get(i));
                    i++;
                }
                return iZza2;
            }
            if (list.isEmpty()) {
                return 0;
            }
            int iZza3 = 0;
            while (i < size) {
                iZza3 += zza(zzofVarZzb, list.get(i));
                i++;
            }
            return zzkl.zzi(iZza) + iZza3 + zzkl.zzj(iZza3);
        }
        return zza(zzofVarZzb, iZza, obj);
    }

    public final int zza() {
        int iZza = this.zza.zza();
        int iZza2 = 0;
        for (int i = 0; i < iZza; i++) {
            iZza2 += zza((Map.Entry) this.zza.zza(i));
        }
        Iterator it = this.zza.zzb().iterator();
        while (it.hasNext()) {
            iZza2 += zza((Map.Entry) it.next());
        }
        return iZza2;
    }

    private static int zza(Map.Entry<T, Object> entry) {
        T key = entry.getKey();
        Object value = entry.getValue();
        if (key.zzc() == zzop.MESSAGE && !key.zze() && !key.zzd()) {
            if (value instanceof zzlp) {
                return zzkl.zza(entry.getKey().zza(), (zzlp) value);
            }
            return zzkl.zzb(entry.getKey().zza(), (zzml) value);
        }
        return zza((zzkx<?>) key, value);
    }

    public final int hashCode() {
        return this.zza.hashCode();
    }

    public static <T extends zzkx<T>> zzkv<T> zzb() {
        return (zzkv<T>) zzb;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final /* synthetic */ Object clone() throws CloneNotSupportedException {
        zzkv zzkvVar = new zzkv();
        int iZza = this.zza.zza();
        for (int i = 0; i < iZza; i++) {
            Map.Entry<K, Object> entryZza = this.zza.zza(i);
            zzkvVar.zzb((zzkx) entryZza.getKey(), entryZza.getValue());
        }
        Iterator it = this.zza.zzb().iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            zzkvVar.zzb((zzkx) entry.getKey(), entry.getValue());
        }
        zzkvVar.zzd = this.zzd;
        return zzkvVar;
    }

    private static Object zza(Object obj) {
        if (obj instanceof zzmq) {
            return ((zzmq) obj).clone();
        }
        if (!(obj instanceof byte[])) {
            return obj;
        }
        byte[] bArr = (byte[]) obj;
        byte[] bArr2 = new byte[bArr.length];
        System.arraycopy(bArr, 0, bArr2, 0, bArr.length);
        return bArr2;
    }

    private final Object zza(T t) {
        Object obj = this.zza.get(t);
        if (!(obj instanceof zzlp)) {
            return obj;
        }
        throw new NoSuchMethodError();
    }

    final Iterator<Map.Entry<T, Object>> zzc() {
        if (this.zza.isEmpty()) {
            return Collections.emptyIterator();
        }
        if (this.zzd) {
            return new zzlq(this.zza.zzc().iterator());
        }
        return this.zza.zzc().iterator();
    }

    public final Iterator<Map.Entry<T, Object>> zzd() {
        if (this.zza.isEmpty()) {
            return Collections.emptyIterator();
        }
        if (this.zzd) {
            return new zzlq(this.zza.entrySet().iterator());
        }
        return this.zza.entrySet().iterator();
    }

    private zzkv() {
        this.zza = new zznh();
    }

    private zzkv(zzne<T, Object> zzneVar) {
        this.zza = zzneVar;
        zze();
    }

    private zzkv(boolean z) {
        this(new zznh());
        zze();
    }

    public final void zze() {
        if (this.zzc) {
            return;
        }
        int iZza = this.zza.zza();
        for (int i = 0; i < iZza; i++) {
            Map.Entry<K, Object> entryZza = this.zza.zza(i);
            if (entryZza.getValue() instanceof zzlc) {
                ((zzlc) entryZza.getValue()).zzcl();
            }
        }
        this.zza.zzd();
        this.zzc = true;
    }

    public final void zza(zzkv<T> zzkvVar) {
        int iZza = zzkvVar.zza.zza();
        for (int i = 0; i < iZza; i++) {
            zzb((Map.Entry) zzkvVar.zza.zza(i));
        }
        Iterator it = zzkvVar.zza.zzb().iterator();
        while (it.hasNext()) {
            zzb((Map.Entry) it.next());
        }
    }

    private final void zzb(Map.Entry<T, Object> entry) {
        zzml zzmlVarZzai;
        T key = entry.getKey();
        Object value = entry.getValue();
        boolean z = value instanceof zzlp;
        if (key.zze()) {
            if (z) {
                throw new IllegalStateException("Lazy fields can not be repeated");
            }
            Object objZza = zza((zzkv<T>) key);
            List list = (List) value;
            int size = list.size();
            if (objZza == null) {
                objZza = new ArrayList(size);
            }
            List list2 = (List) objZza;
            for (int i = 0; i < size; i++) {
                list2.add(zza(list.get(i)));
            }
            this.zza.zza((zzne<T, Object>) key, (T) objZza);
            return;
        }
        if (key.zzc() != zzop.MESSAGE) {
            if (z) {
                throw new IllegalStateException("Lazy fields must be message-valued");
            }
            this.zza.zza((zzne<T, Object>) key, (T) zza(value));
            return;
        }
        Object objZza2 = zza((zzkv<T>) key);
        if (objZza2 == null) {
            this.zza.zza((zzne<T, Object>) key, (T) zza(value));
            if (z) {
                this.zzd = true;
                return;
            }
            return;
        }
        if (z) {
            throw new NoSuchMethodError();
        }
        if (objZza2 instanceof zzmq) {
            zzmlVarZzai = key.zza((zzmq) objZza2, (zzmq) value);
        } else {
            zzmlVarZzai = key.zza(((zzml) objZza2).zzcj(), (zzml) value).zzai();
        }
        this.zza.zza((zzne<T, Object>) key, (T) zzmlVarZzai);
    }

    private final void zzb(T t, Object obj) {
        if (t.zze()) {
            if (!(obj instanceof List)) {
                throw new IllegalArgumentException("Wrong object type used with protocol message reflection.");
            }
            List list = (List) obj;
            int size = list.size();
            ArrayList arrayList = new ArrayList(size);
            for (int i = 0; i < size; i++) {
                Object obj2 = list.get(i);
                zzc(t, obj2);
                arrayList.add(obj2);
            }
            obj = arrayList;
        } else {
            zzc(t, obj);
        }
        if (obj instanceof zzlp) {
            this.zzd = true;
        }
        this.zza.zza((zzne<T, Object>) t, (T) obj);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0034  */
    /* JADX WARN: Removed duplicated region for block: B:4:0x0018  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private static void zzc(T r5, java.lang.Object r6) {
        /*
            com.google.android.gms.internal.measurement.zzof r0 = r5.zzb()
            com.google.android.gms.internal.measurement.zzle.zza(r6)
            int[] r1 = com.google.android.gms.internal.measurement.zzku.zza
            com.google.android.gms.internal.measurement.zzop r0 = r0.zzb()
            int r0 = r0.ordinal()
            r0 = r1[r0]
            r1 = 1
            r2 = 0
            switch(r0) {
                case 1: goto L45;
                case 2: goto L42;
                case 3: goto L3f;
                case 4: goto L3c;
                case 5: goto L39;
                case 6: goto L36;
                case 7: goto L2c;
                case 8: goto L23;
                case 9: goto L1a;
                default: goto L18;
            }
        L18:
            r0 = 0
            goto L47
        L1a:
            boolean r0 = r6 instanceof com.google.android.gms.internal.measurement.zzml
            if (r0 != 0) goto L34
            boolean r0 = r6 instanceof com.google.android.gms.internal.measurement.zzlp
            if (r0 == 0) goto L18
            goto L34
        L23:
            boolean r0 = r6 instanceof java.lang.Integer
            if (r0 != 0) goto L34
            boolean r0 = r6 instanceof com.google.android.gms.internal.measurement.zzlh
            if (r0 == 0) goto L18
            goto L34
        L2c:
            boolean r0 = r6 instanceof com.google.android.gms.internal.measurement.zzjs
            if (r0 != 0) goto L34
            boolean r0 = r6 instanceof byte[]
            if (r0 == 0) goto L18
        L34:
            r0 = 1
            goto L47
        L36:
            boolean r0 = r6 instanceof java.lang.String
            goto L47
        L39:
            boolean r0 = r6 instanceof java.lang.Boolean
            goto L47
        L3c:
            boolean r0 = r6 instanceof java.lang.Double
            goto L47
        L3f:
            boolean r0 = r6 instanceof java.lang.Float
            goto L47
        L42:
            boolean r0 = r6 instanceof java.lang.Long
            goto L47
        L45:
            boolean r0 = r6 instanceof java.lang.Integer
        L47:
            if (r0 == 0) goto L4a
            return
        L4a:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            int r3 = r5.zza()
            java.lang.Integer r3 = java.lang.Integer.valueOf(r3)
            com.google.android.gms.internal.measurement.zzof r5 = r5.zzb()
            com.google.android.gms.internal.measurement.zzop r5 = r5.zzb()
            java.lang.Class r6 = r6.getClass()
            java.lang.String r6 = r6.getName()
            r4 = 3
            java.lang.Object[] r4 = new java.lang.Object[r4]
            r4[r2] = r3
            r4[r1] = r5
            r5 = 2
            r4[r5] = r6
            java.lang.String r5 = "Wrong object type used with protocol message reflection.\nField number: %d, field java type: %s, value type: %s\n"
            java.lang.String r5 = java.lang.String.format(r5, r4)
            r0.<init>(r5)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.measurement.zzkv.zzc(com.google.android.gms.internal.measurement.zzkx, java.lang.Object):void");
    }

    static void zza(zzkl zzklVar, zzof zzofVar, int i, Object obj) throws IOException {
        if (zzofVar == zzof.zzj) {
            zzml zzmlVar = (zzml) obj;
            zzle.zza(zzmlVar);
            zzklVar.zzc(i, 3);
            zzmlVar.zza(zzklVar);
            zzklVar.zzc(i, 4);
        }
        zzklVar.zzc(i, zzofVar.zza());
        switch (zzku.zzb[zzofVar.ordinal()]) {
            case 1:
                zzklVar.zzb(((Double) obj).doubleValue());
                break;
            case 2:
                zzklVar.zzb(((Float) obj).floatValue());
                break;
            case 3:
                zzklVar.zzb(((Long) obj).longValue());
                break;
            case 4:
                zzklVar.zzb(((Long) obj).longValue());
                break;
            case 5:
                zzklVar.zzb(((Integer) obj).intValue());
                break;
            case 6:
                zzklVar.zza(((Long) obj).longValue());
                break;
            case 7:
                zzklVar.zza(((Integer) obj).intValue());
                break;
            case 8:
                zzklVar.zzb(((Boolean) obj).booleanValue());
                break;
            case 9:
                ((zzml) obj).zza(zzklVar);
                break;
            case 10:
                zzklVar.zza((zzml) obj);
                break;
            case 11:
                if (obj instanceof zzjs) {
                    zzklVar.zza((zzjs) obj);
                    break;
                } else {
                    zzklVar.zza((String) obj);
                    break;
                }
            case 12:
                if (obj instanceof zzjs) {
                    zzklVar.zza((zzjs) obj);
                    break;
                } else {
                    byte[] bArr = (byte[]) obj;
                    zzklVar.zzb(bArr, 0, bArr.length);
                    break;
                }
            case 13:
                zzklVar.zzc(((Integer) obj).intValue());
                break;
            case 14:
                zzklVar.zza(((Integer) obj).intValue());
                break;
            case 15:
                zzklVar.zza(((Long) obj).longValue());
                break;
            case 16:
                zzklVar.zzk(((Integer) obj).intValue());
                break;
            case 17:
                zzklVar.zzh(((Long) obj).longValue());
                break;
            case 18:
                if (obj instanceof zzlh) {
                    zzklVar.zzb(((zzlh) obj).zza());
                    break;
                } else {
                    zzklVar.zzb(((Integer) obj).intValue());
                    break;
                }
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof zzkv) {
            return this.zza.equals(((zzkv) obj).zza);
        }
        return false;
    }

    public final boolean zzf() {
        return this.zzc;
    }

    public final boolean zzg() {
        int iZza = this.zza.zza();
        for (int i = 0; i < iZza; i++) {
            if (!zzc(this.zza.zza(i))) {
                return false;
            }
        }
        Iterator it = this.zza.zzb().iterator();
        while (it.hasNext()) {
            if (!zzc((Map.Entry) it.next())) {
                return false;
            }
        }
        return true;
    }

    private static <T extends zzkx<T>> boolean zzc(Map.Entry<T, Object> entry) {
        T key = entry.getKey();
        if (key.zzc() != zzop.MESSAGE) {
            return true;
        }
        if (key.zze()) {
            List list = (List) entry.getValue();
            int size = list.size();
            for (int i = 0; i < size; i++) {
                if (!zzb(list.get(i))) {
                    return false;
                }
            }
            return true;
        }
        return zzb(entry.getValue());
    }

    private static boolean zzb(Object obj) {
        if (obj instanceof zzmn) {
            return ((zzmn) obj).zzcn();
        }
        if (obj instanceof zzlp) {
            return true;
        }
        throw new IllegalArgumentException("Wrong object type used with protocol message reflection.");
    }
}
