package com.boke.sdk.core.b;

import java.util.Locale;

/* loaded from: classes.dex */
public class f {

    /* renamed from: a, reason: collision with root package name */
    public String f31a;
    public String b;
    public String c;
    public int d;
    public long e;
    public Exception f;

    public String toString() {
        Locale locale = Locale.getDefault();
        Integer numValueOf = Integer.valueOf(this.d);
        String str = this.f31a;
        String str2 = this.c;
        String str3 = this.b;
        Long lValueOf = Long.valueOf(this.e);
        Exception exc = this.f;
        return String.format(locale, "code:%d\nresult:%s\nlocation:%s\nerrorMsg:%s\ndatetime:%d\nexception:%s", numValueOf, str, str2, str3, lValueOf, exc == null ? "" : exc.getMessage());
    }
}
