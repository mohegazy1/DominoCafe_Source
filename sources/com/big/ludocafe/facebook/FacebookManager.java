package com.big.ludocafe.facebook;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.provider.Settings;
import android.util.Log;
import com.big.ludocafe.JavaBridge;
import com.big.ludocafe.MainActivity;
import com.big.ludocafe.enums.ErrorMsgType;
import com.big.ludocafe.enums.LogType;
import com.big.ludocafe.enums.MsgType;
import com.big.ludocafe.login.ILogin;
import com.big.ludocafe.share.IShare;
import com.big.ludocafe.utils.Tools;
import com.facebook.AccessToken;
import com.facebook.CallbackManager;
import com.facebook.FacebookCallback;
import com.facebook.FacebookException;
import com.facebook.GraphRequest;
import com.facebook.GraphResponse;
import com.facebook.internal.AnalyticsEvents;
import com.facebook.login.LoginManager;
import com.facebook.login.LoginResult;
import com.facebook.share.Sharer;
import com.facebook.share.model.ShareContent;
import com.facebook.share.model.ShareLinkContent;
import com.facebook.share.widget.ShareDialog;
import com.unity3d.player.UnityPlayer;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes.dex */
public class FacebookManager implements ILogin, IShare {
    private String TAG = LogType.TAG.getTypeValue();
    private ShareDialog facebookShareDialog = null;
    private CallbackManager callbackManager = null;

