package de.tavendo.autobahn;

import autel.protocol.MessageTypeOuterClass;
import java.io.OutputStream;
import java.nio.Buffer;
import java.nio.ByteBuffer;

/* loaded from: expose-release.aar:classes.jar:de/tavendo/autobahn/ByteBufferOutputStream.class */
public class ByteBufferOutputStream extends OutputStream {
    private final int mInitialSize;
    private final int mGrowSize;
    private ByteBuffer mBuffer;

    public ByteBufferOutputStream() {
        this(MessageTypeOuterClass.MessageType.CAMERA_REBOOT_MSG_VALUE, 65536);
    }

    public ByteBufferOutputStream(int i, int i2) {
        this.mInitialSize = i;
        this.mGrowSize = i2;
        ByteBuffer byteBufferAllocateDirect = ByteBuffer.allocateDirect(i);
        this.mBuffer = byteBufferAllocateDirect;
        byteBufferAllocateDirect.clear();
    }

    public ByteBuffer getBuffer() {
        return this.mBuffer;
    }

    public Buffer flip() {
        return this.mBuffer.flip();
    }

    public Buffer clear() {
        return this.mBuffer.clear();
    }

    public int remaining() {
        return this.mBuffer.remaining();
    }

    public synchronized void expand(int i) {
        if (i > this.mBuffer.capacity()) {
            ByteBuffer byteBuffer = this.mBuffer;
            int iPosition = byteBuffer.position();
            int i2 = this.mGrowSize;
            this.mBuffer = ByteBuffer.allocateDirect(((i / i2) + 1) * i2);
            byteBuffer.clear();
            this.mBuffer.clear();
            this.mBuffer.put(byteBuffer);
            this.mBuffer.position(iPosition);
        }
    }

    @Override // java.io.OutputStream
    public synchronized void write(int i) {
        if (this.mBuffer.position() + 1 > this.mBuffer.capacity()) {
            expand(this.mBuffer.capacity() + 1);
        }
        this.mBuffer.put((byte) i);
    }

    @Override // java.io.OutputStream
    public synchronized void write(byte[] bArr, int i, int i2) {
        if (this.mBuffer.position() + i2 > this.mBuffer.capacity()) {
            expand(this.mBuffer.capacity() + i2);
        }
        this.mBuffer.put(bArr, i, i2);
    }

    @Override // java.io.OutputStream
    public synchronized void write(byte[] bArr) {
        write(bArr, 0, bArr.length);
    }

    public synchronized void write(String str) {
        write(str.getBytes(WebSocket.UTF8_ENCODING));
    }

    public synchronized void crlf() {
        write(13);
        write(10);
    }
}
