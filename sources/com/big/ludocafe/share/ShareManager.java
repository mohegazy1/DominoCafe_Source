package com.big.ludocafe.share;

import android.content.Intent;
import android.util.Log;
import com.big.ludocafe.JavaBridge;
import com.big.ludocafe.MainActivity;
import com.big.ludocafe.enums.ErrorMsgType;
import com.big.ludocafe.enums.LogType;
import com.big.ludocafe.enums.MsgType;
import com.big.ludocafe.enums.ShareType;
import com.big.ludocafe.utils.Tools;
import com.facebook.share.internal.ShareConstants;
import com.unity3d.player.UnityPlayer;
import java.io.UnsupportedEncodingException;
import java.net.URLDecoder;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes.dex */
public class ShareManager implements IShareManager {
    private String TAG = LogType.TAG.getTypeValue();
    private String title = "";
    private ShareType shareTo = ShareType.NONE;

    @Override // com.big.ludocafe.share.IShare
    public void share(String str) throws JSONException, UnsupportedEncodingException {
        this.shareTo = ShareType.FACEBOOK;
        handleGeneratorLink(str, true);
    }

    private void handleGeneratorLink(String str, boolean z) throws JSONException, UnsupportedEncodingException {
        JSONObject jSONObject = new JSONObject();
        JSONObject jSONObject2 = new JSONObject();
        try {
            jSONObject.put("returnFunStr", JavaBridge.getReturnMsgType(MsgType.FB_SHARE));
            jSONObject2.put("error", "error");
            jSONObject.put("data", jSONObject2);
            JSONObject jSONObject3 = new JSONObject(str);
            if (jSONObject3.has(ShareConstants.WEB_DIALOG_PARAM_TITLE)) {
                this.title = jSONObject3.optString(ShareConstants.WEB_DIALOG_PARAM_TITLE);
            }
            int iOptInt = jSONObject3.optInt("shareType");
            String strOptString = jSONObject3.optString("contentUrl");
            String strOptString2 = jSONObject3.optString("shareUserId");
            String strOptString3 = jSONObject3.optString("shareUrl");
            String strDecode = "";
            if (jSONObject3.optString("paramJsonStr") != null) {
                strDecode = URLDecoder.decode(jSONObject3.optString("paramJsonStr"), "UTF-8");
                JSONObject jSONObject4 = new JSONObject(strDecode);
                if (jSONObject4.has("shareTo") && z) {
                    this.shareTo = ShareType.getShareTypeByOrdinal(jSONObject4.optInt("shareTo"));
                }
            }
            String str2 = strDecode;
            Log.e(this.TAG, "shareType->" + iOptInt + "|contentUrl->" + strOptString + "|shareUserid->" + strOptString2 + "|shareUrl->" + strOptString3 + "|paramJsonStr->" + str2);
            MainActivity.getInstance().getLinkGenerator().generatorLink(strOptString2, iOptInt, str2, strOptString, strOptString3);
        } catch (UnsupportedEncodingException | JSONException e) {
            e.printStackTrace();
            UnityPlayer.UnitySendMessage(JavaBridge.receiveObjStr, JavaBridge.receiveCsharpStr, jSONObject.toString());
        }
    }

    @Override // com.big.ludocafe.share.IShareManager
    public void createGeneratorLink(String str) throws JSONException, UnsupportedEncodingException {
        this.shareTo = ShareType.GEN_DEEP_LINK;
        handleGeneratorLink(str, false);
    }

    private String formatLink(String str, String str2) {
        return String.format(str, str2);
    }

    private void onWhatsAppShare(String str) throws JSONException {
        if (!Tools.isContainPackName("com.whatsapp")) {
            JavaBridge.backError(MsgType.FB_SHARE, ErrorMsgType.NO_INSTALL_WHATSAPP.getMsgType());
            return;
        }
        Intent intent = new Intent();
        intent.setAction("android.intent.action.SEND");
        intent.putExtra("android.intent.extra.TEXT", str);
        intent.setType("text/plain");
        intent.setPackage("com.whatsapp");
        intent.addFlags(1);
        startIntentInActivity(intent);
    }

