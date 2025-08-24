package io.netty.handler.codec;

import io.netty.handler.codec.Headers;
import io.netty.util.HashingStrategy;
import io.netty.util.internal.MathUtil;
import io.netty.util.internal.ObjectUtil;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Set;

/* loaded from: expose-release.aar:classes.jar:io/netty/handler/codec/DefaultHeaders.class */
public class DefaultHeaders<K, V, T extends Headers<K, V, T>> implements Headers<K, V, T> {
    public static final int HASH_CODE_SEED = -1028477387;
    private final HeaderEntry<K, V>[] entries;
    public final HeaderEntry<K, V> head;
    private final byte hashMask;
    private final ValueConverter<V> valueConverter;
    private final NameValidator<K> nameValidator;
    private final HashingStrategy<K> hashingStrategy;
    public int size;

    /* loaded from: expose-release.aar:classes.jar:io/netty/handler/codec/DefaultHeaders$HeaderEntry.class */
    public static class HeaderEntry<K, V> implements Map.Entry<K, V> {
        public final int hash;
        public final K key;
        public V value;
        public HeaderEntry<K, V> next;
        public HeaderEntry<K, V> before;
        public HeaderEntry<K, V> after;

        public HeaderEntry(int i, K k) {
            this.hash = i;
            this.key = k;
        }

        public HeaderEntry(int i, K k, V v, HeaderEntry<K, V> headerEntry, HeaderEntry<K, V> headerEntry2) {
            this.hash = i;
            this.key = k;
            this.value = v;
            this.next = headerEntry;
            this.after = headerEntry2;
            this.before = headerEntry2.before;
            pointNeighborsToThis();
        }

        public HeaderEntry() {
            this.hash = -1;
            this.key = null;
            this.after = this;
            this.before = this;
        }

        public final void pointNeighborsToThis() {
            this.before.after = this;
            this.after.before = this;
        }

        public final HeaderEntry<K, V> before() {
            return this.before;
        }

        public final HeaderEntry<K, V> after() {
            return this.after;
        }

        public void remove() {
            HeaderEntry<K, V> headerEntry = this.before;
            headerEntry.after = this.after;
            this.after.before = headerEntry;
        }

        @Override // java.util.Map.Entry
        public final K getKey() {
            return this.key;
        }

        @Override // java.util.Map.Entry
        public final V getValue() {
            return this.value;
        }

        @Override // java.util.Map.Entry
        public final V setValue(V v) {
            ObjectUtil.checkNotNull(v, "value");
            V v2 = this.value;
            this.value = v;
            return v2;
        }

        public final String toString() {
            return this.key.toString() + '=' + this.value.toString();
        }

        @Override // java.util.Map.Entry
        public boolean equals(Object obj) {
            if (!(obj instanceof Map.Entry)) {
                return false;
            }
            Map.Entry entry = (Map.Entry) obj;
            if (getKey() != null ? getKey().equals(entry.getKey()) : entry.getKey() == null) {
                if (getValue() != null ? getValue().equals(entry.getValue()) : entry.getValue() == null) {
                    return true;
                }
            }
            return false;
        }

        @Override // java.util.Map.Entry
        public int hashCode() {
            K k = this.key;
            int iHashCode = k == null ? 0 : k.hashCode();
            V v = this.value;
            return iHashCode ^ (v == null ? 0 : v.hashCode());
        }
    }

    /* loaded from: expose-release.aar:classes.jar:io/netty/handler/codec/DefaultHeaders$HeaderIterator.class */
    public final class HeaderIterator implements Iterator<Map.Entry<K, V>> {
        private HeaderEntry<K, V> current;

        private HeaderIterator() {
            this.current = DefaultHeaders.this.head;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.current.after != DefaultHeaders.this.head;
        }

        @Override // java.util.Iterator
        public Map.Entry<K, V> next() {
            HeaderEntry<K, V> headerEntry = this.current.after;
            this.current = headerEntry;
            if (headerEntry != DefaultHeaders.this.head) {
                return headerEntry;
            }
            throw new NoSuchElementException();
        }

        @Override // java.util.Iterator
        public void remove() {
            throw new UnsupportedOperationException("read only");
        }
    }

    /* loaded from: expose-release.aar:classes.jar:io/netty/handler/codec/DefaultHeaders$NameValidator.class */
    public interface NameValidator<K> {
        public static final NameValidator NOT_NULL = new NameValidator() { // from class: io.netty.handler.codec.DefaultHeaders.NameValidator.1
            @Override // io.netty.handler.codec.DefaultHeaders.NameValidator
            public void validateName(Object obj) {
                ObjectUtil.checkNotNull(obj, "name");
            }
        };

        void validateName(K k);
    }

    /* loaded from: expose-release.aar:classes.jar:io/netty/handler/codec/DefaultHeaders$ValueIterator.class */
    public final class ValueIterator implements Iterator<V> {
        private final K name;
        private final int hash;
        private HeaderEntry<K, V> next;

