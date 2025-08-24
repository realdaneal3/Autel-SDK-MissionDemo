package io.netty.util.internal.shaded.org.jctools.util;

import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import sun.misc.Unsafe;

/* loaded from: expose-release.aar:classes.jar:io/netty/util/internal/shaded/org/jctools/util/UnsafeAccess.class */
public class UnsafeAccess {
    public static final boolean SUPPORTS_GET_AND_SET;
    public static final Unsafe UNSAFE;

    static {
        Unsafe unsafe;
        try {
            Field declaredField = Unsafe.class.getDeclaredField("theUnsafe");
            declaredField.setAccessible(true);
            unsafe = (Unsafe) declaredField.get(null);
        } catch (Exception unused) {
            try {
                Constructor declaredConstructor = Unsafe.class.getDeclaredConstructor(new Class[0]);
                declaredConstructor.setAccessible(true);
                unsafe = (Unsafe) declaredConstructor.newInstance(new Object[0]);
            } catch (Exception e) {
                SUPPORTS_GET_AND_SET = false;
                throw new RuntimeException(e);
            }
        }
        Unsafe unsafe2 = unsafe;
        boolean z = false;
        try {
            Class[] clsArr = new Class[3];
            clsArr[0] = Object.class;
            clsArr[1] = Long.TYPE;
            clsArr[2] = Object.class;
            Unsafe.class.getMethod("getAndSetObject", clsArr);
            z = true;
        } catch (Exception unused2) {
        }
        UNSAFE = unsafe2;
        SUPPORTS_GET_AND_SET = z;
    }
}
