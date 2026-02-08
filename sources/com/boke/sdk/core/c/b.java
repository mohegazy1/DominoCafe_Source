package com.boke.sdk.core.c;

import android.app.Activity;
import android.app.ActivityManager;
import android.content.Context;
import android.content.pm.PackageManager;
import android.graphics.Point;
import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;
import android.hardware.SensorManager;
import android.location.Criteria;
import android.location.Location;
import android.location.LocationManager;
import android.net.wifi.WifiInfo;
import android.net.wifi.WifiManager;
import android.os.BatteryManager;
import android.os.Build;
import android.os.Environment;
import android.os.Looper;
import android.os.StatFs;
import android.provider.Settings;
import android.telephony.TelephonyManager;
import android.text.TextUtils;
import android.view.WindowInsets;
import android.view.WindowManager;
import android.webkit.WebSettings;
import com.google.firebase.analytics.FirebaseAnalytics;
import java.io.BufferedReader;
import java.io.FileReader;
import java.net.NetworkInterface;
import java.net.SocketException;
import java.util.Calendar;
import java.util.Enumeration;
import java.util.Iterator;
import java.util.Locale;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;

/* loaded from: classes.dex */
public class b {

    /* renamed from: a, reason: collision with root package name */
    private static StringBuilder f37a = new StringBuilder();
    private static SensorEventListener b;

    static class a implements SensorEventListener {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ CountDownLatch f38a;

        a(CountDownLatch countDownLatch) {
            this.f38a = countDownLatch;
        }

        @Override // android.hardware.SensorEventListener
        public void onAccuracyChanged(Sensor sensor, int i) {
        }

        @Override // android.hardware.SensorEventListener
        public void onSensorChanged(SensorEvent sensorEvent) {
            if (b.f37a.length() > 0) {
                b.f37a.delete(0, b.f37a.length());
            }
            for (int i = 0; i < sensorEvent.values.length; i++) {
                b.f37a.append(sensorEvent.values[i]);
                if (i < sensorEvent.values.length - 1) {
                    b.f37a.append(",");
                }
            }
            this.f38a.countDown();
        }
    }

    public static int a(boolean z) {
        return z ? 1 : 0;
    }

    public static SensorManager a(Context context, SensorEventListener sensorEventListener, int i) {
        SensorManager sensorManager;
        if (context == null || sensorEventListener == null || (sensorManager = (SensorManager) context.getSystemService("sensor")) == null) {
            return null;
        }
        try {
            sensorManager.registerListener(sensorEventListener, sensorManager.getDefaultSensor(1), i);
        } catch (Exception e) {
            d.a(e);
        }
        return sensorManager;
    }

    public static String a(Context context) {
        String string;
        if (context == null) {
            return "";
        }
        try {
            string = Settings.Secure.getString(context.getContentResolver(), "android_id");
        } catch (Exception e) {
            d.a(e);
            string = "";
        }
        return string == null ? "" : string;
    }

    private static String a(String str) throws Throwable {
        FileReader fileReader;
        Throwable th;
        BufferedReader bufferedReader;
        String line = null;
        try {
            fileReader = new FileReader(str);
        } catch (Exception e) {
            d.a(e);
        }
        try {
            bufferedReader = new BufferedReader(fileReader, 1024);
            try {
                line = bufferedReader.readLine();
                try {
                    fileReader.close();
                    bufferedReader.close();
                } catch (Exception e2) {
                    d.a(e2);
                }
                return line;
            } catch (Throwable th2) {
                th = th2;
                try {
                    fileReader.close();
                    if (bufferedReader != null) {
                        bufferedReader.close();
                    }
                } catch (Exception e3) {
                    d.a(e3);
                }
                throw th;
            }
        } catch (Throwable th3) {
            th = th3;
            bufferedReader = null;
        }
    }

    private static boolean a(Context context, String str) {
        LocationManager locationManager;
        if (context == null || (locationManager = (LocationManager) context.getSystemService(FirebaseAnalytics.Param.LOCATION)) == null) {
            return false;
        }
        try {
            return locationManager.isProviderEnabled(str);
        } catch (Exception e) {
            d.a(String.format("DeviceUtil geLocationByGpsType failed. gpsType = %s, errorMsg = %s", str, e.getLocalizedMessage()));
            return false;
        }
    }

    public static String b() {
        String str = Build.BOARD;
        return str == null ? "" : str;
    }