        public ValueIterator(K k) {
            this.name = (K) ObjectUtil.checkNotNull(k, "name");
            int iHashCode = DefaultHeaders.this.hashingStrategy.hashCode(k);
            this.hash = iHashCode;
            calculateNext(DefaultHeaders.this.entries[DefaultHeaders.this.index(iHashCode)]);
        }

        private void calculateNext(HeaderEntry<K, V> headerEntry) {
            while (headerEntry != null) {
                if (headerEntry.hash == this.hash && DefaultHeaders.this.hashingStrategy.equals(this.name, headerEntry.key)) {
                    this.next = headerEntry;
                    return;
                }
                headerEntry = headerEntry.next;
            }
            this.next = null;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.next != null;
        }

        @Override // java.util.Iterator
        public V next() {
            if (!hasNext()) {
                throw new NoSuchElementException();
            }
            HeaderEntry<K, V> headerEntry = this.next;
            calculateNext(headerEntry.next);
            return headerEntry.value;
        }

        @Override // java.util.Iterator
        public void remove() {
            throw new UnsupportedOperationException("read only");
        }
    }

    public DefaultHeaders(ValueConverter<V> valueConverter) {
        this(HashingStrategy.JAVA_HASHER, valueConverter);
    }

    public DefaultHeaders(ValueConverter<V> valueConverter, NameValidator<K> nameValidator) {
        this(HashingStrategy.JAVA_HASHER, valueConverter, nameValidator);
    }

    public DefaultHeaders(HashingStrategy<K> hashingStrategy, ValueConverter<V> valueConverter) {
        this(hashingStrategy, valueConverter, NameValidator.NOT_NULL);
    }

    public DefaultHeaders(HashingStrategy<K> hashingStrategy, ValueConverter<V> valueConverter, NameValidator<K> nameValidator) {
        this(hashingStrategy, valueConverter, nameValidator, 16);
    }

