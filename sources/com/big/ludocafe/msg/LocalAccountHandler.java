package com.big.ludocafe.msg;

import android.util.Log;
import com.big.ludocafe.JavaBridge;
import com.big.ludocafe.enums.ErrorMsgType;
import com.big.ludocafe.enums.MsgType;
import com.big.ludocafe.utils.Tools;
import com.unity3d.player.UnityPlayer;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes.dex */
public class LocalAccountHandler implements IMsgHandler {
    @Override // com.big.ludocafe.interfaces.IPoolItem
    public void reset() {
    }

    @Override // com.big.ludocafe.msg.IMsgHandler
    public void handleMsg(MsgType msgType, String str) throws Throwable {
        Log.e("Unity", "SaveLocalAccount->" + msgType + "->params->" + str);
        try {
            String strOptString = new JSONObject(str).optString("accountType");
            if (!strOptString.equals("")) {
                if (strOptString.equals("0")) {
                    saveLocalAccount(str);
                } else if (strOptString.equals("1")) {
                    getLocalAccount();
                }
            } else {
                Log.e("Unity", "saveAccountFail");
            }
        } catch (JSONException unused) {
        }
    }

    public void saveLocalAccount(String str) throws Throwable {
        String strOptString;
        String string;
        try {
            String phoneNumAccount = getPhoneNumAccount();
            if (phoneNumAccount.equals("")) {
                strOptString = "";
                string = strOptString;
            } else {
                JSONObject jSONObject = new JSONObject(phoneNumAccount);
                strOptString = jSONObject.optString("phoneNum");
                string = jSONObject.getString("autoToken");
                if (strOptString.equals("")) {
                    strOptString = "";
                }
                if (string.equals("")) {
                    string = "";
                }
            }
            JSONObject jSONObject2 = new JSONObject(str);
            if (jSONObject2.optString("isUseCache").equals("0")) {
                Tools.writeSdcard("phoneNumAccount.txt", "");
                Log.e("Unity", "SaveLocalAccount->->phoneNumAccount.txt->Clear");
                return;
            }
            String strOptString2 = jSONObject2.optString("phoneNum");
            String strOptString3 = jSONObject2.optString("autoToken");
            if (!strOptString2.equals("")) {
                strOptString = strOptString2;
            }
            if (!strOptString3.equals("")) {
                string = strOptString3;
            }
            JSONObject jSONObject3 = new JSONObject();
            jSONObject3.put("phoneNum", strOptString);
            jSONObject3.put("autoToken", string);
            jSONObject3.put("isUseCache", "1");
            Tools.writeSdcard("phoneNumAccount.txt", jSONObject3.toString());
            Log.e("Unity", "SaveLocalAccount->->phoneNumAccount.txt->" + jSONObject3.toString());
        } catch (JSONException e) {
            e.printStackTrace();
        }
    }

    public void getLocalAccount() throws Throwable {
        String returnMsgType = JavaBridge.getReturnMsgType(MsgType.SAVE_LOCAL_ACCOUNT);
        JSONObject jSONObject = new JSONObject();
        String phoneNumAccount = getPhoneNumAccount();
        if (returnMsgType.equals("")) {
            return;
        }
        try {
            JSONObject jSONObject2 = new JSONObject();
            jSONObject.put("returnFunStr", returnMsgType);
            if (!phoneNumAccount.equals("")) {
                jSONObject2 = new JSONObject(phoneNumAccount);
            }
            jSONObject.put("data", jSONObject2);
            UnityPlayer.UnitySendMessage(JavaBridge.receiveObjStr, JavaBridge.receiveCsharpStr, jSONObject.toString());
        } catch (JSONException e) {
            e.printStackTrace();
            JavaBridge.backErrorJson(returnMsgType, ErrorMsgType.THIRD_LOGIN_FAIL.getMsgType());
        }
    }

    public String getPhoneNumAccount() throws Throwable {
        String sdcard = Tools.readSdcard("phoneNumAccount.txt");
        try {
            new JSONObject(sdcard);
            return sdcard;
        } catch (JSONException unused) {
            return "";
        }
    }
}
