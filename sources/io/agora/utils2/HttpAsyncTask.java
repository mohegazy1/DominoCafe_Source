package io.agora.utils2;

import android.os.AsyncTask;
import java.util.Map;

/* loaded from: classes2.dex */
class HttpAsyncTask extends AsyncTask<HttpAsyncTaskParam, Void, Void> {
    private static final int RESPONSE_COMPLETED = 1;
    private static final int RESPONSE_COMPLETED_REASON_NONE = 0;
    private static final int RESPONSE_COMPLETED_REASON_OTHER_ERROR = 4;
    private static final int RESPONSE_COMPLETED_REASON_SOCKET_TIMEOUT = 3;
    private static final int RESPONSE_COMPLETED_REASON_SUCCESS = 1;
    private static final int RESPONSE_COMPLETED_REASON_UNKNOWN_HOST = 2;
    private static final int RESPONSE_ON_GOING = 0;
    private static final int SIZE_FOR_CALLBACK = 16384;
    private static final String TAG = "HttpAsyncTask";
    private long nativeHandle;

    public HttpAsyncTask(long nativeHandle) {
        this.nativeHandle = nativeHandle;
    }

    private static native int nativeNotifyResponse(long handle, int status, int isCompleted, int completedReason, byte[] body, int size, Map<String, String> headers);

    private int notifyNativeResponse(int status, int isCompleted, int completedReason, byte[] body, Map<String, String> headers) {
        return nativeNotifyResponse(this.nativeHandle, status, isCompleted, completedReason, body, body != null ? body.length : 0, headers);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* JADX WARN: Removed duplicated region for block: B:104:0x0210 A[Catch: Exception -> 0x022a, SocketTimeoutException -> 0x0240, UnknownHostException -> 0x0247, TRY_ENTER, TryCatch #9 {SocketTimeoutException -> 0x0240, UnknownHostException -> 0x0247, Exception -> 0x022a, blocks: (B:7:0x001d, B:9:0x0028, B:10:0x002e, B:12:0x0036, B:14:0x003a, B:15:0x0044, B:17:0x004a, B:18:0x0060, B:20:0x0064, B:22:0x006c, B:24:0x0070, B:26:0x0078, B:27:0x00ae, B:29:0x00b2, B:31:0x00ba, B:32:0x00c1, B:34:0x00d3, B:35:0x00dd, B:37:0x00e7, B:38:0x00ea, B:40:0x00ee, B:41:0x00ff, B:43:0x010e, B:44:0x0116, B:46:0x011c, B:54:0x013e, B:55:0x0142, B:57:0x015c, B:59:0x0160, B:62:0x0165, B:64:0x016b, B:107:0x021a, B:66:0x017d, B:92:0x01e8, B:104:0x0210, B:111:0x0226, B:112:0x0229, B:11:0x0031), top: B:129:0x001d }] */
    @Override // android.os.AsyncTask
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Void doInBackground(io.agora.utils2.HttpAsyncTaskParam... r22) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 600
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: io.agora.utils2.HttpAsyncTask.doInBackground(io.agora.utils2.HttpAsyncTaskParam[]):java.lang.Void");
    }
}
