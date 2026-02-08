package com.unity3d.player;

import android.view.KeyEvent;
import android.widget.TextView;

/* loaded from: classes2.dex */
final class Q implements TextView.OnEditorActionListener {

    /* renamed from: a, reason: collision with root package name */
    final /* synthetic */ S f220a;

    Q(S s) {
        this.f220a = s;
    }

    @Override // android.widget.TextView.OnEditorActionListener
    public final boolean onEditorAction(TextView textView, int i, KeyEvent keyEvent) {
        if (i == 6) {
            S s = this.f220a;
            s.a(s.b(), false);
        }
        return false;
    }
}
