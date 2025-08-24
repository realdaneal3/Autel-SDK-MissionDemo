package com.autel.base.proguard;

import android.opengl.GLES20;
import android.opengl.Matrix;
import android.util.Log;
import java.nio.Buffer;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.FloatBuffer;

/* loaded from: expose-release.aar:classes.jar:com/autel/base/proguard/e0.class */
public abstract class e0 {
    public FloatBuffer c;
    public int d;
    public int e;
    public int f;
    public int g;
    public int h;
    public int i;
    public int j;
    public int k;
    public int l;
    public final String a = getClass().getSimpleName();
    public final float[] b = {-1.0f, -1.0f, 0.0f, 0.0f, 0.0f, 1.0f, -1.0f, 0.0f, 1.0f, 0.0f, -1.0f, 1.0f, 0.0f, 0.0f, 1.0f, 1.0f, 1.0f, 0.0f, 1.0f, 1.0f};
    public float[] m = new float[16];

    public e0() {
        c();
    }

    public abstract String f();

    public abstract String a();

    public abstract void d();

    public abstract void e();

    public final void c() {
        int i;
        FloatBuffer floatBufferAsFloatBuffer = ByteBuffer.allocateDirect(this.b.length * 4).order(ByteOrder.nativeOrder()).asFloatBuffer();
        this.c = floatBufferAsFloatBuffer;
        floatBufferAsFloatBuffer.put(this.b).position(0);
        String strF = f();
        String strA = a();
        int iA = f0.a(35633, strF);
        if (iA == 0) {
            Log.e("GLUtil", "can not create vertex shader");
            i = -1;
        } else {
            int iA2 = f0.a(35632, strA);
            if (iA2 == 0) {
                Log.e("GLUtil", "can not create fregment shader");
                i = -1;
            } else {
                int iGlCreateProgram = GLES20.glCreateProgram();
                if (iGlCreateProgram == 0) {
                    Log.e("GLUtil", "can not create a shader programe");
                    i = -1;
                } else {
                    GLES20.glAttachShader(iGlCreateProgram, iA);
                    GLES20.glAttachShader(iGlCreateProgram, iA2);
                    GLES20.glLinkProgram(iGlCreateProgram);
                    int[] iArr = new int[1];
                    GLES20.glGetProgramiv(iGlCreateProgram, 35714, iArr, 0);
                    if (iArr[0] != 1) {
                        Log.e("GLUtil", "can not link renderer program");
                        Log.e("GLUtil", GLES20.glGetProgramInfoLog(iGlCreateProgram));
                        i = -1;
                    } else {
                        GLES20.glDeleteShader(iA);
                        GLES20.glDeleteShader(iA2);
                        i = iGlCreateProgram;
                    }
                }
            }
        }
        int i2 = i;
        this.d = i;
        if (i2 <= 0) {
            Log.e(this.a, "buildRenderProgram err.");
        } else {
            int iGlGetAttribLocation = GLES20.glGetAttribLocation(i, "aPosition");
            this.e = iGlGetAttribLocation;
            if (iGlGetAttribLocation < 0) {
                Log.e(this.a, "glGetAttribLocation aPosition err.");
            }
            int iGlGetAttribLocation2 = GLES20.glGetAttribLocation(this.d, "aTextureCoord");
            this.f = iGlGetAttribLocation2;
            if (iGlGetAttribLocation2 < 0) {
                Log.e(this.a, "glGetUniformLocation aTextureCoord err.");
            }
            int iGlGetUniformLocation = GLES20.glGetUniformLocation(this.d, "uMVPMatrix");
            this.g = iGlGetUniformLocation;
            if (iGlGetUniformLocation < 0) {
                Log.e(this.a, "glGetUniformLocation uMVPMatrix err.");
            }
            int iGlGetUniformLocation2 = GLES20.glGetUniformLocation(this.d, "uSTMatrix");
            this.h = iGlGetUniformLocation2;
            if (iGlGetUniformLocation2 < 0) {
                Log.e(this.a, "glGetUniformLocation uSTMatrix err.");
            }
            int iGlGetUniformLocation3 = GLES20.glGetUniformLocation(this.d, "sTexture");
            this.j = iGlGetUniformLocation3;
            if (iGlGetUniformLocation3 < 0) {
                Log.e(this.a, "glGetUniformLocation sTexture err.");
            }
            int iGlGetUniformLocation4 = GLES20.glGetUniformLocation(this.d, "sClip");
            this.i = iGlGetUniformLocation4;
            if (iGlGetUniformLocation4 < 0) {
                Log.e(this.a, "glGetUniformLocation muClipHandle err.");
            }
        }
        d();
    }

    public final void a(int i, int i2, int i3, int i4, float[] fArr, int i5) {
        this.k = i3;
        this.l = i4;
        GLES20.glClearColor(0.0f, 0.0f, 0.0f, 1.0f);
        GLES20.glClear(16384);
        GLES20.glUseProgram(this.d);
        GLES20.glViewport(i, i2, i3, i4);
        GLES20.glActiveTexture(33984);
        GLES20.glBindTexture(36197, i5);
        GLES20.glUniform1i(this.j, 0);
        GLES20.glEnableVertexAttribArray(this.e);
        GLES20.glEnableVertexAttribArray(this.f);
        this.c.position(0);
        GLES20.glVertexAttribPointer(this.e, 3, 5126, false, 20, (Buffer) this.c);
        this.c.position(3);
        GLES20.glVertexAttribPointer(this.f, 2, 5126, false, 20, (Buffer) this.c);
        Matrix.setRotateM(this.m, 0, 0.0f, 0.0f, 0.0f, 1.0f);
        GLES20.glUniformMatrix4fv(this.g, 1, false, this.m, 0);
        GLES20.glUniformMatrix4fv(this.h, 1, false, fArr, 0);
        GLES20.glUniform1i(this.i, 0);
        e();
        GLES20.glDrawArrays(5, 0, 4);
        GLES20.glDisableVertexAttribArray(this.e);
        GLES20.glDisableVertexAttribArray(this.f);
        GLES20.glBindTexture(36197, 0);
    }

    public final void a(int i, String str) {
        if (i < 0) {
            throw new RuntimeException("Unable to locate '" + str + "' in program");
        }
    }

    public void b() {
        int i = this.d;
        if (i != 0) {
            GLES20.glDeleteProgram(i);
            this.d = 0;
        }
    }
}
