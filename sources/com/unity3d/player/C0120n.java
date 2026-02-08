package com.unity3d.player;

import android.app.Activity;
import android.content.Context;
import android.os.Looper;
import com.google.android.play.core.assetpacks.AssetPackLocation;
import com.google.android.play.core.assetpacks.AssetPackManager;
import com.google.android.play.core.assetpacks.AssetPackManagerFactory;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;

/* renamed from: com.unity3d.player.n, reason: case insensitive filesystem */
/* loaded from: classes2.dex */
final class C0120n {
    private static C0120n d;

    /* renamed from: a, reason: collision with root package name */
    private AssetPackManager f268a;
    private HashSet b;
    private Object c;

    private C0120n(Context context) {
        if (d != null) {
            throw new RuntimeException("AssetPackManagerWrapper should be created only once. Use getInstance() instead.");
        }
        this.f268a = AssetPackManagerFactory.getInstance(context);
        this.b = new HashSet();
    }

    public static C0120n a(Context context) {
        if (d == null) {
            d = new C0120n(context);
        }
        return d;
    }

    public final Object a(IAssetPackManagerDownloadStatusCallback iAssetPackManagerDownloadStatusCallback) {
        C0108h c0108h = new C0108h(this, iAssetPackManagerDownloadStatusCallback, Looper.myLooper());
        this.f268a.registerListener(c0108h);
        return c0108h;
    }

    public final String a(String str) {
        AssetPackLocation packLocation = this.f268a.getPackLocation(str);
        return packLocation == null ? "" : packLocation.assetsPath();
    }

    public final void a(Activity activity, IAssetPackManagerMobileDataConfirmationCallback iAssetPackManagerMobileDataConfirmationCallback) {
        this.f268a.showCellularDataConfirmation(activity).addOnSuccessListener(new C0112j(iAssetPackManagerMobileDataConfirmationCallback));
    }

    public final void a(Object obj) {
        if (obj instanceof C0108h) {
            this.f268a.unregisterListener((C0108h) obj);
        }
    }

    public final void a(String[] strArr) {
        this.f268a.cancel(Arrays.asList(strArr));
    }

    public final void a(String[] strArr, IAssetPackManagerDownloadStatusCallback iAssetPackManagerDownloadStatusCallback) {
        for (String str : strArr) {
            this.f268a.getPackStates(Collections.singletonList(str)).addOnCompleteListener(new C0114k(str, iAssetPackManagerDownloadStatusCallback));
        }
    }

    public final void a(String[] strArr, IAssetPackManagerStatusQueryCallback iAssetPackManagerStatusQueryCallback) {
        this.f268a.getPackStates(Arrays.asList(strArr)).addOnCompleteListener(new C0118m(strArr, iAssetPackManagerStatusQueryCallback));
    }

    public final void b(String str) {
        this.f268a.removePack(str);
    }
}
