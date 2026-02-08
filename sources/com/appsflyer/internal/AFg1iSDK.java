package com.appsflyer.internal;

import android.app.UiModeManager;
import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Environment;
import android.os.Process;
import android.os.StatFs;
import android.os.SystemClock;
import android.provider.Settings;
import android.telephony.cdma.CdmaCellLocation;
import android.text.TextUtils;
import android.view.View;
import com.appsflyer.AFLogger;
import com.appsflyer.AppsFlyerProperties;
import com.facebook.devicerequests.internal.DeviceRequestsHelper;
import com.facebook.internal.ServerProtocol;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.google.firebase.sessions.settings.RemoteSettings;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.InputStreamReader;
import java.nio.charset.Charset;
import java.security.NoSuchAlgorithmException;
import java.security.cert.CertificateException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Locale;
import java.util.Map;
import java.util.Properties;
import java.util.TimeZone;
import java.util.concurrent.TimeUnit;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes.dex */
public final class AFg1iSDK implements AFg1kSDK {
    private static int $10 = 0;
    private static int $11 = 1;
    private static int AFInAppEventParameterName = 2115549242;
    private static int AFKeystoreWrapper = 1;
    private static int values;
    private final AFi1oSDK AFAdRevenueData;
    private final Lazy AFInAppEventType;
    private final AFa1aSDK areAllFieldsValid;
    private final AFd1rSDK component1;
    private final AFi1qSDK component2;
    private final AFd1qSDK component3;
    private final AFh1oSDK component4;
    private final AFd1nSDK copy;
    private final AFg1rSDK copydefault;
    private final AFd1tSDK equals;
    private final AFj1oSDK getCurrencyIso4217Code;
    private final AFd1vSDK getMediationNetwork;
    private final Context getMonetizationNetwork;
    private final String getRevenue;
    private final Lazy hashCode;
    private final AFg1wSDK toString;

    public static /* synthetic */ Object getCurrencyIso4217Code(Object[] objArr, int i, int i2, int i3) throws NoSuchAlgorithmException, PackageManager.NameNotFoundException, CertificateException {
        int i4 = ~i;
        int i5 = (i * (-716)) + (i2 * 1435) + ((i2 | i4) * (-1434));
        int i6 = ~i3;
        int i7 = ~(i6 | i2);
        int i8 = ~(i | i2);
        int i9 = i4 | (~i2);
        switch (i5 + ((i7 | i8 | (~(i9 | i3))) * 717) + ((i8 | (~(i9 | i6)) | (~(i2 | i3))) * 717)) {
            case 1:
                return AFAdRevenueData(objArr);
            case 2:
                return getCurrencyIso4217Code(objArr);
            case 3:
                return getMonetizationNetwork(objArr);
            case 4:
                return getMediationNetwork(objArr);
            case 5:
                return areAllFieldsValid(objArr);
            case 6:
                return component2(objArr);
            case 7:
                return component3(objArr);
            case 8:
                return component4(objArr);
            case 9:
                AFg1iSDK aFg1iSDK = (AFg1iSDK) objArr[0];
                int i10 = 2 % 2;
                int i11 = values + 7;
                AFKeystoreWrapper = i11 % 128;
                int i12 = i11 % 2;
                String strE_ = AFb1qSDK.e_(aFg1iSDK.getMonetizationNetwork.getApplicationContext().getPackageManager(), aFg1iSDK.getMonetizationNetwork.getApplicationContext().getPackageName());
                int i13 = AFKeystoreWrapper + 51;
                values = i13 % 128;
                int i14 = i13 % 2;
                return strE_;
            case 10:
                return component1(objArr);
            case 11:
                return equals(objArr);
            case 12:
                AFg1iSDK aFg1iSDK2 = (AFg1iSDK) objArr[0];
                AFa1oSDK aFa1oSDK = (AFa1oSDK) objArr[1];
                int i15 = 2 % 2;
                int i16 = values + 43;
                AFKeystoreWrapper = i16 % 128;
                int i17 = i16 % 2;
                Intrinsics.checkNotNullParameter(aFa1oSDK, "");
                Map<String, Object> monetizationNetwork = aFa1oSDK.getMonetizationNetwork();
                Intrinsics.checkNotNullExpressionValue(monetizationNetwork, "");
                aFg1iSDK2.getMonetizationNetwork(monetizationNetwork, aFa1oSDK.getRevenue());
                hashCode(monetizationNetwork);
                AFLogger(monetizationNetwork);
                aFg1iSDK2.getCurrencyIso4217Code(monetizationNetwork);
                aFg1iSDK2.AFAdRevenueData(monetizationNetwork, aFg1iSDK2.equals.getRevenue);
                getCurrencyIso4217Code(new Object[]{aFg1iSDK2, monetizationNetwork}, -1748783943, 1748783953, System.identityHashCode(aFg1iSDK2));
                monetizationNetwork.put("cell", MapsKt.mapOf(TuplesKt.to("mcc", Integer.valueOf(aFg1iSDK2.getMonetizationNetwork.getResources().getConfiguration().mcc)), TuplesKt.to("mnc", Integer.valueOf(aFg1iSDK2.getMonetizationNetwork.getResources().getConfiguration().mnc))));
                monetizationNetwork.put("sig", (String) getCurrencyIso4217Code(new Object[]{aFg1iSDK2}, 76539304, -76539295, System.identityHashCode(aFg1iSDK2)));
                monetizationNetwork.put("last_boot_time", Long.valueOf(component3()));
                monetizationNetwork.put("disk", areAllFieldsValid());
                int i18 = AFKeystoreWrapper + 87;
                values = i18 % 128;
                int i19 = i18 % 2;
                return null;
            default:
                return getRevenue(objArr);
        }
    }

    public AFg1iSDK(String str, Context context, AFi1oSDK aFi1oSDK, AFd1vSDK aFd1vSDK, AFj1oSDK aFj1oSDK, AFa1aSDK aFa1aSDK, AFh1oSDK aFh1oSDK, AFd1rSDK aFd1rSDK, AFd1qSDK aFd1qSDK, AFi1qSDK aFi1qSDK, AFg1wSDK aFg1wSDK, AFd1nSDK aFd1nSDK, AFg1rSDK aFg1rSDK, AFd1tSDK aFd1tSDK) {
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(context, "");
        Intrinsics.checkNotNullParameter(aFi1oSDK, "");
        Intrinsics.checkNotNullParameter(aFd1vSDK, "");
        Intrinsics.checkNotNullParameter(aFj1oSDK, "");
        Intrinsics.checkNotNullParameter(aFa1aSDK, "");
        Intrinsics.checkNotNullParameter(aFh1oSDK, "");
        Intrinsics.checkNotNullParameter(aFd1rSDK, "");
        Intrinsics.checkNotNullParameter(aFd1qSDK, "");
        Intrinsics.checkNotNullParameter(aFi1qSDK, "");
        Intrinsics.checkNotNullParameter(aFg1wSDK, "");
        Intrinsics.checkNotNullParameter(aFd1nSDK, "");
        Intrinsics.checkNotNullParameter(aFg1rSDK, "");
        Intrinsics.checkNotNullParameter(aFd1tSDK, "");
        this.getRevenue = str;
        this.getMonetizationNetwork = context;
        this.AFAdRevenueData = aFi1oSDK;
        this.getMediationNetwork = aFd1vSDK;
        this.getCurrencyIso4217Code = aFj1oSDK;
        this.areAllFieldsValid = aFa1aSDK;
        this.component4 = aFh1oSDK;
        this.component1 = aFd1rSDK;
        this.component3 = aFd1qSDK;
        this.component2 = aFi1qSDK;
        this.toString = aFg1wSDK;
        this.copy = aFd1nSDK;
        this.copydefault = aFg1rSDK;
        this.equals = aFd1tSDK;
        this.hashCode = LazyKt.lazy(new Function0<AppsFlyerProperties>() { // from class: com.appsflyer.internal.AFg1iSDK.3
            @Override // kotlin.jvm.functions.Function0
            /* renamed from: AFAdRevenueData, reason: merged with bridge method [inline-methods] */
            public final AppsFlyerProperties invoke() {
                return AppsFlyerProperties.getInstance();
            }
        });
        this.AFInAppEventType = LazyKt.lazy(new Function0<SimpleDateFormat>() { // from class: com.appsflyer.internal.AFg1iSDK.4
            @Override // kotlin.jvm.functions.Function0
            /* renamed from: getMediationNetwork, reason: merged with bridge method [inline-methods] */
            public final SimpleDateFormat invoke() {
                return new SimpleDateFormat("yyyy-MM-dd_HHmmssZ", Locale.US);
            }
        });
    }

    private static /* synthetic */ Object getMediationNetwork(Object[] objArr) {
        AFg1iSDK aFg1iSDK = (AFg1iSDK) objArr[0];
        int i = 2 % 2;
        int i2 = values + 7;
        AFKeystoreWrapper = i2 % 128;
        int i3 = i2 % 2;
        AppsFlyerProperties appsFlyerProperties = (AppsFlyerProperties) aFg1iSDK.hashCode.getValue();
        if (i3 == 0) {
            int i4 = 88 / 0;
        }
        int i5 = values + 87;
        AFKeystoreWrapper = i5 % 128;
        int i6 = i5 % 2;
        return appsFlyerProperties;
    }

