package com.boke.sdk.core.c;

import android.util.Base64;

/* loaded from: classes.dex */
public class a {
    public static String a(String str) {
        return Base64.encodeToString(a(str.getBytes()), 0);
    }

    /* JADX WARN: Not initialized variable reg: 2, insn: 0x004b: MOVE (r0 I:??[OBJECT, ARRAY]) = (r2 I:??[OBJECT, ARRAY]), block:B:31:0x004b */
    /* JADX WARN: Removed duplicated region for block: B:40:0x004e A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static byte[] a(byte[] r5) throws java.lang.Throwable {
        /*
            r0 = 0
            if (r5 == 0) goto L5a
            int r1 = r5.length
            if (r1 > 0) goto L7
            goto L5a
        L7:
            java.util.zip.Deflater r1 = new java.util.zip.Deflater
            r1.<init>()
            r1.reset()
            r1.setInput(r5)
            r1.finish()
            java.io.ByteArrayOutputStream r2 = new java.io.ByteArrayOutputStream     // Catch: java.lang.Throwable -> L35 java.lang.Exception -> L37
            int r5 = r5.length     // Catch: java.lang.Throwable -> L35 java.lang.Exception -> L37
            r2.<init>(r5)     // Catch: java.lang.Throwable -> L35 java.lang.Exception -> L37
            r5 = 1024(0x400, float:1.435E-42)
            byte[] r5 = new byte[r5]     // Catch: java.lang.Exception -> L33 java.lang.Throwable -> L4a
        L1f:
            boolean r3 = r1.finished()     // Catch: java.lang.Exception -> L33 java.lang.Throwable -> L4a
            if (r3 != 0) goto L2e
            int r3 = r1.deflate(r5)     // Catch: java.lang.Exception -> L33 java.lang.Throwable -> L4a
            r4 = 0
            r2.write(r5, r4, r3)     // Catch: java.lang.Exception -> L33 java.lang.Throwable -> L4a
            goto L1f
        L2e:
            byte[] r0 = r2.toByteArray()     // Catch: java.lang.Exception -> L33 java.lang.Throwable -> L4a
            goto L3e
        L33:
            r5 = move-exception
            goto L39
        L35:
            r5 = move-exception
            goto L4c
        L37:
            r5 = move-exception
            r2 = r0
        L39:
            com.boke.sdk.core.c.d.a(r5)     // Catch: java.lang.Throwable -> L4a
            if (r2 == 0) goto L46
        L3e:
            r2.close()     // Catch: java.io.IOException -> L42
            goto L46
        L42:
            r5 = move-exception
            com.boke.sdk.core.c.d.a(r5)
        L46:
            r1.end()
            return r0
        L4a:
            r5 = move-exception
            r0 = r2
        L4c:
            if (r0 == 0) goto L56
            r0.close()     // Catch: java.io.IOException -> L52
            goto L56
        L52:
            r0 = move-exception
            com.boke.sdk.core.c.d.a(r0)
        L56:
            r1.end()
            throw r5
        L5a:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.boke.sdk.core.c.a.a(byte[]):byte[]");
    }
}
