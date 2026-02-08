package com.unity3d.player;

import android.os.Handler;
import android.os.Looper;
import com.google.android.play.core.assetpacks.AssetPackState;
import com.google.android.play.core.assetpacks.AssetPackStateUpdateListener;
import java.util.HashSet;
import java.util.Set;

/* renamed from: com.unity3d.player.h, reason: case insensitive filesystem */
/* loaded from: classes2.dex */
final class C0108h implements AssetPackStateUpdateListener {

    /* renamed from: a, reason: collision with root package name */
    private HashSet f255a;
    private Looper b;
    final /* synthetic */ C0120n c;

    public C0108h(C0120n c0120n, IAssetPackManagerDownloadStatusCallback iAssetPackManagerDownloadStatusCallback, Looper looper) {
        this.c = c0120n;
        HashSet hashSet = new HashSet();
        this.f255a = hashSet;
        hashSet.add(iAssetPackManagerDownloadStatusCallback);
        this.b = looper;
    }

    public final synchronized void a(IAssetPackManagerDownloadStatusCallback iAssetPackManagerDownloadStatusCallback) {
        this.f255a.add(iAssetPackManagerDownloadStatusCallback);
    }

    @Override // com.google.android.play.core.listener.StateUpdatedListener
    public final void onStateUpdate(AssetPackState assetPackState) {
        AssetPackState assetPackState2 = assetPackState;
        synchronized (this) {
            if (assetPackState2.status() == 4 || assetPackState2.status() == 5 || assetPackState2.status() == 0) {
                synchronized (C0120n.d) {
                    this.c.b.remove(assetPackState2.name());
                    if (this.c.b.isEmpty()) {
                        C0120n c0120n = this.c;
                        c0120n.a(c0120n.c);
                        this.c.c = null;
                    }
                }
            }
            if (this.f255a.size() == 0) {
                return;
            }
            new Handler(this.b).post(new RunnableC0106g((Set) this.f255a.clone(), assetPackState2.name(), assetPackState2.status(), assetPackState2.totalBytesToDownload(), assetPackState2.bytesDownloaded(), assetPackState2.transferProgressPercentage(), assetPackState2.errorCode()));
        }
    }
}