    public static String b(Context context) {
        String str;
        if (context == null) {
            return "";
        }
        try {
            str = context.getPackageManager().getPackageInfo(context.getPackageName(), 0).packageName;
        } catch (PackageManager.NameNotFoundException e) {
            d.a("DeviceUtil getAppPackageName error: " + e.getLocalizedMessage());
            str = "";
        }
        return str == null ? "" : str;
    }

    public static int c(Context context) {
        if (context == null) {
            return 0;
        }
        try {
            return context.getPackageManager().getPackageInfo(context.getPackageName(), 0).versionCode;
        } catch (PackageManager.NameNotFoundException e) {
            d.a("DeviceUtil getAppVersionCode error: " + e.getLocalizedMessage());
            return 0;
        }
    }

    public static String c() {
        String str = Build.BRAND;
        return str == null ? "" : str;
    }

    public static String d() {
        String str = Build.DEVICE;
        return str == null ? "" : str;
    }

    public static String d(Context context) {
        String str;
        if (context == null) {
            return "";
        }
        try {
            str = context.getPackageManager().getPackageInfo(context.getPackageName(), 0).versionName;
        } catch (PackageManager.NameNotFoundException e) {
            d.a("DeviceUtil getAppVersionName error: " + e.getLocalizedMessage());
            str = "";
        }
        return str == null ? "" : str;
    }

    public static int e(Context context) {
        BatteryManager batteryManager;
        if (context == null || (batteryManager = (BatteryManager) context.getSystemService("batterymanager")) == null) {
            return -1;
        }
        return batteryManager.getIntProperty(4);
    }

    public static String e() {
        String str = Build.DISPLAY;
        return str == null ? "" : str;
    }

    public static String f() {
        String str = Build.FINGERPRINT;
        return str == null ? "" : str;
    }

    public static String f(Context context) {
        TelephonyManager telephonyManager;
        if (context == null || (telephonyManager = (TelephonyManager) context.getSystemService("phone")) == null) {
            return "";
        }
        String simOperator = telephonyManager.getSimOperator();
        return TextUtils.isEmpty(simOperator) ? "" : simOperator;
    }

    public static String g() {
        String str = Build.HARDWARE;
        return str == null ? "" : str;
    }

    public static String[] g(Context context) {
        TelephonyManager telephonyManager;
        int i;
        String[] strArr = {"", ""};
        if (context == null || (telephonyManager = (TelephonyManager) context.getSystemService("phone")) == null) {
            return strArr;
        }
        try {
            i = Build.VERSION.SDK_INT;
        } catch (Exception e) {
            d.a(e);
        }
        if (i < 29 && !g.a(context, "android.permission.READ_PHONE_STATE")) {
            return strArr;
        }
        if (i < 23) {
            strArr[0] = telephonyManager.getDeviceId();
        } else if (i <= 26) {
            strArr[0] = telephonyManager.getDeviceId(0);
            strArr[1] = telephonyManager.getDeviceId(1);
        } else if (i < 29) {
            strArr[0] = telephonyManager.getDeviceId(0);
            strArr[1] = telephonyManager.getDeviceId(1);
            if (TextUtils.isEmpty(strArr[0]) && TextUtils.isEmpty(strArr[1])) {
                strArr[0] = telephonyManager.getImei(0);
                strArr[1] = telephonyManager.getImei(1);
            }
        }
        if (strArr[0] == null) {
            strArr[0] = "";
        }
        if (strArr[1] == null) {
            strArr[1] = "";
        }
        return strArr;
    }

    public static String h(Context context) {
        TelephonyManager telephonyManager;
        String subscriberId;
        if (context == null || (telephonyManager = (TelephonyManager) context.getSystemService("phone")) == null) {
            return "";
        }
        try {
        } catch (Exception e) {
            d.a(e);
        }
        if (Build.VERSION.SDK_INT >= 29) {
            subscriberId = "";
        } else {
            if (!g.a(context, "android.permission.READ_PHONE_STATE")) {
                return "";
            }
            subscriberId = telephonyManager.getSubscriberId();
        }
        return subscriberId == null ? "" : subscriberId;
    }

    public static long[] h() {
        long[] jArr = new long[2];
        try {
            StatFs statFs = new StatFs(Environment.getDataDirectory().getPath());
            long blockCountLong = statFs.getBlockCountLong();
            long availableBlocksLong = statFs.getAvailableBlocksLong();
            long blockSizeLong = statFs.getBlockSizeLong();
            jArr[0] = availableBlocksLong * blockSizeLong;
            jArr[1] = blockCountLong * blockSizeLong;
        } catch (Exception e) {
            d.a(e);
        }
        return jArr;
    }

