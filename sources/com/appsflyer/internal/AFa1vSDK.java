package com.appsflyer.internal;

import java.util.Map;

/* loaded from: classes.dex */
public class AFa1vSDK {
    private static final byte[] $$a = null;
    private static final int $$b = 0;
    private static int $10 = 0;
    private static int $11 = 1;
    public static final Map AFInAppEventParameterName;
    private static Object AFLogger;
    private static long afInfoLog;
    private static byte[] d;
    private static byte[] e;
    private static long force;
    private static byte i;
    public static final Map registerClient;
    private static Object unregisterClient;
    private static long w;

    private static String $$c(short s, int i2, int i3) {
        int i4 = 2 % 2;
        int i5 = $11 + 119;
        int i6 = i5 % 128;
        $10 = i6;
        int i7 = i5 % 2;
        int i8 = -s;
        int i9 = (i8 * 881) + 104839;
        int i10 = ~i8;
        int i11 = ~(i10 | (-120));
        int i12 = ~(i10 | i2);
        int i13 = (i12 & i11) | (i11 ^ i12);
        int i14 = ~(((-120) & i2) | ((-120) ^ i2));
        int i15 = -(-(((i13 & i14) | (i13 ^ i14)) * (-880)));
        int i16 = (i9 ^ i15) + ((i9 & i15) << 1);
        int i17 = ~i8;
        int i18 = ~i2;
        int i19 = ~(i17 | i18);
        int i20 = ~((i8 & i2) | (i8 ^ i2));
        int i21 = i16 + (((i19 & 119) | (i19 ^ 119) | i20) * (-880));
        int i22 = i20 * 880;
        int i23 = (i21 & i22) + (i22 | i21);
        int i24 = -i3;
        int i25 = i24 * 399;
        int i26 = (i25 ^ 450870) + ((i25 & 450870) << 1);
        int i27 = ~i24;
        int i28 = (~((i27 & 1130) | (i27 ^ 1130))) | (~(((-1131) ^ i24) | ((-1131) & i24)));
        int i29 = ~(((-1131) ^ i2) | ((-1131) & i2));
        int i30 = (((i26 - (~(((i28 & i29) | (i28 ^ i29)) * 398))) - 1) - (~((i24 | 1130) * (-1194)))) - 1;
        int i31 = ~((-1131) | i18);
        int i32 = ~i24;
        int i33 = i31 | (~((i32 & 1130) | (i32 ^ 1130)));
        int i34 = ~((i24 & (-1131)) | ((-1131) ^ i24));
        int i35 = -(-(((i34 & i33) | (i33 ^ i34)) * 398));
        int i36 = (i30 & i35) + (i35 | i30);
        byte[] bArr = $$a;
        byte[] bArr2 = new byte[36 - i2];
        int i37 = 35 - i2;
        int i38 = -1;
        if (bArr == null) {
            int i39 = ((i6 | 83) << 1) - (i6 ^ 83);
            $11 = i39 % 128;
            if (i39 % 2 == 0) {
                int i40 = 22 / 0;
            }
            int i41 = ((i6 | 123) << 1) - (i6 ^ 123);
            $11 = i41 % 128;
            int i42 = i41 % 2;
            int i43 = i37 * 71;
            int i44 = i36 * (-69);
            int i45 = (i43 ^ i44) + ((i43 & i44) << 1);
            int i46 = ~i37;
            int i47 = (i46 & i36) | (i46 ^ i36);
            int i48 = ~i47;
            int i49 = ~(i36 | i2);
            int i50 = -(-(((i48 & i49) | (i48 ^ i49)) * (-140)));
            int i51 = (i45 & i50) + (i50 | i45);
            int i52 = i37 | i36;
            int i53 = i51 + ((~((i52 & i2) | (i52 ^ i2))) * 70);
            int i54 = ((~(i37 | i2)) | (~((~i36) | i37)) | (~i47)) * 70;
            i23 = ((i53 ^ i54) + ((i54 & i53) << 1)) - 2;
            int i55 = $11 + 77;
            $10 = i55 % 128;
            int i56 = i55 % 2;
            i36 = i36;
        }
        while (true) {
            int i57 = ((i38 | (-8)) << 1) - (i38 ^ (-8));
            i38 = (i57 ^ 9) + ((i57 & 9) << 1);
            bArr2[i38] = (byte) i23;
            int i58 = (i36 & 1) + (i36 | 1);
            if (i38 == i37) {
                return new String(bArr2, 0);
            }
            byte b = bArr[i58];
            int i59 = b * 71;
            int i60 = i23 * (-69);
            int i61 = (i59 ^ i60) + ((i59 & i60) << 1);
            int i62 = ~b;
            int i63 = (i62 & i23) | (i62 ^ i23);
            int i64 = ~i63;
            int i65 = ~(i23 | i2);
            int i66 = -(-(((i64 & i65) | (i64 ^ i65)) * (-140)));
            int i67 = (i61 & i66) + (i66 | i61);
            int i68 = b | i23;
            int i69 = i67 + ((~((i68 & i2) | (i68 ^ i2))) * 70);
            int i70 = ((~(b | i2)) | (~((~i23) | b)) | (~i63)) * 70;
            i23 = ((i69 ^ i70) + ((i70 & i69) << 1)) - 2;
            int i71 = $11 + 77;
            $10 = i71 % 128;
            int i72 = i71 % 2;
            i36 = i58;
        }
    }

