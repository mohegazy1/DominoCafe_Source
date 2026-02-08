package com.big.ludocafe.enums;

import com.big.ludocafe.msg.CSharpGetInstallPermissionHandler;
import com.big.ludocafe.msg.CSharpGetNetStateHandler;
import com.big.ludocafe.msg.CommonMsgHandler;
import com.big.ludocafe.msg.EventReportHandler;
import com.big.ludocafe.msg.GetLocationHandler;
import com.big.ludocafe.msg.GetPhoneContactsHandler;
import com.big.ludocafe.msg.GoogleMsgHandler;
import com.big.ludocafe.msg.IMsgHandler;
import com.big.ludocafe.msg.InitMsgHandler;
import com.big.ludocafe.msg.LocalAccountHandler;
import com.big.ludocafe.msg.MsgHandlerPool;
import com.big.ludocafe.msg.OpenSettingHandler;
import com.big.ludocafe.msg.ReqPermissionHandler;
import com.big.ludocafe.msg.ScanAllTypeFileHandle;
import com.big.ludocafe.msg.ShareMsgHandler;
import com.big.ludocafe.msg.UpdateApkHandler;
import com.big.ludocafe.msg.WebViewHandler;

/* loaded from: classes.dex */
public enum MsgType {
    INIT("init", InitMsgHandler.class),
    GUEST_UPDATE("guestUpdate"),
    FB_LOGIN("fbLogin"),
    FB_USER_INFO("fbUserInfo"),
    GOOGLE_PAY("googlePay"),
    GOOGLE_QUERY("googleQuery"),
    GOOGLE_CONSUME("googleConsume"),
    FB_SHARE("share", ShareMsgHandler.class),
    SET_CLIPBOARD("setclipboard"),
    SYSTEM_INFO("systemInfo"),
    EXIT_GAME("exitgame"),
    EVENT_CLICK("eventClick", EventReportHandler.class),
    EVENT_REGISTER("eventRegister", EventReportHandler.class),
    EVENT_LOGIN("eventLogin", EventReportHandler.class),
    EVENT_EFFECTIVE("eventeffective", EventReportHandler.class),
    EVENT_CHARGE_SEND("eventChargeSend"),
    EVENT_CHARGE("eventcharge"),
    RESTART("restart"),
    GET_ENTRY_POINT_DATA("getEntryPointData"),
    JUMP_TO_MARKET("jumpToMarket"),
    DO_VIBRATOR("doVibrator"),
    OPEN_WEB("openWeb"),
    ADD_CALENDAR_EVENT("addCalendarEvent"),
    CLEAR_CACHE("clearCache"),
    QUERY_MONEY("queryMoney"),
    GET_AF_STATUS("getAfStatus"),
    OPEN_REVIEW("openReview"),
    GET_FB_PLAYER_SHARE("getFbPlayerShare"),
    INIT_PLATFORM("initPlatform"),
    ON_NORMAL_EVENT("onNormalEvent"),
    NATIVE_READY("native_ready"),
    DOWNLOAD_APK_PROGRESS("download_apk_progress"),
    UPDATE_APK("updateApk", UpdateApkHandler.class),
    OPEN_WEB_VIEW("openWebView", WebViewHandler.class),
    CLOSE_WEB_VIEW("close_web_view", WebViewHandler.class),
    GET_WEB_VIEW_PARAMS("get_web_view_params", WebViewHandler.class),
    GET_APP_LAUNCH_PARAMS("getAppLaunchParams"),
    HIDE_SPLASH("hideSplash"),
    REPORT_ADD("report_addRes"),
    CHOOSE_PHOTO("choosePhoto"),
    GET_NET_STATE("getNetState"),
    GOOGLE_LOGIN("googleLogin", GoogleMsgHandler.class),
    CREATE_GENERATOR_LINK("create_generator_link", ShareMsgHandler.class),
    CHECK_INSTALL_APP("checkInstallApp"),
    FRIEND_OFFLINE_INFO("friendOfflineInfo"),
    CSHARP_GET_NET_STATE("csharpGetNetState", CSharpGetNetStateHandler.class),
    CSHARP_GET_INSTALL_PERMISSION("requestInstall", CSharpGetInstallPermissionHandler.class),
    SAVE_LOCAL_ACCOUNT("saveLocalAccount", LocalAccountHandler.class),
    OPEN_SETTING("openSetting", OpenSettingHandler.class),
    GET_LOCATION("getLocation", GetLocationHandler.class),
    GET_PHONE_CONTACTS("getPhoneContacts", GetPhoneContactsHandler.class),
    HAS_PERMISSION("hasPermission", ReqPermissionHandler.class),
    REQ_PERMISSION("reqPermission", ReqPermissionHandler.class),
    SCAN_ALL_TYPE_FILE("scanAllTypeFile", ScanAllTypeFileHandle.class),
    HIDE_KEYBOARD("hideKeyboard");

    private Class handlerClass;
    private String msgType;

    public String getMsgType() {
        return this.msgType;
    }

    public IMsgHandler getHandler() {
        return MsgHandlerPool.getMsgHandler(this);
    }

    public Class getHandlerClass() {
        return this.handlerClass;
    }

    MsgType(String str, Class cls) {
        this.msgType = str;
        this.handlerClass = cls;
    }

    MsgType(String str) {
        this.msgType = str;
        this.handlerClass = CommonMsgHandler.class;
    }
}
