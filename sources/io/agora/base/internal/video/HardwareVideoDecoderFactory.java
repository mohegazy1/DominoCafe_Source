package io.agora.base.internal.video;

import android.media.MediaCodecInfo;
import android.os.Build;
import android.text.TextUtils;
import android.view.Surface;
import com.google.devtools.build.android.desugar.runtime.ThrowableExtension;
import io.agora.base.internal.Logging;
import io.agora.base.internal.video.EglBase;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Map;

/* loaded from: classes2.dex */
public class HardwareVideoDecoderFactory implements VideoDecoderFactory {
    private static final String TAG = "HardwareVideoDecoderFactory";
    private final EglBase.Context sharedContext;
    private final Surface surface;

    @Deprecated
    public HardwareVideoDecoderFactory() {
        this.sharedContext = null;
        this.surface = null;
    }

    public HardwareVideoDecoderFactory(EglBase.Context context) {
        this.sharedContext = context;
        this.surface = null;
    }

    public HardwareVideoDecoderFactory(Surface surface) {
        this.surface = surface;
        this.sharedContext = null;
    }

    @Override // io.agora.base.internal.video.VideoDecoderFactory
    public VideoDecoder createDecoder(VideoCodecInfo videoCodecInfo) {
        VideoCodecType videoCodecTypeValueOf;
        MediaCodecInfo mediaCodecInfoFindCodecForType;
        MediaCodecInfo.CodecCapabilities capabilitiesForType;
        EglBase.Context context;
        if (!VideoCodecType.contains(videoCodecInfo.getName()) || (mediaCodecInfoFindCodecForType = VideoDecoderUtils.findCodecForType((videoCodecTypeValueOf = VideoCodecType.valueOf(videoCodecInfo.getName())), parseGoogleDec(videoCodecInfo.params), parseGoogleDav1dDec(videoCodecInfo.params), parseSkipCodecByName(videoCodecInfo.params))) == null) {
            return null;
        }
        try {
            capabilitiesForType = mediaCodecInfoFindCodecForType.getCapabilitiesForType(videoCodecTypeValueOf.mimeType());
        } catch (IllegalArgumentException e) {
            ThrowableExtension.printStackTrace(e);
            capabilitiesForType = null;
        }
        if (capabilitiesForType != null && capabilitiesForType.colorFormats != null) {
            Logging.i(TAG, "supportedColorFormat : " + Arrays.toString(capabilitiesForType.colorFormats));
        }
        EglBase.Context context2 = this.sharedContext;
        Surface surface = this.surface;
        if (videoCodecInfo.params != null && videoCodecInfo.params.containsKey("av_dec_output_byte_frame")) {
            Logging.w(TAG, "force decode to byte frame");
            context2 = null;
        }
        if (surface != null) {
            Logging.w(TAG, "force direct surface");
            context = null;
        } else {
            context = context2;
        }
        Integer numSelectColorFormat = MediaCodecUtils.selectColorFormat(MediaCodecUtils.DECODER_COLOR_FORMATS, capabilitiesForType);
        if (numSelectColorFormat == null) {
            Logging.w(TAG, "Unsupported color format!");
            return null;
        }
        Logging.i(TAG, "select color format: " + numSelectColorFormat);
        return new HardwareVideoDecoder(new MediaCodecWrapperFactoryImpl(), mediaCodecInfoFindCodecForType.getName(), videoCodecTypeValueOf, videoCodecInfo.params, numSelectColorFormat.intValue(), context, surface);
    }

    @Override // io.agora.base.internal.video.VideoDecoderFactory
    public VideoCodecInfo[] getSupportedCodecs() {
        ArrayList arrayList = new ArrayList();
        VideoCodecType[] videoCodecTypeArr = {VideoCodecType.H264, VideoCodecType.H265, VideoCodecType.AV1};
        for (int i = 0; i < 3; i++) {
            VideoCodecType videoCodecType = videoCodecTypeArr[i];
            MediaCodecInfo mediaCodecInfoFindCodecForType = VideoDecoderUtils.findCodecForType(videoCodecType);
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

    private boolean parseGoogleDec(Map<String, String> map) {
        try {
            String str = map.get(VideoCodecInfo.KEY_AV_DEC_VIDEO_AV1_GOOGLE_DEC_ENABLE);
            if (str != null && !TextUtils.isEmpty(str)) {
                boolean z = Boolean.parseBoolean(str);
                Logging.d(TAG, "get google dec enable: " + z);
                return z;
            }
            return false;
        } catch (Exception unused) {
            Logging.d(TAG, "fail to convert google dec enable");
            return false;
        }
    }

    private boolean parseGoogleDav1dDec(Map<String, String> map) {
        try {
            String str = map.get(VideoCodecInfo.KEY_AV_DEC_VIDEO_AV1_GOOGLE_DAV1D_DEC_ENABLE);
            if (str != null && !TextUtils.isEmpty(str)) {
                boolean z = Boolean.parseBoolean(str);
                Logging.d(TAG, "get google dav1d dec enable: " + z);
                return z;
            }
            return true;
        } catch (Exception unused) {
            Logging.d(TAG, "fail to convert google dav1d dec enable");
            return true;
        }
    }

    private String parseSkipCodecByName(Map<String, String> map) {
        try {
            String str = map.get(VideoCodecInfo.KEY_AV_DEC_VIDEO_SKIP_HWDEC_BY_NAME);
            if (str != null && !TextUtils.isEmpty(str)) {
                Logging.d(TAG, "get skip name: " + str);
                return str;
            }
            return null;
        } catch (Exception unused) {
            Logging.d(TAG, "fail to convert skip codec name");
            return null;
        }
    }

    private boolean isH264HighProfileSupported(MediaCodecInfo mediaCodecInfo) {
        String name = mediaCodecInfo.getName();
        if (name.startsWith("OMX.qcom.")) {
            return true;
        }
        return Build.VERSION.SDK_INT >= 23 && name.startsWith("OMX.Exynos.");
    }

    @Override // io.agora.base.internal.video.VideoDecoderFactory
    public VideoDecoder createDecoder(String str) {
        throw new UnsupportedOperationException("Deprecated and not implemented.");
    }

    @Override // io.agora.base.internal.video.VideoDecoderFactory
    public VideoDecoder createDecoder(VideoCodecInfo videoCodecInfo, boolean z) {
        return createDecoder(videoCodecInfo);
    }
}
