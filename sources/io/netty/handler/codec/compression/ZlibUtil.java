package io.netty.handler.codec.compression;

import com.autel.base.proguard.p0;
import com.jcraft.jzlib.Deflater;
import com.jcraft.jzlib.Inflater;
import com.jcraft.jzlib.JZlib;

/* loaded from: expose-release.aar:classes.jar:io/netty/handler/codec/compression/ZlibUtil.class */
final class ZlibUtil {

    /* renamed from: io.netty.handler.codec.compression.ZlibUtil$1, reason: invalid class name */
    /* loaded from: expose-release.aar:classes.jar:io/netty/handler/codec/compression/ZlibUtil$1.class */
    public static /* synthetic */ class AnonymousClass1 {
        public static final /* synthetic */ int[] $SwitchMap$io$netty$handler$codec$compression$ZlibWrapper;

        static {
            int[] iArr = new int[ZlibWrapper.values().length];
            $SwitchMap$io$netty$handler$codec$compression$ZlibWrapper = iArr;
            try {
                iArr[ZlibWrapper.NONE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$io$netty$handler$codec$compression$ZlibWrapper[ZlibWrapper.ZLIB.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$io$netty$handler$codec$compression$ZlibWrapper[ZlibWrapper.GZIP.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                $SwitchMap$io$netty$handler$codec$compression$ZlibWrapper[ZlibWrapper.ZLIB_OR_NONE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    public static void fail(Inflater inflater, String str, int i) {
        throw inflaterException(inflater, str, i);
    }

    public static void fail(Deflater deflater, String str, int i) {
        throw deflaterException(deflater, str, i);
    }

    public static DecompressionException inflaterException(Inflater inflater, String str, int i) {
        return new DecompressionException(str + " (" + i + ')' + (inflater.msg != null ? p0.a(": ").append(inflater.msg).toString() : ""));
    }

    public static CompressionException deflaterException(Deflater deflater, String str, int i) {
        return new CompressionException(str + " (" + i + ')' + (deflater.msg != null ? p0.a(": ").append(deflater.msg).toString() : ""));
    }

    public static JZlib.WrapperType convertWrapperType(ZlibWrapper zlibWrapper) {
        switch (AnonymousClass1.$SwitchMap$io$netty$handler$codec$compression$ZlibWrapper[zlibWrapper.ordinal()]) {
            case 1:
                return JZlib.W_NONE;
            case 2:
                return JZlib.W_ZLIB;
            case 3:
                return JZlib.W_GZIP;
            case 4:
                return JZlib.W_ANY;
            default:
                throw new Error();
        }
    }

    public static int wrapperOverhead(ZlibWrapper zlibWrapper) {
        switch (AnonymousClass1.$SwitchMap$io$netty$handler$codec$compression$ZlibWrapper[zlibWrapper.ordinal()]) {
            case 1:
                return 0;
            case 2:
            case 4:
                return 2;
            case 3:
                return 10;
            default:
                throw new Error();
        }
    }

    private ZlibUtil() {
    }
}
