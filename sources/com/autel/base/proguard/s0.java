package com.autel.base.proguard;

/* loaded from: expose-release.aar:classes.jar:com/autel/base/proguard/s0.class */
public final class s0 {
    public byte a = 0;
    public byte b = 86;
    public byte c = 1;
    public byte d = -64;
    public short e;
    public short f;
    public short g;
    public short h;
    public short i;
    public short j;

    public final String toString() {
        return p0.a("magic0: 0X").append(Integer.toHexString(this.a)).append(",magic1: 0X").append(Integer.toHexString(this.b)).append(",version: 0X").append(Integer.toHexString(this.c)).append(",flag: 0X").append(Integer.toHexString(this.d)).append(",length: 0X").append(Integer.toHexString(this.e)).append(",msg_src: 0X").append(Integer.toHexString(this.f)).append(",msg_dst: 0X").append(Integer.toHexString(this.g)).append(",msg_type: 0X").append(Integer.toHexString(this.h)).append(",sequence: 0X").append(Integer.toHexString(this.i)).append(",package_id: 0X").append(Integer.toHexString(this.j)).append("\n").toString();
    }
}
