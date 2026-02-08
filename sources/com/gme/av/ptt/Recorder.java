package com.gme.av.ptt;

import android.app.Activity;
import android.content.Context;
import android.content.SharedPreferences;
import android.media.AudioManager;
import android.media.AudioRecord;
import android.os.Build;
import android.os.SystemClock;
import android.util.Log;
import com.gme.av.utils.QLog;
import io.agora.base.internal.voiceengine.earmonitor.HardwareEarMonitorUtils;
import java.util.Arrays;

/* loaded from: classes.dex */
public class Recorder {
    private static final int ABNORMAL_NO_DATA = 0;
    private static final int AUDIO_FORMAT = 2;
    private static final int CHANNEL_CONFIG = 16;
    private static final int DEFAULT_FRAME_LENGTH_PER_READ = 800;
    private static final int DEFAULT_RECORDER_INIT_BUFFER_SIZE = 20480;
    private static final int FRAME_LENGTH_160 = 160;
    private static final int INVALID_VALUE = -1;
    private static final int SAMPLE_RATE_IN_HZ = 16000;
    private static final String TAG = "Recorder";
    public static final int VOLUME_STATE_INIT = 0;
    public static final int VOLUME_STATE_LOW = 1;
    public static final int VOLUME_STATE_NORMAL = 2;
    private static int weatherRequest;
    private Context context;
    private String deviceInfo;
    AudioManager mAudioManager;
    private int mAudioSource;
    private int mMode;
    private RingBuffer ringBuffer;
    AudioRecord mRecord = null;
    private int recorderInitBufSize = DEFAULT_RECORDER_INIT_BUFFER_SIZE;
    private int frameLengthPerRead = DEFAULT_FRAME_LENGTH_PER_READ;
    public int recordLevel = 0;
    public int recordGain = 100;
    private int MAX_NO_DATA_TIME_MS = 1000;
    private int MAX_RECORD_TIME = 59000;
    private int MIN_RECORD_TIME = 0;
    private long maxRecorderTime = 59000;
    public String pcmFilePath = null;
    private String DEVICE_VIVO = HardwareEarMonitorUtils.MANUFACTURER_VIVO;
    private String DEVICE_OPPO = HardwareEarMonitorUtils.MANUFACTURER_OPPO;
    private String DEVICE_BBK = "bbk";
    private String DEVICE_MEIZU = "meizu";
    private int IGNORE_DATA_FRAME_NORMAL = 10;
    private int IGNORE_DATA_FRAME_MEIZU = 15;
    private OnQQRecorderListener mListener = null;
    RecordThread recordThread = null;

    public interface OnQQRecorderListener {
        void onBeginReceiveData();

        void onReceiveRecordData(byte[] bArr);

        void onRecorderAbnormal(int i);

        void onRecorderEnd();

        void onRecorderError(String str, String str2);

        void onRecorderFailed(String str, int i);

        void onRecorderPrepare(String str);

        void onRecorderStart();
    }

    public interface RECORDER_FAILED_REASON {
        public static final int AudioRecordNotInit = 4;
        public static final int AudioTooShort = 5;
        public static final int CreateFileFailed = 2;
        public static final int InitAudioRecordError = 3;
        public static final int RecorderNotReady = 1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public native int nativeProcess(byte[] bArr, int i, int i2, int i3, int i4);

    public void setQQRecorderListener(OnQQRecorderListener onQQRecorderListener) {
        QLog.i(TAG, "setQQRecorderListener");
        if (onQQRecorderListener == null) {
            QLog.i(TAG, "setQQRecorderListener--> listener is null");
        } else {
            this.mListener = onQQRecorderListener;
        }
    }

    public void setMaxRecorderTime(int i) {
        int i2 = this.MAX_RECORD_TIME;
        if (i <= i2) {
            this.maxRecorderTime = i;
        } else {
            this.maxRecorderTime = i2;
        }
    }

    public Recorder(Context context) {
        this.mAudioManager = null;
        this.mMode = -1;
        this.mAudioSource = -1;
        this.deviceInfo = "";
        this.ringBuffer = null;
        this.context = context;
        this.mAudioManager = (AudioManager) context.getSystemService("audio");
        this.ringBuffer = new RingBuffer(6400);
        this.deviceInfo = Build.MANUFACTURER;
        QLog.i(TAG, "device info = " + this.deviceInfo);
        this.mMode = 0;
        this.mAudioSource = 0;
        QLog.i(TAG, "mMode = " + this.mMode + " | mAudioSource = " + this.mAudioSource + " | recorderBufSize = " + this.recorderInitBufSize + " | readLength = " + this.frameLengthPerRead);
    }

    private void initBufferSize(int i, int i2, int i3) {
        if (i != -1) {
            int minBufferSize = AudioRecord.getMinBufferSize(SAMPLE_RATE_IN_HZ, 16, 2);
            if (minBufferSize != -2 && minBufferSize != -1) {
                this.recorderInitBufSize = minBufferSize * i;
            }
        } else if (i2 != -1) {
            this.recorderInitBufSize = i2;
        }
        if (i3 != -1) {
            this.frameLengthPerRead = i3;
        }
    }

