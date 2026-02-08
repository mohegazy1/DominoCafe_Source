package com.big.ludocafe.msg;

import android.database.Cursor;
import android.provider.ContactsContract;
import android.util.Log;
import com.big.ludocafe.JavaBridge;
import com.big.ludocafe.MainActivity;
import com.big.ludocafe.enums.MsgType;
import com.big.ludocafe.enums.PermissionRequestCodeType;
import com.big.ludocafe.utils.PermissionUtil;
import com.big.ludocafe.utils.Tools;
import com.unity3d.player.UnityPlayer;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes.dex */
public class GetPhoneContactsHandler implements IMsgHandler {
    @Override // com.big.ludocafe.interfaces.IPoolItem
    public void reset() {
    }

    @Override // com.big.ludocafe.msg.IMsgHandler
    public void handleMsg(MsgType msgType, String str) throws JSONException {
        Log.d(Tools.TAG, "GetPhoneContacts");
        boolean permissions = PermissionUtil.getPermissions(new String[]{"android.permission.READ_CONTACTS"}, PermissionRequestCodeType.READ_CONTACTS_REQUEST_CODE);
        Log.d(Tools.TAG, "GetPhoneContacts is get:" + permissions);
        if (permissions) {
            directGetContactsToGame(0);
        }
    }

    public static void onRequestPermissionsResult(int[] iArr) {
        if (iArr.length > 0 && iArr[0] == 0) {
            directGetContactsToGame(0);
        } else {
            directGetContactsToGame(-1);
        }
    }

    private static void directGetContactsToGame(int i) throws JSONException {
        JSONObject jSONObjectDirectGetContacts = directGetContacts();
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("contacts", jSONObjectDirectGetContacts);
            jSONObject.put("ret", i);
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("ret", i);
            jSONObject2.put("returnFunStr", JavaBridge.getReturnMsgType(MsgType.GET_PHONE_CONTACTS));
            jSONObject2.put("data", jSONObject);
            Log.d(Tools.TAG, "联系人信息" + jSONObject2);
            UnityPlayer.UnitySendMessage(JavaBridge.receiveObjStr, JavaBridge.receiveCsharpStr, jSONObject2.toString());
        } catch (Exception unused) {
            JavaBridge.backError(MsgType.GET_PHONE_CONTACTS, "get contacts failed");
        }
    }

    private static JSONObject directGetContacts() {
        JSONObject jSONObject = new JSONObject();
        Cursor cursorQuery = null;
        try {
            try {
                cursorQuery = MainActivity.getInstance().getContentResolver().query(ContactsContract.CommonDataKinds.Phone.CONTENT_URI, null, null, null, null);
                if (cursorQuery != null) {
                    while (cursorQuery.moveToNext()) {
                        String string = cursorQuery.getString(cursorQuery.getColumnIndex("display_name"));
                        String string2 = cursorQuery.getString(cursorQuery.getColumnIndex("data1"));
                        if (jSONObject.isNull(string)) {
                            jSONObject.put(string, new JSONArray());
                        }
                        jSONObject.getJSONArray(string).put(string2);
                    }
                }
            } catch (Exception e) {
                Log.e(Tools.TAG, e.getMessage());
                if (cursorQuery != null) {
                }
            }
            if (cursorQuery != null) {
                cursorQuery.close();
            }
            return jSONObject;
        } catch (Throwable th) {
            if (cursorQuery != null) {
                cursorQuery.close();
            }
            throw th;
        }
    }
}
