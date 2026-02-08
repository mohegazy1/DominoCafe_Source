package com.gme.TMG;

import android.os.Handler;
import android.os.Looper;
import com.gme.TMG.ITMGContext;
import com.gme.av.audiodispatcher.AudioDispatcher;
import com.gme.av.utils.QLog;
import com.gme.sharpgme.jni.AudioDeviceInterface;
import java.util.HashMap;
import java.util.Timer;
import java.util.TimerTask;

/* loaded from: classes.dex */
public class TMGAudioCtrl extends ITMGAudioCtrl {
    TMGContext mTmgContext;
    private TimerTask _watchTimertask = null;
    private Timer _watchTimer = null;

    public native int nativeAddAudioBlackList(String str);

    public native int nativeAddSameTeamSpatializer(String str);

    public native int nativeEnableAudioCaptureDevice(boolean z);

    public native int nativeEnableAudioDispatcher(boolean z);

    public native int nativeEnableAudioPlayDevice(boolean z);

    public native int nativeEnableAudioRecv(boolean z);

    public native int nativeEnableAudioSend(boolean z);

    public native int nativeEnableLoopback(boolean z);

    public native int nativeEnableSpatializer(boolean z, boolean z2);

    public native int nativeGetDynamicVolumeById(String str);

    public native int nativeGetMicDynamicVolume();

    public native int nativeGetMicVolume();

    public native int nativeGetSpeakerDynamicVolume();

    public native int nativeGetSpeakerVolume();

    public native int nativeGetSpeakerVolumeByOpenID(String str);

    public native int nativeInitSpatializer(String str);

    public native boolean nativeIsAudioCaptureDeviceEnabled();

    public native boolean nativeIsAudioPlayDeviceEnabled();

    public native boolean nativeIsAudioRecvEnabled();

    public native boolean nativeIsAudioSendEnabled();

    public native boolean nativeIsEnableSpatializer();

    public native int nativeRemoveAudioBlackList(String str);

    public native int nativeRemoveSameTeamSpatializer(String str);

    public native int nativeSetAudioMixCount(int i);

    public native int nativeSetMicVolume(int i);

    public native int nativeSetSpeakerVolume(int i);

    public native int nativeSetSpeakerVolumeByOpenID(String str, int i);

    TMGAudioCtrl(TMGContext tMGContext) {
        this.mTmgContext = tMGContext;
    }

    @Override // com.gme.TMG.ITMGAudioCtrl
    public int EnableAudioCaptureDevice(boolean z) {
        AudioDeviceInterface.setStartRecordRefuse(false);
        AudioDispatcher.getInstance().onRecordStateChange(z);
        return nativeEnableAudioCaptureDevice(z);
    }

    @Override // com.gme.TMG.ITMGAudioCtrl
    public boolean IsAudioCaptureDeviceEnabled() {
        return nativeIsAudioCaptureDeviceEnabled();
    }

    @Override // com.gme.TMG.ITMGAudioCtrl
    public int EnableAudioPlayDevice(boolean z) {
        return nativeEnableAudioPlayDevice(z);
    }

    @Override // com.gme.TMG.ITMGAudioCtrl
    public boolean IsAudioPlayDeviceEnabled() {
        return nativeIsAudioPlayDeviceEnabled();
    }

    @Override // com.gme.TMG.ITMGAudioCtrl
    public int SetSpeakerVolumeByOpenID(String str, int i) {
        return nativeSetSpeakerVolumeByOpenID(str, i);
    }

    @Override // com.gme.TMG.ITMGAudioCtrl
    public int GetSpeakerVolumeByOpenID(String str) {
        return nativeGetSpeakerVolumeByOpenID(str);
    }

    @Override // com.gme.TMG.ITMGAudioCtrl
    public int EnableAudioSend(boolean z) {
        AudioDeviceInterface.setStartRecordRefuse(false);
        return nativeEnableAudioSend(z);
    }

    @Override // com.gme.TMG.ITMGAudioCtrl
    public int EnableAudioRecv(boolean z) {
        return nativeEnableAudioRecv(z);
    }

    @Override // com.gme.TMG.ITMGAudioCtrl
    public boolean IsAudioSendEnabled() {
        return nativeIsAudioSendEnabled();
    }

    @Override // com.gme.TMG.ITMGAudioCtrl
    public boolean IsAudioRecvEnabled() {
        return nativeIsAudioRecvEnabled();
    }

    @Override // com.gme.TMG.ITMGAudioCtrl
    public int EnableMic(boolean z) {
        int iEnableAudioCaptureDevice = EnableAudioCaptureDevice(z);
        int iEnableAudioSend = EnableAudioSend(z);
        if (iEnableAudioCaptureDevice == 0 && iEnableAudioSend == 0) {
            return 0;
        }
        return iEnableAudioCaptureDevice != 0 ? iEnableAudioCaptureDevice : iEnableAudioSend;
    }

    @Override // com.gme.TMG.ITMGAudioCtrl
    public int GetMicState() {
        return (IsAudioCaptureDeviceEnabled() && IsAudioSendEnabled()) ? 1 : 0;
    }

    @Override // com.gme.TMG.ITMGAudioCtrl
    public int GetSpeakerState() {
        return (IsAudioPlayDeviceEnabled() && IsAudioRecvEnabled()) ? 1 : 0;
    }

    @Override // com.gme.TMG.ITMGAudioCtrl
    public int EnableSpeaker(boolean z) {
        int iEnableAudioPlayDevice = EnableAudioPlayDevice(z);
        int iEnableAudioRecv = EnableAudioRecv(z);
        if (iEnableAudioPlayDevice == 0 && iEnableAudioRecv == 0) {
            return 0;
        }
        return iEnableAudioPlayDevice != 0 ? iEnableAudioPlayDevice : iEnableAudioRecv;
    }

