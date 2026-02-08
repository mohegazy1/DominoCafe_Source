package com.big.ludocafe.services;

import android.app.NotificationManager;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.util.Log;
import com.big.ludocafe.utils.NotificationUtil;
import com.facebook.appevents.internal.ViewHierarchyConstants;
import com.google.firebase.messaging.FirebaseMessagingService;
import com.google.firebase.messaging.RemoteMessage;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONException;

/* loaded from: classes.dex */
public class MyFirebaseMessagingService extends FirebaseMessagingService {
    private static NotificationManager mNotificationManager;
    private static List<PushMessageBean> notifyList;

    @Override // com.google.firebase.messaging.FirebaseMessagingService
    public void onNewToken(String str) {
        Log.e("MessagingService ", "Refreshed token: " + str);
        NotificationUtil.flashPushToken(str);
    }

    @Override // com.google.firebase.messaging.FirebaseMessagingService
    public void onMessageReceived(RemoteMessage remoteMessage) throws JSONException {
        Log.e("onMessageReceived", "From: " + remoteMessage.getFrom());
        if (remoteMessage.getData().size() > 0) {
            Log.e("onMessageReceived", "Message data payload: " + remoteMessage.getData());
        }
        String body = remoteMessage.getNotification() != null ? remoteMessage.getNotification().getBody() : "";
        Log.e("onMessageReceived", "Message Notification Body: " + body);
        Log.e("onMessageReceived", "Message data text: " + remoteMessage.getData().get(ViewHierarchyConstants.TEXT_KEY));
        if ("".equals(body)) {
            body = remoteMessage.getData().get(ViewHierarchyConstants.TEXT_KEY);
        }
        String str = remoteMessage.getData().get("data");
        sendNotificationExtra(body, str != null ? str : "");
    }

    private void sendNotification(String str) throws JSONException {
        sendNotificationExtra(str, "");
    }

    /* JADX WARN: Can't wrap try/catch for region: R(7:(11:10|(1:12)(1:13)|90|14|(1:16)|102|21|22|98|23|24)(1:19)|102|21|22|98|23|24) */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private void sendNotificationExtra(java.lang.String r21, java.lang.String r22) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 618
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.big.ludocafe.services.MyFirebaseMessagingService.sendNotificationExtra(java.lang.String, java.lang.String):void");
    }

    private Bitmap LoadImage(String str) throws IOException {
        try {
            HttpURLConnection httpURLConnection = (HttpURLConnection) new URL(str).openConnection();
            httpURLConnection.setConnectTimeout(5000);
            httpURLConnection.setRequestMethod("GET");
            InputStream inputStream = httpURLConnection.getInputStream();
            if (httpURLConnection.getResponseCode() != 200) {
                return null;
            }
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            byte[] bArr = new byte[1024];
            while (true) {
                int i = inputStream.read(bArr);
                if (i != -1) {
                    byteArrayOutputStream.write(bArr, 0, i);
                } else {
                    byteArrayOutputStream.close();
                    inputStream.close();
                    byte[] byteArray = byteArrayOutputStream.toByteArray();
                    return BitmapFactory.decodeByteArray(byteArray, 0, byteArray.length);
                }
            }
        } catch (IOException e) {
            e.printStackTrace();
            return null;
        }
    }

    private void saveNotification(PushMessageBean pushMessageBean) {
        if (notifyList == null) {
            notifyList = new ArrayList();
        }
        notifyList.add(pushMessageBean);
    }

    public static synchronized void cleanMsgNotify() {
        List<PushMessageBean> list;
        if (mNotificationManager != null && (list = notifyList) != null && list.size() != 0) {
            for (int size = notifyList.size() - 1; size >= 0; size--) {
                mNotificationManager.cancel(notifyList.get(size).getNotifyId());
                notifyList.remove(size);
            }
        }
    }
}
