package io.netty.channel;

/* loaded from: expose-release.aar:classes.jar:io/netty/channel/WriteBufferWaterMark.class */
public final class WriteBufferWaterMark {
    private static final int DEFAULT_HIGH_WATER_MARK = 65536;
    private final int low;
    private final int high;
    private static final int DEFAULT_LOW_WATER_MARK = 32768;
    public static final WriteBufferWaterMark DEFAULT = new WriteBufferWaterMark(DEFAULT_LOW_WATER_MARK, 65536, false);

    public WriteBufferWaterMark(int i, int i2) {
        this(i, i2, true);
    }

    public WriteBufferWaterMark(int i, int i2, boolean z) {
        if (z) {
            if (i < 0) {
                throw new IllegalArgumentException("write buffer's low water mark must be >= 0");
            }
            if (i2 < i) {
                throw new IllegalArgumentException("write buffer's high water mark cannot be less than  low water mark (" + i + "): " + i2);
            }
        }
        this.low = i;
        this.high = i2;
    }

    public int low() {
        return this.low;
    }

    public int high() {
        return this.high;
    }

    public String toString() {
        return new StringBuilder(55).append("WriteBufferWaterMark(low: ").append(this.low).append(", high: ").append(this.high).append(")").toString();
    }
}
