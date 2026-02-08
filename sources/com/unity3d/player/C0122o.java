package com.unity3d.player;

import android.database.ContentObserver;
import android.media.AudioManager;
import android.net.Uri;
import android.os.Handler;

/* renamed from: com.unity3d.player.o, reason: case insensitive filesystem */
/* loaded from: classes2.dex */
final class C0122o extends ContentObserver {

    /* renamed from: a, reason: collision with root package name */
    private final InterfaceC0124p f270a;
    private final AudioManager b;
    private final int c;
    private int d;

    public C0122o(Handler handler, AudioManager audioManager, InterfaceC0124p interfaceC0124p) {
        super(handler);
        this.b = audioManager;
        this.c = 3;
        this.f270a = interfaceC0124p;
        this.d = audioManager.getStreamVolume(3);
    }

    @Override // android.database.ContentObserver
    public final boolean deliverSelfNotifications() {
        return super.deliverSelfNotifications();
    }

    @Override // android.database.ContentObserver
    public final void onChange(boolean z, Uri uri) {
        int streamVolume;
        AudioManager audioManager = this.b;
        if (audioManager == null || this.f270a == null || (streamVolume = audioManager.getStreamVolume(this.c)) == this.d) {
            return;
        }
        this.d = streamVolume;
        this.f270a.onAudioVolumeChanged(streamVolume);
    }
}
