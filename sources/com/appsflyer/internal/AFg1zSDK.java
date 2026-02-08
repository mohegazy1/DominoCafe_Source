package com.appsflyer.internal;

import com.appsflyer.AFLogger;
import com.appsflyer.internal.components.network.http.exceptions.HttpException;
import java.io.InterruptedIOException;
import java.net.SocketTimeoutException;

/* loaded from: classes.dex */
public final class AFg1zSDK extends AFe1eSDK<AFf1bSDK> {
    private final AFg1ySDK areAllFieldsValid;
    public AFi1ySDK component1;
    public final AFg1xSDK component2;
    public AFf1bSDK component3;
    private final AFd1qSDK component4;
    private final String copy;
    private final AFg1wSDK copydefault;
    private final AFg1sSDK equals;
    private final AFg1vSDK hashCode;
    private final AFe1qSDK toString;

    @Override // com.appsflyer.internal.AFe1eSDK
    public final boolean getMediationNetwork() {
        return false;
    }

    @Override // com.appsflyer.internal.AFe1eSDK
    public final long getMonetizationNetwork() {
        return 1500L;
    }

    public AFg1zSDK(AFg1ySDK aFg1ySDK, AFd1qSDK aFd1qSDK, AFg1wSDK aFg1wSDK, AFg1vSDK aFg1vSDK, AFe1qSDK aFe1qSDK, AFg1sSDK aFg1sSDK, String str, AFg1xSDK aFg1xSDK) {
        super(AFf1zSDK.RC_CDN, new AFf1zSDK[0], "UpdateRemoteConfiguration");
        this.component3 = null;
        this.areAllFieldsValid = aFg1ySDK;
        this.component4 = aFd1qSDK;
        this.copydefault = aFg1wSDK;
        this.hashCode = aFg1vSDK;
        this.toString = aFe1qSDK;
        this.equals = aFg1sSDK;
        this.copy = str;
        this.component2 = aFg1xSDK;
    }

    @Override // com.appsflyer.internal.AFe1eSDK
    public final AFe1cSDK AFAdRevenueData() throws Exception {
        try {
            AFf1bSDK aFf1bSDKAreAllFieldsValid = areAllFieldsValid();
            this.component3 = aFf1bSDKAreAllFieldsValid;
            if (aFf1bSDKAreAllFieldsValid == AFf1bSDK.FAILURE) {
                return AFe1cSDK.FAILURE;
            }
            return AFe1cSDK.SUCCESS;
        } catch (InterruptedIOException e) {
            e = e;
            AFLogger.INSTANCE.e(AFh1vSDK.REMOTE_CONTROL, "RC update config failed", e, false, false, false);
            this.component3 = AFf1bSDK.FAILURE;
            return AFe1cSDK.TIMEOUT;
        } catch (InterruptedException e2) {
            e = e2;
            AFLogger.INSTANCE.e(AFh1vSDK.REMOTE_CONTROL, "RC update config failed", e, false, false, false);
            this.component3 = AFf1bSDK.FAILURE;
            return AFe1cSDK.TIMEOUT;
        } catch (SocketTimeoutException unused) {
            this.component3 = AFf1bSDK.FAILURE;
            return AFe1cSDK.TIMEOUT;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0064  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0070 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private com.appsflyer.internal.AFf1bSDK areAllFieldsValid() throws java.lang.InterruptedException, java.security.NoSuchAlgorithmException, java.security.InvalidKeyException, java.io.InterruptedIOException {
        /*
            Method dump skipped, instructions count: 558
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.appsflyer.internal.AFg1zSDK.areAllFieldsValid():com.appsflyer.internal.AFf1bSDK");
    }

    private void getRevenue(String str, long j, AFi1wSDK aFi1wSDK, String str2, AFe1kSDK<AFi1vSDK> aFe1kSDK) {
        getMonetizationNetwork(str, j, aFe1kSDK, aFe1kSDK != null ? aFe1kSDK.getBody() : null, aFi1wSDK, str2 != null ? str2 : null, null);
    }

    private void getMonetizationNetwork(String str, long j, AFe1kSDK<?> aFe1kSDK, AFi1vSDK aFi1vSDK, AFi1wSDK aFi1wSDK, String str2, Throwable th) {
        long j2;
        int statusCode;
        Throwable cause;
        long j3;
        if (aFe1kSDK != null) {
            j2 = aFe1kSDK.AFAdRevenueData.getRevenue;
            statusCode = aFe1kSDK.getStatusCode();
        } else {
            j2 = 0;
            statusCode = 0;
        }
        if (th instanceof HttpException) {
            cause = th.getCause();
            j3 = ((HttpException) th).getMetrics().getRevenue;
        } else {
            cause = th;
            j3 = j2;
        }
        this.component1 = new AFi1ySDK(aFi1vSDK != null ? aFi1vSDK.getMediationNetwork : null, str, j3, System.currentTimeMillis() - j, statusCode, aFi1wSDK, str2, cause);
    }
}
