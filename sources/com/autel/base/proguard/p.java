package com.autel.base.proguard;

/* loaded from: expose-release.aar:classes.jar:com/autel/base/proguard/p.class */
public final class p extends e0 {
    @Override // com.autel.base.proguard.e0
    public final String f() {
        return "uniform mat4 uMVPMatrix;\nuniform mat4 uSTMatrix;\nuniform int sClip;\nattribute vec4 aPosition;\nattribute vec4 aTextureCoord;\nvarying vec2 vTextureCoord;\nvoid main() {\n    vec4 pos = aTextureCoord;    if(sClip >0 && pos.y < 0.03){\n        pos.y = 0.03;\n    }\n    gl_Position = uMVPMatrix * aPosition;\n    vTextureCoord = (uSTMatrix * pos).xy;\n}\n";
    }

    @Override // com.autel.base.proguard.e0
    public final String a() {
        return "#extension GL_OES_EGL_image_external : require\nprecision mediump float;\nvarying vec2 vTextureCoord;\nuniform samplerExternalOES sTexture;\nvoid main() {\nhighp vec4 rgb_color = texture2D(sTexture, vTextureCoord); \nhighp float lumaince = 0.2568*rgb_color.r+0.5041*rgb_color.g+0.0979*rgb_color.b+0.0625;  \ngl_FragColor = vec4(lumaince, lumaince, lumaince, 1.0); \n}\n";
    }

    @Override // com.autel.base.proguard.e0
    public final void d() {
    }

    @Override // com.autel.base.proguard.e0
    public final void e() {
    }

    @Override // com.autel.base.proguard.e0
    public final void b() {
        super.b();
    }
}