    private static String i() throws SocketException {
        try {
            Enumeration<NetworkInterface> networkInterfaces = NetworkInterface.getNetworkInterfaces();
            while (networkInterfaces.hasMoreElements()) {
                NetworkInterface networkInterfaceNextElement = networkInterfaces.nextElement();
                if (networkInterfaceNextElement.getName().equalsIgnoreCase("wlan0") || networkInterfaceNextElement.getName().equalsIgnoreCase("eth0")) {
                    byte[] hardwareAddress = networkInterfaceNextElement.getHardwareAddress();
                    if (hardwareAddress != null && hardwareAddress.length != 0) {
                        StringBuilder sb = new StringBuilder();
                        for (byte b2 : hardwareAddress) {
                            sb.append(String.format("%02X:", Byte.valueOf(b2)));
                        }
                        if (sb.length() > 0) {
                            sb.deleteCharAt(sb.length() - 1);
                        }
                        return sb.toString();
                    }
                    return "";
                }
            }
        } catch (Exception e) {
            d.a(e);
        }
        return "";
    }

    public static String i(Context context) {
        if (context == null) {
            return "";
        }
        try {
            return Locale.getDefault().toString();
        } catch (Exception e) {
            d.a(e);
            return "";
        }
    }

    public static Location j(Context context) {
        LocationManager locationManager;
        if (context == null) {
            return null;
        }
        try {
            if ((Build.VERSION.SDK_INT >= 23 && (!g.a(context, "android.permission.ACCESS_FINE_LOCATION") || !g.a(context, "android.permission.ACCESS_COARSE_LOCATION"))) || (locationManager = (LocationManager) context.getSystemService(FirebaseAnalytics.Param.LOCATION)) == null) {
                return null;
            }
            Iterator<String> it = locationManager.getProviders(true).iterator();
            Location location = null;
            while (it.hasNext()) {
                Location lastKnownLocation = locationManager.getLastKnownLocation(it.next());
                if (lastKnownLocation != null && (location == null || lastKnownLocation.getAccuracy() < location.getAccuracy())) {
                    location = lastKnownLocation;
                }
            }
            if (location != null) {
                return location;
            }
            Criteria criteria = new Criteria();
            criteria.setAccuracy(2);
            criteria.setAltitudeRequired(false);
            criteria.setBearingRequired(false);
            criteria.setCostAllowed(true);
            criteria.setPowerRequirement(1);
            String bestProvider = locationManager.getBestProvider(criteria, true);
            return !TextUtils.isEmpty(bestProvider) ? locationManager.getLastKnownLocation(bestProvider) : location;
        } catch (Exception e) {
            d.a(e);
            return null;
        }
    }

    private static String j() throws Throwable {
        String strA = "";
        try {
            String[] strArr = {"/sys/class/net/wlan0/address", "/sys/class/net/eth0/address", "/sys/devices/virtual/net/wlan0/address"};
            for (int i = 0; i < 3; i++) {
                strA = a(strArr[i]);
                if (!TextUtils.isEmpty(strA)) {
                    return strA;
                }
            }
        } catch (Exception e) {
            d.a(e);
        }
        return strA;
    }

    public static String k() {
        String str = Build.MANUFACTURER;
        return str == null ? "" : str;
    }

    public static boolean k(Context context) {
        return a(context, "gps");
    }

    public static String l() {
        String str = Build.MODEL;
        return str == null ? "" : str;
    }

    public static boolean l(Context context) {
        return a(context, "network");
    }

    public static String m() {
        String str = Build.VERSION.RELEASE;
        return str == null ? "" : str;
    }

    public static String m(Context context) throws Throwable {
        String strI;
        if (context == null) {
            return "";
        }
        try {
            int i = Build.VERSION.SDK_INT;
            if (i < 23) {
                strI = n(context);
            } else if (i < 24) {
                strI = j();
            } else {
                if (i >= 29) {
                    return "";
                }
                strI = i();
            }
            return strI;
        } catch (Exception e) {
            d.a(e);
            return "";
        }
    }

    public static String n() {
        String str = Build.PRODUCT;
        return str == null ? "" : str;
    }

