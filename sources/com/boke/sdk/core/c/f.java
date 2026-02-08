package com.boke.sdk.core.c;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.NetworkCapabilities;
import android.net.NetworkInfo;
import android.net.wifi.WifiManager;
import android.os.Build;
import android.telephony.CellIdentityGsm;
import android.telephony.CellIdentityLte;
import android.telephony.CellIdentityNr;
import android.telephony.CellIdentityTdscdma;
import android.telephony.CellIdentityWcdma;
import android.telephony.CellInfo;
import android.telephony.CellInfoCdma;
import android.telephony.CellInfoGsm;
import android.telephony.CellInfoLte;
import android.telephony.CellInfoNr;
import android.telephony.CellInfoTdscdma;
import android.telephony.CellInfoWcdma;
import android.telephony.CellSignalStrengthCdma;
import android.telephony.CellSignalStrengthGsm;
import android.telephony.CellSignalStrengthLte;
import android.telephony.CellSignalStrengthNr;
import android.telephony.CellSignalStrengthTdscdma;
import android.telephony.CellSignalStrengthWcdma;
import android.telephony.TelephonyManager;
import androidx.core.app.ActivityCompat;
import bitter.jnibridge.a$$ExternalSyntheticApiModelOutline0;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* loaded from: classes.dex */
public class f {
    public static Map<String, Object> a(Context context) {
        TelephonyManager telephonyManager;
        List<CellInfo> allCellInfo;
        int dbm;
        String strValueOf;
        String strValueOf2;
        String strValueOf3;
        HashMap map = null;
        if (context == null || (telephonyManager = (TelephonyManager) context.getSystemService("phone")) == null) {
            return null;
        }
        try {
            int i = Build.VERSION.SDK_INT;
            if (g.a(context, "android.permission.ACCESS_COARSE_LOCATION") && (allCellInfo = telephonyManager.getAllCellInfo()) != null && allCellInfo.size() != 0) {
                HashMap map2 = new HashMap();
                try {
                    Iterator<CellInfo> it = allCellInfo.iterator();
                    if (!it.hasNext()) {
                        return map2;
                    }
                    CellInfo next = it.next();
                    if (next instanceof CellInfoGsm) {
                        CellInfoGsm cellInfoGsm = (CellInfoGsm) next;
                        CellIdentityGsm cellIdentity = cellInfoGsm.getCellIdentity();
                        CellSignalStrengthGsm cellSignalStrength = cellInfoGsm.getCellSignalStrength();
                        map2.put("cellId", Integer.valueOf(cellIdentity.getCid()));
                        if (i >= 28) {
                            map2.put("mcc", cellIdentity.getMccString());
                            strValueOf3 = cellIdentity.getMncString();
                        } else {
                            map2.put("mcc", String.valueOf(cellIdentity.getMcc()));
                            strValueOf3 = String.valueOf(cellIdentity.getMnc());
                        }
                        map2.put("mnc", strValueOf3);
                        map2.put("lac", String.valueOf(cellIdentity.getLac()));
                        map2.put("signal", Integer.valueOf(cellSignalStrength.getDbm()));
                        return map2;
                    }
                    if (next instanceof CellInfoCdma) {
                        CellInfoCdma cellInfoCdma = (CellInfoCdma) next;
                        CellSignalStrengthCdma cellSignalStrength2 = cellInfoCdma.getCellSignalStrength();
                        map2.put("cellId", Integer.valueOf(cellInfoCdma.getCellIdentity().getBasestationId()));
                        dbm = cellSignalStrength2.getDbm();
                    } else if (next instanceof CellInfoLte) {
                        CellInfoLte cellInfoLte = (CellInfoLte) next;
                        CellSignalStrengthLte cellSignalStrength3 = cellInfoLte.getCellSignalStrength();
                        CellIdentityLte cellIdentity2 = cellInfoLte.getCellIdentity();
                        map2.put("cellId", Integer.valueOf(cellIdentity2.getCi()));
                        if (i >= 28) {
                            map2.put("mcc", cellIdentity2.getMccString());
                            strValueOf2 = cellIdentity2.getMncString();
                        } else {
                            map2.put("mcc", String.valueOf(cellIdentity2.getMcc()));
                            strValueOf2 = String.valueOf(cellIdentity2.getMnc());
                        }
                        map2.put("mnc", strValueOf2);
                        map2.put("lac", String.valueOf(cellIdentity2.getTac()));
                        dbm = cellSignalStrength3.getDbm();
                    } else {
                        if (!(next instanceof CellInfoWcdma)) {
                            if (i >= 29) {
                                if (a$$ExternalSyntheticApiModelOutline0.m233m((Object) next)) {
                                    CellInfoTdscdma cellInfoTdscdmaM219m = a$$ExternalSyntheticApiModelOutline0.m219m((Object) next);
                                    CellSignalStrengthTdscdma cellSignalStrength4 = cellInfoTdscdmaM219m.getCellSignalStrength();
                                    CellIdentityTdscdma cellIdentity3 = cellInfoTdscdmaM219m.getCellIdentity();
                                    map2.put("cellId", Integer.valueOf(cellIdentity3.getCid()));
                                    map2.put("mcc", String.valueOf(cellIdentity3.getMccString()));
                                    map2.put("mnc", String.valueOf(cellIdentity3.getMncString()));
                                    map2.put("lac", String.valueOf(cellIdentity3.getLac()));
                                    dbm = cellSignalStrength4.getDbm();
                                } else if (a$$ExternalSyntheticApiModelOutline0.m$1(next)) {
                                    CellInfoNr cellInfoNrM218m = a$$ExternalSyntheticApiModelOutline0.m218m((Object) next);
                                    CellSignalStrengthNr cellSignalStrengthNrM221m = a$$ExternalSyntheticApiModelOutline0.m221m((Object) cellInfoNrM218m.getCellSignalStrength());
                                    CellIdentityNr cellIdentityNrM217m = a$$ExternalSyntheticApiModelOutline0.m217m((Object) cellInfoNrM218m.getCellIdentity());
                                    map2.put("cellId", Integer.valueOf(cellIdentityNrM217m.getPci()));
                                    map2.put("mcc", String.valueOf(cellIdentityNrM217m.getMccString()));
                                    map2.put("mnc", String.valueOf(cellIdentityNrM217m.getMncString()));
                                    map2.put("lac", String.valueOf(cellIdentityNrM217m.getTac()));
                                    dbm = cellSignalStrengthNrM221m.getDbm();
                                }
                            }
                            return map2;
                        }
                        CellInfoWcdma cellInfoWcdma = (CellInfoWcdma) next;
                        CellSignalStrengthWcdma cellSignalStrength5 = cellInfoWcdma.getCellSignalStrength();
                        CellIdentityWcdma cellIdentity4 = cellInfoWcdma.getCellIdentity();
                        map2.put("cellId", Integer.valueOf(cellIdentity4.getCid()));
                        if (i >= 28) {
                            map2.put("mcc", String.valueOf(cellIdentity4.getMccString()));
                            strValueOf = String.valueOf(cellIdentity4.getMncString());
                        } else {
                            map2.put("mcc", String.valueOf(cellIdentity4.getMcc()));
                            strValueOf = String.valueOf(cellIdentity4.getMnc());
                        }
                        map2.put("mnc", strValueOf);
                        map2.put("lac", String.valueOf(cellIdentity4.getLac()));
                        dbm = cellSignalStrength5.getDbm();
                    }
                    map2.put("signal", Integer.valueOf(dbm));
                    return map2;
                } catch (Exception e) {
                    e = e;
                    map = map2;
                    d.a(e);
                    return map;
                }
            }
            return null;
        } catch (Exception e2) {
            e = e2;
        }
    }

