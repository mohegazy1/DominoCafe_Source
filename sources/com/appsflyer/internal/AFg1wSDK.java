package com.appsflyer.internal;

import android.content.Context;
import android.graphics.Color;
import android.os.SystemClock;
import android.view.View;
import com.appsflyer.AFLogger;
import com.appsflyer.internal.AFg1uSDK;
import java.lang.reflect.Constructor;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes.dex */
public final class AFg1wSDK {
    private static int $10 = 0;
    private static int $11 = 1;
    private static int component2 = 0;
    private static int[] component3 = {-822670749, 1075086223, 147004145, 479090167, -532315947, 551557374, 1465503631, -1445164187, -1205793421, -530934650, 1110614146, 1724100027, -1279723807, 1741964355, -470761703, -2125897653, 1290985041, -235853772};
    private static int copy = 1;
    private final AFd1nSDK AFAdRevenueData;
    private volatile String areAllFieldsValid;
    private volatile String component4;
    private long getCurrencyIso4217Code;
    private final AFg1uSDK getMediationNetwork;
    Map<String, Object> getRevenue;
    private boolean getMonetizationNetwork = false;
    private volatile boolean component1 = false;

    public static /* synthetic */ Object getCurrencyIso4217Code(Object[] objArr, int i, int i2, int i3) {
        int i4 = ~i2;
        int i5 = ~i3;
        int i6 = ~(i4 | i5);
        int i7 = ~i;
        int i8 = (i * 371) + (i2 * 371) + ((i6 | (~(i7 | i3))) * (-370));
        int i9 = (~(i3 | i4)) | (~(i5 | i7));
        int i10 = ~(i | i2);
        int i11 = i8 + ((i9 | i10) * (-370)) + (i10 * 370);
        if (i11 == 1) {
            AFg1wSDK aFg1wSDK = (AFg1wSDK) objArr[0];
            String str = (String) objArr[1];
            int i12 = 2 % 2;
            int i13 = component2 + 107;
            copy = i13 % 128;
            int i14 = i13 % 2;
            aFg1wSDK.areAllFieldsValid = str;
            int i15 = component2 + 103;
            copy = i15 % 128;
            int i16 = i15 % 2;
            return null;
        }
        if (i11 == 2) {
            return AFAdRevenueData(objArr);
        }
        AFg1wSDK aFg1wSDK2 = (AFg1wSDK) objArr[0];
        int i17 = 2 % 2;
        int i18 = component2 + 61;
        copy = i18 % 128;
        int i19 = i18 % 2;
        String str2 = aFg1wSDK2.component4;
        int i20 = component2 + 53;
        copy = i20 % 128;
        int i21 = i20 % 2;
        return str2;
    }

    public AFg1wSDK(AFd1nSDK aFd1nSDK, AFg1uSDK aFg1uSDK) {
        this.AFAdRevenueData = aFd1nSDK;
        this.getMediationNetwork = aFg1uSDK;
    }

    public final void getCurrencyIso4217Code(String str) {
        int i = 2 % 2;
        int i2 = copy + 121;
        component2 = i2 % 128;
        int i3 = i2 % 2;
        this.component4 = str;
        int i4 = component2 + 65;
        copy = i4 % 128;
        if (i4 % 2 == 0) {
            throw null;
        }
    }

    public final boolean getCurrencyIso4217Code() {
        int i = 2 % 2;
        int i2 = component2 + 99;
        copy = i2 % 128;
        int i3 = i2 % 2;
        boolean z = this.component1;
        if (i3 == 0) {
            int i4 = 49 / 0;
        }
        return z;
    }