    private static String n(Context context) {
        WifiManager wifiManager;
        WifiInfo connectionInfo;
        if (context == null || (wifiManager = (WifiManager) context.getApplicationContext().getSystemService("wifi")) == null) {
            return "";
        }
        try {
            connectionInfo = wifiManager.getConnectionInfo();
        } catch (Exception e) {
            d.a(e);
        }
        String macAddress = (connectionInfo == null || Build.VERSION.SDK_INT >= 31) ? "" : connectionInfo.getMacAddress();
        return macAddress == null ? "" : macAddress;
    }

    public static String o() {
        String[] strArr;
        StringBuilder sb = new StringBuilder();
        try {
            strArr = Build.SUPPORTED_ABIS;
        } catch (Exception e) {
            d.a(e);
        }
        if (strArr != null && strArr.length != 0) {
            for (int i = 0; i < strArr.length; i++) {
                sb.append(strArr[i]);
                if (i < strArr.length - 1) {
                    sb.append(",");
                }
            }
            return sb.toString();
        }
        return sb.toString();
    }

    public static long[] o(Context context) {
        ActivityManager activityManager;
        long[] jArr = new long[2];
        if (context == null || (activityManager = (ActivityManager) context.getSystemService("activity")) == null) {
            return jArr;
        }
        try {
            ActivityManager.MemoryInfo memoryInfo = new ActivityManager.MemoryInfo();
            activityManager.getMemoryInfo(memoryInfo);
            jArr[0] = memoryInfo.availMem;
            jArr[1] = memoryInfo.totalMem;
        } catch (Exception e) {
            d.a(e);
        }
        return jArr;
    }

    public static int p() {
        try {
            Calendar calendar = Calendar.getInstance(Locale.getDefault());
            return (calendar.get(15) + calendar.get(16)) / 1000;
        } catch (Exception e) {
            d.a(e);
            return 0;
        }
    }

    public static int p(Context context) {
        if (context == null) {
            return 0;
        }
        try {
            return context.getResources().getConfiguration().orientation;
        } catch (Exception e) {
            d.a(e);
            return 0;
        }
    }

    public static Point q(Context context) {
        WindowManager windowManager;
        Point point = new Point();
        if (context == null || (windowManager = (WindowManager) context.getSystemService("window")) == null) {
            return point;
        }
        try {
            windowManager.getDefaultDisplay().getRealSize(point);
        } catch (Exception e) {
            d.a(e);
        }
        return point;
    }

    public static String r(Context context) throws InterruptedException {
        SensorManager sensorManager;
        if (Looper.myLooper() == Looper.getMainLooper()) {
            throw new IllegalStateException("getSensorInfoOnce() 不能在主线程调用");
        }
        if (context == null || (sensorManager = (SensorManager) context.getSystemService("sensor")) == null) {
            return "";
        }
        try {
            CountDownLatch countDownLatch = new CountDownLatch(1);
            Sensor defaultSensor = sensorManager.getDefaultSensor(1);
            if (b == null) {
                b = new a(countDownLatch);
            }
            sensorManager.registerListener(b, defaultSensor, 3);
            countDownLatch.await(300L, TimeUnit.MILLISECONDS);
            sensorManager.unregisterListener(b);
        } catch (Exception e) {
            d.a(e);
        }
        return f37a.toString();
    }

    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:16:0x0023 -> B:17:0x0024). Please report as a decompilation issue!!! */
    public static String s(Context context) {
        int i;
        if (context == null) {
            return "";
        }
        try {
            i = Build.VERSION.SDK_INT;
        } catch (Exception e) {
            d.a(e);
        }
        String serial = i < 26 ? Build.SERIAL : (i >= 29 || !g.a(context, "android.permission.READ_PHONE_STATE")) ? "" : Build.getSerial();
        return serial == null ? "" : serial;
    }

    public static String t(Context context) {
        String defaultUserAgent = WebSettings.getDefaultUserAgent(context);
        return defaultUserAgent == null ? "" : defaultUserAgent;
    }

    public static boolean u(Context context) {
        WindowInsets rootWindowInsets;
        try {
            if (Build.VERSION.SDK_INT >= 28 && (context instanceof Activity) && (rootWindowInsets = ((Activity) context).getWindow().getDecorView().getRootWindowInsets()) != null && rootWindowInsets.getDisplayCutout() != null) {
                return rootWindowInsets.getDisplayCutout().getSafeInsetTop() > 0;
            }
            return false;
        } catch (Exception e) {
            d.a(e);
        }
        return false;
    }
}
