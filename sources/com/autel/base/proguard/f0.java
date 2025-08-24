package com.autel.base.proguard;

import android.opengl.GLES20;
import android.util.Log;

/* loaded from: expose-release.aar:classes.jar:com/autel/base/proguard/f0.class */
public final class f0 {
    public static int a(int i, String str) {
        int iGlCreateShader = GLES20.glCreateShader(i);
        int i2 = iGlCreateShader;
        a("glCreateShader type=" + i);
        GLES20.glShaderSource(iGlCreateShader, str);
        a("glShaderSource type=" + i);
        GLES20.glCompileShader(iGlCreateShader);
        a("glCompileShader type=" + i);
        int[] iArr = new int[1];
        GLES20.glGetShaderiv(i2, 35713, iArr, 0);
        if (iArr[0] == 0) {
            Log.e("GLUtil", "Could not compile shader " + i + ":");
            Log.e("GLUtil", " " + GLES20.glGetShaderInfoLog(i2));
            GLES20.glDeleteShader(i2);
            i2 = 0;
        }
        return i2;
    }

    public static int b(int i) {
        int[] iArr = new int[1];
        GLES20.glGenTextures(1, iArr, 0);
        int i2 = iArr[0];
        GLES20.glBindTexture(i, i2);
        GLES20.glTexParameterf(i, 10241, 9728.0f);
        GLES20.glTexParameterf(i, 10240, 9729.0f);
        GLES20.glTexParameteri(i, 10242, 10497);
        GLES20.glTexParameteri(i, 10243, 10497);
        return i2;
    }

    public static void a(String str) {
        while (true) {
            int iGlGetError = GLES20.glGetError();
            if (iGlGetError == 0) {
                return;
            } else {
                Log.e("GLUtil", str + ": glError " + iGlGetError);
            }
        }
    }

    public static void a(int i) {
        if (i >= 0) {
            GLES20.glDeleteTextures(1, new int[]{i}, 0);
        }
    }
}
