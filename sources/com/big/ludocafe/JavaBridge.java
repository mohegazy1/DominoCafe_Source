package com.big.ludocafe;

import android.util.Log;
import androidx.core.app.NotificationCompat;
import com.big.ludocafe.enums.MsgType;
import com.big.ludocafe.msg.IMsgHandler;
import com.big.ludocafe.msg.MsgHandlerPool;
import com.big.ludocafe.utils.ExceptionHandler;
import com.unity3d.player.UnityPlayer;
import java.io.UnsupportedEncodingException;
import java.net.URLDecoder;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes.dex */
public class JavaBridge {
    public static String receiveCsharpStr = "ReceiveJava";
    public static String receiveObjStr = "Global";
    public static Map<String, String> returnMsgDic = new HashMap();
    private static MsgType[] sMsgTypes = null;
    public static String unityObjName = "AndroidNativeHelper";
    public static String userId = "";

    public static void receiveLua(String str) throws UnsupportedEncodingException {
        try {
            String strDecode = URLDecoder.decode(str, "UTF-8");
            Log.e("Unity", "receiveLua -> " + strDecode);
            JSONObject jSONObject = new JSONObject(strDecode);
            String strOptString = jSONObject.optString("msgtype");
            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("data");
            if (strOptString != null && !strOptString.isEmpty()) {
                if (jSONObjectOptJSONObject == null) {
                    Log.e("Unity", "emptyData");
                    return;
                }
                returnMsgDic.put(strOptString, jSONObjectOptJSONObject.optString("callbackfun"));
                handleInMsg(strOptString, jSONObjectOptJSONObject.toString());
                return;
            }
            Log.e("Unity", "emptyKey");
        } catch (UnsupportedEncodingException | JSONException e) {
            e.printStackTrace();
            Log.e("Unity", "receive error " + str);
        }
    }

    public static void backErrorJson(String str, String str2) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        JSONObject jSONObject2 = new JSONObject();
        try {
            jSONObject.put("returnFunStr", str);
            jSONObject2.put("error", "error");
            jSONObject2.put(NotificationCompat.CATEGORY_MESSAGE, str2);
            jSONObject.put("data", jSONObject2);
        } catch (JSONException e) {
            e.printStackTrace();
        }
        UnityPlayer.UnitySendMessage(receiveObjStr, receiveCsharpStr, jSONObject.toString());
    }

    public static String getReturnMsgType(MsgType msgType) {
        String str = returnMsgDic.get(msgType.getMsgType());
        Log.e("Unity", returnMsgDic.size() + "getReturnMsgType->returnFun" + str);
        if (str != null && !str.equals("")) {
            return str;
        }
        Log.e("Unity", "JavaBridge.returnMsgError->" + msgType.getMsgType());
        return "";
    }

    public static void backError(MsgType msgType, String str) throws JSONException {
        String returnMsgType = getReturnMsgType(msgType);
        if (returnMsgType.equals("")) {
            return;
        }
        backErrorJson(returnMsgType, str);
    }

    public static void sendMsgToEngine(String str, String str2) throws JSONException {
        if (str == null || str.isEmpty()) {
            Log.e(ExceptionHandler.TAG, " Empty msg key string");
            return;
        }
        if (str2 == null) {
            str2 = "";
        }
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("name", str);
            jSONObject.put("data", str2);
            Log.e("Unity", "sendMsgToEngine->" + str + "->data->" + str2);
            UnityPlayer.UnitySendMessage(unityObjName, "OnReceiveMsg", jSONObject.toString());
        } catch (Exception unused) {
            Log.e(ExceptionHandler.TAG, "send back msg to engine filed");
        }
    }

    private static MsgType[] getsMsgTypes() {
        if (sMsgTypes == null) {
            sMsgTypes = MsgType.values();
        }
        return sMsgTypes;
    }

    private static void handleInMsg(String str, String str2) {
        for (MsgType msgType : getsMsgTypes()) {
            if (msgType.getMsgType().equals(str)) {
                IMsgHandler handler = msgType.getHandler();
                Log.e(ExceptionHandler.TAG, "receive from msgType" + msgType + " | data = " + str2);
                handler.handleMsg(msgType, str2);
                MsgHandlerPool.returnPool(msgType, handler);
            }
        }
    }
}
