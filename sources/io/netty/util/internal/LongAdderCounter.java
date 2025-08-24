package io.netty.util.internal;

import java.util.concurrent.atomic.LongAdder;

/* loaded from: expose-release.aar:classes.jar:io/netty/util/internal/LongAdderCounter.class */
final class LongAdderCounter extends LongAdder implements LongCounter {
    @Override // io.netty.util.internal.LongCounter
    public long value() {
        return longValue();
    }
}
