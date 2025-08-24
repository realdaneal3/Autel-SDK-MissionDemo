package io.netty.util.internal;

/* loaded from: expose-release.aar:classes.jar:io/netty/util/internal/NativeLibraryUtil.class */
final class NativeLibraryUtil {
    public static void loadLibrary(String str, boolean z) {
        if (z) {
            System.load(str);
        } else {
            System.loadLibrary(str);
        }
    }

    private NativeLibraryUtil() {
    }
}
