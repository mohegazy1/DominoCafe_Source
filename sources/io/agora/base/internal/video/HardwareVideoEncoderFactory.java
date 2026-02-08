package io.agora.base.internal.video;

import android.media.MediaCodecInfo;
import android.os.Build;
import android.text.TextUtils;
import io.agora.base.internal.Logging;
import io.agora.base.internal.video.EglBase;
import java.util.ArrayList;
import java.util.Map;

/* loaded from: classes2.dex */
public class HardwareVideoEncoderFactory implements VideoEncoderFactory {
    private static final int QCOM_VP8_KEY_FRAME_INTERVAL_ANDROID_L_MS = 15000;
    private static final int QCOM_VP8_KEY_FRAME_INTERVAL_ANDROID_M_MS = 20000;
    private static final int QCOM_VP8_KEY_FRAME_INTERVAL_ANDROID_N_MS = 15000;
    private static final String TAG = "HardwareVideoEncoderFactory";
    private final boolean enableH264HighProfile;
    private final boolean enableIntelVp8Encoder;
    private final EglBase.Context sharedContext;

    public HardwareVideoEncoderFactory(EglBase.Context context, boolean z, boolean z2) {
        this.sharedContext = context;
        this.enableIntelVp8Encoder = z;
        this.enableH264HighProfile = z2;
    }

    @Deprecated
    public HardwareVideoEncoderFactory(boolean z, boolean z2) {
        this(null, z, z2);
    }

    @Override // io.agora.base.internal.video.VideoEncoderFactory
    public VideoEncoder createEncoder(VideoCodecInfo videoCodecInfo, boolean z, boolean z2) {
        return createEncoder(videoCodecInfo, z);
    }

    @Override // io.agora.base.internal.video.VideoEncoderFactory
    public VideoEncoder createEncoder(VideoCodecInfo videoCodecInfo, boolean z) {
        VideoCodecType videoCodecTypeValueOf;
        MediaCodecInfo mediaCodecInfoFindCodecForType;
        Integer num;
        Integer numSelectColorFormat;
        if (!VideoCodecType.contains(videoCodecInfo.name) || (mediaCodecInfoFindCodecForType = VideoEncoderUtils.findCodecForType((videoCodecTypeValueOf = VideoCodecType.valueOf(videoCodecInfo.name)), z, parseGoogleEnc(videoCodecInfo.params))) == null) {
            return null;
        }
        String name = mediaCodecInfoFindCodecForType.getName();
        String strMimeType = videoCodecTypeValueOf.mimeType();
        int iSelectColorFormat = 0;
        try {
            iSelectColorFormat = MediaCodecUtils.selectColorFormat(MediaCodecUtils.TEXTURE_COLOR_FORMATS, mediaCodecInfoFindCodecForType.getCapabilitiesForType(strMimeType));
            numSelectColorFormat = MediaCodecUtils.selectColorFormat(MediaCodecUtils.encoderColorFormats(mediaCodecInfoFindCodecForType.getName()), mediaCodecInfoFindCodecForType.getCapabilitiesForType(strMimeType));
            num = iSelectColorFormat;
        } catch (IllegalArgumentException e) {
            Logging.e(TAG, "getCapabilitiesForType:", e);
            num = iSelectColorFormat;
            numSelectColorFormat = 0;
        }
        if (videoCodecTypeValueOf == VideoCodecType.H264) {
            H264Utils.isSameH264Profile(videoCodecInfo.params, MediaCodecUtils.getCodecProperties(videoCodecTypeValueOf, true));
            H264Utils.isSameH264Profile(videoCodecInfo.params, MediaCodecUtils.getCodecProperties(videoCodecTypeValueOf, false));
            videoCodecInfo.params.put(VideoCodecInfo.H264_IS_HIGH_PROFILE_SUPPORTED, String.valueOf(isH264HighProfileSupported(mediaCodecInfoFindCodecForType)));
        }
        return new HardwareVideoEncoder(new MediaCodecWrapperFactoryImpl(), name, videoCodecTypeValueOf, num, numSelectColorFormat, videoCodecInfo.params, getKeyFrameIntervalSec(videoCodecTypeValueOf), getForcedKeyFrameIntervalMs(videoCodecTypeValueOf, name), createBitrateAdjuster(videoCodecTypeValueOf, name), this.sharedContext);
    }

