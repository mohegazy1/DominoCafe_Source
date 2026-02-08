package io.agora.rtc2;

/* loaded from: classes2.dex */
public class LeaveChannelOptions {
    public boolean stopAudioMixing = true;
    public boolean stopAllEffect = true;
    public boolean stopMicrophoneRecording = true;

    public boolean isStopAllEffect() {
        return this.stopAllEffect;
    }

    public boolean isStopAudioMixing() {
        return this.stopAudioMixing;
    }

    public boolean isStopMicrophoneRecording() {
        return this.stopMicrophoneRecording;
    }

    public String toString() {
        return "stopAudioMixing=" + this.stopAudioMixing + "stopAllEffect=" + this.stopAllEffect + "stopMicrophoneRecording=" + this.stopMicrophoneRecording;
    }
}
