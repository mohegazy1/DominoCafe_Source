package com.gme.av.ptt;

/* loaded from: classes.dex */
public interface PttListener {

    public interface DownloadFileListener {
        void onCompleted(int i, String str, String str2, int i2, int i3);
    }

    public interface PlayFileListener {
        void onCompleted(int i, String str);
    }

    public interface RecordFileListener {
        void onCompleted(int i, String str);
    }

    public interface StreamingRecognitionListener {
        void onCompleted(int i, String str, String str2, String str3, int i2);
    }

    public interface UploadFileListener {
        void onCompleted(int i, String str, String str2, int i2, int i3);
    }

    public interface Voice2TextListener {
        void onCompleted(int i, String str, String str2, int i2);
    }
}
