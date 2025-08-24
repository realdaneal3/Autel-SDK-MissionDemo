package io.netty.buffer;

import io.netty.util.internal.EmptyArrays;
import io.netty.util.internal.RecyclableArrayList;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.ReadOnlyBufferException;
import java.nio.channels.FileChannel;
import java.nio.channels.GatheringByteChannel;
import java.nio.channels.ScatteringByteChannel;
import java.util.Collections;

/* loaded from: expose-release.aar:classes.jar:io/netty/buffer/FixedCompositeByteBuf.class */
final class FixedCompositeByteBuf extends AbstractReferenceCountedByteBuf {
    private static final ByteBuf[] EMPTY = {Unpooled.EMPTY_BUFFER};
    private final int nioBufferCount;
    private final int capacity;
    private final ByteBufAllocator allocator;
    private final ByteOrder order;
    private final ByteBuf[] buffers;
    private final boolean direct;

    /* loaded from: expose-release.aar:classes.jar:io/netty/buffer/FixedCompositeByteBuf$Component.class */
    public static final class Component extends WrappedByteBuf {
        private final int index;
        private final int offset;
        private final int endOffset;

        public Component(int i, int i2, ByteBuf byteBuf) {
            super(byteBuf);
            this.index = i;
            this.offset = i2;
            this.endOffset = byteBuf.readableBytes() + i2;
        }
    }

    public FixedCompositeByteBuf(ByteBufAllocator byteBufAllocator, ByteBuf... byteBufArr) {
        super(Integer.MAX_VALUE);
        if (byteBufArr.length == 0) {
            this.buffers = EMPTY;
            this.order = ByteOrder.BIG_ENDIAN;
            this.nioBufferCount = 1;
            this.capacity = 0;
            this.direct = false;
        } else {
            ByteBuf byteBuf = byteBufArr[0];
            this.buffers = byteBufArr;
            boolean z = true;
            int iNioBufferCount = byteBuf.nioBufferCount();
            int i = byteBuf.readableBytes();
            this.order = byteBuf.order();
            for (int i2 = 1; i2 < byteBufArr.length; i2++) {
                ByteBuf byteBuf2 = byteBufArr[i2];
                if (byteBufArr[i2].order() != this.order) {
                    throw new IllegalArgumentException("All ByteBufs need to have same ByteOrder");
                }
                iNioBufferCount = byteBuf2.nioBufferCount() + iNioBufferCount;
                i = byteBuf2.readableBytes() + i;
                if (!byteBuf2.isDirect()) {
                    z = false;
                }
            }
            this.nioBufferCount = iNioBufferCount;
            this.capacity = i;
            this.direct = z;
        }
        setIndex(0, capacity());
        this.allocator = byteBufAllocator;
    }

    private Component findComponent(int i) {
        int i2 = 0;
        int i3 = 0;
        while (true) {
            int i4 = i3;
            ByteBuf[] byteBufArr = this.buffers;
            if (i4 >= byteBufArr.length) {
                throw new IllegalStateException();
            }
            Component component = null;
            ByteBuf byteBuf = byteBufArr[i3];
            ByteBuf byteBuf2 = byteBuf;
            if (byteBuf instanceof Component) {
                Component component2 = (Component) byteBuf2;
                component = component2;
                byteBuf2 = component2.buf;
            }
            int i5 = byteBuf2.readableBytes() + i2;
            i2 = i5;
            if (i < i5) {
                if (component == null) {
                    component = component;
                    Component component3 = new Component(i3, i2 - byteBuf2.readableBytes(), byteBuf2);
                    this.buffers[i3] = component;
                }
                return component;
            }
            i3++;
        }
    }

    private ByteBuf buffer(int i) {
        ByteBuf byteBuf = this.buffers[i];
        ByteBuf byteBuf2 = byteBuf;
        if (byteBuf instanceof Component) {
            byteBuf2 = ((Component) byteBuf2).buf;
        }
        return byteBuf2;
    }

