package com.gme.av.signature;

import android.util.Base64;

/* loaded from: classes.dex */
public class Base64Url {
    public static byte[] base64EncodeUrl(byte[] bArr) {
        byte[] bArrEncode = Base64.encode(bArr, 0);
        for (int i = 0; i < bArrEncode.length; i++) {
            byte b = bArrEncode[i];
            if (b == 43) {
                bArrEncode[i] = 42;
            } else if (b == 47) {
                bArrEncode[i] = 45;
            } else if (b == 61) {
                bArrEncode[i] = 95;
            }
        }
        return bArrEncode;
    }

    public static byte[] base64DecodeUrl(byte[] bArr) {
        byte[] bArr2 = (byte[]) bArr.clone();
        for (int i = 0; i < bArr2.length; i++) {
            byte b = bArr2[i];
            if (b == 42) {
                bArr2[i] = 43;
            } else if (b == 45) {
                bArr2[i] = 47;
            } else if (b == 95) {
                bArr2[i] = kotlin.io.encoding.Base64.padSymbol;
            }
        }
        return Base64.decode(bArr2, 2);
    }
}
