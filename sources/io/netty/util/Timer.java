package io.netty.util;

import java.util.Set;
import java.util.concurrent.TimeUnit;

/* loaded from: expose-release.aar:classes.jar:io/netty/util/Timer.class */
public interface Timer {
    Timeout newTimeout(TimerTask timerTask, long j, TimeUnit timeUnit);

    Set<Timeout> stop();
}
