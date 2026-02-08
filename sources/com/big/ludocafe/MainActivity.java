package com.big.ludocafe;

import android.app.Activity;
import android.app.ActivityManager;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.res.Configuration;
import android.graphics.Color;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Process;
import android.util.Log;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import android.view.inputmethod.InputMethodManager;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.activity.ComponentActivity;
import androidx.activity.result.ActivityResultCallback;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import com.big.dominocafe.R;
import com.big.ludocafe.Calendar.CalendarManager;
import com.big.ludocafe.enums.LogType;
import com.big.ludocafe.enums.MsgType;
import com.big.ludocafe.enums.PackageType;
import com.big.ludocafe.enums.PermissionRequestCodeType;
import com.big.ludocafe.enums.ReturnMsgType;
import com.big.ludocafe.facebook.FacebookManager;
import com.big.ludocafe.google.GoogleManager;
import com.big.ludocafe.login.ILogin;
import com.big.ludocafe.msg.CSharpGetInstallPermissionHandler;
import com.big.ludocafe.msg.GetPhoneContactsHandler;
import com.big.ludocafe.msg.OpenSettingHandler;
import com.big.ludocafe.msg.ReqPermissionHandler;
import com.big.ludocafe.platforms.IPlatform;
import com.big.ludocafe.receiver.NetWorkStateReceiver;
import com.big.ludocafe.report.DefaultStartup;
import com.big.ludocafe.report.EmptyGenerator;
import com.big.ludocafe.report.ILinkGenerator;
import com.big.ludocafe.report.IReport;
import com.big.ludocafe.report.IStartup;
import com.big.ludocafe.services.MyFirebaseMessagingService;
import com.big.ludocafe.share.IShareManager;
import com.big.ludocafe.share.ShareManager;
import com.big.ludocafe.thread.ThreadPoolHelper;
import com.big.ludocafe.utils.ApkUpdateUtil;
import com.big.ludocafe.utils.HttpUtil;
import com.big.ludocafe.utils.LocationUtil;
import com.big.ludocafe.utils.NotificationUtil;
import com.big.ludocafe.utils.PhotoChooser;
import com.big.ludocafe.utils.Tools;
import com.big.ludocafe.webview.UdeskWebChromeClient;
import com.big.ludocafe.webview.WebViewManager;
import com.facebook.AccessToken;
import com.gme.av.ptt.PttError;
import com.google.android.gms.actions.SearchIntents;
import com.unity3d.player.IUnityPlayerLifecycleEvents;
import com.unity3d.player.UnityPlayer;
import java.lang.reflect.InvocationTargetException;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes.dex */
public class MainActivity extends ComponentActivity implements IUnityPlayerLifecycleEvents {
    private static MainActivity _instance;
    private FacebookManager fb;
    private GoogleManager google;
    private ILogin login;
    protected UnityPlayer mUnityPlayer;
    private NetWorkStateReceiver netWorkStateReceiver;
    private IPlatform platform;
    private IReport reporter;
    private IShareManager shareManager;
    UdeskWebChromeClient udeskWebChromeClient;
    private int isOnPause = 0;
    private boolean bInit = false;
    private ImageView splashImg = null;
    private String userId = "";
    private long lastPauseStamp = 0;
    private String TAG = LogType.TAG.getTypeValue();
    public String mediaSource = "";

    /* JADX INFO: Access modifiers changed from: private */
    public void sendReport(int i) {
    }

    @Override // com.unity3d.player.IUnityPlayerLifecycleEvents
    public void onUnityPlayerQuitted() {
    }

    public void reportAddRes(String str) {
    }

    protected String updateUnityCommandLineArguments(String str) {
        return str;
    }

    public static MainActivity getInstance() {
        return _instance;
    }

    public boolean isInit() {
        return this.bInit;
    }

    public void setInit(boolean z) throws JSONException {
        if (z && DeepLinkActivity.deepLinkQuery.length() > 2) {
            onGetDeepLinkData(DeepLinkActivity.deepLinkQuery);
            DeepLinkActivity.deepLinkQuery = "";
        }
        this.bInit = z;
    }

    public String GAMEURL() {
        return HttpUtil.getHttpUrlRoot() + getPlatform().getPlatformIndexPath();
    }

    public UnityPlayer GetUnity() {
        return this.mUnityPlayer;
    }

