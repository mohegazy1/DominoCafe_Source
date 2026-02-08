package com.gme.av.utils;

import com.gme.av.sdk.HttpParam;
import java.io.File;
import java.net.InetAddress;
import java.net.MalformedURLException;
import java.net.URL;
import java.net.UnknownHostException;
import java.security.KeyManagementException;
import java.security.NoSuchAlgorithmException;
import java.security.SecureRandom;
import java.security.cert.CertificateException;
import java.security.cert.X509Certificate;
import java.util.Map;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.SSLContext;
import javax.net.ssl.SSLSession;
import javax.net.ssl.SSLSocketFactory;
import javax.net.ssl.TrustManager;
import javax.net.ssl.X509TrustManager;

/* loaded from: classes.dex */
public class HttpHelper {
    private static final int HTTP_ERROR_CODE_CONNECT = 602;
    private static final int HTTP_ERROR_CODE_DNS = 604;
    private static final int HTTP_ERROR_CODE_SSL = 605;
    private static final int HTTP_ERROR_CODE_STATUSCODE_INVALID = 606;
    private static final int HTTP_ERROR_CODE_TIMEOUT = 603;
    private static final int HTTP_ERROR_CODE_UNKNOWN = 600;
    private static final int HTTP_ERROR_CODE_URL = 601;
    private static final String TAG = "HttpHelper";

    public interface HttpRequestListener {
        void onCompleted(String str, int i, String str2, byte[] bArr, Object obj);

        boolean onProcess(String str, int i, int i2);
    }

    public static native boolean nativeCheckClientTrusted(Object obj, String str);

    public static native boolean nativeCheckServerTrusted(Object obj, String str);

    public static native boolean nativeVerify(String str, Object obj);

    public static String getHost(String str) {
        try {
            return new URL(str).getHost();
        } catch (MalformedURLException unused) {
            return "";
        }
    }

    public static boolean httpGetRequest(String str, String str2, Object obj, HttpRequestListener httpRequestListener) {
        return httpGetRequest(str, str2, obj, 5000, httpRequestListener);
    }

    public static void doExceptionLog(String str) throws UnknownHostException {
        InetAddress byName = null;
        if (str != null) {
            try {
                byName = InetAddress.getByName(getHost(str));
            } catch (UnknownHostException e) {
                e.printStackTrace();
            }
        }
        if (byName != null) {
            QLog.e(TAG, "doExceptionLog address.getHostAddress()=" + byName.getHostAddress() + ", url=" + String.valueOf(str));
            return;
        }
        QLog.e(TAG, "doExceptionLog address null, url=" + String.valueOf(str));
    }

