package com.boke.sdk.core.b;

import android.text.TextUtils;
import com.google.common.net.HttpHeaders;
import java.io.BufferedWriter;
import java.io.IOException;
import java.io.OutputStreamWriter;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.Map;

/* loaded from: classes.dex */
class e {

    /* renamed from: a, reason: collision with root package name */
    private static String f30a;

    e() {
    }

    private f a(Exception exc) {
        f fVar = new f();
        fVar.f = exc;
        fVar.b = exc.getMessage();
        return fVar;
    }

    private f a(HttpURLConnection httpURLConnection) {
        f fVar = new f();
        try {
            try {
                fVar.d = httpURLConnection.getResponseCode();
                fVar.e = httpURLConnection.getDate();
                if (d.a(fVar.d)) {
                    fVar.c = d.a(httpURLConnection, f30a);
                }
                httpURLConnection.getContentLength();
                if (fVar.d < 400) {
                    fVar.f31a = d.a(httpURLConnection.getInputStream());
                } else {
                    fVar.b = d.a(httpURLConnection.getErrorStream());
                }
                if (httpURLConnection != null) {
                    httpURLConnection.disconnect();
                }
                return fVar;
            } catch (IOException e) {
                f fVarA = a(e);
                if (httpURLConnection != null) {
                    httpURLConnection.disconnect();
                }
                return fVarA;
            }
        } catch (Throwable th) {
            if (httpURLConnection != null) {
                httpURLConnection.disconnect();
            }
            throw th;
        }
    }

    private HttpURLConnection a(String str, String str2) throws IOException {
        HttpURLConnection httpURLConnection = (HttpURLConnection) new URL(str).openConnection();
        httpURLConnection.setRequestMethod(str2);
        httpURLConnection.setUseCaches(false);
        httpURLConnection.setConnectTimeout(5000);
        httpURLConnection.setReadTimeout(5000);
        if (str2.equals("POST")) {
            httpURLConnection.setDoOutput(true);
        }
        return httpURLConnection;
    }

    private void a(HttpURLConnection httpURLConnection, Map<String, String> map) {
        if (map != null) {
            for (String str : map.keySet()) {
                httpURLConnection.setRequestProperty(str, map.get(str));
            }
        }
    }

    f a(String str, String str2, String str3, Map<String, String> map) throws Throwable {
        BufferedWriter bufferedWriter = null;
        try {
            try {
                f30a = str;
                HttpURLConnection httpURLConnectionA = a(str, "POST");
                httpURLConnectionA.setDoOutput(true);
                httpURLConnectionA.setUseCaches(false);
                if (!TextUtils.isEmpty(str3)) {
                    httpURLConnectionA.setRequestProperty(HttpHeaders.CONTENT_TYPE, str3);
                }
                if (map != null) {
                    a(httpURLConnectionA, map);
                }
                httpURLConnectionA.connect();
                if (!TextUtils.isEmpty(str2)) {
                    BufferedWriter bufferedWriter2 = new BufferedWriter(new OutputStreamWriter(httpURLConnectionA.getOutputStream(), "UTF-8"));
                    try {
                        bufferedWriter2.write(str2);
                        bufferedWriter2.flush();
                        bufferedWriter = bufferedWriter2;
                    } catch (Exception e) {
                        e = e;
                        bufferedWriter = bufferedWriter2;
                        f fVarA = a(e);
                        if (bufferedWriter != null) {
                            try {
                                bufferedWriter.close();
                            } catch (IOException e2) {
                                e2.printStackTrace();
                            }
                        }
                        return fVarA;
                    } catch (Throwable th) {
                        th = th;
                        bufferedWriter = bufferedWriter2;
                        if (bufferedWriter != null) {
                            try {
                                bufferedWriter.close();
                            } catch (IOException e3) {
                                e3.printStackTrace();
                            }
                        }
                        throw th;
                    }
                }
                f fVarA2 = a(httpURLConnectionA);
                if (bufferedWriter != null) {
                    try {
                        bufferedWriter.close();
                    } catch (IOException e4) {
                        e4.printStackTrace();
                    }
                }
                return fVarA2;
            } catch (Throwable th2) {
                th = th2;
            }
        } catch (Exception e5) {
            e = e5;
        }
    }

    f a(String str, Map<String, String> map) {
        try {
            f30a = str;
            HttpURLConnection httpURLConnectionA = a(str, "GET");
            if (map != null) {
                a(httpURLConnectionA, map);
            }
            httpURLConnectionA.connect();
            return a(httpURLConnectionA);
        } catch (Exception e) {
            return a(e);
        }
    }
}