    private final SimpleDateFormat getMediationNetwork() {
        int i = 2 % 2;
        int i2 = values + 21;
        AFKeystoreWrapper = i2 % 128;
        if (i2 % 2 == 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        SimpleDateFormat simpleDateFormat = (SimpleDateFormat) this.AFInAppEventType.getValue();
        int i3 = values + 9;
        AFKeystoreWrapper = i3 % 128;
        if (i3 % 2 == 0) {
            int i4 = 20 / 0;
        }
        return simpleDateFormat;
    }

    private static /* synthetic */ Object areAllFieldsValid(Object[] objArr) throws JSONException, NoSuchAlgorithmException, PackageManager.NameNotFoundException, NumberFormatException, CertificateException {
        AFg1iSDK aFg1iSDK = (AFg1iSDK) objArr[0];
        AFa1oSDK aFa1oSDK = (AFa1oSDK) objArr[1];
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(aFa1oSDK, "");
        Map<String, Object> monetizationNetwork = aFa1oSDK.getMonetizationNetwork();
        Object obj = null;
        if (aFa1oSDK.getRevenue()) {
            int i2 = values + 5;
            AFKeystoreWrapper = i2 % 128;
            if (i2 % 2 == 0) {
                aFg1iSDK.getRevenue(aFa1oSDK, aFa1oSDK.component2, aFg1iSDK.equals.getCurrencyIso4217Code, aFg1iSDK.equals.getMonetizationNetwork);
                throw null;
            }
            aFg1iSDK.getRevenue(aFa1oSDK, aFa1oSDK.component2, aFg1iSDK.equals.getCurrencyIso4217Code, aFg1iSDK.equals.getMonetizationNetwork);
        } else if (!(aFa1oSDK instanceof AFh1gSDK)) {
            int i3 = AFKeystoreWrapper + 99;
            values = i3 % 128;
            if (i3 % 2 != 0) {
                Intrinsics.checkNotNullExpressionValue(monetizationNetwork, "");
                String str = aFa1oSDK.areAllFieldsValid;
                Intrinsics.checkNotNullExpressionValue(str, "");
                aFg1iSDK.getMonetizationNetwork(monetizationNetwork, str);
                int i4 = 36 / 0;
            } else {
                Intrinsics.checkNotNullExpressionValue(monetizationNetwork, "");
                String str2 = aFa1oSDK.areAllFieldsValid;
                Intrinsics.checkNotNullExpressionValue(str2, "");
                aFg1iSDK.getMonetizationNetwork(monetizationNetwork, str2);
            }
        }
        if (CollectionsKt.listOf((Object[]) new AFf1zSDK[]{AFf1zSDK.CONVERSION, AFf1zSDK.LAUNCH, AFf1zSDK.INAPP}).contains(aFa1oSDK.getCurrencyIso4217Code())) {
            Intrinsics.checkNotNullExpressionValue(monetizationNetwork, "");
            aFg1iSDK.copy(monetizationNetwork);
        }
        if (aFa1oSDK.areAllFieldsValid()) {
            int i5 = AFKeystoreWrapper + 19;
            values = i5 % 128;
            if (i5 % 2 != 0) {
                Intrinsics.checkNotNullExpressionValue(monetizationNetwork, "");
                aFg1iSDK.component4(monetizationNetwork);
                obj.hashCode();
                throw null;
            }
            Intrinsics.checkNotNullExpressionValue(monetizationNetwork, "");
            aFg1iSDK.component4(monetizationNetwork);
        }
        Intrinsics.checkNotNullExpressionValue(monetizationNetwork, "");
        aFg1iSDK.force(monetizationNetwork);
        values(monetizationNetwork);
        aFg1iSDK.AFInAppEventParameterName(monetizationNetwork);
        aFg1iSDK.AFInAppEventType(monetizationNetwork);
        aFg1iSDK.registerClient(monetizationNetwork);
        aFg1iSDK.getRevenue(monetizationNetwork, aFa1oSDK.getRevenue());
        aFg1iSDK.unregisterClient(monetizationNetwork);
        aFg1iSDK.afInfoLog(monetizationNetwork);
        getRevenue(monetizationNetwork, aFa1oSDK);
        monetizationNetwork.put("af_events_api", "1");
        int i6 = AFKeystoreWrapper + 31;
        values = i6 % 128;
        if (i6 % 2 == 0) {
            return null;
        }
        throw null;
    }

    private static void a(int i, int i2, String str, boolean z, int i3, Object[] objArr) {
        int i4 = 2 % 2;
        int i5 = $11 + 121;
        int i6 = i5 % 128;
        $10 = i6;
        int i7 = i5 % 2;
        char[] charArray = str;
        if (str != null) {
            int i8 = i6 + 49;
            $11 = i8 % 128;
            int i9 = i8 % 2;
            charArray = str.toCharArray();
        }
        char[] cArr = charArray;
        AFk1kSDK aFk1kSDK = new AFk1kSDK();
        char[] cArr2 = new char[i];
        aFk1kSDK.getMediationNetwork = 0;
        while (aFk1kSDK.getMediationNetwork < i) {
            int i10 = $11 + 29;
            $10 = i10 % 128;
            int i11 = i10 % 2;
            aFk1kSDK.getCurrencyIso4217Code = cArr[aFk1kSDK.getMediationNetwork];
            cArr2[aFk1kSDK.getMediationNetwork] = (char) (aFk1kSDK.getCurrencyIso4217Code + i2);
            int i12 = aFk1kSDK.getMediationNetwork;
            cArr2[i12] = (char) (cArr2[i12] - ((int) (AFInAppEventParameterName ^ (-5894730465753384902L))));
            aFk1kSDK.getMediationNetwork++;
        }
        if (i3 > 0) {
            aFk1kSDK.getRevenue = i3;
            char[] cArr3 = new char[i];
            System.arraycopy(cArr2, 0, cArr3, 0, i);
            System.arraycopy(cArr3, 0, cArr2, i - aFk1kSDK.getRevenue, aFk1kSDK.getRevenue);
            System.arraycopy(cArr3, aFk1kSDK.getRevenue, cArr2, 0, i - aFk1kSDK.getRevenue);
        }
        if (z) {
            char[] cArr4 = new char[i];
            aFk1kSDK.getMediationNetwork = 0;
            while (aFk1kSDK.getMediationNetwork < i) {
                cArr4[aFk1kSDK.getMediationNetwork] = cArr2[(i - aFk1kSDK.getMediationNetwork) - 1];
                aFk1kSDK.getMediationNetwork++;
            }
            cArr2 = cArr4;
        }
        String str2 = new String(cArr2);
        int i13 = $10 + 1;
        $11 = i13 % 128;
        if (i13 % 2 != 0) {
            objArr[0] = str2;
        } else {
            int i14 = 70 / 0;
            objArr[0] = str2;
        }
    }

    @Override // com.appsflyer.internal.AFg1kSDK
    public final void getMonetizationNetwork(Map<String, Object> map) throws NoSuchAlgorithmException, PackageManager.NameNotFoundException, CertificateException {
        int i = 2 % 2;
        int i2 = values + 81;
        AFKeystoreWrapper = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(map, "");
        getRevenue(map);
        getCurrencyIso4217Code(new Object[]{this, map}, -1208384822, 1208384822, System.identityHashCode(this));
        d(map);
        e(map);
        v(map);
        int i4 = AFKeystoreWrapper + 79;
        values = i4 % 128;
        int i5 = i4 % 2;
    }

    private final void getRevenue(Map<String, Object> map) {
        int i = 2 % 2;
        try {
            long j = this.getMonetizationNetwork.getPackageManager().getPackageInfo(this.getMonetizationNetwork.getPackageName(), 0).firstInstallTime;
            SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd_HHmmssZ", Locale.US);
            simpleDateFormat.setTimeZone(TimeZone.getTimeZone("UTC"));
            map.put("installDate", simpleDateFormat.format(new Date(j)));
            int i2 = AFKeystoreWrapper + 27;
            values = i2 % 128;
            if (i2 % 2 == 0) {
                return;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        } catch (Exception e) {
            AFLogger.afErrorLog("Exception while collecting install date. ", e);
        }
    }

    private static /* synthetic */ Object getRevenue(Object[] objArr) {
        AFg1iSDK aFg1iSDK = (AFg1iSDK) objArr[0];
        Map map = (Map) objArr[1];
        int i = 2 % 2;
        int i2 = AFKeystoreWrapper + 111;
        values = i2 % 128;
        int i3 = i2 % 2;
        try {
            PackageInfo packageInfo = aFg1iSDK.getMonetizationNetwork.getPackageManager().getPackageInfo(aFg1iSDK.getMonetizationNetwork.getPackageName(), 0);
            if (packageInfo.versionCode > aFg1iSDK.component1.getMediationNetwork("versionCode", 0)) {
                int i4 = values + 93;
                AFKeystoreWrapper = i4 % 128;
                int i5 = i4 % 2;
                aFg1iSDK.component1.AFAdRevenueData("versionCode", packageInfo.versionCode);
            }
            map.put("app_version_code", String.valueOf(packageInfo.versionCode));
            AFd1qSDK aFd1qSDK = aFg1iSDK.component3;
            map.put("app_version_name", AFb1qSDK.getMediationNetwork(aFd1qSDK.getMonetizationNetwork.AFAdRevenueData, aFd1qSDK.getMonetizationNetwork.AFAdRevenueData.getPackageName()));
            map.put("targetSDKver", Integer.valueOf(aFg1iSDK.component3.getMonetizationNetwork.AFAdRevenueData.getApplicationInfo().targetSdkVersion));
            long j = packageInfo.firstInstallTime;
            long j2 = packageInfo.lastUpdateTime;
            map.put("date1", aFg1iSDK.getMediationNetwork().format(new Date(j)));
            map.put("date2", aFg1iSDK.getMediationNetwork().format(new Date(j2)));
            Object[] objArr2 = new Object[1];
            a(View.getDefaultSize(0, 0) + 15, 102 - ((Process.getThreadPriority(0) + 20) >> 6), "￦\ufffb\u000f\b�\u0002\uffde\ufffb\u000e\uffff\u0000\u0003\f\r\u000e", false, 10 - (Process.myTid() >> 22), objArr2);
            String strIntern = ((String) objArr2[0]).intern();
            SimpleDateFormat mediationNetwork = aFg1iSDK.getMediationNetwork();
            Intrinsics.checkNotNullExpressionValue(mediationNetwork, "");
            map.put(strIntern, aFg1iSDK.getCurrencyIso4217Code(mediationNetwork));
            return null;
        } catch (Throwable th) {
            AFLogger.afErrorLog("Exception while collecting app version data ", th, true);
            return null;
        }
    }

    @Override // com.appsflyer.internal.AFg1kSDK
    public final void getMediationNetwork(Map<String, Object> map) {
        Object obj;
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(map, "");
        Object string = ((AppsFlyerProperties) getCurrencyIso4217Code(new Object[]{this}, 1273246331, -1273246327, System.identityHashCode(this))).getString(AppsFlyerProperties.APP_ID);
        if (string != null) {
            int i2 = AFKeystoreWrapper + 21;
            values = i2 % 128;
            int i3 = i2 % 2;
            map.put(AppsFlyerProperties.APP_ID, string);
            int i4 = values + 41;
            AFKeystoreWrapper = i4 % 128;
            int i5 = i4 % 2;
        }
        String string2 = ((AppsFlyerProperties) getCurrencyIso4217Code(new Object[]{this}, 1273246331, -1273246327, System.identityHashCode(this))).getString(AppsFlyerProperties.CURRENCY_CODE);
        if (string2 != null) {
            int i6 = values + 71;
            AFKeystoreWrapper = i6 % 128;
            int i7 = i6 % 2;
            if (string2.length() != 3) {
                StringBuilder sb = new StringBuilder("WARNING: currency code should be 3 characters!!! '");
                sb.append(string2);
                sb.append("' is not a legal value.");
                String string3 = sb.toString();
                Intrinsics.checkNotNullExpressionValue(string3, "");
                AFLogger.afWarnLog(string3);
            }
            map.put(FirebaseAnalytics.Param.CURRENCY, string2);
        }
        Object string4 = ((AppsFlyerProperties) getCurrencyIso4217Code(new Object[]{this}, 1273246331, -1273246327, System.identityHashCode(this))).getString(AppsFlyerProperties.IS_UPDATE);
        if (string4 != null) {
            map.put("isUpdate", string4);
        }
        Object string5 = ((AppsFlyerProperties) getCurrencyIso4217Code(new Object[]{this}, 1273246331, -1273246327, System.identityHashCode(this))).getString(AppsFlyerProperties.ADDITIONAL_CUSTOM_DATA);
        if (string5 != null) {
            map.put("customData", string5);
        }
        Object string6 = ((AppsFlyerProperties) getCurrencyIso4217Code(new Object[]{this}, 1273246331, -1273246327, System.identityHashCode(this))).getString(AppsFlyerProperties.APP_USER_ID);
        if (string6 != null) {
            map.put("appUserId", string6);
            int i8 = values + 79;
            AFKeystoreWrapper = i8 % 128;
            int i9 = i8 % 2;
        }
        Object string7 = ((AppsFlyerProperties) getCurrencyIso4217Code(new Object[]{this}, 1273246331, -1273246327, System.identityHashCode(this))).getString(AppsFlyerProperties.USER_EMAILS);
        if (string7 != null) {
            map.put("user_emails", string7);
        }
        AFc1cSDK aFc1cSDK = this.equals.getMediationNetwork;
        if (aFc1cSDK == null || (obj = aFc1cSDK.getCurrencyIso4217Code) == null) {
            return;
        }
        int i10 = values + 75;
        AFKeystoreWrapper = i10 % 128;
        int i11 = i10 % 2;
        map.put("sharing_filter", obj);
    }

    @Override // com.appsflyer.internal.AFg1kSDK
    public final void AFAdRevenueData(AFa1oSDK aFa1oSDK) {
        boolean zAreEqual;
        AFe1nSDK aFe1nSDK;
        int i = 2 % 2;
        int i2 = AFKeystoreWrapper + 85;
        values = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(aFa1oSDK, "");
        if (this.component3.component1()) {
            AFh1pSDK aFh1pSDK = this.component3.AFAdRevenueData.component4;
            if (aFh1pSDK == null) {
                int i4 = values + 9;
                AFKeystoreWrapper = i4 % 128;
                int i5 = i4 % 2;
                return;
            }
            String str = aFh1pSDK.getRevenue;
            if (str != null && str.length() != 0) {
                aFa1oSDK.getCurrencyIso4217Code("gaidError", aFh1pSDK.getRevenue);
                int i6 = AFKeystoreWrapper + 103;
                values = i6 % 128;
                int i7 = i6 % 2;
            }
            if (aFh1pSDK.AFAdRevenueData != null && aFh1pSDK.getMediationNetwork != null) {
                aFa1oSDK.getCurrencyIso4217Code("advertiserId", aFh1pSDK.AFAdRevenueData);
                aFa1oSDK.getCurrencyIso4217Code("advertiserIdEnabled", String.valueOf(aFh1pSDK.getMediationNetwork));
                aFa1oSDK.getCurrencyIso4217Code("isGaidWithGps", String.valueOf(aFh1pSDK.getCurrencyIso4217Code));
                int i8 = values + 31;
                AFKeystoreWrapper = i8 % 128;
                if (i8 % 2 == 0) {
                    int i9 = 5 / 4;
                }
            }
        } else {
            Map<String, Object> currencyIso4217Code = AFb1rSDK.getCurrencyIso4217Code(aFa1oSDK.getMonetizationNetwork());
            Intrinsics.checkNotNullExpressionValue(currencyIso4217Code, "");
            currencyIso4217Code.put("ad_ids_disabled", Boolean.TRUE);
        }
        AFh1pSDK aFh1pSDK2 = this.component3.AFAdRevenueData.component4;
        if (aFh1pSDK2 != null) {
            int i10 = values + 49;
            AFKeystoreWrapper = i10 % 128;
            if (i10 % 2 == 0) {
                zAreEqual = Intrinsics.areEqual(aFh1pSDK2.component4, Boolean.TRUE);
                int i11 = 96 / 0;
            } else {
                zAreEqual = Intrinsics.areEqual(aFh1pSDK2.component4, Boolean.TRUE);
            }
        } else {
            zAreEqual = false;
        }
        aFa1oSDK.getCurrencyIso4217Code("GAID_retry", String.valueOf(zAreEqual));
        if (!CollectionsKt.listOf((Object[]) new AFf1zSDK[]{AFf1zSDK.CONVERSION, AFf1zSDK.LAUNCH}).contains(aFa1oSDK.getCurrencyIso4217Code()) || (aFe1nSDK = this.equals.component3) == null) {
            return;
        }
        Map<String, Object> currencyIso4217Code2 = AFb1rSDK.getCurrencyIso4217Code(aFa1oSDK.getMonetizationNetwork());
        Intrinsics.checkNotNullExpressionValue(currencyIso4217Code2, "");
        currencyIso4217Code2.put("fetchAdIdLatency", Long.valueOf(aFe1nSDK.getRevenue));
    }

    private static PackageInfo w_(PackageManager packageManager, String str) throws PackageManager.NameNotFoundException {
        int i = 2 % 2;
        if (Build.VERSION.SDK_INT >= 33) {
            PackageInfo packageInfo = packageManager.getPackageInfo(str, PackageManager.PackageInfoFlags.of(0L));
            Intrinsics.checkNotNullExpressionValue(packageInfo, "");
            int i2 = AFKeystoreWrapper + 5;
            values = i2 % 128;
            if (i2 % 2 == 0) {
                return packageInfo;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        PackageInfo packageInfo2 = packageManager.getPackageInfo(str, 0);
        Intrinsics.checkNotNullExpressionValue(packageInfo2, "");
        int i3 = values + 47;
        AFKeystoreWrapper = i3 % 128;
        int i4 = i3 % 2;
        return packageInfo2;
    }

    @Override // com.appsflyer.internal.AFg1kSDK
    public final Long AFAdRevenueData() throws PackageManager.NameNotFoundException {
        int i = 2 % 2;
        Context context = this.copy.AFAdRevenueData;
        Object obj = null;
        if (context != null) {
            PackageManager packageManager = context.getPackageManager();
            if (packageManager != null) {
                String packageName = context.getPackageName();
                Intrinsics.checkNotNullExpressionValue(packageName, "");
                PackageInfo packageInfoW_ = w_(packageManager, packageName);
                if (packageInfoW_ != null) {
                    int i2 = AFKeystoreWrapper + 17;
                    values = i2 % 128;
                    if (i2 % 2 == 0) {
                        return Long.valueOf(packageInfoW_.firstInstallTime);
                    }
                    Long.valueOf(packageInfoW_.firstInstallTime);
                    obj.hashCode();
                    throw null;
                }
            }
            return null;
        }
        int i3 = values + 27;
        AFKeystoreWrapper = i3 % 128;
        int i4 = i3 % 2;
        return null;
    }

    private static long component3() {
        int i = 2 % 2;
        int i2 = AFKeystoreWrapper + 99;
        values = i2 % 128;
        long jCurrentTimeMillis = i2 % 2 != 0 ? System.currentTimeMillis() + SystemClock.elapsedRealtime() : System.currentTimeMillis() - SystemClock.elapsedRealtime();
        int i3 = AFKeystoreWrapper + 7;
        values = i3 % 128;
        int i4 = i3 % 2;
        return jCurrentTimeMillis;
    }

    @Override // com.appsflyer.internal.AFg1kSDK
    public final long getCurrencyIso4217Code() {
        int i = 2 % 2;
        int i2 = values + 87;
        AFKeystoreWrapper = i2 % 128;
        if (i2 % 2 != 0) {
            return System.currentTimeMillis();
        }
        System.currentTimeMillis();
        throw null;
    }

    private static String areAllFieldsValid() {
        int i = 2 % 2;
        StatFs statFs = new StatFs(Environment.getDataDirectory().getAbsolutePath());
        long blockSizeLong = statFs.getBlockSizeLong();
        long availableBlocksLong = statFs.getAvailableBlocksLong() * blockSizeLong;
        long blockCountLong = statFs.getBlockCountLong() * blockSizeLong;
        double dPow = Math.pow(2.0d, 20.0d);
        String str = ((long) (availableBlocksLong / dPow)) + RemoteSettings.FORWARD_SLASH_STRING + ((long) (blockCountLong / dPow));
        int i2 = AFKeystoreWrapper + 107;
        values = i2 % 128;
        if (i2 % 2 == 0) {
            return str;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private void getRevenue(Map<String, Object> map, boolean z) {
        int i = 2 % 2;
        int i2 = AFKeystoreWrapper + 103;
        values = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(map, "");
            map.put("platformextension", this.getRevenue);
            int i3 = 35 / 0;
            if (!z) {
                return;
            }
        } else {
            Intrinsics.checkNotNullParameter(map, "");
            map.put("platformextension", this.getRevenue);
            if (!z) {
                return;
            }
        }
        int i4 = AFKeystoreWrapper + 59;
        values = i4 % 128;
        if (i4 % 2 == 0) {
            map.put("platform_extension_v2", this.AFAdRevenueData.getMediationNetwork());
            return;
        }
        map.put("platform_extension_v2", this.AFAdRevenueData.getMediationNetwork());
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private void component4(Map<String, Object> map) throws NumberFormatException {
        int i = 2 % 2;
        int i2 = AFKeystoreWrapper + 63;
        values = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(map, "");
        AFg1wSDK.AFAdRevenueData(map, this.component3);
        int i4 = values + 79;
        AFKeystoreWrapper = i4 % 128;
        int i5 = i4 % 2;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0069  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private void getMonetizationNetwork(java.util.Map<java.lang.String, java.lang.Object> r5, boolean r6) {
        /*
            r4 = this;
            r0 = 2
            int r1 = r0 % r0
            java.lang.String r1 = ""
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r1)
            java.util.HashMap r1 = new java.util.HashMap
            r1.<init>()
            java.util.Map r1 = (java.util.Map) r1
            java.lang.String r2 = "ro.product.cpu.abi"
            java.lang.String r2 = AFAdRevenueData(r2)
            java.lang.String r3 = "cpu_abi"
            r1.put(r3, r2)
            java.lang.String r2 = "ro.product.cpu.abi2"
            java.lang.String r2 = AFAdRevenueData(r2)
            java.lang.String r3 = "cpu_abi2"
            r1.put(r3, r2)
            java.lang.String r2 = "os.arch"
            java.lang.String r2 = AFAdRevenueData(r2)
            java.lang.String r3 = "arch"
            r1.put(r3, r2)
            java.lang.String r2 = "ro.build.display.id"
            java.lang.String r2 = AFAdRevenueData(r2)
            java.lang.String r3 = "build_display_id"
            r1.put(r3, r2)
            r2 = 1
            if (r6 == r2) goto L3f
            goto L7b
        L3f:
            int r6 = com.appsflyer.internal.AFg1iSDK.AFKeystoreWrapper
            int r6 = r6 + 103
            int r2 = r6 % 128
            com.appsflyer.internal.AFg1iSDK.values = r2
            int r6 = r6 % r0
            r2 = 0
            java.lang.String r3 = "appsFlyerCount"
            if (r6 == 0) goto L5c
            r4.areAllFieldsValid(r1)
            com.appsflyer.internal.AFd1qSDK r6 = r4.component3
            com.appsflyer.internal.AFd1rSDK r6 = r6.getRevenue
            int r6 = r6.getMediationNetwork(r3, r2)
            r2 = 3
            if (r6 > r2) goto L7b
            goto L69
        L5c:
            r4.areAllFieldsValid(r1)
            com.appsflyer.internal.AFd1qSDK r6 = r4.component3
            com.appsflyer.internal.AFd1rSDK r6 = r6.getRevenue
            int r6 = r6.getMediationNetwork(r3, r2)
            if (r6 > r0) goto L7b
        L69:
            com.appsflyer.internal.AFj1oSDK r6 = r4.getCurrencyIso4217Code
            java.util.Map r6 = r6.getCurrencyIso4217Code()
            r1.putAll(r6)
            int r6 = com.appsflyer.internal.AFg1iSDK.values
            int r6 = r6 + 103
            int r2 = r6 % 128
            com.appsflyer.internal.AFg1iSDK.AFKeystoreWrapper = r2
            int r6 = r6 % r0
        L7b:
            com.appsflyer.internal.AFa1aSDK r6 = r4.areAllFieldsValid
            android.content.Context r0 = r4.getMonetizationNetwork
            java.util.Map r6 = r6.getCurrencyIso4217Code(r0)
            java.lang.String r0 = "dim"
            r1.put(r0, r6)
            java.lang.String r6 = "deviceData"
            r5.put(r6, r1)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.appsflyer.internal.AFg1iSDK.getMonetizationNetwork(java.util.Map, boolean):void");
    }

    @Override // com.appsflyer.internal.AFg1kSDK
    public final void getCurrencyIso4217Code(Map<String, Object> map) {
        AFi1pSDK monetizationNetwork;
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(map, "");
        AFi1rSDK aFi1rSDK = this.component2.getMediationNetwork;
        if (aFi1rSDK != null) {
            int i2 = values + 115;
            AFKeystoreWrapper = i2 % 128;
            if (i2 % 2 == 0) {
                monetizationNetwork = aFi1rSDK.getMonetizationNetwork();
                int i3 = 62 / 0;
            } else {
                monetizationNetwork = aFi1rSDK.getMonetizationNetwork();
            }
        } else {
            monetizationNetwork = null;
        }
        if (monetizationNetwork == null) {
            int i4 = values + 25;
            AFKeystoreWrapper = i4 % 128;
            if (i4 % 2 == 0) {
                int i5 = 98 / 0;
                return;
            }
            return;
        }
        int i6 = values + 105;
        AFKeystoreWrapper = i6 % 128;
        if (i6 % 2 == 0) {
            map.put("network", monetizationNetwork.AFAdRevenueData);
            map.put("ivc", Boolean.valueOf(monetizationNetwork.getMediationNetwork()));
            if (!(!((AppsFlyerProperties) getCurrencyIso4217Code(new Object[]{this}, 1273246331, -1273246327, System.identityHashCode(this))).getBoolean(AppsFlyerProperties.DISABLE_NETWORK_DATA, false))) {
                return;
            }
        } else {
            map.put("network", monetizationNetwork.AFAdRevenueData);
            map.put("ivc", Boolean.valueOf(monetizationNetwork.getMediationNetwork()));
            if (((AppsFlyerProperties) getCurrencyIso4217Code(new Object[]{this}, 1273246331, -1273246327, System.identityHashCode(this))).getBoolean(AppsFlyerProperties.DISABLE_NETWORK_DATA, false)) {
                return;
            }
        }
        String str = monetizationNetwork.getCurrencyIso4217Code;
        if (str != null) {
            map.put("operator", str);
        } else {
            int i7 = AFKeystoreWrapper + 97;
            values = i7 % 128;
            int i8 = i7 % 2;
        }
        String str2 = monetizationNetwork.getMediationNetwork;
        if (str2 != null) {
            map.put("carrier", str2);
        }
    }

    @Override // com.appsflyer.internal.AFg1kSDK
    public final void getCurrencyIso4217Code(Map<String, Object> map, int i, int i2) {
        int i3 = 2 % 2;
        int i4 = values + 7;
        AFKeystoreWrapper = i4 % 128;
        Object obj = null;
        if (i4 % 2 == 0) {
            Intrinsics.checkNotNullParameter(map, "");
            map.put("counter", String.valueOf(i));
            map.put("iaecounter", String.valueOf(i2));
            copy();
            obj.hashCode();
            throw null;
        }
        Intrinsics.checkNotNullParameter(map, "");
        map.put("counter", String.valueOf(i));
        map.put("iaecounter", String.valueOf(i2));
        map.put("isFirstCall", String.valueOf(!copy()));
        int i5 = values + 17;
        AFKeystoreWrapper = i5 % 128;
        if (i5 % 2 != 0) {
            return;
        }
        obj.hashCode();
        throw null;
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x002c  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0032 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    @Override // com.appsflyer.internal.AFg1kSDK
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void AFAdRevenueData(java.util.Map<java.lang.String, java.lang.Object> r12) {
        /*
            r11 = this;
            r0 = 2
            int r1 = r0 % r0
            java.lang.String r1 = ""
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r12, r1)
            com.appsflyer.internal.AFd1tSDK r1 = r11.equals
            java.lang.String r1 = r1.AFAdRevenueData
            if (r1 == 0) goto L80
            int r2 = com.appsflyer.internal.AFg1iSDK.AFKeystoreWrapper
            int r2 = r2 + 61
            int r3 = r2 % 128
            com.appsflyer.internal.AFg1iSDK.values = r3
            int r2 = r2 % r0
            java.lang.String r3 = "af_deeplink"
            if (r2 == 0) goto L26
            java.lang.Object r2 = r12.get(r3)
            r4 = 85
            int r4 = r4 / 0
            if (r2 == 0) goto L32
            goto L2c
        L26:
            java.lang.Object r2 = r12.get(r3)
            if (r2 == 0) goto L32
        L2c:
            java.lang.String r12 = "Skip 'af' payload as deeplink was found by path"
            com.appsflyer.AFLogger.afDebugLog(r12)
            goto L80
        L32:
            kotlin.Result$Companion r2 = kotlin.Result.INSTANCE     // Catch: java.lang.Throwable -> L51
            r2 = r11
            com.appsflyer.internal.AFg1iSDK r2 = (com.appsflyer.internal.AFg1iSDK) r2     // Catch: java.lang.Throwable -> L51
            org.json.JSONObject r2 = new org.json.JSONObject     // Catch: java.lang.Throwable -> L51
            r2.<init>(r1)     // Catch: java.lang.Throwable -> L51
            java.lang.String r1 = "isPush"
            java.lang.String r4 = "true"
            r2.put(r1, r4)     // Catch: java.lang.Throwable -> L51
            java.lang.String r1 = r2.toString()     // Catch: java.lang.Throwable -> L51
            r12.put(r3, r1)     // Catch: java.lang.Throwable -> L51
            kotlin.Unit r12 = kotlin.Unit.INSTANCE     // Catch: java.lang.Throwable -> L51
            java.lang.Object r12 = kotlin.Result.m781constructorimpl(r12)     // Catch: java.lang.Throwable -> L51
            goto L5c
        L51:
            r12 = move-exception
            kotlin.Result$Companion r1 = kotlin.Result.INSTANCE
            java.lang.Object r12 = kotlin.ResultKt.createFailure(r12)
            java.lang.Object r12 = kotlin.Result.m781constructorimpl(r12)
        L5c:
            java.lang.Throwable r4 = kotlin.Result.m784exceptionOrNullimpl(r12)
            if (r4 == 0) goto L74
            com.appsflyer.AFLogger r1 = com.appsflyer.AFLogger.INSTANCE
            com.appsflyer.internal.AFh1uSDK r1 = (com.appsflyer.internal.AFh1uSDK) r1
            com.appsflyer.internal.AFh1vSDK r2 = com.appsflyer.internal.AFh1vSDK.GENERAL
            r9 = 120(0x78, float:1.68E-43)
            r10 = 0
            java.lang.String r3 = "Exception while trying to create JSONObject from pushPayload"
            r5 = 0
            r6 = 0
            r7 = 0
            r8 = 0
            com.appsflyer.internal.AFh1uSDK.e$default(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10)
        L74:
            kotlin.Result.m780boximpl(r12)
            int r12 = com.appsflyer.internal.AFg1iSDK.values
            int r12 = r12 + 117
            int r1 = r12 % 128
            com.appsflyer.internal.AFg1iSDK.AFKeystoreWrapper = r1
            int r12 = r12 % r0
        L80:
            com.appsflyer.internal.AFd1tSDK r12 = r11.equals
            r0 = 0
            r12.AFAdRevenueData = r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.appsflyer.internal.AFg1iSDK.AFAdRevenueData(java.util.Map):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x002f  */
    @Override // com.appsflyer.internal.AFg1kSDK
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void getCurrencyIso4217Code(com.appsflyer.internal.AFa1oSDK r7) {
        /*
            r6 = this;
            r0 = 2
            int r1 = r0 % r0
            java.lang.String r1 = ""
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r1)
            java.util.Map r2 = r7.getMonetizationNetwork()
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r2, r1)
            java.lang.String r1 = "open_referrer"
            java.lang.String r3 = r7.AFAdRevenueData
            r2.put(r1, r3)
            java.lang.String r1 = r7.component3
            java.lang.CharSequence r1 = (java.lang.CharSequence) r1
            r3 = 1
            if (r1 == 0) goto L2f
            int r4 = com.appsflyer.internal.AFg1iSDK.values
            int r4 = r4 + 25
            int r5 = r4 % 128
            com.appsflyer.internal.AFg1iSDK.AFKeystoreWrapper = r5
            int r4 = r4 % r0
            boolean r1 = kotlin.text.StringsKt.isBlank(r1)
            if (r1 == 0) goto L2d
            goto L2f
        L2d:
            r1 = 0
            goto L30
        L2f:
            r1 = 1
        L30:
            if (r1 == r3) goto L42
            int r1 = com.appsflyer.internal.AFg1iSDK.values
            int r1 = r1 + 109
            int r3 = r1 % 128
            com.appsflyer.internal.AFg1iSDK.AFKeystoreWrapper = r3
            int r1 = r1 % r0
            java.lang.String r0 = "af_web_referrer"
            java.lang.String r7 = r7.component3
            r2.put(r0, r7)
        L42:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.appsflyer.internal.AFg1iSDK.getCurrencyIso4217Code(com.appsflyer.internal.AFa1oSDK):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x003f A[PHI: r1
      0x003f: PHI (r1v7 java.lang.String) = (r1v6 java.lang.String), (r1v11 java.lang.String) binds: [B:8:0x003d, B:5:0x0027] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final void areAllFieldsValid(java.util.Map<java.lang.String, java.lang.Object> r5) {
        /*
            r4 = this;
            r0 = 2
            int r1 = r0 % r0
            int r1 = com.appsflyer.internal.AFg1iSDK.AFKeystoreWrapper
            int r1 = r1 + 93
            int r2 = r1 % 128
            com.appsflyer.internal.AFg1iSDK.values = r2
            int r1 = r1 % r0
            java.lang.String r2 = "btl"
            if (r1 == 0) goto L2a
            com.appsflyer.internal.AFd1vSDK r1 = r4.getMediationNetwork
            android.content.Context r3 = r4.getMonetizationNetwork
            com.appsflyer.internal.AFd1vSDK$AFa1zSDK r1 = r1.AFAdRevenueData(r3)
            float r3 = r1.getCurrencyIso4217Code
            java.lang.String r1 = r1.AFAdRevenueData
            java.lang.String r3 = java.lang.String.valueOf(r3)
            r5.put(r2, r3)
            r2 = 80
            int r2 = r2 / 0
            if (r1 == 0) goto L44
            goto L3f
        L2a:
            com.appsflyer.internal.AFd1vSDK r1 = r4.getMediationNetwork
            android.content.Context r3 = r4.getMonetizationNetwork
            com.appsflyer.internal.AFd1vSDK$AFa1zSDK r1 = r1.AFAdRevenueData(r3)
            float r3 = r1.getCurrencyIso4217Code
            java.lang.String r1 = r1.AFAdRevenueData
            java.lang.String r3 = java.lang.String.valueOf(r3)
            r5.put(r2, r3)
            if (r1 == 0) goto L44
        L3f:
            java.lang.String r2 = "btch"
            r5.put(r2, r1)
        L44:
            int r5 = com.appsflyer.internal.AFg1iSDK.values
            int r5 = r5 + 5
            int r1 = r5 % 128
            com.appsflyer.internal.AFg1iSDK.AFKeystoreWrapper = r1
            int r5 = r5 % r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.appsflyer.internal.AFg1iSDK.areAllFieldsValid(java.util.Map):void");
    }

    private void component3(Map<String, Object> map) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(map, "");
        String string = ((AppsFlyerProperties) getCurrencyIso4217Code(new Object[]{this}, 1273246331, -1273246327, System.identityHashCode(this))).getString(AppsFlyerProperties.ONELINK_ID);
        String string2 = ((AppsFlyerProperties) getCurrencyIso4217Code(new Object[]{this}, 1273246331, -1273246327, System.identityHashCode(this))).getString(AppsFlyerProperties.ONELINK_VERSION);
        if (string != null) {
            int i2 = values + 47;
            AFKeystoreWrapper = i2 % 128;
            if (i2 % 2 == 0) {
                map.put("onelink_id", string);
                throw null;
            }
            map.put("onelink_id", string);
        }
        if (string2 != null) {
            map.put("onelink_ver", string2);
            int i3 = values + 9;
            AFKeystoreWrapper = i3 % 128;
            int i4 = i3 % 2;
        }
    }

    private void component2(Map<String, ? extends Object> map) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(map, "");
        AFh1oSDK aFh1oSDK = this.component4;
        HashMap map2 = new HashMap(aFh1oSDK.getMonetizationNetwork);
        aFh1oSDK.getMonetizationNetwork.clear();
        this.component4.AFAdRevenueData.AFAdRevenueData("gcd");
        Intrinsics.checkNotNullExpressionValue(map2, "");
        if (!map2.isEmpty()) {
            int i2 = AFKeystoreWrapper;
            int i3 = i2 + 39;
            values = i3 % 128;
            int i4 = i3 % 2;
            int i5 = i2 + 13;
            values = i5 % 128;
            if (i5 % 2 == 0) {
                Map<String, Object> currencyIso4217Code = AFb1rSDK.getCurrencyIso4217Code(map);
                Intrinsics.checkNotNullExpressionValue(currencyIso4217Code, "");
                currencyIso4217Code.put("gcd", map2);
            } else {
                Map<String, Object> currencyIso4217Code2 = AFb1rSDK.getCurrencyIso4217Code(map);
                Intrinsics.checkNotNullExpressionValue(currencyIso4217Code2, "");
                currencyIso4217Code2.put("gcd", map2);
                int i6 = 27 / 0;
            }
        }
    }

    private void getMonetizationNetwork(Map<String, Object> map, String str) throws JSONException {
        int i = 2 % 2;
        int i2 = values + 91;
        AFKeystoreWrapper = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(map, "");
        Intrinsics.checkNotNullParameter(str, "");
        try {
            String monetizationNetwork = this.component1.getMonetizationNetwork("prev_event_name", (String) null);
            if (monetizationNetwork != null) {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("prev_event_timestamp", this.component1.getMediationNetwork("prev_event_timestamp", -1L));
                jSONObject.put("prev_event_name", monetizationNetwork);
                map.put("prev_event", jSONObject);
            }
            this.component1.AFAdRevenueData("prev_event_name", str);
            this.component1.getMonetizationNetwork("prev_event_timestamp", System.currentTimeMillis());
            int i4 = values + 33;
            AFKeystoreWrapper = i4 % 128;
            if (i4 % 2 == 0) {
                int i5 = 16 / 0;
            }
        } catch (Exception e) {
            AFLogger.afErrorLog("Error while processing previous event.", e);
        }
    }

    private String component4() {
        int i = 2 % 2;
        int i2 = values + 51;
        AFKeystoreWrapper = i2 % 128;
        Object obj = null;
        if (i2 % 2 == 0) {
            this.component1.getMonetizationNetwork("INSTALL_STORE");
            obj.hashCode();
            throw null;
        }
        if (this.component1.getMonetizationNetwork("INSTALL_STORE")) {
            return this.component1.getMonetizationNetwork("INSTALL_STORE", (String) null);
        }
        String str = component2() ^ true ? null : (String) getCurrencyIso4217Code(new Object[]{this}, -505986928, 505986930, System.identityHashCode(this));
        this.component1.AFAdRevenueData("INSTALL_STORE", str);
        int i3 = values + 117;
        AFKeystoreWrapper = i3 % 128;
        if (i3 % 2 != 0) {
            return str;
        }
        obj.hashCode();
        throw null;
    }

    private static /* synthetic */ Object getCurrencyIso4217Code(Object[] objArr) {
        AFg1iSDK aFg1iSDK = (AFg1iSDK) objArr[0];
        int i = 2 % 2;
        int i2 = AFKeystoreWrapper + 33;
        values = i2 % 128;
        if (i2 % 2 != 0) {
            String string = ((AppsFlyerProperties) getCurrencyIso4217Code(new Object[]{aFg1iSDK}, 1273246331, -1273246327, System.identityHashCode(aFg1iSDK))).getString(AppsFlyerProperties.AF_STORE_FROM_API);
            int i3 = 40 / 0;
            if (string != null) {
                return string;
            }
        } else {
            String string2 = ((AppsFlyerProperties) getCurrencyIso4217Code(new Object[]{aFg1iSDK}, 1273246331, -1273246327, System.identityHashCode(aFg1iSDK))).getString(AppsFlyerProperties.AF_STORE_FROM_API);
            if (string2 != null) {
                return string2;
            }
        }
        int i4 = values + 123;
        AFKeystoreWrapper = i4 % 128;
        int i5 = i4 % 2;
        String mediationNetwork = aFg1iSDK.getMediationNetwork("AF_STORE");
        if (i5 == 0) {
            int i6 = 35 / 0;
        }
        return mediationNetwork;
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0038  */
    /* JADX WARN: Removed duplicated region for block: B:12:0x0048  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private java.lang.String getCurrencyIso4217Code(java.text.SimpleDateFormat r10) {
        /*
            r9 = this;
            r0 = 2
            int r1 = r0 % r0
            int r1 = com.appsflyer.internal.AFg1iSDK.AFKeystoreWrapper
            int r1 = r1 + 75
            int r2 = r1 % 128
            com.appsflyer.internal.AFg1iSDK.values = r2
            int r1 = r1 % r0
            java.lang.String r1 = ""
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r10, r1)
            com.appsflyer.internal.AFd1rSDK r2 = r9.component1
            r3 = 0
            java.lang.String r4 = "appsFlyerFirstInstall"
            java.lang.String r2 = r2.getMonetizationNetwork(r4, r3)
            if (r2 != 0) goto L64
            int r2 = com.appsflyer.internal.AFg1iSDK.values
            int r2 = r2 + 79
            int r3 = r2 % 128
            com.appsflyer.internal.AFg1iSDK.AFKeystoreWrapper = r3
            int r2 = r2 % r0
            if (r2 != 0) goto L32
            boolean r2 = r9.component2()
            r3 = 74
            int r3 = r3 / 0
            if (r2 == 0) goto L48
            goto L38
        L32:
            boolean r2 = r9.component2()
            if (r2 == 0) goto L48
        L38:
            java.lang.String r2 = "AppsFlyer: first launch detected"
            com.appsflyer.AFLogger.afDebugLog(r2)
            java.util.Date r2 = new java.util.Date
            r2.<init>()
            java.lang.String r10 = r10.format(r2)
            r2 = r10
            goto L52
        L48:
            int r10 = com.appsflyer.internal.AFg1iSDK.AFKeystoreWrapper
            int r10 = r10 + 37
            int r2 = r10 % 128
            com.appsflyer.internal.AFg1iSDK.values = r2
            int r10 = r10 % r0
            r2 = r1
        L52:
            com.appsflyer.internal.AFd1rSDK r10 = r9.component1
            r10.AFAdRevenueData(r4, r2)
            int r10 = com.appsflyer.internal.AFg1iSDK.values
            int r10 = r10 + 77
            int r3 = r10 % 128
            com.appsflyer.internal.AFg1iSDK.AFKeystoreWrapper = r3
            int r10 = r10 % r0
            if (r10 != 0) goto L64
            r10 = 4
            int r10 = r10 % r10
        L64:
            com.appsflyer.AFLogger r10 = com.appsflyer.AFLogger.INSTANCE
            r3 = r10
            com.appsflyer.internal.AFh1uSDK r3 = (com.appsflyer.internal.AFh1uSDK) r3
            com.appsflyer.internal.AFh1vSDK r4 = com.appsflyer.internal.AFh1vSDK.GENERAL
            java.lang.StringBuilder r10 = new java.lang.StringBuilder
            java.lang.String r0 = "AppsFlyer: first launch date: "
            r10.<init>(r0)
            r10.append(r2)
            java.lang.String r5 = r10.toString()
            r7 = 4
            r8 = 0
            r6 = 0
            com.appsflyer.internal.AFh1uSDK.i$default(r3, r4, r5, r6, r7, r8)
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r2, r1)
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.appsflyer.internal.AFg1iSDK.getCurrencyIso4217Code(java.text.SimpleDateFormat):java.lang.String");
    }

    private boolean component2() {
        int i = 2 % 2;
        int i2 = values + 51;
        AFKeystoreWrapper = i2 % 128;
        int i3 = i2 % 2;
        if (this.component3.getRevenue.getMediationNetwork("appsFlyerCount", 0) <= 1) {
            int i4 = values + 27;
            AFKeystoreWrapper = i4 % 128;
            int i5 = i4 % 2;
            return true;
        }
        int i6 = values + 85;
        AFKeystoreWrapper = i6 % 128;
        int i7 = i6 % 2;
        return false;
    }

    private static /* synthetic */ Object component4(Object[] objArr) {
        AFg1iSDK aFg1iSDK = (AFg1iSDK) objArr[0];
        int i = 2 % 2;
        int i2 = AFKeystoreWrapper + 97;
        values = i2 % 128;
        int i3 = i2 % 2;
        boolean z = Boolean.parseBoolean(aFg1iSDK.component1.getMonetizationNetwork("sentSuccessfully", (String) null));
        if (i3 != 0) {
            int i4 = 31 / 0;
        }
        return Boolean.valueOf(z);
    }

    private String equals() {
        String monetizationNetwork;
        int i = 2 % 2;
        String string = ((AppsFlyerProperties) getCurrencyIso4217Code(new Object[]{this}, 1273246331, -1273246327, System.identityHashCode(this))).getString("preInstallName");
        Object obj = null;
        if (string == null) {
            if (!this.component1.getMonetizationNetwork("preInstallName")) {
                if (component2()) {
                    int i2 = AFKeystoreWrapper + 19;
                    values = i2 % 128;
                    if (i2 % 2 == 0) {
                        string = AFInAppEventType();
                        if (string == null) {
                            string = getMediationNetwork("AF_PRE_INSTALL_NAME");
                        }
                    } else {
                        AFInAppEventType();
                        obj.hashCode();
                        throw null;
                    }
                }
                if (string != null) {
                    int i3 = AFKeystoreWrapper + 59;
                    values = i3 % 128;
                    if (i3 % 2 == 0) {
                        this.component1.AFAdRevenueData("preInstallName", string);
                    } else {
                        this.component1.AFAdRevenueData("preInstallName", string);
                        throw null;
                    }
                }
                monetizationNetwork = string;
            } else {
                int i4 = AFKeystoreWrapper + 13;
                values = i4 % 128;
                if (i4 % 2 != 0) {
                    monetizationNetwork = this.component1.getMonetizationNetwork("preInstallName", (String) null);
                    int i5 = 31 / 0;
                } else {
                    monetizationNetwork = this.component1.getMonetizationNetwork("preInstallName", (String) null);
                }
            }
            if (monetizationNetwork != null) {
                ((AppsFlyerProperties) getCurrencyIso4217Code(new Object[]{this}, 1273246331, -1273246327, System.identityHashCode(this))).set("preInstallName", monetizationNetwork);
            }
            return monetizationNetwork;
        }
        int i6 = AFKeystoreWrapper + 39;
        values = i6 % 128;
        if (i6 % 2 == 0) {
            return string;
        }
        throw null;
    }

    private void AFAdRevenueData(Map<String, Object> map, String str) {
        int i = 2 % 2;
        int i2 = AFKeystoreWrapper + 91;
        values = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(map, "");
        boolean z = true;
        if (((AppsFlyerProperties) getCurrencyIso4217Code(new Object[]{this}, 1273246331, -1273246327, System.identityHashCode(this))).getBoolean(AppsFlyerProperties.DEVICE_TRACKING_DISABLED, false)) {
            int i4 = AFKeystoreWrapper + 29;
            values = i4 % 128;
            if (i4 % 2 == 0) {
                map.put(AppsFlyerProperties.DEVICE_TRACKING_DISABLED, ServerProtocol.DIALOG_RETURN_SCOPES_TRUE);
                return;
            } else {
                map.put(AppsFlyerProperties.DEVICE_TRACKING_DISABLED, ServerProtocol.DIALOG_RETURN_SCOPES_TRUE);
                int i5 = 7 / 0;
                return;
            }
        }
        Object revenue = this.toString.getRevenue(this.component1);
        String str2 = (CharSequence) revenue;
        if (str2 == null || str2.length() == 0) {
            int i6 = AFKeystoreWrapper + 93;
            values = i6 % 128;
            int i7 = i6 % 2;
        } else {
            z = false;
        }
        if (!z) {
            map.put("imei", revenue);
        }
        String currencyIso4217Code = getCurrencyIso4217Code(str);
        if (currencyIso4217Code != null) {
            int i8 = values + 5;
            AFKeystoreWrapper = i8 % 128;
            int i9 = i8 % 2;
            this.component1.AFAdRevenueData("androidIdCached", currencyIso4217Code);
            map.put("android_id", currencyIso4217Code);
        } else {
            AFLogger.afInfoLog("Android ID was not collected.");
            int i10 = AFKeystoreWrapper + 31;
            values = i10 % 128;
            int i11 = i10 % 2;
        }
        AFb1tSDK currencyIso4217Code2 = AFb1vSDK.getCurrencyIso4217Code(this.getMonetizationNetwork);
        if (currencyIso4217Code2 != null) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            Boolean bool = currencyIso4217Code2.getMediationNetwork;
            Intrinsics.checkNotNullExpressionValue(bool, "");
            linkedHashMap.put("isManual", bool);
            String str3 = currencyIso4217Code2.getRevenue;
            Intrinsics.checkNotNullExpressionValue(str3, "");
            linkedHashMap.put("val", str3);
            Boolean bool2 = currencyIso4217Code2.AFAdRevenueData;
            if (bool2 != null) {
                linkedHashMap.put("isLat", bool2);
            }
            map.put("oaid", linkedHashMap);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:7:0x003b, code lost:
    
        if (r1.length() == 0) goto L8;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final java.lang.String getCurrencyIso4217Code(java.lang.String r7) {
        /*
            r6 = this;
            r0 = 2
            int r1 = r0 % r0
            r1 = 1
            java.lang.Object[] r1 = new java.lang.Object[r1]
            r2 = 0
            r1[r2] = r6
            int r3 = java.lang.System.identityHashCode(r6)
            r4 = 1273246331(0x4be4327b, float:2.9910262E7)
            r5 = -1273246327(0xffffffffb41bcd89, float:-1.4510273E-7)
            java.lang.Object r1 = getCurrencyIso4217Code(r1, r4, r5, r3)
            com.appsflyer.AppsFlyerProperties r1 = (com.appsflyer.AppsFlyerProperties) r1
            java.lang.String r3 = "collectAndroidId"
            boolean r1 = r1.getBoolean(r3, r2)
            r2 = 0
            if (r1 == 0) goto L60
            int r1 = com.appsflyer.internal.AFg1iSDK.values
            int r1 = r1 + 115
            int r3 = r1 % 128
            com.appsflyer.internal.AFg1iSDK.AFKeystoreWrapper = r3
            int r1 = r1 % r0
            r1 = r7
            java.lang.CharSequence r1 = (java.lang.CharSequence) r1
            if (r1 == 0) goto L3d
            int r3 = r3 + 123
            int r4 = r3 % 128
            com.appsflyer.internal.AFg1iSDK.values = r4
            int r3 = r3 % r0
            int r1 = r1.length()
            if (r1 != 0) goto L60
        L3d:
            boolean r7 = r6.AFKeystoreWrapper()
            if (r7 == 0) goto L6b
            int r7 = com.appsflyer.internal.AFg1iSDK.values
            int r7 = r7 + 123
            int r1 = r7 % 128
            com.appsflyer.internal.AFg1iSDK.AFKeystoreWrapper = r1
            int r7 = r7 % r0
            if (r7 == 0) goto L5c
            java.lang.String r7 = r6.copydefault()
            int r1 = com.appsflyer.internal.AFg1iSDK.values
            int r1 = r1 + 115
            int r2 = r1 % 128
            com.appsflyer.internal.AFg1iSDK.AFKeystoreWrapper = r2
        L5a:
            int r1 = r1 % r0
            goto L6c
        L5c:
            r6.copydefault()
            throw r2
        L60:
            if (r7 == 0) goto L6b
            int r1 = com.appsflyer.internal.AFg1iSDK.AFKeystoreWrapper
            int r1 = r1 + 107
            int r2 = r1 % 128
            com.appsflyer.internal.AFg1iSDK.values = r2
            goto L5a
        L6b:
            r7 = r2
        L6c:
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.appsflyer.internal.AFg1iSDK.getCurrencyIso4217Code(java.lang.String):java.lang.String");
    }

    private final String copydefault() {
        int i = 2 % 2;
        int i2 = AFKeystoreWrapper + 3;
        values = i2 % 128;
        int i3 = i2 % 2;
        String monetizationNetwork = this.component1.getMonetizationNetwork("androidIdCached", (String) null);
        try {
            String string = Settings.Secure.getString(this.getMonetizationNetwork.getContentResolver(), "android_id");
            if (string != null) {
                int i4 = AFKeystoreWrapper + 79;
                values = i4 % 128;
                int i5 = i4 % 2;
                return string;
            }
        } catch (Exception e) {
            AFLogger.afErrorLog(e.getMessage(), e);
        }
        if (monetizationNetwork == null) {
            return null;
        }
        AFLogger.afDebugLog("use cached AndroidId: " + monetizationNetwork);
        return monetizationNetwork;
    }

    private static void hashCode(Map<String, Object> map) {
        int i = 2 % 2;
        int i2 = values + 93;
        AFKeystoreWrapper = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(map, "");
        Object[] objArr = new Object[1];
        a(Drawable.resolveOpacity(0, 0) + 5, (CdmaCellLocation.convertQuartSecToDecDegrees(0) > 0.0d ? 1 : (CdmaCellLocation.convertQuartSecToDecDegrees(0) == 0.0d ? 0 : -1)) + 103, "\ufffb\u000b\ufffa\u0007�", false, 5 - TextUtils.indexOf("", "", 0, 0), objArr);
        map.put(((String) objArr[0]).intern(), Build.BRAND);
        map.put(DeviceRequestsHelper.DEVICE_INFO_DEVICE, Build.DEVICE);
        map.put("product", Build.PRODUCT);
        map.put(ServerProtocol.DIALOG_PARAM_SDK_VERSION, String.valueOf(Build.VERSION.SDK_INT));
        map.put(DeviceRequestsHelper.DEVICE_INFO_MODEL, Build.MODEL);
        map.put("deviceType", Build.TYPE);
        int i4 = values + 27;
        AFKeystoreWrapper = i4 % 128;
        if (i4 % 2 == 0) {
            throw null;
        }
    }

    private void getRevenue(AFa1oSDK aFa1oSDK, String str, String str2, AFc1aSDK aFc1aSDK) throws NoSuchAlgorithmException, PackageManager.NameNotFoundException, CertificateException {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(aFa1oSDK, "");
        Map<String, Object> monetizationNetwork = aFa1oSDK.getMonetizationNetwork();
        if (aFa1oSDK.getCurrencyIso4217Code() == AFf1zSDK.CONVERSION) {
            int i2 = AFKeystoreWrapper + 53;
            values = i2 % 128;
            if (i2 % 2 != 0) {
                Intrinsics.checkNotNullExpressionValue(monetizationNetwork, "");
                toString(monetizationNetwork);
                copydefault(monetizationNetwork);
                equals(monetizationNetwork);
                AFc1rSDK.getMonetizationNetwork(this.copy, this.component1);
                int i3 = 72 / 0;
            } else {
                Intrinsics.checkNotNullExpressionValue(monetizationNetwork, "");
                toString(monetizationNetwork);
                copydefault(monetizationNetwork);
                equals(monetizationNetwork);
                AFc1rSDK.getMonetizationNetwork(this.copy, this.component1);
            }
        }
        Intrinsics.checkNotNullExpressionValue(monetizationNetwork, "");
        AFKeystoreWrapper(monetizationNetwork);
        component3(monetizationNetwork);
        component2((Map<String, ? extends Object>) monetizationNetwork);
        getCurrencyIso4217Code(new Object[]{monetizationNetwork, str2}, -830168679, 830168685, (int) System.currentTimeMillis());
        getCurrencyIso4217Code(new Object[]{this, monetizationNetwork, str}, 86217130, -86217129, System.identityHashCode(this));
        valueOf(monetizationNetwork);
        Object obj = null;
        if (aFc1aSDK == null) {
            int i4 = AFKeystoreWrapper + 97;
            values = i4 % 128;
            if (i4 % 2 != 0) {
                throw null;
            }
            return;
        }
        int i5 = values + 75;
        AFKeystoreWrapper = i5 % 128;
        if (i5 % 2 != 0) {
            aFc1aSDK.getRevenue(monetizationNetwork);
        } else {
            aFc1aSDK.getRevenue(monetizationNetwork);
            obj.hashCode();
            throw null;
        }
    }

    private final void toString(Map<String, Object> map) {
        int i = 2 % 2;
        int i2 = AFKeystoreWrapper + 65;
        values = i2 % 128;
        int i3 = i2 % 2;
        if (!((AppsFlyerProperties) getCurrencyIso4217Code(new Object[]{this}, 1273246331, -1273246327, System.identityHashCode(this))).isOtherSdkStringDisabled()) {
            map.put("batteryLevel", String.valueOf(this.getMediationNetwork.AFAdRevenueData(this.getMonetizationNetwork).getCurrencyIso4217Code));
        }
        int i4 = values + 11;
        AFKeystoreWrapper = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 47 / 0;
        }
    }

    private final void copydefault(Map<String, Object> map) {
        UiModeManager uiModeManager;
        int i = 2 % 2;
        int i2 = AFKeystoreWrapper + 25;
        values = i2 % 128;
        if (i2 % 2 == 0 ? Build.VERSION.SDK_INT >= 23 : Build.VERSION.SDK_INT >= 125) {
            uiModeManager = (UiModeManager) this.getMonetizationNetwork.getSystemService(UiModeManager.class);
        } else {
            Object systemService = this.getMonetizationNetwork.getSystemService("uimode");
            uiModeManager = systemService instanceof UiModeManager ? (UiModeManager) systemService : null;
        }
        if (uiModeManager == null || uiModeManager.getCurrentModeType() != 4) {
            return;
        }
        int i3 = AFKeystoreWrapper + 79;
        values = i3 % 128;
        if (i3 % 2 == 0) {
            map.put("tv", Boolean.TRUE);
        } else {
            map.put("tv", Boolean.TRUE);
            throw null;
        }
    }

    private void copy(Map<String, Object> map) {
        int i = 2 % 2;
        int i2 = AFKeystoreWrapper + 29;
        values = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(map, "");
        map.put("is_pc", Boolean.valueOf(this.getMonetizationNetwork.getApplicationContext().getPackageManager().hasSystemFeature("com.google.android.play.feature.HPE_EXPERIENCE")));
        int i4 = values + 87;
        AFKeystoreWrapper = i4 % 128;
        int i5 = i4 % 2;
    }

    private final void equals(Map<String, Object> map) {
        int i = 2 % 2;
        int i2 = values + 101;
        AFKeystoreWrapper = i2 % 128;
        if (i2 % 2 == 0) {
            int i3 = 82 / 0;
            if (!AFh1zSDK.getRevenue(this.getMonetizationNetwork)) {
                return;
            }
        } else if (!AFh1zSDK.getRevenue(this.getMonetizationNetwork)) {
            return;
        }
        map.put("inst_app", Boolean.TRUE);
        int i4 = values + 101;
        AFKeystoreWrapper = i4 % 128;
        int i5 = i4 % 2;
    }

    private void AFKeystoreWrapper(Map<String, Object> map) {
        long seconds;
        TimeUnit timeUnit;
        long j;
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(map, "");
        long mediationNetwork = this.component1.getMediationNetwork("AppsFlyerTimePassedSincePrevLaunch", 0L);
        long jCurrentTimeMillis = System.currentTimeMillis();
        this.component1.getMonetizationNetwork("AppsFlyerTimePassedSincePrevLaunch", jCurrentTimeMillis);
        if (mediationNetwork > 0) {
            int i2 = AFKeystoreWrapper + 69;
            values = i2 % 128;
            if (i2 % 2 != 0) {
                timeUnit = TimeUnit.MILLISECONDS;
                j = jCurrentTimeMillis * mediationNetwork;
            } else {
                timeUnit = TimeUnit.MILLISECONDS;
                j = jCurrentTimeMillis - mediationNetwork;
            }
            seconds = timeUnit.toSeconds(j);
        } else {
            seconds = -1;
        }
        map.put("timepassedsincelastlaunch", String.valueOf(seconds));
        int i3 = values + 5;
        AFKeystoreWrapper = i3 % 128;
        if (i3 % 2 == 0) {
            int i4 = 72 / 0;
        }
    }

    private static /* synthetic */ Object component2(Object[] objArr) {
        Map map = (Map) objArr[0];
        String str = (String) objArr[1];
        int i = 2 % 2;
        int i2 = AFKeystoreWrapper + 65;
        values = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(map, "");
        if (str == null) {
            return null;
        }
        int i4 = values + 15;
        AFKeystoreWrapper = i4 % 128;
        if (i4 % 2 == 0) {
            map.put("phone", str);
            int i5 = 0 / 0;
        } else {
            map.put("phone", str);
        }
        int i6 = AFKeystoreWrapper + 49;
        values = i6 % 128;
        int i7 = i6 % 2;
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x009f  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0034 A[PHI: r5
      0x0034: PHI (r5v6 java.lang.String) = (r5v5 java.lang.String), (r5v11 java.lang.String) binds: [B:8:0x0032, B:5:0x0029] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private static /* synthetic */ java.lang.Object AFAdRevenueData(java.lang.Object[] r10) {
        /*
            r0 = 0
            r1 = r10[r0]
            com.appsflyer.internal.AFg1iSDK r1 = (com.appsflyer.internal.AFg1iSDK) r1
            r2 = 1
            r3 = r10[r2]
            java.util.Map r3 = (java.util.Map) r3
            r4 = 2
            r10 = r10[r4]
            java.lang.String r10 = (java.lang.String) r10
            int r5 = r4 % r4
            int r5 = com.appsflyer.internal.AFg1iSDK.values
            int r5 = r5 + 71
            int r6 = r5 % 128
            com.appsflyer.internal.AFg1iSDK.AFKeystoreWrapper = r6
            int r5 = r5 % r4
            java.lang.String r6 = ""
            java.lang.String r7 = "referrer"
            if (r5 != 0) goto L2c
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r6)
            r5 = r10
            java.lang.CharSequence r5 = (java.lang.CharSequence) r5
            r6 = 58
            int r6 = r6 / r0
            if (r5 == 0) goto L3e
            goto L34
        L2c:
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r6)
            r5 = r10
            java.lang.CharSequence r5 = (java.lang.CharSequence) r5
            if (r5 == 0) goto L3e
        L34:
            int r5 = r5.length()
            if (r5 != 0) goto L3b
            goto L3e
        L3b:
            r3.put(r7, r10)
        L3e:
            com.appsflyer.internal.AFd1rSDK r10 = r1.component1
            java.lang.String r5 = "extraReferrers"
            r6 = 0
            java.lang.String r10 = r10.getMonetizationNetwork(r5, r6)
            if (r10 == 0) goto L5e
            int r8 = com.appsflyer.internal.AFg1iSDK.values
            int r8 = r8 + 17
            int r9 = r8 % 128
            com.appsflyer.internal.AFg1iSDK.AFKeystoreWrapper = r9
            int r8 = r8 % r4
            if (r8 != 0) goto L5b
            r3.put(r5, r10)
            r10 = 17
            int r10 = r10 / r0
            goto L5e
        L5b:
            r3.put(r5, r10)
        L5e:
            java.lang.Object[] r10 = new java.lang.Object[r2]
            r10[r0] = r1
            int r2 = java.lang.System.identityHashCode(r1)
            r5 = 1273246331(0x4be4327b, float:2.9910262E7)
            r8 = -1273246327(0xffffffffb41bcd89, float:-1.4510273E-7)
            java.lang.Object r10 = getCurrencyIso4217Code(r10, r5, r8, r2)
            com.appsflyer.AppsFlyerProperties r10 = (com.appsflyer.AppsFlyerProperties) r10
            com.appsflyer.internal.AFd1rSDK r1 = r1.component1
            java.lang.String r10 = r10.getReferrer(r1)
            r1 = r10
            java.lang.CharSequence r1 = (java.lang.CharSequence) r1
            if (r1 == 0) goto Lb5
            int r1 = r1.length()
            if (r1 != 0) goto L84
            goto Lb5
        L84:
            int r1 = com.appsflyer.internal.AFg1iSDK.AFKeystoreWrapper
            int r1 = r1 + 11
            int r2 = r1 % 128
            com.appsflyer.internal.AFg1iSDK.values = r2
            int r1 = r1 % r4
            if (r1 == 0) goto L99
            java.lang.Object r1 = r3.get(r7)
            r2 = 74
            int r2 = r2 / r0
            if (r1 != 0) goto Lb5
            goto L9f
        L99:
            java.lang.Object r0 = r3.get(r7)
            if (r0 != 0) goto Lb5
        L9f:
            int r0 = com.appsflyer.internal.AFg1iSDK.values
            int r0 = r0 + 75
            int r1 = r0 % 128
            com.appsflyer.internal.AFg1iSDK.AFKeystoreWrapper = r1
            int r0 = r0 % r4
            if (r0 == 0) goto Lae
            r3.put(r7, r10)
            goto Lb5
        Lae:
            r3.put(r7, r10)
            r6.hashCode()
            throw r6
        Lb5:
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.appsflyer.internal.AFg1iSDK.AFAdRevenueData(java.lang.Object[]):java.lang.Object");
    }

    private void valueOf(Map<String, Object> map) {
        long j;
        int i = 2 % 2;
        int i2 = AFKeystoreWrapper + 9;
        values = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(map, "");
            j = this.component4.equals;
            if (j == 0) {
                return;
            }
        } else {
            Intrinsics.checkNotNullParameter(map, "");
            j = this.component4.equals;
            if (j == 0) {
                return;
            }
        }
        map.put("prev_session_dur", Long.valueOf(j));
        int i3 = AFKeystoreWrapper + 99;
        values = i3 % 128;
        int i4 = i3 % 2;
    }

    private static void values(Map<String, Object> map) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(map, "");
        AFc1rSDK aFc1rSDK = AFc1rSDK.INSTANCE;
        Object currencyIso4217Code = AFc1rSDK.getCurrencyIso4217Code();
        AFc1rSDK aFc1rSDK2 = AFc1rSDK.INSTANCE;
        String monetizationNetwork = AFc1rSDK.getMonetizationNetwork();
        Object obj = null;
        if (currencyIso4217Code != null) {
            int i2 = AFKeystoreWrapper + 77;
            values = i2 % 128;
            if (i2 % 2 != 0) {
                obj.hashCode();
                throw null;
            }
            if (monetizationNetwork != null && Integer.parseInt(monetizationNetwork) > 0) {
                int i3 = values + 99;
                AFKeystoreWrapper = i3 % 128;
                if (i3 % 2 == 0) {
                    map.put("reinstallCounter", monetizationNetwork);
                    map.put("originalAppsflyerId", currencyIso4217Code);
                    throw null;
                }
                map.put("reinstallCounter", monetizationNetwork);
                map.put("originalAppsflyerId", currencyIso4217Code);
            }
        }
        int i4 = AFKeystoreWrapper + 63;
        values = i4 % 128;
        if (i4 % 2 == 0) {
            return;
        }
        obj.hashCode();
        throw null;
    }

    private void AFInAppEventParameterName(Map<String, Object> map) {
        int i = 2 % 2;
        int i2 = AFKeystoreWrapper + 33;
        values = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(map, "");
            map.putAll(this.copydefault.getRevenue());
            int i3 = 35 / 0;
        } else {
            Intrinsics.checkNotNullParameter(map, "");
            map.putAll(this.copydefault.getRevenue());
        }
        int i4 = AFKeystoreWrapper + 67;
        values = i4 % 128;
        int i5 = i4 % 2;
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0043  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private void AFInAppEventType(java.util.Map<java.lang.String, java.lang.Object> r9) {
        /*
            r8 = this;
            r0 = 2
            int r1 = r0 % r0
            java.lang.String r1 = ""
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r9, r1)
            r1 = 1
            java.lang.Object[] r2 = new java.lang.Object[r1]
            r3 = 0
            r2[r3] = r8
            int r4 = java.lang.System.identityHashCode(r8)
            r5 = 1273246331(0x4be4327b, float:2.9910262E7)
            r6 = -1273246327(0xffffffffb41bcd89, float:-1.4510273E-7)
            java.lang.Object r2 = getCurrencyIso4217Code(r2, r5, r6, r4)
            com.appsflyer.AppsFlyerProperties r2 = (com.appsflyer.AppsFlyerProperties) r2
            java.lang.String r4 = "sdkExtension"
            java.lang.String r2 = r2.getString(r4)
            r5 = r2
            java.lang.CharSequence r5 = (java.lang.CharSequence) r5
            if (r5 == 0) goto L43
            int r6 = com.appsflyer.internal.AFg1iSDK.values
            int r6 = r6 + 73
            int r7 = r6 % 128
            com.appsflyer.internal.AFg1iSDK.AFKeystoreWrapper = r7
            int r6 = r6 % r0
            int r5 = r5.length()
            if (r5 != 0) goto L39
            goto L43
        L39:
            int r5 = com.appsflyer.internal.AFg1iSDK.AFKeystoreWrapper
            int r5 = r5 + 63
            int r6 = r5 % 128
            com.appsflyer.internal.AFg1iSDK.values = r6
            int r5 = r5 % r0
            goto L44
        L43:
            r3 = 1
        L44:
            r3 = r3 ^ r1
            if (r3 == r1) goto L48
            goto L54
        L48:
            int r1 = com.appsflyer.internal.AFg1iSDK.AFKeystoreWrapper
            int r1 = r1 + 105
            int r3 = r1 % 128
            com.appsflyer.internal.AFg1iSDK.values = r3
            int r1 = r1 % r0
            r9.put(r4, r2)
        L54:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.appsflyer.internal.AFg1iSDK.AFInAppEventType(java.util.Map):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x004c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private void d(java.util.Map<java.lang.String, java.lang.Object> r10) {
        /*
            r9 = this;
            r0 = 2
            int r1 = r0 % r0
            java.lang.String r1 = ""
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r10, r1)
            com.appsflyer.internal.AFd1qSDK r2 = r9.component3
            java.lang.String r2 = r2.component4()
            com.appsflyer.internal.AFd1rSDK r3 = r9.component1
            java.lang.Object[] r4 = new java.lang.Object[r0]
            r5 = 0
            r4[r5] = r3
            r3 = 1
            r4[r3] = r2
            long r6 = java.lang.System.currentTimeMillis()
            int r7 = (int) r6
            r6 = -1548056329(0xffffffffa3ba88f7, float:-2.0224167E-17)
            r8 = 1548056332(0x5c45770c, float:2.2232586E17)
            java.lang.Object r4 = getCurrencyIso4217Code(r4, r6, r8, r7)
            java.lang.String r4 = (java.lang.String) r4
            if (r4 == 0) goto L33
            boolean r6 = kotlin.jvm.internal.Intrinsics.areEqual(r4, r2)
            if (r6 != 0) goto L33
            r6 = 1
            goto L3d
        L33:
            int r6 = com.appsflyer.internal.AFg1iSDK.values
            int r6 = r6 + 5
            int r7 = r6 % 128
            com.appsflyer.internal.AFg1iSDK.AFKeystoreWrapper = r7
            int r6 = r6 % r0
            r6 = 0
        L3d:
            if (r4 != 0) goto L4c
            int r4 = com.appsflyer.internal.AFg1iSDK.AFKeystoreWrapper
            int r4 = r4 + 3
            int r7 = r4 % 128
            com.appsflyer.internal.AFg1iSDK.values = r7
            int r4 = r4 % r0
            if (r2 == 0) goto L4c
            r4 = 1
            goto L4d
        L4c:
            r4 = 0
        L4d:
            if (r6 != 0) goto L51
            if (r4 == 0) goto L56
        L51:
            java.lang.String r4 = "af_latestchannel"
            r10.put(r4, r2)
        L56:
            java.lang.String r2 = r9.component4()
            if (r2 == 0) goto L6f
            java.util.Locale r4 = java.util.Locale.getDefault()
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r4, r1)
            java.lang.String r2 = r2.toLowerCase(r4)
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r2, r1)
            java.lang.String r4 = "af_installstore"
            r10.put(r4, r2)
        L6f:
            java.lang.String r2 = r9.equals()
            if (r2 == 0) goto L88
            java.util.Locale r4 = java.util.Locale.getDefault()
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r4, r1)
            java.lang.String r2 = r2.toLowerCase(r4)
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r2, r1)
            java.lang.String r4 = "af_preinstall_name"
            r10.put(r4, r2)
        L88:
            java.lang.Object[] r2 = new java.lang.Object[r3]
            r2[r5] = r9
            int r3 = java.lang.System.identityHashCode(r9)
            r4 = -505986928(0xffffffffe1d74090, float:-4.9633777E20)
            r5 = 505986930(0x1e28bf72, float:8.933436E-21)
            java.lang.Object r2 = getCurrencyIso4217Code(r2, r4, r5, r3)
            java.lang.String r2 = (java.lang.String) r2
            if (r2 == 0) goto Ld0
            int r3 = com.appsflyer.internal.AFg1iSDK.values
            int r3 = r3 + 69
            int r4 = r3 % 128
            com.appsflyer.internal.AFg1iSDK.AFKeystoreWrapper = r4
            int r3 = r3 % r0
            java.lang.String r0 = "af_currentstore"
            if (r3 == 0) goto Lbd
            java.util.Locale r3 = java.util.Locale.getDefault()
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r3, r1)
            java.lang.String r2 = r2.toLowerCase(r3)
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r2, r1)
            r10.put(r0, r2)
            return
        Lbd:
            java.util.Locale r3 = java.util.Locale.getDefault()
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r3, r1)
            java.lang.String r2 = r2.toLowerCase(r3)
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r2, r1)
            r10.put(r0, r2)
            r10 = 0
            throw r10
        Ld0:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.appsflyer.internal.AFg1iSDK.d(java.util.Map):void");
    }

    private void e(Map<String, Object> map) {
        int i = 2 % 2;
        int i2 = values + 7;
        AFKeystoreWrapper = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(map, "");
            map.put("af_preinstalled", String.valueOf(AFd1qSDK.getMonetizationNetwork(this.getMonetizationNetwork)));
        } else {
            Intrinsics.checkNotNullParameter(map, "");
            map.put("af_preinstalled", String.valueOf(AFd1qSDK.getMonetizationNetwork(this.getMonetizationNetwork)));
            int i3 = 24 / 0;
        }
    }

    private static void AFLogger(Map<String, Object> map) {
        int i = 2 % 2;
        int i2 = AFKeystoreWrapper + 7;
        values = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(map, "");
        try {
            map.put("lang", Locale.getDefault().getDisplayLanguage());
            int i4 = AFKeystoreWrapper + 73;
            values = i4 % 128;
            int i5 = i4 % 2;
        } catch (Exception e) {
            AFLogger.afErrorLog("Exception while collecting display language name. ", e);
        }
        try {
            map.put("lang_code", Locale.getDefault().getLanguage());
        } catch (Exception e2) {
            AFLogger.afErrorLog("Exception while collecting display language code. ", e2);
        }
        try {
            map.put("country", Locale.getDefault().getCountry());
        } catch (Exception e3) {
            AFLogger.afErrorLog("Exception while collecting country name. ", e3);
        }
    }

    private void registerClient(Map<String, Object> map) {
        int i = 2 % 2;
        int i2 = values + 37;
        AFKeystoreWrapper = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(map, "");
        try {
            String currencyIso4217Code = AFb1iSDK.getCurrencyIso4217Code(this.copy, this.component1);
            if (currencyIso4217Code != null) {
                map.put("uid", currencyIso4217Code);
                int i4 = AFKeystoreWrapper + 75;
                values = i4 % 128;
                int i5 = i4 % 2;
            }
        } catch (Throwable th) {
            StringBuilder sb = new StringBuilder("ERROR: could not get uid ");
            sb.append(th.getMessage());
            String string = sb.toString();
            Intrinsics.checkNotNullExpressionValue(string, "");
            AFLogger.afErrorLog(string, th);
        }
    }

    private void unregisterClient(Map<String, Object> map) {
        int i = 2 % 2;
        int i2 = values + 115;
        AFKeystoreWrapper = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(map, "");
            AFLogger.afDebugLog("didConfigureTokenRefreshService=" + AFg1jSDK.getMonetizationNetwork(this.getMonetizationNetwork));
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        Intrinsics.checkNotNullParameter(map, "");
        boolean monetizationNetwork = AFg1jSDK.getMonetizationNetwork(this.getMonetizationNetwork);
        AFLogger.afDebugLog("didConfigureTokenRefreshService=" + monetizationNetwork);
        if (!monetizationNetwork) {
            map.put("tokenRefreshConfigured", Boolean.FALSE);
        }
        map.put("registeredUninstall", Boolean.valueOf(AFg1jSDK.getRevenue(this.component1)));
        int i3 = values + 27;
        AFKeystoreWrapper = i3 % 128;
        if (i3 % 2 == 0) {
            int i4 = 48 / 0;
        }
    }

    private static /* synthetic */ Object component1(Object[] objArr) {
        AFg1iSDK aFg1iSDK = (AFg1iSDK) objArr[0];
        Map map = (Map) objArr[1];
        int i = 2 % 2;
        int i2 = values + 21;
        AFKeystoreWrapper = i2 % 128;
        Object obj = null;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(map, "");
            AFb1vSDK.b_(aFg1iSDK.getMonetizationNetwork.getContentResolver());
            obj.hashCode();
            throw null;
        }
        Intrinsics.checkNotNullParameter(map, "");
        AFb1tSDK aFb1tSDKB_ = AFb1vSDK.b_(aFg1iSDK.getMonetizationNetwork.getContentResolver());
        if (aFb1tSDKB_ != null) {
            int i3 = values + 1;
            AFKeystoreWrapper = i3 % 128;
            int i4 = i3 % 2;
            map.put("amazon_aid", aFb1tSDKB_.getRevenue);
            map.put("amazon_aid_limit", String.valueOf(aFb1tSDKB_.AFAdRevenueData));
        }
        return null;
    }

    private void afInfoLog(Map<String, Object> map) {
        int i = 2 % 2;
        int i2 = values + 41;
        AFKeystoreWrapper = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(map, "");
            this.component1.getMonetizationNetwork("is_stop_tracking_used");
            throw null;
        }
        Intrinsics.checkNotNullParameter(map, "");
        if (this.component1.getMonetizationNetwork("is_stop_tracking_used")) {
            int i3 = AFKeystoreWrapper + 83;
            values = i3 % 128;
            int i4 = i3 % 2;
            map.put("istu", String.valueOf(this.component1.getMediationNetwork("is_stop_tracking_used")));
        }
    }

    private void force(Map<String, Object> map) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(map, "");
        AFg1wSDK aFg1wSDK = this.toString;
        String str = (String) AFg1wSDK.getCurrencyIso4217Code(new Object[]{aFg1wSDK}, -1684451992, 1684451992, System.identityHashCode(aFg1wSDK));
        String str2 = str;
        if (str2 != null) {
            int i2 = values + 91;
            AFKeystoreWrapper = i2 % 128;
            int i3 = i2 % 2;
            if (str2.length() == 0) {
                return;
            }
            int i4 = values + 15;
            AFKeystoreWrapper = i4 % 128;
            int i5 = i4 % 2;
            map.put("appsflyerKey", str);
            int i6 = AFKeystoreWrapper + 5;
            values = i6 % 128;
            int i7 = i6 % 2;
        }
    }

    private void v(Map<String, Object> map) {
        int i = 2 % 2;
        int i2 = values + 107;
        AFKeystoreWrapper = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(map, "");
            if (!((AppsFlyerProperties) getCurrencyIso4217Code(new Object[]{this}, 1273246331, -1273246327, System.identityHashCode(this))).getBoolean(AppsFlyerProperties.COLLECT_FACEBOOK_ATTR_ID, false)) {
                return;
            }
        } else {
            Intrinsics.checkNotNullParameter(map, "");
            if (!((AppsFlyerProperties) getCurrencyIso4217Code(new Object[]{this}, 1273246331, -1273246327, System.identityHashCode(this))).getBoolean(AppsFlyerProperties.COLLECT_FACEBOOK_ATTR_ID, true)) {
                return;
            }
        }
        String strAFAdRevenueData = null;
        try {
            this.getMonetizationNetwork.getPackageManager().getApplicationInfo("com.facebook.katana", 0);
            strAFAdRevenueData = this.component3.AFAdRevenueData(this.getMonetizationNetwork);
        } catch (PackageManager.NameNotFoundException e) {
            AFLogger.INSTANCE.e(AFh1vSDK.ATTRIBUTION, "Exception while collecting facebook's attribution ID. com.facebook.katana not found", e, false, false, true, false);
        } catch (Throwable th) {
            AFLogger.INSTANCE.e(AFh1vSDK.ATTRIBUTION, "Exception while collecting facebook's attribution ID. ", th, false, false, true, false);
        }
        if (strAFAdRevenueData != null) {
            map.put("fb", strAFAdRevenueData);
            int i3 = AFKeystoreWrapper + 105;
            values = i3 % 128;
            int i4 = i3 % 2;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x002c, code lost:
    
        r1.AFAdRevenueData("CACHED_CHANNEL", r6);
        r0 = com.appsflyer.internal.AFg1iSDK.AFKeystoreWrapper + 31;
        com.appsflyer.internal.AFg1iSDK.values = r0 % 128;
        r0 = r0 % 2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:11:0x0038, code lost:
    
        return r6;
     */
    /* JADX WARN: Code restructure failed: missing block: B:5:0x0022, code lost:
    
        if (r3 != null) goto L9;
     */
    /* JADX WARN: Code restructure failed: missing block: B:8:0x0029, code lost:
    
        if (r3 != null) goto L9;
     */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x002b, code lost:
    
        return r3;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private static /* synthetic */ java.lang.Object getMonetizationNetwork(java.lang.Object[] r6) {
        /*
            r0 = 0
            r1 = r6[r0]
            com.appsflyer.internal.AFd1rSDK r1 = (com.appsflyer.internal.AFd1rSDK) r1
            r2 = 1
            r6 = r6[r2]
            java.lang.String r6 = (java.lang.String) r6
            r2 = 2
            int r3 = r2 % r2
            int r3 = com.appsflyer.internal.AFg1iSDK.AFKeystoreWrapper
            int r3 = r3 + 79
            int r4 = r3 % 128
            com.appsflyer.internal.AFg1iSDK.values = r4
            int r3 = r3 % r2
            r4 = 0
            java.lang.String r5 = "CACHED_CHANNEL"
            if (r3 == 0) goto L25
            java.lang.String r3 = r1.getMonetizationNetwork(r5, r4)
            r4 = 56
            int r4 = r4 / r0
            if (r3 == 0) goto L2c
            goto L2b
        L25:
            java.lang.String r3 = r1.getMonetizationNetwork(r5, r4)
            if (r3 == 0) goto L2c
        L2b:
            return r3
        L2c:
            r1.AFAdRevenueData(r5, r6)
            int r0 = com.appsflyer.internal.AFg1iSDK.AFKeystoreWrapper
            int r0 = r0 + 31
            int r1 = r0 % 128
            com.appsflyer.internal.AFg1iSDK.values = r1
            int r0 = r0 % r2
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.appsflyer.internal.AFg1iSDK.getMonetizationNetwork(java.lang.Object[]):java.lang.Object");
    }

    private static String AFAdRevenueData(String str) {
        int i = 2 % 2;
        int i2 = values + 103;
        AFKeystoreWrapper = i2 % 128;
        int i3 = i2 % 2;
        try {
            Object objInvoke = Class.forName("android.os.SystemProperties").getMethod("get", String.class).invoke(null, str);
            Intrinsics.checkNotNull(objInvoke, "");
            String str2 = (String) objInvoke;
            int i4 = values + 67;
            AFKeystoreWrapper = i4 % 128;
            int i5 = i4 % 2;
            return str2;
        } catch (Throwable th) {
            AFLogger.afErrorLog(th.getMessage(), th);
            return null;
        }
    }

    private final String getMediationNetwork(String str) {
        String revenue;
        int i = 2 % 2;
        int i2 = values + 25;
        AFKeystoreWrapper = i2 % 128;
        if (i2 % 2 == 0) {
            revenue = this.component3.getRevenue(str);
            int i3 = 50 / 0;
        } else {
            revenue = this.component3.getRevenue(str);
        }
        int i4 = AFKeystoreWrapper + 79;
        values = i4 % 128;
        if (i4 % 2 == 0) {
            return revenue;
        }
        throw null;
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x004e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final java.lang.String AFInAppEventType() {
        /*
            Method dump skipped, instructions count: 255
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.appsflyer.internal.AFg1iSDK.AFInAppEventType():java.lang.String");
    }

    private static /* synthetic */ Object equals(Object[] objArr) {
        String str = (String) objArr[0];
        int i = 2 % 2;
        if (str == null) {
            return null;
        }
        int i2 = AFKeystoreWrapper + 123;
        values = i2 % 128;
        int i3 = i2 % 2;
        try {
            if (StringsKt.trim((CharSequence) str).toString().length() <= 0) {
                return null;
            }
            int i4 = values + 89;
            AFKeystoreWrapper = i4 % 128;
            int i5 = i4 % 2;
            return new File(StringsKt.trim((CharSequence) str).toString());
        } catch (Throwable th) {
            AFLogger.afErrorLog(th.getMessage(), th);
            return null;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0017  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private static boolean getCurrencyIso4217Code(java.io.File r3) {
        /*
            r0 = 2
            int r1 = r0 % r0
            int r1 = com.appsflyer.internal.AFg1iSDK.AFKeystoreWrapper
            int r1 = r1 + 87
            int r2 = r1 % 128
            com.appsflyer.internal.AFg1iSDK.values = r2
            int r1 = r1 % r0
            r2 = 0
            if (r1 == 0) goto L15
            r1 = 92
            int r1 = r1 / r2
            if (r3 == 0) goto L1f
            goto L17
        L15:
            if (r3 == 0) goto L1f
        L17:
            boolean r3 = r3.exists()
            if (r3 != 0) goto L1e
            goto L1f
        L1e:
            return r2
        L1f:
            int r3 = com.appsflyer.internal.AFg1iSDK.values
            int r3 = r3 + 81
            int r1 = r3 % 128
            com.appsflyer.internal.AFg1iSDK.AFKeystoreWrapper = r1
            int r3 = r3 % r0
            if (r3 == 0) goto L2c
            r3 = 1
            return r3
        L2c:
            r3 = 0
            throw r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.appsflyer.internal.AFg1iSDK.getCurrencyIso4217Code(java.io.File):boolean");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v0, types: [int] */
    /* JADX WARN: Type inference failed for: r5v1 */
    /* JADX WARN: Type inference failed for: r5v12 */
    /* JADX WARN: Type inference failed for: r5v13 */
    /* JADX WARN: Type inference failed for: r5v14 */
    /* JADX WARN: Type inference failed for: r5v15 */
    /* JADX WARN: Type inference failed for: r5v16 */
    /* JADX WARN: Type inference failed for: r5v2, types: [java.io.Reader] */
    /* JADX WARN: Type inference failed for: r5v3 */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:24:0x006a -> B:40:0x0095). Please report as a decompilation issue!!! */
    private static /* synthetic */ Object component3(Object[] objArr) {
        InputStreamReader inputStreamReader;
        Properties properties;
        File file = (File) objArr[0];
        String str = (String) objArr[1];
        int i = 2 % 2;
        int i2 = values + 69;
        ?? r5 = i2 % 128;
        AFKeystoreWrapper = r5;
        int i3 = i2 % 2;
        try {
            try {
                if (file == null) {
                    int i4 = r5 + 97;
                    values = i4 % 128;
                    if (i4 % 2 != 0) {
                        int i5 = 61 / 0;
                    }
                    return null;
                }
                try {
                    properties = new Properties();
                    inputStreamReader = new InputStreamReader(new FileInputStream(file), Charset.defaultCharset());
                } catch (FileNotFoundException unused) {
                    inputStreamReader = null;
                } catch (Throwable th) {
                    th = th;
                    inputStreamReader = null;
                }
                try {
                    properties.load(inputStreamReader);
                    AFLogger.afInfoLog("Found PreInstall property!");
                    String property = properties.getProperty(str);
                    try {
                        inputStreamReader.close();
                    } catch (Throwable th2) {
                        AFLogger.afErrorLog(th2.getMessage(), th2);
                    }
                    return property;
                } catch (FileNotFoundException unused2) {
                    AFLogger.afDebugLog("PreInstall file wasn't found: " + file.getAbsolutePath());
                    if (inputStreamReader != null) {
                        inputStreamReader.close();
                        r5 = inputStreamReader;
                    } else {
                        int i6 = AFKeystoreWrapper + 15;
                        values = i6 % 128;
                        int i7 = i6 % 2;
                        r5 = inputStreamReader;
                    }
                    return null;
                } catch (Throwable th3) {
                    th = th3;
                    AFLogger.afErrorLog(th.getMessage(), th);
                    r5 = inputStreamReader;
                    if (inputStreamReader != null) {
                        inputStreamReader.close();
                        r5 = inputStreamReader;
                    }
                    return null;
                }
            } catch (Throwable th4) {
                if (r5 != 0) {
                    try {
                        r5.close();
                    } catch (Throwable th5) {
                        AFLogger.afErrorLog(th5.getMessage(), th5);
                    }
                }
                throw th4;
            }
        } catch (Throwable th6) {
            AFLogger.afErrorLog(th6.getMessage(), th6);
            r5 = r5;
        }
    }

    private final boolean AFKeystoreWrapper() {
        int i = 2 % 2;
        int i2 = AFKeystoreWrapper + 73;
        values = i2 % 128;
        int i3 = i2 % 2;
        if (!((AppsFlyerProperties) getCurrencyIso4217Code(new Object[]{this}, 1273246331, -1273246327, System.identityHashCode(this))).getBoolean(AppsFlyerProperties.COLLECT_ANDROID_ID_FORCE_BY_USER, false)) {
            int i4 = values + 125;
            AFKeystoreWrapper = i4 % 128;
            int i5 = i4 % 2;
            if (!((AppsFlyerProperties) getCurrencyIso4217Code(new Object[]{this}, 1273246331, -1273246327, System.identityHashCode(this))).getBoolean(AppsFlyerProperties.COLLECT_IMEI_FORCE_BY_USER, false)) {
                AFb1rSDK.getRevenue();
                if (AFb1rSDK.getRevenue(this.getMonetizationNetwork)) {
                    int i6 = values + 13;
                    AFKeystoreWrapper = i6 % 128;
                    if (i6 % 2 != 0) {
                        return false;
                    }
                    Object obj = null;
                    obj.hashCode();
                    throw null;
                }
            }
        }
        return true;
    }

    private static void getRevenue(Map<String, Object> map, AFa1oSDK aFa1oSDK) {
        Intrinsics.checkNotNullParameter(map, "");
        Intrinsics.checkNotNullParameter(aFa1oSDK, "");
        String str = aFa1oSDK.areAllFieldsValid;
        if (str != null) {
            map.put("eventName", str);
            map.put("eventValue", new JSONObject(aFa1oSDK.getCurrencyIso4217Code == null ? new HashMap() : aFa1oSDK.getCurrencyIso4217Code).toString());
        }
    }

    private static String getRevenue(File file, String str) {
        return (String) getCurrencyIso4217Code(new Object[]{file, str}, 2000545293, -2000545286, (int) System.currentTimeMillis());
    }

    private static File getRevenue(String str) {
        return (File) getCurrencyIso4217Code(new Object[]{str}, 1393711468, -1393711457, (int) System.currentTimeMillis());
    }

    private static String getMediationNetwork(AFd1rSDK aFd1rSDK, String str) {
        return (String) getCurrencyIso4217Code(new Object[]{aFd1rSDK, str}, -1548056329, 1548056332, (int) System.currentTimeMillis());
    }

    private void i(Map<String, Object> map) throws NoSuchAlgorithmException, PackageManager.NameNotFoundException, CertificateException {
        getCurrencyIso4217Code(new Object[]{this, map}, -1748783943, 1748783953, System.identityHashCode(this));
    }

    private void getCurrencyIso4217Code(Map<String, Object> map, String str) throws NoSuchAlgorithmException, PackageManager.NameNotFoundException, CertificateException {
        getCurrencyIso4217Code(new Object[]{this, map, str}, 86217130, -86217129, System.identityHashCode(this));
    }

    private static void getRevenue(Map<String, Object> map, String str) throws NoSuchAlgorithmException, PackageManager.NameNotFoundException, CertificateException {
        getCurrencyIso4217Code(new Object[]{map, str}, -830168679, 830168685, (int) System.currentTimeMillis());
    }

    private boolean copy() {
        return ((Boolean) getCurrencyIso4217Code(new Object[]{this}, -156743048, 156743056, System.identityHashCode(this))).booleanValue();
    }

    private String component1() {
        return (String) getCurrencyIso4217Code(new Object[]{this}, -505986928, 505986930, System.identityHashCode(this));
    }

    private String getMonetizationNetwork() throws NoSuchAlgorithmException, PackageManager.NameNotFoundException, CertificateException {
        return (String) getCurrencyIso4217Code(new Object[]{this}, 76539304, -76539295, System.identityHashCode(this));
    }

    @Override // com.appsflyer.internal.AFg1kSDK
    public final void getMediationNetwork(AFa1oSDK aFa1oSDK) throws NoSuchAlgorithmException, PackageManager.NameNotFoundException, CertificateException {
        getCurrencyIso4217Code(new Object[]{this, aFa1oSDK}, 1541874918, -1541874906, System.identityHashCode(this));
    }

    private final void component1(Map<String, Object> map) throws NoSuchAlgorithmException, PackageManager.NameNotFoundException, CertificateException {
        getCurrencyIso4217Code(new Object[]{this, map}, -1208384822, 1208384822, System.identityHashCode(this));
    }

    @Override // com.appsflyer.internal.AFg1kSDK
    public final void getMonetizationNetwork(AFa1oSDK aFa1oSDK) throws NoSuchAlgorithmException, PackageManager.NameNotFoundException, CertificateException {
        getCurrencyIso4217Code(new Object[]{this, aFa1oSDK}, -1645166160, 1645166165, System.identityHashCode(this));
    }

    private final AppsFlyerProperties getRevenue() {
        return (AppsFlyerProperties) getCurrencyIso4217Code(new Object[]{this}, 1273246331, -1273246327, System.identityHashCode(this));
    }
}
