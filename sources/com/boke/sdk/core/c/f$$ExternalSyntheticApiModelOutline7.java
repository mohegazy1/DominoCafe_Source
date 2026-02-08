package com.boke.sdk.core.c;

import android.app.ApplicationExitInfo;
import android.app.Notification;
import android.app.NotificationChannel;
import android.content.Context;
import android.view.autofill.AutofillManager;
import dalvik.system.DelegateLastClassLoader;
import java.nio.file.attribute.AclEntryPermission;
import java.util.Comparator;
import java.util.PriorityQueue;
import java.util.stream.Stream;

/* compiled from: D8$$SyntheticClass */
/* loaded from: classes.dex */
public final /* synthetic */ class f$$ExternalSyntheticApiModelOutline7 {
    public static /* bridge */ /* synthetic */ ApplicationExitInfo m(Object obj) {
        return (ApplicationExitInfo) obj;
    }

    public static /* synthetic */ Notification.Builder m(Context context, String str) {
        return new Notification.Builder(context, str);
    }

    public static /* synthetic */ NotificationChannel m(String str, CharSequence charSequence, int i) {
        return new NotificationChannel(str, charSequence, i);
    }

    /* renamed from: m, reason: collision with other method in class */
    public static /* bridge */ /* synthetic */ AutofillManager m305m(Object obj) {
        return (AutofillManager) obj;
    }

    public static /* synthetic */ DelegateLastClassLoader m(String str, ClassLoader classLoader) {
        return new DelegateLastClassLoader(str, classLoader);
    }

    /* renamed from: m, reason: collision with other method in class */
    public static /* bridge */ /* synthetic */ Class m307m() {
        return AutofillManager.class;
    }

    /* renamed from: m, reason: collision with other method in class */
    public static /* synthetic */ PriorityQueue m315m(Comparator comparator) {
        return new PriorityQueue(comparator);
    }

    /* renamed from: m, reason: collision with other method in class */
    public static /* bridge */ /* synthetic */ Stream m319m(Object obj) {
        return (Stream) obj;
    }

    /* renamed from: m, reason: collision with other method in class */
    public static /* synthetic */ void m320m() {
    }

    public static /* bridge */ /* synthetic */ Class m$1() {
        return AclEntryPermission.class;
    }

    /* renamed from: m$1, reason: collision with other method in class */
    public static /* synthetic */ void m330m$1() {
    }

    public static /* synthetic */ void m$2() {
    }

    public static /* synthetic */ void m$3() {
    }
}
