package com.appsflyer.internal;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.pm.PackageManager;
import android.content.pm.ProviderInfo;
import android.content.pm.ResolveInfo;
import android.graphics.Color;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.StrictMode;
import android.text.TextUtils;
import android.view.MotionEvent;
import com.android.billingclient.api.BillingClient;
import com.appsflyer.AFInAppEventParameterName;
import com.appsflyer.AFInAppEventType;
import com.appsflyer.AFLogger;
import com.appsflyer.AFPurchaseDetails;
import com.appsflyer.AFVersionDeclaration;
import com.appsflyer.AppsFlyerConsent;
import com.appsflyer.AppsFlyerConversionListener;
import com.appsflyer.AppsFlyerInAppPurchaseValidationCallback;
import com.appsflyer.AppsFlyerInAppPurchaseValidatorListener;
import com.appsflyer.AppsFlyerLib;
import com.appsflyer.AppsFlyerProperties;
import com.appsflyer.PurchaseHandler;
import com.appsflyer.attribution.AppsFlyerRequestListener;
import com.appsflyer.deeplink.DeepLinkListener;
import com.appsflyer.deeplink.DeepLinkResult;
import com.appsflyer.internal.AFd1eSDK;
import com.appsflyer.internal.AFd1wSDK;
import com.appsflyer.internal.AFe1aSDK.AnonymousClass2;
import com.appsflyer.internal.components.network.http.ResponseNetwork;
import com.appsflyer.internal.platform_extension.PluginInfo;
import com.facebook.internal.ServerProtocol;
import com.google.android.gms.common.GoogleApiAvailability;
import java.io.UnsupportedEncodingException;
import java.net.URI;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;
import java.util.TimeZone;
import java.util.concurrent.TimeUnit;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes.dex */
public final class AFb1rSDK extends AppsFlyerLib {
    private static int $10 = 0;
    private static int $11 = 1;
    public static final String AFAdRevenueData;
    private static char[] AFInAppEventParameterName = null;
    private static boolean AFInAppEventType = false;
    private static AFb1rSDK component3 = null;
    private static int e = 1;
    static final String getCurrencyIso4217Code;
    static AppsFlyerInAppPurchaseValidatorListener getMediationNetwork;
    public static final String getRevenue;
    private static int registerClient;
    private static boolean valueOf;
    private static int values;
    private AFg1xSDK AFKeystoreWrapper;
    Application component4;
    private Map<Long, String> copy;
    private boolean equals;
    private SharedPreferences hashCode;
    private final AFd1oSDK toString;
    public volatile AppsFlyerConversionListener getMonetizationNetwork = null;
    private long component1 = -1;
    long areAllFieldsValid = -1;
    private long copydefault = TimeUnit.SECONDS.toMillis(5);
    boolean component2 = false;

    public static /* synthetic */ Object getCurrencyIso4217Code(Object[] objArr, int i, int i2, int i3) throws UnsupportedEncodingException {
        int i4 = ~i;
        int i5 = (i * (-716)) + (i2 * 1435) + ((i2 | i4) * (-1434));
        int i6 = ~i3;
        int i7 = ~(i6 | i2);
        int i8 = ~(i | i2);
        int i9 = i4 | (~i2);
        int i10 = i5 + ((i7 | i8 | (~(i9 | i3))) * 717) + ((i8 | (~(i9 | i6)) | (~(i2 | i3))) * 717);
        switch (i10) {
            case 1:
                return AFAdRevenueData(objArr);
            case 2:
                return getMonetizationNetwork(objArr);
            case 3:
                return getMediationNetwork(objArr);
            case 4:
                AFb1rSDK aFb1rSDK = (AFb1rSDK) objArr[0];
                Context context = (Context) objArr[1];
                int i11 = 2 % 2;
                AFj1iSDK aFj1iSDK = new AFj1iSDK((Intent) objArr[2]);
                if (aFj1iSDK.AFAdRevenueData("appsflyer_preinstall") != null) {
                    AFAdRevenueData(aFj1iSDK.AFAdRevenueData("appsflyer_preinstall"));
                    int i12 = registerClient + 87;
                    e = i12 % 128;
                    if (i12 % 2 == 0) {
                        int i13 = 2 % 4;
                    }
                }
                AFLogger.afInfoLog("****** onReceive called *******");
                AppsFlyerProperties.getInstance();
                String strAFAdRevenueData = aFj1iSDK.AFAdRevenueData("referrer");
                AFLogger.afInfoLog("Play store referrer: ".concat(String.valueOf(strAFAdRevenueData)));
                if (strAFAdRevenueData == null) {
                    return null;
                }
                int i14 = e + 87;
                registerClient = i14 % 128;
                int i15 = i14 % 2;
                aFb1rSDK.getMonetizationNetwork(context).AFAdRevenueData("referrer", strAFAdRevenueData);
                AppsFlyerProperties appsFlyerProperties = AppsFlyerProperties.getInstance();
                appsFlyerProperties.set("AF_REFERRER", strAFAdRevenueData);
                appsFlyerProperties.getCurrencyIso4217Code = strAFAdRevenueData;
                if (!AppsFlyerProperties.getInstance().getMonetizationNetwork()) {
                    return null;
                }
                AFLogger.afInfoLog("onReceive: isLaunchCalled");
                aFb1rSDK.getCurrencyIso4217Code(context, AFh1qSDK.onReceive);
                aFb1rSDK.getMonetizationNetwork(strAFAdRevenueData);
                return null;
            case 5:
                return getCurrencyIso4217Code(objArr);
            case 6:
                return getRevenue(objArr);
            case 7:
                return component3(objArr);
            case 8:
                int i16 = 2 % 2;
                ((AFb1rSDK) objArr[0]).getMonetizationNetwork().e().getMediationNetwork = new AFc1cSDK((String[]) objArr[1]);
                int i17 = registerClient + 57;
                e = i17 % 128;
                int i18 = i17 % 2;
                return null;
            case 9:
                AFb1rSDK aFb1rSDK2 = (AFb1rSDK) objArr[0];
                boolean zBooleanValue = ((Boolean) objArr[1]).booleanValue();
                int i19 = 2 % 2;
                int i20 = e + 109;
                registerClient = i20 % 128;
                if (i20 % 2 != 0) {
                    AFb1cSDK aFb1cSDKCopydefault = aFb1rSDK2.getMonetizationNetwork().copydefault();
                    String[] strArr = new String[1];
                    strArr[1] = String.valueOf(zBooleanValue);
                    aFb1cSDKCopydefault.getMediationNetwork("setCollectAndroidID", strArr);
                } else {
                    aFb1rSDK2.getMonetizationNetwork().copydefault().getMediationNetwork("setCollectAndroidID", String.valueOf(zBooleanValue));
                }
                getMediationNetwork(AppsFlyerProperties.COLLECT_ANDROID_ID, Boolean.toString(zBooleanValue));
                getMediationNetwork(AppsFlyerProperties.COLLECT_ANDROID_ID_FORCE_BY_USER, Boolean.toString(zBooleanValue));
                int i21 = e + 75;
                registerClient = i21 % 128;
                int i22 = i21 % 2;
                return null;
            case 10:
                AFb1rSDK aFb1rSDK3 = (AFb1rSDK) objArr[0];
                boolean zBooleanValue2 = ((Boolean) objArr[1]).booleanValue();
                int i23 = 2 % 2;
                AFLogger.afDebugLog("setDisableAdvertisingIdentifiers: ".concat(String.valueOf(zBooleanValue2)));
                if (zBooleanValue2) {
                    int i24 = registerClient + 91;
                    e = i24 % 128;
                    int i25 = i24 % 2;
                } else {
                    int i26 = e + 87;
                    int i27 = i26 % 128;
                    registerClient = i27;
                    z = i26 % 2 == 0;
                    int i28 = i27 + 43;
                    e = i28 % 128;
                    int i29 = i28 % 2;
                }
                AFb1vSDK.getCurrencyIso4217Code = Boolean.valueOf(z);
                AFd1kSDK monetizationNetwork = aFb1rSDK3.getMonetizationNetwork();
                monetizationNetwork.e().areAllFieldsValid = zBooleanValue2;
                if (zBooleanValue2) {
                    monetizationNetwork.e().component4 = null;
                    return null;
                }
                AFe1aSDK aFe1aSDKCopy = monetizationNetwork.copy();
                aFe1aSDKCopy.AFAdRevenueData.execute(aFe1aSDKCopy.new AnonymousClass2(new AFf1pSDK(aFb1rSDK3.getMonetizationNetwork())));
                return null;
            case 11:
                SimpleDateFormat simpleDateFormat = (SimpleDateFormat) objArr[0];
                long jLongValue = ((Number) objArr[1]).longValue();
                int i30 = 2 % 2;
                simpleDateFormat.setTimeZone(TimeZone.getTimeZone("UTC"));
                String str = simpleDateFormat.format(new Date(jLongValue));
                int i31 = registerClient + 11;
                e = i31 % 128;
                int i32 = i31 % 2;
                return str;
            case 12:
                return component4(objArr);
            case 13:
                return component2(objArr);
            case 14:
                return areAllFieldsValid(objArr);
            case 15:
                return component1(objArr);
            case 16:
                return equals(objArr);
            case 17:
                return toString(objArr);
            case 18:
                return copy(objArr);
            case 19:
                return hashCode(objArr);
            case 20:
                return copydefault(objArr);
            case 21:
                return values(objArr);
            case 22:
                AFb1rSDK aFb1rSDK4 = (AFb1rSDK) objArr[0];
                AFa1oSDK aFa1oSDK = (AFa1oSDK) objArr[1];
                int i33 = 2 % 2;
                int i34 = registerClient + 31;
                e = i34 % 128;
                int i35 = i34 % 2;
                z = aFa1oSDK.areAllFieldsValid == null;
                if (!(!aFb1rSDK4.AFAdRevenueData())) {
                    AFLogger.afInfoLog("CustomerUserId not set, reporting is disabled", true);
                    return null;
                }
                if (z) {
                    int i36 = e + 73;
                    registerClient = i36 % 128;
                    if (i36 % 2 == 0 ? !AppsFlyerProperties.getInstance().getBoolean(AppsFlyerProperties.LAUNCH_PROTECT_ENABLED, true) : !AppsFlyerProperties.getInstance().getBoolean(AppsFlyerProperties.LAUNCH_PROTECT_ENABLED, true)) {
                        AFLogger.afInfoLog("Allowing multiple launches within a 5 second time window.");
                    } else if (aFb1rSDK4.component3()) {
                        AppsFlyerRequestListener appsFlyerRequestListener = aFa1oSDK.getMediationNetwork;
                        if (appsFlyerRequestListener == null) {
                            return null;
                        }
                        appsFlyerRequestListener.onError(10, "Event timeout. Check 'minTimeBetweenSessions' param");
                        return null;
                    }
                    aFb1rSDK4.component1 = System.currentTimeMillis();
                }
                AFj1cSDK.getMonetizationNetwork(aFb1rSDK4.getMonetizationNetwork().AFAdRevenueData(), aFb1rSDK4.new AFa1tSDK(aFa1oSDK), 0L, TimeUnit.MILLISECONDS);
                return null;
            case 23:
                int i37 = 2 % 2;
                ((AFb1rSDK) objArr[0]).getRevenue(new AFh1lSDK());
                int i38 = e + 17;
                registerClient = i38 % 128;
                int i39 = i38 % 2;
                return null;
            default:
                String str2 = (String) objArr[0];
                int i40 = 2 % 2;
                int i41 = e + 35;
                registerClient = i41 % 128;
                int i42 = i41 % 2;
                boolean z = AppsFlyerProperties.getInstance().getBoolean(str2, false);
                int i43 = registerClient + 109;
                e = i43 % 128;
                int i44 = i43 % 2;
                return Boolean.valueOf(z);
        }
    }

    static {
        areAllFieldsValid();
        getCurrencyIso4217Code = "331";
        AFAdRevenueData = "6.15";
        StringBuilder sb = new StringBuilder();
        sb.append("6.15");
        sb.append("/androidevent?buildnumber=6.15.2&app_id=");
        getRevenue = sb.toString();
        getMediationNetwork = null;
        component3 = new AFb1rSDK();
        int i = registerClient + 113;
        e = i % 128;
        if (i % 2 == 0) {
            int i2 = 41 / 0;
        }
    }

    public final AFd1kSDK getMonetizationNetwork() {
        int i = 2 % 2;
        int i2 = e;
        int i3 = i2 + 5;
        registerClient = i3 % 128;
        int i4 = i3 % 2;
        AFd1oSDK aFd1oSDK = this.toString;
        int i5 = i2 + 17;
        registerClient = i5 % 128;
        int i6 = i5 % 2;
        return aFd1oSDK;
    }

    private static /* synthetic */ Object toString(Object[] objArr) {
        AFb1rSDK aFb1rSDK = (AFb1rSDK) objArr[0];
        Context context = (Context) objArr[1];
        int i = 2 % 2;
        int i2 = registerClient + 51;
        e = i2 % 128;
        Object obj = null;
        if (i2 % 2 != 0) {
            AFd1oSDK aFd1oSDK = aFb1rSDK.toString;
            if (context != null) {
                AFd1nSDK aFd1nSDK = aFd1oSDK.getCurrencyIso4217Code;
                if (context != null) {
                    aFd1nSDK.AFAdRevenueData = context.getApplicationContext();
                    int i3 = registerClient + 33;
                    e = i3 % 128;
                    int i4 = i3 % 2;
                }
            }
            return null;
        }
        AFd1oSDK aFd1oSDK2 = aFb1rSDK.toString;
        obj.hashCode();
        throw null;
    }

