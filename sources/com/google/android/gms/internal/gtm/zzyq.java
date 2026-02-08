package com.google.android.gms.internal.gtm;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* compiled from: com.google.android.gms:play-services-analytics-impl@@18.0.4 */
/* loaded from: classes2.dex */
final class zzyq extends zzyu {
    private static final Class zza = Collections.unmodifiableList(Collections.emptyList()).getClass();

    private zzyq() {
        super(null);
    }

    /* synthetic */ zzyq(zzyp zzypVar) {
        super(null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private static List zzf(Object obj, long j, int i) {
        zzyn zzynVar;
        List list = (List) zzaau.zzf(obj, j);
        if (list.isEmpty()) {
            List zzynVar2 = list instanceof zzyo ? new zzyn(i) : ((list instanceof zzzo) && (list instanceof zzyd)) ? ((zzyd) list).zzd(i) : new ArrayList(i);
            zzaau.zzs(obj, j, zzynVar2);
            return zzynVar2;
        }
        if (zza.isAssignableFrom(list.getClass())) {
            ArrayList arrayList = new ArrayList(list.size() + i);
            arrayList.addAll(list);
            zzaau.zzs(obj, j, arrayList);
            zzynVar = arrayList;
        } else {
            if (!(list instanceof zzaap)) {
                if (!(list instanceof zzzo) || !(list instanceof zzyd)) {
                    return list;
                }
                zzyd zzydVar = (zzyd) list;
                if (zzydVar.zzc()) {
                    return list;
                }
                zzyd zzydVarZzd = zzydVar.zzd(list.size() + i);
                zzaau.zzs(obj, j, zzydVarZzd);
                return zzydVarZzd;
            }
            zzyn zzynVar3 = new zzyn(list.size() + i);
            zzynVar3.addAll(zzynVar3.size(), (zzaap) list);
            zzaau.zzs(obj, j, zzynVar3);
            zzynVar = zzynVar3;
        }
        return zzynVar;
    }

    @Override // com.google.android.gms.internal.gtm.zzyu
    final List zza(Object obj, long j) {
        return zzf(obj, j, 10);
    }

    @Override // com.google.android.gms.internal.gtm.zzyu
    final void zzb(Object obj, long j) {
        Object objUnmodifiableList;
        List list = (List) zzaau.zzf(obj, j);
        if (list instanceof zzyo) {
            objUnmodifiableList = ((zzyo) list).zze();
        } else {
            if (zza.isAssignableFrom(list.getClass())) {
                return;
            }
            if ((list instanceof zzzo) && (list instanceof zzyd)) {
                zzyd zzydVar = (zzyd) list;
                if (zzydVar.zzc()) {
                    zzydVar.zzb();
                    return;
                }
                return;
            }
            objUnmodifiableList = Collections.unmodifiableList(list);
        }
        zzaau.zzs(obj, j, objUnmodifiableList);
    }

    @Override // com.google.android.gms.internal.gtm.zzyu
    final void zzc(Object obj, Object obj2, long j) {
        List list = (List) zzaau.zzf(obj2, j);
        List listZzf = zzf(obj, j, list.size());
        int size = listZzf.size();
        int size2 = list.size();
        if (size > 0 && size2 > 0) {
            listZzf.addAll(list);
        }
        if (size > 0) {
            list = listZzf;
        }
        zzaau.zzs(obj, j, list);
    }
}
