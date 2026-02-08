package com.google.android.gms.analytics;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import com.google.android.gms.internal.gtm.zzfk;

/* compiled from: com.google.android.gms:play-services-analytics@@18.0.4 */
/* loaded from: classes.dex */
public final class AnalyticsReceiver extends BroadcastReceiver {
    private zzfk zza;

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) throws PackageManager.NameNotFoundException {
        if (this.zza == null) {
            this.zza = new zzfk();
        }
        this.zza.zza(context, intent);
    }
}
