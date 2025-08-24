package io.netty.buffer;

import com.autel.base.proguard.w;
import io.netty.util.ByteProcessor;
import io.netty.util.IllegalReferenceCountException;
import io.netty.util.ReferenceCountUtil;
import io.netty.util.internal.EmptyArrays;
import io.netty.util.internal.ObjectUtil;
import io.netty.util.internal.RecyclableArrayList;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.channels.FileChannel;
import java.nio.channels.GatheringByteChannel;
import java.nio.channels.ScatteringByteChannel;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;

/* loaded from: expose-release.aar:classes.jar:io/netty/buffer/CompositeByteBuf.class */
public class CompositeByteBuf extends AbstractReferenceCountedByteBuf implements Iterable<ByteBuf> {
    private final ByteBufAllocator alloc;
    private final boolean direct;
    private final int maxNumComponents;
    private int componentCount;
    private Component[] components;
    private boolean freed;
    private Component lastAccessed;
    public static final /* synthetic */ boolean $assertionsDisabled = !CompositeByteBuf.class.desiredAssertionStatus();
    private static final ByteBuffer EMPTY_NIO_BUFFER = Unpooled.EMPTY_BUFFER.nioBuffer();
    private static final Iterator<ByteBuf> EMPTY_ITERATOR = Collections.emptyList().iterator();
    public static final ByteWrapper<byte[]> BYTE_ARRAY_WRAPPER = new ByteWrapper<byte[]>() { // from class: io.netty.buffer.CompositeByteBuf.1
        @Override // io.netty.buffer.CompositeByteBuf.ByteWrapper
        public ByteBuf wrap(byte[] bArr) {
            return Unpooled.wrappedBuffer(bArr);
        }

        @Override // io.netty.buffer.CompositeByteBuf.ByteWrapper
        public boolean isEmpty(byte[] bArr) {
            return bArr.length == 0;
        }
    };
    public static final ByteWrapper<ByteBuffer> BYTE_BUFFER_WRAPPER = new ByteWrapper<ByteBuffer>() { // from class: io.netty.buffer.CompositeByteBuf.2
        @Override // io.netty.buffer.CompositeByteBuf.ByteWrapper
        public ByteBuf wrap(ByteBuffer byteBuffer) {
            return Unpooled.wrappedBuffer(byteBuffer);
        }

        @Override // io.netty.buffer.CompositeByteBuf.ByteWrapper
        public boolean isEmpty(ByteBuffer byteBuffer) {
            return !byteBuffer.hasRemaining();
        }
    };

    /* loaded from: expose-release.aar:classes.jar:io/netty/buffer/CompositeByteBuf$ByteWrapper.class */
    public interface ByteWrapper<T> {
        ByteBuf wrap(T t);

        boolean isEmpty(T t);
    }

    /* loaded from: expose-release.aar:classes.jar:io/netty/buffer/CompositeByteBuf$Component.class */
    public static final class Component {
        public final ByteBuf buf;
        public int adjustment;
        public int offset;
        public int endOffset;
        private ByteBuf slice;

        public Component(ByteBuf byteBuf, int i, int i2, int i3, ByteBuf byteBuf2) {
            this.buf = byteBuf;
            this.offset = i2;
            this.endOffset = i2 + i3;
            this.adjustment = i - i2;
            this.slice = byteBuf2;
        }

        public int idx(int i) {
            return i + this.adjustment;
        }

        public int length() {
            return this.endOffset - this.offset;
        }

        public void reposition(int i) {
            int i2 = i - this.offset;
            this.endOffset += i2;
            this.adjustment -= i2;
            this.offset = i;
        }

        public void transferTo(ByteBuf byteBuf) {
            byteBuf.writeBytes(this.buf, idx(this.offset), length());
            freeIfNecessary();
        }

        public ByteBuf slice() {
            ByteBuf byteBuf = this.slice;
            ByteBuf byteBuf2 = byteBuf;
            if (byteBuf == null) {
                ByteBuf byteBufSlice = this.buf.slice(idx(this.offset), length());
                byteBuf2 = byteBufSlice;
                this.slice = byteBufSlice;
            }
            return byteBuf2;
        }

        public ByteBuf duplicate() {
            return this.buf.duplicate().setIndex(idx(this.offset), idx(this.endOffset));
        }

        public void freeIfNecessary() {
            ByteBuf byteBuf = this.slice;
            if (byteBuf != null) {
                byteBuf.release();
            } else {
                this.buf.release();
            }
            this.slice = null;
        }
    }

    /* loaded from: expose-release.aar:classes.jar:io/netty/buffer/CompositeByteBuf$CompositeByteBufIterator.class */
    public final class CompositeByteBufIterator implements Iterator<ByteBuf> {
        private final int size;
        private int index;

        private CompositeByteBufIterator() {
            this.size = CompositeByteBuf.this.numComponents();
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.size > this.index;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // java.util.Iterator
        public ByteBuf next() {
            if (this.size != CompositeByteBuf.this.numComponents()) {
                throw new ConcurrentModificationException();
            }
            if (!hasNext()) {
                throw new NoSuchElementException();
            }
            try {
                Component[] componentArr = CompositeByteBuf.this.components;
                int i = this.index;
                this.index = i + 1;
                return componentArr[i].slice();
            } catch (IndexOutOfBoundsException unused) {
                throw new ConcurrentModificationException();
            }
        }

        @Override // java.util.Iterator
        public void remove() {
            throw new UnsupportedOperationException("Read-Only");
        }
    }

    private CompositeByteBuf(ByteBufAllocator byteBufAllocator, boolean z, int i, int i2) {
        super(Integer.MAX_VALUE);
        if (byteBufAllocator == null) {
            throw new NullPointerException("alloc");
        }
        if (i < 1) {
            throw new IllegalArgumentException(w.a("maxNumComponents: ", i, " (expected: >= 1)"));
        }
        this.alloc = byteBufAllocator;
        this.direct = z;
        this.maxNumComponents = i;
        this.components = newCompArray(i2, i);
    }

    public CompositeByteBuf(ByteBufAllocator byteBufAllocator, boolean z, int i) {
        this(byteBufAllocator, z, i, 0);
    }

    public CompositeByteBuf(ByteBufAllocator byteBufAllocator, boolean z, int i, ByteBuf... byteBufArr) {
        this(byteBufAllocator, z, i, byteBufArr, 0);
    }

    public CompositeByteBuf(ByteBufAllocator byteBufAllocator, boolean z, int i, ByteBuf[] byteBufArr, int i2) throws Throwable {
        this(byteBufAllocator, z, i, byteBufArr.length - i2);
        addComponents0(false, 0, byteBufArr, i2);
        consolidateIfNeeded();
        setIndex0(0, capacity());
    }

    public CompositeByteBuf(ByteBufAllocator byteBufAllocator, boolean z, int i, Iterable<ByteBuf> iterable) {
        this(byteBufAllocator, z, i, iterable instanceof Collection ? ((Collection) iterable).size() : 0);
        addComponents0(false, 0, iterable);
        consolidateIfNeeded();
        setIndex(0, capacity());
    }

    public <T> CompositeByteBuf(ByteBufAllocator byteBufAllocator, boolean z, int i, ByteWrapper<T> byteWrapper, T[] tArr, int i2) {
        this(byteBufAllocator, z, i, tArr.length - i2);
        addComponents0(false, 0, byteWrapper, tArr, i2);
        consolidateIfNeeded();
        setIndex(0, capacity());
    }

    private static Component[] newCompArray(int i, int i2) {
        return new Component[Math.max(i, Math.min(16, i2))];
    }

    public CompositeByteBuf(ByteBufAllocator byteBufAllocator) {
        super(Integer.MAX_VALUE);
        this.alloc = byteBufAllocator;
        this.direct = false;
        this.maxNumComponents = 0;
        this.components = null;
    }

    private int addComponent0(boolean z, int i, ByteBuf byteBuf) {
        if (!$assertionsDisabled && byteBuf == null) {
            throw new AssertionError();
        }
        boolean z2 = false;
        try {
            checkComponentIndex(i);
            Component componentNewComponent = newComponent(byteBuf, 0);
            int length = componentNewComponent.length();
            addComp(i, componentNewComponent);
            z2 = true;
            if (length > 0 && i < this.componentCount - 1) {
                updateComponentOffsets(i);
            } else if (i > 0) {
                componentNewComponent.reposition(this.components[i - 1].endOffset);
            }
            if (z) {
                writerIndex(writerIndex() + length);
            }
            return i;
        } catch (Throwable th) {
            if (!z2) {
                byteBuf.release();
            }
            throw th;
        }
    }

