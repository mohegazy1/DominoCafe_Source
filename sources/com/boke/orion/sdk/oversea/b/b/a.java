package com.boke.orion.sdk.oversea.b.b;

import android.text.TextUtils;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes.dex */
public class a {

    /* renamed from: a, reason: collision with root package name */
    private String f11a;
    private String b;
    private String c;
    private String d;

    public String a() {
        return this.f11a;
    }

    public void a(String str) {
        this.f11a = str;
    }

    public String b() {
        return this.b;
    }

    public void b(String str) {
        this.b = str;
    }

    public String c() {
        return this.d;
    }

    public void c(String str) {
        this.d = str;
    }

    public String d() throws JSONException {
        String strA;
        if (!TextUtils.isEmpty(this.c)) {
            return this.c;
        }
        try {
            strA = com.boke.sdk.core.c.a.a(b());
        } catch (Exception e) {
            com.boke.orion.sdk.oversea.c.a.a(e);
        }
        if (strA == null) {
            com.boke.orion.sdk.oversea.c.a.b("requestMsg compress error.");
            return null;
        }
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("appId", a());
        jSONObject.put("data", strA);
        this.c = jSONObject.toString();
        return this.c;
    }
}