    private void onTelegramShare(String str) throws JSONException {
        if (!Tools.isContainPackName("org.telegram.messenger")) {
            JavaBridge.backError(MsgType.FB_SHARE, ErrorMsgType.NO_INSTALL_TELEGRAM.getMsgType());
            return;
        }
        Intent intent = new Intent("android.intent.action.SEND");
        intent.setType("text/plain");
        intent.setAction("android.intent.action.SEND");
        intent.setPackage("org.telegram.messenger");
        intent.putExtra("android.intent.extra.TEXT", str);
        intent.addFlags(1);
        startIntentInActivity(intent);
    }

    private void onMessengerShare(String str) throws JSONException {
        if (!Tools.isContainPackName("com.facebook.orca")) {
            JavaBridge.backError(MsgType.FB_SHARE, ErrorMsgType.NO_INSTALL_FB.getMsgType());
            return;
        }
        Intent intent = new Intent("android.intent.action.SEND");
        intent.setPackage("com.facebook.orca");
        intent.setAction("android.intent.action.SEND");
        intent.setType("text/plain");
        intent.putExtra("android.intent.extra.TEXT", str);
        intent.addFlags(1);
        startIntentInActivity(intent);
    }

    private void startIntentInActivity(Intent intent) {
        if (MainActivity.getInstance() != null) {
            try {
                MainActivity.getInstance().startActivity(intent);
                return;
            } catch (Exception unused) {
                Log.e(this.TAG, "startIntentInActivityError");
                return;
            }
        }
        Log.e(this.TAG, "startIntentInMainActivityError");
    }

    /* renamed from: com.big.ludocafe.share.ShareManager$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$com$big$ludocafe$enums$ShareType;

        static {
            int[] iArr = new int[ShareType.values().length];
            $SwitchMap$com$big$ludocafe$enums$ShareType = iArr;
            try {
                iArr[ShareType.FACEBOOK.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$big$ludocafe$enums$ShareType[ShareType.TELEGRAM.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$com$big$ludocafe$enums$ShareType[ShareType.WHATSAPP.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                $SwitchMap$com$big$ludocafe$enums$ShareType[ShareType.MESSENGER.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                $SwitchMap$com$big$ludocafe$enums$ShareType[ShareType.GEN_DEEP_LINK.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                $SwitchMap$com$big$ludocafe$enums$ShareType[ShareType.NONE.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
        }
    }

    @Override // com.big.ludocafe.share.IShareManager
    public void onGeneratorLinkCallBack(String str) throws JSONException {
        switch (AnonymousClass1.$SwitchMap$com$big$ludocafe$enums$ShareType[this.shareTo.ordinal()]) {
            case 1:
                MainActivity.getInstance().getFb().share(str);
                break;
            case 2:
                onTelegramShare(formatLink(this.title, str));
                break;
            case 3:
                onWhatsAppShare(formatLink(this.title, str));
                break;
            case 4:
                onMessengerShare(formatLink(this.title, str));
                break;
            case 5:
                returnDeepLinkMsg(JavaBridge.getReturnMsgType(MsgType.CREATE_GENERATOR_LINK), str);
                break;
            case 6:
                returnDeepLinkMsg(JavaBridge.getReturnMsgType(MsgType.FB_SHARE), str);
                break;
        }
    }

    private void returnDeepLinkMsg(String str, String str2) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        JSONObject jSONObject2 = new JSONObject();
        if (str.equals("")) {
            return;
        }
        try {
            jSONObject.put("returnFunStr", str);
            if (!this.title.equals("")) {
                jSONObject2.put("link", formatLink(this.title, str2));
            } else {
                jSONObject2.put("link", str2);
            }
            jSONObject.put("data", jSONObject2);
            UnityPlayer.UnitySendMessage(JavaBridge.receiveObjStr, JavaBridge.receiveCsharpStr, jSONObject.toString());
        } catch (JSONException e) {
            e.printStackTrace();
            JavaBridge.backErrorJson(str, ErrorMsgType.ERROR_DEEP_LINK_JSON.getMsgType());
        }
    }
}