    private Component newComponent(ByteBuf byteBuf, int i) {
        if (AbstractByteBuf.checkAccessible && byteBuf.refCnt() == 0) {
            throw new IllegalReferenceCountException(0);
        }
        int iIdx = byteBuf.readerIndex();
        int i2 = byteBuf.readableBytes();
        ByteBuf byteBuf2 = null;
        if (byteBuf instanceof AbstractUnpooledSlicedByteBuf) {
            iIdx += ((AbstractUnpooledSlicedByteBuf) byteBuf).idx(0);
            byteBuf2 = byteBuf;
            byteBuf = byteBuf.unwrap();
        } else if (byteBuf instanceof PooledSlicedByteBuf) {
            iIdx += ((PooledSlicedByteBuf) byteBuf).adjustment;
            byteBuf2 = byteBuf;
            byteBuf = byteBuf.unwrap();
        }
        return new Component(byteBuf.order(ByteOrder.BIG_ENDIAN), iIdx, i, i2, byteBuf2);
    }

    private int addComponents0(boolean z, int i, ByteBuf[] byteBufArr, int i2) throws Throwable {
        int i3;
        Throwable th;
        int i4;
        int length = byteBufArr.length;
        int i5 = length - i2;
        int i6 = Integer.MAX_VALUE;
        try {
            checkComponentIndex(i);
            shiftComps(i, i5);
            if (i > 0) {
                try {
                    i4 = this.components[i - 1].endOffset;
                } catch (Throwable th2) {
                    th = th2;
                    i3 = i;
                    if (i3 < this.componentCount) {
                        int i7 = i + i5;
                        if (i3 < i7) {
                            removeCompRange(i3, i7);
                            while (i2 < length) {
                                ReferenceCountUtil.safeRelease(byteBufArr[i2]);
                                i2++;
                            }
                        }
                        updateComponentOffsets(i3);
                    }
                    if (z && i3 > i && i3 <= this.componentCount) {
                        int iWriterIndex = writerIndex();
                        Component[] componentArr = this.components;
                        writerIndex((iWriterIndex + componentArr[i3 - 1].endOffset) - componentArr[i].offset);
                    }
                    throw th;
                }
            } else {
                i4 = 0;
            }
            int i8 = i4;
            i6 = i;
            while (i2 < length) {
                ByteBuf byteBuf = byteBufArr[i2];
                if (byteBuf == null) {
                    break;
                }
                Component componentNewComponent = newComponent(byteBuf, i8);
                this.components[i6] = componentNewComponent;
                i8 = componentNewComponent.endOffset;
                i2++;
                i6++;
            }
            if (i6 < this.componentCount) {
                int i9 = i + i5;
                if (i6 < i9) {
                    removeCompRange(i6, i9);
                    while (i2 < length) {
                        ReferenceCountUtil.safeRelease(byteBufArr[i2]);
                        i2++;
                    }
                }
                updateComponentOffsets(i6);
            }
            if (z && i6 > i && i6 <= this.componentCount) {
                int iWriterIndex2 = writerIndex();
                Component[] componentArr2 = this.components;
                writerIndex((iWriterIndex2 + componentArr2[i6 - 1].endOffset) - componentArr2[i].offset);
            }
            return i6;
        } catch (Throwable th3) {
            i3 = i6;
            th = th3;
        }
    }

