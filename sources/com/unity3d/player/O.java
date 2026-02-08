package com.unity3d.player;

/* loaded from: classes2.dex */
final class O implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    final long f214a;
    final long b;

    public O(long j, long j2) {
        this.f214a = j;
        this.b = j2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (ReflectionHelper.beginProxyCall(this.f214a)) {
            try {
                ReflectionHelper.nativeProxyFinalize(this.b);
            } finally {
                ReflectionHelper.endProxyCall();
            }
        }
    }
}
