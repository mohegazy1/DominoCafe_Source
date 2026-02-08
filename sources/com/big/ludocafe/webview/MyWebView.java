package com.big.ludocafe.webview;

import android.app.Activity;
import android.app.AlertDialog;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import android.util.DisplayMetrics;
import android.util.Log;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewTreeObserver;
import android.view.Window;
import android.view.WindowManager;
import android.webkit.CookieManager;
import android.webkit.CookieSyncManager;
import android.webkit.DownloadListener;
import android.webkit.JavascriptInterface;
import android.webkit.ValueCallback;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.ProgressBar;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.big.ludocafe.MainActivity;
import com.big.ludocafe.enums.LogType;
import com.facebook.internal.ServerProtocol;
import com.facebook.share.internal.ShareConstants;
import com.gme.av.ptt.PttError;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.net.MalformedURLException;
import java.net.URL;
import java.util.ArrayList;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* loaded from: classes.dex */
public class MyWebView extends Dialog {
    private static int iWndStyle = 16973831;
    public static ValueCallback<Uri> mUploadMessage = null;
    public static ValueCallback<Uri[]> mUploadMessages = null;
    protected static int needHeight = 0;
    protected static int needWidth = 0;
    protected static String strNeedRotate = "";
    protected static String strTitle = "";
    protected static String strUrl = "";
    public String TAG;
    public boolean bPageIsLoaded;
    private boolean bQuitReqIsSend;
    private Button btnForward;
    private float fFontSize;
    public Handler handlerMsg;
    private int iBtnHeight;
    private int iBtnIniGapX;
    private int iBtnIniGapY;
    private int iBtnIniHeight;
    private int iBtnIniWidth;
    private int iBtnWidth;
    private int iBtnX;
    private int iBtnY;
    private int iDisHeight;
    private int iDisWidth;
    private int iFrameHeigth;
    private int iIniTop;
    RelativeLayout layout_parent;
    FrameLayout layout_webview;
    private Activity mainActivity;
    private boolean needBackAutoClose;
    public ProgressBar proBar;
    private WebView webView;

    public static void InitInfo(String str, String str2, String str3) {
        strUrl = str;
        strTitle = str2;
        strNeedRotate = str3;
        needWidth = 0;
        needHeight = 0;
        System.out.println("MyWebView InitInfo:strUrl=" + str + ",strTitle=" + str2 + ",strNeedRotate=" + str3);
    }

    public static void InitInfo(String str, String str2, String str3, String str4) {
        strUrl = str;
        strTitle = str2;
        strNeedRotate = "0";
        needWidth = Integer.valueOf(str3).intValue();
        needHeight = Integer.valueOf(str4).intValue();
        System.out.println("MyWebView InitInfo2:strUrl=" + str + ",strTitle=" + str2 + ",strWidth=" + needWidth + ",StrHeight=" + needHeight);
    }

    public static String getCurUrl() {
        return strUrl;
    }

