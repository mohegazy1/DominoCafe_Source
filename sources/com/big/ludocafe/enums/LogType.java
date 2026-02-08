package com.big.ludocafe.enums;

/* loaded from: classes.dex */
public enum LogType {
    TAG("<Unity Android>");

    private String typeValue;

    public String getTypeValue() {
        return this.typeValue;
    }

    LogType(String str) {
        this.typeValue = str;
    }
}
