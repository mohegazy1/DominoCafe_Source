package io.agora.base.internal.video;

import io.agora.base.VideoFrame;

/* loaded from: classes2.dex */
public interface VideoDecoder {

    public interface Callback {
        void onDecodeBufferPrepared(long j);

        void onDecodeReset();

        void onDecodedFrame(VideoFrame videoFrame, Integer num, Integer num2, int i, int i2, int i3, CodecSpecificInfo codecSpecificInfo, FrameExtraInfo frameExtraInfo);
    }

    VideoCodecStatus attachProxyThread();

    long createNativeVideoDecoder();

    VideoCodecStatus decode(EncodedImage encodedImage, DecodeInfo decodeInfo, CodecSpecificInfo codecSpecificInfo, FrameExtraInfo frameExtraInfo);

    VideoCodecStatus detachProxyThread();

    String getImplementationName();

    boolean getPrefersLateDecoding();

    VideoHWCodecSpec getVideoHWCodecSpec();

    VideoCodecStatus initDecode(Settings settings, Callback callback);

    boolean isHardwareDecoder();

    VideoCodecStatus release();

    public static class Settings {
        public int codecProfile;
        public int height;
        public int lumaBitDepth;
        public int numberOfCores;
        public int width;

        public Settings(int i, int i2, int i3, int i4, int i5) {
            this.numberOfCores = i;
            this.width = i2;
            this.height = i3;
            this.lumaBitDepth = i4;
            this.codecProfile = i5;
        }
    }

    public static class DecodeInfo {
        public final boolean isMissingFrames;
        public final long renderTimeMs;

        public DecodeInfo(boolean z, long j) {
            this.isMissingFrames = z;
            this.renderTimeMs = j;
        }
    }

    public static class VideoHWCodecSpec {
        public final int bitrateMode;
        public final String codecName;
        public final int inputType;
        public final String maxResolution;
        public final int minSupportedBitrate;
        public final int platformid = 4;
        public final int profile;
        public final String supportCodecNames;

        public VideoHWCodecSpec(String str, String str2, int i, int i2, int i3, int i4, String str3) {
            this.codecName = str;
            this.maxResolution = str2;
            this.bitrateMode = i;
            this.inputType = i2;
            this.profile = i3;
            this.minSupportedBitrate = i4;
            this.supportCodecNames = str3;
        }

        public String getCodecName() {
            return this.codecName;
        }

        public String getMaxResolution() {
            return this.maxResolution;
        }

        public int getPlatformid() {
            return this.platformid;
        }

        public int getInputType() {
            return this.inputType;
        }

        public int getBitrateMode() {
            return this.bitrateMode;
        }

        public int getProfile() {
            return this.profile;
        }

        public int getMinSupportedBitrate() {
            return this.minSupportedBitrate;
        }

        public String getSupportCodecNames() {
            return this.supportCodecNames;
        }
    }
}
