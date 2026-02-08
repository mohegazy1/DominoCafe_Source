package com.unity3d.player;

import android.content.DialogInterface;

/* loaded from: classes2.dex */
final class Y implements DialogInterface.OnDismissListener {

    /* renamed from: a, reason: collision with root package name */
    final /* synthetic */ C0099c0 f234a;

    Y(C0099c0 c0099c0) {
        this.f234a = c0099c0;
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        this.f234a.invokeOnClose();
    }
}
