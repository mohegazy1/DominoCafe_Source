package com.appsflyer.internal;

import android.graphics.ImageFormat;
import android.os.Build;
import android.text.TextUtils;
import com.appsflyer.AFLogger;
import com.appsflyer.internal.AFd1eSDK;
import com.facebook.devicerequests.internal.DeviceRequestsHelper;
import com.facebook.internal.ServerProtocol;
import com.google.common.net.HttpHeaders;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.TimeUnit;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import org.json.JSONObject;

/* loaded from: classes.dex */
public final class AFd1iSDK implements AFd1eSDK {
    private static int $10 = 0;
    private static int $11 = 1;
    private static int copy = 1;
    private static long copydefault = 4316357171685541830L;
    private static char equals = 11893;
    private static int hashCode = 0;
    private static int toString = -2046375994;
    private AFd1kSDK AFAdRevenueData;
    private final String areAllFieldsValid;
    private AFd1eSDK.AFa1vSDK component1;
    private final Lazy component2;
    private final Lazy component3;
    private final Lazy component4;
    private final Lazy getCurrencyIso4217Code;
    private final Lazy getMediationNetwork;
    private final Lazy getMonetizationNetwork;
    private final Lazy getRevenue;

    public static /* synthetic */ Object getRevenue(Object[] objArr, int i, int i2, int i3) {
        int i4 = (i * (-589)) + (i2 * 591);
        int i5 = ~i2;
        int i6 = ~i3;
        int i7 = (~(i5 | i)) | (~(i5 | i6)) | (~(i6 | i));
        int i8 = ~i;
        int i9 = i4 + (((~(i3 | i8 | i2)) | i7) * 590) + (i7 * (-1180)) + (((~(i8 | i6)) | (~(i2 | i6))) * 590);
        if (i9 == 1) {
            Map map = (Map) objArr[0];
            List list = (List) objArr[1];
            int i10 = 2 % 2;
            int i11 = hashCode + 89;
            copy = i11 % 128;
            int i12 = i11 % 2;
            Map mapMapOf = MapsKt.mapOf(TuplesKt.to("deviceInfo", map), TuplesKt.to("excs", AFe1xSDK.getMonetizationNetwork(list)));
            int i13 = copy + 35;
            hashCode = i13 % 128;
            int i14 = i13 % 2;
            return mapMapOf;
        }
        if (i9 != 2) {
            return i9 != 3 ? i9 != 4 ? getRevenue(objArr) : getMonetizationNetwork(objArr) : AFAdRevenueData(objArr);
        }
        AFd1iSDK aFd1iSDK = (AFd1iSDK) objArr[0];
        int i15 = 2 % 2;
        int i16 = copy + 85;
        hashCode = i16 % 128;
        int i17 = i16 % 2;
        AFd1rSDK aFd1rSDK = (AFd1rSDK) aFd1iSDK.getRevenue.getValue();
        int i18 = hashCode + 23;
        copy = i18 % 128;
        int i19 = i18 % 2;
        return aFd1rSDK;
    }

    public AFd1iSDK(AFd1kSDK aFd1kSDK) {
        Intrinsics.checkNotNullParameter(aFd1kSDK, "");
        this.AFAdRevenueData = aFd1kSDK;
        this.getMonetizationNetwork = LazyKt.lazy(new Function0<AFf1aSDK>() { // from class: com.appsflyer.internal.AFd1iSDK.3
            @Override // kotlin.jvm.functions.Function0
            /* renamed from: getMediationNetwork, reason: merged with bridge method [inline-methods] */
            public final AFf1aSDK invoke() {
                AFf1aSDK aFf1aSDKComponent2 = ((AFd1kSDK) AFd1iSDK.getRevenue(new Object[]{AFd1iSDK.this}, 83028355, -83028355, (int) System.currentTimeMillis())).component2();
                Intrinsics.checkNotNullExpressionValue(aFf1aSDKComponent2, "");
                return aFf1aSDKComponent2;
            }

            {
                super(0);
            }
        });
        this.getCurrencyIso4217Code = LazyKt.lazy(new Function0<AFd1qSDK>() { // from class: com.appsflyer.internal.AFd1iSDK.5
            @Override // kotlin.jvm.functions.Function0
            /* renamed from: getCurrencyIso4217Code, reason: merged with bridge method [inline-methods] */
            public final AFd1qSDK invoke() {
                AFd1qSDK mediationNetwork = ((AFd1kSDK) AFd1iSDK.getRevenue(new Object[]{AFd1iSDK.this}, 83028355, -83028355, (int) System.currentTimeMillis())).getMediationNetwork();
                Intrinsics.checkNotNullExpressionValue(mediationNetwork, "");
                return mediationNetwork;
            }

            {
                super(0);
            }
        });
        this.getRevenue = LazyKt.lazy(new Function0<AFd1rSDK>() { // from class: com.appsflyer.internal.AFd1iSDK.2
            @Override // kotlin.jvm.functions.Function0
            /* renamed from: getCurrencyIso4217Code, reason: merged with bridge method [inline-methods] */
            public final AFd1rSDK invoke() {
                AFd1rSDK revenue = ((AFd1kSDK) AFd1iSDK.getRevenue(new Object[]{AFd1iSDK.this}, 83028355, -83028355, (int) System.currentTimeMillis())).getRevenue();
                Intrinsics.checkNotNullExpressionValue(revenue, "");
                return revenue;
            }

            {
                super(0);
            }
        });
        this.getMediationNetwork = LazyKt.lazy(new Function0<AFg1wSDK>() { // from class: com.appsflyer.internal.AFd1iSDK.9
            @Override // kotlin.jvm.functions.Function0
            /* renamed from: getMediationNetwork, reason: merged with bridge method [inline-methods] */
            public final AFg1wSDK invoke() {
                AFg1wSDK aFg1wSDKAFKeystoreWrapper = ((AFd1kSDK) AFd1iSDK.getRevenue(new Object[]{AFd1iSDK.this}, 83028355, -83028355, (int) System.currentTimeMillis())).AFKeystoreWrapper();
                Intrinsics.checkNotNullExpressionValue(aFg1wSDKAFKeystoreWrapper, "");
                return aFg1wSDKAFKeystoreWrapper;
            }

            {
                super(0);
            }
        });
        this.component4 = LazyKt.lazy(new Function0<ExecutorService>() { // from class: com.appsflyer.internal.AFd1iSDK.4
            @Override // kotlin.jvm.functions.Function0
            /* renamed from: getCurrencyIso4217Code, reason: merged with bridge method [inline-methods] */
            public final ExecutorService invoke() {
                ExecutorService monetizationNetwork = ((AFd1kSDK) AFd1iSDK.getRevenue(new Object[]{AFd1iSDK.this}, 83028355, -83028355, (int) System.currentTimeMillis())).getMonetizationNetwork();
                Intrinsics.checkNotNullExpressionValue(monetizationNetwork, "");
                return monetizationNetwork;
            }

            {
                super(0);
            }
        });
        this.areAllFieldsValid = "6.15.2";
        this.component2 = LazyKt.lazy(new Function0<AFd1jSDK>() { // from class: com.appsflyer.internal.AFd1iSDK.1
            @Override // kotlin.jvm.functions.Function0
            /* renamed from: getRevenue, reason: merged with bridge method [inline-methods] */
            public final AFd1jSDK invoke() {
                AFd1nSDK aFd1nSDKValues = AFd1iSDK.getCurrencyIso4217Code(AFd1iSDK.this).values();
                Intrinsics.checkNotNullExpressionValue(aFd1nSDKValues, "");
                return new AFd1jSDK(aFd1nSDKValues);
            }

            {
                super(0);
            }
        });
        this.component3 = LazyKt.lazy(new Function0<AFd1cSDK>() { // from class: com.appsflyer.internal.AFd1iSDK.8
            @Override // kotlin.jvm.functions.Function0
            /* renamed from: getMonetizationNetwork, reason: merged with bridge method [inline-methods] */
            public final AFd1cSDK invoke() {
                return new AFd1cSDK(AFd1iSDK.this.getRevenue());
            }

            {
                super(0);
            }
        });
    }

