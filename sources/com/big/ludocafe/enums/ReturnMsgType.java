package com.big.ludocafe.enums;

/* loaded from: classes.dex */
public enum ReturnMsgType {
    RETURN_FUNCTION_NORMAL("NormalCallBack"),
    RETURN_FUNCTION_RESUME("OnReceiveResume"),
    PHONE_NET_STATE("phoneNetState"),
    HANDLE_DEEPLINK_PARAMS("handleDeepLinkParams"),
    IRONSOURCE_ADVERT_CALLBACK("IronSourceAdvertCallback");

    public String msgType;

    public String getMsgType() {
        return this.msgType;
    }

    ReturnMsgType(String str) {
        this.msgType = str;
    }
}
