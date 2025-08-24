package io.netty.util;

import io.netty.handler.ssl.SslContext;
import java.util.concurrent.atomic.AtomicReference;
import java.util.concurrent.atomic.AtomicReferenceArray;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* loaded from: expose-release.aar:classes.jar:io/netty/util/DefaultAttributeMap.class */
public class DefaultAttributeMap implements AttributeMap {
    private static final AtomicReferenceFieldUpdater<DefaultAttributeMap, AtomicReferenceArray> updater = AtomicReferenceFieldUpdater.newUpdater(DefaultAttributeMap.class, AtomicReferenceArray.class, "attributes");
    private static final int BUCKET_SIZE = 4;
    private static final int MASK = 3;
    private volatile AtomicReferenceArray<DefaultAttribute<?>> attributes;

    /* loaded from: expose-release.aar:classes.jar:io/netty/util/DefaultAttributeMap$DefaultAttribute.class */
    public static final class DefaultAttribute<T> extends AtomicReference<T> implements Attribute<T> {
        private static final long serialVersionUID = -2661411462200283011L;
        private final DefaultAttribute<?> head;
        private final AttributeKey<T> key;
        private DefaultAttribute<?> prev;
        private DefaultAttribute<?> next;
        private volatile boolean removed;

        public DefaultAttribute(DefaultAttribute<?> defaultAttribute, AttributeKey<T> attributeKey) {
            this.head = defaultAttribute;
            this.key = attributeKey;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public DefaultAttribute() {
            this.head = this;
            this.key = null;
        }

        /* JADX WARN: Multi-variable type inference failed */
        private void remove0() {
            synchronized (this.head) {
                DefaultAttribute<?> defaultAttribute = this.prev;
                if (defaultAttribute == null) {
                    return;
                }
                defaultAttribute.next = this.next;
                DefaultAttribute<?> defaultAttribute2 = this.next;
                if (defaultAttribute2 != null) {
                    defaultAttribute2.prev = defaultAttribute;
                }
                this.prev = null;
                this.next = null;
            }
        }

        @Override // io.netty.util.Attribute
        public AttributeKey<T> key() {
            return this.key;
        }

        @Override // io.netty.util.Attribute
        public T setIfAbsent(T t) {
            while (!compareAndSet(null, t)) {
                T t2 = get();
                if (t2 != null) {
                    return t2;
                }
            }
            return null;
        }

        @Override // io.netty.util.Attribute
        public T getAndRemove() {
            this.removed = true;
            T andSet = getAndSet(null);
            remove0();
            return andSet;
        }

        @Override // io.netty.util.Attribute
        public void remove() {
            this.removed = true;
            set(null);
            remove0();
        }
    }

    private static int index(AttributeKey<?> attributeKey) {
        return attributeKey.id() & 3;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v15 */
    /* JADX WARN: Type inference failed for: r0v8 */
    /* JADX WARN: Type inference failed for: r0v9, types: [java.lang.Throwable] */
    @Override // io.netty.util.AttributeMap, io.netty.channel.ChannelHandlerContext
    public <T> Attribute<T> attr(AttributeKey<T> attributeKey) {
        DefaultAttribute defaultAttribute;
        if (attributeKey == null) {
            throw new NullPointerException(SslContext.ALIAS);
        }
        AtomicReferenceArray<DefaultAttribute<?>> atomicReferenceArray = this.attributes;
        AtomicReferenceArray<DefaultAttribute<?>> atomicReferenceArray2 = atomicReferenceArray;
        if (atomicReferenceArray == null) {
            atomicReferenceArray2 = atomicReferenceArray;
            AtomicReferenceArray<DefaultAttribute<?>> atomicReferenceArray3 = new AtomicReferenceArray<>(4);
            if (!updater.compareAndSet(this, null, atomicReferenceArray2)) {
                atomicReferenceArray2 = this.attributes;
            }
        }
        int iIndex = index(attributeKey);
        DefaultAttribute<?> defaultAttribute2 = atomicReferenceArray2.get(iIndex);
        DefaultAttribute<?> defaultAttribute3 = defaultAttribute2;
        if (defaultAttribute2 == null) {
            DefaultAttribute<?> defaultAttribute4 = new DefaultAttribute<>();
            DefaultAttribute defaultAttribute5 = new DefaultAttribute(defaultAttribute4, attributeKey);
            ((DefaultAttribute) defaultAttribute4).next = defaultAttribute5;
            defaultAttribute5.prev = defaultAttribute4;
            if (atomicReferenceArray2.compareAndSet(iIndex, null, defaultAttribute4)) {
                return defaultAttribute5;
            }
            defaultAttribute3 = atomicReferenceArray2.get(iIndex);
        }
        synchronized (defaultAttribute3) {
            ?? r0 = defaultAttribute3;
            while (true) {
                DefaultAttribute defaultAttribute6 = r0;
                defaultAttribute = defaultAttribute6.next;
                if (defaultAttribute == null) {
                    DefaultAttribute<?> defaultAttribute7 = defaultAttribute3;
                    DefaultAttribute defaultAttribute8 = new DefaultAttribute(defaultAttribute3, attributeKey);
                    defaultAttribute6.next = defaultAttribute8;
                    defaultAttribute8.prev = defaultAttribute6;
                    return defaultAttribute8;
                }
                if (defaultAttribute.key != attributeKey || defaultAttribute.removed) {
                    r0 = defaultAttribute;
                }
            }
        }
        return defaultAttribute;
    }

    /* JADX WARN: Type inference failed for: r0v6, types: [io.netty.util.DefaultAttributeMap$DefaultAttribute, java.lang.Throwable] */
    @Override // io.netty.util.AttributeMap, io.netty.channel.ChannelHandlerContext
    public <T> boolean hasAttr(AttributeKey<T> attributeKey) {
        ?? r0;
        if (attributeKey == null) {
            throw new NullPointerException(SslContext.ALIAS);
        }
        AtomicReferenceArray<DefaultAttribute<?>> atomicReferenceArray = this.attributes;
        if (atomicReferenceArray == null || (r0 = (DefaultAttribute) atomicReferenceArray.get(index(attributeKey))) == 0) {
            return false;
        }
        synchronized (r0) {
            DefaultAttribute defaultAttribute = ((DefaultAttribute) r0).next;
            while (true) {
                DefaultAttribute defaultAttribute2 = defaultAttribute;
                if (defaultAttribute2 == null) {
                    return false;
                }
                if (defaultAttribute2.key == attributeKey && !defaultAttribute2.removed) {
                    return true;
                }
                defaultAttribute = defaultAttribute2.next;
            }
        }
    }
}