    public void start() {
        QLog.i(TAG, "QQRecord Start");
        if (this.recordThread == null) {
            this.recordThread = new RecordThread();
            TraeJni.getInstance().initTRAE();
            this.recordThread.start();
        } else {
            QLog.i(TAG, "Record :start --> Record is Not Ready");
            OnQQRecorderListener onQQRecorderListener = this.mListener;
            if (onQQRecorderListener != null) {
                onQQRecorderListener.onRecorderFailed("", 1);
            }
        }
    }

    public void stop() {
        QLog.i(TAG, "QQRecord Stop");
        RecordThread recordThread = this.recordThread;
        if (recordThread != null) {
            recordThread.isRunning = false;
        }
    }

    private void requestRecordPermission() {
        try {
            QLog.w(TAG, "requestRecordPermission");
            Context context = this.context;
            if (context != null) {
                SharedPreferences.Editor editorEdit = context.getSharedPreferences("GMEApplyForAudioRecord", 0).edit();
                editorEdit.putInt("GMEApplyForAudioRecord", 1);
                editorEdit.apply();
                if (weatherRequest != 0 || Build.VERSION.SDK_INT < 23) {
                    return;
                }
                Context context2 = this.context;
                if (context2 instanceof Activity) {
                    weatherRequest = 1;
                    Activity activity = (Activity) context2;
                    if (activity.checkSelfPermission("android.permission.RECORD_AUDIO") != 0) {
                        activity.requestPermissions(new String[]{"android.permission.RECORD_AUDIO"}, 101);
                    }
                }
            }
        } catch (Exception unused) {
            QLog.e(TAG, "requestPermissions error");
        }
    }

    public boolean initRecording() {
        requestRecordPermission();
        AudioRecord audioRecord = this.mRecord;
        if (audioRecord != null) {
            audioRecord.release();
            this.mRecord = null;
        }
        AudioManager audioManager = this.mAudioManager;
        QLog.i(TAG, "Record :startRecording | audio mode = " + (audioManager != null ? audioManager.getMode() : 0));
        if (this.mAudioManager != null && this.mMode != -1) {
            QLog.i(TAG, "Record :initRecording --> SetMode ,mode = " + this.mMode);
            this.mAudioManager.setMode(this.mMode);
        }
        if (this.mRecord == null) {
            QLog.i(TAG, "Record: new AudioRecord --> mAudioSource = " + this.mAudioSource + " ,SAMPLE_RATE_IN_HZ =16000 ,CHANNEL_CONFIG = 16 ,AUDIO_FORMAT =2 ,recorderInitBufSize = " + this.recorderInitBufSize);
            try {
                this.mRecord = new AudioRecord(this.mAudioSource, SAMPLE_RATE_IN_HZ, 16, 2, this.recorderInitBufSize);
            } catch (IllegalArgumentException e) {
                QLog.i(TAG, "Record : new AudioRecord Failed:" + Log.getStackTraceString(e), e);
                return false;
            }
        }
        if (this.mRecord.getState() == 1) {
            return true;
        }
        QLog.i(TAG, "Record State = " + this.mRecord.getState());
        AudioRecord audioRecord2 = this.mRecord;
        if (audioRecord2 != null) {
            audioRecord2.release();
        }
        this.mRecord = null;
        return false;
    }

    class RecordThread extends Thread {
        public volatile boolean isRunning = true;

