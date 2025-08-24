package com.autel.base.proguard;

import android.opengl.GLES20;

/* loaded from: expose-release.aar:classes.jar:com/autel/base/proguard/x0.class */
public final class x0 extends e0 {
    public int n;
    public float o = 1.0f;

    @Override // com.autel.base.proguard.e0
    public final String f() {
        return "uniform mat4 uMVPMatrix;\nuniform mat4 uSTMatrix;\nuniform int sClip;\nattribute vec4 aPosition;\nattribute vec4 aTextureCoord;\nvarying vec2 vTextureCoord;\nvoid main() {\n    vec4 pos = aTextureCoord;    if(sClip >0 && pos.y < 0.03){\n        pos.y = 0.03;\n    }\n    gl_Position = uMVPMatrix * aPosition;\n    vTextureCoord = (uSTMatrix * pos).xy;\n}\n";
    }

    @Override // com.autel.base.proguard.e0
    public final String a() {
        return "#extension GL_OES_EGL_image_external : require\nprecision mediump float;\nvarying vec2 vTextureCoord;\nuniform samplerExternalOES sTexture;\nuniform float yuv_scale_uniform;\nvoid main() {\n    gl_FragColor = texture2D(sTexture, vTextureCoord)*yuv_scale_uniform;\n}\n";
    }

    @Override // com.autel.base.proguard.e0
    public final void d() {
        int iGlGetUniformLocation = GLES20.glGetUniformLocation(this.d, "yuv_scale_uniform");
        this.n = iGlGetUniformLocation;
        if (iGlGetUniformLocation < 0) {
            throw new RuntimeException(p0.a("Unable to locate '").append(this.n).append("' in program").toString());
        }
    }

    @Override // com.autel.base.proguard.e0
    public final void e() {
        GLES20.glUniform1f(this.n, this.o);
    }

    @Override // com.autel.base.proguard.e0
    public final void b() {
        super.b();
    }
}
