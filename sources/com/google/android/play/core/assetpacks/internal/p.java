package com.google.android.play.core.assetpacks.internal;

import com.google.android.gms.tasks.TaskCompletionSource;

/* compiled from: com.google.android.play:asset-delivery@@2.2.2 */
/* loaded from: classes2.dex */
public abstract class p implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    private final TaskCompletionSource f160a;

    p() {
        this.f160a = null;
    }

    public p(TaskCompletionSource taskCompletionSource) {
        this.f160a = taskCompletionSource;
    }

    protected abstract void a();

    final TaskCompletionSource b() {
        return this.f160a;
    }

    public final void c(Exception exc) {
        TaskCompletionSource taskCompletionSource = this.f160a;
        if (taskCompletionSource != null) {
            taskCompletionSource.trySetException(exc);
        }
    }

    @Override // java.lang.Runnable
    public final void run() {
        try {
            a();
        } catch (Exception e) {
            c(e);
        }
    }
}
