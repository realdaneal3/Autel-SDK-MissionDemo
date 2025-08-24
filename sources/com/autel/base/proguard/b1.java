package com.autel.base.proguard;

import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClass;

/* loaded from: expose-release.aar:classes.jar:com/autel/base/proguard/b1.class */
public final class b1 {
    public final ByteBuffer a;

    /* JADX WARN: Multi-variable type inference failed */
    public b1() {
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(16);
        this.a = byteBufferAllocate;
        byteBufferAllocate.order(ByteOrder.BIG_ENDIAN);
        Short sh = (short) 86;
        KClass orCreateKotlinClass = Reflection.getOrCreateKotlinClass(Short.class);
        if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(Byte.TYPE))) {
            this.a.put(0, ((Byte) sh).byteValue());
        } else if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(Short.TYPE))) {
            this.a.putShort(0, sh.shortValue());
        } else {
            if (!Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(Integer.TYPE))) {
                throw new IllegalArgumentException("not support type " + Reflection.getOrCreateKotlinClass(Short.class).getSimpleName());
            }
            this.a.putInt(0, ((Integer) sh).intValue());
        }
        KClass orCreateKotlinClass2 = Reflection.getOrCreateKotlinClass(Byte.class);
        if (Intrinsics.areEqual(orCreateKotlinClass2, Reflection.getOrCreateKotlinClass(Byte.TYPE))) {
            this.a.put(2, (byte) 1);
        } else if (Intrinsics.areEqual(orCreateKotlinClass2, Reflection.getOrCreateKotlinClass(Short.TYPE))) {
            this.a.putShort(2, ((Short) (byte) 1).shortValue());
        } else {
            if (!Intrinsics.areEqual(orCreateKotlinClass2, Reflection.getOrCreateKotlinClass(Integer.TYPE))) {
                throw new IllegalArgumentException("not support type " + Reflection.getOrCreateKotlinClass(Byte.class).getSimpleName());
            }
            this.a.putInt(2, ((Integer) (byte) 1).intValue());
        }
        KClass orCreateKotlinClass3 = Reflection.getOrCreateKotlinClass(Byte.class);
        if (Intrinsics.areEqual(orCreateKotlinClass3, Reflection.getOrCreateKotlinClass(Byte.TYPE))) {
            this.a.put(3, (byte) -64);
        } else if (Intrinsics.areEqual(orCreateKotlinClass3, Reflection.getOrCreateKotlinClass(Short.TYPE))) {
            this.a.putShort(3, ((Short) (byte) -64).shortValue());
        } else {
            if (!Intrinsics.areEqual(orCreateKotlinClass3, Reflection.getOrCreateKotlinClass(Integer.TYPE))) {
                throw new IllegalArgumentException("not support type " + Reflection.getOrCreateKotlinClass(Byte.class).getSimpleName());
            }
            this.a.putInt(3, ((Integer) (byte) -64).intValue());
        }
    }
}
