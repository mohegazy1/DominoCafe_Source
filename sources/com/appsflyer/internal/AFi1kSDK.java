package com.appsflyer.internal;

import android.app.Activity;
import android.net.Uri;
import android.os.Build;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* loaded from: classes.dex */
public final class AFi1kSDK implements AFi1mSDK {
    private String getMediationNetwork;

    @Override // com.appsflyer.internal.AFi1mSDK
    public final void AFAdRevenueData(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "");
        String str = this.getMediationNetwork;
        if (str == null || str.length() == 0) {
            this.getMediationNetwork = getRevenue(activity);
        }
    }

    @Override // com.appsflyer.internal.AFi1mSDK
    public final String getMediationNetwork(Activity activity) {
        String str = this.getMediationNetwork;
        this.getMediationNetwork = null;
        String str2 = str;
        return (str2 == null || str2.length() == 0) ? getRevenue(activity) : str;
    }

    private static String getRevenue(Activity activity) {
        Uri uriS_ = AFc1bSDK.s_(activity != null ? activity.getIntent() : null);
        String string = uriS_ != null ? uriS_.toString() : null;
        if (string == null) {
            string = "";
        }
        if (getRevenue(string)) {
            return null;
        }
        return string;
    }

    private static boolean getRevenue(String str) {
        return StringsKt.startsWith$default(str, "android-app://", false, 2, (Object) null);
    }

    @Override // com.appsflyer.internal.AFi1mSDK
    public final String getCurrencyIso4217Code(Activity activity) {
        Uri uriS_;
        if (activity == null || activity.getIntent() == null) {
            uriS_ = null;
        } else if (Build.VERSION.SDK_INT >= 22) {
            uriS_ = activity.getReferrer();
        } else {
            uriS_ = AFc1bSDK.s_(activity.getIntent());
        }
        String string = uriS_ != null ? uriS_.toString() : null;
        return string == null ? "" : string;
    }
}
