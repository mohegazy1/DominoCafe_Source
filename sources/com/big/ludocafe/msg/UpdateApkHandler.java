package com.big.ludocafe.msg;

import android.util.Log;
import com.big.ludocafe.enums.MsgType;
import com.big.ludocafe.utils.ApkUpdateUtil;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes.dex */
public class UpdateApkHandler implements IMsgHandler {
    @Override // com.big.ludocafe.interfaces.IPoolItem
    public void reset() {
    }

    @Override // com.big.ludocafe.msg.IMsgHandler
    public void handleMsg(MsgType msgType, String str) throws JSONException {
        String string;
        try {
            string = new JSONObject(str).getString("url");
        } catch (JSONException unused) {
            string = null;
        }
        if (string != null) {
            ApkUpdateUtil.updateApk(string);
        } else {
            Log.e("Error", "no download url");
        }
    }
}
