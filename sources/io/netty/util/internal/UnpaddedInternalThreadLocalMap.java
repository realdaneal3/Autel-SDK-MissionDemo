package io.netty.util.internal;

import java.nio.charset.Charset;
import java.nio.charset.CharsetDecoder;
import java.nio.charset.CharsetEncoder;
import java.util.ArrayList;
import java.util.Map;
import java.util.concurrent.atomic.AtomicInteger;

/* loaded from: expose-release.aar:classes.jar:io/netty/util/internal/UnpaddedInternalThreadLocalMap.class */
class UnpaddedInternalThreadLocalMap {
    public static final ThreadLocal<InternalThreadLocalMap> slowThreadLocalMap = new ThreadLocal<>();
    public static final AtomicInteger nextIndex = new AtomicInteger();
    public Object[] indexedVariables;
    public int futureListenerStackDepth;
    public int localChannelReaderStackDepth;
    public Map<Class<?>, Boolean> handlerSharableCache;
    public IntegerHolder counterHashCode;
    public ThreadLocalRandom random;
    public Map<Class<?>, TypeParameterMatcher> typeParameterMatcherGetCache;
    public Map<Class<?>, Map<String, TypeParameterMatcher>> typeParameterMatcherFindCache;
    public StringBuilder stringBuilder;
    public Map<Charset, CharsetEncoder> charsetEncoderCache;
    public Map<Charset, CharsetDecoder> charsetDecoderCache;
    public ArrayList<Object> arrayList;

    public UnpaddedInternalThreadLocalMap(Object[] objArr) {
        this.indexedVariables = objArr;
    }
}
