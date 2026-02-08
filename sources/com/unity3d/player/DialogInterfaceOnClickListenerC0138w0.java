package com.unity3d.player;

import android.content.DialogInterface;

/* renamed from: com.unity3d.player.w0, reason: case insensitive filesystem */
/* loaded from: classes2.dex */
final class DialogInterfaceOnClickListenerC0138w0 implements DialogInterface.OnClickListener {

    /* renamed from: a, reason: collision with root package name */
    final /* synthetic */ UnityPlayer f285a;

    DialogInterfaceOnClickListenerC0138w0(UnityPlayer unityPlayer) {
        this.f285a = unityPlayer;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i) {
        this.f285a.finish();
    }
}
