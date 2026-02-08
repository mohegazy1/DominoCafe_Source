package com.boke.orion.sdk.oversea.a.a.a;

import android.content.Context;
import android.text.TextUtils;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.concurrent.locks.ReentrantLock;
import org.json.JSONArray;

/* loaded from: classes.dex */
public class a {

    /* renamed from: a, reason: collision with root package name */
    private static com.boke.sdk.core.a.a f6a;
    private static LinkedList<String> b;
    private static ReentrantLock c = new ReentrantLock();

    public static String a(String str) {
        if (TextUtils.isEmpty(str)) {
            return "";
        }
        try {
            return f6a.d(str);
        } catch (Exception e) {
            e.printStackTrace();
            return "";
        }
    }

    private static void a() throws Throwable {
        JSONArray jSONArrayB;
        com.boke.sdk.core.a.a aVar = f6a;
        if (aVar == null || (jSONArrayB = aVar.b("request_array_code")) == null || jSONArrayB.length() == 0 || c()) {
            return;
        }
        try {
            int size = b.size();
            for (int i = 0; i < jSONArrayB.length(); i++) {
                int i2 = jSONArrayB.getInt(i);
                Iterator<String> it = b.iterator();
                while (it.hasNext() && it.next().hashCode() == i2) {
                    it.remove();
                }
            }
            if (size != b.size()) {
                a(b);
            }
            f6a.a("request_array_code", new JSONArray());
        } catch (Exception e) {
            com.boke.orion.sdk.oversea.c.a.a(e);
        }
    }

    private static void a(int i) throws Throwable {
        com.boke.sdk.core.a.a aVar = f6a;
        if (aVar == null) {
            return;
        }
        JSONArray jSONArrayB = aVar.b("request_array_code");
        if (jSONArrayB == null) {
            jSONArrayB = new JSONArray();
        }
        jSONArrayB.put(i);
        f6a.a("request_array_code", jSONArrayB, 86400);
    }

    public static void a(Context context) {
        if (f6a == null) {
            f6a = com.boke.sdk.core.a.a.a(context, "orionOverseaCache");
        }
    }

    public static void a(String str, String str2) throws Throwable {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        try {
            f6a.a(str, str2);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private static void a(LinkedList<String> linkedList) {
        try {
            try {
                c.lock();
                f6a.a("request_array", linkedList, 86400);
            } catch (Exception e) {
                com.boke.orion.sdk.oversea.c.a.a(e);
            }
        } finally {
            c.unlock();
        }
    }

    public static String b() throws Throwable {
        if (f6a == null) {
            return null;
        }
        try {
            if (c()) {
                b = (LinkedList) f6a.c("request_array");
                if (c()) {
                    return null;
                }
                a();
                if (c()) {
                    return null;
                }
            }
            com.boke.orion.sdk.oversea.c.a.a("cacheLength = " + b.size());
            String strPop = b.pop();
            a(strPop.hashCode());
            return strPop;
        } catch (Exception e) {
            com.boke.orion.sdk.oversea.c.a.a(e);
            return null;
        }
    }

    public static void b(String str) {
        if (f6a == null || TextUtils.isEmpty(str)) {
            return;
        }
        try {
            LinkedList linkedList = (LinkedList) f6a.c("request_array");
            if (linkedList == null) {
                linkedList = new LinkedList();
            }
            linkedList.add(str);
            a((LinkedList<String>) linkedList);
        } catch (Exception e) {
            com.boke.orion.sdk.oversea.c.a.a(e);
        }
    }

    private static boolean c() {
        LinkedList<String> linkedList = b;
        return linkedList == null || linkedList.isEmpty();
    }
}
