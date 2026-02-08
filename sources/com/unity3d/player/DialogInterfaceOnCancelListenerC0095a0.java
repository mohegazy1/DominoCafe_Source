package com.unity3d.player;

import android.content.DialogInterface;

/* renamed from: com.unity3d.player.a0, reason: case insensitive filesystem */
/* loaded from: classes2.dex */
final class DialogInterfaceOnCancelListenerC0095a0 implements DialogInterface.OnCancelListener {

    /* renamed from: a, reason: collision with root package name */
    final /* synthetic */ C0099c0 f239a;

    DialogInterfaceOnCancelListenerC0095a0(C0099c0 c0099c0) {
        this.f239a = c0099c0;
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public final void onCancel(DialogInterface dialogInterface) {
        F f = this.f239a.f;
        if (f != null) {
            ((C0117l0) f).a();
        }
    }
}
