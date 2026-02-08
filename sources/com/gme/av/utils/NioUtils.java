package com.gme.av.utils;

import java.lang.reflect.InvocationTargetException;
import java.nio.ByteBuffer;

/* loaded from: classes.dex */
public final class NioUtils {
    public static final String TAG = "NioUtils";

    public static boolean destroyDirectByteBuffer(ByteBuffer byteBuffer) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        QLog.d(TAG, "destroyDirectByteBuffer start");
        if (!byteBuffer.isDirect()) {
            return false;
        }
        try {
            byteBuffer.getClass().getMethod("free", null).invoke(byteBuffer, null);
            QLog.d(TAG, "destroyDirectByteBuffer end");
            return true;
        } catch (Exception e) {
            QLog.e(TAG, "destroyDirectByteBuffer", e);
            return false;
        }
    }

    public static ByteBuffer createDirectByteBuffer(int i) {
        QLog.d(TAG, "createDirectByteBuffer len = " + i);
        return ByteBuffer.allocateDirect(i);
    }
}
