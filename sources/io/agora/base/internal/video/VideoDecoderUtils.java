package io.agora.base.internal.video;

import android.media.MediaCodecInfo;
import android.media.MediaCodecList;
import android.os.Build;
import android.text.TextUtils;
import com.facebook.internal.security.CertificateUtil;
import com.google.devtools.build.android.desugar.runtime.ThrowableExtension;
import io.agora.base.internal.Logging;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes2.dex */
public class VideoDecoderUtils {
    private static final String TAG = "HardwareVideoDecoderUtils";
    private static final List<String> H264_HWDEC_EXCEPTION_MODELS = Arrays.asList("ASUS_T00J");
    static Map<VideoCodecType, MediaCodecInfo> mediaCodecInfoMaps = new ConcurrentHashMap();

    static boolean isSupportHwDecoderByType(String str) {
        return VideoCodecType.contains(str) && findCodecForType(VideoCodecType.valueOf(str)) != null;
    }

    static boolean isSupportHwDecoderByTypeAndProfile(String str, String str2) {
        MediaCodecInfo mediaCodecInfoFindCodecForType;
        Logging.w(TAG, "isSupportHwDecoderByTypeAndProfile " + str + CertificateUtil.DELIMITER + str2);
        if (!VideoCodecType.contains(str) || (mediaCodecInfoFindCodecForType = findCodecForType(VideoCodecType.valueOf(str))) == null) {
            return false;
        }
        try {
            if (VideoCodecProfile.contains(str2)) {
                return isSupportedProfile(mediaCodecInfoFindCodecForType.getCapabilitiesForType(VideoCodecType.valueOf(str).mimeType()), VideoCodecProfile.valueOf(str2));
            }
            return false;
        } catch (IllegalArgumentException e) {
            ThrowableExtension.printStackTrace(e);
            return false;
        }
    }

    static boolean IsSupportDecodeHEVC10Bit() {
        MediaCodecInfo mediaCodecInfoFindCodecForType = findCodecForType(VideoCodecType.H265);
        if (mediaCodecInfoFindCodecForType == null) {
            return false;
        }
        try {
            MediaCodecInfo.CodecCapabilities capabilitiesForType = mediaCodecInfoFindCodecForType.getCapabilitiesForType(VideoCodecType.H265.mimeType());
            if (capabilitiesForType != null && capabilitiesForType.profileLevels != null) {
                for (MediaCodecInfo.CodecProfileLevel codecProfileLevel : capabilitiesForType.profileLevels) {
                    if (codecProfileLevel.profile == 2 || codecProfileLevel.profile == 4096 || codecProfileLevel.profile == 8192) {
                        break;
                    }
                }
                return true;
            }
            return false;
        } catch (IllegalArgumentException e) {
            ThrowableExtension.printStackTrace(e);
            return false;
        }
    }

    static MediaCodecInfo findCodecForType(VideoCodecType videoCodecType) {
        return findCodecForType(videoCodecType, true, true, null);
    }