    @Override // com.gme.TMG.ITMGAudioCtrl
    public int GetMicLevel() {
        return nativeGetMicDynamicVolume();
    }

    @Override // com.gme.TMG.ITMGAudioCtrl
    public int SetMicVolume(int i) {
        return nativeSetMicVolume(i);
    }

    @Override // com.gme.TMG.ITMGAudioCtrl
    public int GetMicVolume() {
        return nativeGetMicVolume();
    }

    @Override // com.gme.TMG.ITMGAudioCtrl
    public int GetSpeakerLevel() {
        return nativeGetSpeakerDynamicVolume();
    }

    @Override // com.gme.TMG.ITMGAudioCtrl
    public int SetSpeakerVolume(int i) {
        return nativeSetSpeakerVolume(i);
    }

    @Override // com.gme.TMG.ITMGAudioCtrl
    public int GetSpeakerVolume() {
        return nativeGetSpeakerVolume();
    }

    @Override // com.gme.TMG.ITMGAudioCtrl
    public int EnableLoopBack(boolean z) {
        return nativeEnableLoopback(z);
    }

    @Override // com.gme.TMG.ITMGAudioCtrl
    public int AddAudioBlackList(String str) {
        return nativeAddAudioBlackList(str);
    }

    @Override // com.gme.TMG.ITMGAudioCtrl
    public int RemoveAudioBlackList(String str) {
        return nativeRemoveAudioBlackList(str);
    }

    @Override // com.gme.TMG.ITMGAudioCtrl
    public int GetSendStreamLevel() {
        return nativeGetDynamicVolumeById("");
    }

    @Override // com.gme.TMG.ITMGAudioCtrl
    public int SetAudioMixCount(int i) {
        return nativeSetAudioMixCount(i);
    }

    @Override // com.gme.TMG.ITMGAudioCtrl
    public int GetRecvStreamLevel(String str) {
        return nativeGetDynamicVolumeById(str);
    }

    @Override // com.gme.TMG.ITMGAudioCtrl
    public int InitSpatializer(String str) {
        return nativeInitSpatializer(str);
    }

    @Override // com.gme.TMG.ITMGAudioCtrl
    public int EnableSpatializer(boolean z, boolean z2) {
        return nativeEnableSpatializer(z, z2);
    }

    @Override // com.gme.TMG.ITMGAudioCtrl
    public boolean IsEnableSpatializer() {
        return nativeIsEnableSpatializer();
    }

    @Override // com.gme.TMG.ITMGAudioCtrl
    public int AddSameTeamSpatializer(String str) {
        return nativeAddSameTeamSpatializer(str);
    }

    @Override // com.gme.TMG.ITMGAudioCtrl
    public int RemoveSameTeamSpatializer(String str) {
        return nativeRemoveSameTeamSpatializer(str);
    }

    @Override // com.gme.TMG.ITMGAudioCtrl
    public int TrackingVolume(float f) {
        QLog.i("API", String.format("TrackingVolume. times=%s", Float.valueOf(f)));
        TimerTask timerTask = this._watchTimertask;
        if (timerTask != null) {
            timerTask.cancel();
            this._watchTimertask = null;
        }
        Timer timer = this._watchTimer;
        if (timer != null) {
            timer.cancel();
            this._watchTimer = null;
        }
        if (f > 0.0f) {
            this._watchTimer = new Timer();
            TimerTask timerTask2 = new TimerTask() { // from class: com.gme.TMG.TMGAudioCtrl.1
                Looper looper = Looper.getMainLooper();
                Handler handler = new Handler(this.looper);

                @Override // java.util.TimerTask, java.lang.Runnable
                public void run() {
                    this.handler.post(new Runnable() { // from class: com.gme.TMG.TMGAudioCtrl.1.1
                        @Override // java.lang.Runnable
                        public void run() {
                            TMGAudioCtrl.this.UpdateSpeakingMemberVolume();
                        }
                    });
                }
            };
            this._watchTimertask = timerTask2;
            this._watchTimer.schedule(timerTask2, 0L, (long) (f * 1000.0f));
        }
        return 0;
    }

    @Override // com.gme.TMG.ITMGAudioCtrl
    public int StopTrackingVolume() {
        QLog.i("API", "StopTrackingVolume");
        TimerTask timerTask = this._watchTimertask;
        if (timerTask != null) {
            timerTask.cancel();
            this._watchTimertask = null;
        }
        Timer timer = this._watchTimer;
        if (timer == null) {
            return 0;
        }
        timer.cancel();
        this._watchTimer = null;
        return 0;
    }

    @Override // com.gme.TMG.ITMGAudioCtrl
    public int EnableAudioDispatcher(boolean z) {
        return nativeEnableAudioDispatcher(z);
    }

    void UpdateSpeakingMemberVolume() {
        if (this.mTmgContext != null) {
            HashMap map = new HashMap();
            for (int i = 0; i < this.mTmgContext.mLstUinSpeaking.size(); i++) {
                String str = this.mTmgContext.mLstUinSpeaking.get(i);
                map.put(str, Integer.valueOf(nativeGetDynamicVolumeById(str)));
            }
            if (this.mTmgContext.mTmgDelegate != null) {
                this.mTmgContext.mTmgDelegate.OnEvent(ITMGContext.ITMG_MAIN_EVENT_TYPE.ITMG_MAIN_EVNET_TYPE_USER_VOLUMES, TMGCallbackHelper.GetMapIntent(map));
            }
        }
    }
}
