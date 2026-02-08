package com.big.ludocafe.utils;

import androidx.core.app.ActivityCompat;
import androidx.core.content.ContextCompat;
import com.big.ludocafe.MainActivity;
import com.big.ludocafe.enums.PermissionRequestCodeType;
import com.tbruyelle.rxpermissions.RxPermissions;

/* loaded from: classes.dex */
public class PermissionUtil {
    public static boolean CheckPersission(String str) {
        if (RxPermissions.getInstance(MainActivity.getInstance()).isRevoked(str)) {
            return false;
        }
        if (RxPermissions.getInstance(MainActivity.getInstance()).isGranted(str)) {
            return true;
        }
        RxPermissions.getInstance(MainActivity.getInstance()).request(str);
        return false;
    }

    public static boolean getPermissions(String[] strArr, PermissionRequestCodeType permissionRequestCodeType) {
        boolean zHasPermissions = hasPermissions(strArr);
        if (!zHasPermissions) {
            ActivityCompat.requestPermissions(MainActivity.getInstance(), strArr, permissionRequestCodeType.getValue());
        }
        return zHasPermissions;
    }

    public static boolean hasPermissions(String[] strArr) {
        for (String str : strArr) {
            if (ContextCompat.checkSelfPermission(MainActivity.getInstance(), str) != 0) {
                return false;
            }
        }
        return true;
    }

    public static boolean[] hasPermission(String[] strArr) {
        boolean[] zArr = new boolean[strArr.length];
        for (int i = 0; i < strArr.length; i++) {
            zArr[i] = ContextCompat.checkSelfPermission(MainActivity.getInstance(), strArr[i]) == 0;
        }
        return zArr;
    }
}