    @Override // io.netty.buffer.AbstractByteBuf, io.netty.buffer.ByteBuf
    public boolean isWritable() {
        return false;
    }

    @Override // io.netty.buffer.AbstractByteBuf, io.netty.buffer.ByteBuf
    public boolean isWritable(int i) {
        return false;
    }

    @Override // io.netty.buffer.AbstractByteBuf, io.netty.buffer.ByteBuf
    public ByteBuf discardReadBytes() {
        throw new ReadOnlyBufferException();
    }

    @Override // io.netty.buffer.ByteBuf
    public ByteBuf setBytes(int i, ByteBuf byteBuf, int i2, int i3) {
        throw new ReadOnlyBufferException();
    }

    @Override // io.netty.buffer.ByteBuf
    public ByteBuf setBytes(int i, byte[] bArr, int i2, int i3) {
        throw new ReadOnlyBufferException();
    }

    @Override // io.netty.buffer.ByteBuf
    public ByteBuf setBytes(int i, ByteBuffer byteBuffer) {
        throw new ReadOnlyBufferException();
    }

    @Override // io.netty.buffer.AbstractByteBuf, io.netty.buffer.ByteBuf
    public ByteBuf setByte(int i, int i2) {
        throw new ReadOnlyBufferException();
    }

    @Override // io.netty.buffer.AbstractByteBuf
    public void _setByte(int i, int i2) {
        throw new ReadOnlyBufferException();
    }

    @Override // io.netty.buffer.AbstractByteBuf, io.netty.buffer.ByteBuf
    public ByteBuf setShort(int i, int i2) {
        throw new ReadOnlyBufferException();
    }

    @Override // io.netty.buffer.AbstractByteBuf
    public void _setShort(int i, int i2) {
        throw new ReadOnlyBufferException();
    }

    @Override // io.netty.buffer.AbstractByteBuf
    public void _setShortLE(int i, int i2) {
        throw new ReadOnlyBufferException();
    }

    @Override // io.netty.buffer.AbstractByteBuf, io.netty.buffer.ByteBuf
    public ByteBuf setMedium(int i, int i2) {
        throw new ReadOnlyBufferException();
    }

    @Override // io.netty.buffer.AbstractByteBuf
    public void _setMedium(int i, int i2) {
        throw new ReadOnlyBufferException();
    }

    @Override // io.netty.buffer.AbstractByteBuf
    public void _setMediumLE(int i, int i2) {
        throw new ReadOnlyBufferException();
    }

    @Override // io.netty.buffer.AbstractByteBuf, io.netty.buffer.ByteBuf
    public ByteBuf setInt(int i, int i2) {
        throw new ReadOnlyBufferException();
    }

    @Override // io.netty.buffer.AbstractByteBuf
    public void _setInt(int i, int i2) {
        throw new ReadOnlyBufferException();
    }

    @Override // io.netty.buffer.AbstractByteBuf
    public void _setIntLE(int i, int i2) {
        throw new ReadOnlyBufferException();
    }

    @Override // io.netty.buffer.AbstractByteBuf, io.netty.buffer.ByteBuf
    public ByteBuf setLong(int i, long j) {
        throw new ReadOnlyBufferException();
    }

    @Override // io.netty.buffer.AbstractByteBuf
    public void _setLong(int i, long j) {
        throw new ReadOnlyBufferException();
    }

    @Override // io.netty.buffer.AbstractByteBuf
    public void _setLongLE(int i, long j) {
        throw new ReadOnlyBufferException();
    }

    @Override // io.netty.buffer.ByteBuf
    public int setBytes(int i, InputStream inputStream, int i2) {
        throw new ReadOnlyBufferException();
    }

    @Override // io.netty.buffer.ByteBuf
    public int setBytes(int i, ScatteringByteChannel scatteringByteChannel, int i2) {
        throw new ReadOnlyBufferException();
    }