    public void init() {
        this.callbackManager = CallbackManager.Factory.create();
        LoginManager.getInstance().registerCallback(this.callbackManager, new FacebookCallback<LoginResult>() { // from class: com.big.ludocafe.facebook.FacebookManager.1
            @Override // com.facebook.FacebookCallback
            public void onSuccess(LoginResult loginResult) throws JSONException {
                AccessToken accessToken = loginResult.getAccessToken();
                Log.e(FacebookManager.this.TAG, "fbInit LoginManager onSuccess " + accessToken.getToken() + "|" + accessToken.getUserId() + "|" + accessToken.getApplicationId());
                FacebookManager.this.fbLoginReturn(accessToken);
            }

            @Override // com.facebook.FacebookCallback
            public void onCancel() throws JSONException {
                Log.e(FacebookManager.this.TAG, "fbInit LoginManager onCancel");
                JavaBridge.backError(MsgType.FB_LOGIN, ErrorMsgType.ERROR_FB_CANCEL.getMsgType());
            }

            @Override // com.facebook.FacebookCallback
            public void onError(FacebookException facebookException) throws JSONException {
                FacebookManager.this.onFbLoginError(facebookException);
            }
        });
        ShareDialog shareDialog = new ShareDialog(MainActivity.getInstance());
        this.facebookShareDialog = shareDialog;
        shareDialog.registerCallback(this.callbackManager, new FacebookCallback<Sharer.Result>() { // from class: com.big.ludocafe.facebook.FacebookManager.2
            @Override // com.facebook.FacebookCallback
            public void onSuccess(Sharer.Result result) {
                Log.e(FacebookManager.this.TAG, "facebookShareDialog OnSuccess");
            }

            @Override // com.facebook.FacebookCallback
            public void onCancel() {
                Log.e(FacebookManager.this.TAG, "facebookShareDialog onCancel");
            }

            @Override // com.facebook.FacebookCallback
            public void onError(FacebookException facebookException) {
                Log.e(FacebookManager.this.TAG, "facebookShareDialog onError");
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void onFbLoginError(FacebookException facebookException) throws JSONException {
        Log.e(this.TAG, "fbInit LoginManager onError: " + facebookException.getMessage());
        String str = ErrorMsgType.ERROR_FB_ERROR.getMsgType() + facebookException.getMessage();
        try {
            if (Settings.Global.getInt(MainActivity.getInstance().getContentResolver(), "auto_time") <= 0) {
                Log.e(this.TAG, "时间非自动设置!");
                str = str + " time_error";
            }
        } catch (Exception unused) {
            Log.e(this.TAG, "获取时间状态错误!");
        }
        JavaBridge.backError(MsgType.FB_LOGIN, str);
        LoginManager.getInstance().logOut();
    }

    @Override // com.big.ludocafe.share.IShare
    public void share(String str) {
        ShareLinkContent shareLinkContentBuild = new ShareLinkContent.Builder().setContentUrl(Uri.parse(str)).build();
        if (ShareDialog.canShow((Class<? extends ShareContent<?, ?>>) shareLinkContentBuild.getClass())) {
            Log.e(this.TAG, "facebookShareDialog show start");
            this.facebookShareDialog.show(shareLinkContentBuild);
        } else {
            Log.e(this.TAG, "facebookShareDialog error canShow = false");
        }
    }

    @Override // com.big.ludocafe.login.ILogin
    public void login() {
        LoginManager.getInstance().logInWithReadPermissions(MainActivity.getInstance(), Arrays.asList("gaming_profile", "gaming_user_picture"));
    }

    public void fbLoginReturn(AccessToken accessToken) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        JSONObject jSONObject2 = new JSONObject();
        String returnMsgType = JavaBridge.getReturnMsgType(MsgType.FB_LOGIN);
        if (returnMsgType.equals("")) {
            return;
        }
        try {
            jSONObject.put("returnFunStr", returnMsgType);
            jSONObject2.put("fbToken", accessToken.getToken());
            jSONObject2.put("fbUserId", accessToken.getUserId());
            jSONObject2.put("appId", accessToken.getApplicationId());
            jSONObject.put("data", jSONObject2);
            Log.e(this.TAG, "fbLogin isLoggedIn == true: isLoggedIn " + accessToken.getToken() + "|" + accessToken.getUserId() + "|" + accessToken.getApplicationId());
            UnityPlayer.UnitySendMessage(JavaBridge.receiveObjStr, JavaBridge.receiveCsharpStr, jSONObject.toString());
        } catch (JSONException e) {
            e.printStackTrace();
            JavaBridge.backErrorJson(returnMsgType, ErrorMsgType.ERROR_FB_LOGIN_RETURN_JSON.getMsgType());
        }
    }

    public void fbGetUserInfo() {
        final AccessToken currentAccessToken = AccessToken.getCurrentAccessToken();
        final boolean z = (currentAccessToken == null || currentAccessToken.isExpired()) ? false : true;
        Log.e(this.TAG, currentAccessToken.getUserId() + "fbGetUserInfo isLoggedIn = " + z);
        new Thread(new Runnable() { // from class: com.big.ludocafe.facebook.FacebookManager.3
            @Override // java.lang.Runnable
            public void run() {
                try {
                    if (z) {
                        Log.e(FacebookManager.this.TAG, "fbGetUserInfo userId = " + currentAccessToken.getUserId());
                        GraphRequest graphRequestNewMeRequest = GraphRequest.newMeRequest(currentAccessToken, new GraphRequest.GraphJSONObjectCallback() { // from class: com.big.ludocafe.facebook.FacebookManager.3.1
                            @Override // com.facebook.GraphRequest.GraphJSONObjectCallback
                            public void onCompleted(JSONObject jSONObject, GraphResponse graphResponse) throws Throwable {
                                JSONObject jSONObject2 = new JSONObject();
                                JSONObject jSONObject3 = new JSONObject();
                                if (jSONObject != null) {
                                    Log.e(FacebookManager.this.TAG, "fbGetUserInfo onCompleted = " + jSONObject.toString());
                                    jSONObject.optString("id");
                                    String strOptString = jSONObject.optString("name");
                                    String strOptString2 = jSONObject.optJSONObject("picture").optJSONObject("data").optString("url");
                                    Tools.writeSdcard("fb_info_" + currentAccessToken.getUserId(), strOptString + "|" + strOptString2);
                                    try {
                                        jSONObject2.put("returnFunStr", JavaBridge.getReturnMsgType(MsgType.FB_USER_INFO));
                                        jSONObject3.put("name", strOptString);
                                        jSONObject3.put(AnalyticsEvents.PARAMETER_SHARE_DIALOG_CONTENT_PHOTO, strOptString2);
                                        jSONObject2.put("data", jSONObject3);
                                    } catch (JSONException e) {
                                        e.printStackTrace();
                                    }
                                    UnityPlayer.UnitySendMessage(JavaBridge.receiveObjStr, JavaBridge.receiveCsharpStr, jSONObject2.toString());
                                    Log.e(FacebookManager.this.TAG, "fbGetUserInfo fbuserinfo = " + strOptString + "|" + strOptString2);
                                    return;
                                }
                                if (graphResponse != null) {
                                    Log.e(FacebookManager.this.TAG, "fbGetUserInfo onCompleted statues = " + graphResponse.getError());
                                }
                                Log.e(FacebookManager.this.TAG, "fbGetUserInfo fbuserinfo =========== null");
                                String sdcard = Tools.readSdcard("fb_info_" + currentAccessToken.getUserId());
                                Log.e(FacebookManager.this.TAG, "fbGetUserInfo fbuserinfo read sdcard =========== " + sdcard);
                                try {
                                    jSONObject2.put("returnFunStr", JavaBridge.getReturnMsgType(MsgType.FB_USER_INFO));
                                    jSONObject2.put("data", jSONObject3);
                                    if (sdcard != null && sdcard.length() > 2 && sdcard.contains("|")) {
                                        String[] strArrSplit = sdcard.split("\\|");
                                        jSONObject3.put("name", strArrSplit[0]);
                                        jSONObject3.put(AnalyticsEvents.PARAMETER_SHARE_DIALOG_CONTENT_PHOTO, strArrSplit[1]);
                                    } else {
                                        jSONObject3.put("FBPLAYER", "FBPLAYER |");
                                    }
                                    UnityPlayer.UnitySendMessage(JavaBridge.receiveObjStr, JavaBridge.receiveCsharpStr, jSONObject2.toString());
                                } catch (JSONException e2) {
                                    e2.printStackTrace();
                                }
                            }
                        });
                        Bundle bundle = new Bundle();
                        bundle.putString(GraphRequest.FIELDS_PARAM, "id,name,picture.type(large)");
                        graphRequestNewMeRequest.setParameters(bundle);
                        graphRequestNewMeRequest.executeAsync();
                    } else {
                        JavaBridge.backError(MsgType.FB_USER_INFO, "|error");
                    }
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
        }).start();
    }

    private void fbGetFriendList() {
        AccessToken currentAccessToken = AccessToken.getCurrentAccessToken();
        if (currentAccessToken == null || currentAccessToken.isExpired()) {
            return;
        }
        GraphRequest graphRequestNewMyFriendsRequest = GraphRequest.newMyFriendsRequest(currentAccessToken, new GraphRequest.GraphJSONArrayCallback() { // from class: com.big.ludocafe.facebook.FacebookManager.4
            @Override // com.facebook.GraphRequest.GraphJSONArrayCallback
            public void onCompleted(JSONArray jSONArray, GraphResponse graphResponse) {
                Log.e(FacebookManager.this.TAG, "------------getfriendstart------------");
                try {
                    Log.e(FacebookManager.this.TAG, jSONArray.toString());
                    Log.e(FacebookManager.this.TAG, "------------getfriendend------------");
                    ArrayList arrayList = new ArrayList();
                    if (jSONArray != null) {
                        for (int i = 0; i < jSONArray.length(); i++) {
                            arrayList.add(jSONArray.getJSONObject(i).getString("id"));
                        }
                    }
                    Log.e(FacebookManager.this.TAG, new JSONArray((Collection) arrayList).toString());
                } catch (Exception unused) {
                }
            }
        });
        Bundle bundle = new Bundle();
        bundle.putString(GraphRequest.FIELDS_PARAM, "id,name,picture.type(large)");
        bundle.putString("limit", "5000");
        graphRequestNewMyFriendsRequest.setParameters(bundle);
        graphRequestNewMyFriendsRequest.executeAsync();
    }

    public void onActivityResult(int i, int i2, Intent intent) {
        CallbackManager callbackManager = this.callbackManager;
        if (callbackManager != null) {
            try {
                callbackManager.onActivityResult(i, i2, intent);
            } catch (Exception e) {
                Log.e(this.TAG, "onActivityResult  Exception");
                e.printStackTrace();
            }
        }
    }
}
