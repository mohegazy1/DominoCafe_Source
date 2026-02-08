package com.gme.av.ptt;

import android.util.Base64;
import com.gme.av.utils.HttpHelper;
import com.gme.av.utils.QLog;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.SSLSocketFactory;

/* loaded from: classes.dex */
public class TokenFetcher {
    public static final String TAG = "TokenFetcher";
    private static TokenFetcher s_instance;
    private HostnameVerifier _hostnameVerifier;
    private SSLSocketFactory _sslSocketFactory;
    private AppInfo mAppInfo;
    private int StreamRecTimeOut = 30;
    private final int MILLONSECOND = 1000;

    public static class AppInfo {
        public String accounttype;
        public String appidat3rd;
        public byte[] authBuffer;
        public String identifier;
        public String sdk_appid;
    }

    public interface HttpRequestListener {
        void onCompleted(int i, String str, Object obj);
    }

    private TokenFetcher() {
        this.mAppInfo = null;
        AppInfo appInfo = new AppInfo();
        this.mAppInfo = appInfo;
        appInfo.sdk_appid = "1400029763";
        this.mAppInfo.appidat3rd = "1400029763";
        this.mAppInfo.accounttype = "12346";
        this.mAppInfo.authBuffer = null;
        this.mAppInfo.identifier = "354589908";
        this._sslSocketFactory = HttpHelper.createSSLSocketFactory();
        this._hostnameVerifier = new HttpHelper.TrustAllHostnameVerifier();
    }

    public static TokenFetcher getInstance() {
        TokenFetcher tokenFetcher;
        synchronized (TokenFetcher.class) {
            if (s_instance == null) {
                s_instance = new TokenFetcher();
            }
            tokenFetcher = s_instance;
        }
        return tokenFetcher;
    }

    public void setAppInfo(AppInfo appInfo) {
        this.mAppInfo = appInfo;
        if (appInfo.authBuffer != null) {
            QLog.i(TAG, String.format("setAppInfo authbuffer=%s", Base64.encodeToString(this.mAppInfo.authBuffer, 0)));
        } else {
            QLog.i(TAG, String.format("setAppInfo authbuffer is null", new Object[0]));
        }
    }

    public AppInfo getAppInfo() {
        return this.mAppInfo;
    }

    public void SetStreamingRecTimeOut(int i) {
        this.StreamRecTimeOut = i;
    }

