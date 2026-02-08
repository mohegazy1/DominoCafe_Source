package com.big.ludocafe.receiver;

import android.content.BroadcastReceiver;
import com.big.ludocafe.JavaBridge;
import com.big.ludocafe.enums.ReturnMsgType;
import com.facebook.internal.ServerProtocol;
import com.unity3d.player.UnityPlayer;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes.dex */
public class NetWorkStateReceiver extends BroadcastReceiver {
    public static int NetWorkType = -1;
    public static int isUnKnow;

    /* JADX WARN: Removed duplicated region for block: B:28:0x00c0  */
    @Override // android.content.BroadcastReceiver
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void onReceive(android.content.Context r8, android.content.Intent r9) {
        /*
            r7 = this;
            java.lang.String r9 = "onReceive: 网络状态发生变化"
            java.lang.String r0 = "Crash"
            android.util.Log.e(r0, r9)
            java.lang.String r9 = "connectivity"
            java.lang.Object r8 = r8.getSystemService(r9)
            android.net.ConnectivityManager r8 = (android.net.ConnectivityManager) r8
            android.net.Network[] r9 = r8.getAllNetworks()
            r1 = 0
            com.big.ludocafe.receiver.NetWorkStateReceiver.isUnKnow = r1
            r2 = 0
        L17:
            int r3 = r9.length
            r4 = 1
            if (r2 >= r3) goto Ld8
            r3 = r9[r2]
            android.net.NetworkInfo r3 = r8.getNetworkInfo(r3)
            if (r3 != 0) goto L27
            SendNetState()
            return
        L27:
            int r3 = r3.getSubtype()
            android.net.NetworkInfo r5 = r8.getNetworkInfo(r4)
            if (r5 == 0) goto L4e
            android.net.NetworkInfo r5 = r8.getNetworkInfo(r4)
            android.net.NetworkInfo$State r5 = r5.getState()
            if (r5 == 0) goto L4e
            android.net.NetworkInfo$State r6 = android.net.NetworkInfo.State.CONNECTED
            if (r5 == r6) goto L43
            android.net.NetworkInfo$State r6 = android.net.NetworkInfo.State.CONNECTING
            if (r5 != r6) goto L4e
        L43:
            java.lang.String r8 = " 是----->WIFI_1"
            android.util.Log.e(r0, r8)
            com.big.ludocafe.receiver.NetWorkStateReceiver.NetWorkType = r4
            SendNetState()
            return
        L4e:
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            java.lang.String r6 = " 循环网络信息 ----->"
            r5.<init>(r6)
            r5.append(r3)
            java.lang.String r5 = r5.toString()
            android.util.Log.e(r0, r5)
            r5 = 19
            if (r3 == r5) goto Lc0
            r5 = 20
            if (r3 == r5) goto Lab
            switch(r3) {
                case 1: goto L96;
                case 2: goto L96;
                case 3: goto L81;
                case 4: goto L96;
                case 5: goto L81;
                case 6: goto L81;
                case 7: goto L96;
                case 8: goto L81;
                case 9: goto L81;
                case 10: goto L81;
                case 11: goto L96;
                case 12: goto L81;
                case 13: goto Lc0;
                case 14: goto L81;
                case 15: goto L81;
                default: goto L6a;
            }
        L6a:
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            java.lang.String r6 = "未找到网络类型"
            r5.<init>(r6)
            r5.append(r3)
            java.lang.String r5 = r5.toString()
            android.util.Log.e(r0, r5)
            com.big.ludocafe.receiver.NetWorkStateReceiver.NetWorkType = r3
            com.big.ludocafe.receiver.NetWorkStateReceiver.isUnKnow = r4
            goto Ld4
        L81:
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            java.lang.String r5 = " netWokeType ----->3G"
            r4.<init>(r5)
            r4.append(r3)
            java.lang.String r3 = r4.toString()
            android.util.Log.e(r0, r3)
            r3 = 3
            com.big.ludocafe.receiver.NetWorkStateReceiver.NetWorkType = r3
            goto Ld4
        L96:
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            java.lang.String r5 = " netWokeType ----->2G_"
            r4.<init>(r5)
            r4.append(r3)
            java.lang.String r3 = r4.toString()
            android.util.Log.e(r0, r3)
            r3 = 2
            com.big.ludocafe.receiver.NetWorkStateReceiver.NetWorkType = r3
            goto Ld4
        Lab:
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            java.lang.String r5 = " netWokeType ----->5G"
            r4.<init>(r5)
            r4.append(r3)
            java.lang.String r3 = r4.toString()
            android.util.Log.e(r0, r3)
            r3 = 5
            com.big.ludocafe.receiver.NetWorkStateReceiver.NetWorkType = r3
            goto Ld4
        Lc0:
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            java.lang.String r5 = " netWokeType ----->4G"
            r4.<init>(r5)
            r4.append(r3)
            java.lang.String r3 = r4.toString()
            android.util.Log.e(r0, r3)
            r3 = 4
            com.big.ludocafe.receiver.NetWorkStateReceiver.NetWorkType = r3
        Ld4:
            int r2 = r2 + 1
            goto L17
        Ld8:
            int r8 = r9.length
            if (r8 >= r4) goto Le3
            java.lang.String r8 = "没网"
            android.util.Log.e(r0, r8)
            com.big.ludocafe.receiver.NetWorkStateReceiver.NetWorkType = r1
        Le3:
            SendNetState()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.big.ludocafe.receiver.NetWorkStateReceiver.onReceive(android.content.Context, android.content.Intent):void");
    }

    public static void SendNetState() {
        JSONObject jSONObject = new JSONObject();
        JSONObject jSONObject2 = new JSONObject();
        try {
            jSONObject.put("returnFunStr", ReturnMsgType.RETURN_FUNCTION_NORMAL.getMsgType());
            jSONObject2.put("msgType", ReturnMsgType.PHONE_NET_STATE.getMsgType());
            jSONObject2.put(ServerProtocol.DIALOG_PARAM_STATE, NetWorkType);
            jSONObject2.put("isOther", isUnKnow);
            jSONObject.put("data", jSONObject2);
        } catch (JSONException e) {
            e.printStackTrace();
        }
        UnityPlayer.UnitySendMessage(JavaBridge.receiveObjStr, JavaBridge.receiveCsharpStr, jSONObject.toString());
    }
}