    public MyWebView(Context context) {
        super(context, iWndStyle);
        this.TAG = LogType.TAG.getTypeValue();
        this.proBar = null;
        this.bQuitReqIsSend = false;
        this.bPageIsLoaded = false;
        this.iDisWidth = 0;
        this.iDisHeight = 0;
        this.iBtnWidth = 0;
        this.iBtnHeight = 0;
        this.iBtnX = 0;
        this.iBtnY = 0;
        this.iBtnIniWidth = 57;
        this.iBtnIniHeight = 57;
        this.iBtnIniGapX = 0;
        this.iBtnIniGapY = 0;
        this.iIniTop = 78;
        this.iFrameHeigth = 960;
        this.fFontSize = 40.0f;
        this.needBackAutoClose = false;
        this.handlerMsg = null;
        this.mainActivity = null;
        this.mainActivity = (Activity) context;
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public void onWindowFocusChanged(boolean z) {
        System.out.println("MyWebView onWindowFocusChanged " + z);
        super.onWindowFocusChanged(z);
        if (z) {
            getWindow().getDecorView().setSystemUiVisibility(PttError.RECORDER_MIC_PERMISSION_ERROR);
        }
    }

    @Override // android.app.Dialog
    protected void onCreate(Bundle bundle) {
        int i;
        super.onCreate(bundle);
        System.out.println("MyWebView onCreate,strNeedRotate" + strNeedRotate);
        requestWindowFeature(1);
        getWindow().setFlags(1024, 1024);
        getWindow().getDecorView().setSystemUiVisibility(PttError.RECORDER_MIC_PERMISSION_ERROR);
        setCancelable(false);
        setContentView(GetResId.getResId_Layout(MainActivity.getInstance(), "webview"));
        ProgressBar progressBar = (ProgressBar) findViewById(GetResId.getResId_Id(this.mainActivity, "loadingbar"));
        this.proBar = progressBar;
        progressBar.setVisibility(8);
        DisplayMetrics displayMetrics = new DisplayMetrics();
        this.mainActivity.getWindowManager().getDefaultDisplay().getMetrics(displayMetrics);
        this.iDisWidth = displayMetrics.widthPixels;
        int i2 = displayMetrics.heightPixels;
        this.iDisHeight = i2;
        float f = (this.iDisWidth * 1.0f) / i2;
        if (f > 2.0f) {
            System.out.println("MyWebView onCreate ratio " + f);
            this.iBtnIniGapX = this.iBtnIniGapX - 57;
        }
        RelativeLayout relativeLayout = (RelativeLayout) findViewById(GetResId.getResId_Id(this.mainActivity, "webViewRelativeLayout"));
        this.layout_parent = relativeLayout;
        ViewTreeObserver viewTreeObserver = relativeLayout.getViewTreeObserver();
        Button button = (Button) findViewById(GetResId.getResId_Id(this.mainActivity, "btnForward"));
        this.btnForward = button;
        button.setBackgroundResource(GetResId.getResId_Drawable(this.mainActivity, "ad_btn_other_0"));
        if (strNeedRotate.equalsIgnoreCase("1")) {
            i = displayMetrics.heightPixels / 8;
            float f2 = i / this.iIniTop;
            this.iBtnWidth = (int) (this.iBtnIniWidth * f2);
            this.iBtnHeight = (int) (this.iBtnIniHeight * f2);
            this.iBtnX = (int) (this.iBtnIniGapX * f2);
            this.iBtnY = (int) (this.iBtnIniGapY * f2);
            System.out.println("MyWebViewstrNeedRotate.equalsIgnoreCase" + this.iDisWidth);
        } else if (needWidth > 0 && needHeight > 0) {
            System.out.println("MyWebView.needWidth" + needWidth);
            System.out.println("MyWebView.iDisWidthPixels" + this.iDisWidth);
            this.iIniTop = 78;
            this.iBtnIniWidth = 57;
            this.iBtnIniHeight = 57;
            this.iBtnIniGapX = 0;
            this.iBtnIniGapY = 2;
            this.iDisWidth = (int) ((needWidth / 640.0f) * displayMetrics.widthPixels);
            System.out.println("MyWebView.iDisWidth" + this.iDisWidth);
            this.iDisHeight = (int) ((((float) needHeight) / 960.0f) * ((float) displayMetrics.heightPixels));
            Window window = getWindow();
            WindowManager.LayoutParams attributes = window.getAttributes();
            window.setGravity(17);
            attributes.width = this.iDisWidth;
            attributes.height = this.iDisHeight;
            window.setAttributes(attributes);
            this.fFontSize = 30.0f;
            this.iBtnWidth = (int) ((this.iBtnIniWidth / 640.0f) * displayMetrics.widthPixels);
            this.iBtnHeight = (int) ((this.iBtnIniHeight / 960.0f) * displayMetrics.heightPixels);
            this.iBtnX = (this.iBtnIniGapX * displayMetrics.widthPixels) / 640;
            this.iBtnY = (this.iBtnIniGapY * displayMetrics.heightPixels) / this.iFrameHeigth;
            this.layout_parent.setBackgroundResource(GetResId.getResId_Drawable(this.mainActivity, "ad_top_bar"));
            this.btnForward.setBackgroundResource(GetResId.getResId_Drawable(this.mainActivity, "ad_btn_other_0"));
            i = (int) ((78 / 960.0f) * displayMetrics.heightPixels);
        } else {
            if (displayMetrics.heightPixels / displayMetrics.widthPixels > 1.65d) {
                this.iFrameHeigth = 1136;
            }
            i = (this.iIniTop * displayMetrics.heightPixels) / this.iFrameHeigth;
            this.iBtnWidth = (this.iBtnIniWidth * displayMetrics.widthPixels) / 640;
            this.iBtnHeight = (this.iBtnIniHeight * displayMetrics.heightPixels) / this.iFrameHeigth;
            this.iBtnX = (this.iBtnIniGapX * displayMetrics.widthPixels) / 640;
            this.iBtnY = (this.iBtnIniGapY * displayMetrics.heightPixels) / this.iFrameHeigth;
        }
        this.fFontSize = (this.fFontSize * displayMetrics.heightPixels) / this.iFrameHeigth;
        ((TextView) findViewById(GetResId.getResId_Id(this.mainActivity, ShareConstants.WEB_DIALOG_PARAM_TITLE))).setText(strTitle);
        this.layout_parent.getLayoutParams().height = i;
        this.layout_parent.getLayoutParams().width = this.iDisWidth;
        FrameLayout frameLayout = (FrameLayout) findViewById(GetResId.getResId_Id(this.mainActivity, "webViewFrameLayout"));
        this.layout_webview = frameLayout;
        frameLayout.getLayoutParams().height = this.iDisHeight - i;
        this.layout_webview.getLayoutParams().width = this.iDisWidth;
        viewTreeObserver.addOnGlobalLayoutListener(new ViewTreeObserver.OnGlobalLayoutListener() { // from class: com.big.ludocafe.webview.MyWebView.1
            @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
            public void onGlobalLayout() {
                MyWebView.this.layout_parent.getViewTreeObserver().removeGlobalOnLayoutListener(this);
                RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) MyWebView.this.btnForward.getLayoutParams();
                layoutParams.width = MyWebView.this.iBtnWidth;
                layoutParams.height = MyWebView.this.iBtnHeight;
                MyWebView.this.btnForward.setLayoutParams(layoutParams);
                MyWebView myWebView = MyWebView.this;
                ((TextView) myWebView.findViewById(GetResId.getResId_Id(myWebView.mainActivity, ShareConstants.WEB_DIALOG_PARAM_TITLE))).setTextSize(0, MyWebView.this.fFontSize);
            }
        });
        this.handlerMsg = new Handler(this.mainActivity.getMainLooper()) { // from class: com.big.ludocafe.webview.MyWebView.2
            @Override // android.os.Handler
            public void handleMessage(Message message) {
                if (message.what == 1) {
                    return;
                }
                if (message.what == 2) {
                    MyWebView.this.proBar.setVisibility(8);
                } else if (message.what == 3) {
                    new AlertDialog.Builder(MyWebView.this.mainActivity).setTitle("TIPS").setMessage((String) message.obj).setPositiveButton("OK", (DialogInterface.OnClickListener) null).create().show();
                }
            }
        };
        WebView webView = (WebView) findViewById(GetResId.getResId_Id(this.mainActivity, "webView"));
        this.webView = webView;
        webView.getSettings().setJavaScriptEnabled(true);
        this.webView.getSettings().setDomStorageEnabled(true);
        this.webView.requestFocus();
        this.webView.clearHistory();
        this.webView.requestFocusFromTouch();
        this.webView.getSettings().setNeedInitialFocus(true);
        this.webView.getSettings().setSupportZoom(true);
        this.webView.getSettings().setBuiltInZoomControls(true);
        this.webView.getSettings().setUseWideViewPort(true);
        this.webView.getSettings().setLoadWithOverviewMode(true);
        this.webView.addJavascriptInterface(this, "android");
        this.webView.getSettings().setJavaScriptCanOpenWindowsAutomatically(true);
        this.webView.getSettings().setAllowFileAccess(true);
        this.webView.getSettings().setLayoutAlgorithm(WebSettings.LayoutAlgorithm.NARROW_COLUMNS);
        this.webView.getSettings().setDefaultTextEncodingName("UTF-8");
        this.webView.getSettings().setSupportMultipleWindows(true);
        this.webView.getSettings().setGeolocationEnabled(true);
        this.webView.getSettings().setCacheMode(2);
        this.webView.getSettings().setLoadsImagesAutomatically(true);
        this.webView.getSettings().setDomStorageEnabled(true);
        this.webView.getSettings().setDisplayZoomControls(false);
        this.webView.getSettings().setMixedContentMode(0);
        this.webView.setWebViewClient(new WebViewClient() { // from class: com.big.ludocafe.webview.MyWebView.3
            @Override // android.webkit.WebViewClient
            public boolean shouldOverrideUrlLoading(WebView webView2, String str) {
                return false;
            }

            @Override // android.webkit.WebViewClient
            public void onPageStarted(WebView webView2, String str, Bitmap bitmap) {
                MyWebView.this.bPageIsLoaded = false;
                MyWebView.this.handlerMsg.sendEmptyMessage(1);
                super.onPageStarted(webView2, str, bitmap);
            }

            @Override // android.webkit.WebViewClient
            public void onPageFinished(WebView webView2, String str) {
                MyWebView.this.bPageIsLoaded = true;
                MyWebView.this.handlerMsg.sendEmptyMessage(2);
                if (!str.equalsIgnoreCase("about:blank")) {
                    MyWebView.this.webView.setVisibility(0);
                }
                super.onPageFinished(webView2, str);
            }
        });
        System.out.println("setWebChromeClientWebView");
        this.webView.setWebChromeClient(MainActivity.getInstance().getUdeskWebChromeClient());
        if (Build.VERSION.SDK_INT >= 22) {
            CookieManager.getInstance().removeAllCookies(null);
            CookieManager.getInstance().flush();
        } else {
            CookieSyncManager cookieSyncManagerCreateInstance = CookieSyncManager.createInstance(MainActivity.getInstance());
            cookieSyncManagerCreateInstance.startSync();
            CookieManager.getInstance().removeAllCookie();
            CookieManager.getInstance().removeSessionCookie();
            cookieSyncManagerCreateInstance.stopSync();
            cookieSyncManagerCreateInstance.sync();
        }
        CookieManager.getInstance().setAcceptCookie(true);
        CookieManager.getInstance().setAcceptThirdPartyCookies(this.webView, true);
        this.webView.setDownloadListener(new MyWebViewDownLoadListener());
        this.webView.clearCache(true);
        this.webView.clearHistory();
        this.needBackAutoClose = false;
        this.btnForward.setOnTouchListener(new View.OnTouchListener() { // from class: com.big.ludocafe.webview.MyWebView.4
            @Override // android.view.View.OnTouchListener
            public boolean onTouch(View view, MotionEvent motionEvent) {
                if (motionEvent.getAction() == 0) {
                    if (MyWebView.needWidth > 0 && MyWebView.needHeight > 0) {
                        MyWebView.this.btnForward.setBackgroundResource(GetResId.getResId_Drawable(MyWebView.this.mainActivity, "ad_btn_other_0"));
                        return false;
                    }
                    MyWebView.this.btnForward.setBackgroundResource(GetResId.getResId_Drawable(MyWebView.this.mainActivity, "ad_btn_other_1"));
                    return false;
                }
                if ((motionEvent.getAction() != 1 && motionEvent.getAction() != 4 && motionEvent.getAction() != 3) || motionEvent.getAction() != 1) {
                    return false;
                }
                if (MyWebView.needWidth > 0 && MyWebView.needHeight > 0) {
                    MyWebView.this.btnForward.setBackgroundResource(GetResId.getResId_Drawable(MyWebView.this.mainActivity, "ad_btn_other_1"));
                } else {
                    MyWebView.this.btnForward.setBackgroundResource(GetResId.getResId_Drawable(MyWebView.this.mainActivity, "ad_btn_other_0"));
                }
                if (MyWebView.this.bQuitReqIsSend) {
                    return false;
                }
                if (!MyWebView.this.bPageIsLoaded) {
                    MyWebView.this.webView.stopLoading();
                }
                MyWebView.this.bQuitReqIsSend = true;
                Message message = new Message();
                message.what = WebViewManager.WEB_VIEW_QUIT_MSG;
                WebViewManager.getInstance().sendMessage(message);
                return false;
            }
        });
        this.webView.loadUrl(strUrl);
    }

