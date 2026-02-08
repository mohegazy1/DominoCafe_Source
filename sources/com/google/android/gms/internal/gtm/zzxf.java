package com.google.android.gms.internal.gtm;

import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* compiled from: com.google.android.gms:play-services-analytics-impl@@18.0.4 */
/* loaded from: classes2.dex */
public class zzxf {
    static final zzxf zza = new zzxf(true);
    public static final /* synthetic */ int zzb = 0;
    private static volatile boolean zzc = false;
    private static volatile zzxf zzd;
    private final Map zze;

    zzxf() {
        this.zze = new HashMap();
    }

    public zzxt zzb(zzzg zzzgVar, int i) {
        return (zzxt) this.zze.get(new zzxe(zzzgVar, i));
    }

    zzxf(boolean z) {
        this.zze = Collections.emptyMap();
    }

    public static zzxf zza() {
        zzxf zzxfVar = zzd;
        if (zzxfVar != null) {
            return zzxfVar;
        }
        synchronized (zzxf.class) {
            zzxf zzxfVar2 = zzd;
            if (zzxfVar2 != null) {
                return zzxfVar2;
            }
            zzxf zzxfVarZzb = zzxn.zzb(zzxf.class);
            zzd = zzxfVarZzb;
            return zzxfVarZzb;
        }
    }
}
