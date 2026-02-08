package com.gme.av.ptt;

import com.gme.av.ptt.PttListener;
import com.gme.av.utils.QLog;
import java.io.File;
import java.util.Map;

/* loaded from: classes.dex */
public class FileTransfer {
    public static final String TAG = "FileTransfer";
    private static FileTransfer s_instance;

    public interface GetSignListener {
        void onGetSignCompleted(int i, String str, String str2);
    }

    public static FileTransfer getInstance() {
        FileTransfer fileTransfer;
        synchronized (FileTransfer.class) {
            if (s_instance == null) {
                s_instance = new FileTransfer();
            }
            fileTransfer = s_instance;
        }
        return fileTransfer;
    }

    private FileTransfer() {
    }

    public void uploadFile(final String str, final String str2, final String str3, final int i, final PttListener.UploadFileListener uploadFileListener) {
        final long jCurrentTimeMillis = System.currentTimeMillis();
        new Thread(new Runnable() { // from class: com.gme.av.ptt.FileTransfer.1
            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Removed duplicated region for block: B:110:? A[RETURN, SYNTHETIC] */
            /* JADX WARN: Removed duplicated region for block: B:90:0x027c  */
            /* JADX WARN: Removed duplicated region for block: B:93:0x0283  */
            /* JADX WARN: Removed duplicated region for block: B:95:0x0271 A[EXC_TOP_SPLITTER, SYNTHETIC] */
            /* JADX WARN: Removed duplicated region for block: B:97:0x0266 A[EXC_TOP_SPLITTER, SYNTHETIC] */
            /* JADX WARN: Removed duplicated region for block: B:99:0x025b A[EXC_TOP_SPLITTER, SYNTHETIC] */
            /* JADX WARN: Type inference failed for: r12v0 */
            /* JADX WARN: Type inference failed for: r12v1 */
            /* JADX WARN: Type inference failed for: r12v10 */
            /* JADX WARN: Type inference failed for: r12v16, types: [java.io.DataOutputStream, java.io.OutputStream] */
            /* JADX WARN: Type inference failed for: r12v2 */
            /* JADX WARN: Type inference failed for: r12v3 */
            /* JADX WARN: Type inference failed for: r12v5 */
            /* JADX WARN: Type inference failed for: r12v7 */
            /* JADX WARN: Type inference failed for: r12v8 */
            /* JADX WARN: Type inference failed for: r12v9 */
            @Override // java.lang.Runnable
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public void run() throws org.json.JSONException, java.io.IOException {
                /*
                    Method dump skipped, instructions count: 663
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: com.gme.av.ptt.FileTransfer.AnonymousClass1.run():void");
            }
        }).start();
    }

    public void downloadFile(final String str, final String str2, final String str3, final PttListener.DownloadFileListener downloadFileListener) {
        final long jCurrentTimeMillis = System.currentTimeMillis();
        new Thread(new Runnable() { // from class: com.gme.av.ptt.FileTransfer.2
            /* JADX WARN: Removed duplicated region for block: B:74:0x0147  */
            /* JADX WARN: Removed duplicated region for block: B:77:0x014e  */
            /* JADX WARN: Removed duplicated region for block: B:79:0x0133 A[EXC_TOP_SPLITTER, SYNTHETIC] */
            /* JADX WARN: Removed duplicated region for block: B:85:0x013d A[EXC_TOP_SPLITTER, SYNTHETIC] */
            /* JADX WARN: Removed duplicated region for block: B:93:? A[RETURN, SYNTHETIC] */
            @Override // java.lang.Runnable
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public void run() throws java.io.IOException {
                /*
                    Method dump skipped, instructions count: 353
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: com.gme.av.ptt.FileTransfer.AnonymousClass2.run():void");
            }
        }).start();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public File openFile(String str) {
        if (str == null || str.equals("")) {
            QLog.i(TAG, "checkFile| filePath == null.");
            return null;
        }
        File file = new File(str);
        if (file.exists()) {
            return file;
        }
        QLog.i(TAG, "checkFile| filePath is not exist. path=" + str);
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public String getParamString(Map<String, String> map, String str) {
        String str2 = "";
        if (map != null) {
            for (Map.Entry<String, String> entry : map.entrySet()) {
                str2 = ((str2 + "--" + str + "\r\n") + "Content-Disposition: form-data; name=\"" + entry.getKey() + "\"\r\n\r\n") + entry.getValue() + "\r\n";
            }
        }
        return str2;
    }

    public void applyMessageKey(String str, String str2, String str3, String str4) {
        QLog.i(TAG, String.format("applyMessageKey| appid=%s, bucket=%s, region=%s, sign=%s", str, str2, str3, str4));
    }
}
