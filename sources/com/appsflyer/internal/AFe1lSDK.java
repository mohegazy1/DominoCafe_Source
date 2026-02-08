package com.appsflyer.internal;

import com.appsflyer.AFLogger;
import com.appsflyer.internal.components.network.http.exceptions.HttpException;
import com.facebook.internal.security.CertificateUtil;
import com.google.common.net.HttpHeaders;
import java.io.BufferedOutputStream;
import java.io.IOException;
import java.net.HttpURLConnection;
import java.net.URL;
import java.nio.charset.Charset;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes.dex */
public final class AFe1lSDK {
    private final int getCurrencyIso4217Code;

    public AFe1lSDK(int i) {
        this.getCurrencyIso4217Code = i;
    }

    public final AFe1kSDK<String> getMediationNetwork(AFe1mSDK aFe1mSDK) throws IOException {
        byte[] currencyIso4217Code;
        HttpURLConnection httpURLConnection;
        String monetizationNetwork;
        long jCurrentTimeMillis = System.currentTimeMillis();
        HttpURLConnection httpURLConnection2 = null;
        BufferedOutputStream bufferedOutputStream = null;
        try {
            try {
                currencyIso4217Code = aFe1mSDK.getCurrencyIso4217Code();
                StringBuilder sb = new StringBuilder();
                sb.append(aFe1mSDK.getCurrencyIso4217Code);
                sb.append(CertificateUtil.DELIMITER);
                sb.append(aFe1mSDK.getMediationNetwork);
                StringBuilder sb2 = new StringBuilder(sb.toString());
                byte[] currencyIso4217Code2 = aFe1mSDK.getCurrencyIso4217Code();
                if (aFe1mSDK.getRevenue() && currencyIso4217Code2 != null) {
                    String str = aFe1mSDK.AFAdRevenueData() ? "<encrypted>" : new String(currencyIso4217Code2, Charset.defaultCharset());
                    sb2.append("\n payload: ");
                    sb2.append(str);
                }
                for (Map.Entry<String, String> entry : aFe1mSDK.getRevenue.entrySet()) {
                    sb2.append("\n ");
                    sb2.append(entry.getKey());
                    sb2.append(": ");
                    sb2.append(entry.getValue());
                }
                StringBuilder sb3 = new StringBuilder("[");
                sb3.append(aFe1mSDK.hashCode());
                sb3.append("] ");
                sb3.append((Object) sb2);
                AFLogger.INSTANCE.d(AFh1vSDK.HTTP_CLIENT, sb3.toString());
                httpURLConnection = (HttpURLConnection) new URL(aFe1mSDK.getMediationNetwork).openConnection();
                try {
                    httpURLConnection.setRequestMethod(aFe1mSDK.getCurrencyIso4217Code);
                    if (aFe1mSDK.getMonetizationNetwork()) {
                        httpURLConnection.setUseCaches(false);
                    }
                    if (!aFe1mSDK.component3()) {
                        httpURLConnection.setInstanceFollowRedirects(false);
                    }
                } catch (Exception e) {
                    e = e;
                } catch (Throwable th) {
                    th = th;
                }
            } catch (Throwable th2) {
                if (0 != 0) {
                    httpURLConnection2.disconnect();
                }
                throw th2;
            }
        } catch (Exception e2) {
            e = e2;
        } catch (Throwable th3) {
            th = th3;
        }
        try {
            int i = this.getCurrencyIso4217Code;
            int i2 = aFe1mSDK.component3;
            if (i2 != -1) {
                i = i2;
            }
            httpURLConnection.setConnectTimeout(i);
            httpURLConnection.setReadTimeout(i);
            httpURLConnection.addRequestProperty(HttpHeaders.CONTENT_TYPE, aFe1mSDK.AFAdRevenueData() ? "application/octet-stream" : "application/json");
            for (Map.Entry<String, String> entry2 : aFe1mSDK.getRevenue.entrySet()) {
                httpURLConnection.setRequestProperty(entry2.getKey(), entry2.getValue());
            }
            if (currencyIso4217Code != null) {
                httpURLConnection.setDoOutput(true);
                StringBuilder sb4 = new StringBuilder();
                sb4.append(currencyIso4217Code.length);
                httpURLConnection.setRequestProperty(HttpHeaders.CONTENT_LENGTH, sb4.toString());
                try {
                    BufferedOutputStream bufferedOutputStream2 = new BufferedOutputStream(httpURLConnection.getOutputStream());
                    try {
                        bufferedOutputStream2.write(currencyIso4217Code);
                        bufferedOutputStream2.close();
                    } catch (Throwable th4) {
                        th = th4;
                        bufferedOutputStream = bufferedOutputStream2;
                        if (bufferedOutputStream != null) {
                            bufferedOutputStream.close();
                        }
                        throw th;
                    }
                } catch (Throwable th5) {
                    th = th5;
                }
            }
            boolean z = httpURLConnection.getResponseCode() / 100 == 2;
            if (!aFe1mSDK.getMediationNetwork()) {
                monetizationNetwork = "";
            } else {
                monetizationNetwork = getMonetizationNetwork(httpURLConnection);
            }
            AFe1nSDK aFe1nSDK = new AFe1nSDK(System.currentTimeMillis() - jCurrentTimeMillis);
            StringBuilder sb5 = new StringBuilder("response code:");
            sb5.append(httpURLConnection.getResponseCode());
            sb5.append(" ");
            sb5.append(httpURLConnection.getResponseMessage());
            sb5.append("\n body:");
            sb5.append(monetizationNetwork);
            sb5.append("\n took ");
            sb5.append(aFe1nSDK.getRevenue);
            sb5.append("ms");
            String string = sb5.toString();
            AFLogger aFLogger = AFLogger.INSTANCE;
            AFh1vSDK aFh1vSDK = AFh1vSDK.HTTP_CLIENT;
            StringBuilder sb6 = new StringBuilder("[");
            sb6.append(aFe1mSDK.hashCode());
            sb6.append("] ");
            sb6.append(string);
            aFLogger.d(aFh1vSDK, sb6.toString());
            HashMap map = new HashMap(httpURLConnection.getHeaderFields());
            map.remove(null);
            AFe1kSDK<String> aFe1kSDK = new AFe1kSDK<>(monetizationNetwork, httpURLConnection.getResponseCode(), z, map, aFe1nSDK);
            if (httpURLConnection != null) {
                httpURLConnection.disconnect();
            }
            return aFe1kSDK;
        } catch (Exception e3) {
            e = e3;
            AFe1nSDK aFe1nSDK2 = new AFe1nSDK(System.currentTimeMillis() - jCurrentTimeMillis);
            getMediationNetwork(aFe1mSDK, e, aFe1nSDK2, false);
            throw new HttpException(e, aFe1nSDK2);
        } catch (Throwable th6) {
            th = th6;
            AFe1nSDK aFe1nSDK3 = new AFe1nSDK(System.currentTimeMillis() - jCurrentTimeMillis);
            getMediationNetwork(aFe1mSDK, th, aFe1nSDK3, true);
            throw new HttpException(th, aFe1nSDK3);
        }
    }

