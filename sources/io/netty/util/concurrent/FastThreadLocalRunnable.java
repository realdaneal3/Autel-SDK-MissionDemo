package io.netty.util.concurrent;

import io.netty.util.internal.ObjectUtil;

/* loaded from: expose-release.aar:classes.jar:io/netty/util/concurrent/FastThreadLocalRunnable.class */
final class FastThreadLocalRunnable implements Runnable {
    private final Runnable runnable;

    private FastThreadLocalRunnable(Runnable runnable) {
        this.runnable = (Runnable) ObjectUtil.checkNotNull(runnable, "runnable");
    }

    public static Runnable wrap(Runnable runnable) {
        if (!(runnable instanceof FastThreadLocalRunnable)) {
            runnable = new FastThreadLocalRunnable(runnable);
        }
        return runnable;
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [java.lang.Runnable, java.lang.Throwable] */
    @Override // java.lang.Runnable
    public void run() {
        ?? r0 = this.runnable;
        r0.run();
        FastThreadLocal.removeAll();
    }
}
