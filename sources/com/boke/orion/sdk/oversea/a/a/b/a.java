package com.boke.orion.sdk.oversea.a.a.b;

import android.content.Context;
import android.os.Build;
import android.os.Environment;
import android.text.TextUtils;
import com.boke.sdk.core.c.e;
import com.boke.sdk.core.c.g;
import java.io.File;
import java.io.FileOutputStream;
import java.util.UUID;

/* loaded from: classes.dex */
public class a {
    private static a c;

    /* renamed from: a, reason: collision with root package name */
    private String[] f8a = {"android.permission.READ_EXTERNAL_STORAGE", "android.permission.WRITE_EXTERNAL_STORAGE"};
    private String b;

    public static a a() {
        if (c == null) {
            synchronized (a.class) {
                if (c == null) {
                    c = new a();
                }
            }
        }
        return c;
    }

    private String a(Context context) {
        return e.a(UUID.randomUUID().toString() + "&" + String.valueOf(System.currentTimeMillis()));
    }

    private void a(Context context, String str) throws Throwable {
        a(str);
        b(context, str);
    }

    private void a(String str) throws Throwable {
        try {
            com.boke.orion.sdk.oversea.a.a.a.a.a("clientId", str);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private String b() {
        try {
            return com.boke.orion.sdk.oversea.a.a.a.a.a("clientId");
        } catch (Exception e) {
            e.printStackTrace();
            return "";
        }
    }

    private boolean b(Context context, String str) throws Throwable {
        FileOutputStream fileOutputStream;
        boolean z = false;
        if (TextUtils.isEmpty(str) || !g.a(context, this.f8a)) {
            return false;
        }
        try {
            if (!"mounted".equals(Environment.getExternalStorageState())) {
                return true;
            }
            String strC = c(context);
            if (TextUtils.isEmpty(strC)) {
                return false;
            }
            File file = new File(strC);
            boolean zMkdirs = file.exists() ? true : file.mkdirs();
            File file2 = new File(file, "clientId");
            if (!file2.exists()) {
                zMkdirs = file2.createNewFile();
            }
            FileOutputStream fileOutputStream2 = null;
            try {
                try {
                    fileOutputStream = new FileOutputStream(file2);
                } catch (Throwable th) {
                    th = th;
                }
            } catch (Exception e) {
                e = e;
            }
            try {
                fileOutputStream.write(str.getBytes());
                fileOutputStream.close();
                z = zMkdirs;
            } catch (Exception e2) {
                e = e2;
                fileOutputStream2 = fileOutputStream;
                e.printStackTrace();
                if (fileOutputStream2 != null) {
                    fileOutputStream2.close();
                }
                return z;
            } catch (Throwable th2) {
                th = th2;
                fileOutputStream2 = fileOutputStream;
                if (fileOutputStream2 != null) {
                    fileOutputStream2.close();
                }
                throw th;
            }
            return z;
        } catch (Exception e3) {
            e3.printStackTrace();
            return z;
        }
    }

    private String c(Context context) {
        if (Build.VERSION.SDK_INT >= 29) {
            File externalFilesDir = context.getExternalFilesDir("mounted");
            return (externalFilesDir == null || !externalFilesDir.exists()) ? "" : externalFilesDir.getPath();
        }
        return Environment.getExternalStorageDirectory() + File.separator + "orion";
    }

    /* JADX WARN: Can't wrap try/catch for region: R(4:15|(12:110|16|108|17|87|18|(2:19|(1:21)(1:112))|22|104|23|98|27)|93|31) */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x006d, code lost:
    
        r7 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:63:0x00a9, code lost:
    
        r7.printStackTrace();
     */
    /* JADX WARN: Removed duplicated region for block: B:100:0x00bd A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:102:0x009e A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:113:? A[Catch: Exception -> 0x00d0, SYNTHETIC, TRY_LEAVE, TryCatch #0 {Exception -> 0x00d0, blocks: (B:6:0x000d, B:8:0x0017, B:23:0x0058, B:27:0x0060, B:31:0x0068, B:63:0x00a9, B:30:0x0065, B:26:0x005d, B:52:0x0094, B:57:0x009e, B:60:0x00a3, B:55:0x0099, B:68:0x00b3, B:73:0x00bd, B:78:0x00c7, B:82:0x00cf, B:81:0x00cc, B:76:0x00c2, B:71:0x00b8), top: B:86:0x000d, inners: #2, #3, #7, #9, #11, #12, #13, #15 }] */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00a8  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x00b3 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:91:0x0094 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:96:0x00c7 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private java.lang.String e(android.content.Context r7) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 213
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.boke.orion.sdk.oversea.a.a.b.a.e(android.content.Context):java.lang.String");
    }

    public String b(Context context) throws Throwable {
        try {
        } catch (Exception e) {
            com.boke.orion.sdk.oversea.c.a.a(e);
        }
        if (!TextUtils.isEmpty(this.b)) {
            return this.b;
        }
        String strB = b();
        this.b = strB;
        if (!TextUtils.isEmpty(strB)) {
            return this.b;
        }
        String strE = e(context);
        this.b = strE;
        if (TextUtils.isEmpty(strE)) {
            String strA = a(context);
            this.b = strA;
            a(context, strA);
        } else {
            a(this.b);
        }
        return this.b;
    }

    public void d(Context context) throws Throwable {
        try {
            String strB = b();
            String strE = e(context);
            if (TextUtils.isEmpty(strB) && TextUtils.isEmpty(strE)) {
                String strA = a(context);
                this.b = strA;
                a(context, strA);
                return;
            }
            if (!TextUtils.isEmpty(strB) && !TextUtils.isEmpty(strE)) {
                this.b = strB;
                if (strB.equals(strE)) {
                    return;
                }
            } else if (TextUtils.isEmpty(strB)) {
                this.b = strE;
                a(strE);
                return;
            } else if (!TextUtils.isEmpty(strE)) {
                return;
            } else {
                this.b = strB;
            }
            b(context, strB);
        } catch (Exception e) {
            com.boke.orion.sdk.oversea.c.a.a(e);
        }
    }
}