    private static /* synthetic */ Object getRevenue(Object[] objArr) {
        AFd1iSDK aFd1iSDK = (AFd1iSDK) objArr[0];
        int i = 2 % 2;
        int i2 = copy + 73;
        hashCode = i2 % 128;
        int i3 = i2 % 2;
        AFd1kSDK aFd1kSDK = aFd1iSDK.AFAdRevenueData;
        if (i3 != 0) {
            int i4 = 25 / 0;
        }
        return aFd1kSDK;
    }

    private static /* synthetic */ Object getMonetizationNetwork(Object[] objArr) {
        AFd1iSDK aFd1iSDK = (AFd1iSDK) objArr[0];
        int i = 2 % 2;
        int i2 = hashCode + 107;
        copy = i2 % 128;
        int i3 = i2 % 2;
        AFf1aSDK aFf1aSDK = (AFf1aSDK) aFd1iSDK.getMonetizationNetwork.getValue();
        if (i3 == 0) {
            int i4 = 73 / 0;
        }
        int i5 = hashCode + 119;
        copy = i5 % 128;
        int i6 = i5 % 2;
        return aFf1aSDK;
    }

    private final AFd1qSDK AFAdRevenueData() {
        int i = 2 % 2;
        int i2 = copy + 115;
        hashCode = i2 % 128;
        if (i2 % 2 != 0) {
            throw null;
        }
        AFd1qSDK aFd1qSDK = (AFd1qSDK) this.getCurrencyIso4217Code.getValue();
        int i3 = hashCode + 1;
        copy = i3 % 128;
        if (i3 % 2 != 0) {
            return aFd1qSDK;
        }
        throw null;
    }

    private final AFg1wSDK component1() {
        int i = 2 % 2;
        int i2 = copy + 39;
        hashCode = i2 % 128;
        int i3 = i2 % 2;
        AFg1wSDK aFg1wSDK = (AFg1wSDK) this.getMediationNetwork.getValue();
        int i4 = copy + 47;
        hashCode = i4 % 128;
        int i5 = i4 % 2;
        return aFg1wSDK;
    }

