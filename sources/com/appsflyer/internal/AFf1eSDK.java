package com.appsflyer.internal;

import com.appsflyer.AFLogger;
import com.appsflyer.attribution.AppsFlyerRequestListener;
import com.google.firebase.analytics.FirebaseAnalytics;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;
import kotlin.text.StringsKt;
import org.json.JSONObject;

/* loaded from: classes.dex */
public class AFf1eSDK extends AFf1oSDK<String> {
    private static final AFf1zSDK[] AFInAppEventParameterName = {AFf1zSDK.DLSDK, AFf1zSDK.ONELINK, AFf1zSDK.REGISTER};
    private final AFd1nSDK AFKeystoreWrapper;
    public final AFa1oSDK component3;
    private final AFf1aSDK copy;
    private final AFe1iSDK copydefault;
    protected final AFg1kSDK equals;
    private final AFd1qSDK hashCode;
    protected final AFd1rSDK toString;
    private final AFg1tSDK valueOf;

    @Override // com.appsflyer.internal.AFf1oSDK
    protected boolean copydefault() {
        return true;
    }

    public AFf1eSDK(AFa1oSDK aFa1oSDK, AFd1kSDK aFd1kSDK) {
        this(aFa1oSDK, aFd1kSDK, null);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AFf1eSDK(AFa1oSDK aFa1oSDK, AFd1kSDK aFd1kSDK, String str) {
        super(aFa1oSDK.getCurrencyIso4217Code(), new AFf1zSDK[]{AFf1zSDK.RC_CDN, AFf1zSDK.FETCH_ADVERTISING_ID}, aFd1kSDK, str);
        this.component3 = aFa1oSDK;
        this.copydefault = aFd1kSDK.AFInAppEventType();
        this.toString = aFd1kSDK.getRevenue();
        this.copy = aFd1kSDK.component2();
        this.AFKeystoreWrapper = aFd1kSDK.values();
        this.hashCode = aFd1kSDK.getMediationNetwork();
        this.equals = aFd1kSDK.component1();
        this.valueOf = aFd1kSDK.v();
        for (AFf1zSDK aFf1zSDK : AFInAppEventParameterName) {
            if (this.getMonetizationNetwork == aFf1zSDK) {
                return;
            }
        }
        int i = this.component3.component1;
        AFf1zSDK aFf1zSDK2 = this.getMonetizationNetwork;
        if (i <= 0) {
            if (aFf1zSDK2 != AFf1zSDK.CONVERSION) {
                this.getRevenue.add(AFf1zSDK.CONVERSION);
                return;
            }
            return;
        }
        this.getCurrencyIso4217Code.add(AFf1zSDK.CONVERSION);
    }

    /* JADX WARN: Removed duplicated region for block: B:35:0x0098  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0099 A[Catch: all -> 0x00ea, TryCatch #4 {all -> 0x00ea, blocks: (B:33:0x0084, B:37:0x00c7, B:36:0x0099), top: B:74:0x0084 }] */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00d3 A[Catch: all -> 0x00e0, Exception -> 0x00e3, NullPointerException -> 0x00e7, TRY_ENTER, TryCatch #9 {NullPointerException -> 0x00e7, Exception -> 0x00e3, all -> 0x00e0, blocks: (B:39:0x00d3, B:40:0x00da, B:41:0x00df), top: B:86:0x00d1 }] */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00da A[Catch: all -> 0x00e0, Exception -> 0x00e3, NullPointerException -> 0x00e7, TryCatch #9 {NullPointerException -> 0x00e7, Exception -> 0x00e3, all -> 0x00e0, blocks: (B:39:0x00d3, B:40:0x00da, B:41:0x00df), top: B:86:0x00d1 }] */
    /* JADX WARN: Removed duplicated region for block: B:63:0x011c  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x0123  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x013e  */
    @Override // com.appsflyer.internal.AFf1oSDK
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    protected final com.appsflyer.internal.AFe1tSDK<java.lang.String> getMediationNetwork(java.lang.String r20) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 357
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.appsflyer.internal.AFf1eSDK.getMediationNetwork(java.lang.String):com.appsflyer.internal.AFe1tSDK");
    }

    @Override // com.appsflyer.internal.AFf1oSDK
    protected final AppsFlyerRequestListener areAllFieldsValid() {
        return this.component3.getMediationNetwork;
    }

    protected void getMediationNetwork(AFa1oSDK aFa1oSDK) {
        this.equals.getMediationNetwork(aFa1oSDK.getMonetizationNetwork());
    }

    protected void getRevenue(AFa1oSDK aFa1oSDK) {
        this.equals.getMediationNetwork(aFa1oSDK);
    }

    protected void AFAdRevenueData(AFa1oSDK aFa1oSDK) {
        this.equals.getMonetizationNetwork(aFa1oSDK);
    }

    protected void getMonetizationNetwork(AFa1oSDK aFa1oSDK) {
        this.equals.getMonetizationNetwork(aFa1oSDK.getMonetizationNetwork());
    }

    protected static Map<String, Object> component1(AFa1oSDK aFa1oSDK) {
        Map<String, Object> map = (Map) aFa1oSDK.getMonetizationNetwork().get("meta");
        if (map != null) {
            return map;
        }
        HashMap map2 = new HashMap();
        aFa1oSDK.getMonetizationNetwork().put("meta", map2);
        return map2;
    }

    protected void component2(AFa1oSDK aFa1oSDK) {
        this.equals.AFAdRevenueData(aFa1oSDK);
    }

    protected void getCurrencyIso4217Code(AFa1oSDK aFa1oSDK) {
        AFe1fSDK aFe1fSDK;
        try {
            try {
                getMonetizationNetwork(aFa1oSDK);
                getMediationNetwork(aFa1oSDK);
                AFAdRevenueData(aFa1oSDK);
                getRevenue(aFa1oSDK);
                component2(aFa1oSDK);
            } catch (Throwable th) {
                AFLogger.INSTANCE.e(AFh1vSDK.QUEUE, "Error while collecting payload params", th, true, true, false);
            }
            boolean z = true;
            if (aFa1oSDK.areAllFieldsValid()) {
                AFg1wSDK aFg1wSDK = this.component1;
                aFa1oSDK.getRevenue((Map<String, ?>) AFg1wSDK.getCurrencyIso4217Code(new Object[]{aFg1wSDK, aFa1oSDK.getMonetizationNetwork()}, 896699170, -896699168, System.identityHashCode(aFg1wSDK)));
                aFa1oSDK.getRevenue((Map<String, ?>) this.component1.getCurrencyIso4217Code(aFa1oSDK.getMonetizationNetwork()));
                if (this.hashCode.AFAdRevenueData("com.appsflyer.security.enable", false)) {
                    AFg1wSDK aFg1wSDK2 = this.component1;
                    AFg1wSDK.getCurrencyIso4217Code(aFa1oSDK);
                }
            }
            if (aFa1oSDK.component2()) {
                aFa1oSDK.getRevenue((Map<String, ?>) this.component1.getMediationNetwork());
            }
            Set<AFf1zSDK> set = this.getRevenue;
            if (!set.contains(AFf1zSDK.LAUNCH) && !set.contains(AFf1zSDK.CONVERSION)) {
                z = false;
            }
            if (component2() && z) {
                aFa1oSDK.getMediationNetwork(this.toString.getMediationNetwork("appsFlyerCount", 0));
            }
            if (aFa1oSDK.component3()) {
                Map<String, Object> mapComponent1 = component1(aFa1oSDK);
                AFe1iSDK aFe1iSDK = this.copydefault;
                String strAFAdRevenueData = aFe1iSDK.AFAdRevenueData();
                String mediationNetwork = aFe1iSDK.getMediationNetwork();
                if (AFe1iSDK.getCurrencyIso4217Code()) {
                    aFe1fSDK = AFe1fSDK.DEFAULT;
                } else {
                    aFe1fSDK = AFe1fSDK.API;
                }
                AFe1bSDK aFe1bSDK = new AFe1bSDK(strAFAdRevenueData, mediationNetwork, aFe1fSDK);
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("name", aFe1bSDK.getMonetizationNetwork);
                if (aFe1bSDK.AFAdRevenueData != AFe1fSDK.DEFAULT) {
                    jSONObject.put(FirebaseAnalytics.Param.METHOD, aFe1bSDK.AFAdRevenueData.getCurrencyIso4217Code);
                }
                String str = aFe1bSDK.getCurrencyIso4217Code;
                if (str != null && !StringsKt.isBlank(str)) {
                    jSONObject.put("prefix", aFe1bSDK.getCurrencyIso4217Code);
                }
                mapComponent1.put("host", jSONObject);
            }
            if (this.hashCode.AFAdRevenueData("AF_PREINSTALL_DISABLED", false)) {
                component1(aFa1oSDK).put("preinstall_disabled", Boolean.TRUE);
            }
            this.valueOf.AFAdRevenueData(aFa1oSDK.getMonetizationNetwork(), aFa1oSDK.getCurrencyIso4217Code());
        } catch (Throwable th2) {
            AFLogger.INSTANCE.e(AFh1vSDK.QUEUE, "Error while preparing to send event", th2, true, true, false);
        }
    }
}