    public static int b(Context context) {
        ConnectivityManager connectivityManager;
        TelephonyManager telephonyManager;
        if (context == null || (connectivityManager = (ConnectivityManager) context.getSystemService("connectivity")) == null) {
            return 0;
        }
        try {
            if (Build.VERSION.SDK_INT < 29) {
                NetworkInfo activeNetworkInfo = connectivityManager.getActiveNetworkInfo();
                if (activeNetworkInfo != null && activeNetworkInfo.isConnected() && activeNetworkInfo.getType() == 0) {
                    return activeNetworkInfo.getSubtype();
                }
            } else {
                NetworkCapabilities networkCapabilities = connectivityManager.getNetworkCapabilities(connectivityManager.getActiveNetwork());
                if (networkCapabilities != null && networkCapabilities.hasTransport(0) && (telephonyManager = (TelephonyManager) context.getSystemService("phone")) != null && ActivityCompat.checkSelfPermission(context, "android.permission.READ_PHONE_STATE") != 0) {
                    return telephonyManager.getNetworkType();
                }
            }
        } catch (Exception e) {
            d.a("NetUtil getNetworkType error: " + e.getLocalizedMessage());
        }
        return 0;
    }

    public static int c(Context context) {
        WifiManager wifiManager;
        if (context == null || (wifiManager = (WifiManager) context.getApplicationContext().getSystemService("wifi")) == null) {
            return -1;
        }
        try {
            return WifiManager.calculateSignalLevel(wifiManager.getConnectionInfo().getRssi(), 5);
        } catch (Exception e) {
            d.a(e);
            return -1;
        }
    }

    public static boolean d(Context context) {
        ConnectivityManager connectivityManager;
        if (context == null || (connectivityManager = (ConnectivityManager) context.getSystemService("connectivity")) == null) {
            return false;
        }
        try {
        } catch (Exception e) {
            d.a(e);
        }
        if (Build.VERSION.SDK_INT < 23) {
            NetworkInfo activeNetworkInfo = connectivityManager.getActiveNetworkInfo();
            return activeNetworkInfo != null && activeNetworkInfo.isConnected() && activeNetworkInfo.getType() == 0;
        }
        NetworkCapabilities networkCapabilities = connectivityManager.getNetworkCapabilities(connectivityManager.getActiveNetwork());
        if (networkCapabilities != null) {
            return networkCapabilities.hasTransport(0);
        }
        return false;
    }

    public static boolean e(Context context) {
        return f(context) || d(context);
    }

    public static boolean f(Context context) {
        ConnectivityManager connectivityManager;
        if (context == null || (connectivityManager = (ConnectivityManager) context.getSystemService("connectivity")) == null) {
            return false;
        }
        try {
        } catch (Exception e) {
            d.a(e);
        }
        if (Build.VERSION.SDK_INT < 23) {
            NetworkInfo activeNetworkInfo = connectivityManager.getActiveNetworkInfo();
            return activeNetworkInfo != null && activeNetworkInfo.isConnected() && activeNetworkInfo.getType() == 1;
        }
        NetworkCapabilities networkCapabilities = connectivityManager.getNetworkCapabilities(connectivityManager.getActiveNetwork());
        if (networkCapabilities != null) {
            return networkCapabilities.hasTransport(1);
        }
        return false;
    }
}
