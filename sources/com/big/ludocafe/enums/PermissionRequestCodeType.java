package com.big.ludocafe.enums;

import com.big.ludocafe.msg.CSharpGetInstallPermissionHandler;
import com.big.ludocafe.msg.OpenSettingHandler;
import com.big.ludocafe.utils.LocationUtil;
import com.big.ludocafe.utils.PhotoChooser;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes.dex */
public enum PermissionRequestCodeType {
    READ_CONTACTS_REQUEST_CODE(1),
    PERMISSION(2),
    NOTICE_PERMISSION(OpenSettingHandler.NOTICE_PERMISSION),
    CHOOSE_PHOTO(PhotoChooser.CHOOSE_PHOTO),
    WRITE_EXTERNAL_CODE(CSharpGetInstallPermissionHandler.WRITE_EXTERNAL_CODE),
    WRITE_CALENDAR_CODE(8888),
    LOCATION(LocationUtil.LOCATION);

    private static Map<Integer, PermissionRequestCodeType> allValueMap = new HashMap();
    private int value;

    static {
        for (PermissionRequestCodeType permissionRequestCodeType : values()) {
            allValueMap.put(Integer.valueOf(permissionRequestCodeType.getValue()), permissionRequestCodeType);
        }
    }

    public static PermissionRequestCodeType getTypeByValue(int i) {
        return allValueMap.get(Integer.valueOf(i));
    }

    PermissionRequestCodeType(int i) {
        this.value = i;
    }

    public int getValue() {
        return this.value;
    }

    public void setValue(int i) {
        this.value = i;
    }
}
