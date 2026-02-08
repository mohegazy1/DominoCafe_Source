package com.gme.av.sdk;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.telephony.TelephonyManager;
import com.gme.av.utils.QLog;

/* loaded from: classes.dex */
public class NetworkHelp {
    public static final String TAG = "NetworkHelp";

    public static class APInfo {
        public int apType = APType.AP_UNKNOWN.value();
        public String apName = "AP_UNKNOWN";
    }

    private enum MobileCarrier {
        UNKNOWN,
        CHINA_MOBILE,
        CHINA_UNICOM,
        CHINA_TELECOM
    }

    private enum APType {
        AP_UNKNOWN(0),
        AP_WIFI(1),
        AP_2G(2),
        AP_3G(3),
        AP_4G(4);

        private int value;

        APType(int i) {
            this.value = i;
        }

        public int value() {
            return this.value;
        }
    }

    protected static APInfo getAPInfo(Context context) {
        APInfo aPInfo = new APInfo();
        if (context == null) {
            QLog.e(TAG, "getAPInfo initial context is null");
            return aPInfo;
        }
        NetworkInfo activeNetworkInfo = ((ConnectivityManager) context.getSystemService("connectivity")).getActiveNetworkInfo();
        if (activeNetworkInfo == null || !activeNetworkInfo.isConnected()) {
            return aPInfo;
        }
        int type = activeNetworkInfo.getType();
        if (type == 0) {
            return getMobileAPInfo(context, activeNetworkInfo.getSubtype());
        }
        if (type != 1) {
            return aPInfo;
        }
        aPInfo.apType = APType.AP_WIFI.value();
        aPInfo.apName = "AP_WIFI";
        return aPInfo;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    private static APInfo getMobileAPInfo(Context context, int i) {
        String subscriberId;
        MobileCarrier mobileCarrier = MobileCarrier.UNKNOWN;
        try {
            subscriberId = ((TelephonyManager) context.getSystemService("phone")).getSubscriberId();
        } catch (Exception e) {
            e.printStackTrace();
            subscriberId = null;
        }
        if (subscriberId == null) {
            QLog.e(TAG, "getAPInfo IMSI is null");
        } else if (subscriberId.startsWith("46000") || subscriberId.startsWith("46002") || subscriberId.startsWith("46007")) {
            mobileCarrier = MobileCarrier.CHINA_MOBILE;
        } else if (subscriberId.startsWith("46001") || subscriberId.startsWith("46006")) {
            mobileCarrier = MobileCarrier.CHINA_UNICOM;
        } else if (subscriberId.startsWith("46003") || subscriberId.startsWith("46005")) {
            mobileCarrier = MobileCarrier.CHINA_TELECOM;
        }
        APInfo aPInfo = new APInfo();
        switch (i) {
            case 1:
            case 2:
            case 4:
            case 7:
            case 11:
                aPInfo.apType = APType.AP_2G.value();
                if (MobileCarrier.CHINA_MOBILE == mobileCarrier) {
                    aPInfo.apName = "AP_CMNET";
                } else if (MobileCarrier.CHINA_UNICOM == mobileCarrier) {
                    aPInfo.apName = "AP_UNINET";
                } else if (MobileCarrier.CHINA_TELECOM == mobileCarrier) {
                    aPInfo.apName = "AP_CTNET";
                }
                return aPInfo;
            case 3:
            case 5:
            case 6:
            case 8:
            case 9:
            case 10:
            case 12:
            case 14:
            case 15:
                aPInfo.apType = APType.AP_3G.value();
                if (MobileCarrier.CHINA_MOBILE == mobileCarrier) {
                    aPInfo.apName = "AP_CM3G";
                } else if (MobileCarrier.CHINA_UNICOM == mobileCarrier) {
                    aPInfo.apName = "AP_3GNET";
                } else if (MobileCarrier.CHINA_TELECOM == mobileCarrier) {
                    aPInfo.apName = "AP_CTNET";
                }
                return aPInfo;
            case 13:
                aPInfo.apType = APType.AP_4G.value();
                if (MobileCarrier.CHINA_MOBILE == mobileCarrier) {
                    aPInfo.apName = "AP_CMLTE";
                } else if (MobileCarrier.CHINA_UNICOM == mobileCarrier) {
                    aPInfo.apName = "AP_UNLTE";
                } else if (MobileCarrier.CHINA_TELECOM == mobileCarrier) {
                    aPInfo.apName = "AP_CTLTE";
                }
                return aPInfo;
            default:
                return aPInfo;
        }
    }
}
