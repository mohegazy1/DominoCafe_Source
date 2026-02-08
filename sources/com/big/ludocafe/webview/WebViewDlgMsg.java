package com.big.ludocafe.webview;

import android.app.Activity;
import android.os.Message;
import com.big.ludocafe.utils.Tools;

/* loaded from: classes.dex */
public class WebViewDlgMsg {
    public static String m_strHeight;
    public static String m_strNeedLandscape;
    public static String m_strOldScreen;
    public static String m_strTitle;
    public static String m_strUrl;
    public static String m_strWidth;
    private static Activity mainActivity;

    /* JADX WARN: Type inference failed for: r0v9, types: [com.big.ludocafe.webview.WebViewDlgMsg$1] */
    public static void showWebViewDlg(Activity activity, String str, String str2, String str3, String str4, String str5) {
        mainActivity = activity;
        m_strTitle = str;
        m_strUrl = str2;
        m_strNeedLandscape = str3;
        m_strWidth = str4;
        m_strHeight = str5;
        String strGetScreenOrientation = Tools.GetScreenOrientation();
        m_strOldScreen = strGetScreenOrientation;
        if ((strGetScreenOrientation.equalsIgnoreCase("1") && m_strNeedLandscape.equalsIgnoreCase("1")) || (m_strOldScreen.equalsIgnoreCase("0") && m_strNeedLandscape.equalsIgnoreCase("0"))) {
            mainActivity.setRequestedOrientation(0);
            new Thread() { // from class: com.big.ludocafe.webview.WebViewDlgMsg.1
                @Override // java.lang.Thread, java.lang.Runnable
                public void run() throws InterruptedException {
                    if ((WebViewDlgMsg.m_strNeedLandscape.equalsIgnoreCase("1") && Tools.GetScreenOrientation().equalsIgnoreCase("0")) || (WebViewDlgMsg.m_strNeedLandscape.equalsIgnoreCase("0") && Tools.GetScreenOrientation().equalsIgnoreCase("1"))) {
                        Message message = new Message();
                        message.what = WebViewManager.SHOW_WEB_VIEW_MSG;
                        WebViewManager.getInstance().sendMessage(message);
                    } else {
                        try {
                            Thread.sleep(500L);
                        } catch (InterruptedException e) {
                            e.printStackTrace();
                        }
                    }
                }
            }.start();
        } else {
            Message message = new Message();
            message.what = WebViewManager.SHOW_WEB_VIEW_MSG;
            WebViewManager.getInstance().sendMessage(message);
        }
    }
}
