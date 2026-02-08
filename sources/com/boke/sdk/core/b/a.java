package com.boke.sdk.core.b;

import android.text.TextUtils;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes.dex */
public abstract class a<T> {

    /* renamed from: com.boke.sdk.core.b.a$a, reason: collision with other inner class name */
    public static abstract class AbstractC0013a extends a<JSONObject> {
        @Override // com.boke.sdk.core.b.a
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public JSONObject a(String str) {
            try {
                return new JSONObject(str);
            } catch (JSONException e) {
                e.printStackTrace();
                return null;
            }
        }

        @Override // com.boke.sdk.core.b.a
        public void b(f fVar) {
        }
    }

    public abstract T a(String str);

    public abstract void a(int i, String str);

    void a(f fVar) {
        String message;
        if (!TextUtils.isEmpty(fVar.f31a)) {
            message = fVar.f31a;
        } else if (TextUtils.isEmpty(fVar.b)) {
            Exception exc = fVar.f;
            message = exc != null ? exc.getMessage() : "unknown error";
        } else {
            message = fVar.b;
        }
        a(fVar.d, message);
    }

    public abstract void a(T t);

    public abstract void b(f fVar);

    void c(f fVar) {
        a((a<T>) a(fVar.f31a));
        b(fVar);
    }
}