    @Override // io.netty.buffer.ByteBuf
    public int setBytes(int i, FileChannel fileChannel, long j, int i2) {
        throw new ReadOnlyBufferException();
    }

    @Override // io.netty.buffer.ByteBuf
    public int capacity() {
        return this.capacity;
    }

    @Override // io.netty.buffer.AbstractByteBuf, io.netty.buffer.ByteBuf
    public int maxCapacity() {
        return this.capacity;
    }

    @Override // io.netty.buffer.ByteBuf
    public ByteBuf capacity(int i) {
        throw new ReadOnlyBufferException();
    }

    @Override // io.netty.buffer.ByteBuf
    public ByteBufAllocator alloc() {
        return this.allocator;
    }

    @Override // io.netty.buffer.ByteBuf
    public ByteOrder order() {
        return this.order;
    }

    @Override // io.netty.buffer.ByteBuf
    public ByteBuf unwrap() {
        return null;
    }

    @Override // io.netty.buffer.ByteBuf
    public boolean isDirect() {
        return this.direct;
    }

    @Override // io.netty.buffer.AbstractByteBuf, io.netty.buffer.ByteBuf
    public byte getByte(int i) {
        return _getByte(i);
    }

    @Override // io.netty.buffer.AbstractByteBuf
    public byte _getByte(int i) {
        Component componentFindComponent = findComponent(i);
        return componentFindComponent.buf.getByte(i - componentFindComponent.offset);
    }

    @Override // io.netty.buffer.AbstractByteBuf
    public short _getShort(int i) {
        Component componentFindComponent = findComponent(i);
        return i + 2 <= componentFindComponent.endOffset ? componentFindComponent.buf.getShort(i - componentFindComponent.offset) : order() == ByteOrder.BIG_ENDIAN ? (short) (((_getByte(i) & 255) << 8) | (_getByte(i + 1) & 255)) : (short) ((_getByte(i) & 255) | ((_getByte(i + 1) & 255) << 8));
    }

    @Override // io.netty.buffer.AbstractByteBuf
    public short _getShortLE(int i) {
        Component componentFindComponent = findComponent(i);
        return i + 2 <= componentFindComponent.endOffset ? componentFindComponent.buf.getShortLE(i - componentFindComponent.offset) : order() == ByteOrder.BIG_ENDIAN ? (short) ((_getByte(i) & 255) | ((_getByte(i + 1) & 255) << 8)) : (short) (((_getByte(i) & 255) << 8) | (_getByte(i + 1) & 255));
    }

    @Override // io.netty.buffer.AbstractByteBuf
    public int _getUnsignedMedium(int i) {
        Component componentFindComponent = findComponent(i);
        return i + 3 <= componentFindComponent.endOffset ? componentFindComponent.buf.getUnsignedMedium(i - componentFindComponent.offset) : order() == ByteOrder.BIG_ENDIAN ? ((_getShort(i) & 65535) << 8) | (_getByte(i + 2) & 255) : (_getShort(i) & 65535) | ((_getByte(i + 2) & 255) << 16);
    }

    @Override // io.netty.buffer.AbstractByteBuf
    public int _getUnsignedMediumLE(int i) {
        Component componentFindComponent = findComponent(i);
        return i + 3 <= componentFindComponent.endOffset ? componentFindComponent.buf.getUnsignedMediumLE(i - componentFindComponent.offset) : order() == ByteOrder.BIG_ENDIAN ? (_getShortLE(i) & 65535) | ((_getByte(i + 2) & 255) << 16) : ((_getShortLE(i) & 65535) << 8) | (_getByte(i + 2) & 255);
    }

    @Override // io.netty.buffer.AbstractByteBuf
    public int _getInt(int i) {
        Component componentFindComponent = findComponent(i);
        return i + 4 <= componentFindComponent.endOffset ? componentFindComponent.buf.getInt(i - componentFindComponent.offset) : order() == ByteOrder.BIG_ENDIAN ? ((_getShort(i) & 65535) << 16) | (_getShort(i + 2) & 65535) : (_getShort(i) & 65535) | ((_getShort(i + 2) & 65535) << 16);
    }

