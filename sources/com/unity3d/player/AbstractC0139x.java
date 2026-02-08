package com.unity3d.player;

/* renamed from: com.unity3d.player.x, reason: case insensitive filesystem */
/* loaded from: classes2.dex */
abstract class AbstractC0139x {
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0033  */
    /* JADX WARN: Type inference failed for: r2v0 */
    /* JADX WARN: Type inference failed for: r2v2 */
    /* JADX WARN: Type inference failed for: r2v4, types: [boolean] */
    /* JADX WARN: Type inference failed for: r2v5 */
    /* JADX WARN: Type inference failed for: r2v6 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void a(android.app.Activity r5) {
        /*
            if (r5 == 0) goto L54
            android.view.Window r0 = r5.getWindow()
            if (r0 == 0) goto L54
            boolean r0 = com.unity3d.player.PlatformSupport.PIE_SUPPORT
            if (r0 == 0) goto L54
            boolean r0 = com.unity3d.player.PlatformSupport.VANILLA_ICE_CREAM_SUPPORT
            if (r0 == 0) goto L11
            goto L33
        L11:
            boolean r0 = com.unity3d.player.PlatformSupport.RED_VELVET_CAKE_SUPPORT
            java.lang.String r1 = "unity.render-outside-safearea"
            r2 = 0
            r3 = 128(0x80, float:1.8E-43)
            if (r0 == 0) goto L35
            android.content.pm.PackageManager r0 = r5.getPackageManager()     // Catch: java.lang.Exception -> L2f
            java.lang.String r4 = r5.getPackageName()     // Catch: java.lang.Exception -> L2f
            android.content.pm.ApplicationInfo r0 = r0.getApplicationInfo(r4, r3)     // Catch: java.lang.Exception -> L2f
            if (r0 == 0) goto L30
            android.os.Bundle r0 = r0.metaData     // Catch: java.lang.Exception -> L2f
            boolean r0 = r0.getBoolean(r1)     // Catch: java.lang.Exception -> L2f
            goto L31
        L2f:
        L30:
            r0 = 0
        L31:
            if (r0 == 0) goto L49
        L33:
            r2 = 3
            goto L49
        L35:
            android.content.pm.PackageManager r0 = r5.getPackageManager()     // Catch: java.lang.Exception -> L49
            java.lang.String r4 = r5.getPackageName()     // Catch: java.lang.Exception -> L49
            android.content.pm.ApplicationInfo r0 = r0.getApplicationInfo(r4, r3)     // Catch: java.lang.Exception -> L49
            if (r0 == 0) goto L49
            android.os.Bundle r0 = r0.metaData     // Catch: java.lang.Exception -> L49
            boolean r2 = r0.getBoolean(r1)     // Catch: java.lang.Exception -> L49
        L49:
            android.view.Window r5 = r5.getWindow()
            android.view.WindowManager$LayoutParams r5 = r5.getAttributes()
            androidx.activity.ComponentDialog$$ExternalSyntheticApiModelOutline0.m(r5, r2)
        L54:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.unity3d.player.AbstractC0139x.a(android.app.Activity):void");
    }
}
