package com.autel.base.proguard;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.opengl.GLES20;
import com.autel.module_player.player.AutelPlayerManager;
import java.nio.ByteBuffer;

/* loaded from: expose-release.aar:classes.jar:com/autel/base/proguard/a1.class */
public final class a1 extends e0 {
    public int n = -1;
    public int o;
    public int p;
    public long q;
    public int r;
    public int s;
    public int t;

    public a1(int i) {
        this.r = i;
        c();
    }

    @Override // com.autel.base.proguard.e0
    public final String f() {
        return "attribute vec4 aPosition;\nattribute vec4 aTextureCoord;\nuniform mat4 uMVPMatrix;\nuniform mat4 uSTMatrix;\nuniform int sClip;\n//x:width in {0, 1}, y:height in {0, 1} z:offset in {0, 1}, w:blend factor\nuniform vec4 overexp_texture_param;\nvarying vec2 v_texcoord;\nvarying vec4 v_overexp_texcoord;\nvoid main() {\n    vec4 pos = aTextureCoord;    if(sClip >0 && pos.y < 0.03){\n        pos.y = 0.03;\n    }\n    gl_Position = uMVPMatrix * aPosition;\n    v_texcoord = (uSTMatrix * pos).xy;\n    v_overexp_texcoord = vec4(v_texcoord.x * overexp_texture_param.x + overexp_texture_param.z, v_texcoord.y * overexp_texture_param.y, ceil(overexp_texture_param.w), overexp_texture_param.w*64.0);}\n";
    }

    @Override // com.autel.base.proguard.e0
    public final String a() {
        return "#extension GL_OES_EGL_image_external : require \nvarying highp vec2 v_texcoord; \nvarying highp vec4 v_overexp_texcoord; \nuniform samplerExternalOES sTexture; \nuniform sampler2D s_texture_overexp; \n// use alpha channel to store lumaince \n// const highp vec4 luminanceVec = vec4(0.2126, 0.7152, 0.0722, 1.0); \nvoid main() {\nhighp vec4 rgb_color = texture2D(sTexture, v_texcoord); \nhighp vec4 over_exposed_tex_color = texture2D(s_texture_overexp, v_overexp_texcoord.xy);  \nhighp float lumaince = 0.2568*rgb_color.r+0.5041*rgb_color.g+0.0979*rgb_color.b+0.0625;  \nhighp float blend_factor = clamp(lumaince*64.0 - v_overexp_texcoord.w, 0.0 ,1.0)*v_overexp_texcoord.z;  \nhighp vec4 ret_color = mix(rgb_color, over_exposed_tex_color, blend_factor); \ngl_FragColor = vec4(ret_color.xyz, 1.0); \n}\n";
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.autel.base.proguard.e0
    public final void d() {
        try {
            BitmapFactory.Options options = new BitmapFactory.Options();
            options.inScaled = false;
            Bitmap bitmapDecodeResource = BitmapFactory.decodeResource(AutelPlayerManager.getInstance().getContext().getResources(), this.r, options);
            this.t = bitmapDecodeResource.getWidth();
            int height = bitmapDecodeResource.getHeight();
            this.s = height;
            ByteBuffer byteBufferAllocate = ByteBuffer.allocate(this.t * height * 4);
            bitmapDecodeResource.copyPixelsToBuffer(byteBufferAllocate);
            byteBufferAllocate.clear();
            int iB = f0.b(3553);
            this.n = iB;
            GLES20.glBindTexture(3553, iB);
            GLES20.glTexImage2D(3553, 0, 6408, this.t, this.s, 0, 6408, 5121, byteBufferAllocate);
            int iGlGetUniformLocation = GLES20.glGetUniformLocation(this.d, "s_texture_overexp");
            this.o = iGlGetUniformLocation;
            a(iGlGetUniformLocation, "s_texture_overexp");
            int iGlGetUniformLocation2 = GLES20.glGetUniformLocation(this.d, "overexp_texture_param");
            this.p = iGlGetUniformLocation2;
            a(iGlGetUniformLocation2, "overexp_texture_param");
            this.q = System.currentTimeMillis();
        } catch (Exception unused) {
            printStackTrace();
        }
    }

    @Override // com.autel.base.proguard.e0
    public final void e() {
        GLES20.glActiveTexture(33985);
        GLES20.glBindTexture(3553, this.n);
        GLES20.glUniform1i(this.o, 1);
        GLES20.glUniform4f(this.p, this.k / this.t, this.l / this.s, (System.currentTimeMillis() - this.q) / 32000.0f, 0.85f);
    }

    @Override // com.autel.base.proguard.e0
    public final void b() {
        super.b();
        int i = this.n;
        if (i != -1) {
            f0.a(i);
            this.n = -1;
        }
    }
}
