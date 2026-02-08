package com.appsflyer.internal;

import android.content.Context;
import com.appsflyer.internal.AFj1qSDK;
import com.facebook.AccessToken;
import com.facebook.FacebookSdk;
import java.util.concurrent.ExecutorService;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class AFj1vSDK extends AFi1cSDK {
    private final AFj1xSDK areAllFieldsValid;
    private final Runnable component4;
    private String copy;
    private final AFd1qSDK getCurrencyIso4217Code;
    private final ExecutorService getRevenue;

    @Override // com.appsflyer.internal.AFj1sSDK
    public final void getMediationNetwork(final Context context) {
        Intrinsics.checkNotNullParameter(context, "");
        if (!getMonetizationNetwork(context)) {
            this.component4.run();
        } else {
            this.getRevenue.execute(new Runnable() { // from class: com.appsflyer.internal.AFj1vSDK$$ExternalSyntheticLambda0
                @Override // java.lang.Runnable
                public final void run() {
                    AFj1vSDK.getRevenue(this.f$0, context);
                }
            });
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:37:0x00aa A[PHI: r0
      0x00aa: PHI (r0v8 java.lang.String) = (r0v7 java.lang.String), (r0v15 java.lang.String), (r0v22 java.lang.String) binds: [B:15:0x0048, B:25:0x0078, B:35:0x00a7] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final boolean getMonetizationNetwork(android.content.Context r11) {
        /*
            Method dump skipped, instructions count: 215
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.appsflyer.internal.AFj1vSDK.getMonetizationNetwork(android.content.Context):boolean");
    }

    private final boolean AFAdRevenueData(Context context) {
        int i = AFa1ySDK.getMediationNetwork[this.areAllFieldsValid.ordinal()];
        if (i == 1) {
            return getRevenue(context);
        }
        if (i == 2) {
            return getCurrencyIso4217Code(context);
        }
        if (i == 3) {
            return component4(context);
        }
        throw new NoWhenBranchMatchedException();
    }

    private static boolean getRevenue(Context context) {
        return context.getPackageManager().resolveContentProvider("com.facebook.katana.provider.InstallReferrerProvider", 0) != null;
    }

    private static boolean getCurrencyIso4217Code(Context context) {
        return context.getPackageManager().resolveContentProvider("com.instagram.contentprovider.InstallReferrerProvider", 0) != null;
    }

    private static boolean component4(Context context) {
        return context.getPackageManager().resolveContentProvider("com.facebook.lite.provider.InstallReferrerProvider", 0) != null;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public AFj1vSDK(AFd1qSDK aFd1qSDK, ExecutorService executorService, AFj1xSDK aFj1xSDK, Runnable runnable, Runnable runnable2) {
        String str;
        Intrinsics.checkNotNullParameter(aFd1qSDK, "");
        Intrinsics.checkNotNullParameter(executorService, "");
        Intrinsics.checkNotNullParameter(aFj1xSDK, "");
        Intrinsics.checkNotNullParameter(runnable, "");
        Intrinsics.checkNotNullParameter(runnable2, "");
        int i = AFj1qSDK.AFa1uSDK.getMonetizationNetwork[aFj1xSDK.ordinal()];
        if (i == 1) {
            str = AccessToken.DEFAULT_GRAPH_DOMAIN;
        } else if (i == 2) {
            str = FacebookSdk.INSTAGRAM;
        } else {
            if (i != 3) {
                throw new NoWhenBranchMatchedException();
            }
            str = "facebook_lite";
        }
        super("app", str, aFd1qSDK, runnable);
        this.getCurrencyIso4217Code = aFd1qSDK;
        this.getRevenue = executorService;
        this.areAllFieldsValid = aFj1xSDK;
        this.component4 = runnable2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0110  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0112 A[Catch: all -> 0x0271, TRY_LEAVE, TryCatch #0 {all -> 0x0271, blocks: (B:9:0x004c, B:11:0x0052, B:26:0x0112, B:12:0x0077, B:13:0x008c, B:14:0x0091, B:15:0x0092, B:17:0x0098, B:18:0x00bc, B:19:0x00d0, B:21:0x00d6, B:22:0x00fa), top: B:112:0x0045 }] */
    /* JADX WARN: Removed duplicated region for block: B:72:0x0259  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x0262  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x0265  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x02ad  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x02b6  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x02b8 A[PHI: r9
      0x02b8: PHI (r9v5 android.content.ContentProviderClient) = 
      (r9v3 android.content.ContentProviderClient)
      (r9v7 android.content.ContentProviderClient)
      (r9v7 android.content.ContentProviderClient)
     binds: [B:95:0x02b6, B:66:0x0240, B:75:0x0262] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:97:0x02bc  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x02be A[PHI: r9
      0x02be: PHI (r9v4 android.content.ContentProviderClient) = 
      (r9v3 android.content.ContentProviderClient)
      (r9v7 android.content.ContentProviderClient)
      (r9v7 android.content.ContentProviderClient)
     binds: [B:97:0x02bc, B:68:0x0244, B:77:0x0265] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void getRevenue(com.appsflyer.internal.AFj1vSDK r30, android.content.Context r31) {
        /*
            Method dump skipped, instructions count: 741
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.appsflyer.internal.AFj1vSDK.getRevenue(com.appsflyer.internal.AFj1vSDK, android.content.Context):void");
    }

    public /* synthetic */ class AFa1ySDK {
        public static final /* synthetic */ int[] getMediationNetwork;

        static {
            int[] iArr = new int[AFj1xSDK.values().length];
            try {
                iArr[AFj1xSDK.FACEBOOK.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[AFj1xSDK.INSTAGRAM.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[AFj1xSDK.FACEBOOK_LITE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            getMediationNetwork = iArr;
        }
    }
}
