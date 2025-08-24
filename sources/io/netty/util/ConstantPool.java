package io.netty.util;

import io.netty.util.Constant;
import io.netty.util.internal.ObjectUtil;
import io.netty.util.internal.PlatformDependent;
import java.util.concurrent.ConcurrentMap;
import java.util.concurrent.atomic.AtomicInteger;

/* loaded from: expose-release.aar:classes.jar:io/netty/util/ConstantPool.class */
public abstract class ConstantPool<T extends Constant<T>> {
    private final ConcurrentMap<String, T> constants = PlatformDependent.newConcurrentHashMap();
    private final AtomicInteger nextId = new AtomicInteger(1);

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v8, types: [io.netty.util.Constant] */
    private T getOrCreate(String str) {
        T t = this.constants.get(str);
        T t2 = t;
        if (t == null) {
            T t3 = (T) newConstant(nextId(), str);
            ?? r0 = (Constant) this.constants.putIfAbsent(str, t3);
            t2 = r0;
            if (r0 == 0) {
                return t3;
            }
        }
        return t2;
    }

    private T createOrThrow(String str) {
        if (this.constants.get(str) == null) {
            T t = (T) newConstant(nextId(), str);
            if (((Constant) this.constants.putIfAbsent(str, t)) == null) {
                return t;
            }
        }
        throw new IllegalArgumentException(String.format("'%s' is already in use", str));
    }

    private static String checkNotNullAndNotEmpty(String str) {
        ObjectUtil.checkNotNull(str, "name");
        if (str.isEmpty()) {
            throw new IllegalArgumentException("empty name");
        }
        return str;
    }

    public T valueOf(Class<?> cls, String str) {
        if (cls == null) {
            throw new NullPointerException("firstNameComponent");
        }
        if (str != null) {
            return (T) valueOf(cls.getName() + '#' + str);
        }
        throw new NullPointerException("secondNameComponent");
    }

    public T valueOf(String str) {
        checkNotNullAndNotEmpty(str);
        return (T) getOrCreate(str);
    }

    public boolean exists(String str) {
        checkNotNullAndNotEmpty(str);
        return this.constants.containsKey(str);
    }

    public T newInstance(String str) {
        checkNotNullAndNotEmpty(str);
        return (T) createOrThrow(str);
    }

    public abstract T newConstant(int i, String str);

    @Deprecated
    public final int nextId() {
        return this.nextId.getAndIncrement();
    }
}
