package io.agora.mediaplayer.data;

import io.agora.mediaplayer.IMediaPlayerCustomDataProvider;

/* loaded from: classes2.dex */
public class MediaPlayerSource {
    Boolean isAgoraSource;
    Boolean isLiveSource;
    long startPos = 0;
    boolean enableCache = false;
    boolean enableMultiAudioTrack = false;
    String url = null;
    String uri = null;
    boolean autoPlay = true;
    IMediaPlayerCustomDataProvider provider = null;

    public void enableAgoraSource(boolean isAgoraSource) {
        this.isAgoraSource = Boolean.valueOf(isAgoraSource);
    }

    public void enableLiveSource(boolean isLiveSource) {
        this.isLiveSource = Boolean.valueOf(isLiveSource);
    }

    public IMediaPlayerCustomDataProvider getProvider() {
        return this.provider;
    }

    public long getStartPos() {
        return this.startPos;
    }

    public String getUri() {
        return this.uri;
    }

    public String getUrl() {
        return this.url;
    }

    public Boolean isAgoraSource() {
        return this.isAgoraSource;
    }

    public boolean isAutoPlay() {
        return this.autoPlay;
    }

    public boolean isEnableCache() {
        return this.enableCache;
    }

    public boolean isEnableMultiAudioTrack() {
        return this.enableMultiAudioTrack;
    }

    public Boolean isLiveSource() {
        return this.isLiveSource;
    }

    public void setAutoPlay(boolean autoPlay) {
        this.autoPlay = autoPlay;
    }

    public void setEnableCache(boolean enableCache) {
        this.enableCache = enableCache;
    }

    public void setEnableMultiAudioTrack(boolean enableMultiAudioTrack) {
        this.enableMultiAudioTrack = enableMultiAudioTrack;
    }

    public void setProvider(IMediaPlayerCustomDataProvider provider) {
        this.provider = provider;
    }

    public void setStartPos(long startPos) {
        this.startPos = startPos;
    }

    public void setUri(String uri) {
        this.uri = uri;
    }

    public void setUrl(String url) {
        this.url = url;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("MediaPlayerSource{url='");
        sb.append(this.url);
        sb.append("', uri='");
        sb.append(this.uri);
        sb.append("', startPos=");
        sb.append(this.startPos);
        sb.append(", enableCache=");
        sb.append(this.enableCache);
        sb.append(", autoPlay=");
        sb.append(this.autoPlay);
        sb.append(", enableMultiAudioTrack=");
        sb.append(this.enableMultiAudioTrack);
        sb.append(", isLiveSource=");
        Boolean bool = this.isLiveSource;
        Boolean bool2 = null;
        if (bool != null) {
            bool.booleanValue();
        } else {
            bool = null;
        }
        sb.append(bool);
        sb.append(", isAgoraSource=");
        Boolean bool3 = this.isAgoraSource;
        if (bool3 != null) {
            bool3.booleanValue();
            bool2 = bool3;
        }
        sb.append(bool2);
        sb.append(", provider=");
        sb.append(this.provider);
        sb.append('}');
        return sb.toString();
    }
}
