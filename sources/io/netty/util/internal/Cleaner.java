package io.netty.util.internal;

import java.nio.ByteBuffer;

/* loaded from: expose-release.aar:classes.jar:io/netty/util/internal/Cleaner.class */
interface Cleaner {
    void freeDirectBuffer(ByteBuffer byteBuffer);
}
