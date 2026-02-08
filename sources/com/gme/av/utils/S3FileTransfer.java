package com.gme.av.utils;

import com.gme.av.sdk.HttpParam;
import com.gme.av.utils.FileTransferUtils;

/* loaded from: classes.dex */
public class S3FileTransfer {
    public static final String TAG = "S3FileTransfer";

    public static void uploadFile(final String str, final String str2, final HttpParam httpParam, final Object obj, final FileTransferUtils.UploadFileListener uploadFileListener) {
        new Thread(new Runnable() { // from class: com.gme.av.utils.S3FileTransfer.1
            /* JADX WARN: Removed duplicated region for block: B:56:0x015c  */
            /* JADX WARN: Removed duplicated region for block: B:59:0x0163  */
            /* JADX WARN: Removed duplicated region for block: B:61:0x014b A[EXC_TOP_SPLITTER, SYNTHETIC] */
            /* JADX WARN: Removed duplicated region for block: B:63:0x013a A[EXC_TOP_SPLITTER, SYNTHETIC] */
            /* JADX WARN: Removed duplicated region for block: B:74:? A[RETURN, SYNTHETIC] */
            @Override // java.lang.Runnable
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public void run() throws java.io.IOException {
                /*
                    Method dump skipped, instructions count: 361
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: com.gme.av.utils.S3FileTransfer.AnonymousClass1.run():void");
            }
        }).start();
    }

    public static void downloadFile(final String str, final String str2, final HttpParam httpParam, final Object obj, final FileTransferUtils.DownloadFileListener downloadFileListener) {
        new Thread(new Runnable() { // from class: com.gme.av.utils.S3FileTransfer.2
            /* JADX WARN: Removed duplicated region for block: B:69:0x0195  */
            /* JADX WARN: Removed duplicated region for block: B:72:0x019c  */
            /* JADX WARN: Removed duplicated region for block: B:75:0x0173 A[EXC_TOP_SPLITTER, SYNTHETIC] */
            /* JADX WARN: Removed duplicated region for block: B:79:0x0184 A[EXC_TOP_SPLITTER, SYNTHETIC] */
            /* JADX WARN: Removed duplicated region for block: B:85:? A[RETURN, SYNTHETIC] */
            @Override // java.lang.Runnable
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public void run() throws java.io.IOException {
                /*
                    Method dump skipped, instructions count: 418
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: com.gme.av.utils.S3FileTransfer.AnonymousClass2.run():void");
            }
        }).start();
    }
}
