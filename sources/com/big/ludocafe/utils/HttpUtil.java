package com.big.ludocafe.utils;

import android.util.Log;
import com.google.common.net.HttpHeaders;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.UnsupportedEncodingException;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLEncoder;
import java.util.HashMap;
import java.util.Iterator;
import org.json.JSONObject;

/* loaded from: classes.dex */
public class HttpUtil {
    private static final int DEFAULT_CONNECT_TIMEOUT = 3000;
    private static final int DEFAULT_READ_TIMEOUT = 10000;

    public static String getHttpUrlRoot() {
        String str;
        if (Tools.isRelease()) {
            str = "https://i.egyludo.com/";
        } else {
            str = "https://itest-yy.egyludo.com/";
        }
        Log.e("ANDROID DOMAIN", str);
        return str;
    }

    public static String httpGet(String str) throws IOException {
        try {
            String str2 = getHttpUrlRoot() + str;
            System.out.println(str2);
            HttpURLConnection httpURLConnection = (HttpURLConnection) new URL(str2).openConnection();
            httpURLConnection.setRequestProperty(HttpHeaders.CONTENT_TYPE, "application/json");
            httpURLConnection.setConnectTimeout(3000);
            httpURLConnection.connect();
            BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(httpURLConnection.getInputStream()));
            StringBuilder sb = new StringBuilder();
            while (true) {
                String line = bufferedReader.readLine();
                if (line != null) {
                    sb.append(line);
                } else {
                    return sb.toString();
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
            httpGetTry(str, 5);
            return "";
        }
    }

    public static String httpGetTry(String str, int i) throws IOException {
        if (i <= 0) {
            return "";
        }
        int i2 = i - 1;
        try {
            String str2 = getHttpUrlRoot() + str;
            System.out.println(str2);
            HttpURLConnection httpURLConnection = (HttpURLConnection) new URL(str2).openConnection();
            httpURLConnection.setRequestProperty(HttpHeaders.CONTENT_TYPE, "application/json");
            httpURLConnection.setConnectTimeout(3000);
            httpURLConnection.connect();
            BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(httpURLConnection.getInputStream()));
            StringBuilder sb = new StringBuilder();
            while (true) {
                String line = bufferedReader.readLine();
                if (line != null) {
                    sb.append(line);
                } else {
                    return sb.toString();
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
            httpGetTry(str, i2);
            return "";
        }
    }

    public static String httpPost(String str, JSONObject jSONObject) {
        try {
            HttpPostForm httpPostForm = new HttpPostForm(getHttpUrlRoot() + str, "utf-8", new HashMap());
            if (jSONObject != null) {
                Iterator<String> itKeys = jSONObject.keys();
                while (itKeys.hasNext()) {
                    String next = itKeys.next();
                    httpPostForm.addFormField(next, jSONObject.getString(next));
                }
            }
            System.out.println(httpPostForm.finish());
            return "";
        } catch (Exception unused) {
            return "";
        }
    }

    public static String httpPost(String str) {
        return httpPost(str, null);
    }

    public static String getEncodeValue(String str) {
        try {
            return URLEncoder.encode(str, "UTF-8");
        } catch (UnsupportedEncodingException e) {
            e.printStackTrace();
            return "";
        }
    }
}