    public void httpRequestWithBody(final String str, final byte[] bArr, int i, final HttpRequestListener httpRequestListener, final Object obj) {
        new Thread(new Runnable() { // from class: com.gme.av.ptt.TokenFetcher.1
            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Removed duplicated region for block: B:108:0x01f4  */
            /* JADX WARN: Removed duplicated region for block: B:111:0x01fb  */
            /* JADX WARN: Removed duplicated region for block: B:119:0x01d2 A[EXC_TOP_SPLITTER, SYNTHETIC] */
            /* JADX WARN: Removed duplicated region for block: B:126:0x01e3 A[EXC_TOP_SPLITTER, SYNTHETIC] */
            /* JADX WARN: Removed duplicated region for block: B:143:? A[SYNTHETIC] */
            /* JADX WARN: Removed duplicated region for block: B:94:0x01c9 A[PHI: r0 r2 r4 r5 r6
              0x01c9: PHI (r0v4 ??) = (r0v9 ??), (r0v10 ??) binds: [B:75:0x017d, B:93:0x01c7] A[DONT_GENERATE, DONT_INLINE]
              0x01c9: PHI (r2v5 java.lang.String) = (r2v3 java.lang.String), (r2v6 java.lang.String) binds: [B:75:0x017d, B:93:0x01c7] A[DONT_GENERATE, DONT_INLINE]
              0x01c9: PHI (r4v10 java.io.BufferedReader) = (r4v33 java.io.BufferedReader), (r4v34 java.io.BufferedReader) binds: [B:75:0x017d, B:93:0x01c7] A[DONT_GENERATE, DONT_INLINE]
              0x01c9: PHI (r5v7 java.io.DataOutputStream) = (r5v37 java.io.DataOutputStream), (r5v38 java.io.DataOutputStream) binds: [B:75:0x017d, B:93:0x01c7] A[DONT_GENERATE, DONT_INLINE]
              0x01c9: PHI (r6v7 java.net.HttpURLConnection) = (r6v5 java.net.HttpURLConnection), (r6v8 java.net.HttpURLConnection) binds: [B:75:0x017d, B:93:0x01c7] A[DONT_GENERATE, DONT_INLINE]] */
            /* JADX WARN: Type inference failed for: r0v10 */
            /* JADX WARN: Type inference failed for: r0v2, types: [com.gme.av.ptt.TokenFetcher$HttpRequestListener] */
            /* JADX WARN: Type inference failed for: r0v4, types: [com.gme.av.ptt.TokenFetcher$HttpRequestListener] */
            /* JADX WARN: Type inference failed for: r0v5, types: [com.gme.av.ptt.TokenFetcher$HttpRequestListener] */
            /* JADX WARN: Type inference failed for: r0v9 */
            /* JADX WARN: Type inference failed for: r4v11, types: [java.io.BufferedReader] */
            /* JADX WARN: Type inference failed for: r4v12, types: [java.lang.String] */
            /* JADX WARN: Type inference failed for: r4v13 */
            /* JADX WARN: Type inference failed for: r4v18 */
            /* JADX WARN: Type inference failed for: r4v19 */
            /* JADX WARN: Type inference failed for: r4v2 */
            /* JADX WARN: Type inference failed for: r4v20 */
            /* JADX WARN: Type inference failed for: r4v21 */
            /* JADX WARN: Type inference failed for: r4v29 */
            /* JADX WARN: Type inference failed for: r4v3 */
            /* JADX WARN: Type inference failed for: r4v31 */
            /* JADX WARN: Type inference failed for: r4v6, types: [java.io.BufferedReader] */
            /* JADX WARN: Type inference failed for: r4v7, types: [java.lang.String] */
            /* JADX WARN: Type inference failed for: r4v8 */
            /* JADX WARN: Type inference failed for: r5v4, types: [java.lang.String] */
            /* JADX WARN: Type inference failed for: r5v9, types: [java.lang.String] */
            @Override // java.lang.Runnable
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public void run() throws java.lang.Throwable {
                /*
                    Method dump skipped, instructions count: 513
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: com.gme.av.ptt.TokenFetcher.AnonymousClass1.run():void");
            }
        }).start();
    }

    public void httpRequest(final String str, final String str2, final HttpRequestListener httpRequestListener, final Object obj) {
        new Thread(new Runnable() { // from class: com.gme.av.ptt.TokenFetcher.2
            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Removed duplicated region for block: B:110:0x01de  */
            /* JADX WARN: Removed duplicated region for block: B:113:0x01e5  */
            /* JADX WARN: Removed duplicated region for block: B:115:0x01cd A[EXC_TOP_SPLITTER, SYNTHETIC] */
            /* JADX WARN: Removed duplicated region for block: B:132:0x01bc A[EXC_TOP_SPLITTER, SYNTHETIC] */
            /* JADX WARN: Removed duplicated region for block: B:145:? A[SYNTHETIC] */
            /* JADX WARN: Removed duplicated region for block: B:96:0x01b3 A[PHI: r0 r2 r4 r7 r8
              0x01b3: PHI (r0v13 ??) = (r0v43 ??), (r0v44 ??) binds: [B:77:0x0173, B:95:0x01b1] A[DONT_GENERATE, DONT_INLINE]
              0x01b3: PHI (r2v8 java.io.BufferedReader) = (r2v28 java.io.BufferedReader), (r2v29 java.io.BufferedReader) binds: [B:77:0x0173, B:95:0x01b1] A[DONT_GENERATE, DONT_INLINE]
              0x01b3: PHI (r4v5 java.lang.String) = (r4v3 java.lang.String), (r4v6 java.lang.String) binds: [B:77:0x0173, B:95:0x01b1] A[DONT_GENERATE, DONT_INLINE]
              0x01b3: PHI (r7v5 java.io.DataOutputStream) = (r7v3 java.io.DataOutputStream), (r7v6 java.io.DataOutputStream) binds: [B:77:0x0173, B:95:0x01b1] A[DONT_GENERATE, DONT_INLINE]
              0x01b3: PHI (r8v7 java.net.HttpURLConnection) = (r8v5 java.net.HttpURLConnection), (r8v8 java.net.HttpURLConnection) binds: [B:77:0x0173, B:95:0x01b1] A[DONT_GENERATE, DONT_INLINE]] */
            /* JADX WARN: Type inference failed for: r0v13, types: [com.gme.av.ptt.TokenFetcher$HttpRequestListener] */
            /* JADX WARN: Type inference failed for: r0v43 */
            /* JADX WARN: Type inference failed for: r0v44 */
            /* JADX WARN: Type inference failed for: r1v3, types: [java.lang.Object] */
            /* JADX WARN: Type inference failed for: r2v0, types: [java.lang.String] */
            /* JADX WARN: Type inference failed for: r2v1 */
            /* JADX WARN: Type inference failed for: r2v10, types: [java.io.BufferedReader] */
            /* JADX WARN: Type inference failed for: r2v14 */
            /* JADX WARN: Type inference failed for: r2v24 */
            /* JADX WARN: Type inference failed for: r2v30 */
            /* JADX WARN: Type inference failed for: r2v31 */
            /* JADX WARN: Type inference failed for: r2v32 */
            /* JADX WARN: Type inference failed for: r2v34 */
            /* JADX WARN: Type inference failed for: r2v4 */
            /* JADX WARN: Type inference failed for: r2v5 */
            /* JADX WARN: Type inference failed for: r2v7 */
            @Override // java.lang.Runnable
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public void run() throws java.lang.Throwable {
                /*
                    Method dump skipped, instructions count: 491
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: com.gme.av.ptt.TokenFetcher.AnonymousClass2.run():void");
            }
        }).start();
    }
}
