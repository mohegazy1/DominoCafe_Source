package com.big.ludocafe.thread;

/* loaded from: classes.dex */
public class ThreadPoolHelper {
    private static GameThreadPoolExecutor threadPoolExecutorCommon;

    public static void initThreadPool() {
        threadPoolExecutorCommon = new GameThreadPoolExecutor(0, Integer.MAX_VALUE, 60L);
    }

    public static void executeCommonRunnable(Runnable runnable) {
        GameThreadPoolExecutor gameThreadPoolExecutor = threadPoolExecutorCommon;
        if (gameThreadPoolExecutor == null) {
            return;
        }
        gameThreadPoolExecutor.execute(runnable);
    }
}
