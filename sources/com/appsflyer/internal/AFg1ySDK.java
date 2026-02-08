package com.appsflyer.internal;

import android.os.Process;
import android.os.SystemClock;
import android.text.TextUtils;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;

/* loaded from: classes.dex */
public final class AFg1ySDK {
    private static int $10 = 0;
    private static int $11 = 1;
    private static long getCurrencyIso4217Code = 0;
    private static int getMediationNetwork = 1;
    private static int getMonetizationNetwork;

    /* JADX WARN: Removed duplicated region for block: B:8:0x0016  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final com.appsflyer.internal.AFi1tSDK getMediationNetwork(com.appsflyer.internal.AFi1vSDK r5, java.lang.String r6, java.lang.String r7, java.lang.String r8) {
        /*
            r4 = this;
            r0 = 2
            int r1 = r0 % r0
            int r1 = com.appsflyer.internal.AFg1ySDK.getMediationNetwork
            int r2 = r1 + 37
            int r3 = r2 % 128
            com.appsflyer.internal.AFg1ySDK.getMonetizationNetwork = r3
            int r2 = r2 % r0
            r3 = 0
            if (r2 == 0) goto L14
            r2 = 4
            int r2 = r2 / r3
            if (r5 == 0) goto L36
            goto L16
        L14:
            if (r5 == 0) goto L36
        L16:
            if (r7 == 0) goto L36
            if (r8 == 0) goto L36
            int r1 = r1 + 91
            int r2 = r1 % 128
            com.appsflyer.internal.AFg1ySDK.getMonetizationNetwork = r2
            int r1 = r1 % r0
            com.appsflyer.internal.AFi1tSDK r5 = getMonetizationNetwork(r5, r6, r7, r8)
            int r6 = com.appsflyer.internal.AFg1ySDK.getMonetizationNetwork
            int r6 = r6 + 37
            int r7 = r6 % 128
            com.appsflyer.internal.AFg1ySDK.getMediationNetwork = r7
            int r6 = r6 % r0
            if (r6 == 0) goto L31
            return r5
        L31:
            r5 = 0
            r5.hashCode()
            throw r5
        L36:
            com.appsflyer.internal.AFi1tSDK r5 = new com.appsflyer.internal.AFi1tSDK
            com.appsflyer.internal.AFi1wSDK r6 = com.appsflyer.internal.AFi1wSDK.INTERNAL_ERROR
            r5.<init>(r3, r6)
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.appsflyer.internal.AFg1ySDK.getMediationNetwork(com.appsflyer.internal.AFi1vSDK, java.lang.String, java.lang.String, java.lang.String):com.appsflyer.internal.AFi1tSDK");
    }

    private static AFi1tSDK getMonetizationNetwork(AFi1vSDK aFi1vSDK, String str, String str2, String str3) {
        String string;
        if (str == null) {
            return new AFi1tSDK(aFi1vSDK.getCurrencyIso4217Code == AFi1zSDK.DEFAULT, AFi1wSDK.NA);
        }
        Object[] objArr = new Object[1];
        a("ᕨ侻ꃊԑ縤퍲㖞溨쏰␉饒\uf273咍觘\ue2e5䜴롙ᵮ瞹\ua8c7ക昭\udb4d㶖隧쯰Ⰱ腞啕岏뇔\ueae7伍ꁞը羶탁㕥渼썉▕黕\uf3f0呫褨\ue27d䒂맒ዼ県ꡞ\u0d65枰\ud8c3㷫阿쭄ⷡ蚧\ufbcf尛넯\uea73䳷", (SystemClock.elapsedRealtime() > 0L ? 1 : (SystemClock.elapsedRealtime() == 0L ? 0 : -1)) + 23250, objArr);
        String strIntern = ((String) objArr[0]).intern();
        if (aFi1vSDK.getCurrencyIso4217Code != AFi1zSDK.CUSTOM) {
            string = "";
            str3 = strIntern;
        } else {
            string = new StringBuilder(str2).reverse().toString();
        }
        boolean zEquals = getMediationNetwork(new StringBuilder(str3).reverse().toString(), aFi1vSDK.AFAdRevenueData, "android", "v1", string).equals(str);
        return new AFi1tSDK(zEquals, zEquals ? AFi1wSDK.SUCCESS : AFi1wSDK.FAILURE);
    }

    private static void a(String str, int i, Object[] objArr) {
        int i2 = 2 % 2;
        int i3 = $10 + 21;
        int i4 = i3 % 128;
        $11 = i4;
        int i5 = i3 % 2;
        char[] charArray = str;
        if (str != null) {
            int i6 = i4 + 107;
            $10 = i6 % 128;
            int i7 = i6 % 2;
            charArray = str.toCharArray();
        }
        char[] cArr = charArray;
        AFk1rSDK aFk1rSDK = new AFk1rSDK();
        aFk1rSDK.AFAdRevenueData = i;
        int length = cArr.length;
        long[] jArr = new long[length];
        aFk1rSDK.getMediationNetwork = 0;
        while (aFk1rSDK.getMediationNetwork < cArr.length) {
            int i8 = $10 + 31;
            $11 = i8 % 128;
            int i9 = i8 % 2;
            jArr[aFk1rSDK.getMediationNetwork] = (cArr[aFk1rSDK.getMediationNetwork] ^ (aFk1rSDK.getMediationNetwork * aFk1rSDK.AFAdRevenueData)) ^ (getCurrencyIso4217Code ^ 7264887542928058188L);
            aFk1rSDK.getMediationNetwork++;
        }
        char[] cArr2 = new char[length];
        aFk1rSDK.getMediationNetwork = 0;
        while (aFk1rSDK.getMediationNetwork < cArr.length) {
            int i10 = $11 + 35;
            $10 = i10 % 128;
            int i11 = i10 % 2;
            cArr2[aFk1rSDK.getMediationNetwork] = (char) jArr[aFk1rSDK.getMediationNetwork];
            aFk1rSDK.getMediationNetwork++;
        }
        objArr[0] = new String(cArr2);
    }

    private static String getMediationNetwork(String str, String str2, String str3, String str4, String str5) throws NoSuchAlgorithmException, InvalidKeyException {
        int i = 2 % 2;
        int i2 = getMonetizationNetwork + 101;
        getMediationNetwork = i2 % 128;
        int i3 = i2 % 2;
        String monetizationNetwork = AFb1jSDK.getMonetizationNetwork(TextUtils.join("\u2063", new String[]{str2, str3, str4, str5, ""}), str);
        if (monetizationNetwork.length() < 12) {
            int i4 = getMediationNetwork + 49;
            getMonetizationNetwork = i4 % 128;
            if (i4 % 2 == 0) {
                return monetizationNetwork;
            }
            throw null;
        }
        return monetizationNetwork.substring(0, 12);
    }

    static void getRevenue() {
        getCurrencyIso4217Code = -2677878734856900073L;
    }

    static {
        getRevenue();
        Process.getElapsedCpuTime();
        int i = getMonetizationNetwork + 125;
        getMediationNetwork = i % 128;
        if (i % 2 == 0) {
            int i2 = 77 / 0;
        }
    }
}
