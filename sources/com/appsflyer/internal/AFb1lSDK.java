package com.appsflyer.internal;

import com.appsflyer.AFLogger;
import java.io.File;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes.dex */
public final class AFb1lSDK implements AFb1uSDK {
    private final AFd1nSDK getMonetizationNetwork;

    public AFb1lSDK(AFd1nSDK aFd1nSDK) {
        this.getMonetizationNetwork = aFd1nSDK;
    }

    @Override // com.appsflyer.internal.AFb1uSDK
    public final void getMonetizationNetwork() {
        try {
            if (new File(this.getMonetizationNetwork.AFAdRevenueData.getFilesDir(), "AFRequestCache").exists()) {
                return;
            }
            new File(this.getMonetizationNetwork.AFAdRevenueData.getFilesDir(), "AFRequestCache").mkdir();
        } catch (Exception e) {
            AFLogger.afErrorLog("CACHE: Could not create cache directory", e);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:46:0x00f3 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    @Override // com.appsflyer.internal.AFb1uSDK
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.String AFAdRevenueData(com.appsflyer.internal.AFb1kSDK r8) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 252
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.appsflyer.internal.AFb1lSDK.AFAdRevenueData(com.appsflyer.internal.AFb1kSDK):java.lang.String");
    }

    @Override // com.appsflyer.internal.AFb1uSDK
    public final List<AFb1kSDK> getMediationNetwork() {
        File[] fileArrListFiles;
        ArrayList arrayList = new ArrayList();
        try {
            File file = new File(this.getMonetizationNetwork.AFAdRevenueData.getFilesDir(), "AFRequestCache");
            if (!file.exists()) {
                file.mkdir();
            }
            fileArrListFiles = file.listFiles();
        } catch (Exception e) {
            AFLogger.afErrorLog("CACHE: Could not get cached requests", e);
        }
        if (fileArrListFiles == null) {
            return arrayList;
        }
        for (File file2 : fileArrListFiles) {
            AFLogger aFLogger = AFLogger.INSTANCE;
            AFh1vSDK aFh1vSDK = AFh1vSDK.CACHE;
            StringBuilder sb = new StringBuilder("Found cached request");
            sb.append(file2.getName());
            aFLogger.i(aFh1vSDK, sb.toString());
            arrayList.add(AFAdRevenueData(file2));
        }
        return arrayList;
    }

    /* JADX WARN: Removed duplicated region for block: B:38:0x0049 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private static com.appsflyer.internal.AFb1kSDK AFAdRevenueData(java.io.File r5) throws java.lang.Throwable {
        /*
            java.lang.String r0 = "could not close load reader"
            r1 = 0
            java.io.InputStreamReader r2 = new java.io.InputStreamReader     // Catch: java.lang.Throwable -> L31 java.lang.Exception -> L33
            java.io.FileInputStream r3 = new java.io.FileInputStream     // Catch: java.lang.Throwable -> L31 java.lang.Exception -> L33
            r3.<init>(r5)     // Catch: java.lang.Throwable -> L31 java.lang.Exception -> L33
            java.nio.charset.Charset r4 = java.nio.charset.Charset.defaultCharset()     // Catch: java.lang.Throwable -> L31 java.lang.Exception -> L33
            r2.<init>(r3, r4)     // Catch: java.lang.Throwable -> L31 java.lang.Exception -> L33
            long r3 = r5.length()     // Catch: java.lang.Exception -> L2f java.lang.Throwable -> L45
            int r4 = (int) r3     // Catch: java.lang.Exception -> L2f java.lang.Throwable -> L45
            char[] r3 = new char[r4]     // Catch: java.lang.Exception -> L2f java.lang.Throwable -> L45
            r2.read(r3)     // Catch: java.lang.Exception -> L2f java.lang.Throwable -> L45
            com.appsflyer.internal.AFb1kSDK r4 = new com.appsflyer.internal.AFb1kSDK     // Catch: java.lang.Exception -> L2f java.lang.Throwable -> L45
            r4.<init>(r3)     // Catch: java.lang.Exception -> L2f java.lang.Throwable -> L45
            java.lang.String r5 = r5.getName()     // Catch: java.lang.Exception -> L2f java.lang.Throwable -> L45
            r4.getRevenue = r5     // Catch: java.lang.Exception -> L2f java.lang.Throwable -> L45
            r2.close()     // Catch: java.io.IOException -> L2a
            goto L2e
        L2a:
            r5 = move-exception
            com.appsflyer.AFLogger.afErrorLogForExcManagerOnly(r0, r5)
        L2e:
            return r4
        L2f:
            r5 = move-exception
            goto L35
        L31:
            r5 = move-exception
            goto L47
        L33:
            r5 = move-exception
            r2 = r1
        L35:
            java.lang.String r3 = "error while loading request from cache"
            com.appsflyer.AFLogger.afErrorLogForExcManagerOnly(r3, r5)     // Catch: java.lang.Throwable -> L45
            if (r2 == 0) goto L44
            r2.close()     // Catch: java.io.IOException -> L40
            goto L44
        L40:
            r5 = move-exception
            com.appsflyer.AFLogger.afErrorLogForExcManagerOnly(r0, r5)
        L44:
            return r1
        L45:
            r5 = move-exception
            r1 = r2
        L47:
            if (r1 == 0) goto L51
            r1.close()     // Catch: java.io.IOException -> L4d
            goto L51
        L4d:
            r1 = move-exception
            com.appsflyer.AFLogger.afErrorLogForExcManagerOnly(r0, r1)
        L51:
            throw r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.appsflyer.internal.AFb1lSDK.AFAdRevenueData(java.io.File):com.appsflyer.internal.AFb1kSDK");
    }

    @Override // com.appsflyer.internal.AFb1uSDK
    public final boolean AFAdRevenueData(String str) {
        File file = new File(new File(this.getMonetizationNetwork.AFAdRevenueData.getFilesDir(), "AFRequestCache"), str);
        AFLogger aFLogger = AFLogger.INSTANCE;
        AFh1vSDK aFh1vSDK = AFh1vSDK.CACHE;
        StringBuilder sb = new StringBuilder("Deleting ");
        sb.append(str);
        sb.append(" from cache");
        aFLogger.i(aFh1vSDK, sb.toString());
        if (!file.exists()) {
            return true;
        }
        try {
            return file.delete();
        } catch (Exception e) {
            StringBuilder sb2 = new StringBuilder("CACHE: Could not delete ");
            sb2.append(str);
            sb2.append(" from cache");
            AFLogger.afErrorLog(sb2.toString(), e);
            return false;
        }
    }

    @Override // com.appsflyer.internal.AFb1uSDK
    public final void getCurrencyIso4217Code() {
        try {
            File file = new File(this.getMonetizationNetwork.AFAdRevenueData.getFilesDir(), "AFRequestCache");
            if (!file.exists()) {
                file.mkdir();
                return;
            }
            File[] fileArrListFiles = file.listFiles();
            if (fileArrListFiles == null) {
                return;
            }
            for (File file2 : fileArrListFiles) {
                AFLogger aFLogger = AFLogger.INSTANCE;
                AFh1vSDK aFh1vSDK = AFh1vSDK.CACHE;
                StringBuilder sb = new StringBuilder("Found cached request");
                sb.append(file2.getName());
                aFLogger.i(aFh1vSDK, sb.toString());
                AFLogger aFLogger2 = AFLogger.INSTANCE;
                AFh1vSDK aFh1vSDK2 = AFh1vSDK.CACHE;
                StringBuilder sb2 = new StringBuilder("Deleting ");
                sb2.append(file2.getName());
                sb2.append(" from cache");
                aFLogger2.i(aFh1vSDK2, sb2.toString());
                file2.delete();
            }
        } catch (Exception e) {
            AFLogger.afErrorLog("CACHE: Could not cache request", e);
        }
    }
}