        public RecordThread() {
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() throws Throwable {
            int i;
            StringBuilder sb;
            byte[] bArr;
            int length;
            QLog.i(Recorder.TAG, "RecordThread Start : " + this);
            try {
                if (Recorder.this.mListener != null) {
                    Recorder.this.mListener.onRecorderPrepare("");
                }
                bArr = new byte[Recorder.this.frameLengthPerRead];
            } catch (Exception e) {
                e = e;
                i = 0;
            } catch (Throwable th) {
                th = th;
                i = 0;
            }
            if (Recorder.this.mRecord != null) {
                Recorder.this.mRecord.startRecording();
                if (Recorder.this.mListener != null) {
                    Recorder.this.mListener.onRecorderStart();
                }
                long j = 0;
                long jElapsedRealtime = 0;
                long j2 = 0;
                boolean z = false;
                byte[] bArr2 = null;
                int i2 = 0;
                while (this.isRunning) {
                    try {
                        if (jElapsedRealtime != j && SystemClock.elapsedRealtime() - jElapsedRealtime > Recorder.this.MAX_NO_DATA_TIME_MS && !z) {
                            if (j2 == 0 && Recorder.this.mListener != null) {
                                Recorder.this.mListener.onRecorderAbnormal(0);
                                this.isRunning = false;
                            }
                            z = true;
                        }
                        if (bArr2 != null) {
                            length = bArr2.length;
                            System.arraycopy(bArr2, 0, bArr, 0, length);
                        } else {
                            length = 0;
                        }
                        int i3 = Recorder.this.mRecord.read(bArr, length, Recorder.this.frameLengthPerRead - length);
                        if (jElapsedRealtime == j) {
                            jElapsedRealtime = SystemClock.elapsedRealtime();
                        }
                        if (Recorder.this.frameLengthPerRead - length != i3) {
                            QLog.i(Recorder.TAG, " Recording --> Request Size = " + (Recorder.this.frameLengthPerRead - length) + " ,Really Size = " + i3);
                        }
                        if (Recorder.this.mListener != null) {
                            Recorder.this.mListener.onBeginReceiveData();
                        }
                        if (i3 <= 0) {
                            Thread.sleep(10L);
                        } else {
                            j2 += i3;
                            int i4 = i3 + length;
                            int i5 = i4 % Recorder.FRAME_LENGTH_160;
                            if (i5 != 0) {
                                byte[] bArr3 = new byte[i5];
                                i4 -= i5;
                                System.arraycopy(bArr, i4, bArr3, 0, i5);
                                bArr2 = bArr3;
                            } else {
                                bArr2 = null;
                            }
                            Recorder.this.ringBuffer.Push(bArr, i4);
                            int i6 = 640;
                            byte[] bArr4 = new byte[640];
                            while (Recorder.this.ringBuffer.RemainRead() >= 640) {
                                if (Recorder.this.ringBuffer.Pop(bArr4, 640)) {
                                    i2++;
                                    if ((Recorder.this.deviceInfo.equalsIgnoreCase(Recorder.this.DEVICE_MEIZU) && i2 <= Recorder.this.IGNORE_DATA_FRAME_MEIZU) || i2 <= Recorder.this.IGNORE_DATA_FRAME_NORMAL) {
                                        Arrays.fill(bArr4, (byte) 0);
                                    }
                                    Recorder recorder = Recorder.this;
                                    recorder.recordLevel = recorder.nativeProcess(bArr4, i6, recorder.recordGain, Recorder.SAMPLE_RATE_IN_HZ, 1);
                                    byte[] bArrTurnSilk = TraeJni.getInstance().turnSilk(bArr4, 640L);
                                    byte[] bArr5 = new byte[bArrTurnSilk.length + 2];
                                    bArr5[0] = (byte) (bArrTurnSilk.length & 255);
                                    bArr5[1] = (byte) ((bArrTurnSilk.length >>> 8) & 255);
                                    System.arraycopy(bArrTurnSilk, 0, bArr5, 2, bArrTurnSilk.length);
                                    Recorder.this.mListener.onReceiveRecordData(bArr5);
                                    jElapsedRealtime = jElapsedRealtime;
                                    i6 = 640;
                                }
                            }
                        }
                        j = 0;
                    } catch (Exception e2) {
                        e = e2;
                        i = i2;
                    } catch (Throwable th2) {
                        th = th2;
                        i = i2;
                        QLog.i(Recorder.TAG, "record silk count = " + i);
                        Recorder.this.releaseRecordThreadResource();
                        throw th;
                    }
                }
                if (SystemClock.elapsedRealtime() - jElapsedRealtime <= Recorder.this.MIN_RECORD_TIME || jElapsedRealtime == 0) {
                    if (Recorder.this.mListener != null) {
                        Recorder.this.mListener.onRecorderFailed(null, 5);
                    }
                } else if (Recorder.this.mListener != null) {
                    Recorder.this.mListener.onRecorderEnd();
                }
                if (Recorder.this.mAudioManager != null && Recorder.this.mMode != -1) {
                    Recorder.this.mAudioManager.setMode(0);
                }
                sb = new StringBuilder("record silk count = ");
                sb.append(i2);
                QLog.i(Recorder.TAG, sb.toString());
                Recorder.this.releaseRecordThreadResource();
            }
            i = 0;
            try {
                try {
                    if (Recorder.this.mListener != null) {
                        Recorder.this.mListener.onRecorderFailed("", 4);
                    }
                    Recorder.this.releaseRecordThreadResource();
                    QLog.i(Recorder.TAG, "record silk count = 0");
                    Recorder.this.releaseRecordThreadResource();
                    return;
                } catch (Exception e3) {
                    e = e3;
                }
            } catch (Throwable th3) {
                th = th3;
                QLog.i(Recorder.TAG, "record silk count = " + i);
                Recorder.this.releaseRecordThreadResource();
                throw th;
            }
            QLog.i(Recorder.TAG, "record Exception: " + Log.getStackTraceString(e), e);
            if (Recorder.this.mListener != null) {
                Recorder.this.mListener.onRecorderError("", e.getMessage());
            }
            sb = new StringBuilder("record silk count = ");
            sb.append(i);
            QLog.i(Recorder.TAG, sb.toString());
            Recorder.this.releaseRecordThreadResource();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void releaseRecordThreadResource() {
        AudioRecord audioRecord = this.mRecord;
        if (audioRecord != null) {
            audioRecord.release();
        }
        this.mRecord = null;
        this.recordLevel = 0;
        this.recordThread = null;
    }

    public boolean isStop() {
        if (this.recordThread == null) {
            return true;
        }
        return !r0.isRunning;
    }

    public boolean isRecording() {
        return this.recordThread != null;
    }
}