    @Override // androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle bundle) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        if (_instance != null) {
            return;
        }
        requestWindowFeature(1);
        super.onCreate(bundle);
        ThreadPoolHelper.initThreadPool();
        createUnityEngine();
        _instance = this;
        this.shareManager = new ShareManager();
        setIsOnPause(0);
        createFaceBookMgr();
        createGoogleMgr();
        initPlatformGaId();
        clearFireBaseNotify();
        initSplash();
        createPhotoPicker();
    }

    private void createPhotoPicker() {
        PhotoChooser.getInstance().setPickMedia(registerForActivityResult(new ActivityResultContracts.PickVisualMedia(), new ActivityResultCallback() { // from class: com.big.ludocafe.MainActivity$$ExternalSyntheticLambda1
            @Override // androidx.activity.result.ActivityResultCallback
            public final void onActivityResult(Object obj) {
                MainActivity.lambda$createPhotoPicker$0((Uri) obj);
            }
        }));
    }

    static /* synthetic */ void lambda$createPhotoPicker$0(Uri uri) {
        if (uri == null) {
            Log.d("PhotoPicker", "No media selected");
            PhotoChooser.getInstance().callUnityPublic(false, "", "取消选择");
        } else {
            Log.d("PhotoPicker", "Selected URI: " + uri);
            PhotoChooser.getInstance().handleSelectedImage(uri);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x004b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.String getPathFromURI(android.content.Context r9, android.net.Uri r10) throws java.lang.Throwable {
        /*
            r8 = this;
            r9 = 0
            java.lang.String r0 = "_data"
            java.lang.String[] r0 = new java.lang.String[]{r0}     // Catch: java.lang.Throwable -> L34 java.lang.Exception -> L39
            android.content.Context r1 = r8.getApplicationContext()     // Catch: java.lang.Throwable -> L34 java.lang.Exception -> L39
            android.content.ContentResolver r1 = r1.getContentResolver()     // Catch: java.lang.Throwable -> L34 java.lang.Exception -> L39
            r5 = 0
            r6 = 0
            r4 = 0
            r2 = r10
            r3 = r0
            android.database.Cursor r10 = r1.query(r2, r3, r4, r5, r6)     // Catch: java.lang.Throwable -> L34 java.lang.Exception -> L39
            if (r10 == 0) goto L2e
            boolean r1 = r10.moveToFirst()     // Catch: java.lang.Exception -> L2c java.lang.Throwable -> L48
            if (r1 == 0) goto L2e
            r9 = 0
            r9 = r0[r9]     // Catch: java.lang.Exception -> L2c java.lang.Throwable -> L48
            int r9 = r10.getColumnIndexOrThrow(r9)     // Catch: java.lang.Exception -> L2c java.lang.Throwable -> L48
            java.lang.String r9 = r10.getString(r9)     // Catch: java.lang.Exception -> L2c java.lang.Throwable -> L48
            goto L2e
        L2c:
            r9 = move-exception
            goto L3d
        L2e:
            if (r10 == 0) goto L33
            r10.close()
        L33:
            return r9
        L34:
            r10 = move-exception
            r7 = r10
            r10 = r9
            r9 = r7
            goto L49
        L39:
            r10 = move-exception
            r7 = r10
            r10 = r9
            r9 = r7
        L3d:
            r9.printStackTrace()     // Catch: java.lang.Throwable -> L48
            java.lang.String r9 = ""
            if (r10 == 0) goto L47
            r10.close()
        L47:
            return r9
        L48:
            r9 = move-exception
        L49:
            if (r10 == 0) goto L4e
            r10.close()
        L4e:
            throw r9
        */
        throw new UnsupportedOperationException("Method not decompiled: com.big.ludocafe.MainActivity.getPathFromURI(android.content.Context, android.net.Uri):java.lang.String");
    }

    private void createUnityEngine() {
        getIntent().putExtra("unity", updateUnityCommandLineArguments(getIntent().getStringExtra("unity")));
        UnityPlayer unityPlayer = new UnityPlayer(this, this);
        this.mUnityPlayer = unityPlayer;
        setContentView(unityPlayer);
        this.mUnityPlayer.requestFocus();
    }

    private void createFaceBookMgr() {
        FacebookManager facebookManager = new FacebookManager();
        this.fb = facebookManager;
        try {
            facebookManager.init();
        } catch (Exception e) {
            e.printStackTrace();
            Log.e(this.TAG, "FBInit error");
        }
    }

    private void createGoogleMgr() {
        GoogleManager googleManager = new GoogleManager();
        this.google = googleManager;
        googleManager.InitGoogleSignIn();
    }

    public void createUdesk() {
        try {
            this.udeskWebChromeClient = new UdeskWebChromeClient(this);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private void initPlatformGaId() {
        initPlatformAndReport();
        Tools.getGaID(this);
        NotificationUtil.initMessage();
        ApkUpdateUtil.checkOldApkFiles();
    }

    private void initSplash() throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        splashInit();
        setFullScreen();
    }

    private void clearFireBaseNotify() {
        try {
            MyFirebaseMessagingService.cleanMsgNotify();
        } catch (Exception unused) {
            Log.e(this.TAG, "cleanMsgNotify error");
        }
    }

    private void initPlatformAndReport() {
        try {
            String string = getString(R.string.packageType);
            for (PackageType packageType : PackageType.values()) {
                if (string.equals(packageType.getPackageName())) {
                    this.reporter = (IReport) packageType.getReportClass().newInstance();
                    this.platform = (IPlatform) packageType.getPlatformClass().newInstance();
                    this.reporter.init(this, packageType);
                    this.platform.initPlatform(this);
                    asyncSendReport(AccessibilityNodeInfoCompat.EXTRA_DATA_TEXT_CHARACTER_LOCATION_ARG_MAX_LENGTH);
                }
            }
            if (this.reporter == null || this.platform == null) {
                Log.e(this.TAG, "init error empty!!!");
            }
        } catch (Exception e) {
            e.printStackTrace();
            Log.e(this.TAG, "init error");
        }
    }

    private void asyncSendReport(final int i) {
        new Thread(new Runnable() { // from class: com.big.ludocafe.MainActivity.1
            @Override // java.lang.Runnable
            public void run() {
                try {
                    MainActivity.this.sendReport(i);
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
        }).start();
    }

    public void onGetDeepLinkData(String str) throws JSONException {
        Log.e(this.TAG, "query:" + str);
        JSONObject jSONObject = new JSONObject();
        JSONObject jSONObject2 = new JSONObject();
        try {
            String msgType = ReturnMsgType.RETURN_FUNCTION_NORMAL.getMsgType();
            String msgType2 = ReturnMsgType.HANDLE_DEEPLINK_PARAMS.getMsgType();
            jSONObject.put("returnFunStr", msgType);
            jSONObject2.put("msgType", msgType2);
            jSONObject2.put(SearchIntents.EXTRA_QUERY, str);
            jSONObject.put("data", jSONObject2);
            UnityPlayer.UnitySendMessage(JavaBridge.receiveObjStr, JavaBridge.receiveCsharpStr, jSONObject.toString());
        } catch (JSONException e) {
            e.printStackTrace();
        }
    }

    public IStartup getStartup() {
        IReport iReport = this.reporter;
        if (iReport instanceof IStartup) {
            return (IStartup) iReport;
        }
        return DefaultStartup.getInstance();
    }

    public ILinkGenerator getLinkGenerator() {
        IReport iReport = this.reporter;
        if (iReport instanceof ILinkGenerator) {
            return (ILinkGenerator) iReport;
        }
        return EmptyGenerator.getInstance();
    }

    private void setFullScreen() throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        if (Build.VERSION.SDK_INT >= 28) {
            WindowManager.LayoutParams attributes = getWindow().getAttributes();
            attributes.layoutInDisplayCutoutMode = 1;
            getWindow().setAttributes(attributes);
            getWindow().getDecorView().setSystemUiVisibility(PttError.GMESDK_UNINSTALLERROR);
        }
        if (isNotch()) {
            setDisplayInNotch(this);
        }
    }

    private static boolean isNotch() {
        try {
            return ((Integer) Class.forName("android.os.SystemProperties").getMethod("getInt", String.class, Integer.TYPE).invoke(null, "ro.miui.notch", 0)).intValue() == 1;
        } catch (Throwable unused) {
            return false;
        }
    }

    public void setDisplayInNotch(Activity activity) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        try {
            Window.class.getMethod("addExtraFlags", Integer.TYPE).invoke(activity.getWindow(), 1792);
        } catch (Exception unused) {
        }
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    protected void onNewIntent(Intent intent) {
        super.onNewIntent(intent);
        setIntent(intent);
        this.mUnityPlayer.newIntent(intent);
    }

    public void restart() {
        Intent launchIntentForPackage = getApplication().getPackageManager().getLaunchIntentForPackage(getPackageName());
        launchIntentForPackage.addFlags(268468224);
        startActivity(launchIntentForPackage);
        overridePendingTransition(0, 0);
        ((ActivityManager) getSystemService("activity")).killBackgroundProcesses(getPackageName());
        Process.killProcess(Process.myPid());
        System.exit(0);
        finish();
    }

    @Override // android.app.Activity, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i, KeyEvent keyEvent) {
        if (i == 4) {
            return true;
        }
        return this.mUnityPlayer.injectEvent(keyEvent);
    }

    @Override // android.app.Activity
    protected void onStart() {
        super.onStart();
    }

    @Override // android.app.Activity
    protected void onResume() {
        if (this.netWorkStateReceiver == null) {
            this.netWorkStateReceiver = new NetWorkStateReceiver();
        }
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("android.net.conn.CONNECTIVITY_CHANGE");
        registerReceiver(this.netWorkStateReceiver, intentFilter);
        super.onResume();
        WebViewManager.getInstance().onResume();
        sendUnityPauseTime();
        if (getIsOnPause() != 0) {
            setIsOnPause(2);
        }
        NotificationUtil.checkNotificationClick();
        this.mUnityPlayer.resume();
        restoreUnityFocus();
        this.mUnityPlayer.postInvalidate();
    }

    private void sendUnityPauseTime() {
        final long jCurrentTimeMillis = System.currentTimeMillis();
        runOnUiThread(new Runnable() { // from class: com.big.ludocafe.MainActivity.2
            @Override // java.lang.Runnable
            public void run() throws JSONException {
                JSONObject jSONObject = new JSONObject();
                JSONObject jSONObject2 = new JSONObject();
                try {
                    jSONObject.put("returnFunStr", ReturnMsgType.RETURN_FUNCTION_RESUME.getMsgType());
                    jSONObject2.put("time", jCurrentTimeMillis - MainActivity.this.lastPauseStamp);
                    jSONObject.put("data", jSONObject2);
                } catch (JSONException e) {
                    e.printStackTrace();
                }
                UnityPlayer.UnitySendMessage(JavaBridge.receiveObjStr, JavaBridge.receiveCsharpStr, jSONObject.toString());
            }
        });
        Log.e(this.TAG, "onResume  =============== " + (jCurrentTimeMillis - this.lastPauseStamp));
    }

    @Override // android.app.Activity
    protected void onPause() {
        NetWorkStateReceiver netWorkStateReceiver = this.netWorkStateReceiver;
        if (netWorkStateReceiver != null) {
            unregisterReceiver(netWorkStateReceiver);
        }
        super.onPause();
        this.mUnityPlayer.pause();
        setIsOnPause(1);
        this.lastPauseStamp = System.currentTimeMillis();
        Log.e(this.TAG, "onPause  =============== " + this.lastPauseStamp);
    }

    @Override // android.app.Activity
    protected void onStop() {
        super.onStop();
    }

    @Override // android.app.Activity
    public void onRestart() {
        super.onRestart();
    }

    @Override // android.app.Activity
    protected void onDestroy() throws InterruptedException {
        this.mUnityPlayer.destroy();
        super.onDestroy();
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    protected void onActivityResult(int i, int i2, Intent intent) {
        this.fb.onActivityResult(i, i2, intent);
        this.google.onActivityResult(i, i2, intent);
        ApkUpdateUtil.onActivityResult(i, i2, intent);
        PhotoChooser.getInstance().onActivityResult(i, i2, intent);
        if (getUdeskWebChromeClient() != null) {
            this.udeskWebChromeClient.onActivityResult(i, i2, intent);
        }
        super.onActivityResult(i, i2, intent);
        restoreUnityFocus();
    }

    public void postPlatformInfo(String str) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        JSONObject jSONObject2 = new JSONObject();
        try {
            JSONObject jSONObject3 = new JSONObject(str);
            String strOptString = jSONObject3.optString("agentId");
            String strOptString2 = jSONObject3.optString("platformId");
            jSONObject.put("returnFunStr", JavaBridge.getReturnMsgType(MsgType.INIT_PLATFORM));
            getPlatform().setAgentId(Integer.parseInt(strOptString));
            getPlatform().setPlatformId(Integer.parseInt(strOptString2));
            jSONObject2.put("platformId", strOptString2);
            jSONObject2.put("agentId", strOptString);
            jSONObject2.put("secondChannel", getResources().getString(R.string.secondChannel));
            Log.e(this.TAG, "xwy agentId : " + strOptString + " platformId: " + strOptString2);
            jSONObject.put("data", jSONObject2);
        } catch (JSONException e) {
            e.printStackTrace();
        }
        UnityPlayer.UnitySendMessage(JavaBridge.receiveObjStr, JavaBridge.receiveCsharpStr, jSONObject.toString());
        getInstance().hideSplash();
    }

    public void splashInit() {
        if (this.splashImg == null) {
            ImageView imageView = new ImageView(this);
            this.splashImg = imageView;
            imageView.setImageResource(R.drawable.splash);
            this.splashImg.setBackgroundColor(Color.parseColor("#ffffff"));
            this.splashImg.setScaleType(ImageView.ScaleType.CENTER_CROP);
        }
        addContentView(this.splashImg, new FrameLayout.LayoutParams(-1, -1));
        asyncSendReport(20001);
        Log.e(this.TAG, "SplashInit ====================== done");
    }

    public void hideSplash() {
        Log.e(this.TAG, "hideSplash ====================== done");
        runOnUiThread(new Runnable() { // from class: com.big.ludocafe.MainActivity.3
            @Override // java.lang.Runnable
            public void run() {
                MainActivity.this.splashImg.setVisibility(4);
            }
        });
    }

    public UdeskWebChromeClient getUdeskWebChromeClient() {
        if (this.udeskWebChromeClient == null) {
            createUdesk();
        }
        return this.udeskWebChromeClient;
    }

    public void setUserId(String str) {
        this.userId = str;
    }

    public String getUserId() {
        return this.userId;
    }

    public int getIsOnPause() {
        return this.isOnPause;
    }

    public void setIsOnPause(int i) {
        this.isOnPause = i;
    }

    public void onNormalEvent(String str, String str2) {
        Log.e(this.TAG, "onNormalEvent ========================= " + str);
        HashMap map = new HashMap();
        map.put(AccessToken.USER_ID_KEY, this.userId);
        map.put("mac", Tools.getMac(this));
        map.put("gaid", Tools.GetDeviceID());
        this.reporter.reportEvent(str, map);
    }

    public void onReportDirectly(String str, Map<String, Object> map) {
        this.reporter.reportEvent(str, map);
    }

    public void onEventChargeHandler() {
        this.reporter.onEventCharge(this.platform.getLastOrderId(), this.platform.getLastAmountNum(), this.userId);
    }

    public IShareManager getShareManager() {
        return this.shareManager;
    }

    public FacebookManager getFb() {
        return this.fb;
    }

    public GoogleManager getGoogle() {
        return this.google;
    }

    public NetWorkStateReceiver GetNetWorkReceiver() {
        return this.netWorkStateReceiver;
    }

    public IPlatform getPlatform() {
        return this.platform;
    }

    @Override // com.unity3d.player.IUnityPlayerLifecycleEvents
    public void onUnityPlayerUnloaded() {
        moveTaskToBack(true);
    }

    @Override // android.app.Activity, android.content.ComponentCallbacks
    public void onLowMemory() {
        super.onLowMemory();
        this.mUnityPlayer.lowMemory();
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity, android.content.ComponentCallbacks2
    public void onTrimMemory(int i) {
        super.onTrimMemory(i);
        if (i == 15) {
            this.mUnityPlayer.lowMemory();
        }
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity, android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        this.mUnityPlayer.configurationChanged(configuration);
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public void onWindowFocusChanged(boolean z) {
        super.onWindowFocusChanged(z);
        this.mUnityPlayer.windowFocusChanged(z);
        if (z) {
            restoreUnityFocus();
        }
    }

    private void restoreUnityFocus() {
        if (this.mUnityPlayer == null) {
            return;
        }
        runOnUiThread(new Runnable() { // from class: com.big.ludocafe.MainActivity.4
            @Override // java.lang.Runnable
            public void run() {
                MainActivity.this.mUnityPlayer.requestFocus();
                MainActivity.this.mUnityPlayer.windowFocusChanged(true);
                MainActivity.this.mUnityPlayer.postInvalidate();
            }
        });
    }

    @Override // androidx.core.app.ComponentActivity, android.app.Activity, android.view.Window.Callback
    public boolean dispatchKeyEvent(KeyEvent keyEvent) {
        int action = keyEvent.getAction();
        if (action == 2 || action == 0 || action == 1) {
            return this.mUnityPlayer.injectEvent(keyEvent);
        }
        return super.dispatchKeyEvent(keyEvent);
    }

    @Override // android.app.Activity, android.view.KeyEvent.Callback
    public boolean onKeyUp(int i, KeyEvent keyEvent) {
        return this.mUnityPlayer.injectEvent(keyEvent);
    }

    @Override // android.app.Activity
    public boolean onTouchEvent(MotionEvent motionEvent) {
        return this.mUnityPlayer.injectEvent(motionEvent);
    }

    @Override // android.app.Activity
    public boolean onGenericMotionEvent(MotionEvent motionEvent) {
        return this.mUnityPlayer.injectEvent(motionEvent);
    }

    /* renamed from: com.big.ludocafe.MainActivity$5, reason: invalid class name */
    static /* synthetic */ class AnonymousClass5 {
        static final /* synthetic */ int[] $SwitchMap$com$big$ludocafe$enums$PermissionRequestCodeType;

        static {
            int[] iArr = new int[PermissionRequestCodeType.values().length];
            $SwitchMap$com$big$ludocafe$enums$PermissionRequestCodeType = iArr;
            try {
                iArr[PermissionRequestCodeType.NOTICE_PERMISSION.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$big$ludocafe$enums$PermissionRequestCodeType[PermissionRequestCodeType.CHOOSE_PHOTO.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$com$big$ludocafe$enums$PermissionRequestCodeType[PermissionRequestCodeType.WRITE_EXTERNAL_CODE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                $SwitchMap$com$big$ludocafe$enums$PermissionRequestCodeType[PermissionRequestCodeType.READ_CONTACTS_REQUEST_CODE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                $SwitchMap$com$big$ludocafe$enums$PermissionRequestCodeType[PermissionRequestCodeType.LOCATION.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                $SwitchMap$com$big$ludocafe$enums$PermissionRequestCodeType[PermissionRequestCodeType.PERMISSION.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                $SwitchMap$com$big$ludocafe$enums$PermissionRequestCodeType[PermissionRequestCodeType.WRITE_CALENDAR_CODE.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
        }
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void onRequestPermissionsResult(int i, String[] strArr, int[] iArr) {
        switch (AnonymousClass5.$SwitchMap$com$big$ludocafe$enums$PermissionRequestCodeType[PermissionRequestCodeType.getTypeByValue(i).ordinal()]) {
            case 1:
                OpenSettingHandler.onRequestPermissionsResult(i, strArr, iArr);
                break;
            case 2:
                PhotoChooser.getInstance().onRequestPermissionsResult(i, strArr, iArr);
                break;
            case 3:
                CSharpGetInstallPermissionHandler.onRequestPermissionsResult(i, strArr, iArr);
                break;
            case 4:
                GetPhoneContactsHandler.onRequestPermissionsResult(iArr);
                break;
            case 5:
                LocationUtil.onRequestPermissionsResult(i, strArr, iArr);
                break;
            case 6:
                ReqPermissionHandler.onRequestPermissionsResult(strArr, iArr);
                break;
            case 7:
                CalendarManager.onRequestPermissionsResult(i, strArr, iArr);
                break;
        }
    }

    private void photoSelectComplete(boolean z, String str) throws JSONException {
        System.out.println("是否成功:" + z + " imagePath路径：" + str);
        try {
            JSONObject jSONObject = new JSONObject();
            JSONObject jSONObject2 = new JSONObject();
            jSONObject.put("returnFunStr", JavaBridge.getReturnMsgType(MsgType.CHOOSE_PHOTO));
            jSONObject2.put("ret", z ? 0 : -1);
            jSONObject2.put("photoPath", str);
            jSONObject.put("data", jSONObject2);
            UnityPlayer.UnitySendMessage(JavaBridge.receiveObjStr, JavaBridge.receiveCsharpStr, jSONObject.toString());
        } catch (JSONException unused) {
        }
    }

    public void hideKeyboard() {
        InputMethodManager inputMethodManager = (InputMethodManager) _instance.getSystemService("input_method");
        View currentFocus = _instance.getCurrentFocus();
        if (currentFocus == null) {
            currentFocus = new View(_instance);
        }
        inputMethodManager.hideSoftInputFromWindow(currentFocus.getWindowToken(), 0);
    }
}
