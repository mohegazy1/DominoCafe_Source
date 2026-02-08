package com.boke.orion.sdk.oversea.b;

import android.text.TextUtils;
import androidx.core.app.NotificationCompat;
import com.boke.sdk.core.b.a;
import com.boke.sdk.core.b.g;
import java.util.concurrent.CountDownLatch;
import org.json.JSONObject;

/* loaded from: classes.dex */
public class a {

    /* renamed from: com.boke.orion.sdk.oversea.b.a$a, reason: collision with other inner class name */
    static class C0006a extends a.AbstractC0013a {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ com.boke.sdk.core.b.a f9a;

        C0006a(com.boke.sdk.core.b.a aVar) {
            this.f9a = aVar;
        }

        @Override // com.boke.sdk.core.b.a
        public void a(int i, String str) {
            this.f9a.a(i, str);
        }

        @Override // com.boke.sdk.core.b.a
        public void a(JSONObject jSONObject) {
            if (jSONObject == null) {
                this.f9a.a(-1, "response jsonObject is null.");
                return;
            }
            int iOptInt = jSONObject.optInt("code", -1);
            if (iOptInt == 0) {
                this.f9a.a((com.boke.sdk.core.b.a) jSONObject);
            } else {
                this.f9a.a(iOptInt, jSONObject.optString(NotificationCompat.CATEGORY_MESSAGE));
            }
        }
    }

    static class b extends a.AbstractC0013a {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ StringBuilder f10a;
        final /* synthetic */ CountDownLatch b;

        b(StringBuilder sb, CountDownLatch countDownLatch) {
            this.f10a = sb;
            this.b = countDownLatch;
        }

        @Override // com.boke.sdk.core.b.a
        public void a(int i, String str) {
            this.b.countDown();
        }

        @Override // com.boke.sdk.core.b.a
        public void a(JSONObject jSONObject) {
            if (jSONObject != null) {
                this.f10a.append(jSONObject);
            }
            this.b.countDown();
        }
    }

    public static JSONObject a() throws InterruptedException {
        StringBuilder sb = new StringBuilder();
        try {
            CountDownLatch countDownLatch = new CountDownLatch(1);
            new g.d(com.boke.sdk.core.b.b.GET, com.boke.orion.sdk.oversea.core.config.a.a()).a(new b(sb, countDownLatch)).a();
            countDownLatch.await();
            if (TextUtils.isEmpty(sb)) {
                return null;
            }
            return new JSONObject(sb.toString());
        } catch (Exception e) {
            com.boke.orion.sdk.oversea.c.a.a(e);
            return null;
        }
    }

    public static void a(com.boke.orion.sdk.oversea.b.b.a aVar, com.boke.sdk.core.b.a aVar2) {
        if (aVar == null) {
            return;
        }
        try {
            a(aVar.d(), 0, aVar2);
        } catch (Exception e) {
            com.boke.orion.sdk.oversea.c.a.a(e);
        }
    }

    private static void a(String str, int i, com.boke.sdk.core.b.a aVar) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        try {
            new g.d(com.boke.sdk.core.b.b.POST, com.boke.orion.sdk.oversea.core.config.a.b()).a(str).a(i).a(new C0006a(aVar)).a();
        } catch (Exception e) {
            com.boke.orion.sdk.oversea.c.a.a(e);
        }
    }

    public static void a(String str, com.boke.sdk.core.b.a aVar) {
        a(str, 0, aVar);
    }
}
