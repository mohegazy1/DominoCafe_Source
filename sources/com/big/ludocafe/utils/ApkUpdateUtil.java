package com.big.ludocafe.utils;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import androidx.core.content.FileProvider;
import com.big.ludocafe.JavaBridge;
import com.big.ludocafe.MainActivity;
import com.big.ludocafe.enums.LogType;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import org.json.JSONException;

/* loaded from: classes.dex */
public class ApkUpdateUtil {
    public static final int REQUEST_INSTALL_PERMISSION = 39321;
    public static final String fileName = "/DominoCafe.apk";
    private static String needUpdateUrl;
    private static String TAG = LogType.TAG.getTypeValue();
    private static int ApkSize = 0;

    public static void checkOldApkFiles() {
        try {
            File apkFile = getApkFile();
            if (apkFile.exists()) {
                Tools.deleteFile(apkFile.getAbsolutePath());
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static boolean checkInstallPermission() {
        if (Build.VERSION.SDK_INT < 26 || isHasInstallPermissionWithO(MainActivity.getInstance())) {
            return true;
        }
        return startInstallPermissionSettingActivity(MainActivity.getInstance());
    }

    private static boolean startInstallPermissionSettingActivity(Context context) {
        if (context == null) {
            return true;
        }
        MainActivity.getInstance().startActivityForResult(new Intent("android.settings.MANAGE_UNKNOWN_APP_SOURCES", Uri.parse("package:" + MainActivity.getInstance().getPackageName())), REQUEST_INSTALL_PERMISSION);
        return false;
    }

    public static void onActivityResult(int i, int i2, Intent intent) {
        if (i != 39321) {
            return;
        }
        Log.d(TAG, "onActivityResult() called with: requestCode = [" + i + "], resultCode = [" + i2 + "], data = [" + intent + "]");
        if (i2 == -1) {
            JavaBridge.sendMsgToEngine("csharpInstallPermission", "1");
        } else {
            JavaBridge.sendMsgToEngine("csharpInstallPermission", "0");
        }
    }

    private static boolean isHasInstallPermissionWithO(Context context) {
        if (context == null) {
            return false;
        }
        return context.getPackageManager().canRequestPackageInstalls();
    }

    private static void doUpdateApk() {
        try {
            final File apkFile = getApkFile();
            if (apkFile != null && apkFile.exists()) {
                checkOldApkFiles();
            }
            new Thread(new Runnable() { // from class: com.big.ludocafe.utils.ApkUpdateUtil$$ExternalSyntheticLambda1
                @Override // java.lang.Runnable
                public final void run() throws IOException {
                    ApkUpdateUtil.lambda$doUpdateApk$0(apkFile);
                }
            }).start();
        } catch (Exception unused) {
        }
    }

    static /* synthetic */ void lambda$doUpdateApk$0(File file) throws IOException {
        try {
            final long jCurrentTimeMillis = System.currentTimeMillis();
            HttpURLConnection httpURLConnection = (HttpURLConnection) new URL(needUpdateUrl).openConnection();
            httpURLConnection.setConnectTimeout(300000);
            httpURLConnection.setReadTimeout(300000);
            httpURLConnection.connect();
            int responseCode = httpURLConnection.getResponseCode();
            Log.e(TAG, " responseCode " + responseCode);
            String str = TAG;
            StringBuilder sb = new StringBuilder(" 下载正常 ");
            sb.append(Boolean.toString(responseCode == 200));
            Log.e(str, sb.toString());
            if (responseCode == 200) {
                InputStream inputStream = httpURLConnection.getInputStream();
                FileOutputStream fileOutputStream = new FileOutputStream(file);
                ApkSize = httpURLConnection.getContentLength();
                byte[] bArr = new byte[1024];
                long jCurrentTimeMillis2 = 0;
                int i = 0;
                while (true) {
                    int i2 = inputStream.read(bArr);
                    if (i2 == -1) {
                        break;
                    }
                    fileOutputStream.write(bArr, 0, i2);
                    i += i2;
                    if (System.currentTimeMillis() - jCurrentTimeMillis2 > 1000) {
                        jCurrentTimeMillis2 = System.currentTimeMillis();
                        Log.e(TAG, " downloading progress = " + i);
                        sendDownLoadProgress(ApkSize, i);
                    }
                }
                fileOutputStream.close();
                inputStream.close();
            }
            httpURLConnection.disconnect();
            final long jCurrentTimeMillis3 = System.currentTimeMillis();
            Log.e(TAG, "--------------下载完成-------------" + (jCurrentTimeMillis3 - jCurrentTimeMillis));
            new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: com.big.ludocafe.utils.ApkUpdateUtil.1
                @Override // java.lang.Runnable
                public void run() {
                    Log.e(ApkUpdateUtil.TAG, "--------------完成-------------" + (jCurrentTimeMillis3 - jCurrentTimeMillis));
                    Log.e(ApkUpdateUtil.TAG, "下载完成，耗时：" + (jCurrentTimeMillis3 - jCurrentTimeMillis));
                }
            });
            installApp();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static void updateApk(String str) {
        needUpdateUrl = str;
        if (checkInstallPermission()) {
            doUpdateApk();
        } else {
            Log.e("Error", "not permission");
        }
    }

    private static File getApkFile() {
        return new File(MainActivity.getInstance().getExternalFilesDir(null), fileName);
    }

    private static void installApp() {
        try {
            Intent intent = new Intent("android.intent.action.VIEW");
            File apkFile = getApkFile();
            intent.setFlags(268435456);
            if (Build.VERSION.SDK_INT >= 24) {
                if (!apkFile.exists()) {
                    Log.e(TAG, "apk file not found!!!");
                    return;
                }
                Log.e(TAG, "apk file found!!!  START INSTALL");
                intent.addFlags(1);
                intent.setDataAndType(FileProvider.getUriForFile(MainActivity.getInstance(), MainActivity.getInstance().getPackageName() + ".fileprovider", apkFile), "application/vnd.android.package-archive");
            } else {
                intent.setDataAndType(Uri.fromFile(apkFile), "application/vnd.android.package-archive");
            }
            MainActivity.getInstance().startActivity(intent);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private static void sendDownLoadProgress(int i, int i2) throws JSONException {
        JavaBridge.sendMsgToEngine("DownloadProgress", String.format("%d-%d", Integer.valueOf(i), Integer.valueOf(i2)));
    }
}
