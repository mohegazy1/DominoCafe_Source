package com.appsflyer.internal;

import android.adservices.measurement.MeasurementManager;
import android.content.Context;
import android.net.Uri;
import android.os.OutcomeReceiver;
import androidx.core.util.HalfKt$$ExternalSyntheticApiModelOutline0;
import androidx.print.PrintHelper$$ExternalSyntheticApiModelOutline0;
import com.appsflyer.AFLogger;
import com.google.android.gms.location.DeviceOrientationRequest;
import java.util.Map;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.TimeUnit;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* loaded from: classes.dex */
public final class AFf1hSDK extends AFe1eSDK<Unit> {
    private final AFd1nSDK areAllFieldsValid;
    private final String component1;
    private final AFd1qSDK component2;
    private final ExecutorService component3;
    private final AFg1kSDK component4;
    private final AFg1wSDK hashCode;

    @Override // com.appsflyer.internal.AFe1eSDK
    public final boolean getMediationNetwork() {
        return false;
    }

    @Override // com.appsflyer.internal.AFe1eSDK
    public final long getMonetizationNetwork() {
        return DeviceOrientationRequest.OUTPUT_PERIOD_DEFAULT;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AFf1hSDK(AFd1kSDK aFd1kSDK, String str) {
        super(AFf1zSDK.REGISTER_TRIGGER, new AFf1zSDK[]{AFf1zSDK.RC_CDN, AFf1zSDK.CONVERSION}, "RegisterTrigger");
        Intrinsics.checkNotNullParameter(aFd1kSDK, "");
        Intrinsics.checkNotNullParameter(str, "");
        this.component1 = str;
        ExecutorService monetizationNetwork = aFd1kSDK.getMonetizationNetwork();
        Intrinsics.checkNotNullExpressionValue(monetizationNetwork, "");
        this.component3 = monetizationNetwork;
        AFd1qSDK mediationNetwork = aFd1kSDK.getMediationNetwork();
        Intrinsics.checkNotNullExpressionValue(mediationNetwork, "");
        this.component2 = mediationNetwork;
        AFd1nSDK aFd1nSDKValues = aFd1kSDK.values();
        Intrinsics.checkNotNullExpressionValue(aFd1nSDKValues, "");
        this.areAllFieldsValid = aFd1nSDKValues;
        AFg1kSDK aFg1kSDKComponent1 = aFd1kSDK.component1();
        Intrinsics.checkNotNullExpressionValue(aFg1kSDKComponent1, "");
        this.component4 = aFg1kSDKComponent1;
        AFg1wSDK aFg1wSDKAFKeystoreWrapper = aFd1kSDK.AFKeystoreWrapper();
        Intrinsics.checkNotNullExpressionValue(aFg1wSDKAFKeystoreWrapper, "");
        this.hashCode = aFg1wSDKAFKeystoreWrapper;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0, types: [T, com.appsflyer.internal.AFe1cSDK] */
    @Override // com.appsflyer.internal.AFe1eSDK
    public final AFe1cSDK AFAdRevenueData() {
        MeasurementManager measurementManagerM192m;
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        objectRef.element = AFe1cSDK.FAILURE;
        CountDownLatch countDownLatch = new CountDownLatch(1);
        try {
            Context context = this.areAllFieldsValid.AFAdRevenueData;
            if (context != null && (measurementManagerM192m = PrintHelper$$ExternalSyntheticApiModelOutline0.m192m(context.getSystemService(PrintHelper$$ExternalSyntheticApiModelOutline0.m$4()))) != null) {
                new AFj1jSDK(this.component2, null, 2, null);
                Uri.Builder builderBuildUpon = Uri.parse(AFj1jSDK.getCurrencyIso4217Code()).buildUpon();
                String monetizationNetwork = this.component2.getMonetizationNetwork();
                if (monetizationNetwork == null) {
                    monetizationNetwork = "";
                }
                AFd1qSDK aFd1qSDK = this.component2;
                Map mapMutableMapOf = MapsKt.mutableMapOf(TuplesKt.to("event_name", this.component1), TuplesKt.to("app_id", this.component2.getMonetizationNetwork.AFAdRevenueData.getPackageName()), TuplesKt.to("app_version", AFb1qSDK.getMediationNetwork(aFd1qSDK.getMonetizationNetwork.AFAdRevenueData, aFd1qSDK.getMonetizationNetwork.AFAdRevenueData.getPackageName())), TuplesKt.to("sdk_version", AFd1qSDK.getRevenue()), TuplesKt.to("api_version", AFd1qSDK.getCurrencyIso4217Code()), TuplesKt.to("timestamp", String.valueOf(this.component4.getCurrencyIso4217Code())), TuplesKt.to("request_id", AFd1qSDK.getMediationNetwork()), TuplesKt.to("gaid", monetizationNetwork));
                AFd1qSDK aFd1qSDK2 = this.component2;
                String currencyIso4217Code = AFb1iSDK.getCurrencyIso4217Code(aFd1qSDK2.getMonetizationNetwork, aFd1qSDK2.getRevenue);
                if (currencyIso4217Code != null) {
                    mapMutableMapOf.put("appsflyer_id", currencyIso4217Code);
                }
                Long lAFAdRevenueData = this.component4.AFAdRevenueData();
                if (lAFAdRevenueData != null) {
                    mapMutableMapOf.put("install_time", String.valueOf(lAFAdRevenueData.longValue()));
                }
                for (Map.Entry entry : mapMutableMapOf.entrySet()) {
                    builderBuildUpon.appendQueryParameter((String) entry.getKey(), (String) entry.getValue());
                }
                Uri uriBuild = builderBuildUpon.build();
                Intrinsics.checkNotNullExpressionValue(uriBuild, "");
                measurementManagerM192m.registerTrigger(uriBuild, this.component3, HalfKt$$ExternalSyntheticApiModelOutline0.m109m((Object) new AFa1vSDK(objectRef, countDownLatch, this)));
            }
            countDownLatch.await(4L, TimeUnit.SECONDS);
        } catch (Throwable th) {
            AFLogger.INSTANCE.e(AFh1vSDK.PRIVACY_SANDBOX, "Error occurred: " + th.getMessage(), th, false, false, false, true);
        }
        return (AFe1cSDK) objectRef.element;
    }

    public static final class AFa1vSDK implements OutcomeReceiver<Object, Exception> {
        private /* synthetic */ AFf1hSDK AFAdRevenueData;
        private /* synthetic */ Ref.ObjectRef<AFe1cSDK> getCurrencyIso4217Code;
        private /* synthetic */ CountDownLatch getMonetizationNetwork;

        AFa1vSDK(Ref.ObjectRef<AFe1cSDK> objectRef, CountDownLatch countDownLatch, AFf1hSDK aFf1hSDK) {
            this.getCurrencyIso4217Code = objectRef;
            this.getMonetizationNetwork = countDownLatch;
            this.AFAdRevenueData = aFf1hSDK;
        }

        @Override // android.os.OutcomeReceiver
        public final /* synthetic */ void onError(Throwable th) {
            Exception exc = (Exception) th;
            Intrinsics.checkNotNullParameter(exc, "");
            AFf1hSDK.getMonetizationNetwork(exc);
            this.getMonetizationNetwork.countDown();
        }

        /* JADX WARN: Type inference failed for: r0v1, types: [T, com.appsflyer.internal.AFe1cSDK] */
        @Override // android.os.OutcomeReceiver
        public final void onResult(Object obj) {
            Intrinsics.checkNotNullParameter(obj, "");
            this.getCurrencyIso4217Code.element = AFe1cSDK.SUCCESS;
            this.getMonetizationNetwork.countDown();
        }
    }

    public static final /* synthetic */ void getMonetizationNetwork(Throwable th) {
        AFLogger.INSTANCE.e(AFh1vSDK.PRIVACY_SANDBOX, "Error occurred: " + th.getMessage(), th, false, false, false, true);
    }
}
