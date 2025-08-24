package io.netty.handler.codec.json;

import com.autel.base.proguard.m0;
import com.autel.base.proguard.p0;
import io.netty.buffer.ByteBuf;
import io.netty.buffer.ByteBufUtil;
import io.netty.channel.ChannelHandlerContext;
import io.netty.handler.codec.ByteToMessageDecoder;
import io.netty.handler.codec.CorruptedFrameException;
import io.netty.handler.codec.TooLongFrameException;
import java.util.List;

/* loaded from: expose-release.aar:classes.jar:io/netty/handler/codec/json/JsonObjectDecoder.class */
public class JsonObjectDecoder extends ByteToMessageDecoder {
    private static final int ST_CORRUPTED = -1;
    private static final int ST_INIT = 0;
    private static final int ST_DECODING_NORMAL = 1;
    private static final int ST_DECODING_ARRAY_STREAM = 2;
    private int openBraces;
    private int idx;
    private int lastReaderIndex;
    private int state;
    private boolean insideString;
    private final int maxObjectLength;
    private final boolean streamArrayElements;

    public JsonObjectDecoder() {
        this(1048576);
    }

    public JsonObjectDecoder(int i) {
        this(i, false);
    }

    public JsonObjectDecoder(boolean z) {
        this(1048576, z);
    }

    public JsonObjectDecoder(int i, boolean z) {
        if (i < 1) {
            throw new IllegalArgumentException("maxObjectLength must be a positive int");
        }
        this.maxObjectLength = i;
        this.streamArrayElements = z;
    }

    private void decodeByte(byte b, ByteBuf byteBuf, int i) {
        if ((b == 123 || b == 91) && !this.insideString) {
            this.openBraces++;
            return;
        }
        if ((b == 125 || b == 93) && !this.insideString) {
            this.openBraces--;
            return;
        }
        if (b == 34) {
            if (!this.insideString) {
                this.insideString = true;
                return;
            }
            int i2 = 0;
            while (true) {
                i--;
                if (i < 0 || byteBuf.getByte(i) != 92) {
                    break;
                } else {
                    i2++;
                }
            }
            if (i2 % 2 == 0) {
                this.insideString = false;
            }
        }
    }

    private void initDecoding(byte b) {
        this.openBraces = 1;
        if (b == 91 && this.streamArrayElements) {
            this.state = 2;
        } else {
            this.state = 1;
        }
    }

    private void reset() {
        this.insideString = false;
        this.state = 0;
        this.openBraces = 0;
    }

    @Override // io.netty.handler.codec.ByteToMessageDecoder
    public void decode(ChannelHandlerContext channelHandlerContext, ByteBuf byteBuf, List<Object> list) {
        int i;
        if (this.state == -1) {
            byteBuf.skipBytes(byteBuf.readableBytes());
            return;
        }
        if (this.idx > byteBuf.readerIndex() && this.lastReaderIndex != byteBuf.readerIndex()) {
            this.idx = (this.idx - this.lastReaderIndex) + byteBuf.readerIndex();
        }
        int i2 = this.idx;
        int iWriterIndex = byteBuf.writerIndex();
        if (iWriterIndex > this.maxObjectLength) {
            byteBuf.skipBytes(byteBuf.readableBytes());
            reset();
            throw new TooLongFrameException(p0.a("object length exceeds ").append(this.maxObjectLength).append(": ").append(iWriterIndex).append(" bytes discarded").toString());
        }
        while (i2 < iWriterIndex) {
            byte b = byteBuf.getByte(i2);
            int i3 = this.state;
            if (i3 == 1) {
                decodeByte(b, byteBuf, i2);
                if (this.openBraces == 0) {
                    int i4 = i2 + 1;
                    ByteBuf byteBufExtractObject = extractObject(channelHandlerContext, byteBuf, byteBuf.readerIndex(), i4 - byteBuf.readerIndex());
                    if (byteBufExtractObject != null) {
                        list.add(byteBufExtractObject);
                    }
                    byteBuf.readerIndex(i4);
                    reset();
                }
            } else if (i3 == 2) {
                decodeByte(b, byteBuf, i2);
                if (!this.insideString && (((i = this.openBraces) == 1 && b == 44) || (i == 0 && b == 93))) {
                    for (int i5 = byteBuf.readerIndex(); Character.isWhitespace(byteBuf.getByte(i5)); i5++) {
                        byteBuf.skipBytes(1);
                    }
                    int i6 = i2 - 1;
                    while (i6 >= byteBuf.readerIndex() && Character.isWhitespace(byteBuf.getByte(i6))) {
                        i6--;
                    }
                    ByteBuf byteBufExtractObject2 = extractObject(channelHandlerContext, byteBuf, byteBuf.readerIndex(), (i6 + 1) - byteBuf.readerIndex());
                    if (byteBufExtractObject2 != null) {
                        list.add(byteBufExtractObject2);
                    }
                    byteBuf.readerIndex(i2 + 1);
                    if (b == 93) {
                        reset();
                    }
                }
            } else {
                if (b == 123 || b == 91) {
                    initDecoding(b);
                    if (this.state == 2) {
                    }
                } else if (!Character.isWhitespace(b)) {
                    this.state = -1;
                    throw new CorruptedFrameException(m0.a("invalid JSON received at byte position ", i2, ": ").append(ByteBufUtil.hexDump(byteBuf)).toString());
                }
                byteBuf.skipBytes(1);
            }
            i2++;
        }
        if (byteBuf.readableBytes() == 0) {
            this.idx = 0;
        } else {
            this.idx = i2;
        }
        this.lastReaderIndex = byteBuf.readerIndex();
    }

    public ByteBuf extractObject(ChannelHandlerContext channelHandlerContext, ByteBuf byteBuf, int i, int i2) {
        return byteBuf.retainedSlice(i, i2);
    }
}
