package com.gme.av.sdk;

import android.content.Context;
import com.gme.av.utils.QLog;

/* loaded from: classes.dex */
public class GMELibLoader {
    private static final String TAG = "SoUtil";
    private static String gmesoVersion = "2_9_0_756c12ea";
    private static boolean sLoadLibrary = false;

    private static native String nativeGetGmeSoVersion();

    public static int loadSdkLibrary(Context context) {
        boolean zCheckSo;
        if (sLoadLibrary) {
            zCheckSo = true;
        } else {
            boolean zLoadSo = loadSo("gmesdk");
            sLoadLibrary = zLoadSo;
            if (!zLoadSo) {
                return AVError.AV_ERR_LOAD_LIB_FAILED;
            }
            zCheckSo = checkSo();
        }
        if (zCheckSo) {
            return 0;
        }
        return AVError.AV_ERR_SDK_NOT_FULL_UPDATE;
    }

    public static String getGMEVersion() {
        return gmesoVersion;
    }

    public static boolean checkSo() {
        try {
            if (gmesoVersion.equals("localGmeSoVersion")) {
                return true;
            }
            String strNativeGetGmeSoVersion = nativeGetGmeSoVersion();
            boolean zEquals = gmesoVersion.equals(strNativeGetGmeSoVersion);
            QLog.d(TAG, "gmeSoVersion =  " + gmesoVersion + "nativeGmeSoVersion = " + strNativeGetGmeSoVersion);
            return zEquals;
        } catch (UnsatisfiedLinkError e) {
            QLog.d(TAG, "call nativeGetGmeVersion failed: " + e.getMessage());
            return false;
        }
    }

    public static boolean loadSo(String str) {
        try {
            System.loadLibrary(str);
            return true;
        } catch (UnsatisfiedLinkError e) {
            QLog.d(TAG, "load so failed: " + e.getMessage());
            return false;
        }
    }

    public static boolean isLoadLibrary() {
        return sLoadLibrary;
    }
}
