package com.gme.av.wrapper;

import android.content.Context;
import com.gme.av.utils.QLog;

/* loaded from: classes.dex */
public class GMEJavaInstance {
    private static OpensdkGameWrapper gameWrapper;
    private static Context mActivity;

    public static void InitJavaEnv(Context context) {
        mActivity = context;
    }

    public static Context getmActivity() {
        return mActivity;
    }

    public static int NativeInit() {
        if (mActivity == null) {
            return -1;
        }
        OpensdkGameWrapper opensdkGameWrapper = new OpensdkGameWrapper(mActivity);
        gameWrapper = opensdkGameWrapper;
        int iInitOpensdk = opensdkGameWrapper.initOpensdk();
        QLog.e("GMEJavaInstance", "initOpensdk");
        return iInitOpensdk;
    }
}