    static void init$0() {
        int i2 = 2 % 2;
        int i3 = $11 + 119;
        $10 = i3 % 128;
        int i4 = i3 % 2;
        byte[] bArr = new byte[1140];
        System.arraycopy("\u0019N¹&\u000e\u0000Ä4\u0011\u0002\u0005õ\b\u000fî\u000f¿<\u0007\bó\u000fþõ\rÅ\u0014\u0007\u001dÒKÛó\t\n\u0002\u000e\u0000Ã5\u0011\u0002\u0005õ\b\u000fî\u000f\u000fø\u0010ÿüýÌ5\u0011\u0002À\u0015$\u0013÷\u000fõ\r\u0007Ý\u0016\fõþ\u0005\u0014ÿ\u0002õ\u000b\bÏ1\u0002þÿü\u0000\u0015÷\b\u0001\u000fø\u0010ÿüýÌ5\u0011\u0002À\u00151\u0002Ù'\u0005õ\u0001\r\t\u0000\u0011×'ý\r÷ú\r×1\u0002þÿü\u0000\u0015÷\b\u0001\u0000\u0011Ô%\u0005û\u0010Ó'\u000b\u0000\u0011Ñ.÷\u0003à \u0004\u0007ÿá'\u000b\u0000\u0011Ñ \u0004\u0007ÿá'\u000b7ÿ\u0015ïÐ7ÿ\u0015ïÐù\u0017íÏ=\bÁ\u001a%\u0005ûù\u0017íÏ=\bÁHû\u0005ö\u0007\u000bù\u0017íÏ@÷\u000fûÉ'(ü\u0003ó\n\u0000\u0011Þ$ÿ\u0003÷\u000f\u0004\u0007\u000e÷\u0003ü\u0006\u0000\u0004\u0007ÿ\u000fø\u0010ÿüýÌC\u0006½\u00165ö\u0005úÂ4ñ\u000f\u0003ø\b\u0001ó\t\u0016ì\u0007\b\u0000\u000fë\u001dù\róí\bì\nù\u0017íÏ=\bÁ\u001d\bø5í\u0004\r\u0006÷\b\u0001\u0014ÿ\u0002õ\u000b\bâ\u0017\u0006úê\u001e\u0005\u0002ÿ\fù\u0017íÏ=\bÁ\u001a%\u0005ûì(\u0001þ\u0007\u0001á#\u0000õþ\u000e\u000b\u0005\u0006ôí\u0005ï\n4\u0014\u0002ô\u0011\u0001¾6\u000e\u0000Ä4\u0011\u0002\u0005õ\b\u000fî\u000f¿<\u0007\bó\u000fþõ\rÅ4Î\u0000\u0011à\u0015\u0010þ\bÿó\u0004ù\u0017íÏBù\u0011¼)ÿü\u0000\u0011Þ\u0013\u0015öù\u0017íÏ=\bÁ\u00165ó\u0002\u0001\u000fõ\u0001ç'\u0004\u0007\u0001á#\u0000õþ\u000eù\u0017íÏ=\bÁ\u001d'\u0004\u0007\u0001á#\u0000õþ\u000eù\u0017íÏ=\bÁ\u0018\u001f\u0015ïê'\u0004\u0007\u0001á#\u0000õþ\u000eõþ\u0005ä1ù\u0002\u000fù\u0017íÏ=\bÁ\u00169ýóÞ3\u0002ñ\u001aÒ'\u0004\u0007\u0001á#\u0000õþ\u000e\u0013\u0002ñ\u001aì\u000e\u0003\u000b\u000e\u0000Ã5\u0011\u0002\u0005õ\b\u000fî\u000f¾=\u0007\bó\u000fþõ\rÄ\u0015\u0007'ÈEáó\t\u000e\u0000Ã5\u0011\u0002\u0005õ\b\u000fî\u000f¾=\u0007\bó\u000fþõ\rÄ\u0015\u0007\u001dÒKÛó\t\n\u0002\u0000\u0011Ñ4ÿ\u0002õ\u000b÷\u0018Ò,þÇ\u0000\u0001\b\u000e.÷\u0003ú\u0000\tõþ\u0005ô\u0011à\u0015þ\u0005í!\u0000\u000fí\u0006î\nýù\ró\u0000\u0011Ô\u0000ù\u0017íÏ=\bÁ\u001a%\u0005ûá#\u0010ò\u0011ù\t\u0006ý\u0005\b÷÷ÿ\r\fõ\u0004ÅG\bü\u0003ó\nÃ\u0018#\u0015Ð%\u0005û\u0005ô\u0005â#\u0015\u0000\u0011Ï#\u0013þÿ\u000b\u0001óí\u0013\u0015ö\u0003\tû\u0011ó\u0000\u0011Ñ+÷\u0014\u0002Û%ô\u0005\u0003\u000fù\u0017íÏI\u0001÷\u0005ÄNñ\tÀ.\u0011\tÛ'\u0004\u0007\u0001á#\u0000õþ\u000e\u0000\u0011Ü\u0019\u0015þÓ+\b\u0000\tù\u0017íÏI\u0001÷\u0005ÄNñ\tÀ.\u0011\t×+\b\u0000\t\u0000\u0011á\u0018\u0013íù\u0017íÏ=\bÁ\u00169ýóÞ3\u0002ñ\u001aØ(\u0001þ\u0007\u0001á#\u0000õþ\u000eýÕ9ýóÞ3\u0002ñ\u001aù\u0017íÏ=\bÁ\u0017+\u0005\u0006ôþ\u0003\fûÿ\r\fõ\u0004ÅG\bü\u0003ó\nÃ\u001d'á\u001a\n\u0004\u0005\tÍ#\u0015Í+÷\u0014\u0002Û%ô\u0005\u0003\u000fù\u0017íÏBý\bÁ\u00169ýóß5ó\u0002\u0001\u000fù\u0017íÏ@÷\u000fûÉ\u0017+÷\u0014\u0002Û%ô\u0005\u0003\u000fýñ\u0011ÿ\r\fõ\u0004ÅG\bü\u0003ó\nÃ\u0016!\u0014ôá#\u0015Í+÷\u0014\u0002Û%ô\u0005\u0003\u000fó\u0015öæ\u001f\f\u0003õ\u0015÷\u000fñé\u001fû\u0012ñ\u0013\tÍ'\u000bõ\u0000\u0013ý\u0005ùþ\u0010õ\u0015÷\u000fñé\u001fû\u0012ñ\u0013\tÙ\u0013\u0015öß)û\nú\u000b\b\u0001\u0000\u0011Ñ.\u0000\u0005\u0001\u0001ù\u000b\bâ'ù÷í\nê\n\u0005ô\u0005á+÷\u0014\u0002\u000e\u0000Ä4\u0011\u0002\u0005õ\b\u000fî\u000f¿<\u0007\bó\u000fþõ\rÅ\u0014\u0007\u001dÒGßó\tÛQ4\u0014\u0002ô\u0011\u0001¾6\u000e\u0000Ä4\u0011\u0002\u0005õ\b\u000fî\u000f¿<\u0007\bó\u000fþõ\rÅ5Íí\të\nH\u0003³Hý\r\u0002ø\u0001\u0004\n\n¯Nû\u0003\u0010·\u0000\u0011Û$\u0001ù\u0011÷\u0013é\u0015÷\b\u0001â\u0019\u0011\u0005ú\u0005û\u0000\u0011Û\u001a\u0001\u0007ú\u0015÷\b\u0001â\u0019\u0011\u0005ú\u0005û\u0000\u0011à\u0015\u0013ñ\u000b\tò".getBytes("ISO-8859-1"), 0, bArr, 0, 1140);
        $$a = bArr;
        $$b = 166;
        int i5 = $11;
        int i6 = (i5 & 31) + (i5 | 31);
        $10 = i6 % 128;
        int i7 = i6 % 2;
    }

