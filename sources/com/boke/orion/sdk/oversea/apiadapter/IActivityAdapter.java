package com.boke.orion.sdk.oversea.apiadapter;

import android.app.Activity;
import android.app.Application;

/* loaded from: classes.dex */
public interface IActivityAdapter {
    void onApplicationCreate(Application application);

    void onCreate(Activity activity);

    void onDestroy(Activity activity);

    void onPause(Activity activity);

    void onRestart(Activity activity);

    void onResume(Activity activity);

    void onStart(Activity activity);

    void onStop(Activity activity);
}
