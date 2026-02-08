package com.big.ludocafe.enums;

import android.os.Build;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes.dex */
public enum PermissionType {
    NONE(0),
    MIC(1),
    READ_EXTERNAL_STORAGE(2),
    CAMERA(3);

    private static Map<Integer, PermissionType> ALL_MAP;
    private int code;

    static {
        ALL_MAP = new HashMap();
        ALL_MAP = new HashMap();
        for (PermissionType permissionType : values()) {
            ALL_MAP.put(Integer.valueOf(permissionType.getCode()), permissionType);
        }
    }

    public static String getAndroidPermission(int i) {
        if (!ALL_MAP.containsKey(Integer.valueOf(i))) {
            return "";
        }
        return getAndroidPermission(ALL_MAP.get(Integer.valueOf(i)));
    }

    /* renamed from: com.big.ludocafe.enums.PermissionType$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$com$big$ludocafe$enums$PermissionType;

        static {
            int[] iArr = new int[PermissionType.values().length];
            $SwitchMap$com$big$ludocafe$enums$PermissionType = iArr;
            try {
                iArr[PermissionType.MIC.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$big$ludocafe$enums$PermissionType[PermissionType.READ_EXTERNAL_STORAGE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$com$big$ludocafe$enums$PermissionType[PermissionType.CAMERA.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    public static String getAndroidPermission(PermissionType permissionType) {
        int i = AnonymousClass1.$SwitchMap$com$big$ludocafe$enums$PermissionType[permissionType.ordinal()];
        if (i == 1) {
            return "android.permission.RECORD_AUDIO";
        }
        if (i != 2) {
            if (i == 3) {
                return "android.permission.CAMERA";
            }
            return "";
        }
        if (Build.VERSION.SDK_INT >= 33) {
            return "android.permission.READ_MEDIA_AUDIO";
        }
        return "android.permission.READ_EXTERNAL_STORAGE";
    }

    public static PermissionType getPermissionType(String str) {
        str.hashCode();
        switch (str) {
            case "android.permission.READ_EXTERNAL_STORAGE":
            case "android.permission.READ_MEDIA_AUDIO":
                return READ_EXTERNAL_STORAGE;
            case "android.permission.CAMERA":
                return CAMERA;
            case "android.permission.RECORD_AUDIO":
                return MIC;
            default:
                return NONE;
        }
    }

    PermissionType(int i) {
        this.code = i;
    }

    public int getCode() {
        return this.code;
    }

    public void setCode(int i) {
        this.code = i;
    }
}
