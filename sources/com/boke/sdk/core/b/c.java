package com.boke.sdk.core.b;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* loaded from: classes.dex */
class c {

    /* renamed from: a, reason: collision with root package name */
    private static volatile ExecutorService f28a;

    static class a implements ThreadFactory {

        /* renamed from: a, reason: collision with root package name */
        private final String f29a;

        a(String str) {
            this.f29a = str;
        }

        @Override // java.util.concurrent.ThreadFactory
        public Thread newThread(Runnable runnable) {
            return new Thread(runnable, this.f29a);
        }
    }

    private c() {
    }

    private static ExecutorService a() {
        if (f28a == null) {
            synchronized (c.class) {
                if (f28a == null) {
                    f28a = new ThreadPoolExecutor(2, 2, 0L, TimeUnit.MILLISECONDS, new LinkedBlockingQueue(), new a("BokeSDKThread"));
                }
            }
        }
        return f28a;
    }

    static void a(Runnable runnable) {
        a().execute(runnable);
    }
}
