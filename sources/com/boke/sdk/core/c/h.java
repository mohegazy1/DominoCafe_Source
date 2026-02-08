package com.boke.sdk.core.c;

import android.util.Base64;
import java.security.InvalidKeyException;
import java.security.KeyFactory;
import java.security.NoSuchAlgorithmException;
import java.security.PublicKey;
import java.security.spec.X509EncodedKeySpec;
import javax.crypto.Cipher;
import javax.crypto.NoSuchPaddingException;

/* loaded from: classes.dex */
public class h {
    public static String a(String str) {
        return a(str, "MFwwDQYJKoZIhvcNAQEBBQADSwAwSAJBAJsrkvUo4VvpC8UAgA132CFP+vz0qVDS75WuTOZEsQ1P5wi2gIKc/BZYzGwcTMdh9PzWQH6fcUBmw8RVDTYC700CAwEAAQ==");
    }

    public static String a(String str, String str2) throws NoSuchPaddingException, NoSuchAlgorithmException, InvalidKeyException {
        try {
            PublicKey publicKeyB = b(str2);
            Cipher cipher = Cipher.getInstance("RSA/ECB/PKCS1Padding");
            cipher.init(1, publicKeyB);
            return new String(Base64.encode(cipher.doFinal(str.getBytes()), 2), "UTF-8");
        } catch (Exception e) {
            d.a(e);
            return null;
        }
    }

    public static PublicKey b(String str) {
        try {
            return KeyFactory.getInstance("RSA").generatePublic(new X509EncodedKeySpec(Base64.decode(str.getBytes(), 2)));
        } catch (Exception e) {
            d.a(e);
            return null;
        }
    }
}
