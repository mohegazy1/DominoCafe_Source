package com.big.ludocafe.utils;

import android.app.Activity;
import android.content.Intent;
import android.location.Criteria;
import android.location.Location;
import android.location.LocationListener;
import android.location.LocationManager;
import android.os.Bundle;
import android.util.Log;
import androidx.core.app.ActivityCompat;
import androidx.core.content.ContextCompat;
import com.big.ludocafe.JavaBridge;
import com.big.ludocafe.MainActivity;
import com.big.ludocafe.enums.LogType;
import com.big.ludocafe.enums.MsgType;
import com.google.android.gms.location.DeviceOrientationRequest;
import com.google.android.gms.location.FusedLocationProviderClient;
import com.google.android.gms.location.LocationServices;
import com.google.android.gms.tasks.CancellationTokenSource;
import com.google.android.gms.tasks.OnSuccessListener;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.unity3d.player.UnityPlayer;
import java.util.Timer;
import java.util.TimerTask;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes.dex */
public class LocationUtil {
    public static final int LOCATION = 30000;
    private static FusedLocationProviderClient fusedLocationClient;
    private static LocationListener listener;
    private static LocationManager locationManager;
    private static String TAG = LogType.TAG.getTypeValue();
    private static long reqTime = 0;

    public static void onRequestPermissionsResult(int i, String[] strArr, int[] iArr) {
        if (i != 30000) {
            return;
        }
        Log.i("Unity", "onRequestPermissionsResult");
        if (iArr.length > 0 && iArr[0] == 0) {
            startGetLocation();
        } else {
            callUnity(null, "reject permission", -2);
        }
    }

    public static void requestPermission() {
        if (reqTime != 0) {
            return;
        }
        reqTime = System.currentTimeMillis();
        Log.i("Unity", "requestPermission");
        if (ContextCompat.checkSelfPermission(MainActivity.getInstance(), "android.permission.ACCESS_FINE_LOCATION") != 0 && ContextCompat.checkSelfPermission(MainActivity.getInstance(), "android.permission.ACCESS_COARSE_LOCATION") != 0) {
            ActivityCompat.requestPermissions(MainActivity.getInstance(), new String[]{"android.permission.ACCESS_FINE_LOCATION", "android.permission.ACCESS_COARSE_LOCATION"}, LOCATION);
        } else {
            startGetLocation();
        }
    }

    private static void startGetLocation() {
        LocationManager locationManager2;
        reqTime = System.currentTimeMillis();
        Log.i("Unity", "startGetLocation");
        try {
            locationManager2 = (LocationManager) MainActivity.getInstance().getSystemService(FirebaseAnalytics.Param.LOCATION);
            locationManager = locationManager2;
        } catch (Exception e) {
            e.printStackTrace();
        }
        if (!locationManager2.isProviderEnabled("gps") && !locationManager.isProviderEnabled("network")) {
            Intent intent = new Intent("android.settings.LOCATION_SOURCE_SETTINGS");
            intent.setFlags(268435456);
            MainActivity.getInstance().startActivity(intent);
            callUnity(null, "provider error", -1);
            return;
        }
        FusedLocationProviderClient fusedLocationProviderClient = LocationServices.getFusedLocationProviderClient((Activity) MainActivity.getInstance());
        fusedLocationClient = fusedLocationProviderClient;
        fusedLocationProviderClient.getLastLocation().addOnSuccessListener(MainActivity.getInstance(), new OnSuccessListener<Location>() { // from class: com.big.ludocafe.utils.LocationUtil.1
            @Override // com.google.android.gms.tasks.OnSuccessListener
            public void onSuccess(Location location) throws JSONException {
                Log.i("Unity", "fusedLocationClient");
                if (location != null) {
                    Log.i("Unity", "fusedLocationClient " + location.toString());
                    LocationUtil.callUnity(location, "", 0);
                }
            }
        });
        fusedLocationClient.getCurrentLocation(104, new CancellationTokenSource().getToken()).addOnSuccessListener(MainActivity.getInstance(), new OnSuccessListener<Location>() { // from class: com.big.ludocafe.utils.LocationUtil.2
            @Override // com.google.android.gms.tasks.OnSuccessListener
            public void onSuccess(Location location) throws JSONException {
                Log.i("Unity", "fusedLocationClient");
                if (location != null) {
                    Log.i("Unity", "fusedLocationClient getCurrentLocation" + location.toString());
                    LocationUtil.callUnity(location, "", 0);
                }
            }
        });
        if (listener == null) {
            listener = new LocationListener() { // from class: com.big.ludocafe.utils.LocationUtil.3
                @Override // android.location.LocationListener
                public void onLocationChanged(Location location) throws JSONException {
                    String str = LocationUtil.TAG;
                    StringBuilder sb = new StringBuilder("onLocationChanged ");
                    sb.append(location == null ? "null" : location.toString());
                    Log.v(str, sb.toString());
                    LocationUtil.onGetLocation(location);
                }

                @Override // android.location.LocationListener
                public void onStatusChanged(String str, int i, Bundle bundle) {
                    Log.v(LocationUtil.TAG, "Status changed: " + str);
                }

                @Override // android.location.LocationListener
                public void onProviderEnabled(String str) {
                    Log.e(LocationUtil.TAG, "PROVIDER DISABLED: " + str);
                }

                @Override // android.location.LocationListener
                public void onProviderDisabled(String str) {
                    Log.e(LocationUtil.TAG, "PROVIDER DISABLED: " + str);
                }
            };
        }
        Criteria criteria = new Criteria();
        criteria.setAccuracy(2);
        criteria.setPowerRequirement(1);
        locationManager.requestLocationUpdates("network", 0L, 0.0f, listener);
        locationManager.requestLocationUpdates("gps", 0L, 0.0f, listener);
        new Timer().schedule(new TimerTask() { // from class: com.big.ludocafe.utils.LocationUtil.4
            @Override // java.util.TimerTask, java.lang.Runnable
            public void run() throws JSONException {
                if (LocationUtil.reqTime == 0) {
                    return;
                }
                LocationUtil.callUnity(null, "time out", -1);
            }
        }, DeviceOrientationRequest.OUTPUT_PERIOD_MEDIUM);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void onGetLocation(Location location) throws JSONException {
        if (location != null) {
            callUnity(location, "onGetLocation json", 0);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void callUnity(Location location, String str, int i) throws JSONException {
        if (reqTime == 0) {
            return;
        }
        try {
            locationManager.removeUpdates(listener);
        } catch (Exception unused) {
        }
        reqTime = 0L;
        JSONObject jSONObject = new JSONObject();
        JSONObject jSONObject2 = new JSONObject();
        try {
            jSONObject.put("returnFunStr", JavaBridge.getReturnMsgType(MsgType.GET_LOCATION));
            if (location != null) {
                i = 0;
            }
            jSONObject2.put("ret", i);
            if (location != null) {
                jSONObject2.put("longitude", location.getLongitude());
                jSONObject2.put("latitude", location.getLatitude());
                jSONObject2.put("altitude", location.getAltitude());
            } else {
                jSONObject2.put("error", str);
            }
            jSONObject.put("data", jSONObject2);
            Log.e(TAG, "Location " + jSONObject.toString());
            UnityPlayer.UnitySendMessage(JavaBridge.receiveObjStr, JavaBridge.receiveCsharpStr, jSONObject.toString());
        } catch (Exception unused2) {
            JavaBridge.backError(MsgType.GET_LOCATION, str);
        }
    }
}
