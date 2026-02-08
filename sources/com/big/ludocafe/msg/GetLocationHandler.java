package com.big.ludocafe.msg;

import android.util.Log;
import com.big.ludocafe.enums.MsgType;
import com.big.ludocafe.utils.LocationUtil;

/* loaded from: classes.dex */
public class GetLocationHandler implements IMsgHandler {
    @Override // com.big.ludocafe.interfaces.IPoolItem
    public void reset() {
    }

    @Override // com.big.ludocafe.msg.IMsgHandler
    public void handleMsg(MsgType msgType, String str) {
        Log.i("Unity", "GetLocationHandler");
        LocationUtil.requestPermission();
    }
}