    @Override // io.netty.buffer.AbstractByteBuf
    public int _getIntLE(int i) {
        Component componentFindComponent = findComponent(i);
        return i + 4 <= componentFindComponent.endOffset ? componentFindComponent.buf.getIntLE(i - componentFindComponent.offset) : order() == ByteOrder.BIG_ENDIAN ? (_getShortLE(i) & 65535) | ((_getShortLE(i + 2) & 65535) << 16) : ((_getShortLE(i) & 65535) << 16) | (_getShortLE(i + 2) & 65535);
    }

    @Override // io.netty.buffer.AbstractByteBuf
    public long _getLong(int i) {
        Component componentFindComponent = findComponent(i);
        return i + 8 <= componentFindComponent.endOffset ? componentFindComponent.buf.getLong(i - componentFindComponent.offset) : order() == ByteOrder.BIG_ENDIAN ? ((_getInt(i) & 4294967295L) << 32) | (_getInt(i + 4) & 4294967295L) : (_getInt(i) & 4294967295L) | ((_getInt(i + 4) & 4294967295L) << 32);
    }

    @Override // io.netty.buffer.AbstractByteBuf
    public long _getLongLE(int i) {
        Component componentFindComponent = findComponent(i);
        return i + 8 <= componentFindComponent.endOffset ? componentFindComponent.buf.getLongLE(i - componentFindComponent.offset) : order() == ByteOrder.BIG_ENDIAN ? (_getIntLE(i) & 4294967295L) | ((_getIntLE(i + 4) & 4294967295L) << 32) : ((_getIntLE(i) & 4294967295L) << 32) | (_getIntLE(i + 4) & 4294967295L);
    }

