package com.big.ludocafe.thread.runnable;

import android.util.Log;
import com.big.ludocafe.enums.MsgType;
import com.big.ludocafe.msg.IMsgHandler;
import com.big.ludocafe.msg.MsgHandlerPool;
import com.big.ludocafe.utils.ExceptionHandler;

/* loaded from: classes.dex */
public class UnityMsgReceiveRunnable implements Runnable {
    private String data;
    private String key;

    public UnityMsgReceiveRunnable(String str, String str2) {
        this.key = str;
        this.data = str2;
    }

    @Override // java.lang.Runnable
    public void run() {
        for (MsgType msgType : getsMsgTypes()) {
            if (msgType.getMsgType().equals(this.key)) {
                IMsgHandler handler = msgType.getHandler();
                Log.e(ExceptionHandler.TAG, "receive from msgType" + msgType + " | data = " + this.data);
                handler.handleMsg(msgType, this.data);
                MsgHandlerPool.returnPool(msgType, handler);
            }
        }
    }

    private static MsgType[] getsMsgTypes() {
        return MsgType.values();
    }
}