    /*  JADX ERROR: Types fix failed
        jadx.core.utils.exceptions.JadxOverflowException: Type inference error: updates count limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:96)
        */
    /* JADX WARN: Unreachable blocks removed: 2, instructions: 2 */
    static {
        /*
            Method dump skipped, instructions count: 7862
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.appsflyer.internal.AFa1vSDK.<clinit>():void");
    }

    public static int getMediationNetwork(int i2) throws Throwable {
        int i3 = 2 % 2;
        int i4 = $10;
        int i5 = i4 + 87;
        $11 = i5 % 128;
        if (i5 % 2 == 0) {
            throw null;
        }
        Object obj = unregisterClient;
        int i6 = (i4 & 103) + (i4 | 103);
        $11 = i6 % 128;
        int i7 = i6 % 2;
        try {
            Object[] objArr = {Integer.valueOf(i2)};
            byte[] bArr = $$a;
            byte b = bArr[26];
            byte b2 = bArr[146];
            int iIntValue = ((Integer) Class.forName($$c(b, b2, (short) ((b2 ^ 592) | (b2 & 592))), true, (ClassLoader) AFLogger).getMethod($$c(bArr[50], bArr[182], bArr[5]), Integer.TYPE).invoke(obj, objArr)).intValue();
            int i8 = $10;
            int i9 = (i8 ^ 57) + ((i8 & 57) << 1);
            $11 = i9 % 128;
            if (i9 % 2 != 0) {
                return iIntValue;
            }
            throw null;
        } catch (Throwable th) {
            Throwable cause = th.getCause();
            if (cause != null) {
                throw cause;
            }
            throw th;
        }
    }

    public static int getMonetizationNetwork(Object obj) throws Throwable {
        int i2 = 2 % 2;
        int i3 = $10 + 9;
        int i4 = i3 % 128;
        $11 = i4;
        int i5 = i3 % 2;
        Object obj2 = unregisterClient;
        int i6 = (i4 & 23) + (i4 | 23);
        $10 = i6 % 128;
        int i7 = i6 % 2;
        int i8 = ((i4 | 43) << 1) - (i4 ^ 43);
        $10 = i8 % 128;
        int i9 = i8 % 2;
        try {
            Object[] objArr = {obj};
            byte[] bArr = $$a;
            byte b = bArr[26];
            byte b2 = bArr[146];
            return ((Integer) Class.forName($$c(b, b2, (short) ((b2 ^ 592) | (b2 & 592))), true, (ClassLoader) AFLogger).getMethod($$c(bArr[50], bArr[8], bArr[940]), Object.class).invoke(obj2, objArr)).intValue();
        } catch (Throwable th) {
            Throwable cause = th.getCause();
            if (cause != null) {
                throw cause;
            }
            throw th;
        }
    }

    public static Object getRevenue(int i2, int i3, char c) throws Throwable {
        int i4 = 2 % 2;
        int i5 = $10 + 23;
        int i6 = i5 % 128;
        $11 = i6;
        Object obj = null;
        if (i5 % 2 == 0) {
            obj.hashCode();
            throw null;
        }
        Object obj2 = unregisterClient;
        int i7 = i6 + 71;
        int i8 = i7 % 128;
        $10 = i8;
        int i9 = i7 % 2;
        int i10 = i8 + 3;
        $11 = i10 % 128;
        int i11 = i10 % 2;
        try {
            Object[] objArr = {Integer.valueOf(i2), Integer.valueOf(i3), Character.valueOf(c)};
            byte[] bArr = $$a;
            byte b = bArr[26];
            byte b2 = bArr[146];
            Class<?> cls = Class.forName($$c(b, b2, (short) (b2 | 592)), true, (ClassLoader) AFLogger);
            String str$$c = $$c(bArr[50], bArr[4], bArr[105]);
            Class<?> cls2 = Integer.TYPE;
            Object objInvoke = cls.getMethod(str$$c, cls2, cls2, Character.TYPE).invoke(obj2, objArr);
            int i12 = $11;
            int i13 = (i12 ^ 53) + ((i12 & 53) << 1);
            $10 = i13 % 128;
            if (i13 % 2 == 0) {
                return objInvoke;
            }
            throw null;
        } catch (Throwable th) {
            Throwable cause = th.getCause();
            if (cause != null) {
                throw cause;
            }
            throw th;
        }
    }

    private AFa1vSDK() {
    }
}
