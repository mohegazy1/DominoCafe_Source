package com.big.ludocafe.webview;

import android.app.Activity;
import android.os.Handler;
import android.os.Message;
import android.util.Log;
import com.big.ludocafe.JavaBridge;
import com.big.ludocafe.MainActivity;
import com.big.ludocafe.enums.MsgType;
import com.unity3d.player.UnityPlayer;
import java.lang.ref.WeakReference;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes.dex */
public class WebViewManager extends Handler {
    public static final int SHOW_WEB_VIEW_MSG = 163;
    public static final int WEB_VIEW_PARAM = 178;
    public static final int WEB_VIEW_QUIT_MSG = 165;
    private static WebViewManager _instance;
    WeakReference<Activity> mActivity = new WeakReference<>(MainActivity.getInstance());
    private MyWebView myWebView;

    public static WebViewManager getInstance() {
        if (_instance == null) {
            _instance = new WebViewManager();
        }
        return _instance;
    }

    WebViewManager() {
    }

    public void onResume() {
        MyWebView myWebView = this.myWebView;
        if (myWebView != null) {
            myWebView.startFunction();
        }
    }

    @Override // android.os.Handler
    public void handleMessage(Message message) throws JSONException {
        int i = message.what;
        if (i == 163) {
            if (WebViewDlgMsg.m_strNeedLandscape.equalsIgnoreCase("1") || WebViewDlgMsg.m_strWidth.length() == 0 || WebViewDlgMsg.m_strHeight.length() == 0) {
                MyWebView.InitInfo(WebViewDlgMsg.m_strUrl, WebViewDlgMsg.m_strTitle, WebViewDlgMsg.m_strNeedLandscape);
            } else {
                MyWebView.InitInfo(WebViewDlgMsg.m_strUrl, WebViewDlgMsg.m_strTitle, WebViewDlgMsg.m_strWidth, WebViewDlgMsg.m_strHeight);
            }
            try {
                if (MainActivity.getInstance() != null) {
                    if (this.myWebView == null) {
                        this.myWebView = new MyWebView(MainActivity.getInstance());
                    }
                    this.myWebView.show();
                    return;
                }
                return;
            } catch (Exception unused) {
                Log.e("Unity", "SHOW_WEB_VIEW_MSG_ERROR!!!");
                return;
            }
        }
        if (i != 165) {
            if (i != 178) {
                return;
            }
        } else if (this.myWebView != null) {
            System.out.println("dismiss webView");
            this.myWebView.dismiss();
            this.myWebView = null;
            JSONObject jSONObject = new JSONObject();
            JSONObject jSONObject2 = new JSONObject();
            try {
                jSONObject.put("returnFunStr", JavaBridge.getReturnMsgType(MsgType.OPEN_WEB_VIEW));
                jSONObject.put("data", jSONObject2);
            } catch (JSONException e) {
                e.printStackTrace();
            }
            UnityPlayer.UnitySendMessage(JavaBridge.receiveObjStr, JavaBridge.receiveCsharpStr, jSONObject.toString());
        }
    }
}
