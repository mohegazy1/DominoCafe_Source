package com.big.ludocafe.msg;

import androidx.core.view.MotionEventCompat;
import com.big.ludocafe.JavaBridge;
import com.big.ludocafe.MainActivity;
import com.big.ludocafe.enums.MsgType;
import com.big.ludocafe.receiver.NetWorkStateReceiver;
import com.big.ludocafe.utils.NotificationUtil;
import com.big.ludocafe.utils.PhotoChooser;
import com.big.ludocafe.utils.Tools;
import com.unity3d.player.UnityPlayer;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes.dex */
public class CommonMsgHandler implements IMsgHandler {
    @Override // com.big.ludocafe.interfaces.IPoolItem
    public void reset() {
    }

    /* renamed from: com.big.ludocafe.msg.CommonMsgHandler$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$com$big$ludocafe$enums$MsgType;

        static {
            int[] iArr = new int[MsgType.values().length];
            $SwitchMap$com$big$ludocafe$enums$MsgType = iArr;
            try {
                iArr[MsgType.ON_NORMAL_EVENT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$big$ludocafe$enums$MsgType[MsgType.EVENT_CHARGE_SEND.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$com$big$ludocafe$enums$MsgType[MsgType.GUEST_UPDATE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                $SwitchMap$com$big$ludocafe$enums$MsgType[MsgType.FB_LOGIN.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                $SwitchMap$com$big$ludocafe$enums$MsgType[MsgType.FB_USER_INFO.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                $SwitchMap$com$big$ludocafe$enums$MsgType[MsgType.GOOGLE_PAY.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                $SwitchMap$com$big$ludocafe$enums$MsgType[MsgType.GOOGLE_QUERY.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                $SwitchMap$com$big$ludocafe$enums$MsgType[MsgType.GOOGLE_CONSUME.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                $SwitchMap$com$big$ludocafe$enums$MsgType[MsgType.SET_CLIPBOARD.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                $SwitchMap$com$big$ludocafe$enums$MsgType[MsgType.SYSTEM_INFO.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                $SwitchMap$com$big$ludocafe$enums$MsgType[MsgType.RESTART.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                $SwitchMap$com$big$ludocafe$enums$MsgType[MsgType.GET_ENTRY_POINT_DATA.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                $SwitchMap$com$big$ludocafe$enums$MsgType[MsgType.JUMP_TO_MARKET.ordinal()] = 13;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                $SwitchMap$com$big$ludocafe$enums$MsgType[MsgType.DO_VIBRATOR.ordinal()] = 14;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                $SwitchMap$com$big$ludocafe$enums$MsgType[MsgType.OPEN_WEB.ordinal()] = 15;
            } catch (NoSuchFieldError unused15) {
            }
            try {
                $SwitchMap$com$big$ludocafe$enums$MsgType[MsgType.ADD_CALENDAR_EVENT.ordinal()] = 16;
            } catch (NoSuchFieldError unused16) {
            }
            try {
                $SwitchMap$com$big$ludocafe$enums$MsgType[MsgType.CLEAR_CACHE.ordinal()] = 17;
            } catch (NoSuchFieldError unused17) {
            }
            try {
                $SwitchMap$com$big$ludocafe$enums$MsgType[MsgType.QUERY_MONEY.ordinal()] = 18;
            } catch (NoSuchFieldError unused18) {
            }
            try {
                $SwitchMap$com$big$ludocafe$enums$MsgType[MsgType.GET_AF_STATUS.ordinal()] = 19;
            } catch (NoSuchFieldError unused19) {
            }
            try {
                $SwitchMap$com$big$ludocafe$enums$MsgType[MsgType.OPEN_REVIEW.ordinal()] = 20;
            } catch (NoSuchFieldError unused20) {
            }
            try {
                $SwitchMap$com$big$ludocafe$enums$MsgType[MsgType.GET_FB_PLAYER_SHARE.ordinal()] = 21;
            } catch (NoSuchFieldError unused21) {
            }
            try {
                $SwitchMap$com$big$ludocafe$enums$MsgType[MsgType.INIT_PLATFORM.ordinal()] = 22;
            } catch (NoSuchFieldError unused22) {
            }
            try {
                $SwitchMap$com$big$ludocafe$enums$MsgType[MsgType.EXIT_GAME.ordinal()] = 23;
            } catch (NoSuchFieldError unused23) {
            }
            try {
                $SwitchMap$com$big$ludocafe$enums$MsgType[MsgType.FRIEND_OFFLINE_INFO.ordinal()] = 24;
            } catch (NoSuchFieldError unused24) {
            }
            try {
                $SwitchMap$com$big$ludocafe$enums$MsgType[MsgType.HIDE_SPLASH.ordinal()] = 25;
            } catch (NoSuchFieldError unused25) {
            }
            try {
                $SwitchMap$com$big$ludocafe$enums$MsgType[MsgType.REPORT_ADD.ordinal()] = 26;
            } catch (NoSuchFieldError unused26) {
            }
            try {
                $SwitchMap$com$big$ludocafe$enums$MsgType[MsgType.CHOOSE_PHOTO.ordinal()] = 27;
            } catch (NoSuchFieldError unused27) {
            }
            try {
                $SwitchMap$com$big$ludocafe$enums$MsgType[MsgType.GET_NET_STATE.ordinal()] = 28;
            } catch (NoSuchFieldError unused28) {
            }
            try {
                $SwitchMap$com$big$ludocafe$enums$MsgType[MsgType.CHECK_INSTALL_APP.ordinal()] = 29;
            } catch (NoSuchFieldError unused29) {
            }
            try {
                $SwitchMap$com$big$ludocafe$enums$MsgType[MsgType.HIDE_KEYBOARD.ordinal()] = 30;
            } catch (NoSuchFieldError unused30) {
            }
        }
    }

    @Override // com.big.ludocafe.msg.IMsgHandler
    public void handleMsg(MsgType msgType, String str) throws Throwable {
        switch (AnonymousClass1.$SwitchMap$com$big$ludocafe$enums$MsgType[msgType.ordinal()]) {
            case 1:
                try {
                    JSONObject jSONObject = new JSONObject(str);
                    if (jSONObject.optString("data") != null) {
                        MainActivity.getInstance().onNormalEvent(jSONObject.optString("data"), str);
                        break;
                    }
                } catch (JSONException e) {
                    e.printStackTrace();
                }
                break;
            case 2:
                MainActivity.getInstance().onEventChargeHandler();
                break;
            case 3:
                Tools.setUserInfo(str);
                break;
            case 4:
                MainActivity.getInstance().getFb().login();
                break;
            case 5:
                MainActivity.getInstance().getFb().fbGetUserInfo();
                break;
            case 6:
                MainActivity.getInstance().getPlatform().pay(str);
                break;
            case 7:
                MainActivity.getInstance().getPlatform().queryPurchaseData();
                break;
            case 8:
                MainActivity.getInstance().getPlatform().consumeProduct();
                break;
            case 9:
                Tools.setClipboard(str);
                break;
            case 10:
                Tools.getSystemInfo(str);
                break;
            case 11:
                MainActivity.getInstance().restart();
                break;
            case 12:
                MainActivity.getInstance().getStartup().setHadGetEntryPointData(true);
                break;
            case 13:
                Tools.jumpToMarket();
                break;
            case 14:
                Tools.doVibrator(str);
                break;
            case 15:
                Tools.openWebPage(str);
                break;
            case 16:
                Tools.addCalendarEvent(str);
                break;
            case 17:
                Tools.clearCache();
                break;
            case 18:
                MainActivity.getInstance().getPlatform().querySkuDetail(str, 1);
                break;
            case 19:
                MainActivity.getInstance().getStartup().setCurrentState(1);
                MainActivity.getInstance().getStartup().sendStatus();
                break;
            case 20:
                MainActivity.getInstance().getPlatform().openReview();
                break;
            case 22:
                MainActivity.getInstance().postPlatformInfo(str);
                break;
            case 24:
                NotificationUtil.getAppLaunchParams();
                break;
            case 25:
                MainActivity.getInstance().hideSplash();
                try {
                    MainActivity.getInstance().createUdesk();
                    break;
                } catch (Exception e2) {
                    e2.printStackTrace();
                    return;
                }
            case 26:
                MainActivity.getInstance().reportAddRes(str);
                break;
            case 27:
                PhotoChooser.getInstance().startChoosePhoto(str);
                break;
            case MotionEventCompat.AXIS_RELATIVE_Y /* 28 */:
                MainActivity.getInstance().GetNetWorkReceiver();
                NetWorkStateReceiver.SendNetState();
                break;
            case 29:
                JSONObject jSONObject2 = new JSONObject();
                JSONObject jSONObject3 = new JSONObject();
                try {
                    JSONObject jSONObject4 = new JSONObject(str);
                    if (jSONObject4.optString("appName") != null) {
                        String strOptString = jSONObject4.optString("appName");
                        boolean zIsContainPackName = Tools.isContainPackName(strOptString);
                        jSONObject2.put("returnFunStr", JavaBridge.getReturnMsgType(MsgType.CHECK_INSTALL_APP));
                        jSONObject3.put("name", strOptString);
                        jSONObject3.put("isInstall", zIsContainPackName);
                        jSONObject2.put("data", jSONObject3);
                    }
                } catch (JSONException e3) {
                    e3.printStackTrace();
                }
                UnityPlayer.UnitySendMessage(JavaBridge.receiveObjStr, JavaBridge.receiveCsharpStr, jSONObject2.toString());
                break;
            case 30:
                MainActivity.getInstance().hideKeyboard();
                break;
        }
    }
}