    static MediaCodecInfo findCodecForType(VideoCodecType videoCodecType, boolean z, boolean z2, String str) {
        MediaCodecInfo codecInfoAt;
        if (videoCodecType == VideoCodecType.VP8 && mediaCodecInfoMaps.get(VideoCodecType.VP8) != null && !z && (TextUtils.isEmpty(str) || !mediaCodecInfoMaps.get(VideoCodecType.VP8).getName().contains(str))) {
            return mediaCodecInfoMaps.get(VideoCodecType.VP8);
        }
        if (videoCodecType == VideoCodecType.VP9 && mediaCodecInfoMaps.get(VideoCodecType.VP9) != null && !z && (TextUtils.isEmpty(str) || !mediaCodecInfoMaps.get(VideoCodecType.VP9).getName().contains(str))) {
            return mediaCodecInfoMaps.get(VideoCodecType.VP9);
        }
        if (videoCodecType == VideoCodecType.H264 && mediaCodecInfoMaps.get(VideoCodecType.H264) != null && !z && (TextUtils.isEmpty(str) || !mediaCodecInfoMaps.get(VideoCodecType.H264).getName().contains(str))) {
            return mediaCodecInfoMaps.get(VideoCodecType.H264);
        }
        if (videoCodecType == VideoCodecType.H265 && mediaCodecInfoMaps.get(VideoCodecType.H265) != null && !z && (TextUtils.isEmpty(str) || !mediaCodecInfoMaps.get(VideoCodecType.H265).getName().contains(str))) {
            return mediaCodecInfoMaps.get(VideoCodecType.H265);
        }
        if (videoCodecType == VideoCodecType.AV1 && mediaCodecInfoMaps.get(VideoCodecType.AV1) != null && !z2 && (TextUtils.isEmpty(str) || !mediaCodecInfoMaps.get(VideoCodecType.AV1).getName().contains(str))) {
            return mediaCodecInfoMaps.get(VideoCodecType.AV1);
        }
        MediaCodecInfo mediaCodecInfo = null;
        for (int i = 0; i < MediaCodecList.getCodecCount(); i++) {
            try {
                codecInfoAt = MediaCodecList.getCodecInfoAt(i);
            } catch (IllegalArgumentException e) {
                Logging.e(TAG, "Cannot retrieve encoder codec info", e);
                codecInfoAt = null;
            }
            boolean zIsSoftwareOnly = (codecInfoAt == null || Build.VERSION.SDK_INT < 29) ? false : codecInfoAt.isSoftwareOnly();
            if (codecInfoAt != null && !codecInfoAt.isEncoder() && ((z2 || !codecInfoAt.getName().contains("av1-dav1d")) && ((z || !zIsSoftwareOnly || codecInfoAt.getName().contains("av1-dav1d")) && ((TextUtils.isEmpty(str) || !codecInfoAt.getName().toLowerCase().contains(str.toLowerCase())) && isSupportedCodec(codecInfoAt, videoCodecType))))) {
                if (videoCodecType != VideoCodecType.AV1 || !codecInfoAt.getName().contains("av1-dav1d")) {
                    mediaCodecInfoMaps.put(videoCodecType, codecInfoAt);
                    return codecInfoAt;
                }
                mediaCodecInfo = codecInfoAt;
            }
        }
        if (videoCodecType != VideoCodecType.AV1 || mediaCodecInfo == null) {
            return null;
        }
        mediaCodecInfoMaps.put(videoCodecType, mediaCodecInfo);
        return mediaCodecInfo;
    }

    static boolean isSupportedCodec(MediaCodecInfo mediaCodecInfo, VideoCodecType videoCodecType) {
        if (!MediaCodecUtils.codecSupportsType(mediaCodecInfo, videoCodecType)) {
            return false;
        }
        try {
            if (MediaCodecUtils.selectColorFormat(MediaCodecUtils.DECODER_COLOR_FORMATS, mediaCodecInfo.getCapabilitiesForType(videoCodecType.mimeType())) == null) {
                Logging.w(TAG, "selectColorFormat is null");
                return false;
            }
            if (MediaCodecUtils.checkInvalidDecoder(mediaCodecInfo.getName())) {
                return false;
            }
            return isHardwareSupported(mediaCodecInfo, videoCodecType);
        } catch (IllegalArgumentException e) {
            ThrowableExtension.printStackTrace(e);
            return false;
        }
    }

