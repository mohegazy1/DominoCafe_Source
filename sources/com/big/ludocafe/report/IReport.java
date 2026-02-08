package com.big.ludocafe.report;

import com.big.ludocafe.MainActivity;
import com.big.ludocafe.enums.PackageType;
import java.util.Map;

/* loaded from: classes.dex */
public interface IReport {
    void init(MainActivity mainActivity, PackageType packageType);

    void onEventCharge(String str, float f, String str2);

    void reportEvent(String str, Map<String, Object> map);
}
