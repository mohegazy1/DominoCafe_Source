package com.example.checkdouble.util;

/* loaded from: classes.dex */
public class CheckDouble {
    public native int moreOpenCheckFunc(String str);

    static {
        System.loadLibrary("checkdouble");
    }
}
