package com.boke.sdk.core.b;

import android.text.TextUtils;
import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;
import java.util.Map;

/* loaded from: classes.dex */
public class g {

    /* renamed from: a, reason: collision with root package name */
    private boolean f32a;

    class a implements Runnable {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ String f33a;
        final /* synthetic */ Map b;
        final /* synthetic */ Map c;
        final /* synthetic */ com.boke.sdk.core.b.a d;
        final /* synthetic */ int e;
        final /* synthetic */ int f;

        a(String str, Map map, Map map2, com.boke.sdk.core.b.a aVar, int i, int i2) {
            this.f33a = str;
            this.b = map;
            this.c = map2;
            this.d = aVar;
            this.e = i;
            this.f = i2;
        }

        @Override // java.lang.Runnable
        public void run() {
            f fVarA = new e().a(g.this.a(this.f33a, (Map<String, String>) this.b), this.c);
            int i = fVarA.d;
            if (i == 200 || i == 204) {
                com.boke.sdk.core.b.a aVar = this.d;
                if (aVar != null) {
                    aVar.c(fVarA);
                    return;
                }
                return;
            }
            if (!g.this.f32a && com.boke.sdk.core.b.d.a(fVarA.d)) {
                g.this.f32a = true;
                g.this.a(fVarA.c, this.b, this.c, this.e, this.d);
                return;
            }
            int i2 = this.f;
            if (i2 > 0) {
                g.this.a(this.f33a, this.b, this.c, i2, this.d);
                return;
            }
            com.boke.sdk.core.b.a aVar2 = this.d;
            if (aVar2 != null) {
                aVar2.a(fVarA);
            }
        }
    }

    class b implements Runnable {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ String f34a;
        final /* synthetic */ Map b;
        final /* synthetic */ String c;
        final /* synthetic */ Map d;
        final /* synthetic */ com.boke.sdk.core.b.a e;
        final /* synthetic */ int f;
        final /* synthetic */ int g;

        b(String str, Map map, String str2, Map map2, com.boke.sdk.core.b.a aVar, int i, int i2) {
            this.f34a = str;
            this.b = map;
            this.c = str2;
            this.d = map2;
            this.e = aVar;
            this.f = i;
            this.g = i2;
        }

        @Override // java.lang.Runnable
        public void run() throws Throwable {
            f fVarA = new e().a(this.f34a, g.this.a((Map<String, String>) this.b, this.c), g.this.b(this.b, this.c), this.d);
            int i = fVarA.d;
            if (i == 200 || i == 204) {
                com.boke.sdk.core.b.a aVar = this.e;
                if (aVar != null) {
                    aVar.c(fVarA);
                    return;
                }
                return;
            }
            if (!g.this.f32a && com.boke.sdk.core.b.d.a(fVarA.d)) {
                g.this.f32a = true;
                g.this.a(fVarA.c, (Map<String, String>) this.b, this.c, (Map<String, String>) this.d, this.f, this.e);
                return;
            }
            int i2 = this.g;
            if (i2 > 0) {
                g.this.a(this.f34a, (Map<String, String>) this.b, this.c, (Map<String, String>) this.d, i2, this.e);
                return;
            }
            com.boke.sdk.core.b.a aVar2 = this.e;
            if (aVar2 != null) {
                aVar2.a(fVarA);
            }
        }
    }

    static /* synthetic */ class c {

        /* renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f35a;

        static {
            int[] iArr = new int[com.boke.sdk.core.b.b.values().length];
            f35a = iArr;
            try {
                iArr[com.boke.sdk.core.b.b.GET.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f35a[com.boke.sdk.core.b.b.POST.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    public static class d {

        /* renamed from: a, reason: collision with root package name */
        private com.boke.sdk.core.b.b f36a;
        private String b;
        private Map<String, String> c;
        private String d;
        private Map<String, String> e;
        private com.boke.sdk.core.b.a f;
        private int g = 1;

        public d(com.boke.sdk.core.b.b bVar, String str) {
            this.f36a = bVar;
            this.b = str;
        }

        public d a(int i) {
            this.g = i;
            return this;
        }

        public d a(com.boke.sdk.core.b.a aVar) {
            this.f = aVar;
            return this;
        }

        public d a(String str) {
            this.d = str;
            return this;
        }

        public void a() {
            com.boke.sdk.core.b.b bVar = this.f36a;
            if (bVar == com.boke.sdk.core.b.b.POST && this.c == null) {
                new g(this.b, this.d, this.e, this.g, this.f, (a) null);
            } else {
                new g(bVar, this.b, this.c, this.e, this.g, this.f, null);
            }
        }
    }

    private g(com.boke.sdk.core.b.b bVar, String str, Map<String, String> map, Map<String, String> map2, int i, com.boke.sdk.core.b.a aVar) {
        this.f32a = false;
        int i2 = c.f35a[bVar.ordinal()];
        if (i2 == 1) {
            a(str, map, map2, i, aVar);
        } else {
            if (i2 != 2) {
                return;
            }
            a(str, map, "", map2, i, aVar);
        }
    }

    /* synthetic */ g(com.boke.sdk.core.b.b bVar, String str, Map map, Map map2, int i, com.boke.sdk.core.b.a aVar, a aVar2) {
        this(bVar, str, (Map<String, String>) map, (Map<String, String>) map2, i, aVar);
    }

    private g(String str, String str2, Map<String, String> map, int i, com.boke.sdk.core.b.a aVar) {
        this.f32a = false;
        a(str, (Map<String, String>) null, str2, map, i, aVar);
    }

    /* synthetic */ g(String str, String str2, Map map, int i, com.boke.sdk.core.b.a aVar, a aVar2) {
        this(str, str2, map, i, aVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public String a(String str, Map<String, String> map) {
        if (str == null || map == null) {
            return str;
        }
        String str2 = str.contains("?") ? str + "&" : str + "?";
        for (String str3 : map.keySet()) {
            str2 = str2 + str3 + "=" + map.get(str3) + "&";
        }
        return str2.substring(0, str2.length() - 1);
    }

    private String a(Map<String, String> map) {
        if (map != null) {
            StringBuilder sb = new StringBuilder();
            try {
                boolean z = true;
                for (Map.Entry<String, String> entry : map.entrySet()) {
                    if (z) {
                        z = false;
                    } else {
                        sb.append("&");
                    }
                    sb.append(URLEncoder.encode(entry.getKey(), "UTF-8"));
                    sb.append("=");
                    sb.append(URLEncoder.encode(entry.getValue(), "UTF-8"));
                }
                return sb.toString();
            } catch (UnsupportedEncodingException unused) {
            }
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public String a(Map<String, String> map, String str) {
        if (map != null) {
            return a(map);
        }
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        return str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(String str, Map<String, String> map, String str2, Map<String, String> map2, int i, com.boke.sdk.core.b.a aVar) {
        com.boke.sdk.core.b.c.a(new b(str, map, str2, map2, aVar, i, i - 1));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(String str, Map<String, String> map, Map<String, String> map2, int i, com.boke.sdk.core.b.a aVar) {
        com.boke.sdk.core.b.c.a(new a(str, map, map2, aVar, i, i - 1));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public String b(Map<String, String> map, String str) {
        if (map == null && !TextUtils.isEmpty(str)) {
            return "application/json;charset=utf-8";
        }
        return null;
    }
}