    @Override // io.netty.buffer.ByteBuf
    public ByteBuf getBytes(int i, byte[] bArr, int i2, int i3) {
        checkDstIndex(i, i3, i2, bArr.length);
        if (i3 == 0) {
            return this;
        }
        Component componentFindComponent = findComponent(i);
        int i4 = componentFindComponent.index;
        int i5 = componentFindComponent.offset;
        ByteBuf byteBufBuffer = componentFindComponent.buf;
        while (true) {
            ByteBuf byteBuf = byteBufBuffer;
            int i6 = i - i5;
            int iMin = Math.min(i3, byteBuf.readableBytes() - i6);
            byteBuf.getBytes(i6, bArr, i2, iMin);
            i += iMin;
            i2 += iMin;
            int i7 = i3 - iMin;
            i3 = i7;
            i5 = byteBuf.readableBytes() + i5;
            if (i7 <= 0) {
                return this;
            }
            int i8 = i4 + 1;
            i4 = i8;
            byteBufBuffer = buffer(i8);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [int] */
    /* JADX WARN: Type inference failed for: r0v2, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r0v7, types: [int] */
    @Override // io.netty.buffer.ByteBuf
    public ByteBuf getBytes(int i, ByteBuffer byteBuffer) {
        int iLimit = byteBuffer.limit();
        ?? Remaining = byteBuffer.remaining();
        int i2 = Remaining;
        checkIndex(i, i2);
        if (Remaining == 0) {
            return this;
        }
        try {
            Component componentFindComponent = findComponent(i);
            int i3 = componentFindComponent.index;
            int i4 = componentFindComponent.offset;
            ByteBuf byteBufBuffer = componentFindComponent.buf;
            while (true) {
                ByteBuf byteBuf = byteBufBuffer;
                Remaining = i2;
                int i5 = i;
                int i6 = i - i4;
                int iMin = Math.min(i2, byteBuf.readableBytes() - i6);
                byteBuffer.limit(byteBuffer.position() + iMin);
                byteBuf.getBytes(i6, byteBuffer);
                i = i5 + iMin;
                int i7 = Remaining - iMin;
                i2 = i7;
                i4 += byteBuf.readableBytes();
                if (i7 <= 0) {
                    byteBuffer.limit(iLimit);
                    return this;
                }
                int i8 = i3 + 1;
                i3 = i8;
                byteBufBuffer = buffer(i8);
            }
        } catch (Throwable th) {
            th.limit(iLimit);
            throw Remaining;
        }
    }

    @Override // io.netty.buffer.ByteBuf
    public ByteBuf getBytes(int i, ByteBuf byteBuf, int i2, int i3) {
        checkDstIndex(i, i3, i2, byteBuf.capacity());
        if (i3 == 0) {
            return this;
        }
        Component componentFindComponent = findComponent(i);
        int i4 = componentFindComponent.index;
        int i5 = componentFindComponent.offset;
        ByteBuf byteBufBuffer = componentFindComponent.buf;
        while (true) {
            ByteBuf byteBuf2 = byteBufBuffer;
            int i6 = i - i5;
            int iMin = Math.min(i3, byteBuf2.readableBytes() - i6);
            byteBuf2.getBytes(i6, byteBuf, i2, iMin);
            i += iMin;
            i2 += iMin;
            int i7 = i3 - iMin;
            i3 = i7;
            i5 = byteBuf2.readableBytes() + i5;
            if (i7 <= 0) {
                return this;
            }
            int i8 = i4 + 1;
            i4 = i8;
            byteBufBuffer = buffer(i8);
        }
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
    public ByteBuf getBytes(int i, OutputStream outputStream, int i2) {
        checkIndex(i, i2);
        if (i2 == 0) {
            return this;
        }
        Component componentFindComponent = findComponent(i);
        int i3 = componentFindComponent.index;
        int i4 = componentFindComponent.offset;
        ByteBuf byteBufBuffer = componentFindComponent.buf;
        while (true) {
            ByteBuf byteBuf = byteBufBuffer;
            int i5 = i - i4;
            int iMin = Math.min(i2, byteBuf.readableBytes() - i5);
            byteBuf.getBytes(i5, outputStream, iMin);
            i += iMin;
            int i6 = i2 - iMin;
            i2 = i6;
            i4 = byteBuf.readableBytes() + i4;
            if (i6 <= 0) {
                return this;
            }
            int i7 = i3 + 1;
            i3 = i7;
            byteBufBuffer = buffer(i7);
        }
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [io.netty.buffer.ByteBuf, java.lang.Throwable] */
    @Override // io.netty.buffer.ByteBuf
    public ByteBuf copy(int i, int i2) {
        checkIndex(i, i2);
        ?? Buffer = alloc().buffer(i2);
        try {
            Buffer.writeBytes(this, i, i2);
            return Buffer;
        } catch (Throwable th) {
            th.release();
            throw Buffer;
        }
    }

    @Override // io.netty.buffer.ByteBuf
    public int nioBufferCount() {
        return this.nioBufferCount;
    }

    @Override // io.netty.buffer.ByteBuf
    public ByteBuffer nioBuffer(int i, int i2) {
        checkIndex(i, i2);
        if (this.buffers.length == 1) {
            ByteBuf byteBufBuffer = buffer(0);
            if (byteBufBuffer.nioBufferCount() == 1) {
                return byteBufBuffer.nioBuffer(i, i2);
            }
        }
        ByteBuffer byteBufferOrder = ByteBuffer.allocate(i2).order(order());
        ByteBuffer[] byteBufferArrNioBuffers = nioBuffers(i, i2);
        for (ByteBuffer byteBuffer : byteBufferArrNioBuffers) {
            byteBufferOrder.put(byteBuffer);
        }
        byteBufferOrder.flip();
        return byteBufferOrder;
    }

    @Override // io.netty.buffer.ByteBuf
    public ByteBuffer internalNioBuffer(int i, int i2) {
        if (this.buffers.length == 1) {
            return buffer(0).internalNioBuffer(i, i2);
        }
        throw new UnsupportedOperationException();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // io.netty.buffer.ByteBuf
    public ByteBuffer[] nioBuffers(int i, int i2) {
        checkIndex(i, i2);
        if (i2 == 0) {
            return EmptyArrays.EMPTY_BYTE_BUFFERS;
        }
        RecyclableArrayList recyclableArrayListNewInstance = RecyclableArrayList.newInstance(this.buffers.length);
        try {
            Component componentFindComponent = findComponent(i);
            int i3 = componentFindComponent.index;
            int i4 = componentFindComponent.offset;
            ByteBuf byteBufBuffer = componentFindComponent.buf;
            while (true) {
                ByteBuf byteBuf = byteBufBuffer;
                int i5 = i - i4;
                int iMin = Math.min(i2, byteBuf.readableBytes() - i5);
                int iNioBufferCount = byteBuf.nioBufferCount();
                if (iNioBufferCount == 0) {
                    throw new UnsupportedOperationException();
                }
                if (iNioBufferCount != 1) {
                    Collections.addAll(recyclableArrayListNewInstance, byteBuf.nioBuffers(i5, iMin));
                } else {
                    recyclableArrayListNewInstance.add(byteBuf.nioBuffer(i5, iMin));
                }
                i += iMin;
                int i6 = i2 - iMin;
                i2 = i6;
                i4 += byteBuf.readableBytes();
                if (i6 <= 0) {
                    ByteBuffer[] byteBufferArr = (ByteBuffer[]) recyclableArrayListNewInstance.toArray(new ByteBuffer[0]);
                    recyclableArrayListNewInstance.recycle();
                    return byteBufferArr;
                }
                int i7 = i3 + 1;
                i3 = i7;
                byteBufBuffer = buffer(i7);
            }
        } catch (Throwable th) {
            th.recycle();
            throw this;
        }
    }

    @Override // io.netty.buffer.ByteBuf
    public boolean hasArray() {
        int length = this.buffers.length;
        if (length == 0) {
            return true;
        }
        if (length != 1) {
            return false;
        }
        return buffer(0).hasArray();
    }

    @Override // io.netty.buffer.ByteBuf
    public byte[] array() {
        int length = this.buffers.length;
        if (length == 0) {
            return EmptyArrays.EMPTY_BYTES;
        }
        if (length == 1) {
            return buffer(0).array();
        }
        throw new UnsupportedOperationException();
    }

    @Override // io.netty.buffer.ByteBuf
    public int arrayOffset() {
        int length = this.buffers.length;
        if (length == 0) {
            return 0;
        }
        if (length == 1) {
            return buffer(0).arrayOffset();
        }
        throw new UnsupportedOperationException();
    }

    @Override // io.netty.buffer.ByteBuf
    public boolean hasMemoryAddress() {
        int length = this.buffers.length;
        if (length == 0) {
            return Unpooled.EMPTY_BUFFER.hasMemoryAddress();
        }
        if (length != 1) {
            return false;
        }
        return buffer(0).hasMemoryAddress();
    }

    @Override // io.netty.buffer.ByteBuf
    public long memoryAddress() {
        int length = this.buffers.length;
        if (length == 0) {
            return Unpooled.EMPTY_BUFFER.memoryAddress();
        }
        if (length == 1) {
            return buffer(0).memoryAddress();
        }
        throw new UnsupportedOperationException();
    }

    @Override // io.netty.buffer.AbstractReferenceCountedByteBuf
    public void deallocate() {
        for (int i = 0; i < this.buffers.length; i++) {
            buffer(i).release();
        }
    }

    @Override // io.netty.buffer.AbstractByteBuf, io.netty.buffer.ByteBuf
    public String toString() {
        String string = super.toString();
        return string.substring(0, string.length() - 1) + ", components=" + this.buffers.length + ')';
    }
}
