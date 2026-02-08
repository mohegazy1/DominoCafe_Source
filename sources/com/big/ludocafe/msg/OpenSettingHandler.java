package com.big.ludocafe.msg;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Build;
import android.util.Log;
import androidx.core.app.ActivityCompat;
import com.big.ludocafe.MainActivity;
import com.big.ludocafe.enums.MsgType;
import com.facebook.share.internal.ShareConstants;
import org.json.JSONObject;

/* loaded from: classes.dex */
public class OpenSettingHandler implements IMsgHandler {
    public static final int NOTICE_PERMISSION = 10087;

    public static void onRequestPermissionsResult(int i, String[] strArr, int[] iArr) {
    }

    @Override // com.big.ludocafe.interfaces.IPoolItem
    public void reset() {
    }

    @Override // com.big.ludocafe.msg.IMsgHandler
    public void handleMsg(MsgType msgType, String str) {
        try {
            String strOptString = new JSONObject(str).optString(ShareConstants.MEDIA_TYPE);
            Log.e("Unity", "OpenSettingHandler->" + str);
            if (strOptString.equals("self")) {
                Intent intent = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
                intent.setData(Uri.fromParts("package", MainActivity.getInstance().getPackageName(), null));
                MainActivity.getInstance().startActivity(intent);
            } else if (!strOptString.startsWith("push")) {
                MainActivity.getInstance().startActivity(new Intent(strOptString));
            } else if (Build.VERSION.SDK_INT >= 33 && ActivityCompat.checkSelfPermission(MainActivity.getInstance(), "android.permission.POST_NOTIFICATIONS") == -1) {
                if (ActivityCompat.shouldShowRequestPermissionRationale(MainActivity.getInstance(), "android.permission.POST_NOTIFICATIONS")) {
                    ActivityCompat.requestPermissions(MainActivity.getInstance(), new String[]{"android.permission.POST_NOTIFICATIONS"}, NOTICE_PERMISSION);
                } else {
                    enableNotification(MainActivity.getInstance());
                }
            }
        } catch (Exception unused) {
        }
    }

    public static void enableNotification(Context context) {
        try {
            Intent intent = new Intent();
            intent.setAction("android.settings.APP_NOTIFICATION_SETTINGS");
            intent.putExtra("android.provider.extra.APP_PACKAGE", context.getPackageName());
            intent.putExtra("android.provider.extra.CHANNEL_ID", context.getApplicationInfo().uid);
            intent.putExtra("app_package", context.getPackageName());
            intent.putExtra("app_uid", context.getApplicationInfo().uid);
            context.startActivity(intent);
        } catch (Exception e) {
            e.printStackTrace();
            Intent intent2 = new Intent();
            intent2.setAction("android.settings.APPLICATION_DETAILS_SETTINGS");
            intent2.setData(Uri.fromParts("package", context.getPackageName(), null));
            context.startActivity(intent2);
        }
    }
}
