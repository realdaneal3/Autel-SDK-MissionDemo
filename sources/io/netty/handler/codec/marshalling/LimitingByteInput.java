package io.netty.handler.codec.marshalling;

import java.io.IOException;
import org.jboss.marshalling.ByteInput;

/* loaded from: expose-release.aar:classes.jar:io/netty/handler/codec/marshalling/LimitingByteInput.class */
class LimitingByteInput implements ByteInput {
    private static final TooBigObjectException EXCEPTION = new TooBigObjectException();
    private final ByteInput input;
    private final long limit;
    private long read;

    /* loaded from: expose-release.aar:classes.jar:io/netty/handler/codec/marshalling/LimitingByteInput$TooBigObjectException.class */
    public static final class TooBigObjectException extends IOException {
        private static final long serialVersionUID = 1;
    }

    public LimitingByteInput(ByteInput byteInput, long j) {
        if (j <= 0) {
            throw new IllegalArgumentException("The limit MUST be > 0");
        }
        this.input = byteInput;
        this.limit = j;
    }

    private int readable(int i) {
        return (int) Math.min(i, this.limit - this.read);
    }

    public void close() {
    }

    public int available() {
        return readable(this.input.available());
    }

    public int read() throws TooBigObjectException {
        if (readable(1) <= 0) {
            throw EXCEPTION;
        }
        int i = this.input.read();
        this.read++;
        return i;
    }

    public int read(byte[] bArr) {
        return read(bArr, 0, bArr.length);
    }

    public int read(byte[] bArr, int i, int i2) throws TooBigObjectException {
        int i3 = readable(i2);
        if (i3 <= 0) {
            throw EXCEPTION;
        }
        int i4 = this.input.read(bArr, i, i3);
        this.read += i4;
        return i4;
    }

    public long skip(long j) throws TooBigObjectException {
        int i = readable((int) j);
        if (i <= 0) {
            throw EXCEPTION;
        }
        long jSkip = this.input.skip(i);
        this.read += jSkip;
        return jSkip;
    }
}
