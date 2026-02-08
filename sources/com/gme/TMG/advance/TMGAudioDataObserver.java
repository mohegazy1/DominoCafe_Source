package com.gme.TMG.advance;

import com.gme.TMG.advance.ITMGAudioDataObserver;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes.dex */
public class TMGAudioDataObserver extends ITMGAudioDataObserver {
    static TMGAudioDataObserver sInstance = new TMGAudioDataObserver();
    private Map<Integer, ITMGAudioDataObserver.AudioDataCallback> mAudioDataCallbacks = new HashMap();

    public native int nativeRegisteAudioDataCallback();

    public native int nativeUnRegisteAudioDataCallback();

    public static ITMGAudioDataObserver GetInstance() {
        return sInstance;
    }

    private TMGAudioDataObserver() {
    }

    @Override // com.gme.TMG.advance.ITMGAudioDataObserver
    public int RegisteAudioDataCallback(ITMGAudioDataObserver.AudioDataCallback audioDataCallback) {
        int iNativeRegisteAudioDataCallback = nativeRegisteAudioDataCallback();
        if (iNativeRegisteAudioDataCallback == 0) {
            this.mAudioDataCallbacks.remove(4);
            this.mAudioDataCallbacks.put(4, audioDataCallback);
        }
        return iNativeRegisteAudioDataCallback;
    }

    @Override // com.gme.TMG.advance.ITMGAudioDataObserver
    public int UnRegisteAudioDataCallback() {
        int iNativeUnRegisteAudioDataCallback = nativeUnRegisteAudioDataCallback();
        this.mAudioDataCallbacks.remove(4);
        return iNativeUnRegisteAudioDataCallback;
    }

    public void onAudioDataCallback(int i, long j, int i2, int i3, int i4, byte[] bArr) {
        ITMGAudioDataObserver.AudioDataCallback audioDataCallback = this.mAudioDataCallbacks.get(Integer.valueOf(i));
        if (audioDataCallback != null) {
            audioDataCallback.OnAudioDataCallback(i, j, i2, i3, i4, bArr);
        }
    }
}