    private class MyWebViewDownLoadListener implements DownloadListener {
        private MyWebViewDownLoadListener() {
        }

        @Override // android.webkit.DownloadListener
        public void onDownloadStart(String str, String str2, String str3, String str4, long j) {
            MyWebView.this.mainActivity.startActivity(new Intent("android.intent.action.VIEW", Uri.parse(str)));
        }
    }

    @Override // android.app.Dialog, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i, KeyEvent keyEvent) {
        if (i == 4) {
            if (this.webView.canGoBack()) {
                this.webView.goBack();
                return false;
            }
            if (!this.bQuitReqIsSend) {
                this.bQuitReqIsSend = true;
                Message message = new Message();
                message.what = WebViewManager.WEB_VIEW_QUIT_MSG;
                WebViewManager.getInstance().sendMessage(message);
            }
            return false;
        }
        return super.onKeyDown(i, keyEvent);
    }

    public void startFunction() {
        System.out.println("js调用了java函数startFunction");
        if (this.bQuitReqIsSend || !this.needBackAutoClose) {
            return;
        }
        this.bQuitReqIsSend = true;
        this.needBackAutoClose = false;
        Message message = new Message();
        message.what = WebViewManager.WEB_VIEW_QUIT_MSG;
        WebViewManager.getInstance().sendMessage(message);
    }

    @JavascriptInterface
    public void openApk(String str) {
        Log.v(this.TAG, "call_by_js->" + str);
        this.mainActivity.startActivity(new Intent("android.intent.action.VIEW", Uri.parse(str)));
    }

    @JavascriptInterface
    public void openUrl(final String str) {
        this.mainActivity.runOnUiThread(new Runnable() { // from class: com.big.ludocafe.webview.MyWebView.5
            @Override // java.lang.Runnable
            public void run() {
                Intent intent = new Intent("android.intent.action.VIEW");
                intent.setData(Uri.parse(str));
                MainActivity.getInstance().startActivity(intent);
            }
        });
    }

    @JavascriptInterface
    public void callbackByJS(String str, String str2) {
        System.out.println("js调用了java函数CallbackByJS,strParam=" + str + ",strIfQuit=" + str2);
        if (str2.equalsIgnoreCase(ServerProtocol.DIALOG_RETURN_SCOPES_TRUE) && !this.bQuitReqIsSend) {
            this.bQuitReqIsSend = true;
            Message message = new Message();
            message.what = WebViewManager.WEB_VIEW_QUIT_MSG;
            WebViewManager.getInstance().sendMessage(message);
        }
        if (str.length() > 0) {
            Message message2 = new Message();
            message2.what = WebViewManager.WEB_VIEW_PARAM;
            message2.obj = str;
            WebViewManager.getInstance().sendMessage(message2);
        }
    }

    public String getHtmlSource(String str) throws IOException {
        StringBuffer stringBuffer = new StringBuffer();
        try {
            BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(new URL(str).openStream(), "UTF-8"));
            while (true) {
                String line = bufferedReader.readLine();
                if (line == null) {
                    break;
                }
                stringBuffer.append(line);
            }
            bufferedReader.close();
        } catch (MalformedURLException unused) {
            System.out.println("你输入的URL格式有问题！请仔细输入");
        } catch (IOException e) {
            e.printStackTrace();
        }
        return stringBuffer.toString();
    }

    public String getTitle(String str) {
        ArrayList arrayList = new ArrayList();
        Matcher matcher = Pattern.compile("<title>.*?</title>").matcher(str);
        while (matcher.find()) {
            arrayList.add(matcher.group());
        }
        String str2 = "";
        for (int i = 0; i < arrayList.size(); i++) {
            str2 = str2 + ((String) arrayList.get(i));
        }
        return outTag(str2);
    }

    public String outTag(String str) {
        return str.replaceAll("<.*?>", "");
    }

    public void ChangeTitle(String str) {
        ((TextView) findViewById(GetResId.getResId_Id(this.mainActivity, ShareConstants.WEB_DIALOG_PARAM_TITLE))).setText(str);
    }
}
