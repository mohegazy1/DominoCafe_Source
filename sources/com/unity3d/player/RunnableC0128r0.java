package com.unity3d.player;

import android.widget.EditText;

/* renamed from: com.unity3d.player.r0, reason: case insensitive filesystem */
/* loaded from: classes2.dex */
final class RunnableC0128r0 implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    final /* synthetic */ String f276a;
    final /* synthetic */ UnityPlayer b;

    RunnableC0128r0(UnityPlayer unityPlayer, String str) {
        this.b = unityPlayer;
        this.f276a = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        String str;
        EditText editText;
        S s = this.b.mSoftInput;
        if (s == null || (str = this.f276a) == null || (editText = s.c) == null) {
            return;
        }
        editText.setText(str);
        s.c.setSelection(str.length());
    }
}
