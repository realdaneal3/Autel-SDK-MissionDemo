package com.autel.base.proguard;

import android.graphics.SurfaceTexture;
import javax.microedition.khronos.egl.EGL10;
import javax.microedition.khronos.egl.EGLConfig;
import javax.microedition.khronos.egl.EGLContext;
import javax.microedition.khronos.egl.EGLDisplay;
import javax.microedition.khronos.egl.EGLSurface;

/* loaded from: expose-release.aar:classes.jar:com/autel/base/proguard/z.class */
public final class z {
    public EGL10 a;
    public EGLDisplay b;
    public EGLContext d;
    public EGLSurface e;
    public EGLConfig[] c = new EGLConfig[1];
    public boolean f = false;
    public int[] g = new int[1];
    public int[] h = {12324, 8, 12323, 8, 12322, 8, 12321, 8, 12352, 4, 12339, 1, 12344};
    public int[] i = {12440, 2, 12344};

    public final void a(SurfaceTexture surfaceTexture) {
        EGLSurface eGLSurfaceEglCreateWindowSurface = this.a.eglCreateWindowSurface(this.b, this.c[0], surfaceTexture, null);
        this.e = eGLSurfaceEglCreateWindowSurface;
        if (eGLSurfaceEglCreateWindowSurface.equals(EGL10.EGL_NO_SURFACE)) {
            throw new RuntimeException("unable to create window mSurface");
        }
        EGL10 egl10 = this.a;
        EGLDisplay eGLDisplay = this.b;
        EGLSurface eGLSurface = this.e;
        if (!egl10.eglMakeCurrent(eGLDisplay, eGLSurface, eGLSurface, this.d)) {
            throw new RuntimeException("eglMakeCurrent failed");
        }
        this.f = true;
    }

    public final void a() {
        EGLDisplay eGLDisplay = this.b;
        if (eGLDisplay != null && eGLDisplay != EGL10.EGL_NO_DISPLAY) {
            EGL10 egl10 = this.a;
            EGLSurface eGLSurface = EGL10.EGL_NO_SURFACE;
            egl10.eglMakeCurrent(eGLDisplay, eGLSurface, eGLSurface, EGL10.EGL_NO_CONTEXT);
        }
        EGLSurface eGLSurface2 = this.e;
        if (eGLSurface2 != null && eGLSurface2 != EGL10.EGL_NO_SURFACE) {
            this.a.eglDestroySurface(this.b, eGLSurface2);
            this.e = EGL10.EGL_NO_SURFACE;
        }
        EGLContext eGLContext = this.d;
        if (eGLContext != null && eGLContext != EGL10.EGL_NO_CONTEXT) {
            this.a.eglDestroyContext(this.b, eGLContext);
            this.d = EGL10.EGL_NO_CONTEXT;
        }
        EGLDisplay eGLDisplay2 = this.b;
        if (eGLDisplay2 != null && eGLDisplay2 != EGL10.EGL_NO_DISPLAY) {
            this.a.eglTerminate(eGLDisplay2);
            this.b = EGL10.EGL_NO_DISPLAY;
        }
        this.f = false;
    }
}