    @Override // io.agora.base.internal.video.VideoEncoderFactory
    public VideoCodecInfo[] getSupportedCodecs(boolean z) {
        ArrayList arrayList = new ArrayList();
        VideoCodecType[] videoCodecTypeArr = {VideoCodecType.H264, VideoCodecType.H265, VideoCodecType.AV1};
        for (int i = 0; i < 3; i++) {
            VideoCodecType videoCodecType = videoCodecTypeArr[i];
            MediaCodecInfo mediaCodecInfoFindCodecForType = VideoEncoderUtils.findCodecForType(videoCodecType, z);
            if (mediaCodecInfoFindCodecForType != null) {
                String strName = videoCodecType.name();
                if (videoCodecType == VideoCodecType.H264 && isH264HighProfileSupported(mediaCodecInfoFindCodecForType)) {
                    arrayList.add(new VideoCodecInfo(strName, MediaCodecUtils.getCodecProperties(videoCodecType, true)));
                }
                arrayList.add(new VideoCodecInfo(strName, MediaCodecUtils.getCodecProperties(videoCodecType, false)));
            }
        }
        return (VideoCodecInfo[]) arrayList.toArray(new VideoCodecInfo[arrayList.size()]);
    }

    /* renamed from: io.agora.base.internal.video.HardwareVideoEncoderFactory$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$io$agora$base$internal$video$VideoCodecType;

        static {
            int[] iArr = new int[VideoCodecType.values().length];
            $SwitchMap$io$agora$base$internal$video$VideoCodecType = iArr;
            try {
                iArr[VideoCodecType.VP8.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$io$agora$base$internal$video$VideoCodecType[VideoCodecType.VP9.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$io$agora$base$internal$video$VideoCodecType[VideoCodecType.H264.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                $SwitchMap$io$agora$base$internal$video$VideoCodecType[VideoCodecType.H265.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                $SwitchMap$io$agora$base$internal$video$VideoCodecType[VideoCodecType.AV1.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                $SwitchMap$io$agora$base$internal$video$VideoCodecType[VideoCodecType.UNKNOWN.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
        }
    }

    private int getKeyFrameIntervalSec(VideoCodecType videoCodecType) {
        switch (AnonymousClass1.$SwitchMap$io$agora$base$internal$video$VideoCodecType[videoCodecType.ordinal()]) {
            case 1:
            case 2:
                return 100;
            case 6:
                Logging.e(TAG, "UNKNOWN is not excepted but h264");
            case 3:
            case 4:
            case 5:
                return 20;
            default:
                throw new IllegalArgumentException("Unsupported VideoCodecType " + videoCodecType);
        }
    }

    private int getForcedKeyFrameIntervalMs(VideoCodecType videoCodecType, String str) {
        if (videoCodecType != VideoCodecType.VP8 || !str.startsWith("OMX.qcom.")) {
            return 0;
        }
        if (Build.VERSION.SDK_INT != 21 && Build.VERSION.SDK_INT != 22) {
            if (Build.VERSION.SDK_INT == 23) {
                return 20000;
            }
            if (Build.VERSION.SDK_INT <= 23) {
                return 0;
            }
        }
        return 15000;
    }

    private BitrateAdjuster createBitrateAdjuster(VideoCodecType videoCodecType, String str) {
        if (str.startsWith("OMX.Exynos.")) {
            if (videoCodecType == VideoCodecType.VP8) {
                return new DynamicBitrateAdjuster();
            }
            if (videoCodecType == VideoCodecType.H264 || videoCodecType == VideoCodecType.H265) {
                return new FactorBitrateAdjuster(FactorBitrateAdjuster.FACTOR_LEVEL1);
            }
            return new FramerateBitrateAdjuster();
        }
        if ((videoCodecType == VideoCodecType.H264 || videoCodecType == VideoCodecType.H265) && (str.startsWith("OMX.qcom.") || str.startsWith("OMX.MTK.") || str.startsWith("OMX.hisi."))) {
            return new FactorBitrateAdjuster(FactorBitrateAdjuster.FACTOR_LEVEL1);
        }
        return new BaseBitrateAdjuster();
    }

    private boolean parseGoogleEnc(Map<String, String> map) {
        try {
            String str = map.get(VideoCodecInfo.KEY_AV_DEC_VIDEO_AV1_GOOGLE_ENC_ENABLE);
            if (str != null && !TextUtils.isEmpty(str)) {
                boolean z = Boolean.parseBoolean(str);
                Logging.d(TAG, "get google enc enable: " + z);
                return z;
            }
            return false;
        } catch (Exception unused) {
            Logging.d(TAG, "fail to convert google enc enable");
            return false;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x005f A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0060  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private boolean isH264HighProfileSupported(android.media.MediaCodecInfo r7) {
        /*
            r6 = this;
            java.lang.String r0 = r7.getName()
            java.lang.String r1 = "OMX.qcom."
            boolean r0 = r0.startsWith(r1)
            r1 = 1
            r2 = 0
            if (r0 != 0) goto L3f
            java.lang.String r0 = r7.getName()
            java.lang.String r3 = "OMX.hisi."
            boolean r0 = r0.startsWith(r3)
            if (r0 != 0) goto L3f
            java.lang.String r0 = r7.getName()
            java.lang.String r3 = "OMX.Exynos."
            boolean r0 = r0.startsWith(r3)
            if (r0 != 0) goto L3f
            java.lang.String r0 = r7.getName()
            java.lang.String r3 = "OMX.MTK."
            boolean r0 = r0.startsWith(r3)
            if (r0 == 0) goto L33
            goto L3f
        L33:
            int r0 = android.os.Build.VERSION.SDK_INT
            r3 = 23
            if (r0 < r3) goto L3c
            r0 = 0
            r3 = 1
            goto L41
        L3c:
            r0 = 0
        L3d:
            r3 = 0
            goto L41
        L3f:
            r0 = 1
            goto L3d
        L41:
            boolean r4 = r6.enableH264HighProfile
            if (r4 == 0) goto L72
            if (r0 != 0) goto L49
            if (r3 == 0) goto L72
        L49:
            io.agora.base.internal.video.VideoCodecType r0 = io.agora.base.internal.video.VideoCodecType.H264     // Catch: java.lang.IllegalArgumentException -> L54
            java.lang.String r0 = r0.mimeType()     // Catch: java.lang.IllegalArgumentException -> L54
            android.media.MediaCodecInfo$CodecCapabilities r7 = r7.getCapabilitiesForType(r0)     // Catch: java.lang.IllegalArgumentException -> L54
            goto L5d
        L54:
            r7 = move-exception
            java.lang.String r0 = "HardwareVideoEncoderFactory"
            java.lang.String r3 = "getCapabilitiesForType:"
            io.agora.base.internal.Logging.e(r0, r3, r7)
            r7 = 0
        L5d:
            if (r7 != 0) goto L60
            return r2
        L60:
            android.media.MediaCodecInfo$CodecProfileLevel[] r7 = r7.profileLevels
            int r0 = r7.length
            r3 = 0
        L64:
            if (r3 >= r0) goto L72
            r4 = r7[r3]
            int r4 = r4.profile
            r5 = 8
            if (r4 != r5) goto L6f
            return r1
        L6f:
            int r3 = r3 + 1
            goto L64
        L72:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: io.agora.base.internal.video.HardwareVideoEncoderFactory.isH264HighProfileSupported(android.media.MediaCodecInfo):boolean");
    }
}