    public static boolean httpGetRequest(final String str, final String str2, final Object obj, final int i, final HttpRequestListener httpRequestListener) {
        QLog.i(TAG, "httpGetRequest|url = " + str + "|| http request timeout =" + i);
        new Thread(new Runnable() { // from class: com.gme.av.utils.HttpHelper.1
            /* JADX WARN: Removed duplicated region for block: B:164:0x0245  */
            /* JADX WARN: Removed duplicated region for block: B:167:0x024c  */
            /* JADX WARN: Removed duplicated region for block: B:235:0x02e3  */
            /* JADX WARN: Removed duplicated region for block: B:238:0x02ea  */
            /* JADX WARN: Removed duplicated region for block: B:255:0x0320  */
            /* JADX WARN: Removed duplicated region for block: B:258:0x0327  */
            /* JADX WARN: Removed duplicated region for block: B:275:0x035d  */
            /* JADX WARN: Removed duplicated region for block: B:278:0x0364  */
            /* JADX WARN: Removed duplicated region for block: B:297:0x0392  */
            /* JADX WARN: Removed duplicated region for block: B:300:0x0399  */
            /* JADX WARN: Removed duplicated region for block: B:302:0x037c A[EXC_TOP_SPLITTER, SYNTHETIC] */
            /* JADX WARN: Removed duplicated region for block: B:306:0x0315 A[EXC_TOP_SPLITTER, SYNTHETIC] */
            /* JADX WARN: Removed duplicated region for block: B:308:0x030a A[EXC_TOP_SPLITTER, SYNTHETIC] */
            /* JADX WARN: Removed duplicated region for block: B:310:0x0387 A[EXC_TOP_SPLITTER, SYNTHETIC] */
            /* JADX WARN: Removed duplicated region for block: B:312:0x022f A[EXC_TOP_SPLITTER, SYNTHETIC] */
            /* JADX WARN: Removed duplicated region for block: B:321:0x023a A[EXC_TOP_SPLITTER, SYNTHETIC] */
            /* JADX WARN: Removed duplicated region for block: B:323:0x0352 A[EXC_TOP_SPLITTER, SYNTHETIC] */
            /* JADX WARN: Removed duplicated region for block: B:325:0x02cd A[EXC_TOP_SPLITTER, SYNTHETIC] */
            /* JADX WARN: Removed duplicated region for block: B:327:0x0347 A[EXC_TOP_SPLITTER, SYNTHETIC] */
            /* JADX WARN: Removed duplicated region for block: B:329:0x02d8 A[EXC_TOP_SPLITTER, SYNTHETIC] */
            /* JADX WARN: Removed duplicated region for block: B:364:? A[RETURN, SYNTHETIC] */
            /* JADX WARN: Removed duplicated region for block: B:366:? A[SYNTHETIC] */
            @Override // java.lang.Runnable
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public void run() throws java.lang.Throwable {
                /*
                    Method dump skipped, instructions count: 929
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: com.gme.av.utils.HttpHelper.AnonymousClass1.run():void");
            }
        }).start();
        return true;
    }

    public static boolean httpPostRequest(String str, byte[] bArr, Map<String, String> map, Object obj, HttpRequestListener httpRequestListener) {
        return httpPostRequest(str, bArr, map, obj, 5000, httpRequestListener);
    }

    public static boolean httpPostRequest(final String str, final byte[] bArr, final Map<String, String> map, final Object obj, final int i, final HttpRequestListener httpRequestListener) {
        QLog.i(TAG, "httpPostRequest|url = " + str + "|| http request timeout =" + i);
        new Thread(new Runnable() { // from class: com.gme.av.utils.HttpHelper.2
            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Removed duplicated region for block: B:120:0x01f3  */
            /* JADX WARN: Removed duplicated region for block: B:123:0x01fa  */
            /* JADX WARN: Removed duplicated region for block: B:165:0x0258  */
            /* JADX WARN: Removed duplicated region for block: B:180:0x027d  */
            /* JADX WARN: Removed duplicated region for block: B:183:0x0284 A[PHI: r5 r6 r7 r8 r10 r11 r12
              0x0284: PHI (r5v4 java.lang.String) = (r5v2 java.lang.String), (r5v5 java.lang.String) binds: [B:167:0x025d, B:182:0x0282] A[DONT_GENERATE, DONT_INLINE]
              0x0284: PHI (r6v6 java.io.BufferedInputStream) = (r6v4 java.io.BufferedInputStream), (r6v7 java.io.BufferedInputStream) binds: [B:167:0x025d, B:182:0x0282] A[DONT_GENERATE, DONT_INLINE]
              0x0284: PHI (r7v4 int) = (r7v2 int), (r7v5 int) binds: [B:167:0x025d, B:182:0x0282] A[DONT_GENERATE, DONT_INLINE]
              0x0284: PHI (r8v11 ??) = (r8v18 ??), (r8v19 ??) binds: [B:167:0x025d, B:182:0x0282] A[DONT_GENERATE, DONT_INLINE]
              0x0284: PHI (r10v6 int) = (r10v4 int), (r10v7 int) binds: [B:167:0x025d, B:182:0x0282] A[DONT_GENERATE, DONT_INLINE]
              0x0284: PHI (r11v7 java.lang.String) = (r11v5 java.lang.String), (r11v8 java.lang.String) binds: [B:167:0x025d, B:182:0x0282] A[DONT_GENERATE, DONT_INLINE]
              0x0284: PHI (r12v6 byte[]) = (r12v4 byte[]), (r12v7 byte[]) binds: [B:167:0x025d, B:182:0x0282] A[DONT_GENERATE, DONT_INLINE]] */
            /* JADX WARN: Removed duplicated region for block: B:195:0x02a0  */
            /* JADX WARN: Removed duplicated region for block: B:198:0x02a7  */
            /* JADX WARN: Removed duplicated region for block: B:200:0x0272 A[EXC_TOP_SPLITTER, SYNTHETIC] */
            /* JADX WARN: Removed duplicated region for block: B:203:0x01e8 A[EXC_TOP_SPLITTER, SYNTHETIC] */
            /* JADX WARN: Removed duplicated region for block: B:205:0x0295 A[EXC_TOP_SPLITTER, SYNTHETIC] */
            /* JADX WARN: Removed duplicated region for block: B:207:0x024d A[EXC_TOP_SPLITTER, SYNTHETIC] */
            /* JADX WARN: Removed duplicated region for block: B:237:? A[RETURN, SYNTHETIC] */
            /* JADX WARN: Removed duplicated region for block: B:239:? A[SYNTHETIC] */
            /* JADX WARN: Type inference failed for: r8v11, types: [com.gme.av.utils.HttpHelper$HttpRequestListener] */
            /* JADX WARN: Type inference failed for: r8v13, types: [com.gme.av.utils.HttpHelper$HttpRequestListener] */
            /* JADX WARN: Type inference failed for: r8v18 */
            /* JADX WARN: Type inference failed for: r8v19 */
            /* JADX WARN: Type inference failed for: r8v9, types: [com.gme.av.utils.HttpHelper$HttpRequestListener] */
            @Override // java.lang.Runnable
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public void run() throws java.lang.Throwable {
                /*
                    Method dump skipped, instructions count: 687
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: com.gme.av.utils.HttpHelper.AnonymousClass2.run():void");
            }
        }).start();
        return true;
    }

    public static boolean uploadFileToS3Request(final String str, final String str2, final HttpParam httpParam, final HttpRequestListener httpRequestListener) {
        new Thread(new Runnable() { // from class: com.gme.av.utils.HttpHelper.3
            /* JADX WARN: Removed duplicated region for block: B:101:? A[RETURN, SYNTHETIC] */
            /* JADX WARN: Removed duplicated region for block: B:73:0x01b6  */
            /* JADX WARN: Removed duplicated region for block: B:80:0x01c4  */
            /* JADX WARN: Removed duplicated region for block: B:83:0x01cb  */
            /* JADX WARN: Removed duplicated region for block: B:85:0x01a7 A[EXC_TOP_SPLITTER, SYNTHETIC] */
            /* JADX WARN: Removed duplicated region for block: B:87:0x01b9 A[EXC_TOP_SPLITTER, SYNTHETIC] */
            /* JADX WARN: Removed duplicated region for block: B:89:0x0198 A[EXC_TOP_SPLITTER, SYNTHETIC] */
            @Override // java.lang.Runnable
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public void run() throws java.io.IOException {
                /*
                    Method dump skipped, instructions count: 467
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: com.gme.av.utils.HttpHelper.AnonymousClass3.run():void");
            }
        }).start();
        return true;
    }

    public static boolean uploadFileToCosRequest(final String str, final String str2, final String str3, final HttpRequestListener httpRequestListener) {
        new Thread(new Runnable() { // from class: com.gme.av.utils.HttpHelper.4
            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Removed duplicated region for block: B:70:0x01da  */
            /* JADX WARN: Removed duplicated region for block: B:77:0x01e8  */
            /* JADX WARN: Removed duplicated region for block: B:80:0x01ef  */
            /* JADX WARN: Removed duplicated region for block: B:82:0x01cb A[EXC_TOP_SPLITTER, SYNTHETIC] */
            /* JADX WARN: Removed duplicated region for block: B:84:0x01dd A[EXC_TOP_SPLITTER, SYNTHETIC] */
            /* JADX WARN: Removed duplicated region for block: B:86:0x01bc A[EXC_TOP_SPLITTER, SYNTHETIC] */
            /* JADX WARN: Removed duplicated region for block: B:98:? A[RETURN, SYNTHETIC] */
            /* JADX WARN: Type inference failed for: r11v0 */
            /* JADX WARN: Type inference failed for: r11v1 */
            /* JADX WARN: Type inference failed for: r11v15, types: [java.io.BufferedInputStream, java.io.InputStream] */
            /* JADX WARN: Type inference failed for: r11v2 */
            /* JADX WARN: Type inference failed for: r11v4 */
            /* JADX WARN: Type inference failed for: r11v6 */
            /* JADX WARN: Type inference failed for: r11v7 */
            /* JADX WARN: Type inference failed for: r12v3, types: [com.gme.av.utils.HttpHelper$HttpRequestListener] */
            /* JADX WARN: Type inference failed for: r16v2 */
            /* JADX WARN: Type inference failed for: r16v4, types: [byte[]] */
            /* JADX WARN: Type inference failed for: r16v8 */
            @Override // java.lang.Runnable
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public void run() throws java.io.IOException {
                /*
                    Method dump skipped, instructions count: 503
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: com.gme.av.utils.HttpHelper.AnonymousClass4.run():void");
            }
        }).start();
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static File openFile(String str) {
        if (str == null || str.equals("")) {
            QLog.i(TAG, "checkFile| filePath == null.");
            return null;
        }
        File file = new File(str);
        if (file.exists()) {
            return file;
        }
        QLog.i(TAG, "checkFile| filePath is not exist. path=" + str);
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static String getParamString(Map<String, String> map, String str) {
        String str2 = "";
        if (map != null) {
            for (Map.Entry<String, String> entry : map.entrySet()) {
                str2 = ((str2 + "--" + str + "\r\n") + "Content-Disposition: form-data; name=\"" + entry.getKey() + "\"\r\n\r\n") + entry.getValue() + "\r\n";
            }
        }
        return str2;
    }

    public static SSLSocketFactory createSSLSocketFactory() throws NoSuchAlgorithmException, KeyManagementException {
        try {
            SSLContext sSLContext = SSLContext.getInstance("TLS");
            sSLContext.init(null, new TrustManager[]{new TrustAllManager()}, new SecureRandom());
            return sSLContext.getSocketFactory();
        } catch (Exception unused) {
            return null;
        }
    }

    public static class TrustAllManager implements X509TrustManager {
        @Override // javax.net.ssl.X509TrustManager
        public void checkClientTrusted(X509Certificate[] x509CertificateArr, String str) throws CertificateException {
            HttpHelper.nativeCheckClientTrusted(x509CertificateArr, str);
        }

        @Override // javax.net.ssl.X509TrustManager
        public void checkServerTrusted(X509Certificate[] x509CertificateArr, String str) throws CertificateException {
            HttpHelper.nativeCheckServerTrusted(x509CertificateArr, str);
        }

        @Override // javax.net.ssl.X509TrustManager
        public X509Certificate[] getAcceptedIssuers() {
            return new X509Certificate[0];
        }
    }

    public static class TrustAllHostnameVerifier implements HostnameVerifier {
        @Override // javax.net.ssl.HostnameVerifier
        public boolean verify(String str, SSLSession sSLSession) {
            return HttpHelper.nativeVerify(str, sSLSession);
        }
    }
}
