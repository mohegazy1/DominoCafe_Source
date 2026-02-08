package com.unity3d.player;

/* loaded from: classes2.dex */
final class G0 implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    final /* synthetic */ int f197a;
    final /* synthetic */ UnityPlayer b;

    G0(UnityPlayer unityPlayer, int i) {
        this.b = unityPlayer;
        this.f197a = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        try {
            UnityPlayer unityPlayer = this.b;
            AbstractC0098c.a(unityPlayer.mActivity, unityPlayer, this.f197a);
        } catch (Exception e) {
            AbstractC0143z.Log(6, "Exception when opening Activity Indicator " + e);
        }
    }
}
