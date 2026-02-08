package com.gme.av.wrapper;

import android.content.Context;
import android.content.SharedPreferences;
import android.content.pm.ApplicationInfo;
import android.os.Build;
import com.facebook.internal.security.CertificateUtil;
import com.gme.TMG.ITMGContext;
import com.gme.av.net.NetInfo;
import com.gme.av.ptt.NetworkProvider;
import com.gme.av.ptt.PCMPlayer;
import com.gme.av.ptt.PttError;
import com.gme.av.ptt.PttListener;
import com.gme.av.ptt.Recorder;
import com.gme.av.ptt.TokenFetcher;
import com.gme.av.ptt.TraeJni;
import com.gme.av.sdk.GMELibLoader;
import com.gme.av.sdk.HttpParam;
import com.gme.av.signature.GenerateTestUserSig;
import com.gme.av.utils.CosFileTransfer;
import com.gme.av.utils.FileTransferUtils;
import com.gme.av.utils.QLog;
import com.gme.av.utils.S3FileTransfer;
import java.io.File;
import java.io.IOException;
import java.net.InetAddress;
import java.net.UnknownHostException;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

/* loaded from: classes.dex */
public class OpensdkGameWrapper implements Recorder.OnQQRecorderListener {
    private static final String TAG = "OpensdkGameWrapper";
    private static Context mContext;
    private static OpensdkGameWrapper mSelf;
    private long objPoint = 0;
    private PCMPlayer pcmPlayer;
    private Recorder recorder;

    public static native void OnCaptureData(byte[] bArr, int i, long j);

    public static native void OnCaptureDataOK(int i, long j);

    public static native void nativeHandleResponse(String str, int i, String str2, String str3, long j);

    public static native String nativetcping(String str);

    public native void nativeInitOpensdk(Context context, String str);

    public native void nativePlayRecordedFileCallback(int i, String str, long j);

    @Override // com.gme.av.ptt.Recorder.OnQQRecorderListener
    public void onBeginReceiveData() {
    }

    public OpensdkGameWrapper(Context context) {
        this.recorder = null;
        this.pcmPlayer = null;
        mContext = context;
        GMEJavaInstance.InitJavaEnv(context);
        Recorder recorder = new Recorder(context);
        this.recorder = recorder;
        recorder.setQQRecorderListener(this);
        this.pcmPlayer = new PCMPlayer();
        SharedPreferences.Editor editorEdit = context.getSharedPreferences("BuglySdkInfos", 0).edit();
        editorEdit.putString("9c06d3bb60", GMELibLoader.getGMEVersion());
        editorEdit.commit();
    }