    private static void a(String str, String str2, int[] iArr, int i, Object[] objArr) throws UnsupportedEncodingException {
        int i2 = 2 % 2;
        int i3 = $11 + 61;
        $10 = i3 % 128;
        int i4 = i3 % 2;
        byte[] bytes = str2;
        if (str2 != null) {
            bytes = str2.getBytes("ISO-8859-1");
        }
        byte[] bArr = bytes;
        char[] charArray = str;
        if (str != null) {
            int i5 = $10 + 109;
            $11 = i5 % 128;
            int i6 = i5 % 2;
            charArray = str.toCharArray();
        }
        char[] cArr = charArray;
        AFk1nSDK aFk1nSDK = new AFk1nSDK();
        char[] cArr2 = AFInAppEventParameterName;
        if (cArr2 != null) {
            int length = cArr2.length;
            char[] cArr3 = new char[length];
            int i7 = $11 + 47;
            $10 = i7 % 128;
            int i8 = i7 % 2;
            for (int i9 = 0; i9 < length; i9++) {
                int i10 = $10 + 29;
                $11 = i10 % 128;
                int i11 = i10 % 2;
                cArr3[i9] = (char) (cArr2[i9] ^ 358767465314578885L);
            }
            cArr2 = cArr3;
        }
        int i12 = (int) (358767465314578885L ^ values);
        if (AFInAppEventType) {
            int i13 = $11 + 71;
            $10 = i13 % 128;
            int i14 = i13 % 2;
            aFk1nSDK.AFAdRevenueData = bArr.length;
            char[] cArr4 = new char[aFk1nSDK.AFAdRevenueData];
            aFk1nSDK.getRevenue = 0;
            while (aFk1nSDK.getRevenue < aFk1nSDK.AFAdRevenueData) {
                cArr4[aFk1nSDK.getRevenue] = (char) (cArr2[bArr[(aFk1nSDK.AFAdRevenueData - 1) - aFk1nSDK.getRevenue] + i] - i12);
                aFk1nSDK.getRevenue++;
            }
            objArr[0] = new String(cArr4);
            return;
        }
        if (!valueOf) {
            aFk1nSDK.AFAdRevenueData = iArr.length;
            char[] cArr5 = new char[aFk1nSDK.AFAdRevenueData];
            aFk1nSDK.getRevenue = 0;
            while (aFk1nSDK.getRevenue < aFk1nSDK.AFAdRevenueData) {
                cArr5[aFk1nSDK.getRevenue] = (char) (cArr2[iArr[(aFk1nSDK.AFAdRevenueData - 1) - aFk1nSDK.getRevenue] - i] - i12);
                aFk1nSDK.getRevenue++;
            }
            objArr[0] = new String(cArr5);
            return;
        }
        int i15 = $11 + 13;
        $10 = i15 % 128;
        int i16 = i15 % 2;
        aFk1nSDK.AFAdRevenueData = cArr.length;
        char[] cArr6 = new char[aFk1nSDK.AFAdRevenueData];
        aFk1nSDK.getRevenue = 0;
        while (aFk1nSDK.getRevenue < aFk1nSDK.AFAdRevenueData) {
            cArr6[aFk1nSDK.getRevenue] = (char) (cArr2[cArr[(aFk1nSDK.AFAdRevenueData - 1) - aFk1nSDK.getRevenue] - i] - i12);
            aFk1nSDK.getRevenue++;
        }
        objArr[0] = new String(cArr6);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void getCurrencyIso4217Code(AFf1bSDK aFf1bSDK) {
        int i = 2 % 2;
        int i2 = e + 43;
        registerClient = i2 % 128;
        int i3 = i2 % 2;
        AFd1kSDK monetizationNetwork = getMonetizationNetwork();
        if (aFf1bSDK == AFf1bSDK.SUCCESS) {
            monetizationNetwork.afErrorLog().getCurrencyIso4217Code();
        }
        if (monetizationNetwork.copydefault().getCurrencyIso4217Code()) {
            monetizationNetwork.i().getMediationNetwork();
            return;
        }
        int i4 = registerClient + 7;
        e = i4 % 128;
        if (i4 % 2 != 0) {
            monetizationNetwork.i().getCurrencyIso4217Code();
        } else {
            monetizationNetwork.i().getCurrencyIso4217Code();
            int i5 = 15 / 0;
        }
    }

    final synchronized AFg1xSDK getMediationNetwork() {
        AFg1xSDK aFg1xSDK;
        int i = 2 % 2;
        if (this.AFKeystoreWrapper == null) {
            int i2 = e + 37;
            registerClient = i2 % 128;
            int i3 = i2 % 2;
            this.AFKeystoreWrapper = new AFg1xSDK() { // from class: com.appsflyer.internal.AFb1rSDK$$ExternalSyntheticLambda1
                @Override // com.appsflyer.internal.AFg1xSDK
                public final void onRemoteConfigUpdateFinished(AFf1bSDK aFf1bSDK) {
                    this.f$0.getCurrencyIso4217Code(aFf1bSDK);
                }
            };
            int i4 = 2 % 2;
        }
        aFg1xSDK = this.AFKeystoreWrapper;
        int i5 = registerClient + 119;
        e = i5 % 128;
        int i6 = i5 % 2;
        return aFg1xSDK;
    }

    public AFb1rSDK() {
        AFVersionDeclaration.init();
        this.toString = new AFd1oSDK();
        getMonetizationNetwork().i().getMediationNetwork();
        getMonetizationNetwork().i().AFAdRevenueData();
        AFe1aSDK aFe1aSDKCopy = getMonetizationNetwork().copy();
        aFe1aSDKCopy.getRevenue.add(new AFa1vSDK());
    }

    public static AFb1rSDK getRevenue() {
        int i = 2 % 2;
        int i2 = e + 11;
        registerClient = i2 % 128;
        if (i2 % 2 == 0) {
            return component3;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    @Override // com.appsflyer.AppsFlyerLib
    @Deprecated
    public final void performOnAppAttribution(Context context, URI uri) throws UnsupportedEncodingException {
        int i = 2 % 2;
        int i2 = e + 101;
        int i3 = i2 % 128;
        registerClient = i3;
        Object obj = null;
        if (i2 % 2 != 0) {
            obj.hashCode();
            throw null;
        }
        if (uri != null) {
            int i4 = i3 + 75;
            e = i4 % 128;
            if (i4 % 2 != 0) {
                if (!uri.toString().isEmpty()) {
                    if (context == null) {
                        AFc1kSDK aFc1kSDKD = getMonetizationNetwork().d();
                        StringBuilder sb = new StringBuilder("Context is \"");
                        sb.append(context);
                        sb.append("\"");
                        aFc1kSDKD.getMonetizationNetwork(sb.toString(), DeepLinkResult.Error.NETWORK);
                        return;
                    }
                    getCurrencyIso4217Code(new Object[]{this, context}, -608775197, 608775214, System.identityHashCode(this));
                    getMonetizationNetwork().d().o_(AFc1oSDK.AFAdRevenueData(getMonetizationNetwork().afInfoLog()), Uri.parse(uri.toString()));
                    return;
                }
            } else {
                uri.toString().isEmpty();
                obj.hashCode();
                throw null;
            }
        }
        AFc1kSDK aFc1kSDKD2 = getMonetizationNetwork().d();
        StringBuilder sb2 = new StringBuilder("Link is \"");
        sb2.append(uri);
        sb2.append("\"");
        aFc1kSDKD2.getMonetizationNetwork(sb2.toString(), DeepLinkResult.Error.NETWORK);
    }

    @Override // com.appsflyer.AppsFlyerLib
    @Deprecated
    public final void setSharingFilter(String... strArr) {
        int i = 2 % 2;
        int i2 = registerClient + 91;
        e = i2 % 128;
        if (i2 % 2 != 0) {
            setSharingFilterForPartners(strArr);
        } else {
            setSharingFilterForPartners(strArr);
            throw null;
        }
    }

    @Override // com.appsflyer.AppsFlyerLib
    @Deprecated
    public final void setSharingFilterForAllPartners() {
        int i = 2 % 2;
        int i2 = e + 81;
        registerClient = i2 % 128;
        if (i2 % 2 != 0) {
            setSharingFilterForPartners("all");
        } else {
            setSharingFilterForPartners("all");
        }
        int i3 = e + 35;
        registerClient = i3 % 128;
        if (i3 % 2 != 0) {
            int i4 = 74 / 0;
        }
    }

    @Override // com.appsflyer.AppsFlyerLib
    public final void sendPurchaseData(Context context, Map<String, Object> map, PurchaseHandler.PurchaseValidationCallback purchaseValidationCallback) throws UnsupportedEncodingException {
        int i = 2 % 2;
        int i2 = registerClient + 77;
        e = i2 % 128;
        int i3 = i2 % 2;
        getCurrencyIso4217Code(new Object[]{this, context}, -608775197, 608775214, System.identityHashCode(this));
        PurchaseHandler purchaseHandlerAreAllFieldsValid = getMonetizationNetwork().areAllFieldsValid();
        if (purchaseHandlerAreAllFieldsValid.getCurrencyIso4217Code(map, purchaseValidationCallback, BillingClient.FeatureType.SUBSCRIPTIONS)) {
            AFf1rSDK aFf1rSDK = new AFf1rSDK(map, purchaseValidationCallback, purchaseHandlerAreAllFieldsValid.getRevenue);
            AFe1aSDK aFe1aSDK = purchaseHandlerAreAllFieldsValid.getMediationNetwork;
            aFe1aSDK.AFAdRevenueData.execute(aFe1aSDK.new AnonymousClass2(aFf1rSDK));
        }
        int i4 = registerClient + 97;
        e = i4 % 128;
        int i5 = i4 % 2;
    }

    @Override // com.appsflyer.AppsFlyerLib
    public final void sendInAppPurchaseData(Context context, Map<String, Object> map, PurchaseHandler.PurchaseValidationCallback purchaseValidationCallback) throws UnsupportedEncodingException {
        int i = 2 % 2;
        int i2 = e + 33;
        registerClient = i2 % 128;
        int i3 = i2 % 2;
        getCurrencyIso4217Code(new Object[]{this, context}, -608775197, 608775214, System.identityHashCode(this));
        PurchaseHandler purchaseHandlerAreAllFieldsValid = getMonetizationNetwork().areAllFieldsValid();
        if (purchaseHandlerAreAllFieldsValid.getCurrencyIso4217Code(map, purchaseValidationCallback, "purchases")) {
            AFf1nSDK aFf1nSDK = new AFf1nSDK(map, purchaseValidationCallback, purchaseHandlerAreAllFieldsValid.getRevenue);
            AFe1aSDK aFe1aSDK = purchaseHandlerAreAllFieldsValid.getMediationNetwork;
            aFe1aSDK.AFAdRevenueData.execute(aFe1aSDK.new AnonymousClass2(aFf1nSDK));
        }
        int i4 = registerClient + 81;
        e = i4 % 128;
        if (i4 % 2 == 0) {
            throw null;
        }
    }

    private static /* synthetic */ Object AFAdRevenueData(Object[] objArr) {
        AFb1rSDK aFb1rSDK = (AFb1rSDK) objArr[0];
        String str = (String) objArr[1];
        Map<String, String> map = (Map) objArr[2];
        int i = 2 % 2;
        int i2 = e + 119;
        registerClient = i2 % 128;
        if (i2 % 2 != 0) {
            AFc1kSDK aFc1kSDKD = aFb1rSDK.getMonetizationNetwork().d();
            aFc1kSDKD.getMediationNetwork = str;
            aFc1kSDKD.getCurrencyIso4217Code = map;
            int i3 = 1 / 0;
            return null;
        }
        AFc1kSDK aFc1kSDKD2 = aFb1rSDK.getMonetizationNetwork().d();
        aFc1kSDKD2.getMediationNetwork = str;
        aFc1kSDKD2.getCurrencyIso4217Code = map;
        return null;
    }

    @Override // com.appsflyer.AppsFlyerLib
    public final void subscribeForDeepLink(DeepLinkListener deepLinkListener) {
        int i = 2 % 2;
        int i2 = registerClient + 87;
        e = i2 % 128;
        int i3 = i2 % 2;
        subscribeForDeepLink(deepLinkListener, TimeUnit.SECONDS.toMillis(3L));
        int i4 = registerClient + 45;
        e = i4 % 128;
        if (i4 % 2 == 0) {
            throw null;
        }
    }

    private static /* synthetic */ Object values(Object[] objArr) {
        AFb1rSDK aFb1rSDK = (AFb1rSDK) objArr[0];
        DeepLinkListener deepLinkListener = (DeepLinkListener) objArr[1];
        long jLongValue = ((Number) objArr[2]).longValue();
        int i = 2 % 2;
        int i2 = registerClient + 101;
        e = i2 % 128;
        int i3 = i2 % 2;
        aFb1rSDK.getMonetizationNetwork().d().getMonetizationNetwork = deepLinkListener;
        aFb1rSDK.getMonetizationNetwork().d().component3 = jLongValue;
        int i4 = registerClient + 111;
        e = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 17 / 0;
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void i_(Context context, Intent intent) throws UnsupportedEncodingException {
        Uri data;
        int i = 2 % 2;
        int i2 = registerClient + 13;
        e = i2 % 128;
        int i3 = i2 % 2;
        boolean z = false;
        getCurrencyIso4217Code(new Object[]{this, context}, -608775197, 608775214, System.identityHashCode(this));
        AFc1kSDK aFc1kSDKD = getMonetizationNetwork().d();
        AFd1rSDK revenue = getMonetizationNetwork().getRevenue();
        Object obj = null;
        if (intent == null || !"android.intent.action.VIEW".equals(intent.getAction())) {
            data = null;
        } else {
            int i4 = registerClient + 11;
            e = i4 % 128;
            if (i4 % 2 == 0) {
                intent.getData();
                throw null;
            }
            data = intent.getData();
        }
        if (data != null && !data.toString().isEmpty()) {
            int i5 = registerClient + 109;
            e = i5 % 128;
            int i6 = i5 % 2;
            z = true;
        }
        if (revenue.getMediationNetwork("ddl_sent") && !z) {
            aFc1kSDKD.getMonetizationNetwork("No direct deep link", null);
            return;
        }
        aFc1kSDKD.n_(AFc1oSDK.AFAdRevenueData(aFc1kSDKD.areAllFieldsValid.afInfoLog()), intent, context);
        int i7 = e + 31;
        registerClient = i7 % 128;
        if (i7 % 2 == 0) {
            return;
        }
        obj.hashCode();
        throw null;
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x0027, code lost:
    
        if (r6 != null) goto L13;
     */
    /* JADX WARN: Code restructure failed: missing block: B:11:0x0029, code lost:
    
        getMonetizationNetwork().d().getMonetizationNetwork("performOnDeepLinking was called with null context", com.appsflyer.deeplink.DeepLinkResult.Error.DEVELOPER_ERROR);
        r5 = com.appsflyer.internal.AFb1rSDK.e + 7;
        com.appsflyer.internal.AFb1rSDK.registerClient = r5 % 128;
        r5 = r5 % 2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:12:0x0041, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x0042, code lost:
    
        r6 = r6.getApplicationContext();
        getCurrencyIso4217Code(new java.lang.Object[]{r4, r6}, -608775197, 608775214, java.lang.System.identityHashCode(r4));
        getMonetizationNetwork().getMonetizationNetwork().execute(new com.appsflyer.internal.AFb1rSDK$$ExternalSyntheticLambda0(r4, r6, r5));
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x006a, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:5:0x0012, code lost:
    
        if (r5 == null) goto L8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:7:0x0015, code lost:
    
        if (r5 == null) goto L8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:8:0x0017, code lost:
    
        getMonetizationNetwork().d().getMonetizationNetwork("performOnDeepLinking was called with null intent", com.appsflyer.deeplink.DeepLinkResult.Error.DEVELOPER_ERROR);
     */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x0026, code lost:
    
        return;
     */
    @Override // com.appsflyer.AppsFlyerLib
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void performOnDeepLinking(final android.content.Intent r5, android.content.Context r6) throws java.io.UnsupportedEncodingException {
        /*
            r4 = this;
            r0 = 2
            int r1 = r0 % r0
            int r1 = com.appsflyer.internal.AFb1rSDK.e
            int r1 = r1 + 71
            int r2 = r1 % 128
            com.appsflyer.internal.AFb1rSDK.registerClient = r2
            int r1 = r1 % r0
            r2 = 0
            if (r1 == 0) goto L15
            r1 = 33
            int r1 = r1 / r2
            if (r5 != 0) goto L27
            goto L17
        L15:
            if (r5 != 0) goto L27
        L17:
            com.appsflyer.internal.AFd1kSDK r5 = r4.getMonetizationNetwork()
            com.appsflyer.internal.AFc1kSDK r5 = r5.d()
            java.lang.String r6 = "performOnDeepLinking was called with null intent"
            com.appsflyer.deeplink.DeepLinkResult$Error r0 = com.appsflyer.deeplink.DeepLinkResult.Error.DEVELOPER_ERROR
            r5.getMonetizationNetwork(r6, r0)
            return
        L27:
            if (r6 != 0) goto L42
            com.appsflyer.internal.AFd1kSDK r5 = r4.getMonetizationNetwork()
            com.appsflyer.internal.AFc1kSDK r5 = r5.d()
            java.lang.String r6 = "performOnDeepLinking was called with null context"
            com.appsflyer.deeplink.DeepLinkResult$Error r1 = com.appsflyer.deeplink.DeepLinkResult.Error.DEVELOPER_ERROR
            r5.getMonetizationNetwork(r6, r1)
            int r5 = com.appsflyer.internal.AFb1rSDK.e
            int r5 = r5 + 7
            int r6 = r5 % 128
            com.appsflyer.internal.AFb1rSDK.registerClient = r6
            int r5 = r5 % r0
            return
        L42:
            android.content.Context r6 = r6.getApplicationContext()
            java.lang.Object[] r0 = new java.lang.Object[r0]
            r0[r2] = r4
            r1 = 1
            r0[r1] = r6
            int r1 = java.lang.System.identityHashCode(r4)
            r2 = -608775197(0xffffffffdbb6d3e3, float:-1.02922835E17)
            r3 = 608775214(0x24492c2e, float:4.362235E-17)
            getCurrencyIso4217Code(r0, r2, r3, r1)
            com.appsflyer.internal.AFd1kSDK r0 = r4.getMonetizationNetwork()
            java.util.concurrent.ExecutorService r0 = r0.getMonetizationNetwork()
            com.appsflyer.internal.AFb1rSDK$$ExternalSyntheticLambda0 r1 = new com.appsflyer.internal.AFb1rSDK$$ExternalSyntheticLambda0
            r1.<init>()
            r0.execute(r1)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.appsflyer.internal.AFb1rSDK.performOnDeepLinking(android.content.Intent, android.content.Context):void");
    }

    @Override // com.appsflyer.AppsFlyerLib
    public final void addPushNotificationDeepLinkPath(String... strArr) {
        int i = 2 % 2;
        int i2 = e + 35;
        registerClient = i2 % 128;
        int i3 = i2 % 2;
        List<String> listAsList = Arrays.asList(strArr);
        List<List<String>> list = getMonetizationNetwork().d().AFAdRevenueData;
        if (list.contains(listAsList)) {
            return;
        }
        int i4 = registerClient + 77;
        e = i4 % 128;
        int i5 = i4 % 2;
        list.add(listAsList);
        int i6 = registerClient + 121;
        e = i6 % 128;
        if (i6 % 2 == 0) {
            int i7 = 4 % 3;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x0045, code lost:
    
        if (r7.isEmpty() != false) goto L25;
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x004c, code lost:
    
        if (r7.isEmpty() != false) goto L25;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x004f, code lost:
    
        r0 = new java.lang.StringBuilder("Setting partner data for ");
        r0.append(r2);
        r0.append(": ");
        r0.append(r7);
        com.appsflyer.AFLogger.afDebugLog(r0.toString());
        r0 = new org.json.JSONObject(r7).toString().length();
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x0077, code lost:
    
        if (r0 <= 1000) goto L23;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x0079, code lost:
    
        com.appsflyer.AFLogger.afWarnLog("Partner data 1000 characters limit exceeded");
        r7 = new java.util.HashMap();
        r7.put("error", "limit exceeded: ".concat(java.lang.String.valueOf(r0)));
        r1.getRevenue.put(r2, r7);
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x0097, code lost:
    
        return null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0098, code lost:
    
        r1.getCurrencyIso4217Code.put(r2, r7);
        r1.getRevenue.remove(r2);
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x00a2, code lost:
    
        return null;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private static /* synthetic */ java.lang.Object copy(java.lang.Object[] r7) {
        /*
            r0 = 0
            r1 = r7[r0]
            com.appsflyer.internal.AFb1rSDK r1 = (com.appsflyer.internal.AFb1rSDK) r1
            r2 = 1
            r2 = r7[r2]
            java.lang.String r2 = (java.lang.String) r2
            r3 = 2
            r7 = r7[r3]
            java.util.Map r7 = (java.util.Map) r7
            int r4 = r3 % r3
            com.appsflyer.internal.AFd1kSDK r1 = r1.getMonetizationNetwork()
            com.appsflyer.internal.AFd1tSDK r1 = r1.e()
            com.appsflyer.internal.AFc1aSDK r4 = r1.getMonetizationNetwork
            if (r4 != 0) goto L24
            com.appsflyer.internal.AFc1aSDK r4 = new com.appsflyer.internal.AFc1aSDK
            r4.<init>()
            r1.getMonetizationNetwork = r4
        L24:
            com.appsflyer.internal.AFc1aSDK r1 = r1.getMonetizationNetwork
            r4 = 0
            if (r2 == 0) goto Lc5
            boolean r5 = r2.isEmpty()
            if (r5 == 0) goto L31
            goto Lc5
        L31:
            if (r7 == 0) goto La3
            int r5 = com.appsflyer.internal.AFb1rSDK.e
            int r5 = r5 + 31
            int r6 = r5 % 128
            com.appsflyer.internal.AFb1rSDK.registerClient = r6
            int r5 = r5 % r3
            if (r5 == 0) goto L48
            boolean r5 = r7.isEmpty()
            r6 = 51
            int r6 = r6 / r0
            if (r5 == 0) goto L4f
            goto La3
        L48:
            boolean r0 = r7.isEmpty()
            if (r0 == 0) goto L4f
            goto La3
        L4f:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r3 = "Setting partner data for "
            r0.<init>(r3)
            r0.append(r2)
            java.lang.String r3 = ": "
            r0.append(r3)
            r0.append(r7)
            java.lang.String r0 = r0.toString()
            com.appsflyer.AFLogger.afDebugLog(r0)
            org.json.JSONObject r0 = new org.json.JSONObject
            r0.<init>(r7)
            java.lang.String r0 = r0.toString()
            int r0 = r0.length()
            r3 = 1000(0x3e8, float:1.401E-42)
            if (r0 <= r3) goto L98
            java.lang.String r7 = "Partner data 1000 characters limit exceeded"
            com.appsflyer.AFLogger.afWarnLog(r7)
            java.util.HashMap r7 = new java.util.HashMap
            r7.<init>()
            java.lang.String r3 = "limit exceeded: "
            java.lang.String r0 = java.lang.String.valueOf(r0)
            java.lang.String r0 = r3.concat(r0)
            java.lang.String r3 = "error"
            r7.put(r3, r0)
            java.util.Map<java.lang.String, java.lang.Object> r0 = r1.getRevenue
            r0.put(r2, r7)
            return r4
        L98:
            java.util.Map<java.lang.String, java.lang.Object> r0 = r1.getCurrencyIso4217Code
            r0.put(r2, r7)
            java.util.Map<java.lang.String, java.lang.Object> r7 = r1.getRevenue
            r7.remove(r2)
            return r4
        La3:
            java.util.Map<java.lang.String, java.lang.Object> r7 = r1.getCurrencyIso4217Code
            java.lang.Object r7 = r7.remove(r2)
            if (r7 != 0) goto Lb7
            int r7 = com.appsflyer.internal.AFb1rSDK.e
            int r7 = r7 + 125
            int r0 = r7 % 128
            com.appsflyer.internal.AFb1rSDK.registerClient = r0
            int r7 = r7 % r3
            java.lang.String r7 = "Partner data is missing or `null`"
            goto Lc1
        Lb7:
            java.lang.String r7 = "Cleared partner data for "
            java.lang.String r0 = java.lang.String.valueOf(r2)
            java.lang.String r7 = r7.concat(r0)
        Lc1:
            com.appsflyer.AFLogger.afWarnLog(r7)
            return r4
        Lc5:
            java.lang.String r7 = "Partner ID is missing or `null`"
            com.appsflyer.AFLogger.afWarnLog(r7)
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.appsflyer.internal.AFb1rSDK.copy(java.lang.Object[]):java.lang.Object");
    }

    @Override // com.appsflyer.AppsFlyerLib
    public final void setDisableNetworkData(boolean z) {
        int i = 2 % 2;
        int i2 = e + 87;
        registerClient = i2 % 128;
        int i3 = i2 % 2;
        AFLogger.afDebugLog("setDisableNetworkData: ".concat(String.valueOf(z)));
        AFAdRevenueData(AppsFlyerProperties.DISABLE_NETWORK_DATA, z);
        int i4 = registerClient + 71;
        e = i4 % 128;
        int i5 = i4 % 2;
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x00b7  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private static void getMonetizationNetwork(org.json.JSONObject r15) {
        /*
            Method dump skipped, instructions count: 244
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.appsflyer.internal.AFb1rSDK.getMonetizationNetwork(org.json.JSONObject):void");
    }

    public final void getCurrencyIso4217Code(Context context, String str) {
        JSONArray jSONArray;
        JSONArray jSONArray2;
        JSONObject jSONObject;
        int i = 2 % 2;
        int i2 = e + 29;
        registerClient = i2 % 128;
        int i3 = i2 % 2;
        AFLogger.afDebugLog("received a new (extra) referrer: ".concat(String.valueOf(str)));
        try {
            long jCurrentTimeMillis = System.currentTimeMillis();
            String monetizationNetwork = getMonetizationNetwork(context).getMonetizationNetwork("extraReferrers", (String) null);
            if (monetizationNetwork == null) {
                jSONObject = new JSONObject();
                jSONArray2 = new JSONArray();
                int i4 = registerClient + 55;
                e = i4 % 128;
                int i5 = i4 % 2;
            } else {
                JSONObject jSONObject2 = new JSONObject(monetizationNetwork);
                if (jSONObject2.has(str)) {
                    jSONArray = new JSONArray((String) jSONObject2.get(str));
                } else {
                    jSONArray = new JSONArray();
                }
                jSONArray2 = jSONArray;
                jSONObject = jSONObject2;
            }
            if (jSONArray2.length() < 5) {
                int i6 = e + 29;
                registerClient = i6 % 128;
                int i7 = i6 % 2;
                jSONArray2.put(jCurrentTimeMillis);
            }
            if (jSONObject.length() >= 4) {
                getMonetizationNetwork(jSONObject);
            }
            jSONObject.put(str, jSONArray2.toString());
            getMonetizationNetwork(context).AFAdRevenueData("extraReferrers", jSONObject.toString());
        } catch (JSONException e2) {
            AFLogger.afErrorLogForExcManagerOnly("error at addReferrer", e2);
        } catch (Throwable th) {
            StringBuilder sb = new StringBuilder("Couldn't save referrer - ");
            sb.append(str);
            sb.append(": ");
            AFLogger.afErrorLog(sb.toString(), th);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void getRevenue(AFd1kSDK aFd1kSDK) {
        int i = 2 % 2;
        int i2 = e + 79;
        registerClient = i2 % 128;
        int i3 = i2 % 2;
        aFd1kSDK.valueOf().getCurrencyIso4217Code();
        if (i3 != 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        int i4 = registerClient + 91;
        e = i4 % 128;
        int i5 = i4 % 2;
    }

    private static /* synthetic */ Object component2(Object[] objArr) throws UnsupportedEncodingException {
        AFb1rSDK aFb1rSDK = (AFb1rSDK) objArr[0];
        boolean zBooleanValue = ((Boolean) objArr[1]).booleanValue();
        int i = 2 % 2;
        getCurrencyIso4217Code(new Object[]{aFb1rSDK, (Context) objArr[2]}, -608775197, 608775214, System.identityHashCode(aFb1rSDK));
        final AFd1kSDK monetizationNetwork = aFb1rSDK.getMonetizationNetwork();
        monetizationNetwork.AFKeystoreWrapper().getCurrencyIso4217Code(zBooleanValue);
        monetizationNetwork.getMonetizationNetwork().submit(new Runnable() { // from class: com.appsflyer.internal.AFb1rSDK$$ExternalSyntheticLambda4
            @Override // java.lang.Runnable
            public final void run() {
                AFb1rSDK.getRevenue(monetizationNetwork);
            }
        });
        if (zBooleanValue) {
            int i2 = e + 21;
            registerClient = i2 % 128;
            int i3 = i2 % 2;
            monetizationNetwork.getRevenue().getRevenue("is_stop_tracking_used", true);
        }
        int i4 = registerClient + 15;
        e = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 18 / 0;
        }
        return null;
    }

    private static /* synthetic */ Object getRevenue(Object[] objArr) {
        AFb1rSDK aFb1rSDK = (AFb1rSDK) objArr[0];
        int i = 2 % 2;
        int i2 = e + 77;
        registerClient = i2 % 128;
        if (i2 % 2 != 0) {
            aFb1rSDK.getMonetizationNetwork().copydefault().getMediationNetwork("getSdkVersion", new String[0]);
        } else {
            aFb1rSDK.getMonetizationNetwork().copydefault().getMediationNetwork("getSdkVersion", new String[0]);
        }
        String strAreAllFieldsValid = AFd1qSDK.areAllFieldsValid();
        int i3 = registerClient + 35;
        e = i3 % 128;
        if (i3 % 2 != 0) {
            return strAreAllFieldsValid;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    @Override // com.appsflyer.AppsFlyerLib
    public final void enableTCFDataCollection(boolean z) {
        int i = 2 % 2;
        int i2 = registerClient + 31;
        e = i2 % 128;
        if (i2 % 2 != 0) {
            getMediationNetwork(AppsFlyerProperties.ENABLE_TCF_DATA_COLLECTION, Boolean.toString(z));
            return;
        }
        getMediationNetwork(AppsFlyerProperties.ENABLE_TCF_DATA_COLLECTION, Boolean.toString(z));
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    @Override // com.appsflyer.AppsFlyerLib
    public final void onPause(Context context) {
        int i = 2 % 2;
        int i2 = registerClient + 7;
        e = i2 % 128;
        Object obj = null;
        if (i2 % 2 != 0) {
            getMonetizationNetwork().w().AFAdRevenueData();
            int i3 = registerClient + 123;
            e = i3 % 128;
            if (i3 % 2 == 0) {
                throw null;
            }
            return;
        }
        getMonetizationNetwork().w().AFAdRevenueData();
        obj.hashCode();
        throw null;
    }

    @Override // com.appsflyer.AppsFlyerLib
    public final void updateServerUninstallToken(Context context, String str) throws UnsupportedEncodingException {
        getCurrencyIso4217Code(new Object[]{this, context}, -608775197, 608775214, System.identityHashCode(this));
        AFg1jSDK aFg1jSDK = new AFg1jSDK(context);
        if (str == null || str.trim().isEmpty()) {
            AFLogger.INSTANCE.w(AFh1vSDK.UNINSTALL, "Firebase Token is either empty or null and was not registered.");
            return;
        }
        AFLogger.INSTANCE.i(AFh1vSDK.UNINSTALL, "Firebase Refreshed Token = ".concat(String.valueOf(str)));
        AFg1mSDK mediationNetwork = aFg1jSDK.getMediationNetwork();
        if (mediationNetwork == null || !str.equals(mediationNetwork.getRevenue)) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            boolean z = mediationNetwork == null || jCurrentTimeMillis - mediationNetwork.getCurrencyIso4217Code > TimeUnit.SECONDS.toMillis(2L);
            AFg1mSDK aFg1mSDK = new AFg1mSDK(str, jCurrentTimeMillis, !z);
            aFg1jSDK.AFAdRevenueData.AFAdRevenueData("afUninstallToken", aFg1mSDK.getRevenue);
            aFg1jSDK.AFAdRevenueData.getMonetizationNetwork("afUninstallToken_received_time", aFg1mSDK.getCurrencyIso4217Code);
            aFg1jSDK.AFAdRevenueData.getRevenue("afUninstallToken_queued", aFg1mSDK.getCurrencyIso4217Code());
            if (z) {
                AFg1jSDK.getMediationNetwork(str);
            }
        }
    }

    @Override // com.appsflyer.AppsFlyerLib
    public final void setDebugLog(boolean z) {
        AFLogger.LogLevel logLevel;
        int i = 2 % 2;
        int i2 = registerClient + 81;
        e = i2 % 128;
        if (i2 % 2 == 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        if (z) {
            logLevel = AFLogger.LogLevel.DEBUG;
        } else {
            logLevel = AFLogger.LogLevel.NONE;
            int i3 = registerClient + 41;
            e = i3 % 128;
            int i4 = i3 % 2;
        }
        setLogLevel(logLevel);
    }

    @Override // com.appsflyer.AppsFlyerLib
    public final void setImeiData(String str) {
        int i = 2 % 2;
        int i2 = e + 11;
        registerClient = i2 % 128;
        if (i2 % 2 != 0) {
            AFb1cSDK aFb1cSDKCopydefault = getMonetizationNetwork().copydefault();
            String[] strArr = new String[0];
            strArr[1] = str;
            aFb1cSDKCopydefault.getMediationNetwork("setImeiData", strArr);
            AFg1wSDK aFg1wSDKAFKeystoreWrapper = getMonetizationNetwork().AFKeystoreWrapper();
            AFg1wSDK.getCurrencyIso4217Code(new Object[]{aFg1wSDKAFKeystoreWrapper, str}, 1318882910, -1318882909, System.identityHashCode(aFg1wSDKAFKeystoreWrapper));
            return;
        }
        getMonetizationNetwork().copydefault().getMediationNetwork("setImeiData", str);
        AFg1wSDK aFg1wSDKAFKeystoreWrapper2 = getMonetizationNetwork().AFKeystoreWrapper();
        AFg1wSDK.getCurrencyIso4217Code(new Object[]{aFg1wSDKAFKeystoreWrapper2, str}, 1318882910, -1318882909, System.identityHashCode(aFg1wSDKAFKeystoreWrapper2));
    }

    @Override // com.appsflyer.AppsFlyerLib
    public final void setOaidData(String str) {
        int i = 2 % 2;
        int i2 = registerClient + 81;
        e = i2 % 128;
        int i3 = i2 % 2;
        getMonetizationNetwork().copydefault().getMediationNetwork("setOaidData", str);
        AFb1vSDK.getRevenue = str;
        int i4 = e + 59;
        registerClient = i4 % 128;
        if (i4 % 2 != 0) {
            throw null;
        }
    }

    private static /* synthetic */ Object getCurrencyIso4217Code(Object[] objArr) {
        AFb1rSDK aFb1rSDK = (AFb1rSDK) objArr[0];
        String str = (String) objArr[1];
        int i = 2 % 2;
        int i2 = e + 13;
        registerClient = i2 % 128;
        int i3 = i2 % 2;
        aFb1rSDK.getMonetizationNetwork().copydefault().getMediationNetwork("setAndroidIdData", str);
        aFb1rSDK.getMonetizationNetwork().e().getRevenue = str;
        int i4 = e + 9;
        registerClient = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 16 / 0;
        }
        return null;
    }

    private static void getMediationNetwork(String str, String str2) {
        int i = 2 % 2;
        int i2 = e + 67;
        registerClient = i2 % 128;
        int i3 = i2 % 2;
        AppsFlyerProperties.getInstance().set(str, str2);
        int i4 = e + 43;
        registerClient = i4 % 128;
        if (i4 % 2 == 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static void AFAdRevenueData(String str, boolean z) {
        int i = 2 % 2;
        int i2 = registerClient + 57;
        e = i2 % 128;
        int i3 = i2 % 2;
        AppsFlyerProperties.getInstance().set(str, z);
        int i4 = registerClient + 11;
        e = i4 % 128;
        int i5 = i4 % 2;
    }

    private static /* synthetic */ Object hashCode(Object[] objArr) {
        String str = (String) objArr[0];
        int i = 2 % 2;
        int i2 = e + 121;
        registerClient = i2 % 128;
        if (i2 % 2 != 0) {
            AppsFlyerProperties.getInstance().getString(str);
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        String string = AppsFlyerProperties.getInstance().getString(str);
        int i3 = e + 3;
        registerClient = i3 % 128;
        if (i3 % 2 != 0) {
            int i4 = 36 / 0;
        }
        return string;
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x0022  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean AFAdRevenueData() {
        /*
            r4 = this;
            r0 = 2
            int r1 = r0 % r0
            int r1 = com.appsflyer.internal.AFb1rSDK.e
            int r1 = r1 + 37
            int r2 = r1 % 128
            com.appsflyer.internal.AFb1rSDK.registerClient = r2
            int r1 = r1 % r0
            r2 = 0
            java.lang.String r3 = "waitForCustomerId"
            if (r1 == 0) goto L1c
            boolean r1 = getCurrencyIso4217Code(r3)
            r3 = 44
            int r3 = r3 / r2
            if (r1 == 0) goto L33
            goto L22
        L1c:
            boolean r1 = getCurrencyIso4217Code(r3)
            if (r1 == 0) goto L33
        L22:
            java.lang.String r1 = getCurrencyIso4217Code()
            if (r1 != 0) goto L33
            int r1 = com.appsflyer.internal.AFb1rSDK.e
            int r1 = r1 + 105
            int r2 = r1 % 128
            com.appsflyer.internal.AFb1rSDK.registerClient = r2
            int r1 = r1 % r0
            r0 = 1
            return r0
        L33:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.appsflyer.internal.AFb1rSDK.AFAdRevenueData():boolean");
    }

    @Override // com.appsflyer.AppsFlyerLib
    public final void waitForCustomerUserId(boolean z) {
        int i = 2 % 2;
        int i2 = registerClient + 21;
        e = i2 % 128;
        int i3 = i2 % 2;
        AFLogger.afInfoLog("initAfterCustomerUserID: ".concat(String.valueOf(z)), true);
        AFAdRevenueData(AppsFlyerProperties.AF_WAITFOR_CUSTOMERID, z);
        int i4 = registerClient + 75;
        e = i4 % 128;
        int i5 = i4 % 2;
    }

    private static /* synthetic */ Object component3(Object[] objArr) throws UnsupportedEncodingException {
        AFb1rSDK aFb1rSDK = (AFb1rSDK) objArr[0];
        String str = (String) objArr[1];
        Context context = (Context) objArr[2];
        int i = 2 % 2;
        int i2 = e + 93;
        int i3 = i2 % 128;
        registerClient = i3;
        int i4 = i2 % 2;
        Object obj = null;
        if (context != null) {
            int i5 = i3 + 81;
            e = i5 % 128;
            int i6 = i5 % 2;
            if (aFb1rSDK.AFAdRevenueData()) {
                aFb1rSDK.setCustomerUserId(str);
                StringBuilder sb = new StringBuilder("CustomerUserId set: ");
                sb.append(str);
                sb.append(" - Initializing AppsFlyer Tacking");
                AFLogger.afInfoLog(sb.toString(), true);
                String referrer = AppsFlyerProperties.getInstance().getReferrer(aFb1rSDK.getMonetizationNetwork().getRevenue());
                aFb1rSDK.getCurrencyIso4217Code(context, AFh1qSDK.setCustomerIdAndLogSession);
                AFg1wSDK aFg1wSDKAFKeystoreWrapper = aFb1rSDK.getMonetizationNetwork().AFKeystoreWrapper();
                if (referrer == null) {
                    int i7 = registerClient + 103;
                    e = i7 % 128;
                    if (i7 % 2 == 0) {
                        obj.hashCode();
                        throw null;
                    }
                    referrer = "";
                }
                if (context instanceof Activity) {
                    int i8 = registerClient + 95;
                    e = i8 % 128;
                    if (i8 % 2 == 0) {
                        ((Activity) context).getIntent();
                        int i9 = 16 / 0;
                    } else {
                        ((Activity) context).getIntent();
                    }
                }
                aFb1rSDK.getMonetizationNetwork(context, referrer);
                return null;
            }
            aFb1rSDK.setCustomerUserId(str);
            AFLogger.afInfoLog("waitForCustomerUserId is false; setting CustomerUserID: ".concat(String.valueOf(str)), true);
        }
        return null;
    }

    @Override // com.appsflyer.AppsFlyerLib
    public final String getOutOfStore(Context context) throws UnsupportedEncodingException {
        int i = 2 % 2;
        int i2 = registerClient + 99;
        e = i2 % 128;
        Object obj = null;
        if (i2 % 2 != 0) {
            String string = AppsFlyerProperties.getInstance().getString(AppsFlyerProperties.AF_STORE_FROM_API);
            if (string != null) {
                return string;
            }
            String strAFAdRevenueData = AFAdRevenueData(context, "AF_STORE");
            if (strAFAdRevenueData == null) {
                AFLogger.afInfoLog("No out-of-store value set");
                return null;
            }
            int i3 = registerClient + 81;
            e = i3 % 128;
            int i4 = i3 % 2;
            return strAFAdRevenueData;
        }
        AppsFlyerProperties.getInstance().getString(AppsFlyerProperties.AF_STORE_FROM_API);
        obj.hashCode();
        throw null;
    }

    @Override // com.appsflyer.AppsFlyerLib
    public final void setOutOfStore(String str) {
        int i = 2 % 2;
        int i2 = registerClient;
        int i3 = i2 + 35;
        e = i3 % 128;
        int i4 = i3 % 2;
        if (str != null) {
            int i5 = i2 + 119;
            e = i5 % 128;
            int i6 = i5 % 2;
            String lowerCase = str.toLowerCase(Locale.getDefault());
            AppsFlyerProperties.getInstance().set(AppsFlyerProperties.AF_STORE_FROM_API, lowerCase);
            AFLogger.afInfoLog("Store API set with value: ".concat(String.valueOf(lowerCase)), true);
            return;
        }
        AFLogger.afWarnLog("Cannot set setOutOfStore with null", true);
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x005e  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x004f  */
    @Override // com.appsflyer.AppsFlyerLib
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void setAppInviteOneLink(java.lang.String r8) {
        /*
            r7 = this;
            r0 = 2
            int r1 = r0 % r0
            int r1 = com.appsflyer.internal.AFb1rSDK.e
            int r1 = r1 + 33
            int r2 = r1 % 128
            com.appsflyer.internal.AFb1rSDK.registerClient = r2
            int r1 = r1 % r0
            java.lang.String r2 = "oneLinkSlug"
            java.lang.String r3 = "setAppInviteOneLink = "
            r4 = 1
            java.lang.String r5 = "setAppInviteOneLink"
            if (r1 == 0) goto L33
            com.appsflyer.internal.AFd1kSDK r1 = r7.getMonetizationNetwork()
            com.appsflyer.internal.AFb1cSDK r1 = r1.copydefault()
            r6 = 0
            java.lang.String[] r6 = new java.lang.String[r6]
            r6[r4] = r8
            r1.getMediationNetwork(r5, r6)
            java.lang.String r1 = java.lang.String.valueOf(r8)
            java.lang.String r1 = r3.concat(r1)
            com.appsflyer.AFLogger.afInfoLog(r1)
            if (r8 == 0) goto L5e
            goto L4f
        L33:
            com.appsflyer.internal.AFd1kSDK r1 = r7.getMonetizationNetwork()
            com.appsflyer.internal.AFb1cSDK r1 = r1.copydefault()
            java.lang.String[] r6 = new java.lang.String[]{r8}
            r1.getMediationNetwork(r5, r6)
            java.lang.String r1 = java.lang.String.valueOf(r8)
            java.lang.String r1 = r3.concat(r1)
            com.appsflyer.AFLogger.afInfoLog(r1)
            if (r8 == 0) goto L5e
        L4f:
            com.appsflyer.AppsFlyerProperties r1 = com.appsflyer.AppsFlyerProperties.getInstance()
            java.lang.String r1 = r1.getString(r2)
            boolean r1 = r8.equals(r1)
            r1 = r1 ^ r4
            if (r1 == 0) goto L79
        L5e:
            com.appsflyer.AppsFlyerProperties r1 = com.appsflyer.AppsFlyerProperties.getInstance()
            java.lang.String r3 = "onelinkDomain"
            r1.remove(r3)
            com.appsflyer.AppsFlyerProperties r1 = com.appsflyer.AppsFlyerProperties.getInstance()
            java.lang.String r3 = "onelinkVersion"
            r1.remove(r3)
            com.appsflyer.AppsFlyerProperties r1 = com.appsflyer.AppsFlyerProperties.getInstance()
            java.lang.String r3 = "onelinkScheme"
            r1.remove(r3)
        L79:
            getMediationNetwork(r2, r8)
            int r8 = com.appsflyer.internal.AFb1rSDK.e
            int r8 = r8 + 55
            int r1 = r8 % 128
            com.appsflyer.internal.AFb1rSDK.registerClient = r1
            int r8 = r8 % r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.appsflyer.internal.AFb1rSDK.setAppInviteOneLink(java.lang.String):void");
    }

    @Override // com.appsflyer.AppsFlyerLib
    public final void setAdditionalData(Map<String, Object> map) {
        int i = 2 % 2;
        int i2 = e + 61;
        registerClient = i2 % 128;
        if (i2 % 2 != 0) {
            throw null;
        }
        if (map != null) {
            getMonetizationNetwork().copydefault().getMediationNetwork("setAdditionalData", map.toString());
            AppsFlyerProperties.getInstance().setCustomData(new JSONObject(map).toString());
        }
        int i3 = registerClient + 47;
        e = i3 % 128;
        if (i3 % 2 == 0) {
            throw null;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:48:0x019a  */
    @Override // com.appsflyer.AppsFlyerLib
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void sendPushNotificationData(android.app.Activity r19) {
        /*
            Method dump skipped, instructions count: 479
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.appsflyer.internal.AFb1rSDK.sendPushNotificationData(android.app.Activity):void");
    }

    @Override // com.appsflyer.AppsFlyerLib
    public final void setUserEmails(String... strArr) {
        int i = 2 % 2;
        int i2 = e + 47;
        registerClient = i2 % 128;
        int i3 = i2 % 2;
        getMonetizationNetwork().copydefault().getMediationNetwork("setUserEmails", strArr);
        setUserEmails(AppsFlyerProperties.EmailsCryptType.NONE, strArr);
        int i4 = registerClient + 123;
        e = i4 % 128;
        if (i4 % 2 != 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    /* renamed from: com.appsflyer.internal.AFb1rSDK$5, reason: invalid class name */
    static /* synthetic */ class AnonymousClass5 {
        static final /* synthetic */ int[] getRevenue;

        static {
            int[] iArr = new int[AppsFlyerProperties.EmailsCryptType.values().length];
            getRevenue = iArr;
            try {
                iArr[AppsFlyerProperties.EmailsCryptType.SHA256.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                getRevenue[AppsFlyerProperties.EmailsCryptType.NONE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    @Override // com.appsflyer.AppsFlyerLib
    public final void setUserEmails(AppsFlyerProperties.EmailsCryptType emailsCryptType, String... strArr) {
        int i = 2 % 2;
        ArrayList arrayList = new ArrayList(strArr.length + 1);
        arrayList.add(emailsCryptType.toString());
        arrayList.addAll(Arrays.asList(strArr));
        getMonetizationNetwork().copydefault().getMediationNetwork("setUserEmails", (String[]) arrayList.toArray(new String[strArr.length + 1]));
        AppsFlyerProperties.getInstance().set(AppsFlyerProperties.EMAIL_CRYPT_TYPE, emailsCryptType.getValue());
        HashMap map = new HashMap();
        ArrayList arrayList2 = new ArrayList();
        int length = strArr.length;
        int i2 = e + 121;
        registerClient = i2 % 128;
        int i3 = i2 % 2;
        String str = null;
        int i4 = 0;
        while (i4 < length) {
            String str2 = strArr[i4];
            if (AnonymousClass5.getRevenue[emailsCryptType.ordinal()] != 2) {
                arrayList2.add(AFb1jSDK.getMonetizationNetwork(str2));
                str = "sha256_el_arr";
            } else {
                arrayList2.add(str2);
                str = "plain_el_arr";
            }
            i4++;
            int i5 = registerClient + 81;
            e = i5 % 128;
            int i6 = i5 % 2;
        }
        map.put(str, arrayList2);
        AppsFlyerProperties.getInstance().setUserEmails(new JSONObject(map).toString());
    }

    @Override // com.appsflyer.AppsFlyerLib
    public final void setCollectIMEI(boolean z) {
        int i = 2 % 2;
        int i2 = e + 113;
        registerClient = i2 % 128;
        if (i2 % 2 != 0) {
            AFb1cSDK aFb1cSDKCopydefault = getMonetizationNetwork().copydefault();
            String[] strArr = new String[0];
            strArr[1] = String.valueOf(z);
            aFb1cSDKCopydefault.getMediationNetwork("setCollectIMEI", strArr);
        } else {
            getMonetizationNetwork().copydefault().getMediationNetwork("setCollectIMEI", String.valueOf(z));
        }
        getMediationNetwork(AppsFlyerProperties.COLLECT_IMEI, Boolean.toString(z));
        getMediationNetwork(AppsFlyerProperties.COLLECT_IMEI_FORCE_BY_USER, Boolean.toString(z));
        int i3 = registerClient + 59;
        e = i3 % 128;
        int i4 = i3 % 2;
    }

    @Override // com.appsflyer.AppsFlyerLib
    @Deprecated
    public final void setCollectOaid(boolean z) {
        int i = 2 % 2;
        int i2 = registerClient + 19;
        e = i2 % 128;
        int i3 = i2 % 2;
        getMonetizationNetwork().copydefault().getMediationNetwork("setCollectOaid", String.valueOf(z));
        getMediationNetwork(AppsFlyerProperties.COLLECT_OAID, Boolean.toString(z));
        int i4 = e + 31;
        registerClient = i4 % 128;
        int i5 = i4 % 2;
    }

    @Override // com.appsflyer.AppsFlyerLib
    public final void setResolveDeepLinkURLs(String... strArr) {
        int i = 2 % 2;
        int i2 = e + 113;
        registerClient = i2 % 128;
        int i3 = i2 % 2;
        AFLogger.afDebugLog(String.format("setResolveDeepLinkURLs %s", Arrays.toString(strArr)));
        AFc1kSDK aFc1kSDKD = getMonetizationNetwork().d();
        aFc1kSDKD.component4.clear();
        aFc1kSDKD.component4.addAll(Arrays.asList(strArr));
        int i4 = registerClient + 51;
        e = i4 % 128;
        if (i4 % 2 == 0) {
            throw null;
        }
    }

    private static /* synthetic */ Object component1(Object[] objArr) {
        AFb1rSDK aFb1rSDK = (AFb1rSDK) objArr[0];
        String[] strArr = (String[]) objArr[1];
        int i = 2 % 2;
        int i2 = registerClient + 121;
        e = i2 % 128;
        int i3 = i2 % 2;
        AFLogger.afDebugLog(String.format("setOneLinkCustomDomain %s", Arrays.toString(strArr)));
        aFb1rSDK.getMonetizationNetwork().d().component1 = strArr;
        int i4 = registerClient + 121;
        e = i4 % 128;
        Object obj = null;
        if (i4 % 2 != 0) {
            return null;
        }
        obj.hashCode();
        throw null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void getCurrencyIso4217Code(boolean z) {
        int i = 2 % 2;
        if (!z) {
            getMonetizationNetwork().i().getRevenue();
            int i2 = registerClient + 79;
            e = i2 % 128;
            int i3 = i2 % 2;
            return;
        }
        int i4 = registerClient + 67;
        e = i4 % 128;
        if (i4 % 2 != 0) {
            getMonetizationNetwork().i().getMonetizationNetwork();
        } else {
            getMonetizationNetwork().i().getMonetizationNetwork();
            throw null;
        }
    }

    @Override // com.appsflyer.AppsFlyerLib
    public final AppsFlyerLib init(String str, AppsFlyerConversionListener appsFlyerConversionListener, Context context) throws UnsupportedEncodingException {
        String str2;
        int i = 2 % 2;
        int i2 = e + 27;
        int i3 = i2 % 128;
        registerClient = i3;
        int i4 = i2 % 2;
        if (!(!this.equals)) {
            int i5 = i3 + 51;
            e = i5 % 128;
            int i6 = i5 % 2;
            return this;
        }
        this.equals = true;
        getMonetizationNetwork().AFKeystoreWrapper().getCurrencyIso4217Code(str);
        if (context != null) {
            getCurrencyIso4217Code(new Object[]{this, context}, -608775197, 608775214, System.identityHashCode(this));
            Application applicationF_ = AFb1qSDK.f_(context);
            if (applicationF_ == null) {
                return this;
            }
            this.component4 = applicationF_;
            getMonetizationNetwork().valueOf().getMonetizationNetwork();
            getMonetizationNetwork().component3().getMediationNetwork = System.currentTimeMillis();
            AFe1aSDK aFe1aSDKCopy = getMonetizationNetwork().copy();
            aFe1aSDKCopy.AFAdRevenueData.execute(aFe1aSDKCopy.new AnonymousClass2(new AFf1pSDK(getMonetizationNetwork())));
            AFi1qSDK aFi1qSDKRegisterClient = getMonetizationNetwork().registerClient();
            aFi1qSDKRegisterClient.getMediationNetwork = Build.VERSION.SDK_INT >= 31 ? new AFi1lSDK(aFi1qSDKRegisterClient.getCurrencyIso4217Code) : new AFi1sSDK(aFi1qSDKRegisterClient.getCurrencyIso4217Code);
            getMonetizationNetwork().afErrorLog().getCurrencyIso4217Code(new AFd1eSDK.AFa1vSDK() { // from class: com.appsflyer.internal.AFb1rSDK$$ExternalSyntheticLambda2
                @Override // com.appsflyer.internal.AFd1eSDK.AFa1vSDK
                public final void onConfigurationChanged(boolean z) {
                    this.f$0.getCurrencyIso4217Code(z);
                }
            });
            getMonetizationNetwork().component2().AFAdRevenueData(getMediationNetwork());
            AFj1uSDK aFj1uSDKEquals = getMonetizationNetwork().equals();
            Runnable runnable = new Runnable() { // from class: com.appsflyer.internal.AFb1rSDK$$ExternalSyntheticLambda3
                @Override // java.lang.Runnable
                public final void run() throws UnsupportedEncodingException {
                    this.f$0.copydefault();
                }
            };
            AFi1eSDK aFi1eSDKAFAdRevenueData = aFj1uSDKEquals.AFAdRevenueData(runnable);
            Runnable revenue = aFj1uSDKEquals.getRevenue(aFi1eSDKAFAdRevenueData, runnable);
            aFj1uSDKEquals.getMonetizationNetwork(aFi1eSDKAFAdRevenueData);
            aFj1uSDKEquals.getMonetizationNetwork(new AFj1lSDK(aFj1uSDKEquals.AFAdRevenueData.getMediationNetwork(), revenue));
            aFj1uSDKEquals.getMonetizationNetwork(new AFj1zSDK(revenue, aFj1uSDKEquals.AFAdRevenueData, new AFj1ySDK()));
            aFj1uSDKEquals.getMonetizationNetwork(new AFj1pSDK(revenue, aFj1uSDKEquals.AFAdRevenueData));
            if (aFj1uSDKEquals.AFAdRevenueData.afDebugLog().AFAdRevenueData(AFg1hSDK.IS_SAMSUNG_PRELOAD_REFERRER_COLLECTION_ENABLED)) {
                aFj1uSDKEquals.getMonetizationNetwork(new AFj1rSDK(aFj1uSDKEquals.AFAdRevenueData.getMonetizationNetwork(), aFj1uSDKEquals.AFAdRevenueData.getMediationNetwork(), revenue));
            }
            aFj1uSDKEquals.getCurrencyIso4217Code(revenue);
            if (!aFj1uSDKEquals.AFAdRevenueData()) {
                Context context2 = aFj1uSDKEquals.AFAdRevenueData.values().AFAdRevenueData;
                AFd1kSDK aFd1kSDK = aFj1uSDKEquals.AFAdRevenueData;
                List<ResolveInfo> listQueryIntentContentProviders = context2.getPackageManager().queryIntentContentProviders(new Intent("com.appsflyer.referrer.INSTALL_PROVIDER"), 0);
                if (listQueryIntentContentProviders != null && !listQueryIntentContentProviders.isEmpty()) {
                    ArrayList arrayList = new ArrayList();
                    Iterator<ResolveInfo> it = listQueryIntentContentProviders.iterator();
                    while (it.hasNext()) {
                        int i7 = e + 25;
                        registerClient = i7 % 128;
                        int i8 = i7 % 2;
                        ProviderInfo providerInfo = it.next().providerInfo;
                        if (providerInfo != null) {
                            arrayList.add(new AFj1tSDK(providerInfo, revenue, aFd1kSDK));
                        } else {
                            AFLogger.INSTANCE.w(AFh1vSDK.PREINSTALL, "com.appsflyer.referrer.INSTALL_PROVIDER Action is set for non ContentProvider component");
                            int i9 = registerClient + 53;
                            e = i9 % 128;
                            int i10 = i9 % 2;
                        }
                    }
                    if (!arrayList.isEmpty()) {
                        aFj1uSDKEquals.getMonetizationNetwork.addAll(arrayList);
                        AFLogger aFLogger = AFLogger.INSTANCE;
                        AFh1vSDK aFh1vSDK = AFh1vSDK.PREINSTALL;
                        StringBuilder sb = new StringBuilder("Detected ");
                        sb.append(arrayList.size());
                        sb.append(" valid preinstall provider(s)");
                        aFLogger.d(aFh1vSDK, sb.toString());
                    }
                }
            }
            AFj1sSDK[] currencyIso4217Code = aFj1uSDKEquals.getCurrencyIso4217Code();
            int length = currencyIso4217Code.length;
            int i11 = 0;
            while (i11 < length) {
                int i12 = registerClient + 59;
                e = i12 % 128;
                if (i12 % 2 == 0) {
                    currencyIso4217Code[i11].getMediationNetwork(aFj1uSDKEquals.AFAdRevenueData.values().AFAdRevenueData);
                    i11 += 52;
                } else {
                    currencyIso4217Code[i11].getMediationNetwork(aFj1uSDKEquals.AFAdRevenueData.values().AFAdRevenueData);
                    i11++;
                }
            }
            if (getMonetizationNetwork().afDebugLog().AFAdRevenueData(AFg1hSDK.IS_PLAY_INTEGRITY_DATA_COLLECTION_ENABLED)) {
                component1();
            }
            this.toString.AFKeystoreWrapper().getMediationNetwork(getMonetizationNetwork().getMediationNetwork());
        } else {
            AFLogger.INSTANCE.w(AFh1vSDK.REFERRER, "context is null, Google Install Referrer will be not initialized");
        }
        AFb1cSDK aFb1cSDKCopydefault = getMonetizationNetwork().copydefault();
        if (appsFlyerConversionListener == null) {
            int i13 = registerClient;
            int i14 = i13 + 103;
            e = i14 % 128;
            if (i14 % 2 == 0) {
                throw null;
            }
            int i15 = i13 + 13;
            e = i15 % 128;
            int i16 = i15 % 2;
            str2 = "null";
        } else {
            str2 = "conversionDataListener";
        }
        aFb1cSDKCopydefault.getMediationNetwork("init", str, str2);
        AFLogger.INSTANCE.force(AFh1vSDK.GENERAL, String.format("Initializing AppsFlyer SDK: (v%s.%s)", "6.15.2", getCurrencyIso4217Code));
        this.getMonetizationNetwork = appsFlyerConversionListener;
        return this;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void getMediationNetwork(AFi1jSDK aFi1jSDK) {
        int i = 2 % 2;
        AFf1jSDK aFf1jSDK = new AFf1jSDK(aFi1jSDK, getMonetizationNetwork().getMediationNetwork(), getMonetizationNetwork());
        AFe1aSDK aFe1aSDKCopy = getMonetizationNetwork().copy();
        aFe1aSDKCopy.AFAdRevenueData.execute(aFe1aSDKCopy.new AnonymousClass2(aFf1jSDK));
        int i2 = registerClient + 111;
        e = i2 % 128;
        if (i2 % 2 != 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void copy() {
        int i = 2 % 2;
        final AFi1jSDK aFi1jSDKForce = getMonetizationNetwork().force();
        if (aFi1jSDKForce != null) {
            int i2 = registerClient + 83;
            e = i2 % 128;
            int i3 = i2 % 2;
            if (aFi1jSDKForce.AFAdRevenueData()) {
                int i4 = registerClient + 97;
                e = i4 % 128;
                int i5 = i4 % 2;
                aFi1jSDKForce.getCurrencyIso4217Code(new AFi1dSDK() { // from class: com.appsflyer.internal.AFb1rSDK$$ExternalSyntheticLambda5
                    @Override // com.appsflyer.internal.AFi1dSDK
                    public final void onRequestFinished() {
                        this.f$0.getMediationNetwork(aFi1jSDKForce);
                    }
                });
            }
        }
    }

    private void component1() {
        int i = 2 % 2;
        int i2 = e + 119;
        registerClient = i2 % 128;
        if (i2 % 2 == 0) {
            getMonetizationNetwork().getMonetizationNetwork().execute(new Runnable() { // from class: com.appsflyer.internal.AFb1rSDK$$ExternalSyntheticLambda6
                @Override // java.lang.Runnable
                public final void run() {
                    this.f$0.copy();
                }
            });
            return;
        }
        getMonetizationNetwork().getMonetizationNetwork().execute(new Runnable() { // from class: com.appsflyer.internal.AFb1rSDK$$ExternalSyntheticLambda6
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.copy();
            }
        });
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    @Override // com.appsflyer.AppsFlyerLib
    public final void enableFacebookDeferredApplinks(boolean z) {
        int i = 2 % 2;
        int i2 = e + 117;
        registerClient = i2 % 128;
        int i3 = i2 % 2;
        getMonetizationNetwork().unregisterClient().AFAdRevenueData(z);
        int i4 = registerClient + 37;
        e = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 96 / 0;
        }
    }

    private static /* synthetic */ Object component4(Object[] objArr) {
        AFb1rSDK aFb1rSDK = (AFb1rSDK) objArr[0];
        Context context = (Context) objArr[1];
        int i = 2 % 2;
        int i2 = registerClient + 63;
        e = i2 % 128;
        int i3 = i2 % 2;
        aFb1rSDK.start(context, null);
        int i4 = registerClient + 93;
        e = i4 % 128;
        if (i4 % 2 != 0) {
            return null;
        }
        throw null;
    }

    @Override // com.appsflyer.AppsFlyerLib
    public final void start(Context context, String str) {
        int i = 2 % 2;
        int i2 = e + 111;
        registerClient = i2 % 128;
        int i3 = i2 % 2;
        start(context, str, null);
        int i4 = registerClient + 109;
        e = i4 % 128;
        int i5 = i4 % 2;
    }

    @Override // com.appsflyer.AppsFlyerLib
    public final void start(Context context, String str, final AppsFlyerRequestListener appsFlyerRequestListener) throws UnsupportedEncodingException {
        int i = 2 % 2;
        int i2 = e + 99;
        registerClient = i2 % 128;
        int i3 = i2 % 2;
        Object obj = null;
        if (getMonetizationNetwork().w().getMediationNetwork()) {
            int i4 = e + 45;
            registerClient = i4 % 128;
            if (i4 % 2 == 0) {
                return;
            }
            obj.hashCode();
            throw null;
        }
        if (!this.equals) {
            getMediationNetwork("start");
            if (str == null) {
                if (appsFlyerRequestListener != null) {
                    appsFlyerRequestListener.onError(41, "No dev key");
                    return;
                }
                return;
            }
        }
        getCurrencyIso4217Code(new Object[]{this, context}, -608775197, 608775214, System.identityHashCode(this));
        final AFh1oSDK aFh1oSDKComponent3 = getMonetizationNetwork().component3();
        aFh1oSDKComponent3.AFAdRevenueData(AFa1mSDK.AFAdRevenueData(context));
        if (this.component4 == null) {
            int i5 = e + 119;
            registerClient = i5 % 128;
            if (i5 % 2 != 0) {
                AFb1qSDK.f_(context);
                obj.hashCode();
                throw null;
            }
            Application applicationF_ = AFb1qSDK.f_(context);
            if (applicationF_ == null) {
                return;
            } else {
                this.component4 = applicationF_;
            }
        }
        getMonetizationNetwork().copydefault().getMediationNetwork("start", str);
        AFLogger aFLogger = AFLogger.INSTANCE;
        AFh1vSDK aFh1vSDK = AFh1vSDK.GENERAL;
        String str2 = getCurrencyIso4217Code;
        aFLogger.i(aFh1vSDK, String.format("Starting AppsFlyer: (v%s.%s)", "6.15.2", str2));
        AFLogger aFLogger2 = AFLogger.INSTANCE;
        AFh1vSDK aFh1vSDK2 = AFh1vSDK.GENERAL;
        StringBuilder sb = new StringBuilder("Build Number: ");
        sb.append(str2);
        aFLogger2.i(aFh1vSDK2, sb.toString());
        AppsFlyerProperties.getInstance().loadProperties(getMonetizationNetwork().getRevenue());
        if (TextUtils.isEmpty(str)) {
            AFg1wSDK aFg1wSDKAFKeystoreWrapper = getMonetizationNetwork().AFKeystoreWrapper();
            if (TextUtils.isEmpty((String) AFg1wSDK.getCurrencyIso4217Code(new Object[]{aFg1wSDKAFKeystoreWrapper}, -1684451992, 1684451992, System.identityHashCode(aFg1wSDKAFKeystoreWrapper)))) {
                int i6 = registerClient + 105;
                e = i6 % 128;
                int i7 = i6 % 2;
                equals();
                if (appsFlyerRequestListener != null) {
                    appsFlyerRequestListener.onError(41, "No dev key");
                    return;
                }
                return;
            }
        } else {
            getMonetizationNetwork().AFKeystoreWrapper().getCurrencyIso4217Code(str);
        }
        getMonetizationNetwork().component2().AFAdRevenueData(getMediationNetwork());
        getCurrencyIso4217Code(new Object[]{this}, -1730576944, 1730576958, System.identityHashCode(this));
        getCurrencyIso4217Code(this.component4.getBaseContext());
        getMonetizationNetwork().unregisterClient().getMediationNetwork();
        this.toString.w().getRevenue(context, new AFd1wSDK.AFa1tSDK() { // from class: com.appsflyer.internal.AFb1rSDK.4
            @Override // com.appsflyer.internal.AFd1wSDK.AFa1tSDK
            public final void getMonetizationNetwork(AFh1mSDK aFh1mSDK) throws UnsupportedEncodingException {
                aFh1oSDKComponent3.getMonetizationNetwork();
                AFd1kSDK monetizationNetwork = AFb1rSDK.this.getMonetizationNetwork();
                monetizationNetwork.component2().AFAdRevenueData(AFb1rSDK.this.getMediationNetwork());
                AFb1rSDK.this.component4();
                int mediationNetwork = monetizationNetwork.getMediationNetwork().getRevenue.getMediationNetwork("appsFlyerCount", 0);
                AFLogger.afInfoLog("onBecameForeground");
                if (mediationNetwork < 2) {
                    AFb1rSDK.this.getMonetizationNetwork().component4().getMediationNetwork();
                }
                AFh1iSDK aFh1iSDK = new AFh1iSDK();
                if (aFh1mSDK != null) {
                    AFb1rSDK.this.getMonetizationNetwork().d().n_(AFc1oSDK.getMediationNetwork(aFh1iSDK), aFh1mSDK.getCurrencyIso4217Code, monetizationNetwork.values().AFAdRevenueData);
                }
                AFb1rSDK aFb1rSDK = AFb1rSDK.this;
                aFh1iSDK.getMediationNetwork = appsFlyerRequestListener;
                aFb1rSDK.getRevenue(aFh1iSDK, aFh1mSDK);
            }

            @Override // com.appsflyer.internal.AFd1wSDK.AFa1tSDK
            public final void getRevenue() {
                Context context2 = AFb1rSDK.this.getMonetizationNetwork().values().AFAdRevenueData;
                AFLogger.afInfoLog("onBecameBackground");
                AFh1oSDK aFh1oSDK = aFh1oSDKComponent3;
                long jCurrentTimeMillis = System.currentTimeMillis();
                if (aFh1oSDK.areAllFieldsValid != 0) {
                    long j = jCurrentTimeMillis - aFh1oSDK.areAllFieldsValid;
                    if (j > 0 && j < 1000) {
                        j = 1000;
                    }
                    aFh1oSDK.equals = TimeUnit.MILLISECONDS.toSeconds(j);
                    aFh1oSDK.AFAdRevenueData.getMonetizationNetwork("prev_session_dur", aFh1oSDK.equals);
                } else {
                    AFLogger.afInfoLog("Metrics: fg ts is missing");
                }
                AFLogger.afInfoLog("callStatsBackground background call");
                AFb1rSDK.this.getMonetizationNetwork().afErrorLog().getMonetizationNetwork();
                AFb1cSDK aFb1cSDKCopydefault = AFb1rSDK.this.getMonetizationNetwork().copydefault();
                if (aFb1cSDKCopydefault.areAllFieldsValid()) {
                    aFb1cSDKCopydefault.AFAdRevenueData();
                    if (context2 != null && !AppsFlyerLib.getInstance().isStopped()) {
                        aFb1cSDKCopydefault.k_(context2.getPackageName(), context2.getPackageManager());
                    }
                    aFb1cSDKCopydefault.getMonetizationNetwork();
                } else {
                    AFLogger.afDebugLog("RD status is OFF");
                }
                AFb1rSDK.this.getMonetizationNetwork().component4().getRevenue();
                AFb1rSDK.this.getMonetizationNetwork().afInfoLog().getCurrencyIso4217Code();
            }
        });
        int i8 = registerClient + 89;
        e = i8 % 128;
        if (i8 % 2 == 0) {
            int i9 = 35 / 0;
        }
    }

    private static void getCurrencyIso4217Code(Context context) {
        int i = 2 % 2;
        try {
            if ((context.getPackageManager().getPackageInfo(context.getPackageName(), 0).applicationInfo.flags & 32768) != 0) {
                if (Build.VERSION.SDK_INT < 31) {
                    if (context.getResources().getIdentifier("appsflyer_backup_rules", "xml", context.getPackageName()) != 0) {
                        AFLogger.INSTANCE.i(AFh1vSDK.GENERAL, "appsflyer_backup_rules.xml detected, using AppsFlyer defined backup rules for AppsFlyer SDK data", true);
                        return;
                    } else {
                        AFLogger.INSTANCE.w(AFh1vSDK.GENERAL, "'allowBackup' is set to true; appsflyer_backup_rules.xml is NOT detected.\nAppsFlyer shared preferences should be excluded from auto backup by adding: <exclude domain=\"sharedpref\" path=\"appsflyer-data\"/> to the Application's <full-backup-content> rules.\nIf Appsflyer's Purchase Connector is in use then you also must add the following to your rules: <exclude domain=\"sharedpref\" path=\"appsflyer-purchase-data\"/> AND <exclude domain=\"database\" path=\"afpurchases.db\"/>", true);
                        return;
                    }
                }
                int i2 = registerClient + 53;
                e = i2 % 128;
                if (i2 % 2 != 0) {
                    if (context.getResources().getIdentifier("appsflyer_data_extraction_rules", "xml", context.getPackageName()) != 0) {
                        AFLogger.INSTANCE.i(AFh1vSDK.GENERAL, "appsflyer_data_extraction_rules.xml detected, using AppsFlyer data extraction rules for AppsFlyer SDK data", true);
                        int i3 = registerClient + 33;
                        e = i3 % 128;
                        int i4 = i3 % 2;
                        return;
                    }
                    AFLogger.INSTANCE.w(AFh1vSDK.GENERAL, "'allowBackup' is set to true; appsflyer_data_extraction_rules.xml is NOT detected.\nAppsFlyer shared preferences should be excluded from auto backup by adding: <exclude domain=\"sharedpref\" path=\"appsflyer-data\"/> to the Application's <data-extraction-rules> both in <device-transfer> and <cloud-backup>.\nIf Appsflyer's Purchase Connector is in use then you also must add to <device-transfer> and <cloud-backup> the following excludes: <exclude domain=\"sharedpref\" path=\"appsflyer-purchase-data\"/> AND <exclude domain=\"database\" path=\"afpurchases.db\"/>", true);
                    return;
                }
                context.getResources().getIdentifier("appsflyer_data_extraction_rules", "xml", context.getPackageName());
                throw null;
            }
        } catch (Throwable th) {
            AFLogger.INSTANCE.e(AFh1vSDK.GENERAL, "Exception while checking BackupRules: ", th);
        }
    }

    public static String getCurrencyIso4217Code() {
        int i = 2 % 2;
        int i2 = registerClient + 117;
        e = i2 % 128;
        if (i2 % 2 != 0) {
            return (String) getCurrencyIso4217Code(new Object[]{AppsFlyerProperties.APP_USER_ID}, 143536171, -143536152, (int) System.currentTimeMillis());
        }
        int i3 = 44 / 0;
        return (String) getCurrencyIso4217Code(new Object[]{AppsFlyerProperties.APP_USER_ID}, 143536171, -143536152, (int) System.currentTimeMillis());
    }

    @Override // com.appsflyer.AppsFlyerLib
    public final void setCustomerUserId(String str) {
        int i = 2 % 2;
        int i2 = registerClient + 109;
        e = i2 % 128;
        int i3 = i2 % 2;
        getMonetizationNetwork().copydefault().getMediationNetwork("setCustomerUserId", str);
        AFLogger.afInfoLog("setCustomerUserId = ".concat(String.valueOf(str)));
        getMediationNetwork(AppsFlyerProperties.APP_USER_ID, str);
        AFAdRevenueData(AppsFlyerProperties.AF_WAITFOR_CUSTOMERID, false);
        int i4 = registerClient + 115;
        e = i4 % 128;
        int i5 = i4 % 2;
    }

    @Override // com.appsflyer.AppsFlyerLib
    public final void setPhoneNumber(String str) {
        int i = 2 % 2;
        int i2 = e + 11;
        registerClient = i2 % 128;
        if (i2 % 2 != 0) {
            getMonetizationNetwork().e().getCurrencyIso4217Code = AFb1jSDK.getMonetizationNetwork(str);
            int i3 = 77 / 0;
        } else {
            getMonetizationNetwork().e().getCurrencyIso4217Code = AFb1jSDK.getMonetizationNetwork(str);
        }
    }

    @Override // com.appsflyer.AppsFlyerLib
    public final void setAppId(String str) {
        int i = 2 % 2;
        int i2 = registerClient + 105;
        e = i2 % 128;
        int i3 = i2 % 2;
        getMonetizationNetwork().copydefault().getMediationNetwork("setAppId", str);
        getMediationNetwork(AppsFlyerProperties.APP_ID, str);
        int i4 = e + 49;
        registerClient = i4 % 128;
        if (i4 % 2 != 0) {
            throw null;
        }
    }

    @Override // com.appsflyer.AppsFlyerLib
    public final void setExtension(String str) {
        int i = 2 % 2;
        int i2 = e + 69;
        registerClient = i2 % 128;
        int i3 = i2 % 2;
        getMonetizationNetwork().copydefault().getMediationNetwork("setExtension", str);
        AppsFlyerProperties.getInstance().set(AppsFlyerProperties.EXTENSION, str);
        int i4 = e + 85;
        registerClient = i4 % 128;
        if (i4 % 2 != 0) {
            throw null;
        }
    }

    @Override // com.appsflyer.AppsFlyerLib
    public final void setIsUpdate(boolean z) {
        int i = 2 % 2;
        int i2 = e + 109;
        registerClient = i2 % 128;
        if (i2 % 2 != 0) {
            AFb1cSDK aFb1cSDKCopydefault = getMonetizationNetwork().copydefault();
            String[] strArr = new String[1];
            strArr[1] = String.valueOf(z);
            aFb1cSDKCopydefault.getMediationNetwork("setIsUpdate", strArr);
        } else {
            getMonetizationNetwork().copydefault().getMediationNetwork("setIsUpdate", String.valueOf(z));
        }
        AppsFlyerProperties.getInstance().set(AppsFlyerProperties.IS_UPDATE, z);
    }

    @Override // com.appsflyer.AppsFlyerLib
    public final void setCurrencyCode(String str) {
        int i = 2 % 2;
        int i2 = e + 115;
        registerClient = i2 % 128;
        if (i2 % 2 != 0) {
            AFb1cSDK aFb1cSDKCopydefault = getMonetizationNetwork().copydefault();
            String[] strArr = new String[0];
            strArr[0] = str;
            aFb1cSDKCopydefault.getMediationNetwork("setCurrencyCode", strArr);
        } else {
            getMonetizationNetwork().copydefault().getMediationNetwork("setCurrencyCode", str);
        }
        AppsFlyerProperties.getInstance().set(AppsFlyerProperties.CURRENCY_CODE, str);
    }

    @Override // com.appsflyer.AppsFlyerLib
    public final void logLocation(Context context, double d, double d2) throws UnsupportedEncodingException {
        int i = 2 % 2;
        getMonetizationNetwork().copydefault().getMediationNetwork("logLocation", String.valueOf(d), String.valueOf(d2));
        HashMap map = new HashMap();
        map.put(AFInAppEventParameterName.LONGITUDE, Double.toString(d2));
        map.put(AFInAppEventParameterName.LATITUDE, Double.toString(d));
        getRevenue(context, AFInAppEventType.LOCATION_COORDINATES, map);
        int i2 = registerClient + 61;
        e = i2 % 128;
        int i3 = i2 % 2;
    }

    @Override // com.appsflyer.AppsFlyerLib
    public final void logSession(Context context) throws UnsupportedEncodingException {
        int i = 2 % 2;
        int i2 = registerClient + 43;
        e = i2 % 128;
        int i3 = i2 % 2;
        getMonetizationNetwork().copydefault().getMediationNetwork("logSession", new String[0]);
        getMonetizationNetwork().copydefault().getRevenue();
        getCurrencyIso4217Code(context, AFh1qSDK.logSession);
        getRevenue(context, (String) null, (Map<String, Object>) null);
        int i4 = registerClient + 7;
        e = i4 % 128;
        int i5 = i4 % 2;
    }

    private void getCurrencyIso4217Code(Context context, AFh1qSDK aFh1qSDK) throws UnsupportedEncodingException {
        int i = 2 % 2;
        int i2 = e + 23;
        registerClient = i2 % 128;
        int i3 = i2 % 2;
        getCurrencyIso4217Code(new Object[]{this, context}, -608775197, 608775214, System.identityHashCode(this));
        AFh1oSDK aFh1oSDKComponent3 = getMonetizationNetwork().component3();
        AFh1sSDK aFh1sSDKAFAdRevenueData = AFa1mSDK.AFAdRevenueData(context);
        if (!(!aFh1oSDKComponent3.getCurrencyIso4217Code())) {
            aFh1oSDKComponent3.getCurrencyIso4217Code.put("api_name", aFh1qSDK.toString());
            aFh1oSDKComponent3.AFAdRevenueData(aFh1sSDKAFAdRevenueData);
            int i4 = registerClient + 3;
            e = i4 % 128;
            int i5 = i4 % 2;
        }
        aFh1oSDKComponent3.getMonetizationNetwork();
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x0020, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:12:0x0025, code lost:
    
        if (r8.areAllFieldsValid() != false) goto L15;
     */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x0027, code lost:
    
        com.appsflyer.AFLogger.INSTANCE.w(com.appsflyer.internal.AFh1vSDK.registerClient, "Invalid ad revenue parameters provided");
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x0030, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x003d, code lost:
    
        if (getMonetizationNetwork().AFKeystoreWrapper().getCurrencyIso4217Code() == false) goto L19;
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x003f, code lost:
    
        com.appsflyer.AFLogger.INSTANCE.w(com.appsflyer.internal.AFh1vSDK.registerClient, "SDK is stopped");
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x0048, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x0049, code lost:
    
        r1 = getMonetizationNetwork().AFKeystoreWrapper();
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x006a, code lost:
    
        if (com.appsflyer.internal.AFc1sSDK.getRevenue((java.lang.String) com.appsflyer.internal.AFg1wSDK.getCurrencyIso4217Code(new java.lang.Object[]{r1}, -1684451992, 1684451992, java.lang.System.identityHashCode(r1))) == false) goto L23;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x006c, code lost:
    
        r8 = com.appsflyer.internal.AFb1rSDK.registerClient + 83;
        com.appsflyer.internal.AFb1rSDK.e = r8 % 128;
        r8 = r8 % 2;
        equals();
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x0078, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0079, code lost:
    
        getCurrencyIso4217Code(new java.lang.Object[]{r7, new com.appsflyer.internal.AFh1nSDK(r8, r9)}, 1781271842, -1781271820, java.lang.System.identityHashCode(r7));
        r8 = com.appsflyer.internal.AFb1rSDK.e + 49;
        com.appsflyer.internal.AFb1rSDK.registerClient = r8 % 128;
        r8 = r8 % 2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x009a, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:5:0x0014, code lost:
    
        if (r7.equals == false) goto L9;
     */
    /* JADX WARN: Code restructure failed: missing block: B:8:0x0019, code lost:
    
        if (r7.equals == false) goto L9;
     */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x001b, code lost:
    
        getMediationNetwork("logAdRevenue");
     */
    @Override // com.appsflyer.AppsFlyerLib
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void logAdRevenue(com.appsflyer.AFAdRevenueData r8, java.util.Map<java.lang.String, java.lang.Object> r9) throws java.io.UnsupportedEncodingException {
        /*
            r7 = this;
            r0 = 2
            int r1 = r0 % r0
            int r1 = com.appsflyer.internal.AFb1rSDK.e
            int r1 = r1 + 9
            int r2 = r1 % 128
            com.appsflyer.internal.AFb1rSDK.registerClient = r2
            int r1 = r1 % r0
            r2 = 0
            if (r1 == 0) goto L17
            boolean r1 = r7.equals
            r3 = 41
            int r3 = r3 / r2
            if (r1 != 0) goto L21
            goto L1b
        L17:
            boolean r1 = r7.equals
            if (r1 != 0) goto L21
        L1b:
            java.lang.String r8 = "logAdRevenue"
            getMediationNetwork(r8)
            return
        L21:
            boolean r1 = r8.areAllFieldsValid()
            if (r1 != 0) goto L31
            com.appsflyer.AFLogger r8 = com.appsflyer.AFLogger.INSTANCE
            com.appsflyer.internal.AFh1vSDK r9 = com.appsflyer.internal.AFh1vSDK.AD_REVENUE
            java.lang.String r0 = "Invalid ad revenue parameters provided"
            r8.w(r9, r0)
            return
        L31:
            com.appsflyer.internal.AFd1kSDK r1 = r7.getMonetizationNetwork()
            com.appsflyer.internal.AFg1wSDK r1 = r1.AFKeystoreWrapper()
            boolean r1 = r1.getCurrencyIso4217Code()
            if (r1 == 0) goto L49
            com.appsflyer.AFLogger r8 = com.appsflyer.AFLogger.INSTANCE
            com.appsflyer.internal.AFh1vSDK r9 = com.appsflyer.internal.AFh1vSDK.AD_REVENUE
            java.lang.String r0 = "SDK is stopped"
            r8.w(r9, r0)
            return
        L49:
            com.appsflyer.internal.AFd1kSDK r1 = r7.getMonetizationNetwork()
            com.appsflyer.internal.AFg1wSDK r1 = r1.AFKeystoreWrapper()
            r3 = 1
            java.lang.Object[] r4 = new java.lang.Object[r3]
            r4[r2] = r1
            int r1 = java.lang.System.identityHashCode(r1)
            r5 = -1684451992(0xffffffff9b994d68, float:-2.536175E-22)
            r6 = 1684451992(0x6466b298, float:1.7022481E22)
            java.lang.Object r1 = com.appsflyer.internal.AFg1wSDK.getCurrencyIso4217Code(r4, r5, r6, r1)
            java.lang.String r1 = (java.lang.String) r1
            boolean r1 = com.appsflyer.internal.AFc1sSDK.getRevenue(r1)
            if (r1 == 0) goto L79
            int r8 = com.appsflyer.internal.AFb1rSDK.registerClient
            int r8 = r8 + 83
            int r9 = r8 % 128
            com.appsflyer.internal.AFb1rSDK.e = r9
            int r8 = r8 % r0
            equals()
            return
        L79:
            com.appsflyer.internal.AFh1nSDK r1 = new com.appsflyer.internal.AFh1nSDK
            r1.<init>(r8, r9)
            java.lang.Object[] r8 = new java.lang.Object[r0]
            r8[r2] = r7
            r8[r3] = r1
            int r9 = java.lang.System.identityHashCode(r7)
            r1 = 1781271842(0x6a2c0d22, float:5.1999315E25)
            r2 = -1781271820(0xffffffff95d3f2f4, float:-8.5605534E-26)
            getCurrencyIso4217Code(r8, r1, r2, r9)
            int r8 = com.appsflyer.internal.AFb1rSDK.e
            int r8 = r8 + 49
            int r9 = r8 % 128
            com.appsflyer.internal.AFb1rSDK.registerClient = r9
            int r8 = r8 % r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.appsflyer.internal.AFb1rSDK.logAdRevenue(com.appsflyer.AFAdRevenueData, java.util.Map):void");
    }

    private static /* synthetic */ Object equals(Object[] objArr) {
        AFb1rSDK aFb1rSDK = (AFb1rSDK) objArr[0];
        Context context = (Context) objArr[1];
        String str = (String) objArr[2];
        Map<String, Object> map = (Map) objArr[3];
        int i = 2 % 2;
        int i2 = registerClient + 105;
        e = i2 % 128;
        if (i2 % 2 == 0) {
            aFb1rSDK.logEvent(context, str, map, null);
            int i3 = 52 / 0;
        } else {
            aFb1rSDK.logEvent(context, str, map, null);
        }
        int i4 = registerClient + 21;
        e = i4 % 128;
        if (i4 % 2 != 0) {
            return null;
        }
        throw null;
    }

    private AFh1mSDK component3(Context context) {
        int i = 2 % 2;
        int i2 = registerClient + 81;
        e = i2 % 128;
        int i3 = i2 % 2;
        if (!(context instanceof Activity)) {
            return null;
        }
        AFh1mSDK aFh1mSDK = new AFh1mSDK((Activity) context, getMonetizationNetwork().AFLogger());
        int i4 = registerClient + 125;
        e = i4 % 128;
        if (i4 % 2 != 0) {
            return aFh1mSDK;
        }
        throw null;
    }

    private void getRevenue(Context context, String str, Map<String, Object> map) throws UnsupportedEncodingException {
        int i = 2 % 2;
        AFh1eSDK aFh1eSDK = new AFh1eSDK();
        aFh1eSDK.areAllFieldsValid = str;
        aFh1eSDK.getCurrencyIso4217Code = map;
        getRevenue(aFh1eSDK, component3(context));
        int i2 = e + 63;
        registerClient = i2 % 128;
        if (i2 % 2 != 0) {
            int i3 = 67 / 0;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x0056, code lost:
    
        if (r7 == null) goto L21;
     */
    /* JADX WARN: Code restructure failed: missing block: B:11:0x0058, code lost:
    
        r8 = com.appsflyer.internal.AFb1rSDK.registerClient + 91;
        com.appsflyer.internal.AFb1rSDK.e = r8 % 128;
        r8 = r8 % 2;
        r7.onError(41, "No dev key");
        r7 = com.appsflyer.internal.AFb1rSDK.e + 3;
        com.appsflyer.internal.AFb1rSDK.registerClient = r7 % 128;
        r7 = r7 % 2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:12:0x0071, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x0072, code lost:
    
        r8 = com.appsflyer.AppsFlyerProperties.getInstance().getReferrer(getMonetizationNetwork().getRevenue());
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x0082, code lost:
    
        if (r8 != null) goto L19;
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x0084, code lost:
    
        r8 = com.appsflyer.internal.AFb1rSDK.e + 79;
        com.appsflyer.internal.AFb1rSDK.registerClient = r8 % 128;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x008d, code lost:
    
        if ((r8 % 2) == 0) goto L18;
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x008f, code lost:
    
        r8 = 5 / 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x0091, code lost:
    
        r8 = "";
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x0093, code lost:
    
        r7.component2 = r8;
        getCurrencyIso4217Code(new java.lang.Object[]{r6, r7}, 1781271842, -1781271820, java.lang.System.identityHashCode(r6));
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x00a8, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:?, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:5:0x0031, code lost:
    
        if (((java.lang.String) com.appsflyer.internal.AFg1wSDK.getCurrencyIso4217Code(new java.lang.Object[]{r8}, -1684451992, 1684451992, java.lang.System.identityHashCode(r8))) == null) goto L9;
     */
    /* JADX WARN: Code restructure failed: missing block: B:8:0x004d, code lost:
    
        if (((java.lang.String) com.appsflyer.internal.AFg1wSDK.getCurrencyIso4217Code(new java.lang.Object[]{r8}, -1684451992, 1684451992, java.lang.System.identityHashCode(r8))) == null) goto L9;
     */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x004f, code lost:
    
        com.appsflyer.AFLogger.afWarnLog("[LogEvent/Launch] AppsFlyer's SDK cannot send any event without providing DevKey.");
        r7 = r7.getMediationNetwork;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    final void getRevenue(com.appsflyer.internal.AFa1oSDK r7, com.appsflyer.internal.AFh1mSDK r8) throws java.io.UnsupportedEncodingException {
        /*
            r6 = this;
            r0 = 2
            int r1 = r0 % r0
            int r1 = com.appsflyer.internal.AFb1rSDK.e
            int r1 = r1 + 107
            int r2 = r1 % 128
            com.appsflyer.internal.AFb1rSDK.registerClient = r2
            int r1 = r1 % r0
            r2 = 1684451992(0x6466b298, float:1.7022481E22)
            r3 = -1684451992(0xffffffff9b994d68, float:-2.536175E-22)
            r4 = 1
            r5 = 0
            if (r1 == 0) goto L34
            AFAdRevenueData(r7, r8)
            com.appsflyer.internal.AFd1kSDK r8 = r6.getMonetizationNetwork()
            com.appsflyer.internal.AFg1wSDK r8 = r8.AFKeystoreWrapper()
            java.lang.Object[] r1 = new java.lang.Object[r4]
            r1[r5] = r8
            int r8 = java.lang.System.identityHashCode(r8)
            java.lang.Object r8 = com.appsflyer.internal.AFg1wSDK.getCurrencyIso4217Code(r1, r3, r2, r8)
            java.lang.String r8 = (java.lang.String) r8
            int r1 = r5 / r5
            if (r8 != 0) goto L72
            goto L4f
        L34:
            AFAdRevenueData(r7, r8)
            com.appsflyer.internal.AFd1kSDK r8 = r6.getMonetizationNetwork()
            com.appsflyer.internal.AFg1wSDK r8 = r8.AFKeystoreWrapper()
            java.lang.Object[] r1 = new java.lang.Object[r4]
            r1[r5] = r8
            int r8 = java.lang.System.identityHashCode(r8)
            java.lang.Object r8 = com.appsflyer.internal.AFg1wSDK.getCurrencyIso4217Code(r1, r3, r2, r8)
            java.lang.String r8 = (java.lang.String) r8
            if (r8 != 0) goto L72
        L4f:
            java.lang.String r8 = "[LogEvent/Launch] AppsFlyer's SDK cannot send any event without providing DevKey."
            com.appsflyer.AFLogger.afWarnLog(r8)
            com.appsflyer.attribution.AppsFlyerRequestListener r7 = r7.getMediationNetwork
            if (r7 == 0) goto L71
            int r8 = com.appsflyer.internal.AFb1rSDK.registerClient
            int r8 = r8 + 91
            int r1 = r8 % 128
            com.appsflyer.internal.AFb1rSDK.e = r1
            int r8 = r8 % r0
            r8 = 41
            java.lang.String r1 = "No dev key"
            r7.onError(r8, r1)
            int r7 = com.appsflyer.internal.AFb1rSDK.e
            int r7 = r7 + 3
            int r8 = r7 % 128
            com.appsflyer.internal.AFb1rSDK.registerClient = r8
            int r7 = r7 % r0
        L71:
            return
        L72:
            com.appsflyer.AppsFlyerProperties r8 = com.appsflyer.AppsFlyerProperties.getInstance()
            com.appsflyer.internal.AFd1kSDK r1 = r6.getMonetizationNetwork()
            com.appsflyer.internal.AFd1rSDK r1 = r1.getRevenue()
            java.lang.String r8 = r8.getReferrer(r1)
            if (r8 != 0) goto L93
            int r8 = com.appsflyer.internal.AFb1rSDK.e
            int r8 = r8 + 79
            int r1 = r8 % 128
            com.appsflyer.internal.AFb1rSDK.registerClient = r1
            int r8 = r8 % r0
            if (r8 == 0) goto L91
            r8 = 5
            int r8 = r8 / r5
        L91:
            java.lang.String r8 = ""
        L93:
            r7.component2 = r8
            java.lang.Object[] r8 = new java.lang.Object[r0]
            r8[r5] = r6
            r8[r4] = r7
            int r7 = java.lang.System.identityHashCode(r6)
            r0 = 1781271842(0x6a2c0d22, float:5.1999315E25)
            r1 = -1781271820(0xffffffff95d3f2f4, float:-8.5605534E-26)
            getCurrencyIso4217Code(r8, r0, r1, r7)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.appsflyer.internal.AFb1rSDK.getRevenue(com.appsflyer.internal.AFa1oSDK, com.appsflyer.internal.AFh1mSDK):void");
    }

    private static void AFAdRevenueData(AFa1oSDK aFa1oSDK, AFh1mSDK aFh1mSDK) {
        int i = 2 % 2;
        if (aFh1mSDK != null) {
            int i2 = e + 17;
            registerClient = i2 % 128;
            int i3 = i2 % 2;
            aFa1oSDK.AFAdRevenueData = aFh1mSDK.getRevenue;
            aFa1oSDK.component3 = aFh1mSDK.getMonetizationNetwork;
            int i4 = registerClient + 115;
            e = i4 % 128;
            int i5 = i4 % 2;
        }
    }

    @Override // com.appsflyer.AppsFlyerLib
    public final void anonymizeUser(boolean z) {
        int i = 2 % 2;
        int i2 = registerClient + 25;
        e = i2 % 128;
        if (i2 % 2 == 0) {
            AFb1cSDK aFb1cSDKCopydefault = getMonetizationNetwork().copydefault();
            String[] strArr = new String[0];
            strArr[1] = String.valueOf(z);
            aFb1cSDKCopydefault.getMediationNetwork("anonymizeUser", strArr);
        } else {
            getMonetizationNetwork().copydefault().getMediationNetwork("anonymizeUser", String.valueOf(z));
        }
        AppsFlyerProperties.getInstance().set(AppsFlyerProperties.DEVICE_TRACKING_DISABLED, z);
    }

    @Override // com.appsflyer.AppsFlyerLib
    public final void registerConversionListener(Context context, AppsFlyerConversionListener appsFlyerConversionListener) {
        int i = 2 % 2;
        int i2 = e + 123;
        registerClient = i2 % 128;
        int i3 = i2 % 2;
        getMonetizationNetwork().copydefault().getMediationNetwork("registerConversionListener", new String[0]);
        getCurrencyIso4217Code(appsFlyerConversionListener);
        int i4 = registerClient + 123;
        e = i4 % 128;
        int i5 = i4 % 2;
    }

    private void getCurrencyIso4217Code(AppsFlyerConversionListener appsFlyerConversionListener) {
        int i = 2 % 2;
        if (appsFlyerConversionListener == null) {
            int i2 = registerClient + 33;
            e = i2 % 128;
            int i3 = i2 % 2;
            return;
        }
        this.getMonetizationNetwork = appsFlyerConversionListener;
        int i4 = e + 67;
        registerClient = i4 % 128;
        if (i4 % 2 == 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    @Override // com.appsflyer.AppsFlyerLib
    public final void unregisterConversionListener() {
        int i = 2 % 2;
        int i2 = e + 97;
        registerClient = i2 % 128;
        if (i2 % 2 != 0) {
            getMonetizationNetwork().copydefault().getMediationNetwork("unregisterConversionListener", new String[1]);
        } else {
            getMonetizationNetwork().copydefault().getMediationNetwork("unregisterConversionListener", new String[0]);
        }
        this.getMonetizationNetwork = null;
        int i3 = e + 47;
        registerClient = i3 % 128;
        int i4 = i3 % 2;
    }

    @Override // com.appsflyer.AppsFlyerLib
    public final void registerValidatorListener(Context context, AppsFlyerInAppPurchaseValidatorListener appsFlyerInAppPurchaseValidatorListener) {
        int i = 2 % 2;
        int i2 = e + 117;
        registerClient = i2 % 128;
        int i3 = i2 % 2;
        getMonetizationNetwork().copydefault().getMediationNetwork("registerValidatorListener", new String[0]);
        AFLogger.afDebugLog("registerValidatorListener called");
        if (appsFlyerInAppPurchaseValidatorListener == null) {
            AFLogger.afDebugLog("registerValidatorListener null listener");
            int i4 = e + 113;
            registerClient = i4 % 128;
            int i5 = i4 % 2;
            return;
        }
        getMediationNetwork = appsFlyerInAppPurchaseValidatorListener;
        int i6 = registerClient + 103;
        e = i6 % 128;
        if (i6 % 2 == 0) {
            throw null;
        }
    }

    private void getMonetizationNetwork(Context context, String str) throws UnsupportedEncodingException {
        int i = 2 % 2;
        AFh1iSDK aFh1iSDK = new AFh1iSDK();
        getCurrencyIso4217Code(new Object[]{this, context}, -608775197, 608775214, System.identityHashCode(this));
        aFh1iSDK.areAllFieldsValid = null;
        aFh1iSDK.getCurrencyIso4217Code = null;
        aFh1iSDK.component2 = str;
        aFh1iSDK.AFAdRevenueData = null;
        getCurrencyIso4217Code(new Object[]{this, aFh1iSDK}, 1781271842, -1781271820, System.identityHashCode(this));
        int i2 = registerClient + 11;
        e = i2 % 128;
        int i3 = i2 % 2;
    }

    /* JADX WARN: Code restructure failed: missing block: B:12:0x007b, code lost:
    
        if (isStopped() == false) goto L13;
     */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x007d, code lost:
    
        com.appsflyer.AFLogger.afInfoLog(java.lang.String.format(java.util.Locale.US, "Last Launch attempt: %s;\nLast successful Launch event: %s;\nThis launch is blocked: %s ms < %s ms", r4, r3, java.lang.Long.valueOf(r1), java.lang.Long.valueOf(r13.copydefault)));
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x009d, code lost:
    
        return true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x0074, code lost:
    
        if (isStopped() == false) goto L13;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private boolean component3() {
        /*
            Method dump skipped, instructions count: 230
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.appsflyer.internal.AFb1rSDK.component3():boolean");
    }

    private void getMonetizationNetwork(String str) {
        int i = 2 % 2;
        AFa1oSDK mediationNetwork = new AFh1jSDK().getMediationNetwork(getMonetizationNetwork().getMediationNetwork().getRevenue.getMediationNetwork("appsFlyerCount", 0));
        mediationNetwork.component2 = str;
        if (str != null) {
            int i2 = e + 45;
            registerClient = i2 % 128;
            int i3 = i2 % 2;
            if (str.length() <= 5 || !getMonetizationNetwork().equals().getMediationNetwork(mediationNetwork)) {
                return;
            }
            AFj1cSDK.getMonetizationNetwork(getMonetizationNetwork().AFAdRevenueData(), new AFa1tSDK(mediationNetwork), 5L, TimeUnit.MILLISECONDS);
            int i4 = registerClient + 53;
            e = i4 % 128;
            int i5 = i4 % 2;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x0052, code lost:
    
        if (r2.length() == 0) goto L57;
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x005a, code lost:
    
        if (r2.length() == 0) goto L57;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x005e, code lost:
    
        r2 = getMonetizationNetwork(r1);
        com.appsflyer.AppsFlyerProperties.getInstance().saveProperties(r2);
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x0075, code lost:
    
        if (getMonetizationNetwork().AFKeystoreWrapper().getCurrencyIso4217Code() != false) goto L19;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x0077, code lost:
    
        r4 = new java.lang.StringBuilder("sendWithEvent from activity: ");
        r4.append(r1.getClass().getName());
        com.appsflyer.AFLogger.afInfoLog(r4.toString());
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x0090, code lost:
    
        r1 = r12.getRevenue();
        r4 = getMonetizationNetwork(r12);
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x009d, code lost:
    
        if ((!isStopped()) == false) goto L22;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x009f, code lost:
    
        com.appsflyer.AFLogger.afInfoLog("AppsFlyerLib.sendWithEvent");
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x00a4, code lost:
    
        r2 = getMediationNetwork(r2, false);
        r6 = new com.appsflyer.internal.AFj1jSDK(getMonetizationNetwork().getMediationNetwork());
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r12, "");
        r7 = r12.getRevenue();
        r8 = r12 instanceof com.appsflyer.internal.AFh1nSDK;
        r9 = r12 instanceof com.appsflyer.internal.AFh1jSDK;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x00c4, code lost:
    
        if ((r12 instanceof com.appsflyer.internal.AFh1lSDK) == false) goto L25;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x00c7, code lost:
    
        if (r9 == false) goto L27;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x00c9, code lost:
    
        r7 = r6.AFAdRevenueData.getMonetizationNetwork(com.appsflyer.internal.AFj1jSDK.getMonetizationNetwork);
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x00d2, code lost:
    
        if (r8 == true) goto L34;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x00d4, code lost:
    
        if (r7 == false) goto L33;
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x00d6, code lost:
    
        r7 = com.appsflyer.internal.AFb1rSDK.registerClient + 65;
        com.appsflyer.internal.AFb1rSDK.e = r7 % 128;
        r7 = r7 % 2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x00e9, code lost:
    
        if (r6.getRevenue.getRevenue.getMediationNetwork("appsFlyerCount", 0) >= 2) goto L32;
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x00eb, code lost:
    
        r7 = r6.AFAdRevenueData.getMonetizationNetwork(com.appsflyer.internal.AFj1jSDK.getMediationNetwork);
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x00f4, code lost:
    
        r7 = r6.AFAdRevenueData.getMonetizationNetwork(com.appsflyer.internal.AFj1jSDK.areAllFieldsValid);
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x00fd, code lost:
    
        r7 = r6.AFAdRevenueData.getMonetizationNetwork(com.appsflyer.internal.AFj1jSDK.component1);
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x0106, code lost:
    
        r7 = r6.AFAdRevenueData.getMonetizationNetwork(com.appsflyer.internal.AFj1jSDK.getCurrencyIso4217Code);
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x010e, code lost:
    
        r6 = r6.getRevenue(com.appsflyer.internal.AFj1jSDK.getMonetizationNetwork(r6.getMediationNetwork(r7), r8));
        getCurrencyIso4217Code(new java.lang.Object[]{r11, r4}, -1216379940, 1216379960, java.lang.System.identityHashCode(r11));
        r7 = new com.appsflyer.internal.AFc1tSDK(getMonetizationNetwork(), r12.getRevenue(r6).getRevenue(r4).getMediationNetwork(r2), getMonetizationNetwork().unregisterClient().getCurrencyIso4217Code());
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x014e, code lost:
    
        if (r1 == false) goto L50;
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x0150, code lost:
    
        r12 = component2();
        r1 = r12.length;
        r2 = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x0156, code lost:
    
        if (r5 >= r1) goto L65;
     */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x0158, code lost:
    
        r4 = r12[r5];
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x015e, code lost:
    
        if (r4.component2 != com.appsflyer.internal.AFj1sSDK.AFa1zSDK.STARTED) goto L67;
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x0160, code lost:
    
        r2 = new java.lang.StringBuilder("Failed to get ");
        r2.append(r4.getMonetizationNetwork);
        r2.append(" referrer, wait ...");
        com.appsflyer.AFLogger.afDebugLog(r2.toString());
        r2 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x0179, code lost:
    
        r5 = r5 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x0188, code lost:
    
        if (getMonetizationNetwork().unregisterClient().getMonetizationNetwork() == false) goto L46;
     */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x018a, code lost:
    
        r12 = com.appsflyer.internal.AFb1rSDK.e + 73;
        com.appsflyer.internal.AFb1rSDK.registerClient = r12 % 128;
        r12 = r12 % 2;
        com.appsflyer.AFLogger.afDebugLog("fetching Facebook deferred AppLink data, wait ...");
        r2 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:47:0x01a5, code lost:
    
        if (getMonetizationNetwork().AFKeystoreWrapper().getMonetizationNetwork() == false) goto L49;
     */
    /* JADX WARN: Code restructure failed: missing block: B:48:0x01a7, code lost:
    
        r12 = com.appsflyer.internal.AFb1rSDK.e + 89;
        com.appsflyer.internal.AFb1rSDK.registerClient = r12 % 128;
        r12 = r12 % 2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:49:0x01b1, code lost:
    
        r3 = r2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:50:0x01b3, code lost:
    
        r3 = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:51:0x01b4, code lost:
    
        r12 = getMonetizationNetwork().AFAdRevenueData();
     */
    /* JADX WARN: Code restructure failed: missing block: B:52:0x01bc, code lost:
    
        if (r3 == false) goto L54;
     */
    /* JADX WARN: Code restructure failed: missing block: B:53:0x01be, code lost:
    
        r0 = 500;
     */
    /* JADX WARN: Code restructure failed: missing block: B:54:0x01c1, code lost:
    
        r0 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:55:0x01c3, code lost:
    
        com.appsflyer.internal.AFj1cSDK.getMonetizationNetwork(r12, r7, r0, java.util.concurrent.TimeUnit.MILLISECONDS);
     */
    /* JADX WARN: Code restructure failed: missing block: B:56:0x01c8, code lost:
    
        return;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    final void getRevenue(com.appsflyer.internal.AFa1oSDK r12) throws java.io.UnsupportedEncodingException {
        /*
            Method dump skipped, instructions count: 491
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.appsflyer.internal.AFb1rSDK.getRevenue(com.appsflyer.internal.AFa1oSDK):void");
    }

    private static /* synthetic */ Object copydefault(Object[] objArr) {
        AFb1rSDK aFb1rSDK = (AFb1rSDK) objArr[0];
        Map map = (Map) objArr[1];
        int i = 2 % 2;
        int i2 = e + 39;
        registerClient = i2 % 128;
        int i3 = i2 % 2;
        if (!AppsFlyerProperties.getInstance().getBoolean(AppsFlyerProperties.COLLECT_ANDROID_ID_FORCE_BY_USER, false)) {
            int i4 = e + 11;
            registerClient = i4 % 128;
            if (i4 % 2 == 0 ? !AppsFlyerProperties.getInstance().getBoolean(AppsFlyerProperties.COLLECT_IMEI_FORCE_BY_USER, false) : !AppsFlyerProperties.getInstance().getBoolean(AppsFlyerProperties.COLLECT_IMEI_FORCE_BY_USER, true)) {
                int i5 = e + 125;
                registerClient = i5 % 128;
                int i6 = i5 % 2;
                if (map.get("advertiserId") != null) {
                    try {
                        if (AFc1sSDK.getRevenue(aFb1rSDK.getMonetizationNetwork().e().getRevenue) && map.remove("android_id") != null) {
                            AFLogger.afInfoLog("validateGaidAndIMEI :: removing: android_id");
                        }
                        if (AFc1sSDK.getRevenue(aFb1rSDK.getMonetizationNetwork().AFKeystoreWrapper().getRevenue()) && map.remove("imei") != null) {
                            AFLogger.afInfoLog("validateGaidAndIMEI :: removing: imei");
                        }
                        return null;
                    } catch (Exception e2) {
                        AFLogger.afErrorLog("failed to remove IMEI or AndroidID key from params; ", e2);
                    }
                }
            }
        }
        return null;
    }

    final Map<String, Object> getMonetizationNetwork(AFa1oSDK aFa1oSDK) throws UnsupportedEncodingException {
        String str;
        int i = 2 % 2;
        Context context = getMonetizationNetwork().values().AFAdRevenueData;
        AFd1rSDK monetizationNetwork = getMonetizationNetwork(context);
        AFg1kSDK aFg1kSDKComponent1 = getMonetizationNetwork().component1();
        boolean currencyIso4217Code = getMonetizationNetwork().AFKeystoreWrapper().getCurrencyIso4217Code();
        boolean revenue = aFa1oSDK.getRevenue();
        Map<String, Object> map = aFa1oSDK.getRevenue;
        long time = new Date().getTime();
        boolean z = false;
        Object[] objArr = new Object[1];
        a(null, "\u0089\u0086\u0081\u0084\u0088\u0087\u0086\u0085\u0084\u0083\u0082\u0081", null, 127 - Color.blue(0), objArr);
        map.put(((String) objArr[0]).intern(), Long.toString(time));
        try {
            if (currencyIso4217Code) {
                AFLogger.INSTANCE.i(AFh1vSDK.GENERAL, "SDK Reporting has been stopped", true);
            } else {
                AFLogger aFLogger = AFLogger.INSTANCE;
                AFh1vSDK aFh1vSDK = AFh1vSDK.GENERAL;
                StringBuilder sb = new StringBuilder("******* sendTrackingWithEvent: ");
                if (!(!revenue)) {
                    int i2 = e + 117;
                    registerClient = i2 % 128;
                    if (i2 % 2 != 0) {
                        int i3 = 40 / 0;
                    }
                    str = "Launch";
                } else {
                    str = aFa1oSDK.areAllFieldsValid;
                }
                sb.append(str);
                aFLogger.i(aFh1vSDK, sb.toString(), true);
            }
            getCurrencyIso4217Code(new Object[]{context}, 2054602482, -2054602479, (int) System.currentTimeMillis());
            int mediationNetwork = getMediationNetwork(monetizationNetwork, revenue);
            if (aFa1oSDK.areAllFieldsValid != null) {
                int i4 = registerClient + 125;
                e = i4 % 128;
                int i5 = i4 % 2;
                z = true;
            }
            int currencyIso4217Code2 = getCurrencyIso4217Code(monetizationNetwork, z);
            if (revenue && mediationNetwork == 1) {
                AppsFlyerProperties.getInstance().getMonetizationNetwork = true;
            }
            aFg1kSDKComponent1.getCurrencyIso4217Code(map, mediationNetwork, currencyIso4217Code2);
        } catch (Throwable th) {
            AFLogger.INSTANCE.e(AFh1vSDK.GENERAL, "Error while preparing to send event", th, true, true, true);
        }
        return map;
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0058 A[Catch: Exception -> 0x0094, TRY_ENTER, TryCatch #1 {Exception -> 0x0094, blocks: (B:4:0x0016, B:11:0x0058, B:12:0x0060, B:13:0x0067, B:16:0x006a, B:18:0x0072, B:19:0x007b, B:21:0x0081, B:24:0x008a, B:7:0x0031), top: B:31:0x0014 }] */
    /* JADX WARN: Removed duplicated region for block: B:12:0x0060 A[Catch: Exception -> 0x0094, TRY_LEAVE, TryCatch #1 {Exception -> 0x0094, blocks: (B:4:0x0016, B:11:0x0058, B:12:0x0060, B:13:0x0067, B:16:0x006a, B:18:0x0072, B:19:0x007b, B:21:0x0081, B:24:0x008a, B:7:0x0031), top: B:31:0x0014 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private static /* synthetic */ java.lang.Object getMediationNetwork(java.lang.Object[] r5) {
        /*
            r0 = 0
            r5 = r5[r0]
            android.content.Context r5 = (android.content.Context) r5
            r0 = 2
            int r1 = r0 % r0
            int r1 = com.appsflyer.internal.AFb1rSDK.registerClient
            int r1 = r1 + 55
            int r2 = r1 % 128
            com.appsflyer.internal.AFb1rSDK.e = r2
            int r1 = r1 % r0
            java.lang.String r2 = "android.permission.INTERNET"
            r3 = 0
            if (r1 != 0) goto L31
            android.content.pm.PackageManager r1 = r5.getPackageManager()     // Catch: java.lang.Exception -> L94
            java.lang.String r5 = r5.getPackageName()     // Catch: java.lang.Exception -> L94
            r4 = 11102(0x2b5e, float:1.5557E-41)
            android.content.pm.PackageInfo r5 = r1.getPackageInfo(r5, r4)     // Catch: java.lang.Exception -> L94
            java.lang.String[] r5 = r5.requestedPermissions     // Catch: java.lang.Exception -> L94
            java.util.List r5 = java.util.Arrays.asList(r5)     // Catch: java.lang.Exception -> L94
            boolean r1 = r5.contains(r2)     // Catch: java.lang.Exception -> L94
            if (r1 != 0) goto L6a
            goto L4b
        L31:
            android.content.pm.PackageManager r1 = r5.getPackageManager()     // Catch: java.lang.Exception -> L94
            java.lang.String r5 = r5.getPackageName()     // Catch: java.lang.Exception -> L94
            r4 = 4096(0x1000, float:5.74E-42)
            android.content.pm.PackageInfo r5 = r1.getPackageInfo(r5, r4)     // Catch: java.lang.Exception -> L94
            java.lang.String[] r5 = r5.requestedPermissions     // Catch: java.lang.Exception -> L94
            java.util.List r5 = java.util.Arrays.asList(r5)     // Catch: java.lang.Exception -> L94
            boolean r1 = r5.contains(r2)     // Catch: java.lang.Exception -> L94
            if (r1 != 0) goto L6a
        L4b:
            int r1 = com.appsflyer.internal.AFb1rSDK.registerClient
            int r1 = r1 + 73
            int r2 = r1 % 128
            com.appsflyer.internal.AFb1rSDK.e = r2
            int r1 = r1 % r0
            java.lang.String r0 = "Permission android.permission.INTERNET is missing in the AndroidManifest.xml"
            if (r1 == 0) goto L60
            com.appsflyer.AFLogger r1 = com.appsflyer.AFLogger.INSTANCE     // Catch: java.lang.Exception -> L94
            com.appsflyer.internal.AFh1vSDK r2 = com.appsflyer.internal.AFh1vSDK.GENERAL     // Catch: java.lang.Exception -> L94
            r1.w(r2, r0)     // Catch: java.lang.Exception -> L94
            goto L6a
        L60:
            com.appsflyer.AFLogger r5 = com.appsflyer.AFLogger.INSTANCE     // Catch: java.lang.Exception -> L94
            com.appsflyer.internal.AFh1vSDK r1 = com.appsflyer.internal.AFh1vSDK.GENERAL     // Catch: java.lang.Exception -> L94
            r5.w(r1, r0)     // Catch: java.lang.Exception -> L94
            throw r3     // Catch: java.lang.Throwable -> L68 java.lang.Exception -> L94
        L68:
            r5 = move-exception
            throw r5
        L6a:
            java.lang.String r0 = "android.permission.ACCESS_NETWORK_STATE"
            boolean r0 = r5.contains(r0)     // Catch: java.lang.Exception -> L94
            if (r0 != 0) goto L7b
            com.appsflyer.AFLogger r0 = com.appsflyer.AFLogger.INSTANCE     // Catch: java.lang.Exception -> L94
            com.appsflyer.internal.AFh1vSDK r1 = com.appsflyer.internal.AFh1vSDK.GENERAL     // Catch: java.lang.Exception -> L94
            java.lang.String r2 = "Permission android.permission.ACCESS_NETWORK_STATE is missing in the AndroidManifest.xml"
            r0.w(r1, r2)     // Catch: java.lang.Exception -> L94
        L7b:
            int r0 = android.os.Build.VERSION.SDK_INT     // Catch: java.lang.Exception -> L94
            r1 = 32
            if (r0 <= r1) goto L93
            java.lang.String r0 = "com.google.android.gms.permission.AD_ID"
            boolean r5 = r5.contains(r0)     // Catch: java.lang.Exception -> L94
            if (r5 == 0) goto L8a
            goto L93
        L8a:
            com.appsflyer.AFLogger r5 = com.appsflyer.AFLogger.INSTANCE     // Catch: java.lang.Exception -> L94
            com.appsflyer.internal.AFh1vSDK r0 = com.appsflyer.internal.AFh1vSDK.GENERAL     // Catch: java.lang.Exception -> L94
            java.lang.String r1 = "Permission com.google.android.gms.permission.AD_ID is missing in the AndroidManifest.xml"
            r5.w(r0, r1)     // Catch: java.lang.Exception -> L94
        L93:
            return r3
        L94:
            r5 = move-exception
            com.appsflyer.AFLogger r0 = com.appsflyer.AFLogger.INSTANCE
            com.appsflyer.internal.AFh1vSDK r1 = com.appsflyer.internal.AFh1vSDK.GENERAL
            java.lang.String r2 = "Exception while validation permissions. "
            r0.e(r1, r2, r5)
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.appsflyer.internal.AFb1rSDK.getMediationNetwork(java.lang.Object[]):java.lang.Object");
    }

    public static Map<String, Object> getCurrencyIso4217Code(Map<String, Object> map) {
        Map<String, Object> map2;
        int i = 2 % 2;
        int i2 = registerClient + 91;
        e = i2 % 128;
        int i3 = i2 % 2;
        if (map.containsKey("meta")) {
            map2 = (Map) map.get("meta");
        } else {
            HashMap map3 = new HashMap();
            map.put("meta", map3);
            map2 = map3;
        }
        int i4 = registerClient + 97;
        e = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 35 / 0;
        }
        return map2;
    }

    private static String getCurrencyIso4217Code(Activity activity) {
        Intent intent;
        int i = 2 % 2;
        int i2 = e + 13;
        registerClient = i2 % 128;
        int i3 = i2 % 2;
        String string = null;
        if (activity != null && (intent = activity.getIntent()) != null) {
            try {
                Bundle extras = intent.getExtras();
                if (extras != null) {
                    int i4 = registerClient + 75;
                    e = i4 % 128;
                    int i5 = i4 % 2;
                    string = extras.getString("af");
                    if (string != null) {
                        int i6 = registerClient + 97;
                        e = i6 % 128;
                        int i7 = i6 % 2;
                        AFLogger.INSTANCE.w(AFh1vSDK.ENGAGEMENT, "Push Notification received af payload = ".concat(String.valueOf(string)));
                        extras.remove("af");
                        activity.setIntent(intent.putExtras(extras));
                    }
                }
            } catch (Throwable th) {
                AFLogger.INSTANCE.e(AFh1vSDK.ENGAGEMENT, th.getMessage(), th);
            }
        }
        return string;
    }

    public static boolean getRevenue(Context context) throws PackageManager.NameNotFoundException {
        int i = 2 % 2;
        int i2 = e + 49;
        registerClient = i2 % 128;
        int i3 = i2 % 2;
        try {
            if (GoogleApiAvailability.getInstance().isGooglePlayServicesAvailable(context) == 0) {
                int i4 = registerClient;
                int i5 = i4 + 51;
                e = i5 % 128;
                int i6 = i5 % 2;
                int i7 = i4 + 79;
                e = i7 % 128;
                if (i7 % 2 == 0) {
                    int i8 = 46 / 0;
                }
                return true;
            }
        } catch (Throwable th) {
            AFLogger.afErrorLog("WARNING:  Google play services is unavailable. ", th);
        }
        try {
            context.getPackageManager().getPackageInfo("com.google.android.gms", 0);
            int i9 = e + 87;
            registerClient = i9 % 128;
            if (i9 % 2 == 0) {
                return true;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        } catch (PackageManager.NameNotFoundException e2) {
            AFLogger.INSTANCE.e(AFh1vSDK.GENERAL, "WARNING:  Google Play Services is unavailable. ", e2);
            return false;
        }
    }

    private String AFAdRevenueData(Context context, String str) throws UnsupportedEncodingException {
        int i = 2 % 2;
        if (context != null) {
            getCurrencyIso4217Code(new Object[]{this, context}, -608775197, 608775214, System.identityHashCode(this));
            return getMonetizationNetwork().getMediationNetwork().getRevenue(str);
        }
        int i2 = registerClient + 65;
        int i3 = i2 % 128;
        e = i3;
        int i4 = i2 % 2;
        int i5 = i3 + 51;
        registerClient = i5 % 128;
        if (i5 % 2 == 0) {
            return null;
        }
        throw null;
    }

    @Override // com.appsflyer.AppsFlyerLib
    public final void setPreinstallAttribution(String str, String str2, String str3) throws JSONException {
        int i = 2 % 2;
        AFLogger.afDebugLog("setPreinstallAttribution API called");
        JSONObject jSONObject = new JSONObject();
        if (str != null) {
            try {
                jSONObject.put("pid", str);
                int i2 = e + 73;
                registerClient = i2 % 128;
                int i3 = i2 % 2;
            } catch (JSONException e2) {
                AFLogger.afErrorLog(e2.getMessage(), e2);
            }
        }
        if (str2 != null) {
            int i4 = registerClient + 119;
            e = i4 % 128;
            int i5 = i4 % 2;
            jSONObject.put("c", str2);
        }
        if (str3 != null) {
            int i6 = registerClient + 103;
            e = i6 % 128;
            int i7 = i6 % 2;
            jSONObject.put("af_siteid", str3);
        }
        if (jSONObject.has("pid")) {
            getMediationNetwork("preInstallName", jSONObject.toString());
        } else {
            AFLogger.afWarnLog("Cannot set preinstall attribution data without a media source");
        }
    }

    private static void AFAdRevenueData(String str) {
        int i = 2 % 2;
        try {
            if (!new JSONObject(str).has("pid")) {
                AFLogger.afWarnLog("Cannot set preinstall attribution data without a media source");
                return;
            }
            int i2 = registerClient + 117;
            e = i2 % 128;
            int i3 = i2 % 2;
            getMediationNetwork("preInstallName", str);
            int i4 = registerClient + 65;
            e = i4 % 128;
            int i5 = i4 % 2;
        } catch (JSONException e2) {
            AFLogger.afErrorLog("Error parsing JSON for preinstall", e2);
        }
    }

    private static /* synthetic */ Object areAllFieldsValid(Object[] objArr) {
        AFb1rSDK aFb1rSDK = (AFb1rSDK) objArr[0];
        int i = 2 % 2;
        int i2 = registerClient + 101;
        e = i2 % 128;
        int i3 = i2 % 2;
        if (AFf1mSDK.component4()) {
            return null;
        }
        AFd1kSDK monetizationNetwork = aFb1rSDK.getMonetizationNetwork();
        AFe1aSDK aFe1aSDKCopy = monetizationNetwork.copy();
        aFe1aSDKCopy.AFAdRevenueData.execute(aFe1aSDKCopy.new AnonymousClass2(new AFf1mSDK(monetizationNetwork)));
        int i4 = e + 113;
        registerClient = i4 % 128;
        if (i4 % 2 == 0) {
            return null;
        }
        throw null;
    }

    @Override // com.appsflyer.AppsFlyerLib
    public final boolean isPreInstalledApp(Context context) throws UnsupportedEncodingException {
        int i = 2 % 2;
        int i2 = e + 25;
        registerClient = i2 % 128;
        int i3 = i2 % 2;
        getCurrencyIso4217Code(new Object[]{this, context}, -608775197, 608775214, System.identityHashCode(this));
        getMonetizationNetwork().getMediationNetwork();
        boolean monetizationNetwork = AFd1qSDK.getMonetizationNetwork(context);
        int i4 = e + 103;
        registerClient = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 40 / 0;
        }
        return monetizationNetwork;
    }

    public static String getMonetizationNetwork(AFd1rSDK aFd1rSDK, String str) {
        int i = 2 % 2;
        int i2 = registerClient + 59;
        e = i2 % 128;
        Object obj = null;
        if (i2 % 2 != 0) {
            String monetizationNetwork = aFd1rSDK.getMonetizationNetwork("CACHED_CHANNEL", (String) null);
            if (monetizationNetwork == null) {
                aFd1rSDK.AFAdRevenueData("CACHED_CHANNEL", str);
                return str;
            }
            int i3 = registerClient + 103;
            e = i3 % 128;
            if (i3 % 2 != 0) {
                return monetizationNetwork;
            }
            throw null;
        }
        aFd1rSDK.getMonetizationNetwork("CACHED_CHANNEL", (String) null);
        obj.hashCode();
        throw null;
    }

    @Override // com.appsflyer.AppsFlyerLib
    public final String getAttributionId(Context context) throws UnsupportedEncodingException {
        int i = 2 % 2;
        int i2 = e + 55;
        registerClient = i2 % 128;
        int i3 = i2 % 2;
        getCurrencyIso4217Code(new Object[]{this, context}, -608775197, 608775214, System.identityHashCode(this));
        String strAFAdRevenueData = getMonetizationNetwork().getMediationNetwork().AFAdRevenueData(context);
        int i4 = e + 79;
        registerClient = i4 % 128;
        int i5 = i4 % 2;
        return strAFAdRevenueData;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v11, types: [android.os.StrictMode$ThreadPolicy] */
    /* JADX WARN: Type inference failed for: r2v13 */
    /* JADX WARN: Type inference failed for: r2v14 */
    /* JADX WARN: Type inference failed for: r2v8, types: [int] */
    public static synchronized SharedPreferences h_(Context context) {
        int i = 2 % 2;
        int i2 = e + 1;
        registerClient = i2 % 128;
        int i3 = i2 % 2;
        if (getRevenue().hashCode == null) {
            int i4 = registerClient + 47;
            e = i4 % 128;
            StrictMode.ThreadPolicy threadPolicy = i4 % 2;
            try {
                if (threadPolicy == 0) {
                    StrictMode.ThreadPolicy threadPolicyAllowThreadDiskReads = StrictMode.allowThreadDiskReads();
                    getRevenue().hashCode = context.getApplicationContext().getSharedPreferences("appsflyer-data", 0);
                    threadPolicy = threadPolicyAllowThreadDiskReads;
                } else {
                    StrictMode.ThreadPolicy threadPolicyAllowThreadDiskReads2 = StrictMode.allowThreadDiskReads();
                    getRevenue().hashCode = context.getApplicationContext().getSharedPreferences("appsflyer-data", 0);
                    threadPolicy = threadPolicyAllowThreadDiskReads2;
                }
                StrictMode.setThreadPolicy(threadPolicy);
            } catch (Throwable th) {
                StrictMode.setThreadPolicy(threadPolicy);
                throw th;
            }
        }
        return getRevenue().hashCode;
    }

    public final AFd1rSDK getMonetizationNetwork(Context context) {
        int i = 2 % 2;
        int i2 = registerClient + 63;
        e = i2 % 128;
        if (i2 % 2 != 0) {
            getCurrencyIso4217Code(new Object[]{this, context}, -608775197, 608775214, System.identityHashCode(this));
            AFd1rSDK revenue = getMonetizationNetwork().getRevenue();
            int i3 = registerClient + 111;
            e = i3 % 128;
            int i4 = i3 % 2;
            return revenue;
        }
        getCurrencyIso4217Code(new Object[]{this, context}, -608775197, 608775214, System.identityHashCode(this));
        getMonetizationNetwork().getRevenue();
        throw null;
    }

    public static int getMediationNetwork(AFd1rSDK aFd1rSDK, boolean z) {
        int i = 2 % 2;
        int i2 = registerClient + 51;
        e = i2 % 128;
        int i3 = i2 % 2;
        int revenue = getRevenue(aFd1rSDK, "appsFlyerCount", z);
        int i4 = e + 9;
        registerClient = i4 % 128;
        int i5 = i4 % 2;
        return revenue;
    }

    private static int getCurrencyIso4217Code(AFd1rSDK aFd1rSDK, boolean z) {
        int i = 2 % 2;
        int i2 = registerClient + 43;
        e = i2 % 128;
        if (i2 % 2 == 0) {
            getRevenue(aFd1rSDK, "appsFlyerInAppEventCount", z);
            throw null;
        }
        int revenue = getRevenue(aFd1rSDK, "appsFlyerInAppEventCount", z);
        int i3 = e + 97;
        registerClient = i3 % 128;
        int i4 = i3 % 2;
        return revenue;
    }

    private static int getRevenue(AFd1rSDK aFd1rSDK, String str, boolean z) {
        int i = 2 % 2;
        int i2 = registerClient + 33;
        e = i2 % 128;
        int i3 = i2 % 2;
        int mediationNetwork = aFd1rSDK.getMediationNetwork(str, 0);
        if (!z) {
            return mediationNetwork;
        }
        int i4 = e + 57;
        registerClient = i4 % 128;
        int i5 = i4 % 2;
        int i6 = mediationNetwork + 1;
        aFd1rSDK.AFAdRevenueData(str, i6);
        return i6;
    }

    @Override // com.appsflyer.AppsFlyerLib
    public final String getAppsFlyerUID(Context context) throws UnsupportedEncodingException {
        int i = 2 % 2;
        getMonetizationNetwork().copydefault().getMediationNetwork("getAppsFlyerUID", new String[0]);
        if (context != null) {
            getCurrencyIso4217Code(new Object[]{this, context}, -608775197, 608775214, System.identityHashCode(this));
            AFd1qSDK mediationNetwork = getMonetizationNetwork().getMediationNetwork();
            return AFb1iSDK.getCurrencyIso4217Code(mediationNetwork.getMonetizationNetwork, mediationNetwork.getRevenue);
        }
        int i2 = e + 93;
        int i3 = i2 % 128;
        registerClient = i3;
        int i4 = i2 % 2;
        int i5 = i3 + 115;
        e = i5 % 128;
        Object obj = null;
        if (i5 % 2 != 0) {
            return null;
        }
        obj.hashCode();
        throw null;
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x00a4  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x00e5  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private static /* synthetic */ java.lang.Object getMonetizationNetwork(java.lang.Object[] r19) {
        /*
            Method dump skipped, instructions count: 248
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.appsflyer.internal.AFb1rSDK.getMonetizationNetwork(java.lang.Object[]):java.lang.Object");
    }

    @Override // com.appsflyer.AppsFlyerLib
    @Deprecated
    public final boolean isStopped() {
        int i = 2 % 2;
        int i2 = e + 97;
        registerClient = i2 % 128;
        int i3 = i2 % 2;
        boolean currencyIso4217Code = getMonetizationNetwork().AFKeystoreWrapper().getCurrencyIso4217Code();
        int i4 = registerClient + 97;
        e = i4 % 128;
        if (i4 % 2 != 0) {
            return currencyIso4217Code;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    @Override // com.appsflyer.AppsFlyerLib
    public final void setLogLevel(AFLogger.LogLevel logLevel) {
        int i = 2 % 2;
        if (logLevel.getLevel() > AFLogger.LogLevel.NONE.getLevel()) {
            int i2 = e;
            int i3 = i2 + 73;
            registerClient = i3 % 128;
            z = i3 % 2 == 0;
            int i4 = i2 + 99;
            registerClient = i4 % 128;
            int i5 = i4 % 2;
        }
        getMonetizationNetwork().copydefault().getMediationNetwork("log", String.valueOf(z));
        AppsFlyerProperties.getInstance().set("logLevel", logLevel.getLevel());
        if (!z) {
            getMonetizationNetwork().i().AFAdRevenueData();
            int i6 = registerClient + 5;
            e = i6 % 128;
            int i7 = i6 % 2;
            return;
        }
        getMonetizationNetwork().i().component1();
    }

    @Override // com.appsflyer.AppsFlyerLib
    public final void setHost(String str, String str2) {
        String strTrim;
        int i = 2 % 2;
        int i2 = e + 83;
        registerClient = i2 % 128;
        int i3 = i2 % 2;
        if (AFc1sSDK.getMonetizationNetwork(str2)) {
            AFLogger.afWarnLog("hostname was empty or null - call for setHost is skipped");
            return;
        }
        int i4 = e + 69;
        registerClient = i4 % 128;
        if (i4 % 2 != 0) {
            throw null;
        }
        if (str != null) {
            strTrim = str.trim();
            int i5 = e + 31;
            registerClient = i5 % 128;
            int i6 = i5 % 2;
        } else {
            strTrim = "";
        }
        AFe1iSDK.getMonetizationNetwork(new AFe1hSDK(strTrim, str2.trim()));
        int i7 = e + 23;
        registerClient = i7 % 128;
        if (i7 % 2 != 0) {
            throw null;
        }
    }

    @Override // com.appsflyer.AppsFlyerLib
    public final String getHostName() {
        int i = 2 % 2;
        int i2 = registerClient + 65;
        e = i2 % 128;
        int i3 = i2 % 2;
        String strAFAdRevenueData = getMonetizationNetwork().AFInAppEventType().AFAdRevenueData();
        int i4 = registerClient + 89;
        e = i4 % 128;
        int i5 = i4 % 2;
        return strAFAdRevenueData;
    }

    @Override // com.appsflyer.AppsFlyerLib
    public final String getHostPrefix() {
        int i = 2 % 2;
        int i2 = registerClient + 117;
        e = i2 % 128;
        int i3 = i2 % 2;
        AFe1iSDK aFe1iSDKAFInAppEventType = getMonetizationNetwork().AFInAppEventType();
        if (i3 != 0) {
            return aFe1iSDKAFInAppEventType.getMediationNetwork();
        }
        aFe1iSDKAFInAppEventType.getMediationNetwork();
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    @Override // com.appsflyer.AppsFlyerLib
    public final void setMinTimeBetweenSessions(int i) {
        int i2 = 2 % 2;
        int i3 = e + 113;
        registerClient = i3 % 128;
        int i4 = i3 % 2;
        this.copydefault = TimeUnit.SECONDS.toMillis(i);
        int i5 = registerClient + 27;
        e = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 22 / 0;
        }
    }

    private AFj1sSDK[] component2() {
        int i = 2 % 2;
        int i2 = registerClient + 13;
        e = i2 % 128;
        int i3 = i2 % 2;
        AFj1uSDK aFj1uSDKEquals = getMonetizationNetwork().equals();
        if (i3 != 0) {
            return aFj1uSDKEquals.getCurrencyIso4217Code();
        }
        aFj1uSDKEquals.getCurrencyIso4217Code();
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    class AFa1tSDK implements Runnable {
        private final AFa1oSDK getMediationNetwork;

        AFa1tSDK(AFa1oSDK aFa1oSDK) {
            this.getMediationNetwork = aFa1oSDK;
        }

        @Override // java.lang.Runnable
        public final void run() throws UnsupportedEncodingException {
            AFb1rSDK.this.getRevenue(this.getMediationNetwork);
        }
    }

    @Override // com.appsflyer.AppsFlyerLib
    public final void setPluginInfo(PluginInfo pluginInfo) {
        int i = 2 % 2;
        int i2 = registerClient + 117;
        e = i2 % 128;
        if (i2 % 2 != 0) {
            Objects.requireNonNull(pluginInfo);
            getMonetizationNetwork().AFInAppEventParameterName().getRevenue(pluginInfo);
        } else {
            Objects.requireNonNull(pluginInfo);
            getMonetizationNetwork().AFInAppEventParameterName().getRevenue(pluginInfo);
            Object obj = null;
            obj.hashCode();
            throw null;
        }
    }

    @Override // com.appsflyer.AppsFlyerLib
    public final void setConsentData(AppsFlyerConsent appsFlyerConsent) {
        int i = 2 % 2;
        int i2 = registerClient + 55;
        e = i2 % 128;
        if (i2 % 2 != 0) {
            Objects.requireNonNull(appsFlyerConsent);
            getMonetizationNetwork().e().component1 = appsFlyerConsent;
            int i3 = e + 33;
            registerClient = i3 % 128;
            int i4 = i3 % 2;
            return;
        }
        Objects.requireNonNull(appsFlyerConsent);
        getMonetizationNetwork().e().component1 = appsFlyerConsent;
        throw null;
    }

    @Override // com.appsflyer.AppsFlyerLib
    public final void validateAndLogInAppPurchase(AFPurchaseDetails aFPurchaseDetails, Map<String, String> map, AppsFlyerInAppPurchaseValidationCallback appsFlyerInAppPurchaseValidationCallback) {
        int i = 2 % 2;
        AFe1aSDK aFe1aSDKCopy = this.toString.copy();
        aFe1aSDKCopy.AFAdRevenueData.execute(aFe1aSDKCopy.new AnonymousClass2(new AFf1qSDK(this.toString, AppsFlyerProperties.getInstance(), aFPurchaseDetails, map, appsFlyerInAppPurchaseValidationCallback)));
        int i2 = e + 25;
        registerClient = i2 % 128;
        int i3 = i2 % 2;
    }

    private static void getMediationNetwork(String str) {
        int i = 2 % 2;
        AFLogger aFLogger = AFLogger.INSTANCE;
        AFh1vSDK aFh1vSDK = AFh1vSDK.SDK_LIFECYCLE;
        StringBuilder sb = new StringBuilder("ERROR: AppsFlyer SDK is not initialized! The API call '");
        sb.append(str);
        sb.append("()' must be called after the 'init(String, AppsFlyerConversionListener)' API method, which should be called on the Application's onCreate.");
        aFLogger.w(aFh1vSDK, sb.toString());
        int i2 = registerClient + 67;
        e = i2 % 128;
        if (i2 % 2 == 0) {
            int i3 = 31 / 0;
        }
    }

    private static void equals() {
        int i = 2 % 2;
        int i2 = registerClient + 119;
        e = i2 % 128;
        int i3 = i2 % 2;
        AFLogger.INSTANCE.w(AFh1vSDK.SDK_LIFECYCLE, "ERROR: AppsFlyer SDK is not initialized! You must provide AppsFlyer Dev-Key either in the 'init' API method (should be called on Application's onCreate),or in the start() API (should be called on Activity's onCreate).");
        int i4 = registerClient + 21;
        e = i4 % 128;
        int i5 = i4 % 2;
    }

    class AFa1vSDK implements AFe1dSDK {
        @Override // com.appsflyer.internal.AFe1dSDK
        public final void getMediationNetwork(AFe1eSDK<?> aFe1eSDK) {
        }

        AFa1vSDK() {
        }

        @Override // com.appsflyer.internal.AFe1dSDK
        public final void getCurrencyIso4217Code(AFe1eSDK<?> aFe1eSDK) {
            if (aFe1eSDK instanceof AFf1fSDK) {
                AFb1rSDK.this.getMonetizationNetwork().component3().getRevenue(((AFf1eSDK) aFe1eSDK).component3.component1);
            }
        }

        @Override // com.appsflyer.internal.AFe1dSDK
        public final void getMonetizationNetwork(AFe1eSDK<?> aFe1eSDK, AFe1cSDK aFe1cSDK) {
            JSONObject jSONObjectAFAdRevenueData;
            AFg1mSDK mediationNetwork;
            if (aFe1eSDK instanceof AFf1eSDK) {
                AFf1eSDK aFf1eSDK = (AFf1eSDK) aFe1eSDK;
                boolean z = aFe1eSDK instanceof AFf1fSDK;
                if (z && AFAdRevenueData()) {
                    AFf1fSDK aFf1fSDK = (AFf1fSDK) aFe1eSDK;
                    if (aFf1fSDK.getMediationNetwork == AFe1cSDK.SUCCESS || aFf1fSDK.AFAdRevenueData == 1) {
                        AFg1cSDK aFg1cSDK = new AFg1cSDK(aFf1fSDK, AFb1rSDK.this.getMonetizationNetwork().getRevenue());
                        AFe1aSDK aFe1aSDKCopy = AFb1rSDK.this.getMonetizationNetwork().copy();
                        aFe1aSDKCopy.AFAdRevenueData.execute(aFe1aSDKCopy.new AnonymousClass2(aFg1cSDK));
                    }
                }
                if (aFe1cSDK == AFe1cSDK.SUCCESS) {
                    AFb1rSDK aFb1rSDK = AFb1rSDK.this;
                    aFb1rSDK.getMonetizationNetwork(aFb1rSDK.component4).AFAdRevenueData("sentSuccessfully", ServerProtocol.DIALOG_RETURN_SCOPES_TRUE);
                    if (!(aFe1eSDK instanceof AFf1cSDK) && (mediationNetwork = new AFg1jSDK(AFb1rSDK.this.component4).getMediationNetwork()) != null && mediationNetwork.getCurrencyIso4217Code()) {
                        String str = mediationNetwork.getRevenue;
                        AFLogger.INSTANCE.d(AFh1vSDK.UNINSTALL, "Resending Uninstall token to AF servers: ".concat(String.valueOf(str)));
                        AFg1jSDK.getMediationNetwork(str);
                    }
                    ResponseNetwork responseNetwork = ((AFf1oSDK) aFf1eSDK).component4;
                    if (responseNetwork != null && (jSONObjectAFAdRevenueData = AFc1uSDK.AFAdRevenueData((String) responseNetwork.getBody())) != null) {
                        AFb1rSDK.this.component2 = jSONObjectAFAdRevenueData.optBoolean("send_background", false);
                    }
                    if (z) {
                        AFb1rSDK.this.areAllFieldsValid = System.currentTimeMillis();
                        return;
                    }
                    return;
                }
                return;
            }
            if (!(aFe1eSDK instanceof AFg1cSDK) || aFe1cSDK == AFe1cSDK.SUCCESS) {
                return;
            }
            AFg1bSDK aFg1bSDK = new AFg1bSDK(AFb1rSDK.this.getMonetizationNetwork());
            AFe1aSDK aFe1aSDKCopy2 = AFb1rSDK.this.getMonetizationNetwork().copy();
            aFe1aSDKCopy2.AFAdRevenueData.execute(aFe1aSDKCopy2.new AnonymousClass2(aFg1bSDK));
        }

        private boolean AFAdRevenueData() {
            return AFb1rSDK.this.getMonetizationNetwork != null;
        }
    }

    @Override // com.appsflyer.AppsFlyerLib
    public final void logEvent(Context context, String str, Map<String, Object> map, AppsFlyerRequestListener appsFlyerRequestListener) throws UnsupportedEncodingException {
        HashMap map2 = map == null ? null : new HashMap(map);
        getCurrencyIso4217Code(new Object[]{this, context}, -608775197, 608775214, System.identityHashCode(this));
        AFh1eSDK aFh1eSDK = new AFh1eSDK();
        aFh1eSDK.areAllFieldsValid = str;
        aFh1eSDK.getMediationNetwork = appsFlyerRequestListener;
        if (map2 != null && map2.containsKey(AFInAppEventParameterName.TOUCH_OBJ)) {
            HashMap map3 = new HashMap();
            Object obj = map2.get(AFInAppEventParameterName.TOUCH_OBJ);
            if (obj instanceof MotionEvent) {
                MotionEvent motionEvent = (MotionEvent) obj;
                HashMap map4 = new HashMap();
                map4.put("x", Float.valueOf(motionEvent.getX()));
                map4.put("y", Float.valueOf(motionEvent.getY()));
                map3.put("loc", map4);
                map3.put("pf", Float.valueOf(motionEvent.getPressure()));
                map3.put("rad", Float.valueOf(motionEvent.getTouchMajor() / 2.0f));
            } else {
                map3.put("error", "Parsing failed due to invalid input in 'af_touch_obj'.");
                AFLogger.INSTANCE.w(AFh1vSDK.PREDICT, "Parsing failed due to invalid input in 'af_touch_obj'.", true);
            }
            Map<String, ?> mapSingletonMap = Collections.singletonMap("tch_data", map3);
            map2.remove(AFInAppEventParameterName.TOUCH_OBJ);
            aFh1eSDK.getRevenue(mapSingletonMap);
        }
        aFh1eSDK.getCurrencyIso4217Code = map2;
        getMonetizationNetwork().copydefault().getMediationNetwork("logEvent", str, new JSONObject(aFh1eSDK.getCurrencyIso4217Code == null ? new HashMap() : aFh1eSDK.getCurrencyIso4217Code).toString());
        if (str == null) {
            getCurrencyIso4217Code(context, AFh1qSDK.logEvent);
        }
        getRevenue(aFh1eSDK, component3(context));
    }

    static void areAllFieldsValid() {
        AFInAppEventParameterName = new char[]{61619, 61630, 61617, 61516, 61627, 61511, 61631, 61517, 61504};
        values = -552931120;
        valueOf = true;
        AFInAppEventType = true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void copydefault() throws UnsupportedEncodingException {
        getCurrencyIso4217Code(new Object[]{this}, -927250196, 927250219, System.identityHashCode(this));
    }

    @Override // com.appsflyer.AppsFlyerLib
    public final void validateAndLogInAppPurchase(Context context, String str, String str2, String str3, String str4, String str5, Map<String, String> map) throws UnsupportedEncodingException {
        getCurrencyIso4217Code(new Object[]{this, context, str, str2, str3, str4, str5, map}, 123597494, -123597492, System.identityHashCode(this));
    }

    final void component4() throws UnsupportedEncodingException {
        getCurrencyIso4217Code(new Object[]{this}, -1730576944, 1730576958, System.identityHashCode(this));
    }

    private static void component2(Context context) throws UnsupportedEncodingException {
        getCurrencyIso4217Code(new Object[]{context}, 2054602482, -2054602479, (int) System.currentTimeMillis());
    }

    private void getRevenue(Map<String, Object> map) throws UnsupportedEncodingException {
        getCurrencyIso4217Code(new Object[]{this, map}, -1216379940, 1216379960, System.identityHashCode(this));
    }

    private void getCurrencyIso4217Code(AFa1oSDK aFa1oSDK) throws UnsupportedEncodingException {
        getCurrencyIso4217Code(new Object[]{this, aFa1oSDK}, 1781271842, -1781271820, System.identityHashCode(this));
    }

    public static String getCurrencyIso4217Code(SimpleDateFormat simpleDateFormat, long j) {
        return (String) getCurrencyIso4217Code(new Object[]{simpleDateFormat, Long.valueOf(j)}, 1382084704, -1382084693, (int) System.currentTimeMillis());
    }

    @Override // com.appsflyer.AppsFlyerLib
    public final void logEvent(Context context, String str, Map<String, Object> map) throws UnsupportedEncodingException {
        getCurrencyIso4217Code(new Object[]{this, context, str, map}, 1252837027, -1252837011, System.identityHashCode(this));
    }

    @Override // com.appsflyer.AppsFlyerLib
    public final void start(Context context) throws UnsupportedEncodingException {
        getCurrencyIso4217Code(new Object[]{this, context}, -1799167514, 1799167526, System.identityHashCode(this));
    }

    @Override // com.appsflyer.AppsFlyerLib
    public final void setOneLinkCustomDomain(String... strArr) throws UnsupportedEncodingException {
        getCurrencyIso4217Code(new Object[]{this, strArr}, 1539108454, -1539108439, System.identityHashCode(this));
    }

    @Override // com.appsflyer.AppsFlyerLib
    public final void setCollectAndroidID(boolean z) throws UnsupportedEncodingException {
        getCurrencyIso4217Code(new Object[]{this, Boolean.valueOf(z)}, 1505293153, -1505293144, System.identityHashCode(this));
    }

    @Override // com.appsflyer.AppsFlyerLib
    public final void setCustomerIdAndLogSession(String str, Context context) throws UnsupportedEncodingException {
        getCurrencyIso4217Code(new Object[]{this, str, context}, 231975276, -231975269, System.identityHashCode(this));
    }

    private static boolean getCurrencyIso4217Code(String str) {
        return ((Boolean) getCurrencyIso4217Code(new Object[]{str}, -1187185472, 1187185472, (int) System.currentTimeMillis())).booleanValue();
    }

    private static String getRevenue(String str) {
        return (String) getCurrencyIso4217Code(new Object[]{str}, 143536171, -143536152, (int) System.currentTimeMillis());
    }

    @Override // com.appsflyer.AppsFlyerLib
    public final void setAndroidIdData(String str) throws UnsupportedEncodingException {
        getCurrencyIso4217Code(new Object[]{this, str}, 1241603377, -1241603372, System.identityHashCode(this));
    }

    @Override // com.appsflyer.AppsFlyerLib
    public final String getSdkVersion() {
        return (String) getCurrencyIso4217Code(new Object[]{this}, 2001963572, -2001963566, System.identityHashCode(this));
    }

    @Override // com.appsflyer.AppsFlyerLib
    public final void stop(boolean z, Context context) throws UnsupportedEncodingException {
        getCurrencyIso4217Code(new Object[]{this, Boolean.valueOf(z), context}, -2043587704, 2043587717, System.identityHashCode(this));
    }

    public final void g_(Context context, Intent intent) throws UnsupportedEncodingException {
        getCurrencyIso4217Code(new Object[]{this, context, intent}, -687234173, 687234177, System.identityHashCode(this));
    }

    @Override // com.appsflyer.AppsFlyerLib
    public final void setDisableAdvertisingIdentifiers(boolean z) throws UnsupportedEncodingException {
        getCurrencyIso4217Code(new Object[]{this, Boolean.valueOf(z)}, -1685759045, 1685759055, System.identityHashCode(this));
    }

    @Override // com.appsflyer.AppsFlyerLib
    public final void setPartnerData(String str, Map<String, Object> map) throws UnsupportedEncodingException {
        getCurrencyIso4217Code(new Object[]{this, str, map}, -1784713538, 1784713556, System.identityHashCode(this));
    }

    @Override // com.appsflyer.AppsFlyerLib
    public final void subscribeForDeepLink(DeepLinkListener deepLinkListener, long j) throws UnsupportedEncodingException {
        getCurrencyIso4217Code(new Object[]{this, deepLinkListener, Long.valueOf(j)}, 1858628735, -1858628714, System.identityHashCode(this));
    }

    @Override // com.appsflyer.AppsFlyerLib
    public final void appendParametersToDeepLinkingURL(String str, Map<String, String> map) throws UnsupportedEncodingException {
        getCurrencyIso4217Code(new Object[]{this, str, map}, -1888684226, 1888684227, System.identityHashCode(this));
    }

    @Override // com.appsflyer.AppsFlyerLib
    public final void setSharingFilterForPartners(String... strArr) throws UnsupportedEncodingException {
        getCurrencyIso4217Code(new Object[]{this, strArr}, -2050013962, 2050013970, System.identityHashCode(this));
    }

    public final void AFAdRevenueData(Context context) throws UnsupportedEncodingException {
        getCurrencyIso4217Code(new Object[]{this, context}, -608775197, 608775214, System.identityHashCode(this));
    }
}