    public DefaultHeaders(HashingStrategy<K> hashingStrategy, ValueConverter<V> valueConverter, NameValidator<K> nameValidator, int i) {
        this.valueConverter = (ValueConverter) ObjectUtil.checkNotNull(valueConverter, "valueConverter");
        this.nameValidator = (NameValidator) ObjectUtil.checkNotNull(nameValidator, "nameValidator");
        this.hashingStrategy = (HashingStrategy) ObjectUtil.checkNotNull(hashingStrategy, "nameHashingStrategy");
        HeaderEntry<K, V>[] headerEntryArr = new HeaderEntry[MathUtil.findNextPositivePowerOfTwo(Math.max(2, Math.min(i, 128)))];
        this.entries = headerEntryArr;
        this.hashMask = (byte) (headerEntryArr.length - 1);
        this.head = new HeaderEntry<>();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int index(int i) {
        return i & this.hashMask;
    }

    private void add0(int i, int i2, K k, V v) {
        HeaderEntry<K, V>[] headerEntryArr = this.entries;
        headerEntryArr[i2] = newHeaderEntry(i, k, v, headerEntryArr[i2]);
        this.size++;
    }

    private V remove0(int i, int i2, K k) {
        HeaderEntry<K, V> headerEntry = this.entries[i2];
        HeaderEntry<K, V> headerEntry2 = headerEntry;
        if (headerEntry == null) {
            return null;
        }
        V v = null;
        HeaderEntry<K, V> headerEntry3 = headerEntry2.next;
        while (true) {
            HeaderEntry<K, V> headerEntry4 = headerEntry3;
            if (headerEntry4 == null) {
                break;
            }
            if (headerEntry4.hash == i && this.hashingStrategy.equals(k, headerEntry4.key)) {
                v = headerEntry4.value;
                headerEntry2.next = headerEntry4.next;
                headerEntry4.remove();
                this.size--;
            } else {
                headerEntry2 = headerEntry4;
            }
            headerEntry3 = headerEntry2.next;
        }
        HeaderEntry<K, V> headerEntry5 = this.entries[i2];
        if (headerEntry5.hash == i && this.hashingStrategy.equals(k, headerEntry5.key)) {
            if (v == null) {
                v = headerEntry5.value;
            }
            this.entries[i2] = headerEntry5.next;
            headerEntry5.remove();
            this.size--;
        }
        return v;
    }

    private T thisT() {
        return this;
    }

    @Override // io.netty.handler.codec.Headers
    public V get(K k) {
        ObjectUtil.checkNotNull(k, "name");
        int iHashCode = this.hashingStrategy.hashCode(k);
        V v = null;
        for (HeaderEntry<K, V> headerEntry = this.entries[index(iHashCode)]; headerEntry != null; headerEntry = headerEntry.next) {
            if (headerEntry.hash == iHashCode && this.hashingStrategy.equals(k, headerEntry.key)) {
                v = headerEntry.value;
            }
        }
        return v;
    }

    @Override // io.netty.handler.codec.Headers
    public V get(K k, V v) {
        V v2 = get(k);
        return v2 == null ? v : v2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // io.netty.handler.codec.Headers
    public V getAndRemove(K k) {
        int iHashCode = this.hashingStrategy.hashCode(k);
        return (V) remove0(iHashCode, index(iHashCode), ObjectUtil.checkNotNull(k, "name"));
    }

    @Override // io.netty.handler.codec.Headers
    public V getAndRemove(K k, V v) {
        V andRemove = getAndRemove(k);
        return andRemove == null ? v : andRemove;
    }

    @Override // io.netty.handler.codec.Headers
    public List<V> getAll(K k) {
        ObjectUtil.checkNotNull(k, "name");
        LinkedList linkedList = new LinkedList();
        int iHashCode = this.hashingStrategy.hashCode(k);
        HeaderEntry<K, V> headerEntry = this.entries[index(iHashCode)];
        while (true) {
            HeaderEntry<K, V> headerEntry2 = headerEntry;
            if (headerEntry2 == null) {
                return linkedList;
            }
            if (headerEntry2.hash == iHashCode && this.hashingStrategy.equals(k, headerEntry2.key)) {
                linkedList.addFirst(headerEntry2.getValue());
            }
            headerEntry = headerEntry2.next;
        }
    }

    public Iterator<V> valueIterator(K k) {
        return new ValueIterator(k);
    }

    @Override // io.netty.handler.codec.Headers
    public List<V> getAllAndRemove(K k) {
        List<V> all = getAll(k);
        remove(k);
        return all;
    }

    @Override // io.netty.handler.codec.Headers
    public boolean contains(K k) {
        return get(k) != null;
    }

    @Override // io.netty.handler.codec.Headers
    public boolean containsObject(K k, Object obj) {
        return contains(k, this.valueConverter.convertObject(ObjectUtil.checkNotNull(obj, "value")));
    }

    @Override // io.netty.handler.codec.Headers
    public boolean containsBoolean(K k, boolean z) {
        return contains(k, this.valueConverter.convertBoolean(z));
    }

    @Override // io.netty.handler.codec.Headers
    public boolean containsByte(K k, byte b) {
        return contains(k, this.valueConverter.convertByte(b));
    }

    @Override // io.netty.handler.codec.Headers
    public boolean containsChar(K k, char c) {
        return contains(k, this.valueConverter.convertChar(c));
    }

    @Override // io.netty.handler.codec.Headers
    public boolean containsShort(K k, short s) {
        return contains(k, this.valueConverter.convertShort(s));
    }

    @Override // io.netty.handler.codec.Headers
    public boolean containsInt(K k, int i) {
        return contains(k, this.valueConverter.convertInt(i));
    }

    @Override // io.netty.handler.codec.Headers
    public boolean containsLong(K k, long j) {
        return contains(k, this.valueConverter.convertLong(j));
    }

    @Override // io.netty.handler.codec.Headers
    public boolean containsFloat(K k, float f) {
        return contains(k, this.valueConverter.convertFloat(f));
    }

    @Override // io.netty.handler.codec.Headers
    public boolean containsDouble(K k, double d) {
        return contains(k, this.valueConverter.convertDouble(d));
    }

    @Override // io.netty.handler.codec.Headers
    public boolean containsTimeMillis(K k, long j) {
        return contains(k, this.valueConverter.convertTimeMillis(j));
    }

    @Override // io.netty.handler.codec.Headers
    public boolean contains(K k, V v) {
        return contains(k, v, HashingStrategy.JAVA_HASHER);
    }

    public final boolean contains(K k, V v, HashingStrategy<? super V> hashingStrategy) {
        ObjectUtil.checkNotNull(k, "name");
        int iHashCode = this.hashingStrategy.hashCode(k);
        HeaderEntry<K, V> headerEntry = this.entries[index(iHashCode)];
        while (true) {
            HeaderEntry<K, V> headerEntry2 = headerEntry;
            if (headerEntry2 == null) {
                return false;
            }
            if (headerEntry2.hash == iHashCode && this.hashingStrategy.equals(k, headerEntry2.key) && hashingStrategy.equals(v, headerEntry2.value)) {
                return true;
            }
            headerEntry = headerEntry2.next;
        }
    }

    @Override // io.netty.handler.codec.Headers
    public int size() {
        return this.size;
    }

    @Override // io.netty.handler.codec.Headers
    public boolean isEmpty() {
        HeaderEntry<K, V> headerEntry = this.head;
        return headerEntry == headerEntry.after;
    }

    @Override // io.netty.handler.codec.Headers
    public Set<K> names() {
        if (isEmpty()) {
            return Collections.emptySet();
        }
        LinkedHashSet linkedHashSet = new LinkedHashSet(size());
        HeaderEntry<K, V> headerEntry = this.head.after;
        while (true) {
            HeaderEntry<K, V> headerEntry2 = headerEntry;
            if (headerEntry2 == this.head) {
                return linkedHashSet;
            }
            linkedHashSet.add(headerEntry2.getKey());
            headerEntry = headerEntry2.after;
        }
    }

    @Override // io.netty.handler.codec.Headers
    public T add(K k, V v) {
        this.nameValidator.validateName(k);
        ObjectUtil.checkNotNull(v, "value");
        int iHashCode = this.hashingStrategy.hashCode(k);
        add0(iHashCode, index(iHashCode), k, v);
        return (T) thisT();
    }

    @Override // io.netty.handler.codec.Headers
    public T add(K k, Iterable<? extends V> iterable) {
        this.nameValidator.validateName(k);
        int iHashCode = this.hashingStrategy.hashCode(k);
        int iIndex = index(iHashCode);
        Iterator<? extends V> it = iterable.iterator();
        while (it.hasNext()) {
            add0(iHashCode, iIndex, k, it.next());
        }
        return (T) thisT();
    }

    @Override // io.netty.handler.codec.Headers
    public T add(K k, V... vArr) {
        this.nameValidator.validateName(k);
        int iHashCode = this.hashingStrategy.hashCode(k);
        int iIndex = index(iHashCode);
        for (V v : vArr) {
            add0(iHashCode, iIndex, k, v);
        }
        return (T) thisT();
    }

    @Override // io.netty.handler.codec.Headers
    public T addObject(K k, Object obj) {
        return (T) add((DefaultHeaders<K, V, T>) k, (K) this.valueConverter.convertObject(ObjectUtil.checkNotNull(obj, "value")));
    }

    @Override // io.netty.handler.codec.Headers
    public T addObject(K k, Iterable<?> iterable) {
        Iterator<?> it = iterable.iterator();
        while (it.hasNext()) {
            addObject((DefaultHeaders<K, V, T>) k, it.next());
        }
        return (T) thisT();
    }

    @Override // io.netty.handler.codec.Headers
    public T addObject(K k, Object... objArr) {
        for (Object obj : objArr) {
            addObject((DefaultHeaders<K, V, T>) k, obj);
        }
        return (T) thisT();
    }

    @Override // io.netty.handler.codec.Headers
    public T addInt(K k, int i) {
        return (T) add((DefaultHeaders<K, V, T>) k, (K) this.valueConverter.convertInt(i));
    }

    @Override // io.netty.handler.codec.Headers
    public T addLong(K k, long j) {
        return (T) add((DefaultHeaders<K, V, T>) k, (K) this.valueConverter.convertLong(j));
    }

    @Override // io.netty.handler.codec.Headers
    public T addDouble(K k, double d) {
        return (T) add((DefaultHeaders<K, V, T>) k, (K) this.valueConverter.convertDouble(d));
    }

    @Override // io.netty.handler.codec.Headers
    public T addTimeMillis(K k, long j) {
        return (T) add((DefaultHeaders<K, V, T>) k, (K) this.valueConverter.convertTimeMillis(j));
    }

    @Override // io.netty.handler.codec.Headers
    public T addChar(K k, char c) {
        return (T) add((DefaultHeaders<K, V, T>) k, (K) this.valueConverter.convertChar(c));
    }

    @Override // io.netty.handler.codec.Headers
    public T addBoolean(K k, boolean z) {
        return (T) add((DefaultHeaders<K, V, T>) k, (K) this.valueConverter.convertBoolean(z));
    }

    @Override // io.netty.handler.codec.Headers
    public T addFloat(K k, float f) {
        return (T) add((DefaultHeaders<K, V, T>) k, (K) this.valueConverter.convertFloat(f));
    }

    @Override // io.netty.handler.codec.Headers
    public T addByte(K k, byte b) {
        return (T) add((DefaultHeaders<K, V, T>) k, (K) this.valueConverter.convertByte(b));
    }

    @Override // io.netty.handler.codec.Headers
    public T addShort(K k, short s) {
        return (T) add((DefaultHeaders<K, V, T>) k, (K) this.valueConverter.convertShort(s));
    }

    @Override // io.netty.handler.codec.Headers
    public T add(Headers<? extends K, ? extends V, ?> headers) {
        if (headers == this) {
            throw new IllegalArgumentException("can't add to itself.");
        }
        addImpl(headers);
        return (T) thisT();
    }

    public void addImpl(Headers<? extends K, ? extends V, ?> headers) {
        if (!(headers instanceof DefaultHeaders)) {
            for (Map.Entry<? extends K, ? extends V> entry : headers) {
                add((DefaultHeaders<K, V, T>) entry.getKey(), (K) entry.getValue());
            }
            return;
        }
        DefaultHeaders defaultHeaders = (DefaultHeaders) headers;
        HeaderEntry<K, V> headerEntry = defaultHeaders.head.after;
        if (defaultHeaders.hashingStrategy != this.hashingStrategy || defaultHeaders.nameValidator != this.nameValidator) {
            while (headerEntry != defaultHeaders.head) {
                HeaderEntry<K, V> headerEntry2 = headerEntry;
                add((DefaultHeaders<K, V, T>) headerEntry2.key, (K) headerEntry2.value);
                headerEntry = headerEntry.after;
            }
            return;
        }
        while (headerEntry != defaultHeaders.head) {
            HeaderEntry<K, V> headerEntry3 = headerEntry;
            int i = headerEntry.hash;
            add0(i, index(i), headerEntry3.key, headerEntry3.value);
            headerEntry = headerEntry.after;
        }
    }

    @Override // io.netty.handler.codec.Headers
    public T set(K k, V v) {
        this.nameValidator.validateName(k);
        ObjectUtil.checkNotNull(v, "value");
        int iHashCode = this.hashingStrategy.hashCode(k);
        int iIndex = index(iHashCode);
        remove0(iHashCode, iIndex, k);
        add0(iHashCode, iIndex, k, v);
        return (T) thisT();
    }

    @Override // io.netty.handler.codec.Headers
    public T set(K k, Iterable<? extends V> iterable) {
        V next;
        this.nameValidator.validateName(k);
        ObjectUtil.checkNotNull(iterable, "values");
        int iHashCode = this.hashingStrategy.hashCode(k);
        int iIndex = index(iHashCode);
        remove0(iHashCode, iIndex, k);
        Iterator<? extends V> it = iterable.iterator();
        while (it.hasNext() && (next = it.next()) != null) {
            add0(iHashCode, iIndex, k, next);
        }
        return (T) thisT();
    }

    @Override // io.netty.handler.codec.Headers
    public T set(K k, V... vArr) {
        V v;
        this.nameValidator.validateName(k);
        ObjectUtil.checkNotNull(vArr, "values");
        int iHashCode = this.hashingStrategy.hashCode(k);
        int iIndex = index(iHashCode);
        remove0(iHashCode, iIndex, k);
        int length = vArr.length;
        for (int i = 0; i < length && (v = vArr[i]) != null; i++) {
            add0(iHashCode, iIndex, k, v);
        }
        return (T) thisT();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // io.netty.handler.codec.Headers
    public T setObject(K k, Object obj) {
        ObjectUtil.checkNotNull(obj, "value");
        return (T) set((DefaultHeaders<K, V, T>) k, (K) ObjectUtil.checkNotNull(this.valueConverter.convertObject(obj), "convertedValue"));
    }

    @Override // io.netty.handler.codec.Headers
    public T setObject(K k, Iterable<?> iterable) {
        Object next;
        this.nameValidator.validateName(k);
        int iHashCode = this.hashingStrategy.hashCode(k);
        int iIndex = index(iHashCode);
        remove0(iHashCode, iIndex, k);
        Iterator<?> it = iterable.iterator();
        while (it.hasNext() && (next = it.next()) != null) {
            add0(iHashCode, iIndex, k, this.valueConverter.convertObject(next));
        }
        return (T) thisT();
    }

    @Override // io.netty.handler.codec.Headers
    public T setObject(K k, Object... objArr) {
        Object obj;
        this.nameValidator.validateName(k);
        int iHashCode = this.hashingStrategy.hashCode(k);
        int iIndex = index(iHashCode);
        remove0(iHashCode, iIndex, k);
        int length = objArr.length;
        for (int i = 0; i < length && (obj = objArr[i]) != null; i++) {
            add0(iHashCode, iIndex, k, this.valueConverter.convertObject(obj));
        }
        return (T) thisT();
    }

    @Override // io.netty.handler.codec.Headers
    public T setInt(K k, int i) {
        return (T) set((DefaultHeaders<K, V, T>) k, (K) this.valueConverter.convertInt(i));
    }

    @Override // io.netty.handler.codec.Headers
    public T setLong(K k, long j) {
        return (T) set((DefaultHeaders<K, V, T>) k, (K) this.valueConverter.convertLong(j));
    }

    @Override // io.netty.handler.codec.Headers
    public T setDouble(K k, double d) {
        return (T) set((DefaultHeaders<K, V, T>) k, (K) this.valueConverter.convertDouble(d));
    }

    @Override // io.netty.handler.codec.Headers
    public T setTimeMillis(K k, long j) {
        return (T) set((DefaultHeaders<K, V, T>) k, (K) this.valueConverter.convertTimeMillis(j));
    }

    @Override // io.netty.handler.codec.Headers
    public T setFloat(K k, float f) {
        return (T) set((DefaultHeaders<K, V, T>) k, (K) this.valueConverter.convertFloat(f));
    }

    @Override // io.netty.handler.codec.Headers
    public T setChar(K k, char c) {
        return (T) set((DefaultHeaders<K, V, T>) k, (K) this.valueConverter.convertChar(c));
    }

    @Override // io.netty.handler.codec.Headers
    public T setBoolean(K k, boolean z) {
        return (T) set((DefaultHeaders<K, V, T>) k, (K) this.valueConverter.convertBoolean(z));
    }

    @Override // io.netty.handler.codec.Headers
    public T setByte(K k, byte b) {
        return (T) set((DefaultHeaders<K, V, T>) k, (K) this.valueConverter.convertByte(b));
    }

    @Override // io.netty.handler.codec.Headers
    public T setShort(K k, short s) {
        return (T) set((DefaultHeaders<K, V, T>) k, (K) this.valueConverter.convertShort(s));
    }

    @Override // io.netty.handler.codec.Headers
    public T set(Headers<? extends K, ? extends V, ?> headers) {
        if (headers != this) {
            clear();
            addImpl(headers);
        }
        return (T) thisT();
    }

    @Override // io.netty.handler.codec.Headers
    public T setAll(Headers<? extends K, ? extends V, ?> headers) {
        if (headers != this) {
            Iterator<? extends K> it = headers.names().iterator();
            while (it.hasNext()) {
                remove(it.next());
            }
            addImpl(headers);
        }
        return (T) thisT();
    }

    @Override // io.netty.handler.codec.Headers
    public boolean remove(K k) {
        return getAndRemove(k) != null;
    }

    @Override // io.netty.handler.codec.Headers
    public T clear() {
        Arrays.fill(this.entries, (Object) null);
        HeaderEntry<K, V> headerEntry = this.head;
        headerEntry.after = headerEntry;
        headerEntry.before = headerEntry;
        this.size = 0;
        return (T) thisT();
    }

    @Override // io.netty.handler.codec.Headers, java.lang.Iterable
    public Iterator<Map.Entry<K, V>> iterator() {
        return new HeaderIterator();
    }

    @Override // io.netty.handler.codec.Headers
    public Boolean getBoolean(K k) {
        Boolean boolValueOf;
        V v = get(k);
        if (v != null) {
            try {
                boolValueOf = Boolean.valueOf(this.valueConverter.convertToBoolean(v));
            } catch (RuntimeException unused) {
                return null;
            }
        } else {
            boolValueOf = null;
        }
        return boolValueOf;
    }

    @Override // io.netty.handler.codec.Headers
    public boolean getBoolean(K k, boolean z) {
        Boolean bool = getBoolean(k);
        if (bool != null) {
            z = bool.booleanValue();
        }
        return z;
    }

    @Override // io.netty.handler.codec.Headers
    public Byte getByte(K k) {
        Byte bValueOf;
        V v = get(k);
        if (v != null) {
            try {
                bValueOf = Byte.valueOf(this.valueConverter.convertToByte(v));
            } catch (RuntimeException unused) {
                return null;
            }
        } else {
            bValueOf = null;
        }
        return bValueOf;
    }

    @Override // io.netty.handler.codec.Headers
    public byte getByte(K k, byte b) {
        Byte b2 = getByte(k);
        if (b2 != null) {
            b = b2.byteValue();
        }
        return b;
    }

    @Override // io.netty.handler.codec.Headers
    public Character getChar(K k) {
        Character chValueOf;
        V v = get(k);
        if (v != null) {
            try {
                chValueOf = Character.valueOf(this.valueConverter.convertToChar(v));
            } catch (RuntimeException unused) {
                return null;
            }
        } else {
            chValueOf = null;
        }
        return chValueOf;
    }

    @Override // io.netty.handler.codec.Headers
    public char getChar(K k, char c) {
        Character ch = getChar(k);
        if (ch != null) {
            c = ch.charValue();
        }
        return c;
    }

    @Override // io.netty.handler.codec.Headers
    public Short getShort(K k) {
        Short shValueOf;
        V v = get(k);
        if (v != null) {
            try {
                shValueOf = Short.valueOf(this.valueConverter.convertToShort(v));
            } catch (RuntimeException unused) {
                return null;
            }
        } else {
            shValueOf = null;
        }
        return shValueOf;
    }

    @Override // io.netty.handler.codec.Headers
    public short getShort(K k, short s) {
        Short sh = getShort(k);
        if (sh != null) {
            s = sh.shortValue();
        }
        return s;
    }

    @Override // io.netty.handler.codec.Headers
    public Integer getInt(K k) {
        Integer numValueOf;
        V v = get(k);
        if (v != null) {
            try {
                numValueOf = Integer.valueOf(this.valueConverter.convertToInt(v));
            } catch (RuntimeException unused) {
                return null;
            }
        } else {
            numValueOf = null;
        }
        return numValueOf;
    }

    @Override // io.netty.handler.codec.Headers
    public int getInt(K k, int i) {
        Integer num = getInt(k);
        if (num != null) {
            i = num.intValue();
        }
        return i;
    }

    @Override // io.netty.handler.codec.Headers
    public Long getLong(K k) {
        Long lValueOf;
        V v = get(k);
        if (v != null) {
            try {
                lValueOf = Long.valueOf(this.valueConverter.convertToLong(v));
            } catch (RuntimeException unused) {
                return null;
            }
        } else {
            lValueOf = null;
        }
        return lValueOf;
    }

    @Override // io.netty.handler.codec.Headers
    public long getLong(K k, long j) {
        Long l = getLong(k);
        if (l != null) {
            j = l.longValue();
        }
        return j;
    }

    @Override // io.netty.handler.codec.Headers
    public Float getFloat(K k) {
        Float fValueOf;
        V v = get(k);
        if (v != null) {
            try {
                fValueOf = Float.valueOf(this.valueConverter.convertToFloat(v));
            } catch (RuntimeException unused) {
                return null;
            }
        } else {
            fValueOf = null;
        }
        return fValueOf;
    }

    @Override // io.netty.handler.codec.Headers
    public float getFloat(K k, float f) {
        Float f2 = getFloat(k);
        if (f2 != null) {
            f = f2.floatValue();
        }
        return f;
    }

    @Override // io.netty.handler.codec.Headers
    public Double getDouble(K k) {
        Double dValueOf;
        V v = get(k);
        if (v != null) {
            try {
                dValueOf = Double.valueOf(this.valueConverter.convertToDouble(v));
            } catch (RuntimeException unused) {
                return null;
            }
        } else {
            dValueOf = null;
        }
        return dValueOf;
    }

    @Override // io.netty.handler.codec.Headers
    public double getDouble(K k, double d) {
        Double d2 = getDouble(k);
        if (d2 != null) {
            d = d2.doubleValue();
        }
        return d;
    }

    @Override // io.netty.handler.codec.Headers
    public Long getTimeMillis(K k) {
        Long lValueOf;
        V v = get(k);
        if (v != null) {
            try {
                lValueOf = Long.valueOf(this.valueConverter.convertToTimeMillis(v));
            } catch (RuntimeException unused) {
                return null;
            }
        } else {
            lValueOf = null;
        }
        return lValueOf;
    }

    @Override // io.netty.handler.codec.Headers
    public long getTimeMillis(K k, long j) {
        Long timeMillis = getTimeMillis(k);
        if (timeMillis != null) {
            j = timeMillis.longValue();
        }
        return j;
    }

    @Override // io.netty.handler.codec.Headers
    public Boolean getBooleanAndRemove(K k) {
        Boolean boolValueOf;
        V andRemove = getAndRemove(k);
        if (andRemove != null) {
            try {
                boolValueOf = Boolean.valueOf(this.valueConverter.convertToBoolean(andRemove));
            } catch (RuntimeException unused) {
                return null;
            }
        } else {
            boolValueOf = null;
        }
        return boolValueOf;
    }

    @Override // io.netty.handler.codec.Headers
    public boolean getBooleanAndRemove(K k, boolean z) {
        Boolean booleanAndRemove = getBooleanAndRemove(k);
        if (booleanAndRemove != null) {
            z = booleanAndRemove.booleanValue();
        }
        return z;
    }

    @Override // io.netty.handler.codec.Headers
    public Byte getByteAndRemove(K k) {
        Byte bValueOf;
        V andRemove = getAndRemove(k);
        if (andRemove != null) {
            try {
                bValueOf = Byte.valueOf(this.valueConverter.convertToByte(andRemove));
            } catch (RuntimeException unused) {
                return null;
            }
        } else {
            bValueOf = null;
        }
        return bValueOf;
    }

    @Override // io.netty.handler.codec.Headers
    public byte getByteAndRemove(K k, byte b) {
        Byte byteAndRemove = getByteAndRemove(k);
        if (byteAndRemove != null) {
            b = byteAndRemove.byteValue();
        }
        return b;
    }

    @Override // io.netty.handler.codec.Headers
    public Character getCharAndRemove(K k) {
        Character chValueOf;
        V andRemove = getAndRemove(k);
        if (andRemove != null) {
            try {
                chValueOf = Character.valueOf(this.valueConverter.convertToChar(andRemove));
            } catch (RuntimeException unused) {
                return null;
            }
        } else {
            chValueOf = null;
        }
        return chValueOf;
    }

    @Override // io.netty.handler.codec.Headers
    public char getCharAndRemove(K k, char c) {
        Character charAndRemove = getCharAndRemove(k);
        if (charAndRemove != null) {
            c = charAndRemove.charValue();
        }
        return c;
    }

    @Override // io.netty.handler.codec.Headers
    public Short getShortAndRemove(K k) {
        Short shValueOf;
        V andRemove = getAndRemove(k);
        if (andRemove != null) {
            try {
                shValueOf = Short.valueOf(this.valueConverter.convertToShort(andRemove));
            } catch (RuntimeException unused) {
                return null;
            }
        } else {
            shValueOf = null;
        }
        return shValueOf;
    }

    @Override // io.netty.handler.codec.Headers
    public short getShortAndRemove(K k, short s) {
        Short shortAndRemove = getShortAndRemove(k);
        if (shortAndRemove != null) {
            s = shortAndRemove.shortValue();
        }
        return s;
    }

    @Override // io.netty.handler.codec.Headers
    public Integer getIntAndRemove(K k) {
        Integer numValueOf;
        V andRemove = getAndRemove(k);
        if (andRemove != null) {
            try {
                numValueOf = Integer.valueOf(this.valueConverter.convertToInt(andRemove));
            } catch (RuntimeException unused) {
                return null;
            }
        } else {
            numValueOf = null;
        }
        return numValueOf;
    }

    @Override // io.netty.handler.codec.Headers
    public int getIntAndRemove(K k, int i) {
        Integer intAndRemove = getIntAndRemove(k);
        if (intAndRemove != null) {
            i = intAndRemove.intValue();
        }
        return i;
    }

    @Override // io.netty.handler.codec.Headers
    public Long getLongAndRemove(K k) {
        Long lValueOf;
        V andRemove = getAndRemove(k);
        if (andRemove != null) {
            try {
                lValueOf = Long.valueOf(this.valueConverter.convertToLong(andRemove));
            } catch (RuntimeException unused) {
                return null;
            }
        } else {
            lValueOf = null;
        }
        return lValueOf;
    }

    @Override // io.netty.handler.codec.Headers
    public long getLongAndRemove(K k, long j) {
        Long longAndRemove = getLongAndRemove(k);
        if (longAndRemove != null) {
            j = longAndRemove.longValue();
        }
        return j;
    }

    @Override // io.netty.handler.codec.Headers
    public Float getFloatAndRemove(K k) {
        Float fValueOf;
        V andRemove = getAndRemove(k);
        if (andRemove != null) {
            try {
                fValueOf = Float.valueOf(this.valueConverter.convertToFloat(andRemove));
            } catch (RuntimeException unused) {
                return null;
            }
        } else {
            fValueOf = null;
        }
        return fValueOf;
    }

    @Override // io.netty.handler.codec.Headers
    public float getFloatAndRemove(K k, float f) {
        Float floatAndRemove = getFloatAndRemove(k);
        if (floatAndRemove != null) {
            f = floatAndRemove.floatValue();
        }
        return f;
    }

    @Override // io.netty.handler.codec.Headers
    public Double getDoubleAndRemove(K k) {
        Double dValueOf;
        V andRemove = getAndRemove(k);
        if (andRemove != null) {
            try {
                dValueOf = Double.valueOf(this.valueConverter.convertToDouble(andRemove));
            } catch (RuntimeException unused) {
                return null;
            }
        } else {
            dValueOf = null;
        }
        return dValueOf;
    }

    @Override // io.netty.handler.codec.Headers
    public double getDoubleAndRemove(K k, double d) {
        Double doubleAndRemove = getDoubleAndRemove(k);
        if (doubleAndRemove != null) {
            d = doubleAndRemove.doubleValue();
        }
        return d;
    }

    @Override // io.netty.handler.codec.Headers
    public Long getTimeMillisAndRemove(K k) {
        Long lValueOf;
        V andRemove = getAndRemove(k);
        if (andRemove != null) {
            try {
                lValueOf = Long.valueOf(this.valueConverter.convertToTimeMillis(andRemove));
            } catch (RuntimeException unused) {
                return null;
            }
        } else {
            lValueOf = null;
        }
        return lValueOf;
    }

    @Override // io.netty.handler.codec.Headers
    public long getTimeMillisAndRemove(K k, long j) {
        Long timeMillisAndRemove = getTimeMillisAndRemove(k);
        if (timeMillisAndRemove != null) {
            j = timeMillisAndRemove.longValue();
        }
        return j;
    }

    public boolean equals(Object obj) {
        if (obj instanceof Headers) {
            return equals((Headers) obj, HashingStrategy.JAVA_HASHER);
        }
        return false;
    }

    public int hashCode() {
        return hashCode(HashingStrategy.JAVA_HASHER);
    }

    public final boolean equals(Headers<K, V, ?> headers, HashingStrategy<V> hashingStrategy) {
        if (headers.size() != size()) {
            return false;
        }
        if (this == headers) {
            return true;
        }
        for (K k : names()) {
            List<V> all = headers.getAll(k);
            List<V> all2 = getAll(k);
            if (all.size() != all2.size()) {
                return false;
            }
            for (int i = 0; i < all.size(); i++) {
                if (!hashingStrategy.equals(all.get(i), all2.get(i))) {
                    return false;
                }
            }
        }
        return true;
    }

    public final int hashCode(HashingStrategy<V> hashingStrategy) {
        int iHashCode = -1028477387;
        for (K k : names()) {
            iHashCode = this.hashingStrategy.hashCode(k) + (iHashCode * 31);
            List<V> all = getAll(k);
            for (int i = 0; i < all.size(); i++) {
                iHashCode = hashingStrategy.hashCode(all.get(i)) + (iHashCode * 31);
            }
        }
        return iHashCode;
    }

    public String toString() {
        return HeadersUtils.toString(getClass(), iterator(), size());
    }

    public HeaderEntry<K, V> newHeaderEntry(int i, K k, V v, HeaderEntry<K, V> headerEntry) {
        return new HeaderEntry<>(i, k, v, headerEntry, this.head);
    }

    public ValueConverter<V> valueConverter() {
        return this.valueConverter;
    }

    public DefaultHeaders<K, V, T> copy() {
        DefaultHeaders<K, V, T> defaultHeaders = new DefaultHeaders<>(this.hashingStrategy, this.valueConverter, this.nameValidator, this.entries.length);
        defaultHeaders.addImpl(this);
        return defaultHeaders;
    }
}