    private final ExecutorService areAllFieldsValid() {
        int i = 2 % 2;
        int i2 = hashCode + 97;
        copy = i2 % 128;
        int i3 = i2 % 2;
        ExecutorService executorService = (ExecutorService) this.component4.getValue();
        int i4 = hashCode + 57;
        copy = i4 % 128;
        if (i4 % 2 != 0) {
            return executorService;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private final AFh1dSDK component3() {
        int i = 2 % 2;
        AFi1vSDK aFi1vSDK = ((AFf1aSDK) getRevenue(new Object[]{this}, -1136684343, 1136684347, System.identityHashCode(this))).getCurrencyIso4217Code.getRevenue;
        if (aFi1vSDK != null) {
            int i2 = copy + 23;
            hashCode = i2 % 128;
            if (i2 % 2 != 0) {
                AFh1cSDK aFh1cSDK = aFi1vSDK.getRevenue;
                throw null;
            }
            AFh1cSDK aFh1cSDK2 = aFi1vSDK.getRevenue;
            if (aFh1cSDK2 != null) {
                int i3 = copy + 77;
                hashCode = i3 % 128;
                int i4 = i3 % 2;
                AFh1dSDK aFh1dSDK = aFh1cSDK2.getMediationNetwork;
                int i5 = copy + 75;
                hashCode = i5 % 128;
                int i6 = i5 % 2;
                return aFh1dSDK;
            }
        }
        return null;
    }

    public final AFd1hSDK getRevenue() {
        int i = 2 % 2;
        int i2 = hashCode + 121;
        copy = i2 % 128;
        int i3 = i2 % 2;
        AFd1hSDK aFd1hSDK = (AFd1hSDK) this.component2.getValue();
        int i4 = hashCode + 37;
        copy = i4 % 128;
        int i5 = i4 % 2;
        return aFd1hSDK;
    }

    private AFd1bSDK component2() {
        int i = 2 % 2;
        int i2 = hashCode + 7;
        copy = i2 % 128;
        if (i2 % 2 == 0) {
            throw null;
        }
        AFd1bSDK aFd1bSDK = (AFd1bSDK) this.component3.getValue();
        int i3 = copy + 69;
        hashCode = i3 % 128;
        if (i3 % 2 == 0) {
            return aFd1bSDK;
        }
        throw null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void AFAdRevenueData(AFd1iSDK aFd1iSDK, Throwable th, String str) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(aFd1iSDK, "");
        Intrinsics.checkNotNullParameter(th, "");
        Intrinsics.checkNotNullParameter(str, "");
        AFh1dSDK aFh1dSDKComponent3 = aFd1iSDK.component3();
        if (aFh1dSDKComponent3 != null) {
            int i2 = hashCode + 67;
            copy = i2 % 128;
            if (i2 % 2 == 0) {
                if (aFd1iSDK.getMediationNetwork(aFh1dSDKComponent3)) {
                    return;
                }
            } else if (!aFd1iSDK.getMediationNetwork(aFh1dSDKComponent3)) {
                return;
            }
            int i3 = copy + 71;
            hashCode = i3 % 128;
            int i4 = i3 % 2;
            aFd1iSDK.getRevenue().getCurrencyIso4217Code(th, str);
        }
    }

    @Override // com.appsflyer.internal.AFd1eSDK
    public final void getRevenue(final Throwable th, final String str) {
        int i = 2 % 2;
        int i2 = hashCode + 97;
        copy = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(th, "");
        Intrinsics.checkNotNullParameter(str, "");
        areAllFieldsValid().execute(new Runnable() { // from class: com.appsflyer.internal.AFd1iSDK$$ExternalSyntheticLambda2
            @Override // java.lang.Runnable
            public final void run() {
                AFd1iSDK.AFAdRevenueData(this.f$0, th, str);
            }
        });
        int i4 = copy + 95;
        hashCode = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 78 / 0;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void AFAdRevenueData(AFd1iSDK aFd1iSDK) {
        int i = 2 % 2;
        int i2 = copy + 23;
        hashCode = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(aFd1iSDK, "");
        aFd1iSDK.copydefault();
        int i4 = copy + 119;
        hashCode = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 61 / 0;
        }
    }

    @Override // com.appsflyer.internal.AFd1eSDK
    public final void getCurrencyIso4217Code(AFd1eSDK.AFa1vSDK aFa1vSDK) {
        int i = 2 % 2;
        int i2 = hashCode + 105;
        copy = i2 % 128;
        if (i2 % 2 != 0) {
            this.component1 = aFa1vSDK;
            areAllFieldsValid().execute(new Runnable() { // from class: com.appsflyer.internal.AFd1iSDK$$ExternalSyntheticLambda0
                @Override // java.lang.Runnable
                public final void run() {
                    AFd1iSDK.AFAdRevenueData(this.f$0);
                }
            });
        } else {
            this.component1 = aFa1vSDK;
            areAllFieldsValid().execute(new Runnable() { // from class: com.appsflyer.internal.AFd1iSDK$$ExternalSyntheticLambda0
                @Override // java.lang.Runnable
                public final void run() {
                    AFd1iSDK.AFAdRevenueData(this.f$0);
                }
            });
            Object obj = null;
            obj.hashCode();
            throw null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void getMediationNetwork(AFd1iSDK aFd1iSDK) {
        int i = 2 % 2;
        int i2 = copy + 1;
        hashCode = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(aFd1iSDK, "");
            aFd1iSDK.equals();
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        Intrinsics.checkNotNullParameter(aFd1iSDK, "");
        aFd1iSDK.equals();
        int i3 = hashCode + 121;
        copy = i3 % 128;
        int i4 = i3 % 2;
    }

    private static /* synthetic */ Object AFAdRevenueData(Object[] objArr) {
        final AFd1iSDK aFd1iSDK = (AFd1iSDK) objArr[0];
        int i = 2 % 2;
        int i2 = hashCode + 81;
        copy = i2 % 128;
        int i3 = i2 % 2;
        aFd1iSDK.areAllFieldsValid().execute(new Runnable() { // from class: com.appsflyer.internal.AFd1iSDK$$ExternalSyntheticLambda1
            @Override // java.lang.Runnable
            public final void run() {
                AFd1iSDK.getMediationNetwork(this.f$0);
            }
        });
        int i4 = copy + 5;
        hashCode = i4 % 128;
        Object obj = null;
        if (i4 % 2 == 0) {
            return null;
        }
        obj.hashCode();
        throw null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void getMonetizationNetwork(AFd1iSDK aFd1iSDK) {
        int i = 2 % 2;
        int i2 = hashCode + 87;
        copy = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(aFd1iSDK, "");
            aFd1iSDK.copy();
        } else {
            Intrinsics.checkNotNullParameter(aFd1iSDK, "");
            aFd1iSDK.copy();
            throw null;
        }
    }

    @Override // com.appsflyer.internal.AFd1eSDK
    public final void getCurrencyIso4217Code() {
        int i = 2 % 2;
        int i2 = copy + 15;
        hashCode = i2 % 128;
        if (i2 % 2 != 0) {
            areAllFieldsValid().execute(new Runnable() { // from class: com.appsflyer.internal.AFd1iSDK$$ExternalSyntheticLambda3
                @Override // java.lang.Runnable
                public final void run() {
                    AFd1iSDK.getMonetizationNetwork(this.f$0);
                }
            });
            int i3 = 44 / 0;
        } else {
            areAllFieldsValid().execute(new Runnable() { // from class: com.appsflyer.internal.AFd1iSDK$$ExternalSyntheticLambda3
                @Override // java.lang.Runnable
                public final void run() {
                    AFd1iSDK.getMonetizationNetwork(this.f$0);
                }
            });
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private static void a(char c, String str, String str2, String str3, int i, Object[] objArr) {
        char[] charArray;
        char[] charArray2;
        int i2 = 2 % 2;
        if (str3 != null) {
            int i3 = $11 + 45;
            $10 = i3 % 128;
            if (i3 % 2 != 0) {
                charArray = str3.toCharArray();
                int i4 = 4 / 0;
            } else {
                charArray = str3.toCharArray();
            }
        } else {
            charArray = str3;
        }
        char[] cArr = charArray;
        if (str2 != 0) {
            charArray2 = str2.toCharArray();
            int i5 = $11 + 15;
            $10 = i5 % 128;
            int i6 = i5 % 2;
        } else {
            charArray2 = str2;
        }
        char[] cArr2 = charArray2;
        char[] charArray3 = str != null ? str.toCharArray() : str;
        AFk1sSDK aFk1sSDK = new AFk1sSDK();
        int length = charArray3.length;
        char[] cArr3 = new char[length];
        int length2 = cArr.length;
        char[] cArr4 = new char[length2];
        System.arraycopy(charArray3, 0, cArr3, 0, length);
        System.arraycopy(cArr, 0, cArr4, 0, length2);
        cArr3[0] = (char) (cArr3[0] ^ c);
        cArr4[2] = (char) (cArr4[2] + ((char) i));
        int length3 = cArr2.length;
        char[] cArr5 = new char[length3];
        aFk1sSDK.getMediationNetwork = 0;
        while (aFk1sSDK.getMediationNetwork < length3) {
            int i7 = $10 + 119;
            $11 = i7 % 128;
            int i8 = i7 % 2;
            int i9 = (aFk1sSDK.getMediationNetwork + 2) % 4;
            int i10 = (aFk1sSDK.getMediationNetwork + 3) % 4;
            aFk1sSDK.getMonetizationNetwork = (char) (((cArr3[aFk1sSDK.getMediationNetwork % 4] * 32718) + cArr4[i9]) % 65535);
            cArr4[i10] = (char) (((cArr3[i10] * 32718) + cArr4[i9]) / 65535);
            cArr3[i10] = aFk1sSDK.getMonetizationNetwork;
            cArr5[aFk1sSDK.getMediationNetwork] = (char) ((((cArr3[i10] ^ cArr2[aFk1sSDK.getMediationNetwork]) ^ (copydefault ^ 4316357171685541830L)) ^ ((int) (toString ^ 4316357171685541830L))) ^ ((char) (equals ^ 4316357171685541830L)));
            aFk1sSDK.getMediationNetwork++;
        }
        objArr[0] = new String(cArr5);
    }

    /* JADX WARN: Code restructure failed: missing block: B:94:0x0180, code lost:
    
        if (r1.intValue() != (-1)) goto L95;
     */
    /* JADX WARN: Removed duplicated region for block: B:109:0x0220 A[Catch: all -> 0x024f, TryCatch #5 {, blocks: (B:4:0x0002, B:6:0x000a, B:8:0x000f, B:10:0x0025, B:13:0x0050, B:15:0x0056, B:17:0x0065, B:19:0x006d, B:21:0x0078, B:23:0x007c, B:25:0x0090, B:27:0x009a, B:29:0x00a9, B:31:0x00af, B:33:0x00b7, B:35:0x00c6, B:37:0x00cc, B:39:0x00d7, B:48:0x00e9, B:50:0x00ef, B:52:0x00fd, B:54:0x0103, B:56:0x0112, B:58:0x011a, B:60:0x011d, B:67:0x012d, B:69:0x0133, B:71:0x0140, B:73:0x0146, B:75:0x014c, B:77:0x0150, B:79:0x015b, B:86:0x016b, B:92:0x017b, B:96:0x0184, B:110:0x023a, B:112:0x023e, B:114:0x0244, B:115:0x0248, B:98:0x0195, B:100:0x01a0, B:101:0x01bd, B:105:0x01dd, B:107:0x01e0, B:108:0x0205, B:93:0x017c, B:80:0x0160, B:83:0x0165, B:84:0x0166, B:57:0x0117, B:45:0x00e2, B:46:0x00e3, B:32:0x00b4, B:61:0x0124, B:65:0x012b, B:109:0x0220, B:41:0x00dd, B:81:0x0163, B:62:0x0126, B:63:0x0129, B:89:0x0178, B:102:0x01d8, B:103:0x01db), top: B:133:0x0002, inners: #0, #1, #2, #3, #4 }] */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00d7 A[Catch: all -> 0x024f, TRY_LEAVE, TryCatch #5 {, blocks: (B:4:0x0002, B:6:0x000a, B:8:0x000f, B:10:0x0025, B:13:0x0050, B:15:0x0056, B:17:0x0065, B:19:0x006d, B:21:0x0078, B:23:0x007c, B:25:0x0090, B:27:0x009a, B:29:0x00a9, B:31:0x00af, B:33:0x00b7, B:35:0x00c6, B:37:0x00cc, B:39:0x00d7, B:48:0x00e9, B:50:0x00ef, B:52:0x00fd, B:54:0x0103, B:56:0x0112, B:58:0x011a, B:60:0x011d, B:67:0x012d, B:69:0x0133, B:71:0x0140, B:73:0x0146, B:75:0x014c, B:77:0x0150, B:79:0x015b, B:86:0x016b, B:92:0x017b, B:96:0x0184, B:110:0x023a, B:112:0x023e, B:114:0x0244, B:115:0x0248, B:98:0x0195, B:100:0x01a0, B:101:0x01bd, B:105:0x01dd, B:107:0x01e0, B:108:0x0205, B:93:0x017c, B:80:0x0160, B:83:0x0165, B:84:0x0166, B:57:0x0117, B:45:0x00e2, B:46:0x00e3, B:32:0x00b4, B:61:0x0124, B:65:0x012b, B:109:0x0220, B:41:0x00dd, B:81:0x0163, B:62:0x0126, B:63:0x0129, B:89:0x0178, B:102:0x01d8, B:103:0x01db), top: B:133:0x0002, inners: #0, #1, #2, #3, #4 }] */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00e3 A[Catch: all -> 0x024f, TryCatch #5 {, blocks: (B:4:0x0002, B:6:0x000a, B:8:0x000f, B:10:0x0025, B:13:0x0050, B:15:0x0056, B:17:0x0065, B:19:0x006d, B:21:0x0078, B:23:0x007c, B:25:0x0090, B:27:0x009a, B:29:0x00a9, B:31:0x00af, B:33:0x00b7, B:35:0x00c6, B:37:0x00cc, B:39:0x00d7, B:48:0x00e9, B:50:0x00ef, B:52:0x00fd, B:54:0x0103, B:56:0x0112, B:58:0x011a, B:60:0x011d, B:67:0x012d, B:69:0x0133, B:71:0x0140, B:73:0x0146, B:75:0x014c, B:77:0x0150, B:79:0x015b, B:86:0x016b, B:92:0x017b, B:96:0x0184, B:110:0x023a, B:112:0x023e, B:114:0x0244, B:115:0x0248, B:98:0x0195, B:100:0x01a0, B:101:0x01bd, B:105:0x01dd, B:107:0x01e0, B:108:0x0205, B:93:0x017c, B:80:0x0160, B:83:0x0165, B:84:0x0166, B:57:0x0117, B:45:0x00e2, B:46:0x00e3, B:32:0x00b4, B:61:0x0124, B:65:0x012b, B:109:0x0220, B:41:0x00dd, B:81:0x0163, B:62:0x0126, B:63:0x0129, B:89:0x0178, B:102:0x01d8, B:103:0x01db), top: B:133:0x0002, inners: #0, #1, #2, #3, #4 }] */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00e9 A[Catch: all -> 0x024f, PHI: r9
      0x00e9: PHI (r9v24 java.lang.Integer) = (r9v23 java.lang.Integer), (r9v26 java.lang.Integer) binds: [B:47:0x00e7, B:42:0x00de] A[DONT_GENERATE, DONT_INLINE], TryCatch #5 {, blocks: (B:4:0x0002, B:6:0x000a, B:8:0x000f, B:10:0x0025, B:13:0x0050, B:15:0x0056, B:17:0x0065, B:19:0x006d, B:21:0x0078, B:23:0x007c, B:25:0x0090, B:27:0x009a, B:29:0x00a9, B:31:0x00af, B:33:0x00b7, B:35:0x00c6, B:37:0x00cc, B:39:0x00d7, B:48:0x00e9, B:50:0x00ef, B:52:0x00fd, B:54:0x0103, B:56:0x0112, B:58:0x011a, B:60:0x011d, B:67:0x012d, B:69:0x0133, B:71:0x0140, B:73:0x0146, B:75:0x014c, B:77:0x0150, B:79:0x015b, B:86:0x016b, B:92:0x017b, B:96:0x0184, B:110:0x023a, B:112:0x023e, B:114:0x0244, B:115:0x0248, B:98:0x0195, B:100:0x01a0, B:101:0x01bd, B:105:0x01dd, B:107:0x01e0, B:108:0x0205, B:93:0x017c, B:80:0x0160, B:83:0x0165, B:84:0x0166, B:57:0x0117, B:45:0x00e2, B:46:0x00e3, B:32:0x00b4, B:61:0x0124, B:65:0x012b, B:109:0x0220, B:41:0x00dd, B:81:0x0163, B:62:0x0126, B:63:0x0129, B:89:0x0178, B:102:0x01d8, B:103:0x01db), top: B:133:0x0002, inners: #0, #1, #2, #3, #4 }] */
    /* JADX WARN: Removed duplicated region for block: B:52:0x00fd A[Catch: all -> 0x024f, TryCatch #5 {, blocks: (B:4:0x0002, B:6:0x000a, B:8:0x000f, B:10:0x0025, B:13:0x0050, B:15:0x0056, B:17:0x0065, B:19:0x006d, B:21:0x0078, B:23:0x007c, B:25:0x0090, B:27:0x009a, B:29:0x00a9, B:31:0x00af, B:33:0x00b7, B:35:0x00c6, B:37:0x00cc, B:39:0x00d7, B:48:0x00e9, B:50:0x00ef, B:52:0x00fd, B:54:0x0103, B:56:0x0112, B:58:0x011a, B:60:0x011d, B:67:0x012d, B:69:0x0133, B:71:0x0140, B:73:0x0146, B:75:0x014c, B:77:0x0150, B:79:0x015b, B:86:0x016b, B:92:0x017b, B:96:0x0184, B:110:0x023a, B:112:0x023e, B:114:0x0244, B:115:0x0248, B:98:0x0195, B:100:0x01a0, B:101:0x01bd, B:105:0x01dd, B:107:0x01e0, B:108:0x0205, B:93:0x017c, B:80:0x0160, B:83:0x0165, B:84:0x0166, B:57:0x0117, B:45:0x00e2, B:46:0x00e3, B:32:0x00b4, B:61:0x0124, B:65:0x012b, B:109:0x0220, B:41:0x00dd, B:81:0x0163, B:62:0x0126, B:63:0x0129, B:89:0x0178, B:102:0x01d8, B:103:0x01db), top: B:133:0x0002, inners: #0, #1, #2, #3, #4 }] */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0112 A[Catch: all -> 0x024f, TryCatch #5 {, blocks: (B:4:0x0002, B:6:0x000a, B:8:0x000f, B:10:0x0025, B:13:0x0050, B:15:0x0056, B:17:0x0065, B:19:0x006d, B:21:0x0078, B:23:0x007c, B:25:0x0090, B:27:0x009a, B:29:0x00a9, B:31:0x00af, B:33:0x00b7, B:35:0x00c6, B:37:0x00cc, B:39:0x00d7, B:48:0x00e9, B:50:0x00ef, B:52:0x00fd, B:54:0x0103, B:56:0x0112, B:58:0x011a, B:60:0x011d, B:67:0x012d, B:69:0x0133, B:71:0x0140, B:73:0x0146, B:75:0x014c, B:77:0x0150, B:79:0x015b, B:86:0x016b, B:92:0x017b, B:96:0x0184, B:110:0x023a, B:112:0x023e, B:114:0x0244, B:115:0x0248, B:98:0x0195, B:100:0x01a0, B:101:0x01bd, B:105:0x01dd, B:107:0x01e0, B:108:0x0205, B:93:0x017c, B:80:0x0160, B:83:0x0165, B:84:0x0166, B:57:0x0117, B:45:0x00e2, B:46:0x00e3, B:32:0x00b4, B:61:0x0124, B:65:0x012b, B:109:0x0220, B:41:0x00dd, B:81:0x0163, B:62:0x0126, B:63:0x0129, B:89:0x0178, B:102:0x01d8, B:103:0x01db), top: B:133:0x0002, inners: #0, #1, #2, #3, #4 }] */
    /* JADX WARN: Removed duplicated region for block: B:69:0x0133 A[Catch: all -> 0x024f, TryCatch #5 {, blocks: (B:4:0x0002, B:6:0x000a, B:8:0x000f, B:10:0x0025, B:13:0x0050, B:15:0x0056, B:17:0x0065, B:19:0x006d, B:21:0x0078, B:23:0x007c, B:25:0x0090, B:27:0x009a, B:29:0x00a9, B:31:0x00af, B:33:0x00b7, B:35:0x00c6, B:37:0x00cc, B:39:0x00d7, B:48:0x00e9, B:50:0x00ef, B:52:0x00fd, B:54:0x0103, B:56:0x0112, B:58:0x011a, B:60:0x011d, B:67:0x012d, B:69:0x0133, B:71:0x0140, B:73:0x0146, B:75:0x014c, B:77:0x0150, B:79:0x015b, B:86:0x016b, B:92:0x017b, B:96:0x0184, B:110:0x023a, B:112:0x023e, B:114:0x0244, B:115:0x0248, B:98:0x0195, B:100:0x01a0, B:101:0x01bd, B:105:0x01dd, B:107:0x01e0, B:108:0x0205, B:93:0x017c, B:80:0x0160, B:83:0x0165, B:84:0x0166, B:57:0x0117, B:45:0x00e2, B:46:0x00e3, B:32:0x00b4, B:61:0x0124, B:65:0x012b, B:109:0x0220, B:41:0x00dd, B:81:0x0163, B:62:0x0126, B:63:0x0129, B:89:0x0178, B:102:0x01d8, B:103:0x01db), top: B:133:0x0002, inners: #0, #1, #2, #3, #4 }] */
    /* JADX WARN: Removed duplicated region for block: B:75:0x014c A[Catch: all -> 0x024f, TryCatch #5 {, blocks: (B:4:0x0002, B:6:0x000a, B:8:0x000f, B:10:0x0025, B:13:0x0050, B:15:0x0056, B:17:0x0065, B:19:0x006d, B:21:0x0078, B:23:0x007c, B:25:0x0090, B:27:0x009a, B:29:0x00a9, B:31:0x00af, B:33:0x00b7, B:35:0x00c6, B:37:0x00cc, B:39:0x00d7, B:48:0x00e9, B:50:0x00ef, B:52:0x00fd, B:54:0x0103, B:56:0x0112, B:58:0x011a, B:60:0x011d, B:67:0x012d, B:69:0x0133, B:71:0x0140, B:73:0x0146, B:75:0x014c, B:77:0x0150, B:79:0x015b, B:86:0x016b, B:92:0x017b, B:96:0x0184, B:110:0x023a, B:112:0x023e, B:114:0x0244, B:115:0x0248, B:98:0x0195, B:100:0x01a0, B:101:0x01bd, B:105:0x01dd, B:107:0x01e0, B:108:0x0205, B:93:0x017c, B:80:0x0160, B:83:0x0165, B:84:0x0166, B:57:0x0117, B:45:0x00e2, B:46:0x00e3, B:32:0x00b4, B:61:0x0124, B:65:0x012b, B:109:0x0220, B:41:0x00dd, B:81:0x0163, B:62:0x0126, B:63:0x0129, B:89:0x0178, B:102:0x01d8, B:103:0x01db), top: B:133:0x0002, inners: #0, #1, #2, #3, #4 }] */
    /* JADX WARN: Removed duplicated region for block: B:86:0x016b A[Catch: all -> 0x024f, TRY_LEAVE, TryCatch #5 {, blocks: (B:4:0x0002, B:6:0x000a, B:8:0x000f, B:10:0x0025, B:13:0x0050, B:15:0x0056, B:17:0x0065, B:19:0x006d, B:21:0x0078, B:23:0x007c, B:25:0x0090, B:27:0x009a, B:29:0x00a9, B:31:0x00af, B:33:0x00b7, B:35:0x00c6, B:37:0x00cc, B:39:0x00d7, B:48:0x00e9, B:50:0x00ef, B:52:0x00fd, B:54:0x0103, B:56:0x0112, B:58:0x011a, B:60:0x011d, B:67:0x012d, B:69:0x0133, B:71:0x0140, B:73:0x0146, B:75:0x014c, B:77:0x0150, B:79:0x015b, B:86:0x016b, B:92:0x017b, B:96:0x0184, B:110:0x023a, B:112:0x023e, B:114:0x0244, B:115:0x0248, B:98:0x0195, B:100:0x01a0, B:101:0x01bd, B:105:0x01dd, B:107:0x01e0, B:108:0x0205, B:93:0x017c, B:80:0x0160, B:83:0x0165, B:84:0x0166, B:57:0x0117, B:45:0x00e2, B:46:0x00e3, B:32:0x00b4, B:61:0x0124, B:65:0x012b, B:109:0x0220, B:41:0x00dd, B:81:0x0163, B:62:0x0126, B:63:0x0129, B:89:0x0178, B:102:0x01d8, B:103:0x01db), top: B:133:0x0002, inners: #0, #1, #2, #3, #4 }] */
    /* JADX WARN: Removed duplicated region for block: B:93:0x017c A[Catch: all -> 0x024f, TryCatch #5 {, blocks: (B:4:0x0002, B:6:0x000a, B:8:0x000f, B:10:0x0025, B:13:0x0050, B:15:0x0056, B:17:0x0065, B:19:0x006d, B:21:0x0078, B:23:0x007c, B:25:0x0090, B:27:0x009a, B:29:0x00a9, B:31:0x00af, B:33:0x00b7, B:35:0x00c6, B:37:0x00cc, B:39:0x00d7, B:48:0x00e9, B:50:0x00ef, B:52:0x00fd, B:54:0x0103, B:56:0x0112, B:58:0x011a, B:60:0x011d, B:67:0x012d, B:69:0x0133, B:71:0x0140, B:73:0x0146, B:75:0x014c, B:77:0x0150, B:79:0x015b, B:86:0x016b, B:92:0x017b, B:96:0x0184, B:110:0x023a, B:112:0x023e, B:114:0x0244, B:115:0x0248, B:98:0x0195, B:100:0x01a0, B:101:0x01bd, B:105:0x01dd, B:107:0x01e0, B:108:0x0205, B:93:0x017c, B:80:0x0160, B:83:0x0165, B:84:0x0166, B:57:0x0117, B:45:0x00e2, B:46:0x00e3, B:32:0x00b4, B:61:0x0124, B:65:0x012b, B:109:0x0220, B:41:0x00dd, B:81:0x0163, B:62:0x0126, B:63:0x0129, B:89:0x0178, B:102:0x01d8, B:103:0x01db), top: B:133:0x0002, inners: #0, #1, #2, #3, #4 }] */
    /* JADX WARN: Removed duplicated region for block: B:96:0x0184 A[Catch: all -> 0x024f, TryCatch #5 {, blocks: (B:4:0x0002, B:6:0x000a, B:8:0x000f, B:10:0x0025, B:13:0x0050, B:15:0x0056, B:17:0x0065, B:19:0x006d, B:21:0x0078, B:23:0x007c, B:25:0x0090, B:27:0x009a, B:29:0x00a9, B:31:0x00af, B:33:0x00b7, B:35:0x00c6, B:37:0x00cc, B:39:0x00d7, B:48:0x00e9, B:50:0x00ef, B:52:0x00fd, B:54:0x0103, B:56:0x0112, B:58:0x011a, B:60:0x011d, B:67:0x012d, B:69:0x0133, B:71:0x0140, B:73:0x0146, B:75:0x014c, B:77:0x0150, B:79:0x015b, B:86:0x016b, B:92:0x017b, B:96:0x0184, B:110:0x023a, B:112:0x023e, B:114:0x0244, B:115:0x0248, B:98:0x0195, B:100:0x01a0, B:101:0x01bd, B:105:0x01dd, B:107:0x01e0, B:108:0x0205, B:93:0x017c, B:80:0x0160, B:83:0x0165, B:84:0x0166, B:57:0x0117, B:45:0x00e2, B:46:0x00e3, B:32:0x00b4, B:61:0x0124, B:65:0x012b, B:109:0x0220, B:41:0x00dd, B:81:0x0163, B:62:0x0126, B:63:0x0129, B:89:0x0178, B:102:0x01d8, B:103:0x01db), top: B:133:0x0002, inners: #0, #1, #2, #3, #4 }] */
    /* JADX WARN: Removed duplicated region for block: B:97:0x0193  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final synchronized void copydefault() {
        /*
            Method dump skipped, instructions count: 594
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.appsflyer.internal.AFd1iSDK.copydefault():void");
    }

    private final void equals() {
        AFh1dSDK aFh1dSDKComponent3;
        String str;
        int i = 2 % 2;
        int i2 = copy + 111;
        hashCode = i2 % 128;
        if (i2 % 2 != 0) {
            aFh1dSDKComponent3 = component3();
            int i3 = 77 / 0;
            if (aFh1dSDKComponent3 == null) {
                return;
            }
        } else {
            aFh1dSDKComponent3 = component3();
            if (aFh1dSDKComponent3 == null) {
                return;
            }
        }
        int i4 = copy + 1;
        hashCode = i4 % 128;
        if (i4 % 2 == 0) {
            if (!AFAdRevenueData(aFh1dSDKComponent3)) {
                AFh1uSDK.v$default(AFLogger.INSTANCE, AFh1vSDK.EXCEPTION_MANAGER, "skipping", false, 4, null);
                return;
            }
            int i5 = hashCode + 15;
            copy = i5 % 128;
            if (i5 % 2 == 0) {
                AFg1wSDK aFg1wSDKComponent1 = component1();
                str = (String) AFg1wSDK.getCurrencyIso4217Code(new Object[]{aFg1wSDKComponent1}, -1684451992, 1684451992, System.identityHashCode(aFg1wSDKComponent1));
                int i6 = 0 / 0;
                if (str == null) {
                    return;
                }
            } else {
                AFg1wSDK aFg1wSDKComponent12 = component1();
                str = (String) AFg1wSDK.getCurrencyIso4217Code(new Object[]{aFg1wSDKComponent12}, -1684451992, 1684451992, System.identityHashCode(aFg1wSDKComponent12));
                if (str == null) {
                    return;
                }
            }
            String string = new JSONObject((Map) getRevenue(new Object[]{getMonetizationNetwork(aFh1dSDKComponent3), getRevenue().getMonetizationNetwork()}, 563165298, -563165297, (int) System.currentTimeMillis())).toString();
            Intrinsics.checkNotNullExpressionValue(string, "");
            Intrinsics.checkNotNullExpressionValue(str, "");
            getCurrencyIso4217Code(string, str);
            return;
        }
        AFAdRevenueData(aFh1dSDKComponent3);
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private final synchronized void copy() {
        int i = 2 % 2;
        AFh1dSDK aFh1dSDKComponent3 = component3();
        boolean mediationNetwork = false;
        if (aFh1dSDKComponent3 != null) {
            if (aFh1dSDKComponent3.getMonetizationNetwork == -1) {
                ((AFd1rSDK) getRevenue(new Object[]{this}, -1274433155, 1274433157, System.identityHashCode(this))).AFAdRevenueData("af_send_exc_to_server_window");
            } else if (((AFd1rSDK) getRevenue(new Object[]{this}, -1274433155, 1274433157, System.identityHashCode(this))).getMediationNetwork("af_send_exc_to_server_window", -1L) == -1) {
                int i2 = copy + 17;
                hashCode = i2 % 128;
                if (i2 % 2 != 0) {
                    getRevenue(aFh1dSDKComponent3);
                    throw null;
                }
                getRevenue(aFh1dSDKComponent3);
                int i3 = 2 % 2;
            }
            mediationNetwork = getMediationNetwork(aFh1dSDKComponent3);
        } else {
            int i4 = copy + 85;
            hashCode = i4 % 128;
            int i5 = i4 % 2;
            int i6 = 2 % 2;
        }
        AFd1eSDK.AFa1vSDK aFa1vSDK = this.component1;
        if (aFa1vSDK != null) {
            aFa1vSDK.onConfigurationChanged(mediationNetwork);
        }
    }

    private final void getRevenue(AFh1dSDK aFh1dSDK) {
        int i = 2 % 2;
        int i2 = hashCode + 115;
        copy = i2 % 128;
        int i3 = i2 % 2;
        int i4 = aFh1dSDK.getMediationNetwork;
        long jCurrentTimeMillis = System.currentTimeMillis() + TimeUnit.DAYS.toMillis(aFh1dSDK.getMonetizationNetwork);
        AFd1rSDK aFd1rSDK = (AFd1rSDK) getRevenue(new Object[]{this}, -1274433155, 1274433157, System.identityHashCode(this));
        aFd1rSDK.getMonetizationNetwork("af_send_exc_to_server_window", jCurrentTimeMillis);
        aFd1rSDK.AFAdRevenueData("af_send_exc_min", i4);
        int i5 = hashCode + 65;
        copy = i5 % 128;
        int i6 = i5 % 2;
    }

    private final Map<String, String> getMonetizationNetwork(AFh1dSDK aFh1dSDK) {
        int i = 2 % 2;
        Object[] objArr = new Object[1];
        a((char) (35385 - TextUtils.indexOf("", "")), "蛾덙㧛\uef8a", "裘ꁾ뾯￤뎲", "\u0000\u0000\u0000\u0000", ImageFormat.getBitsPerPixel(0) - 609003129, objArr);
        AFd1qSDK aFd1qSDKAFAdRevenueData = AFAdRevenueData();
        Map<String, String> mapMapOf = MapsKt.mapOf(TuplesKt.to(((String) objArr[0]).intern(), Build.BRAND), TuplesKt.to(DeviceRequestsHelper.DEVICE_INFO_MODEL, Build.MODEL), TuplesKt.to("app_id", AFAdRevenueData().getMonetizationNetwork.AFAdRevenueData.getPackageName()), TuplesKt.to("p_ex", new AFb1aSDK().getMediationNetwork()), TuplesKt.to("api", String.valueOf(Build.VERSION.SDK_INT)), TuplesKt.to(ServerProtocol.DIALOG_PARAM_SDK_VERSION, this.areAllFieldsValid), TuplesKt.to("uid", AFb1iSDK.getCurrencyIso4217Code(aFd1qSDKAFAdRevenueData.getMonetizationNetwork, aFd1qSDKAFAdRevenueData.getRevenue)), TuplesKt.to("exc_config", aFh1dSDK.getRevenue()));
        int i2 = copy + 85;
        hashCode = i2 % 128;
        int i3 = i2 % 2;
        return mapMapOf;
    }

    private final void getCurrencyIso4217Code(String str, String str2) {
        int i = 2 % 2;
        int i2 = hashCode + 37;
        copy = i2 % 128;
        int i3 = i2 % 2;
        byte[] bytes = str.getBytes(Charsets.UTF_8);
        Intrinsics.checkNotNullExpressionValue(bytes, "");
        component2().getMediationNetwork(bytes, MapsKt.mapOf(TuplesKt.to(HttpHeaders.AUTHORIZATION, AFb1jSDK.getMonetizationNetwork(str, str2))), 2000);
        int i4 = copy + 3;
        hashCode = i4 % 128;
        int i5 = i4 % 2;
    }

    private final boolean AFAdRevenueData(AFh1dSDK aFh1dSDK) {
        int mediationNetwork;
        int i = 2 % 2;
        int i2 = copy + 103;
        hashCode = i2 % 128;
        int i3 = i2 % 2;
        long jCurrentTimeMillis = System.currentTimeMillis();
        long mediationNetwork2 = ((AFd1rSDK) getRevenue(new Object[]{this}, -1274433155, 1274433157, System.identityHashCode(this))).getMediationNetwork("af_send_exc_to_server_window", -1L);
        if (aFh1dSDK.AFAdRevenueData < TimeUnit.MILLISECONDS.toSeconds(jCurrentTimeMillis)) {
            int i4 = copy + 85;
            hashCode = i4 % 128;
            int i5 = i4 % 2;
            return false;
        }
        if (mediationNetwork2 != -1) {
            int i6 = copy + 21;
            hashCode = i6 % 128;
            if (i6 % 2 != 0) {
                throw null;
            }
            if (mediationNetwork2 >= jCurrentTimeMillis && (mediationNetwork = ((AFd1rSDK) getRevenue(new Object[]{this}, -1274433155, 1274433157, System.identityHashCode(this))).getMediationNetwork("af_send_exc_min", -1)) != -1) {
                int i7 = hashCode + 63;
                copy = i7 % 128;
                int i8 = i7 % 2;
                if (getRevenue().getMediationNetwork() >= mediationNetwork) {
                    return getCurrencyIso4217Code(aFh1dSDK);
                }
            }
            return false;
        }
        return false;
    }

    private final boolean getMediationNetwork(AFh1dSDK aFh1dSDK) {
        int i = 2 % 2;
        int i2 = hashCode + 111;
        copy = i2 % 128;
        if (i2 % 2 != 0) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            long mediationNetwork = ((AFd1rSDK) getRevenue(new Object[]{this}, -1274433155, 1274433157, System.identityHashCode(this))).getMediationNetwork("af_send_exc_to_server_window", -1L);
            if (aFh1dSDK.AFAdRevenueData >= TimeUnit.MILLISECONDS.toSeconds(jCurrentTimeMillis) && mediationNetwork != -1) {
                int i3 = hashCode + 93;
                copy = i3 % 128;
                int i4 = i3 % 2;
                if (mediationNetwork >= jCurrentTimeMillis) {
                    return getCurrencyIso4217Code(aFh1dSDK);
                }
            }
            return false;
        }
        long jCurrentTimeMillis2 = System.currentTimeMillis();
        ((AFd1rSDK) getRevenue(new Object[]{this}, -1274433155, 1274433157, System.identityHashCode(this))).getMediationNetwork("af_send_exc_to_server_window", -1L);
        long j = aFh1dSDK.AFAdRevenueData;
        TimeUnit.MILLISECONDS.toSeconds(jCurrentTimeMillis2);
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private final boolean getCurrencyIso4217Code(AFh1dSDK aFh1dSDK) {
        int i = 2 % 2;
        new AFe1vSDK();
        String str = this.areAllFieldsValid;
        String str2 = aFh1dSDK.getCurrencyIso4217Code;
        Intrinsics.checkNotNullExpressionValue(str2, "");
        boolean monetizationNetwork = AFe1vSDK.getMonetizationNetwork(str, str2);
        int i2 = copy + 65;
        hashCode = i2 % 128;
        if (i2 % 2 == 0) {
            return monetizationNetwork;
        }
        throw null;
    }

    public static final /* synthetic */ AFd1kSDK getCurrencyIso4217Code(AFd1iSDK aFd1iSDK) {
        return (AFd1kSDK) getRevenue(new Object[]{aFd1iSDK}, 83028355, -83028355, (int) System.currentTimeMillis());
    }

    private static Map<String, Object> getRevenue(Map<String, ? extends Object> map, List<AFd1fSDK> list) {
        return (Map) getRevenue(new Object[]{map, list}, 563165298, -563165297, (int) System.currentTimeMillis());
    }

    @Override // com.appsflyer.internal.AFd1eSDK
    public final void getMonetizationNetwork() {
        getRevenue(new Object[]{this}, -1727873549, 1727873552, System.identityHashCode(this));
    }

    private final AFd1rSDK component4() {
        return (AFd1rSDK) getRevenue(new Object[]{this}, -1274433155, 1274433157, System.identityHashCode(this));
    }

    private final AFf1aSDK getMediationNetwork() {
        return (AFf1aSDK) getRevenue(new Object[]{this}, -1136684343, 1136684347, System.identityHashCode(this));
    }
}
