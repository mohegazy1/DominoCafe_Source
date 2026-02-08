package com.appsflyer.internal;

import android.content.Context;
import com.facebook.share.internal.ShareConstants;
import java.util.HashMap;
import java.util.Map;
import java.util.Observable;
import java.util.Observer;

/* loaded from: classes.dex */
public abstract class AFj1sSDK extends Observable {
    final Runnable AFAdRevenueData;
    long component1;
    public final String component3;
    public final String getMonetizationNetwork;
    public final Map<String, Object> getMediationNetwork = new HashMap();
    public AFa1zSDK component2 = AFa1zSDK.NOT_STARTED;

    public enum AFa1zSDK {
        NOT_STARTED,
        STARTED,
        FINISHED
    }

    public abstract void getMediationNetwork(Context context);

    public AFj1sSDK(String str, String str2, Runnable runnable) {
        this.AFAdRevenueData = runnable;
        this.getMonetizationNetwork = str2;
        this.component3 = str;
    }

    /* renamed from: com.appsflyer.internal.AFj1sSDK$1, reason: invalid class name */
    final class AnonymousClass1 implements Observer {
        AnonymousClass1() {
        }

        @Override // java.util.Observer
        public final void update(Observable observable, Object obj) {
            AFj1sSDK.this.AFAdRevenueData.run();
        }
    }

    public final void getRevenue() {
        this.getMediationNetwork.put("source", this.getMonetizationNetwork);
        this.getMediationNetwork.put(ShareConstants.MEDIA_TYPE, this.component3);
        this.getMediationNetwork.put("latency", Long.valueOf(System.currentTimeMillis() - this.component1));
        this.component2 = AFa1zSDK.FINISHED;
        setChanged();
        notifyObservers();
    }
}