    public final void getCurrencyIso4217Code(boolean z) {
        int i = 2 % 2;
        int i2 = copy + 109;
        component2 = i2 % 128;
        if (i2 % 2 == 0) {
            this.component1 = z;
            return;
        }
        this.component1 = z;
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String getRevenue() {
        int i = 2 % 2;
        int i2 = copy + 61;
        component2 = i2 % 128;
        int i3 = i2 % 2;
        String str = this.areAllFieldsValid;
        int i4 = copy + 55;
        component2 = i4 % 128;
        int i5 = i4 % 2;
        return str;
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x00ca  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.String getRevenue(com.appsflyer.internal.AFd1rSDK r9) {
        /*
            r8 = this;
            java.lang.String r0 = "use cached IMEI: "
            r1 = 2
            int r2 = r1 % r1
            com.appsflyer.AppsFlyerProperties r2 = com.appsflyer.AppsFlyerProperties.getInstance()
            java.lang.String r3 = "collectIMEI"
            r4 = 0
            boolean r2 = r2.getBoolean(r3, r4)
            java.lang.String r3 = "imeiCached"
            r4 = 0
            java.lang.String r5 = r9.getMonetizationNetwork(r3, r4)
            if (r2 == 0) goto Lc3
            java.lang.String r2 = r8.areAllFieldsValid
            boolean r2 = com.appsflyer.internal.AFc1sSDK.getRevenue(r2)
            if (r2 == 0) goto Lc3
            com.appsflyer.internal.AFd1nSDK r2 = r8.AFAdRevenueData
            android.content.Context r2 = r2.AFAdRevenueData
            if (r2 == 0) goto Lca
            int r6 = com.appsflyer.internal.AFg1wSDK.component2
            int r6 = r6 + 117
            int r7 = r6 % 128
            com.appsflyer.internal.AFg1wSDK.copy = r7
            int r6 = r6 % r1
            if (r6 == 0) goto Lbc
            boolean r6 = getMonetizationNetwork(r2)
            r7 = 1
            r6 = r6 ^ r7
            if (r6 == r7) goto Lca
            java.lang.String r6 = "phone"
            java.lang.Object r2 = r2.getSystemService(r6)     // Catch: java.lang.Exception -> L6f java.lang.reflect.InvocationTargetException -> L95
            android.telephony.TelephonyManager r2 = (android.telephony.TelephonyManager) r2     // Catch: java.lang.Exception -> L6f java.lang.reflect.InvocationTargetException -> L95
            java.lang.Class r6 = r2.getClass()     // Catch: java.lang.Exception -> L6f java.lang.reflect.InvocationTargetException -> L95
            java.lang.String r7 = "getDeviceId"
            java.lang.reflect.Method r6 = r6.getMethod(r7, r4)     // Catch: java.lang.Exception -> L6f java.lang.reflect.InvocationTargetException -> L95
            java.lang.Object r2 = r6.invoke(r2, r4)     // Catch: java.lang.Exception -> L6f java.lang.reflect.InvocationTargetException -> L95
            java.lang.String r2 = (java.lang.String) r2     // Catch: java.lang.Exception -> L6f java.lang.reflect.InvocationTargetException -> L95
            if (r2 == 0) goto L56
            goto Lcb
        L56:
            if (r5 == 0) goto L64
            java.lang.String r2 = java.lang.String.valueOf(r5)     // Catch: java.lang.Exception -> L6f java.lang.reflect.InvocationTargetException -> L95
            java.lang.String r2 = r0.concat(r2)     // Catch: java.lang.Exception -> L6f java.lang.reflect.InvocationTargetException -> L95
            com.appsflyer.AFLogger.afDebugLog(r2)     // Catch: java.lang.Exception -> L6f java.lang.reflect.InvocationTargetException -> L95
            goto L65
        L64:
            r5 = r4
        L65:
            int r0 = com.appsflyer.internal.AFg1wSDK.component2
            int r0 = r0 + 53
            int r2 = r0 % 128
            com.appsflyer.internal.AFg1wSDK.copy = r2
            int r0 = r0 % r1
            goto Lba
        L6f:
            r1 = move-exception
            if (r5 == 0) goto L7e
            java.lang.String r2 = java.lang.String.valueOf(r5)
            java.lang.String r0 = r0.concat(r2)
            com.appsflyer.AFLogger.afDebugLog(r0)
            goto L7f
        L7e:
            r5 = r4
        L7f:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r2 = "WARNING: Can't collect IMEI: other reason: "
            r0.<init>(r2)
            java.lang.String r2 = r1.getMessage()
            r0.append(r2)
            java.lang.String r0 = r0.toString()
            com.appsflyer.AFLogger.afErrorLog(r0, r1)
            goto Lba
        L95:
            r1 = move-exception
            if (r5 == 0) goto La4
            java.lang.String r2 = java.lang.String.valueOf(r5)
            java.lang.String r0 = r0.concat(r2)
            com.appsflyer.AFLogger.afDebugLog(r0)
            goto La5
        La4:
            r5 = r4
        La5:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r2 = "WARNING: Can't collect IMEI because of missing permissions: "
            r0.<init>(r2)
            java.lang.String r2 = r1.getMessage()
            r0.append(r2)
            java.lang.String r0 = r0.toString()
            com.appsflyer.AFLogger.afErrorLog(r0, r1)
        Lba:
            r2 = r5
            goto Lcb
        Lbc:
            getMonetizationNetwork(r2)
            r4.hashCode()
            throw r4
        Lc3:
            java.lang.String r0 = r8.areAllFieldsValid
            if (r0 == 0) goto Lca
            java.lang.String r2 = r8.areAllFieldsValid
            goto Lcb
        Lca:
            r2 = r4
        Lcb:
            boolean r0 = com.appsflyer.internal.AFc1sSDK.getRevenue(r2)
            if (r0 != 0) goto Ld5
            r9.AFAdRevenueData(r3, r2)
            return r2
        Ld5:
            java.lang.String r9 = "IMEI was not collected."
            com.appsflyer.AFLogger.afInfoLog(r9)
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.appsflyer.internal.AFg1wSDK.getRevenue(com.appsflyer.internal.AFd1rSDK):java.lang.String");
    }

    private static /* synthetic */ Object AFAdRevenueData(Object[] objArr) {
        int i = 2 % 2;
        AFd1pSDK aFd1pSDK = new AFd1pSDK((Map) objArr[1], ((AFg1wSDK) objArr[0]).AFAdRevenueData.AFAdRevenueData);
        int i2 = component2 + 89;
        copy = i2 % 128;
        if (i2 % 2 != 0) {
            return aFd1pSDK;
        }
        throw null;
    }

    private static void a(int[] iArr, int i, Object[] objArr) {
        int length;
        int[] iArr2;
        int i2 = 2 % 2;
        AFk1pSDK aFk1pSDK = new AFk1pSDK();
        char[] cArr = new char[4];
        char[] cArr2 = new char[iArr.length * 2];
        int[] iArr3 = component3;
        if (iArr3 != null) {
            int length2 = iArr3.length;
            int[] iArr4 = new int[length2];
            int i3 = 0;
            while (i3 < length2) {
                int i4 = $11 + 27;
                $10 = i4 % 128;
                if (i4 % 2 != 0) {
                    iArr4[i3] = (int) (iArr3[i3] ^ 7040698834646313678L);
                } else {
                    iArr4[i3] = (int) (iArr3[i3] ^ 7040698834646313678L);
                    i3++;
                }
            }
            iArr3 = iArr4;
        }
        int length3 = iArr3.length;
        int[] iArr5 = new int[length3];
        int[] iArr6 = component3;
        if (iArr6 != null) {
            int i5 = $10 + 11;
            $11 = i5 % 128;
            if (i5 % 2 == 0) {
                length = iArr6.length;
                iArr2 = new int[length];
            } else {
                length = iArr6.length;
                iArr2 = new int[length];
            }
            for (int i6 = 0; i6 < length; i6++) {
                iArr2[i6] = (int) (iArr6[i6] ^ 7040698834646313678L);
            }
            iArr6 = iArr2;
        }
        System.arraycopy(iArr6, 0, iArr5, 0, length3);
        aFk1pSDK.AFAdRevenueData = 0;
        while (aFk1pSDK.AFAdRevenueData < iArr.length) {
            cArr[0] = (char) (iArr[aFk1pSDK.AFAdRevenueData] >> 16);
            cArr[1] = (char) iArr[aFk1pSDK.AFAdRevenueData];
            cArr[2] = (char) (iArr[aFk1pSDK.AFAdRevenueData + 1] >> 16);
            cArr[3] = (char) iArr[aFk1pSDK.AFAdRevenueData + 1];
            aFk1pSDK.getCurrencyIso4217Code = (cArr[0] << 16) + cArr[1];
            aFk1pSDK.getMonetizationNetwork = (cArr[2] << 16) + cArr[3];
            AFk1pSDK.getCurrencyIso4217Code(iArr5);
            for (int i7 = 0; i7 < 16; i7++) {
                aFk1pSDK.getCurrencyIso4217Code ^= iArr5[i7];
                aFk1pSDK.getMonetizationNetwork = AFk1pSDK.getRevenue(aFk1pSDK.getCurrencyIso4217Code) ^ aFk1pSDK.getMonetizationNetwork;
                int i8 = aFk1pSDK.getCurrencyIso4217Code;
                aFk1pSDK.getCurrencyIso4217Code = aFk1pSDK.getMonetizationNetwork;
                aFk1pSDK.getMonetizationNetwork = i8;
            }
            int i9 = aFk1pSDK.getCurrencyIso4217Code;
            aFk1pSDK.getCurrencyIso4217Code = aFk1pSDK.getMonetizationNetwork;
            aFk1pSDK.getMonetizationNetwork = i9;
            aFk1pSDK.getMonetizationNetwork ^= iArr5[16];
            aFk1pSDK.getCurrencyIso4217Code ^= iArr5[17];
            int i10 = aFk1pSDK.getCurrencyIso4217Code;
            int i11 = aFk1pSDK.getMonetizationNetwork;
            cArr[0] = (char) (aFk1pSDK.getCurrencyIso4217Code >>> 16);
            cArr[1] = (char) aFk1pSDK.getCurrencyIso4217Code;
            cArr[2] = (char) (aFk1pSDK.getMonetizationNetwork >>> 16);
            cArr[3] = (char) aFk1pSDK.getMonetizationNetwork;
            AFk1pSDK.getCurrencyIso4217Code(iArr5);
            cArr2[aFk1pSDK.AFAdRevenueData * 2] = cArr[0];
            cArr2[(aFk1pSDK.AFAdRevenueData * 2) + 1] = cArr[1];
            cArr2[(aFk1pSDK.AFAdRevenueData * 2) + 2] = cArr[2];
            cArr2[(aFk1pSDK.AFAdRevenueData * 2) + 3] = cArr[3];
            aFk1pSDK.AFAdRevenueData += 2;
        }
        objArr[0] = new String(cArr2, 0, i);
    }

    public final Map<String, Object> getCurrencyIso4217Code(Map<String, Object> map) {
        int i = 2 % 2;
        try {
            try {
                Object[] objArr = {map, this.AFAdRevenueData.AFAdRevenueData};
                Object declaredConstructor = AFa1vSDK.registerClient.get(-1068415224);
                if (declaredConstructor == null) {
                    declaredConstructor = ((Class) AFa1vSDK.getRevenue(Color.blue(0) + 37, 360 - (SystemClock.elapsedRealtime() > 0L ? 1 : (SystemClock.elapsedRealtime() == 0L ? 0 : -1)), (char) (40289 - View.combineMeasuredStates(0, 0)))).getDeclaredConstructor(Map.class, Context.class);
                    AFa1vSDK.registerClient.put(-1068415224, declaredConstructor);
                }
                Map<String, Object> map2 = (Map) ((Constructor) declaredConstructor).newInstance(objArr);
                int i2 = copy + 71;
                component2 = i2 % 128;
                if (i2 % 2 == 0) {
                    return map2;
                }
                throw null;
            } catch (Throwable th) {
                Throwable cause = th.getCause();
                if (cause != null) {
                    throw cause;
                }
                throw th;
            }
        } catch (Throwable th2) {
            AFLogger.afErrorLogForExcManagerOnly("AFCksmV3: reflection init failed", th2);
            return new HashMap();
        }
    }

    public static void getCurrencyIso4217Code(AFa1oSDK aFa1oSDK) {
        int i = 2 % 2;
        try {
            new AFb1sSDK(aFa1oSDK).afInfoLog();
            int i2 = component2 + 35;
            copy = i2 % 128;
            int i3 = i2 % 2;
        } catch (Exception e) {
            AFLogger.afErrorLogForExcManagerOnly("native: reflection init failed", e);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0033  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void AFAdRevenueData(java.util.Map<java.lang.String, java.lang.Object> r6, com.appsflyer.internal.AFd1qSDK r7) throws java.lang.NumberFormatException {
        /*
            r0 = 2
            int r1 = r0 % r0
            java.lang.String r1 = r7.getCurrencyIso4217Code
            boolean r1 = com.appsflyer.internal.AFc1sSDK.getRevenue(r1)
            r2 = 8
            r3 = 0
            if (r1 == 0) goto L3d
            int r1 = com.appsflyer.internal.AFg1wSDK.component2
            int r1 = r1 + 69
            int r4 = r1 % 128
            com.appsflyer.internal.AFg1wSDK.copy = r4
            int r1 = r1 % r0
            java.lang.String r4 = "com.appsflyer.security.uuid"
            if (r1 != 0) goto L29
            java.lang.String r1 = r7.getRevenue(r4)
            boolean r4 = com.appsflyer.internal.AFc1sSDK.getRevenue(r1)
            r5 = 57
            int r5 = r5 / r3
            if (r4 == 0) goto L37
            goto L33
        L29:
            java.lang.String r1 = r7.getRevenue(r4)
            boolean r4 = com.appsflyer.internal.AFc1sSDK.getRevenue(r1)
            if (r4 == 0) goto L37
        L33:
            java.lang.String r1 = com.appsflyer.internal.AFd1qSDK.getMediationNetwork()
        L37:
            java.lang.String r1 = r1.substring(r3, r2)
            r7.getCurrencyIso4217Code = r1
        L3d:
            java.lang.String r7 = r7.getCurrencyIso4217Code
            r1 = 6
            int[] r1 = new int[r1]     // Catch: java.lang.Exception -> L91
            r1 = {x009c: FILL_ARRAY_DATA , data: [1091213027, 1132401161, -1174855883, -1091241639, -1587464187, 1289805057} // fill-array     // Catch: java.lang.Exception -> L91
            int r4 = android.view.ViewConfiguration.getTouchSlop()     // Catch: java.lang.Exception -> L91
            int r2 = r4 >> 8
            int r2 = 12 - r2
            r4 = 1
            java.lang.Object[] r4 = new java.lang.Object[r4]     // Catch: java.lang.Exception -> L91
            a(r1, r2, r4)     // Catch: java.lang.Exception -> L91
            r1 = r4[r3]     // Catch: java.lang.Exception -> L91
            java.lang.String r1 = (java.lang.String) r1     // Catch: java.lang.Exception -> L91
            java.lang.String r1 = r1.intern()     // Catch: java.lang.Exception -> L91
            java.lang.Object r1 = r6.get(r1)     // Catch: java.lang.Exception -> L91
            java.lang.String r1 = java.lang.String.valueOf(r1)     // Catch: java.lang.Exception -> L91
            long r1 = java.lang.Long.parseLong(r1)     // Catch: java.lang.Exception -> L91
            char[] r7 = r7.toCharArray()     // Catch: java.lang.Exception -> L91
            r4 = 94
            long r1 = r1 % r4
            int r2 = (int) r1
            int r2 = r2 + 33
            int r1 = com.appsflyer.internal.AFg1wSDK.copy
            int r1 = r1 + 57
            int r4 = r1 % 128
            com.appsflyer.internal.AFg1wSDK.component2 = r4
            int r1 = r1 % r0
        L7a:
            int r0 = r7.length     // Catch: java.lang.Exception -> L91
            if (r3 >= r0) goto L86
            char r0 = r7[r3]     // Catch: java.lang.Exception -> L91
            r0 = r0 ^ r2
            char r0 = (char) r0     // Catch: java.lang.Exception -> L91
            r7[r3] = r0     // Catch: java.lang.Exception -> L91
            int r3 = r3 + 1
            goto L7a
        L86:
            java.lang.String r0 = "sbid"
            java.lang.String r1 = new java.lang.String     // Catch: java.lang.Exception -> L91
            r1.<init>(r7)     // Catch: java.lang.Exception -> L91
            r6.put(r0, r1)     // Catch: java.lang.Exception -> L91
            return
        L91:
            r6 = move-exception
            com.appsflyer.AFLogger r7 = com.appsflyer.AFLogger.INSTANCE
            com.appsflyer.internal.AFh1vSDK r0 = com.appsflyer.internal.AFh1vSDK.GENERAL
            java.lang.String r1 = "Exception occurred while generating sbid "
            r7.e(r0, r1, r6)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.appsflyer.internal.AFg1wSDK.AFAdRevenueData(java.util.Map, com.appsflyer.internal.AFd1qSDK):void");
    }

    public final Map<String, Object> getMediationNetwork() {
        int i = 2 % 2;
        HashMap map = new HashMap();
        if (!areAllFieldsValid()) {
            if (this.getMonetizationNetwork) {
                this.getRevenue = new HashMap();
                component2();
                this.getRevenue.put("error", "pending LVL response");
                map.put("lvl", this.getRevenue);
                int i2 = component2 + 73;
                copy = i2 % 128;
                if (i2 % 2 == 0) {
                    int i3 = 5 % 2;
                }
            }
        } else {
            int i4 = component2 + 65;
            copy = i4 % 128;
            int i5 = i4 % 2;
            map.put("lvl", this.getRevenue);
        }
        return map;
    }

    private boolean areAllFieldsValid() {
        int i = 2 % 2;
        Map<String, Object> map = this.getRevenue;
        if (map != null) {
            int i2 = copy + 3;
            component2 = i2 % 128;
            if (i2 % 2 != 0) {
                map.isEmpty();
                throw null;
            }
            if (!map.isEmpty()) {
                int i3 = component2 + 97;
                copy = i3 % 128;
                return i3 % 2 != 0;
            }
        }
        return false;
    }

    public final boolean getMonetizationNetwork() {
        int i = 2 % 2;
        int i2 = copy + 19;
        component2 = i2 % 128;
        int i3 = i2 % 2;
        if (this.getMonetizationNetwork && (!areAllFieldsValid())) {
            return true;
        }
        int i4 = component2 + 41;
        copy = i4 % 128;
        if (i4 % 2 != 0) {
            return false;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final void getMediationNetwork(AFd1qSDK aFd1qSDK) {
        int i = 2 % 2;
        this.getCurrencyIso4217Code = System.currentTimeMillis();
        this.getMonetizationNetwork = this.getMediationNetwork.getMediationNetwork(getMonetizationNetwork(aFd1qSDK), this.AFAdRevenueData.AFAdRevenueData, new AFg1uSDK.AFa1vSDK() { // from class: com.appsflyer.internal.AFg1wSDK.4
            @Override // com.appsflyer.internal.AFg1uSDK.AFa1vSDK
            public final void AFAdRevenueData(String str, String str2) {
                AFg1wSDK.this.getRevenue = new ConcurrentHashMap();
                AFg1wSDK.this.getRevenue.put("signedData", str);
                AFg1wSDK.this.getRevenue.put("signature", str2);
                AFg1wSDK.this.component2();
                AFLogger.afInfoLog("Successfully retrieved Google LVL data.");
            }

            @Override // com.appsflyer.internal.AFg1uSDK.AFa1vSDK
            public final void getCurrencyIso4217Code(String str, Exception exc) {
                AFg1wSDK.this.getRevenue = new ConcurrentHashMap();
                String message = exc.getMessage();
                if (message == null) {
                    message = "unknown";
                }
                AFg1wSDK.this.component2();
                AFg1wSDK.this.getRevenue.put("error", message);
                AFLogger.afErrorLog(str, exc, true, true, false);
            }
        });
        int i2 = component2 + 9;
        copy = i2 % 128;
        int i3 = i2 % 2;
    }

    private long getMonetizationNetwork(AFd1qSDK aFd1qSDK) {
        int i = 2 % 2;
        StringBuilder sb = new StringBuilder();
        sb.append(AFb1iSDK.getCurrencyIso4217Code(aFd1qSDK.getMonetizationNetwork, aFd1qSDK.getRevenue));
        sb.append(component4());
        long revenue = AFb1jSDK.getRevenue(sb.toString());
        int i2 = component2 + 11;
        copy = i2 % 128;
        if (i2 % 2 != 0) {
            return revenue;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private long component4() {
        int i = 2 % 2;
        int i2 = copy + 29;
        component2 = i2 % 128;
        if (i2 % 2 == 0) {
            return this.getCurrencyIso4217Code;
        }
        throw null;
    }

    final void component2() {
        int i = 2 % 2;
        int i2 = copy + 91;
        component2 = i2 % 128;
        int i3 = i2 % 2;
        this.getRevenue.put("ttr", Long.valueOf(System.currentTimeMillis() - this.getCurrencyIso4217Code));
        this.getRevenue.put("lvl_timestamp", Long.valueOf(component4()));
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0048  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private static boolean getMonetizationNetwork(android.content.Context r5) {
        /*
            r0 = 2
            int r1 = r0 % r0
            int r1 = com.appsflyer.internal.AFg1wSDK.component2
            int r1 = r1 + 23
            int r2 = r1 % 128
            com.appsflyer.internal.AFg1wSDK.copy = r2
            int r1 = r1 % r0
            com.appsflyer.AppsFlyerProperties r1 = com.appsflyer.AppsFlyerProperties.getInstance()
            java.lang.String r2 = "collectAndroidIdForceByUser"
            r3 = 0
            boolean r1 = r1.getBoolean(r2, r3)
            r2 = 1
            if (r1 == r2) goto L48
            int r1 = com.appsflyer.internal.AFg1wSDK.component2
            int r1 = r1 + 41
            int r4 = r1 % 128
            com.appsflyer.internal.AFg1wSDK.copy = r4
            int r1 = r1 % r0
            java.lang.String r4 = "collectIMEIForceByUser"
            if (r1 != 0) goto L32
            com.appsflyer.AppsFlyerProperties r1 = com.appsflyer.AppsFlyerProperties.getInstance()
            boolean r1 = r1.getBoolean(r4, r3)
            if (r1 == 0) goto L3d
            goto L48
        L32:
            com.appsflyer.AppsFlyerProperties r1 = com.appsflyer.AppsFlyerProperties.getInstance()
            boolean r1 = r1.getBoolean(r4, r3)
            if (r1 == 0) goto L3d
            goto L48
        L3d:
            com.appsflyer.internal.AFb1rSDK.getRevenue()
            boolean r5 = com.appsflyer.internal.AFb1rSDK.getRevenue(r5)
            r5 = r5 ^ r2
            if (r5 == r2) goto L51
            return r3
        L48:
            int r5 = com.appsflyer.internal.AFg1wSDK.copy
            int r5 = r5 + 15
            int r1 = r5 % 128
            com.appsflyer.internal.AFg1wSDK.component2 = r1
            int r5 = r5 % r0
        L51:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.appsflyer.internal.AFg1wSDK.getMonetizationNetwork(android.content.Context):boolean");
    }

    public final Map<String, Object> getMonetizationNetwork(Map<String, Object> map) {
        return (Map) getCurrencyIso4217Code(new Object[]{this, map}, 896699170, -896699168, System.identityHashCode(this));
    }

    public final String AFAdRevenueData() {
        return (String) getCurrencyIso4217Code(new Object[]{this}, -1684451992, 1684451992, System.identityHashCode(this));
    }

    public final void getRevenue(String str) {
        getCurrencyIso4217Code(new Object[]{this, str}, 1318882910, -1318882909, System.identityHashCode(this));
    }
}