    /* renamed from: io.agora.base.internal.video.VideoDecoderUtils$1, reason: invalid class name */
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
        }
    }

    static boolean isHardwareSupported(MediaCodecInfo mediaCodecInfo, VideoCodecType videoCodecType) {
        String name = mediaCodecInfo.getName();
        int i = AnonymousClass1.$SwitchMap$io$agora$base$internal$video$VideoCodecType[videoCodecType.ordinal()];
        if (i == 1) {
            return name.startsWith("OMX.qcom.") || name.startsWith("OMX.Intel.") || name.startsWith("OMX.Exynos.") || name.startsWith("OMX.Nvidia.");
        }
        if (i == 2) {
            return name.startsWith("OMX.qcom.") || name.startsWith("OMX.Exynos.");
        }
        if (i == 3) {
            return !H264_HWDEC_EXCEPTION_MODELS.contains(Build.MODEL);
        }
        if (i != 4) {
            return i == 5 && Build.VERSION.SDK_INT >= 30;
        }
        return true;
    }

    static class SupportCodecInfo {
        private String codecNames;
        private int supportCodecs;

        public SupportCodecInfo(int i, String str) {
            this.supportCodecs = i;
            this.codecNames = str;
        }

        public int getSupportCodecs() {
            return this.supportCodecs;
        }

        public String getCodecNames() {
            return this.codecNames;
        }
    }

    static SupportCodecInfo getSupportedDecoders() {
        ArrayList arrayList = new ArrayList();
        int i = 0;
        for (int i2 = 0; i2 < MediaCodecList.getCodecCount(); i2++) {
            MediaCodecInfo codecInfoAt = MediaCodecList.getCodecInfoAt(i2);
            boolean zIsSoftwareOnly = (codecInfoAt == null || Build.VERSION.SDK_INT < 29) ? false : codecInfoAt.isSoftwareOnly();
            if (!codecInfoAt.isEncoder() && !zIsSoftwareOnly) {
                for (String str : codecInfoAt.getSupportedTypes()) {
                    String lowerCase = codecInfoAt.getName().toLowerCase();
                    if (str.equals(VideoCodecType.VP8.mimeType())) {
                        i |= 1;
                        if (!arrayList.contains(lowerCase)) {
                            arrayList.add(lowerCase);
                        }
                    } else if (str.equals(VideoCodecType.H264.mimeType())) {
                        i |= 2;
                        if (!arrayList.contains(lowerCase)) {
                            arrayList.add(lowerCase);
                        }
                    } else if (str.equals(VideoCodecType.H265.mimeType())) {
                        i |= 4;
                        if (!arrayList.contains(lowerCase)) {
                            arrayList.add(lowerCase);
                        }
                    } else if (str.equals(VideoCodecType.AV1.mimeType()) && !arrayList.contains(lowerCase)) {
                        arrayList.add(lowerCase);
                    }
                }
            }
        }
        return new SupportCodecInfo(i, arrayList.toString());
    }

    static boolean isSupportedProfile(MediaCodecInfo.CodecCapabilities codecCapabilities, VideoCodecProfile videoCodecProfile) {
        if (codecCapabilities != null) {
            for (int i = 0; i < codecCapabilities.profileLevels.length; i++) {
                Logging.i(TAG, "device decoder profile:" + codecCapabilities.profileLevels[i].profile);
                if (codecCapabilities.profileLevels[i].profile == videoCodecProfile.profile()) {
                    Logging.i(TAG, "match decoder profile:" + codecCapabilities.profileLevels[i].profile);
                    return true;
                }
            }
        }
        return false;
    }

    static int getMaxSupportedInstances(String str) {
        MediaCodecInfo mediaCodecInfoFindCodecForType;
        if (Build.VERSION.SDK_INT >= 23 && VideoCodecType.contains(str) && (mediaCodecInfoFindCodecForType = findCodecForType(VideoCodecType.valueOf(str))) != null) {
            try {
                MediaCodecInfo.CodecCapabilities capabilitiesForType = mediaCodecInfoFindCodecForType.getCapabilitiesForType(VideoCodecType.valueOf(str).mimeType());
                if (capabilitiesForType == null) {
                    return -1;
                }
                return capabilitiesForType.getMaxSupportedInstances();
            } catch (IllegalArgumentException e) {
                ThrowableExtension.printStackTrace(e);
            }
        }
        return -1;
    }
}