    public Context getmContextCon() {
        return mContext;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0040 A[Catch: Exception -> 0x0047, TRY_LEAVE, TryCatch #0 {Exception -> 0x0047, blocks: (B:3:0x000b, B:5:0x0013, B:7:0x0019, B:9:0x0021, B:12:0x0039, B:13:0x0040), top: B:20:0x000b }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public int CheckMicPermission() {
        /*
            r7 = this;
            java.lang.String r0 = "GMEApplyForAudioRecord"
            java.lang.String r1 = "OpensdkGameWrapper"
            com.gme.TMG.ITMGContext$ITMG_RECORD_PERMISSION r2 = com.gme.TMG.ITMGContext.ITMG_RECORD_PERMISSION.ITMG_PERMISSION_GRANTED
            int r2 = r2.ordinal()
            r3 = 0
            java.lang.String r4 = "android.permission.RECORD_AUDIO"
            int r5 = android.os.Build.VERSION.SDK_INT     // Catch: java.lang.Exception -> L47
            r6 = 23
            if (r5 < r6) goto L40
            android.content.Context r5 = com.gme.av.wrapper.OpensdkGameWrapper.mContext     // Catch: java.lang.Exception -> L47
            boolean r6 = r5 instanceof android.app.Activity     // Catch: java.lang.Exception -> L47
            if (r6 == 0) goto L40
            android.app.Activity r5 = (android.app.Activity) r5     // Catch: java.lang.Exception -> L47
            int r6 = com.boke.sdk.core.c.f$$ExternalSyntheticApiModelOutline7.m(r5, r4)     // Catch: java.lang.Exception -> L47
            if (r6 == 0) goto L5c
            com.gme.TMG.ITMGContext$ITMG_RECORD_PERMISSION r2 = com.gme.TMG.ITMGContext.ITMG_RECORD_PERMISSION.ITMG_PERMISSION_Denied     // Catch: java.lang.Exception -> L47
            int r2 = r2.ordinal()     // Catch: java.lang.Exception -> L47
            android.content.Context r6 = com.gme.av.wrapper.OpensdkGameWrapper.mContext     // Catch: java.lang.Exception -> L47
            android.content.SharedPreferences r6 = r6.getSharedPreferences(r0, r3)     // Catch: java.lang.Exception -> L47
            int r0 = r6.getInt(r0, r3)     // Catch: java.lang.Exception -> L47
            boolean r4 = com.boke.sdk.core.c.f$$ExternalSyntheticApiModelOutline7.m322m(r5, r4)     // Catch: java.lang.Exception -> L47
            if (r4 != 0) goto L39
            if (r0 != 0) goto L5c
        L39:
            com.gme.TMG.ITMGContext$ITMG_RECORD_PERMISSION r0 = com.gme.TMG.ITMGContext.ITMG_RECORD_PERMISSION.ITMG_PERMISSION_NotDetermined     // Catch: java.lang.Exception -> L47
            int r2 = r0.ordinal()     // Catch: java.lang.Exception -> L47
            goto L5c
        L40:
            com.gme.TMG.ITMGContext$ITMG_RECORD_PERMISSION r0 = com.gme.TMG.ITMGContext.ITMG_RECORD_PERMISSION.ITMG_PERMISSION_NotDetermined     // Catch: java.lang.Exception -> L47
            int r2 = r0.ordinal()     // Catch: java.lang.Exception -> L47
            goto L5c
        L47:
            r0 = move-exception
            r0.printStackTrace()
            java.lang.String r0 = "CheckMicPermission retCode is: 3"
            java.lang.Object[] r2 = new java.lang.Object[r3]
            java.lang.String r0 = java.lang.String.format(r0, r2)
            com.gme.av.utils.QLog.e(r1, r0)
            com.gme.TMG.ITMGContext$ITMG_RECORD_PERMISSION r0 = com.gme.TMG.ITMGContext.ITMG_RECORD_PERMISSION.ITMG_PERMISSION_ERROR
            int r2 = r0.ordinal()
        L5c:
            java.lang.Integer r0 = java.lang.Integer.valueOf(r2)
            r4 = 1
            java.lang.Object[] r4 = new java.lang.Object[r4]
            r4[r3] = r0
            java.lang.String r0 = "CheckMicPermission retCode is: %d"
            java.lang.String r0 = java.lang.String.format(r0, r4)
            com.gme.av.utils.QLog.e(r1, r0)
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.gme.av.wrapper.OpensdkGameWrapper.CheckMicPermission():int");
    }

    public int CheckMic() {
        if (CheckMicPermission() != ITMGContext.ITMG_RECORD_PERMISSION.ITMG_PERMISSION_GRANTED.ordinal()) {
            return ITMGContext.ITMG_CHECK_MIC_STATUS.ITMG_CHECK_MIC_STATUS_NO_GRANTED.ordinal();
        }
        return ITMGContext.ITMG_CHECK_MIC_STATUS.ITMG_CHECK_MIC_STATUS_AVAILABLE.ordinal();
    }

    public int initOpensdk() {
        QLog.i(TAG, "initOpensdk start.");
        int iLoadSdkLibrary = loadSdkLibrary();
        if (iLoadSdkLibrary == 0 || iLoadSdkLibrary == 7015) {
            Context context = mContext;
            nativeInitOpensdk(context, getPhoneInfo(context));
            GMEAudioInterrupt.getInstance(mContext);
            GMEAudioInterrupt.initInterruptHandler();
            TraeJni.getInstance().initTRAE();
        }
        QLog.i(TAG, "initOpensdk end. ret:" + iLoadSdkLibrary);
        return iLoadSdkLibrary;
    }

    public static int loadSdkLibrary() {
        return GMELibLoader.loadSdkLibrary(mContext);
    }

    private String getPhoneInfo(Context context) {
        String str = ((((((((((((((("PRODUCT=" + Build.PRODUCT + ";") + "CPU_ABI=" + Build.CPU_ABI + ";") + "TAGS=" + Build.TAGS + ";") + "VERSION_CODES_BASE=1;") + "MODEL=" + Build.MODEL + ";") + "SDK=" + Build.VERSION.SDK_INT + ";") + "VERSION_RELEASE=" + Build.VERSION.RELEASE + ";") + "DEVICE=" + Build.DEVICE + ";") + "DISPLAY=" + Build.DISPLAY + ";") + "BRAND=" + Build.BRAND + ";") + "BOARD=" + Build.BOARD + ";") + "FINGERPRINT=" + Build.FINGERPRINT + ";") + "ID=" + Build.ID + ";") + "MANUFACTURER=" + Build.MANUFACTURER + ";") + "USER=" + Build.USER + ";") + "PROCESSORS=" + Runtime.getRuntime().availableProcessors() + ";";
        ApplicationInfo applicationInfo = context.getApplicationInfo();
        String str2 = (((((str + "DATADIR=" + applicationInfo.dataDir + ";") + "LIBDIR=" + applicationInfo.nativeLibraryDir + ";") + "HW_AVC_ENC=0;") + "HW_AVC_DEC=0;") + "HW_HEVC_DEC=0;") + "HW_HEVC_ENC=0;";
        QLog.i(TAG, "getPhoneInfo=" + str2);
        return str2;
    }

    public int playRecordedFile(String str, final long j) {
        QLog.i(TAG, "playRecordedFile|filePath=" + str);
        PttListener.PlayFileListener playFileListener = new PttListener.PlayFileListener() { // from class: com.gme.av.wrapper.OpensdkGameWrapper.1
            @Override // com.gme.av.ptt.PttListener.PlayFileListener
            public void onCompleted(int i, String str2) {
                if (str2 == null) {
                    str2 = "";
                }
                QLog.i(OpensdkGameWrapper.TAG, String.format("playRecordedFile|onCompleted| code=%d, filePath=%s", Integer.valueOf(i), str2));
                OpensdkGameWrapper.this.nativePlayRecordedFileCallback(i, str2, j);
            }
        };
        try {
            this.pcmPlayer.initPCMPlayer();
            this.pcmPlayer.play(str, playFileListener);
            return 0;
        } catch (Exception e) {
            QLog.i(TAG, "play recording failed! e = " + e);
            playFileListener.onCompleted(PttError.PLAYER_INIT_ERROR, null);
            return 0;
        }
    }

    public int stopPlayFile() {
        QLog.i(TAG, "stopPlayFile.");
        this.pcmPlayer.stop();
        return 0;
    }

    public int getPlayingLevel() {
        return this.pcmPlayer.playLevel;
    }

    public int setPlayingGain(int i) {
        this.pcmPlayer.playGain = i;
        return i;
    }

    public boolean PathFileExit(String str) {
        try {
            return new File(str).exists();
        } catch (Exception unused) {
            return false;
        }
    }

    public boolean deleteFile(String str) {
        File file;
        try {
            file = new File(str);
        } catch (Exception unused) {
        }
        if (file.exists() && file.isFile()) {
            if (file.delete()) {
                System.out.println("delete file failed" + str + "    success");
                return true;
            }
            QLog.e(TAG, "delete file failed" + str);
            return false;
        }
        QLog.e(TAG, "delete file failed：" + str + "does not exit！");
        return false;
    }

    public String getDeviceInfo() {
        String str = Build.MODEL + "_" + Build.VERSION.SDK + "_" + NetworkProvider.getNetTypeName(mContext);
        QLog.i(TAG, String.format("getDeviceInfo | info=%s", str));
        return str;
    }

    public String getDeviceType() {
        return Build.MODEL;
    }

    public String getSystemVersion() {
        return Build.VERSION.RELEASE;
    }

    public void PostTextToURL(final String str, String str2, final String str3, final long j) {
        QLog.e(TAG, "uploadRecordedFile|strURL= " + str + "PostData:" + str2 + "strRequestUserData:" + str3);
        TokenFetcher.getInstance().httpRequest(str, str2, new TokenFetcher.HttpRequestListener() { // from class: com.gme.av.wrapper.OpensdkGameWrapper.2
            @Override // com.gme.av.ptt.TokenFetcher.HttpRequestListener
            public void onCompleted(int i, String str4, Object obj) {
                OpensdkGameWrapper.nativeHandleResponse(str3, i, str, str4, j);
            }
        }, str3);
    }

    public void UploadFileToCos(final String str, String str2, String str3, final String str4, final long j) {
        QLog.e(TAG, "uploadRecordedFile|strURL= " + str + "strFilePath:" + str2 + "strToken:" + str3);
        CosFileTransfer.uploadFile(str2, str, str3, 20971520, null, new FileTransferUtils.UploadFileListener() { // from class: com.gme.av.wrapper.OpensdkGameWrapper.3
            @Override // com.gme.av.utils.FileTransferUtils.UploadFileListener
            public void onCompleted(int i, String str5, Object obj) {
                OpensdkGameWrapper.nativeHandleResponse(str4, i, str, str5, j);
            }
        });
    }

    public void DownloadFileFromCos(final String str, final String str2, String str3, final String str4, final long j) {
        QLog.i(TAG, "DownloadFileFromCos|strURL= " + str + "strFilePath:" + str2 + "strToken:" + str3 + "strRequestUserData:" + str4);
        CosFileTransfer.downloadFile(str, str2, str3, null, new FileTransferUtils.DownloadFileListener() { // from class: com.gme.av.wrapper.OpensdkGameWrapper.4
            @Override // com.gme.av.utils.FileTransferUtils.DownloadFileListener
            public void onCompleted(int i, Object obj) {
                OpensdkGameWrapper.nativeHandleResponse(str4, i, str, str2, j);
            }
        });
    }

    public void UploadFileToS3(final String str, String str2, HttpParam httpParam, final String str3, final long j) {
        QLog.i(TAG, "UploadFileToS3|strURL= " + str + "strFilePath:" + str2 + "strToken:" + httpParam.signature + "strRequestUserData:" + str3);
        S3FileTransfer.uploadFile(str2, str, httpParam, null, new FileTransferUtils.UploadFileListener() { // from class: com.gme.av.wrapper.OpensdkGameWrapper.5
            @Override // com.gme.av.utils.FileTransferUtils.UploadFileListener
            public void onCompleted(int i, String str4, Object obj) {
                OpensdkGameWrapper.nativeHandleResponse(str3, i, str, str4, j);
            }
        });
    }

    public void DownloadFileFromS3(final String str, final String str2, HttpParam httpParam, final String str3, final long j) {
        QLog.i(TAG, "DownloadFileFromS3|strURL= " + str + "strFilePath:" + str2 + "strToken:" + httpParam.signature + "strRequestUserData:" + str3);
        S3FileTransfer.downloadFile(str, str2, httpParam, null, new FileTransferUtils.DownloadFileListener() { // from class: com.gme.av.wrapper.OpensdkGameWrapper.6
            @Override // com.gme.av.utils.FileTransferUtils.DownloadFileListener
            public void onCompleted(int i, Object obj) {
                OpensdkGameWrapper.nativeHandleResponse(str3, i, str, str2, j);
            }
        });
    }

    public void PostStreamAudioData(final String str, byte[] bArr, boolean z, final String str2, final long j) {
        QLog.e(TAG, "PostStreamAudioData|strURL= " + str + "end:" + (z ? 1 : 0) + "strRequestUserData:" + str2);
        TokenFetcher.getInstance().httpRequestWithBody(str, bArr, z ? 1 : 0, new TokenFetcher.HttpRequestListener() { // from class: com.gme.av.wrapper.OpensdkGameWrapper.7
            @Override // com.gme.av.ptt.TokenFetcher.HttpRequestListener
            public void onCompleted(int i, String str3, Object obj) {
                OpensdkGameWrapper.nativeHandleResponse(str2, i, str, str3, j);
            }
        }, str2);
    }

    public int setRecordingGain(int i) {
        this.recorder.recordGain = i;
        return i;
    }

    public int getRecordingLevel() {
        return this.recorder.recordLevel;
    }

    public void SetStreamingRecTimeOut(int i) {
        TokenFetcher.getInstance().SetStreamingRecTimeOut(i);
    }

    public void stopRecording() {
        this.recorder.stop();
    }

    public int startRecord(long j) {
        this.objPoint = j;
        if (!this.recorder.initRecording()) {
            return 4099;
        }
        this.recorder.start();
        return 0;
    }

    public static String GenerateUUID() {
        return UUID.randomUUID().toString();
    }

    public static void DoNetDiagnose(String str, String str2) throws InterruptedException, IOException {
        ArrayList arrayList = new ArrayList();
        arrayList.add("SSONetDiagnose start: " + str);
        arrayList.add(str2);
        OutPutDNSServers(arrayList);
        DoDNSResolution(str, arrayList);
        if (arrayList.size() > 0) {
            for (int i = 0; i < arrayList.size(); i++) {
                QLog.e("GMENetDiagnoseHelper |", (String) arrayList.get(i));
            }
        }
    }

    public static byte[] turnPCM2SILE(byte[] bArr) {
        return TraeJni.getInstance().turnSilk(bArr, bArr.length);
    }

    public static void OutPutDNSServers(ArrayList<String> arrayList) throws InterruptedException, IOException {
        List<String> dNSServers = NetInfo.getDNSServers();
        if (dNSServers == null || dNSServers.size() <= 0) {
            return;
        }
        for (int i = 0; i < dNSServers.size(); i++) {
            String str = dNSServers.get(i);
            if (str.contains(".")) {
                arrayList.add("#" + (i + 1) + ". IPv4 DNS ip:" + str);
            } else if (str.contains(CertificateUtil.DELIMITER)) {
                arrayList.add("#" + (i + 1) + ". IPv6 DNS ip:" + str);
            } else {
                arrayList.add("#" + (i + 1) + ".  DNS ip:" + str);
            }
        }
    }

    public static String base64EncodeUrl(String str, String str2) {
        GenerateTestUserSig.setSecretkey(str2);
        return GenerateTestUserSig.genTestUserSig(str);
    }

    public static void DoInterfaceTrace(String str) throws InterruptedException, IOException {
        ArrayList arrayList = new ArrayList();
        arrayList.add("InterfaceTrace start: ");
        NetInfo.tracerout(str, arrayList);
        if (arrayList.size() > 0) {
            for (int i = 0; i < arrayList.size(); i++) {
                QLog.e("GMENetDiagnoseHelper targetIP:  ", str + "  |" + ((String) arrayList.get(i)));
            }
        }
    }

    public static void DoDNSResolution(String str, ArrayList<String> arrayList) throws UnknownHostException {
        try {
            long jCurrentTimeMillis = System.currentTimeMillis();
            InetAddress[] allByName = InetAddress.getAllByName(str);
            arrayList.add("DNS resolution cost :  " + (System.currentTimeMillis() - jCurrentTimeMillis) + "  ms");
            int i = 0;
            while (i < allByName.length) {
                if (i == 0) {
                    StringBuilder sb = new StringBuilder();
                    sb.append("DNS resolution url name : ");
                    sb.append(allByName[i].getHostName() == null ? " " : allByName[i].getHostName());
                    arrayList.add(sb.toString());
                }
                String hostAddress = allByName[i].getHostAddress();
                if (hostAddress == null) {
                    return;
                }
                StringBuilder sb2 = new StringBuilder();
                sb2.append("DNS resolution ip-");
                i++;
                sb2.append(i);
                sb2.append(": ");
                sb2.append(hostAddress);
                arrayList.add(sb2.toString());
                NetInfo.tracerout(hostAddress, arrayList);
                arrayList.add(nativetcping(hostAddress));
            }
        } catch (Exception e) {
            arrayList.add("DNS resolution failed" + e.toString());
        }
    }

    @Override // com.gme.av.ptt.Recorder.OnQQRecorderListener
    public void onReceiveRecordData(byte[] bArr) {
        OnCaptureData(bArr, bArr.length, this.objPoint);
    }

    @Override // com.gme.av.ptt.Recorder.OnQQRecorderListener
    public void onRecorderFailed(String str, int i) {
        QLog.i(TAG, "on recorder failed! reason = " + i);
        OnCaptureDataOK(i == 3 ? PttError.RECORDER_MIC_PERMISSION_ERROR : i == 2 ? PttError.RECORDER_OPENFILE_ERROR : i == 4 ? 4098 : i == 1 ? 4099 : i == 5 ? PttError.RECORDER_VOICE_RECORD_TOO_SHORT : 0, this.objPoint);
    }

    @Override // com.gme.av.ptt.Recorder.OnQQRecorderListener
    public void onRecorderPrepare(String str) {
        QLog.i(TAG, "on recorder prepare : path = " + str);
    }

    @Override // com.gme.av.ptt.Recorder.OnQQRecorderListener
    public void onRecorderStart() {
        QLog.i(TAG, "on recorder start!");
    }

    @Override // com.gme.av.ptt.Recorder.OnQQRecorderListener
    public void onRecorderEnd() {
        QLog.i(TAG, "on recorder end!");
        OnCaptureDataOK(0, this.objPoint);
    }

    @Override // com.gme.av.ptt.Recorder.OnQQRecorderListener
    public void onRecorderError(String str, String str2) {
        QLog.i(TAG, "on recorder error : path = " + str + " , reason = " + str2);
        OnCaptureDataOK(PttError.RECORDER_OPENFILE_ERROR, this.objPoint);
    }

    @Override // com.gme.av.ptt.Recorder.OnQQRecorderListener
    public void onRecorderAbnormal(int i) {
        QLog.i(TAG, "on recorder abnormal!");
        OnCaptureDataOK(4100, this.objPoint);
    }
}