    private <T> int addComponents0(boolean z, int i, ByteWrapper<T> byteWrapper, T[] tArr, int i2) {
        T t;
        ObjectUtil.checkNotNull(tArr, "buffers");
        checkComponentIndex(i);
        int length = tArr.length;
        while (i2 < length && (t = tArr[i2]) != null) {
            if (!byteWrapper.isEmpty(t)) {
                int iAddComponent0 = addComponent0(z, i, byteWrapper.wrap(t)) + 1;
                i = iAddComponent0;
                int i3 = this.componentCount;
                if (iAddComponent0 > i3) {
                    i = i3;
                }
            }
            i2++;
        }
        return i;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private int addComponents0(boolean z, int i, Iterable<ByteBuf> iterable) {
        if (iterable instanceof ByteBuf) {
            return addComponent0(z, i, (ByteBuf) iterable);
        }
        ObjectUtil.checkNotNull(iterable, "buffers");
        Iterator it = iterable.iterator();
        try {
            checkComponentIndex(i);
            while (it.hasNext()) {
                ByteBuf byteBuf = (ByteBuf) it.next();
                if (byteBuf == null) {
                    break;
                }
                i = Math.min(addComponent0(z, i, byteBuf) + 1, this.componentCount);
            }
            return i;
        } finally {
            while (it.hasNext()) {
                ReferenceCountUtil.safeRelease(it.next());
            }
        }
    }

    private void consolidateIfNeeded() {
        int i = this.componentCount;
        if (i > this.maxNumComponents) {
            int i2 = this.components[i - 1].endOffset;
            ByteBuf byteBufAllocBuffer = allocBuffer(i2);
            this.lastAccessed = null;
            for (int i3 = 0; i3 < i; i3++) {
                this.components[i3].transferTo(byteBufAllocBuffer);
            }
            this.components[0] = new Component(byteBufAllocBuffer, 0, 0, i2, byteBufAllocBuffer);
            removeCompRange(1, i);
        }
    }

    private void checkComponentIndex(int i) {
        ensureAccessible();
        if (i < 0 || i > this.componentCount) {
            throw new IndexOutOfBoundsException(String.format("cIndex: %d (expected: >= 0 && <= numComponents(%d))", Integer.valueOf(i), Integer.valueOf(this.componentCount)));
        }
    }

    private void checkComponentIndex(int i, int i2) {
        ensureAccessible();
        if (i < 0 || i + i2 > this.componentCount) {
            throw new IndexOutOfBoundsException(String.format("cIndex: %d, numComponents: %d (expected: cIndex >= 0 && cIndex + numComponents <= totalNumComponents(%d))", Integer.valueOf(i), Integer.valueOf(i2), Integer.valueOf(this.componentCount)));
        }
    }

    private void updateComponentOffsets(int i) {
        int i2 = this.componentCount;
        if (i2 <= i) {
            return;
        }
        int i3 = i > 0 ? this.components[i].endOffset : 0;
        while (i < i2) {
            Component component = this.components[i];
            component.reposition(i3);
            i3 = component.endOffset;
            i++;
        }
    }

    private int toComponentIndex0(int i) {
        int i2 = this.componentCount;
        if (i == 0) {
            for (int i3 = 0; i3 < i2; i3++) {
                if (this.components[i3].endOffset > 0) {
                    return i3;
                }
            }
        }
        int i4 = 0;
        while (i4 <= i2) {
            int i5 = (i4 + i2) >>> 1;
            Component component = this.components[i5];
            if (i >= component.endOffset) {
                i4 = i5 + 1;
            } else {
                if (i >= component.offset) {
                    return i5;
                }
                i2 = i5 - 1;
            }
        }
        throw new Error("should not reach here");
    }

    private void copyTo(int i, int i2, int i3, ByteBuf byteBuf) {
        int i4 = 0;
        while (i2 > 0) {
            Component component = this.components[i3];
            int iMin = Math.min(i2, component.endOffset - i);
            component.buf.getBytes(component.idx(i), byteBuf, i4, iMin);
            i += iMin;
            i4 += iMin;
            i2 -= iMin;
            i3++;
        }
        byteBuf.writerIndex(byteBuf.capacity());
    }

    private Component findComponent(int i) {
        Component component = this.lastAccessed;
        if (component == null || i < component.offset || i >= component.endOffset) {
            checkIndex(i);
            return findIt(i);
        }
        ensureAccessible();
        return component;
    }

    private Component findComponent0(int i) {
        Component component = this.lastAccessed;
        return (component == null || i < component.offset || i >= component.endOffset) ? findIt(i) : component;
    }

    private Component findIt(int i) {
        int i2 = 0;
        int i3 = this.componentCount;
        while (i2 <= i3) {
            int i4 = (i2 + i3) >>> 1;
            Component component = this.components[i4];
            if (i >= component.endOffset) {
                i2 = i4 + 1;
            } else {
                if (i >= component.offset) {
                    this.lastAccessed = component;
                    return component;
                }
                i3 = i4 - 1;
            }
        }
        throw new Error("should not reach here");
    }

    private ByteBuf allocBuffer(int i) {
        return this.direct ? alloc().directBuffer(i) : alloc().heapBuffer(i);
    }

    private void clearComps() {
        removeCompRange(0, this.componentCount);
    }

    private void removeComp(int i) {
        removeCompRange(i, i + 1);
    }

    private void removeCompRange(int i, int i2) {
        if (i >= i2) {
            return;
        }
        int i3 = this.componentCount;
        if (!$assertionsDisabled && (i < 0 || i2 > i3)) {
            throw new AssertionError();
        }
        if (i2 < i3) {
            Component[] componentArr = this.components;
            System.arraycopy(componentArr, i2, componentArr, i, i3 - i2);
        }
        int i4 = (i3 - i2) + i;
        for (int i5 = i4; i5 < i3; i5++) {
            this.components[i5] = null;
        }
        this.componentCount = i4;
    }

    private void addComp(int i, Component component) {
        shiftComps(i, 1);
        this.components[i] = component;
    }

    private void shiftComps(int i, int i2) {
        Component[] componentArr;
        int i3 = this.componentCount;
        int i4 = i3 + i2;
        if (!$assertionsDisabled && (i < 0 || i > i3 || i2 <= 0)) {
            throw new AssertionError();
        }
        Component[] componentArr2 = this.components;
        if (i4 > componentArr2.length) {
            int iMax = Math.max(i3 + (i3 >> 1), i4);
            if (i == i3) {
                componentArr = (Component[]) Arrays.copyOf(this.components, iMax, Component[].class);
            } else {
                Component[] componentArr3 = new Component[iMax];
                if (i > 0) {
                    System.arraycopy(this.components, 0, componentArr3, 0, i);
                }
                if (i < i3) {
                    System.arraycopy(this.components, i, componentArr3, i + i2, i3 - i);
                }
                componentArr = componentArr3;
            }
            this.components = componentArr;
        } else if (i < i3) {
            System.arraycopy(componentArr2, i, componentArr2, i + i2, i3 - i);
        }
        this.componentCount = i4;
    }

    public CompositeByteBuf addComponent(ByteBuf byteBuf) {
        return addComponent(false, byteBuf);
    }

    public CompositeByteBuf addComponents(ByteBuf... byteBufArr) {
        return addComponents(false, byteBufArr);
    }

    public CompositeByteBuf addComponents(Iterable<ByteBuf> iterable) {
        return addComponents(false, iterable);
    }

    public CompositeByteBuf addComponent(int i, ByteBuf byteBuf) {
        return addComponent(false, i, byteBuf);
    }

    public CompositeByteBuf addComponent(boolean z, ByteBuf byteBuf) {
        ObjectUtil.checkNotNull(byteBuf, "buffer");
        addComponent0(z, this.componentCount, byteBuf);
        consolidateIfNeeded();
        return this;
    }

    public CompositeByteBuf addComponents(boolean z, ByteBuf... byteBufArr) throws Throwable {
        ObjectUtil.checkNotNull(byteBufArr, "buffers");
        addComponents0(z, this.componentCount, byteBufArr, 0);
        consolidateIfNeeded();
        return this;
    }

    public CompositeByteBuf addComponents(boolean z, Iterable<ByteBuf> iterable) {
        addComponents0(z, this.componentCount, iterable);
        consolidateIfNeeded();
        return this;
    }

    public CompositeByteBuf addComponent(boolean z, int i, ByteBuf byteBuf) {
        ObjectUtil.checkNotNull(byteBuf, "buffer");
        addComponent0(z, i, byteBuf);
        consolidateIfNeeded();
        return this;
    }

    public CompositeByteBuf addComponents(int i, ByteBuf... byteBufArr) throws Throwable {
        ObjectUtil.checkNotNull(byteBufArr, "buffers");
        addComponents0(false, i, byteBufArr, 0);
        consolidateIfNeeded();
        return this;
    }

    public CompositeByteBuf addComponents(int i, Iterable<ByteBuf> iterable) {
        addComponents0(false, i, iterable);
        consolidateIfNeeded();
        return this;
    }

    public CompositeByteBuf removeComponent(int i) {
        checkComponentIndex(i);
        Component component = this.components[i];
        if (this.lastAccessed == component) {
            this.lastAccessed = null;
        }
        component.freeIfNecessary();
        removeComp(i);
        if (component.length() > 0) {
            updateComponentOffsets(i);
        }
        return this;
    }

    public CompositeByteBuf removeComponents(int i, int i2) {
        checkComponentIndex(i, i2);
        if (i2 == 0) {
            return this;
        }
        int i3 = i + i2;
        boolean z = false;
        for (int i4 = i; i4 < i3; i4++) {
            Component component = this.components[i4];
            if (component.length() > 0) {
                z = true;
            }
            if (this.lastAccessed == component) {
                this.lastAccessed = null;
            }
            component.freeIfNecessary();
        }
        boolean z2 = z;
        removeCompRange(i, i3);
        if (z2) {
            updateComponentOffsets(i);
        }
        return this;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public Iterator<ByteBuf> iterator() {
        ensureAccessible();
        return this.componentCount == 0 ? EMPTY_ITERATOR : new CompositeByteBufIterator();
    }

    @Override // io.netty.buffer.AbstractByteBuf
    public int forEachByteAsc0(int i, int i2, ByteProcessor byteProcessor) {
        if (i2 <= i) {
            return -1;
        }
        int componentIndex0 = toComponentIndex0(i);
        int i3 = i2 - i;
        while (i3 > 0) {
            Component component = this.components[componentIndex0];
            if (component.offset != component.endOffset) {
                ByteBuf byteBuf = component.buf;
                int iIdx = component.idx(i);
                int iMin = Math.min(i3, component.endOffset - i);
                int iForEachByteAsc0 = byteBuf instanceof AbstractByteBuf ? ((AbstractByteBuf) byteBuf).forEachByteAsc0(iIdx, iIdx + iMin, byteProcessor) : byteBuf.forEachByte(iIdx, iMin, byteProcessor);
                if (iForEachByteAsc0 != -1) {
                    return iForEachByteAsc0 - component.adjustment;
                }
                i += iMin;
                i3 -= iMin;
            }
            componentIndex0++;
        }
        return -1;
    }

    @Override // io.netty.buffer.AbstractByteBuf
    public int forEachByteDesc0(int i, int i2, ByteProcessor byteProcessor) {
        if (i2 > i) {
            return -1;
        }
        int componentIndex0 = toComponentIndex0(i);
        int i3 = (i + 1) - i2;
        while (i3 > 0) {
            Component component = this.components[componentIndex0];
            if (component.offset != component.endOffset) {
                ByteBuf byteBuf = component.buf;
                int iIdx = component.idx(i3 + i2);
                int iMin = Math.min(i3, iIdx);
                int i4 = iIdx - iMin;
                int iForEachByteDesc0 = byteBuf instanceof AbstractByteBuf ? ((AbstractByteBuf) byteBuf).forEachByteDesc0(iIdx - 1, i4, byteProcessor) : byteBuf.forEachByteDesc(i4, iMin, byteProcessor);
                if (iForEachByteDesc0 != -1) {
                    return iForEachByteDesc0 - component.adjustment;
                }
                i3 -= iMin;
            }
            componentIndex0--;
        }
        return -1;
    }

    public List<ByteBuf> decompose(int i, int i2) {
        int i3;
        checkIndex(i, i2);
        if (i2 == 0) {
            return Collections.emptyList();
        }
        int componentIndex0 = toComponentIndex0(i);
        Component component = this.components[componentIndex0];
        ByteBuf byteBufSlice = component.buf.slice(component.idx(i), Math.min(component.endOffset - i, i2));
        int i4 = i2 - byteBufSlice.readableBytes();
        int i5 = i4;
        if (i4 == 0) {
            return Collections.singletonList(byteBufSlice);
        }
        ArrayList arrayList = new ArrayList(this.componentCount - componentIndex0);
        arrayList.add(byteBufSlice);
        do {
            int i6 = componentIndex0 + 1;
            componentIndex0 = i6;
            Component component2 = this.components[i6];
            ByteBuf byteBufSlice2 = component2.buf.slice(component2.idx(component2.offset), Math.min(component2.length(), i5));
            i3 = i5 - byteBufSlice2.readableBytes();
            i5 = i3;
            arrayList.add(byteBufSlice2);
        } while (i3 > 0);
        return arrayList;
    }

    @Override // io.netty.buffer.ByteBuf
    public boolean isDirect() {
        int i = this.componentCount;
        if (i == 0) {
            return false;
        }
        for (int i2 = 0; i2 < i; i2++) {
            if (!this.components[i2].buf.isDirect()) {
                return false;
            }
        }
        return true;
    }

    @Override // io.netty.buffer.ByteBuf
    public boolean hasArray() {
        int i = this.componentCount;
        if (i == 0) {
            return true;
        }
        if (i != 1) {
            return false;
        }
        return this.components[0].buf.hasArray();
    }

    @Override // io.netty.buffer.ByteBuf
    public byte[] array() {
        int i = this.componentCount;
        if (i == 0) {
            return EmptyArrays.EMPTY_BYTES;
        }
        if (i == 1) {
            return this.components[0].buf.array();
        }
        throw new UnsupportedOperationException();
    }

    @Override // io.netty.buffer.ByteBuf
    public int arrayOffset() {
        int i = this.componentCount;
        if (i == 0) {
            return 0;
        }
        if (i != 1) {
            throw new UnsupportedOperationException();
        }
        Component component = this.components[0];
        return component.idx(component.buf.arrayOffset());
    }

    @Override // io.netty.buffer.ByteBuf
    public boolean hasMemoryAddress() {
        int i = this.componentCount;
        if (i == 0) {
            return Unpooled.EMPTY_BUFFER.hasMemoryAddress();
        }
        if (i != 1) {
            return false;
        }
        return this.components[0].buf.hasMemoryAddress();
    }

    @Override // io.netty.buffer.ByteBuf
    public long memoryAddress() {
        int i = this.componentCount;
        if (i == 0) {
            return Unpooled.EMPTY_BUFFER.memoryAddress();
        }
        if (i != 1) {
            throw new UnsupportedOperationException();
        }
        return this.components[0].buf.memoryAddress() + r0.adjustment;
    }

    @Override // io.netty.buffer.ByteBuf
    public int capacity() {
        int i = this.componentCount;
        if (i > 0) {
            return this.components[i - 1].endOffset;
        }
        return 0;
    }

    @Override // io.netty.buffer.ByteBuf
    public CompositeByteBuf capacity(int i) {
        checkNewCapacity(i);
        int i2 = this.componentCount;
        int iCapacity = capacity();
        if (i > iCapacity) {
            int i3 = i - iCapacity;
            addComponent0(false, i2, allocBuffer(i3).setIndex(0, i3));
            if (this.componentCount >= this.maxNumComponents) {
                consolidateIfNeeded();
            }
        } else if (i < iCapacity) {
            int i4 = i2 - 1;
            int i5 = iCapacity - i;
            while (true) {
                if (i4 < 0) {
                    break;
                }
                int i6 = i5;
                Component component = this.components[i4];
                int length = component.length();
                if (i6 < length) {
                    component.endOffset -= i5;
                    component.slice = null;
                    break;
                }
                component.freeIfNecessary();
                i5 -= length;
                i4--;
            }
            removeCompRange(i4 + 1, i2);
            if (readerIndex() > i) {
                setIndex(i, i);
            } else if (writerIndex() > i) {
                writerIndex(i);
            }
        }
        return this;
    }

    @Override // io.netty.buffer.ByteBuf
    public ByteBufAllocator alloc() {
        return this.alloc;
    }

    @Override // io.netty.buffer.ByteBuf
    public ByteOrder order() {
        return ByteOrder.BIG_ENDIAN;
    }

    public int numComponents() {
        return this.componentCount;
    }

    public int maxNumComponents() {
        return this.maxNumComponents;
    }

    public int toComponentIndex(int i) {
        checkIndex(i);
        return toComponentIndex(i);
    }

    public int toByteIndex(int i) {
        checkComponentIndex(i);
        return this.components[i].offset;
    }

    @Override // io.netty.buffer.AbstractByteBuf, io.netty.buffer.ByteBuf
    public byte getByte(int i) {
        Component componentFindComponent = findComponent(i);
        return componentFindComponent.buf.getByte(componentFindComponent.idx(i));
    }

    @Override // io.netty.buffer.AbstractByteBuf
    public byte _getByte(int i) {
        Component componentFindComponent0 = findComponent0(i);
        return componentFindComponent0.buf.getByte(componentFindComponent0.idx(i));
    }

    @Override // io.netty.buffer.AbstractByteBuf
    public short _getShort(int i) {
        Component componentFindComponent0 = findComponent0(i);
        return i + 2 <= componentFindComponent0.endOffset ? componentFindComponent0.buf.getShort(componentFindComponent0.idx(i)) : order() == ByteOrder.BIG_ENDIAN ? (short) (((_getByte(i) & 255) << 8) | (_getByte(i + 1) & 255)) : (short) ((_getByte(i) & 255) | ((_getByte(i + 1) & 255) << 8));
    }

    @Override // io.netty.buffer.AbstractByteBuf
    public short _getShortLE(int i) {
        Component componentFindComponent0 = findComponent0(i);
        return i + 2 <= componentFindComponent0.endOffset ? componentFindComponent0.buf.getShortLE(componentFindComponent0.idx(i)) : order() == ByteOrder.BIG_ENDIAN ? (short) ((_getByte(i) & 255) | ((_getByte(i + 1) & 255) << 8)) : (short) (((_getByte(i) & 255) << 8) | (_getByte(i + 1) & 255));
    }

    @Override // io.netty.buffer.AbstractByteBuf
    public int _getUnsignedMedium(int i) {
        Component componentFindComponent0 = findComponent0(i);
        return i + 3 <= componentFindComponent0.endOffset ? componentFindComponent0.buf.getUnsignedMedium(componentFindComponent0.idx(i)) : order() == ByteOrder.BIG_ENDIAN ? ((_getShort(i) & 65535) << 8) | (_getByte(i + 2) & 255) : (_getShort(i) & 65535) | ((_getByte(i + 2) & 255) << 16);
    }

    @Override // io.netty.buffer.AbstractByteBuf
    public int _getUnsignedMediumLE(int i) {
        Component componentFindComponent0 = findComponent0(i);
        return i + 3 <= componentFindComponent0.endOffset ? componentFindComponent0.buf.getUnsignedMediumLE(componentFindComponent0.idx(i)) : order() == ByteOrder.BIG_ENDIAN ? (_getShortLE(i) & 65535) | ((_getByte(i + 2) & 255) << 16) : ((_getShortLE(i) & 65535) << 8) | (_getByte(i + 2) & 255);
    }

    @Override // io.netty.buffer.AbstractByteBuf
    public int _getInt(int i) {
        Component componentFindComponent0 = findComponent0(i);
        return i + 4 <= componentFindComponent0.endOffset ? componentFindComponent0.buf.getInt(componentFindComponent0.idx(i)) : order() == ByteOrder.BIG_ENDIAN ? ((_getShort(i) & 65535) << 16) | (_getShort(i + 2) & 65535) : (_getShort(i) & 65535) | ((_getShort(i + 2) & 65535) << 16);
    }

    @Override // io.netty.buffer.AbstractByteBuf
    public int _getIntLE(int i) {
        Component componentFindComponent0 = findComponent0(i);
        return i + 4 <= componentFindComponent0.endOffset ? componentFindComponent0.buf.getIntLE(componentFindComponent0.idx(i)) : order() == ByteOrder.BIG_ENDIAN ? (_getShortLE(i) & 65535) | ((_getShortLE(i + 2) & 65535) << 16) : ((_getShortLE(i) & 65535) << 16) | (_getShortLE(i + 2) & 65535);
    }

    @Override // io.netty.buffer.AbstractByteBuf
    public long _getLong(int i) {
        Component componentFindComponent0 = findComponent0(i);
        return i + 8 <= componentFindComponent0.endOffset ? componentFindComponent0.buf.getLong(componentFindComponent0.idx(i)) : order() == ByteOrder.BIG_ENDIAN ? ((_getInt(i) & 4294967295L) << 32) | (_getInt(i + 4) & 4294967295L) : (_getInt(i) & 4294967295L) | ((_getInt(i + 4) & 4294967295L) << 32);
    }

    @Override // io.netty.buffer.AbstractByteBuf
    public long _getLongLE(int i) {
        Component componentFindComponent0 = findComponent0(i);
        return i + 8 <= componentFindComponent0.endOffset ? componentFindComponent0.buf.getLongLE(componentFindComponent0.idx(i)) : order() == ByteOrder.BIG_ENDIAN ? (_getIntLE(i) & 4294967295L) | ((_getIntLE(i + 4) & 4294967295L) << 32) : ((_getIntLE(i) & 4294967295L) << 32) | (_getIntLE(i + 4) & 4294967295L);
    }

    @Override // io.netty.buffer.ByteBuf
    public CompositeByteBuf getBytes(int i, byte[] bArr, int i2, int i3) {
        checkDstIndex(i, i3, i2, bArr.length);
        if (i3 == 0) {
            return this;
        }
        int componentIndex0 = toComponentIndex0(i);
        while (i3 > 0) {
            Component component = this.components[componentIndex0];
            int iMin = Math.min(i3, component.endOffset - i);
            component.buf.getBytes(component.idx(i), bArr, i2, iMin);
            i += iMin;
            i2 += iMin;
            i3 -= iMin;
            componentIndex0++;
        }
        return this;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v4 */
    /* JADX WARN: Type inference failed for: r0v6, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r0v7, types: [int] */
    @Override // io.netty.buffer.ByteBuf
    public CompositeByteBuf getBytes(int i, ByteBuffer byteBuffer) {
        int iLimit = byteBuffer.limit();
        int iRemaining = byteBuffer.remaining();
        int i2 = iRemaining;
        checkIndex(i, i2);
        if (iRemaining == 0) {
            return this;
        }
        int componentIndex0 = toComponentIndex0(i);
        while (true) {
            ?? r0 = i2;
            if (r0 <= 0) {
                byteBuffer.limit(iLimit);
                return this;
            }
            try {
                r0 = i2;
                int i3 = i;
                int i4 = i2;
                Component component = this.components[componentIndex0];
                int iMin = Math.min(i4, component.endOffset - i);
                byteBuffer.limit(byteBuffer.position() + iMin);
                component.buf.getBytes(component.idx(i), byteBuffer);
                i = i3 + iMin;
                i2 = r0 - iMin;
                componentIndex0++;
            } catch (Throwable th) {
                th.limit(iLimit);
                throw r0;
            }
        }
    }

    @Override // io.netty.buffer.ByteBuf
    public CompositeByteBuf getBytes(int i, ByteBuf byteBuf, int i2, int i3) {
        checkDstIndex(i, i3, i2, byteBuf.capacity());
        if (i3 == 0) {
            return this;
        }
        int componentIndex0 = toComponentIndex0(i);
        while (i3 > 0) {
            Component component = this.components[componentIndex0];
            int iMin = Math.min(i3, component.endOffset - i);
            component.buf.getBytes(component.idx(i), byteBuf, i2, iMin);
            i += iMin;
            i2 += iMin;
            i3 -= iMin;
            componentIndex0++;
        }
        return this;
    }

    @Override // io.netty.buffer.ByteBuf
    public int getBytes(int i, GatheringByteChannel gatheringByteChannel, int i2) throws IOException {
        if (nioBufferCount() == 1) {
            return gatheringByteChannel.write(internalNioBuffer(i, i2));
        }
        long jWrite = gatheringByteChannel.write(nioBuffers(i, i2));
        if (jWrite > 2147483647L) {
            return Integer.MAX_VALUE;
        }
        return (int) jWrite;
    }

    @Override // io.netty.buffer.ByteBuf
    public int getBytes(int i, FileChannel fileChannel, long j, int i2) {
        if (nioBufferCount() == 1) {
            return fileChannel.write(internalNioBuffer(i, i2), j);
        }
        long jWrite = 0;
        int length = nioBuffers(i, i2).length;
        for (int i3 = 0; i3 < length; i3++) {
            jWrite += fileChannel.write(r0[i3], j + jWrite);
        }
        if (jWrite > 2147483647L) {
            return Integer.MAX_VALUE;
        }
        return (int) jWrite;
    }

    @Override // io.netty.buffer.ByteBuf
    public CompositeByteBuf getBytes(int i, OutputStream outputStream, int i2) {
        checkIndex(i, i2);
        if (i2 == 0) {
            return this;
        }
        int componentIndex0 = toComponentIndex0(i);
        while (i2 > 0) {
            Component component = this.components[componentIndex0];
            int iMin = Math.min(i2, component.endOffset - i);
            component.buf.getBytes(component.idx(i), outputStream, iMin);
            i += iMin;
            i2 -= iMin;
            componentIndex0++;
        }
        return this;
    }

    @Override // io.netty.buffer.AbstractByteBuf, io.netty.buffer.ByteBuf
    public CompositeByteBuf setByte(int i, int i2) {
        Component componentFindComponent = findComponent(i);
        componentFindComponent.buf.setByte(componentFindComponent.idx(i), i2);
        return this;
    }

    @Override // io.netty.buffer.AbstractByteBuf
    public void _setByte(int i, int i2) {
        Component componentFindComponent0 = findComponent0(i);
        componentFindComponent0.buf.setByte(componentFindComponent0.idx(i), i2);
    }

    @Override // io.netty.buffer.AbstractByteBuf, io.netty.buffer.ByteBuf
    public CompositeByteBuf setShort(int i, int i2) {
        super.setShort(i, i2);
        return this;
    }

    @Override // io.netty.buffer.AbstractByteBuf
    public void _setShort(int i, int i2) {
        Component componentFindComponent0 = findComponent0(i);
        if (i + 2 <= componentFindComponent0.endOffset) {
            componentFindComponent0.buf.setShort(componentFindComponent0.idx(i), i2);
        } else if (order() == ByteOrder.BIG_ENDIAN) {
            _setByte(i, (byte) (i2 >>> 8));
            _setByte(i + 1, (byte) i2);
        } else {
            _setByte(i, (byte) i2);
            _setByte(i + 1, (byte) (i2 >>> 8));
        }
    }

    @Override // io.netty.buffer.AbstractByteBuf
    public void _setShortLE(int i, int i2) {
        Component componentFindComponent0 = findComponent0(i);
        if (i + 2 <= componentFindComponent0.endOffset) {
            componentFindComponent0.buf.setShortLE(componentFindComponent0.idx(i), i2);
        } else if (order() == ByteOrder.BIG_ENDIAN) {
            _setByte(i, (byte) i2);
            _setByte(i + 1, (byte) (i2 >>> 8));
        } else {
            _setByte(i, (byte) (i2 >>> 8));
            _setByte(i + 1, (byte) i2);
        }
    }

    @Override // io.netty.buffer.AbstractByteBuf, io.netty.buffer.ByteBuf
    public CompositeByteBuf setMedium(int i, int i2) {
        super.setMedium(i, i2);
        return this;
    }

    @Override // io.netty.buffer.AbstractByteBuf
    public void _setMedium(int i, int i2) {
        Component componentFindComponent0 = findComponent0(i);
        if (i + 3 <= componentFindComponent0.endOffset) {
            componentFindComponent0.buf.setMedium(componentFindComponent0.idx(i), i2);
        } else if (order() == ByteOrder.BIG_ENDIAN) {
            _setShort(i, (short) (i2 >> 8));
            _setByte(i + 2, (byte) i2);
        } else {
            _setShort(i, (short) i2);
            _setByte(i + 2, (byte) (i2 >>> 16));
        }
    }

    @Override // io.netty.buffer.AbstractByteBuf
    public void _setMediumLE(int i, int i2) {
        Component componentFindComponent0 = findComponent0(i);
        if (i + 3 <= componentFindComponent0.endOffset) {
            componentFindComponent0.buf.setMediumLE(componentFindComponent0.idx(i), i2);
        } else if (order() == ByteOrder.BIG_ENDIAN) {
            _setShortLE(i, (short) i2);
            _setByte(i + 2, (byte) (i2 >>> 16));
        } else {
            _setShortLE(i, (short) (i2 >> 8));
            _setByte(i + 2, (byte) i2);
        }
    }

    @Override // io.netty.buffer.AbstractByteBuf, io.netty.buffer.ByteBuf
    public CompositeByteBuf setInt(int i, int i2) {
        super.setInt(i, i2);
        return this;
    }

    @Override // io.netty.buffer.AbstractByteBuf
    public void _setInt(int i, int i2) {
        Component componentFindComponent0 = findComponent0(i);
        if (i + 4 <= componentFindComponent0.endOffset) {
            componentFindComponent0.buf.setInt(componentFindComponent0.idx(i), i2);
        } else if (order() == ByteOrder.BIG_ENDIAN) {
            _setShort(i, (short) (i2 >>> 16));
            _setShort(i + 2, (short) i2);
        } else {
            _setShort(i, (short) i2);
            _setShort(i + 2, (short) (i2 >>> 16));
        }
    }

    @Override // io.netty.buffer.AbstractByteBuf
    public void _setIntLE(int i, int i2) {
        Component componentFindComponent0 = findComponent0(i);
        if (i + 4 <= componentFindComponent0.endOffset) {
            componentFindComponent0.buf.setIntLE(componentFindComponent0.idx(i), i2);
        } else if (order() == ByteOrder.BIG_ENDIAN) {
            _setShortLE(i, (short) i2);
            _setShortLE(i + 2, (short) (i2 >>> 16));
        } else {
            _setShortLE(i, (short) (i2 >>> 16));
            _setShortLE(i + 2, (short) i2);
        }
    }

    @Override // io.netty.buffer.AbstractByteBuf, io.netty.buffer.ByteBuf
    public CompositeByteBuf setLong(int i, long j) {
        super.setLong(i, j);
        return this;
    }

    @Override // io.netty.buffer.AbstractByteBuf
    public void _setLong(int i, long j) {
        Component componentFindComponent0 = findComponent0(i);
        if (i + 8 <= componentFindComponent0.endOffset) {
            componentFindComponent0.buf.setLong(componentFindComponent0.idx(i), j);
        } else if (order() == ByteOrder.BIG_ENDIAN) {
            _setInt(i, (int) (j >>> 32));
            _setInt(i + 4, (int) j);
        } else {
            _setInt(i, (int) j);
            _setInt(i + 4, (int) (j >>> 32));
        }
    }

    @Override // io.netty.buffer.AbstractByteBuf
    public void _setLongLE(int i, long j) {
        Component componentFindComponent0 = findComponent0(i);
        if (i + 8 <= componentFindComponent0.endOffset) {
            componentFindComponent0.buf.setLongLE(componentFindComponent0.idx(i), j);
        } else if (order() == ByteOrder.BIG_ENDIAN) {
            _setIntLE(i, (int) j);
            _setIntLE(i + 4, (int) (j >>> 32));
        } else {
            _setIntLE(i, (int) (j >>> 32));
            _setIntLE(i + 4, (int) j);
        }
    }

    @Override // io.netty.buffer.ByteBuf
    public CompositeByteBuf setBytes(int i, byte[] bArr, int i2, int i3) {
        checkSrcIndex(i, i3, i2, bArr.length);
        if (i3 == 0) {
            return this;
        }
        int componentIndex0 = toComponentIndex0(i);
        while (i3 > 0) {
            Component component = this.components[componentIndex0];
            int iMin = Math.min(i3, component.endOffset - i);
            component.buf.setBytes(component.idx(i), bArr, i2, iMin);
            i += iMin;
            i2 += iMin;
            i3 -= iMin;
            componentIndex0++;
        }
        return this;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v4 */
    /* JADX WARN: Type inference failed for: r0v6, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r0v7, types: [int] */
    @Override // io.netty.buffer.ByteBuf
    public CompositeByteBuf setBytes(int i, ByteBuffer byteBuffer) {
        int iLimit = byteBuffer.limit();
        int iRemaining = byteBuffer.remaining();
        int i2 = iRemaining;
        checkIndex(i, i2);
        if (iRemaining == 0) {
            return this;
        }
        int componentIndex0 = toComponentIndex0(i);
        while (true) {
            ?? r0 = i2;
            if (r0 <= 0) {
                byteBuffer.limit(iLimit);
                return this;
            }
            try {
                r0 = i2;
                int i3 = i;
                int i4 = i2;
                Component component = this.components[componentIndex0];
                int iMin = Math.min(i4, component.endOffset - i);
                byteBuffer.limit(byteBuffer.position() + iMin);
                component.buf.setBytes(component.idx(i), byteBuffer);
                i = i3 + iMin;
                i2 = r0 - iMin;
                componentIndex0++;
            } catch (Throwable th) {
                th.limit(iLimit);
                throw r0;
            }
        }
    }

    @Override // io.netty.buffer.ByteBuf
    public CompositeByteBuf setBytes(int i, ByteBuf byteBuf, int i2, int i3) {
        checkSrcIndex(i, i3, i2, byteBuf.capacity());
        if (i3 == 0) {
            return this;
        }
        int componentIndex0 = toComponentIndex0(i);
        while (i3 > 0) {
            Component component = this.components[componentIndex0];
            int iMin = Math.min(i3, component.endOffset - i);
            component.buf.setBytes(component.idx(i), byteBuf, i2, iMin);
            i += iMin;
            i2 += iMin;
            i3 -= iMin;
            componentIndex0++;
        }
        return this;
    }

    @Override // io.netty.buffer.ByteBuf
    public int setBytes(int i, InputStream inputStream, int i2) {
        checkIndex(i, i2);
        if (i2 == 0) {
            return inputStream.read(EmptyArrays.EMPTY_BYTES);
        }
        int componentIndex0 = toComponentIndex0(i);
        int i3 = 0;
        while (true) {
            Component component = this.components[componentIndex0];
            int iMin = Math.min(i2, component.endOffset - i);
            if (iMin == 0) {
                componentIndex0++;
            } else {
                int bytes = component.buf.setBytes(component.idx(i), inputStream, iMin);
                if (bytes < 0) {
                    if (i3 == 0) {
                        return -1;
                    }
                } else if (bytes == iMin) {
                    i += iMin;
                    i2 -= iMin;
                    i3 += iMin;
                    componentIndex0++;
                } else {
                    i += bytes;
                    i2 -= bytes;
                    i3 += bytes;
                }
            }
            if (i2 <= 0) {
                break;
            }
        }
        return i3;
    }

    @Override // io.netty.buffer.ByteBuf
    public int setBytes(int i, ScatteringByteChannel scatteringByteChannel, int i2) {
        checkIndex(i, i2);
        if (i2 == 0) {
            return scatteringByteChannel.read(EMPTY_NIO_BUFFER);
        }
        int componentIndex0 = toComponentIndex0(i);
        int i3 = 0;
        while (true) {
            Component component = this.components[componentIndex0];
            int iMin = Math.min(i2, component.endOffset - i);
            if (iMin != 0) {
                int bytes = component.buf.setBytes(component.idx(i), scatteringByteChannel, iMin);
                if (bytes == 0) {
                    break;
                }
                if (bytes < 0) {
                    if (i3 == 0) {
                        return -1;
                    }
                } else if (bytes == iMin) {
                    i += iMin;
                    i2 -= iMin;
                    i3 += iMin;
                    componentIndex0++;
                } else {
                    i += bytes;
                    i2 -= bytes;
                    i3 += bytes;
                }
            } else {
                componentIndex0++;
            }
            if (i2 <= 0) {
                break;
            }
        }
        return i3;
    }

    @Override // io.netty.buffer.ByteBuf
    public int setBytes(int i, FileChannel fileChannel, long j, int i2) {
        checkIndex(i, i2);
        if (i2 == 0) {
            return fileChannel.read(EMPTY_NIO_BUFFER, j);
        }
        int componentIndex0 = toComponentIndex0(i);
        int i3 = 0;
        while (true) {
            Component component = this.components[componentIndex0];
            int iMin = Math.min(i2, component.endOffset - i);
            if (iMin != 0) {
                int bytes = component.buf.setBytes(component.idx(i), fileChannel, j + i3, iMin);
                if (bytes == 0) {
                    break;
                }
                if (bytes < 0) {
                    if (i3 == 0) {
                        return -1;
                    }
                } else if (bytes == iMin) {
                    i += iMin;
                    i2 -= iMin;
                    i3 += iMin;
                    componentIndex0++;
                } else {
                    i += bytes;
                    i2 -= bytes;
                    i3 += bytes;
                }
            } else {
                componentIndex0++;
            }
            if (i2 <= 0) {
                break;
            }
        }
        return i3;
    }

    @Override // io.netty.buffer.ByteBuf
    public ByteBuf copy(int i, int i2) {
        checkIndex(i, i2);
        ByteBuf byteBufAllocBuffer = allocBuffer(i2);
        if (i2 != 0) {
            copyTo(i, i2, toComponentIndex0(i), byteBufAllocBuffer);
        }
        return byteBufAllocBuffer;
    }

    public ByteBuf component(int i) {
        checkComponentIndex(i);
        return this.components[i].duplicate();
    }

    public ByteBuf componentAtOffset(int i) {
        return findComponent(i).duplicate();
    }

    public ByteBuf internalComponent(int i) {
        checkComponentIndex(i);
        return this.components[i].slice();
    }

    public ByteBuf internalComponentAtOffset(int i) {
        return findComponent(i).slice();
    }

    @Override // io.netty.buffer.ByteBuf
    public int nioBufferCount() {
        int i = this.componentCount;
        if (i == 0) {
            return 1;
        }
        if (i == 1) {
            return this.components[0].buf.nioBufferCount();
        }
        int iNioBufferCount = 0;
        for (int i2 = 0; i2 < i; i2++) {
            iNioBufferCount = this.components[i2].buf.nioBufferCount() + iNioBufferCount;
        }
        return iNioBufferCount;
    }

    @Override // io.netty.buffer.ByteBuf
    public ByteBuffer internalNioBuffer(int i, int i2) {
        int i3 = this.componentCount;
        if (i3 == 0) {
            return EMPTY_NIO_BUFFER;
        }
        if (i3 != 1) {
            throw new UnsupportedOperationException();
        }
        Component component = this.components[0];
        return component.buf.internalNioBuffer(component.idx(i), i2);
    }

    @Override // io.netty.buffer.ByteBuf
    public ByteBuffer nioBuffer(int i, int i2) {
        checkIndex(i, i2);
        int i3 = this.componentCount;
        if (i3 == 0) {
            return EMPTY_NIO_BUFFER;
        }
        if (i3 == 1) {
            Component component = this.components[0];
            ByteBuf byteBuf = component.buf;
            if (byteBuf.nioBufferCount() == 1) {
                return byteBuf.nioBuffer(component.idx(i), i2);
            }
        }
        ByteBuffer[] byteBufferArrNioBuffers = nioBuffers(i, i2);
        if (byteBufferArrNioBuffers.length == 1) {
            return byteBufferArrNioBuffers[0].duplicate();
        }
        ByteBuffer byteBufferOrder = ByteBuffer.allocate(i2).order(order());
        for (ByteBuffer byteBuffer : byteBufferArrNioBuffers) {
            byteBufferOrder.put(byteBuffer);
        }
        byteBufferOrder.flip();
        return byteBufferOrder;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // io.netty.buffer.ByteBuf
    public ByteBuffer[] nioBuffers(int i, int i2) {
        checkIndex(i, i2);
        if (i2 == 0) {
            return new ByteBuffer[]{EMPTY_NIO_BUFFER};
        }
        RecyclableArrayList recyclableArrayListNewInstance = RecyclableArrayList.newInstance(this.componentCount);
        try {
            int componentIndex0 = toComponentIndex0(i);
            while (i2 > 0) {
                Component component = this.components[componentIndex0];
                ByteBuf byteBuf = component.buf;
                int iMin = Math.min(i2, component.endOffset - i);
                int iNioBufferCount = byteBuf.nioBufferCount();
                if (iNioBufferCount == 0) {
                    throw new UnsupportedOperationException();
                }
                if (iNioBufferCount != 1) {
                    Collections.addAll(recyclableArrayListNewInstance, byteBuf.nioBuffers(component.idx(i), iMin));
                } else {
                    recyclableArrayListNewInstance.add(byteBuf.nioBuffer(component.idx(i), iMin));
                }
                i += iMin;
                i2 -= iMin;
                componentIndex0++;
            }
            ByteBuffer[] byteBufferArr = (ByteBuffer[]) recyclableArrayListNewInstance.toArray(new ByteBuffer[0]);
            recyclableArrayListNewInstance.recycle();
            return byteBufferArr;
        } catch (Throwable th) {
            th.recycle();
            throw this;
        }
    }

    public CompositeByteBuf consolidate() {
        ensureAccessible();
        int i = this.componentCount;
        if (i <= 1) {
            return this;
        }
        int i2 = this.components[i - 1].endOffset;
        ByteBuf byteBufAllocBuffer = allocBuffer(i2);
        for (int i3 = 0; i3 < i; i3++) {
            this.components[i3].transferTo(byteBufAllocBuffer);
        }
        this.lastAccessed = null;
        this.components[0] = new Component(byteBufAllocBuffer, 0, 0, i2, byteBufAllocBuffer);
        removeCompRange(1, i);
        return this;
    }

    public CompositeByteBuf consolidate(int i, int i2) {
        checkComponentIndex(i, i2);
        if (i2 <= 1) {
            return this;
        }
        int i3 = i + i2;
        Component[] componentArr = this.components;
        int i4 = componentArr[i3 - 1].endOffset - componentArr[i].offset;
        ByteBuf byteBufAllocBuffer = allocBuffer(i4);
        for (int i5 = i; i5 < i3; i5++) {
            this.components[i5].transferTo(byteBufAllocBuffer);
        }
        this.lastAccessed = null;
        removeCompRange(i + 1, i3);
        this.components[i] = new Component(byteBufAllocBuffer, 0, 0, i4, byteBufAllocBuffer);
        updateComponentOffsets(i);
        return this;
    }

    public CompositeByteBuf discardReadComponents() {
        ensureAccessible();
        int i = readerIndex();
        if (i == 0) {
            return this;
        }
        int iWriterIndex = writerIndex();
        if (i == iWriterIndex && iWriterIndex == capacity()) {
            int i2 = this.componentCount;
            for (int i3 = 0; i3 < i2; i3++) {
                this.components[i3].freeIfNecessary();
            }
            this.lastAccessed = null;
            clearComps();
            setIndex(0, 0);
            adjustMarkers(i);
            return this;
        }
        int componentIndex0 = toComponentIndex0(i);
        for (int i4 = 0; i4 < componentIndex0; i4++) {
            this.components[i4].freeIfNecessary();
        }
        this.lastAccessed = null;
        removeCompRange(0, componentIndex0);
        int i5 = this.components[0].offset;
        updateComponentOffsets(0);
        setIndex(i - i5, iWriterIndex - i5);
        adjustMarkers(i5);
        return this;
    }

    @Override // io.netty.buffer.AbstractByteBuf, io.netty.buffer.ByteBuf
    public CompositeByteBuf discardReadBytes() {
        ensureAccessible();
        int i = readerIndex();
        if (i == 0) {
            return this;
        }
        int iWriterIndex = writerIndex();
        if (i == iWriterIndex && iWriterIndex == capacity()) {
            int i2 = this.componentCount;
            for (int i3 = 0; i3 < i2; i3++) {
                this.components[i3].freeIfNecessary();
            }
            this.lastAccessed = null;
            clearComps();
            setIndex(0, 0);
            adjustMarkers(i);
            return this;
        }
        int componentIndex0 = toComponentIndex0(i);
        for (int i4 = 0; i4 < componentIndex0; i4++) {
            Component component = this.components[i4];
            component.freeIfNecessary();
            if (this.lastAccessed == component) {
                this.lastAccessed = null;
            }
        }
        Component component2 = this.components[componentIndex0];
        int i5 = component2.endOffset;
        if (i == i5) {
            component2.freeIfNecessary();
            if (this.lastAccessed == component2) {
                this.lastAccessed = null;
            }
            componentIndex0++;
        } else {
            component2.offset = 0;
            component2.endOffset = i5 - i;
            component2.adjustment += i;
            component2.slice = null;
        }
        removeCompRange(0, componentIndex0);
        updateComponentOffsets(0);
        setIndex(0, iWriterIndex - i);
        adjustMarkers(i);
        return this;
    }

    @Override // io.netty.buffer.AbstractByteBuf, io.netty.buffer.ByteBuf
    public String toString() {
        String string = super.toString();
        return string.substring(0, string.length() - 1) + ", components=" + this.componentCount + ')';
    }

    @Override // io.netty.buffer.AbstractByteBuf, io.netty.buffer.ByteBuf
    public CompositeByteBuf readerIndex(int i) {
        super.readerIndex(i);
        return this;
    }

    @Override // io.netty.buffer.AbstractByteBuf, io.netty.buffer.ByteBuf
    public CompositeByteBuf writerIndex(int i) {
        super.writerIndex(i);
        return this;
    }

    @Override // io.netty.buffer.AbstractByteBuf, io.netty.buffer.ByteBuf
    public CompositeByteBuf setIndex(int i, int i2) {
        super.setIndex(i, i2);
        return this;
    }

    @Override // io.netty.buffer.AbstractByteBuf, io.netty.buffer.ByteBuf
    public CompositeByteBuf clear() {
        super.clear();
        return this;
    }

    @Override // io.netty.buffer.AbstractByteBuf, io.netty.buffer.ByteBuf
    public CompositeByteBuf markReaderIndex() {
        super.markReaderIndex();
        return this;
    }

    @Override // io.netty.buffer.AbstractByteBuf, io.netty.buffer.ByteBuf
    public CompositeByteBuf resetReaderIndex() {
        super.resetReaderIndex();
        return this;
    }

    @Override // io.netty.buffer.AbstractByteBuf, io.netty.buffer.ByteBuf
    public CompositeByteBuf markWriterIndex() {
        super.markWriterIndex();
        return this;
    }

    @Override // io.netty.buffer.AbstractByteBuf, io.netty.buffer.ByteBuf
    public CompositeByteBuf resetWriterIndex() {
        super.resetWriterIndex();
        return this;
    }

    @Override // io.netty.buffer.AbstractByteBuf, io.netty.buffer.ByteBuf
    public CompositeByteBuf ensureWritable(int i) {
        super.ensureWritable(i);
        return this;
    }

    @Override // io.netty.buffer.AbstractByteBuf, io.netty.buffer.ByteBuf
    public CompositeByteBuf getBytes(int i, ByteBuf byteBuf) {
        return getBytes(i, byteBuf, byteBuf.writableBytes());
    }

    @Override // io.netty.buffer.AbstractByteBuf, io.netty.buffer.ByteBuf
    public CompositeByteBuf getBytes(int i, ByteBuf byteBuf, int i2) {
        getBytes(i, byteBuf, byteBuf.writerIndex(), i2);
        byteBuf.writerIndex(byteBuf.writerIndex() + i2);
        return this;
    }

    @Override // io.netty.buffer.AbstractByteBuf, io.netty.buffer.ByteBuf
    public CompositeByteBuf getBytes(int i, byte[] bArr) {
        return getBytes(i, bArr, 0, bArr.length);
    }

    @Override // io.netty.buffer.AbstractByteBuf, io.netty.buffer.ByteBuf
    public CompositeByteBuf setBoolean(int i, boolean z) {
        return setByte(i, z ? 1 : 0);
    }

    @Override // io.netty.buffer.AbstractByteBuf, io.netty.buffer.ByteBuf
    public CompositeByteBuf setChar(int i, int i2) {
        return setShort(i, i2);
    }

    @Override // io.netty.buffer.AbstractByteBuf, io.netty.buffer.ByteBuf
    public CompositeByteBuf setFloat(int i, float f) {
        return setInt(i, Float.floatToRawIntBits(f));
    }

    @Override // io.netty.buffer.AbstractByteBuf, io.netty.buffer.ByteBuf
    public CompositeByteBuf setDouble(int i, double d) {
        return setLong(i, Double.doubleToRawLongBits(d));
    }

    @Override // io.netty.buffer.AbstractByteBuf, io.netty.buffer.ByteBuf
    public CompositeByteBuf setBytes(int i, ByteBuf byteBuf) {
        super.setBytes(i, byteBuf, byteBuf.readableBytes());
        return this;
    }

    @Override // io.netty.buffer.AbstractByteBuf, io.netty.buffer.ByteBuf
    public CompositeByteBuf setBytes(int i, ByteBuf byteBuf, int i2) {
        super.setBytes(i, byteBuf, i2);
        return this;
    }

    @Override // io.netty.buffer.AbstractByteBuf, io.netty.buffer.ByteBuf
    public CompositeByteBuf setBytes(int i, byte[] bArr) {
        return setBytes(i, bArr, 0, bArr.length);
    }

    @Override // io.netty.buffer.AbstractByteBuf, io.netty.buffer.ByteBuf
    public CompositeByteBuf setZero(int i, int i2) {
        super.setZero(i, i2);
        return this;
    }

    @Override // io.netty.buffer.AbstractByteBuf, io.netty.buffer.ByteBuf
    public CompositeByteBuf readBytes(ByteBuf byteBuf) {
        super.readBytes(byteBuf, byteBuf.writableBytes());
        return this;
    }

    @Override // io.netty.buffer.AbstractByteBuf, io.netty.buffer.ByteBuf
    public CompositeByteBuf readBytes(ByteBuf byteBuf, int i) {
        super.readBytes(byteBuf, i);
        return this;
    }

    @Override // io.netty.buffer.AbstractByteBuf, io.netty.buffer.ByteBuf
    public CompositeByteBuf readBytes(ByteBuf byteBuf, int i, int i2) {
        super.readBytes(byteBuf, i, i2);
        return this;
    }

    @Override // io.netty.buffer.AbstractByteBuf, io.netty.buffer.ByteBuf
    public CompositeByteBuf readBytes(byte[] bArr) {
        super.readBytes(bArr, 0, bArr.length);
        return this;
    }

    @Override // io.netty.buffer.AbstractByteBuf, io.netty.buffer.ByteBuf
    public CompositeByteBuf readBytes(byte[] bArr, int i, int i2) {
        super.readBytes(bArr, i, i2);
        return this;
    }

    @Override // io.netty.buffer.AbstractByteBuf, io.netty.buffer.ByteBuf
    public CompositeByteBuf readBytes(ByteBuffer byteBuffer) {
        super.readBytes(byteBuffer);
        return this;
    }

    @Override // io.netty.buffer.AbstractByteBuf, io.netty.buffer.ByteBuf
    public CompositeByteBuf readBytes(OutputStream outputStream, int i) {
        super.readBytes(outputStream, i);
        return this;
    }

    @Override // io.netty.buffer.AbstractByteBuf, io.netty.buffer.ByteBuf
    public CompositeByteBuf skipBytes(int i) {
        super.skipBytes(i);
        return this;
    }

    @Override // io.netty.buffer.AbstractByteBuf, io.netty.buffer.ByteBuf
    public CompositeByteBuf writeBoolean(boolean z) {
        writeByte(z ? 1 : 0);
        return this;
    }

    @Override // io.netty.buffer.AbstractByteBuf, io.netty.buffer.ByteBuf
    public CompositeByteBuf writeByte(int i) {
        ensureWritable0(1);
        int i2 = this.writerIndex;
        this.writerIndex = i2 + 1;
        _setByte(i2, i);
        return this;
    }

    @Override // io.netty.buffer.AbstractByteBuf, io.netty.buffer.ByteBuf
    public CompositeByteBuf writeShort(int i) {
        super.writeShort(i);
        return this;
    }

    @Override // io.netty.buffer.AbstractByteBuf, io.netty.buffer.ByteBuf
    public CompositeByteBuf writeMedium(int i) {
        super.writeMedium(i);
        return this;
    }

    @Override // io.netty.buffer.AbstractByteBuf, io.netty.buffer.ByteBuf
    public CompositeByteBuf writeInt(int i) {
        super.writeInt(i);
        return this;
    }

    @Override // io.netty.buffer.AbstractByteBuf, io.netty.buffer.ByteBuf
    public CompositeByteBuf writeLong(long j) {
        super.writeLong(j);
        return this;
    }

    @Override // io.netty.buffer.AbstractByteBuf, io.netty.buffer.ByteBuf
    public CompositeByteBuf writeChar(int i) {
        super.writeShort(i);
        return this;
    }

    @Override // io.netty.buffer.AbstractByteBuf, io.netty.buffer.ByteBuf
    public CompositeByteBuf writeFloat(float f) {
        super.writeInt(Float.floatToRawIntBits(f));
        return this;
    }

    @Override // io.netty.buffer.AbstractByteBuf, io.netty.buffer.ByteBuf
    public CompositeByteBuf writeDouble(double d) {
        super.writeLong(Double.doubleToRawLongBits(d));
        return this;
    }

    @Override // io.netty.buffer.AbstractByteBuf, io.netty.buffer.ByteBuf
    public CompositeByteBuf writeBytes(ByteBuf byteBuf) {
        super.writeBytes(byteBuf, byteBuf.readableBytes());
        return this;
    }

    @Override // io.netty.buffer.AbstractByteBuf, io.netty.buffer.ByteBuf
    public CompositeByteBuf writeBytes(ByteBuf byteBuf, int i) {
        super.writeBytes(byteBuf, i);
        return this;
    }

    @Override // io.netty.buffer.AbstractByteBuf, io.netty.buffer.ByteBuf
    public CompositeByteBuf writeBytes(ByteBuf byteBuf, int i, int i2) {
        super.writeBytes(byteBuf, i, i2);
        return this;
    }

    @Override // io.netty.buffer.AbstractByteBuf, io.netty.buffer.ByteBuf
    public CompositeByteBuf writeBytes(byte[] bArr) {
        writeBytes(bArr, 0, bArr.length);
        return this;
    }

    @Override // io.netty.buffer.AbstractByteBuf, io.netty.buffer.ByteBuf
    public CompositeByteBuf writeBytes(byte[] bArr, int i, int i2) {
        super.writeBytes(bArr, i, i2);
        return this;
    }

    @Override // io.netty.buffer.AbstractByteBuf, io.netty.buffer.ByteBuf
    public CompositeByteBuf writeBytes(ByteBuffer byteBuffer) {
        super.writeBytes(byteBuffer);
        return this;
    }

    @Override // io.netty.buffer.AbstractByteBuf, io.netty.buffer.ByteBuf
    public CompositeByteBuf writeZero(int i) {
        super.writeZero(i);
        return this;
    }

    @Override // io.netty.buffer.AbstractReferenceCountedByteBuf, io.netty.buffer.ByteBuf, io.netty.util.ReferenceCounted
    public CompositeByteBuf retain(int i) {
        super.retain(i);
        return this;
    }

    @Override // io.netty.buffer.AbstractReferenceCountedByteBuf, io.netty.buffer.ByteBuf, io.netty.util.ReferenceCounted
    public CompositeByteBuf retain() {
        super.retain();
        return this;
    }

    @Override // io.netty.buffer.AbstractReferenceCountedByteBuf, io.netty.buffer.ByteBuf, io.netty.util.ReferenceCounted
    public CompositeByteBuf touch() {
        return this;
    }

    @Override // io.netty.buffer.AbstractReferenceCountedByteBuf, io.netty.buffer.ByteBuf, io.netty.util.ReferenceCounted
    public CompositeByteBuf touch(Object obj) {
        return this;
    }

    @Override // io.netty.buffer.AbstractByteBuf, io.netty.buffer.ByteBuf
    public ByteBuffer[] nioBuffers() {
        return nioBuffers(readerIndex(), readableBytes());
    }

    @Override // io.netty.buffer.AbstractByteBuf, io.netty.buffer.ByteBuf
    public CompositeByteBuf discardSomeReadBytes() {
        return discardReadComponents();
    }

    @Override // io.netty.buffer.AbstractReferenceCountedByteBuf
    public void deallocate() {
        if (this.freed) {
            return;
        }
        this.freed = true;
        int i = this.componentCount;
        for (int i2 = 0; i2 < i; i2++) {
            this.components[i2].freeIfNecessary();
        }
    }

    @Override // io.netty.buffer.ByteBuf
    public ByteBuf unwrap() {
        return null;
    }
}
