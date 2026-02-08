package com.gme.av.utils;

import android.util.Log;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;

/* loaded from: classes.dex */
public class NetUtil {
    private static final boolean DEBUG = true;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0058  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0043 A[PHI: r0 r2
      0x0043: PHI (r0v4 java.lang.String) = (r0v8 java.lang.String), (r0v5 java.lang.String) binds: [B:17:0x0050, B:8:0x0041] A[DONT_GENERATE, DONT_INLINE]
      0x0043: PHI (r2v3 java.net.HttpURLConnection) = (r2v2 java.net.HttpURLConnection), (r2v5 java.net.HttpURLConnection) binds: [B:17:0x0050, B:8:0x0041] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Type inference failed for: r0v0 */
    /* JADX WARN: Type inference failed for: r0v1, types: [java.net.HttpURLConnection] */
    /* JADX WARN: Type inference failed for: r0v2 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.String post(java.lang.String r2, java.lang.String r3) throws java.lang.Throwable {
        /*
            r0 = 0
            java.net.URL r1 = new java.net.URL     // Catch: java.lang.Throwable -> L49 java.lang.Exception -> L4b
            r1.<init>(r2)     // Catch: java.lang.Throwable -> L49 java.lang.Exception -> L4b
            java.net.URLConnection r2 = r1.openConnection()     // Catch: java.lang.Throwable -> L49 java.lang.Exception -> L4b
            java.net.HttpURLConnection r2 = (java.net.HttpURLConnection) r2     // Catch: java.lang.Throwable -> L49 java.lang.Exception -> L4b
            java.lang.String r1 = "POST"
            r2.setRequestMethod(r1)     // Catch: java.lang.Exception -> L47 java.lang.Throwable -> L54
            r1 = 5000(0x1388, float:7.006E-42)
            r2.setReadTimeout(r1)     // Catch: java.lang.Exception -> L47 java.lang.Throwable -> L54
            r1 = 10000(0x2710, float:1.4013E-41)
            r2.setConnectTimeout(r1)     // Catch: java.lang.Exception -> L47 java.lang.Throwable -> L54
            r1 = 1
            r2.setDoOutput(r1)     // Catch: java.lang.Exception -> L47 java.lang.Throwable -> L54
            java.io.OutputStream r1 = r2.getOutputStream()     // Catch: java.lang.Exception -> L47 java.lang.Throwable -> L54
            byte[] r3 = r3.getBytes()     // Catch: java.lang.Exception -> L47 java.lang.Throwable -> L54
            r1.write(r3)     // Catch: java.lang.Exception -> L47 java.lang.Throwable -> L54
            r1.flush()     // Catch: java.lang.Exception -> L47 java.lang.Throwable -> L54
            r1.close()     // Catch: java.lang.Exception -> L47 java.lang.Throwable -> L54
            int r3 = r2.getResponseCode()     // Catch: java.lang.Exception -> L47 java.lang.Throwable -> L54
            r1 = 200(0xc8, float:2.8E-43)
            if (r3 != r1) goto L41
            java.io.InputStream r3 = r2.getInputStream()     // Catch: java.lang.Exception -> L47 java.lang.Throwable -> L54
            java.lang.String r3 = getStringFromInputStream(r3)     // Catch: java.lang.Exception -> L47 java.lang.Throwable -> L54
            r0 = r3
        L41:
            if (r2 == 0) goto L53
        L43:
            r2.disconnect()
            goto L53
        L47:
            r3 = move-exception
            goto L4d
        L49:
            r3 = move-exception
            goto L56
        L4b:
            r3 = move-exception
            r2 = r0
        L4d:
            r3.printStackTrace()     // Catch: java.lang.Throwable -> L54
            if (r2 == 0) goto L53
            goto L43
        L53:
            return r0
        L54:
            r3 = move-exception
            r0 = r2
        L56:
            if (r0 == 0) goto L5b
            r0.disconnect()
        L5b:
            throw r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.gme.av.utils.NetUtil.post(java.lang.String, java.lang.String):java.lang.String");
    }

    private static String getStringFromInputStream(InputStream inputStream) throws IOException {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        byte[] bArr = new byte[1024];
        while (true) {
            int i = inputStream.read(bArr);
            if (i != -1) {
                byteArrayOutputStream.write(bArr, 0, i);
            } else {
                inputStream.close();
                String string = byteArrayOutputStream.toString();
                byteArrayOutputStream.close();
                return string;
            }
        }
    }

    public static void debugInfo(String str, String str2) {
        Log.d(str, str2);
    }
}