    private static void getMediationNetwork(AFe1mSDK aFe1mSDK, Throwable th, AFe1nSDK aFe1nSDK, boolean z) {
        StringBuilder sb = new StringBuilder("error: ");
        sb.append(th);
        sb.append("\n took ");
        sb.append(aFe1nSDK.getRevenue);
        sb.append("ms");
        String string = sb.toString();
        AFLogger aFLogger = AFLogger.INSTANCE;
        AFh1vSDK aFh1vSDK = AFh1vSDK.HTTP_CLIENT;
        StringBuilder sb2 = new StringBuilder("[");
        sb2.append(aFe1mSDK.hashCode());
        sb2.append("] ");
        sb2.append(string);
        aFLogger.e(aFh1vSDK, sb2.toString(), th, false, false, z);
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x0064  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0069  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private static java.lang.String getMonetizationNetwork(java.net.HttpURLConnection r9) throws java.lang.Throwable {
        /*
            java.lang.String r0 = ""
            r1 = 0
            java.io.InputStream r9 = r9.getInputStream()     // Catch: java.lang.Throwable -> L8 java.lang.Exception -> Lb
            goto L25
        L8:
            r9 = move-exception
            r0 = r1
            goto L62
        Lb:
            r5 = move-exception
            java.io.InputStream r9 = r9.getErrorStream()     // Catch: java.lang.Throwable -> L8
            com.appsflyer.AFLogger r2 = com.appsflyer.AFLogger.INSTANCE     // Catch: java.lang.Throwable -> L8
            com.appsflyer.internal.AFh1vSDK r3 = com.appsflyer.internal.AFh1vSDK.HTTP_CLIENT     // Catch: java.lang.Throwable -> L8
            java.lang.String r4 = r5.getMessage()     // Catch: java.lang.Throwable -> L8
            if (r4 == 0) goto L1f
            java.lang.String r4 = r5.getMessage()     // Catch: java.lang.Throwable -> L8
            goto L20
        L1f:
            r4 = r0
        L20:
            r6 = 0
            r7 = 0
            r2.e(r3, r4, r5, r6, r7)     // Catch: java.lang.Throwable -> L8
        L25:
            if (r9 != 0) goto L28
            return r0
        L28:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L8
            r0.<init>()     // Catch: java.lang.Throwable -> L8
            java.io.InputStreamReader r2 = new java.io.InputStreamReader     // Catch: java.lang.Throwable -> L8
            java.nio.charset.Charset r3 = java.nio.charset.Charset.defaultCharset()     // Catch: java.lang.Throwable -> L8
            r2.<init>(r9, r3)     // Catch: java.lang.Throwable -> L8
            java.io.BufferedReader r9 = new java.io.BufferedReader     // Catch: java.lang.Throwable -> L5f
            r9.<init>(r2)     // Catch: java.lang.Throwable -> L5f
            r1 = 1
        L3c:
            java.lang.String r3 = r9.readLine()     // Catch: java.lang.Throwable -> L59
            if (r3 == 0) goto L4e
            if (r1 != 0) goto L49
            r1 = 10
            r0.append(r1)     // Catch: java.lang.Throwable -> L59
        L49:
            r0.append(r3)     // Catch: java.lang.Throwable -> L59
            r1 = 0
            goto L3c
        L4e:
            java.lang.String r0 = r0.toString()     // Catch: java.lang.Throwable -> L59
            r2.close()
            r9.close()
            return r0
        L59:
            r0 = move-exception
            r1 = r2
            r8 = r0
            r0 = r9
            r9 = r8
            goto L62
        L5f:
            r9 = move-exception
            r0 = r1
            r1 = r2
        L62:
            if (r1 == 0) goto L67
            r1.close()
        L67:
            if (r0 == 0) goto L6c
            r0.close()
        L6c:
            throw r9
        */
        throw new UnsupportedOperationException("Method not decompiled: com.appsflyer.internal.AFe1lSDK.getMonetizationNetwork(java.net.HttpURLConnection):java.lang.String");
    }
}
