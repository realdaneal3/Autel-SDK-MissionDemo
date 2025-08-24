package org.webrtc;

import android.graphics.SurfaceTexture;
import android.view.Surface;
import javax.microedition.khronos.egl.EGLContext;
import org.jetbrains.annotations.Nullable;
import org.webrtc.EglBase10;
import org.webrtc.EglBase14;

/* loaded from: expose-release.aar:classes.jar:org/webrtc/EglBase.class */
public interface EglBase {
    public static final int EGL_OPENGL_ES2_BIT = 4;
    public static final Object lock = new Object();
    public static final int[] CONFIG_PLAIN = {12324, 8, 12323, 8, 12322, 8, 12352, 4, 12344};
    public static final int[] CONFIG_RGBA = {12324, 8, 12323, 8, 12322, 8, 12321, 8, 12352, 4, 12344};
    public static final int[] CONFIG_PIXEL_BUFFER = {12324, 8, 12323, 8, 12322, 8, 12352, 4, 12339, 1, 12344};
    public static final int[] CONFIG_PIXEL_RGBA_BUFFER = {12324, 8, 12323, 8, 12322, 8, 12321, 8, 12352, 4, 12339, 1, 12344};
    public static final int EGL_RECORDABLE_ANDROID = 12610;
    public static final int[] CONFIG_RECORDABLE = {12324, 8, 12323, 8, 12322, 8, 12352, 4, EGL_RECORDABLE_ANDROID, 1, 12344};

    /* loaded from: expose-release.aar:classes.jar:org/webrtc/EglBase$Context.class */
    public interface Context {
        long getNativeEglContext();
    }

    static EglBase create(@Nullable Context context, int[] iArr) {
        EglBase eglBase;
        if (EglBase14.isEGL14Supported() && (context == null || (context instanceof EglBase14.Context))) {
            eglBase = eglBase14;
            EglBase eglBase14 = new EglBase14((EglBase14.Context) context, iArr);
        } else {
            eglBase = eglBase10;
            EglBase eglBase10 = new EglBase10((EglBase10.Context) context, iArr);
        }
        return eglBase;
    }

    static EglBase create() {
        return create(null, CONFIG_PLAIN);
    }

    static EglBase create(Context context) {
        return create(context, CONFIG_PLAIN);
    }

    static EglBase createEgl10(int[] iArr) {
        return new EglBase10(null, iArr);
    }

    static EglBase createEgl10(EGLContext eGLContext, int[] iArr) {
        return new EglBase10(new EglBase10.Context(eGLContext), iArr);
    }

    static EglBase createEgl14(int[] iArr) {
        return new EglBase14(null, iArr);
    }

    static EglBase createEgl14(android.opengl.EGLContext eGLContext, int[] iArr) {
        return new EglBase14(new EglBase14.Context(eGLContext), iArr);
    }

    void createSurface(Surface surface);

    void createSurface(SurfaceTexture surfaceTexture);

    void createDummyPbufferSurface();

    void createPbufferSurface(int i, int i2);

    Context getEglBaseContext();

    boolean hasSurface();

    int surfaceWidth();

    int surfaceHeight();

    void releaseSurface();

    void release();

    void makeCurrent();

    void detachCurrent();

    void swapBuffers();

    void swapBuffers(long j);
}
