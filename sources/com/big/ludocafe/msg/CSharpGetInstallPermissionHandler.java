package com.big.ludocafe.msg;

import android.util.Log;
import com.big.ludocafe.JavaBridge;
import com.big.ludocafe.enums.MsgType;
import com.big.ludocafe.utils.ApkUpdateUtil;
import org.json.JSONException;

/* loaded from: classes.dex */
public class CSharpGetInstallPermissionHandler implements IMsgHandler {
    public static final int WRITE_EXTERNAL_CODE = 7777;

    @Override // com.big.ludocafe.interfaces.IPoolItem
    public void reset() {
    }

    @Override // com.big.ludocafe.msg.IMsgHandler
    public void handleMsg(MsgType msgType, String str) throws JSONException {
        Log.e("Unity", "CSharpGetInstallPermissionHandler->" + msgType + "->params->" + str);
        checkPermission();
    }

    private void checkPermission() throws JSONException {
        if (ApkUpdateUtil.checkInstallPermission()) {
            JavaBridge.sendMsgToEngine("csharpInstallPermission", "1");
        }
    }

    public static void onRequestPermissionsResult(int i, String[] strArr, int[] iArr) {
        if (i != 7777) {
            return;
        }
        if (iArr.length > 0 && iArr[0] == 0) {
            if (ApkUpdateUtil.checkInstallPermission()) {
                JavaBridge.sendMsgToEngine("csharpInstallPermission", "1");
                return;
            }
            return;
        }
        JavaBridge.sendMsgToEngine("csharpInstallPermission", "0");
    }
}
