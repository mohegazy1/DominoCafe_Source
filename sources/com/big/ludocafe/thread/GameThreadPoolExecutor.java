package com.big.ludocafe.thread;

import java.util.concurrent.SynchronousQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* loaded from: classes.dex */
public class GameThreadPoolExecutor extends ThreadPoolExecutor {
    public GameThreadPoolExecutor(int i, int i2, long j) {
        super(i, i2, j, TimeUnit.SECONDS, new SynchronousQueue());
    }

    @Override // java.util.concurrent.ThreadPoolExecutor, java.util.concurrent.Executor
    public void execute(Runnable runnable) {
        if (getActiveCount() >= getPoolSize() || !getQueue().offer(runnable)) {
            super.execute(runnable);
        }
    }
}
