package com.big.ludocafe.msg;

import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.big.ludocafe.JavaBridge;
import com.big.ludocafe.enums.MsgType;
import com.big.ludocafe.enums.PermissionRequestCodeType;
import com.big.ludocafe.enums.PermissionType;
import com.big.ludocafe.utils.PermissionUtil;
import com.big.ludocafe.utils.StringUtil;
import com.unity3d.player.UnityPlayer;
import org.json.JSONException;

/* loaded from: classes.dex */
public class ReqPermissionHandler implements IMsgHandler {
    @Override // com.big.ludocafe.interfaces.IPoolItem
    public void reset() {
    }

    @Override // com.big.ludocafe.msg.IMsgHandler
    public void handleMsg(MsgType msgType, String str) throws JSONException {
        JSONArray jSONArray = JSONObject.parseObject(str).getJSONArray("permissionTypes");
        String[] strArr = new String[jSONArray.size()];
        for (int i = 0; i < jSONArray.size(); i++) {
            String androidPermission = PermissionType.getAndroidPermission(jSONArray.getIntValue(i));
            strArr[i] = androidPermission;
            if (StringUtil.isNullOrEmpty(androidPermission)) {
                JavaBridge.backError(msgType, "parse fail permissionType: " + jSONArray.getIntValue(i));
                return;
            }
        }
        if (msgType == MsgType.REQ_PERMISSION) {
            PermissionUtil.getPermissions(strArr, PermissionRequestCodeType.PERMISSION);
            return;
        }
        if (msgType == MsgType.HAS_PERMISSION) {
            boolean[] zArrHasPermission = PermissionUtil.hasPermission(strArr);
            JSONObject jSONObject = new JSONObject();
            for (int i2 = 0; i2 < zArrHasPermission.length; i2++) {
                jSONObject.put(jSONArray.getString(i2), (Object) Boolean.valueOf(zArrHasPermission[i2]));
            }
            CallCS(msgType, jSONObject);
        }
    }

    public static void onRequestPermissionsResult(String[] strArr, int[] iArr) {
        JSONObject jSONObject = new JSONObject();
        for (String str : strArr) {
            jSONObject.put(String.valueOf(PermissionType.getPermissionType(str).getCode()), (Object) Boolean.valueOf(iArr[0] == 0));
        }
        CallCS(MsgType.REQ_PERMISSION, jSONObject);
    }

    private static void CallCS(MsgType msgType, JSONObject jSONObject) {
        JSONObject jSONObject2 = new JSONObject();
        jSONObject2.put("data", (Object) jSONObject);
        jSONObject2.put("returnFunStr", (Object) JavaBridge.getReturnMsgType(msgType));
        UnityPlayer.UnitySendMessage(JavaBridge.receiveObjStr, JavaBridge.receiveCsharpStr, jSONObject2.toString());
    }
}
