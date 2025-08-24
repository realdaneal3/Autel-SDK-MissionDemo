package com.autel.base.proguard;

import java.util.ArrayList;
import kotlin.jvm.JvmStatic;
import org.jetbrains.annotations.NotNull;

/* loaded from: expose-release.aar:classes.jar:com/autel/base/proguard/q0.class */
public final class q0 {
    public static boolean a;

    /* loaded from: expose-release.aar:classes.jar:com/autel/base/proguard/q0$a.class */
    public static final class a {

        @NotNull
        public static final a a = new a();

        @NotNull
        public static final q0 b = new q0();
    }

    public q0() throws Throwable {
        if (a) {
            throw new Throwable("SingleTon is being attacked.");
        }
        a = true;
        new ArrayList();
    }

    @JvmStatic
    @NotNull
    public static final q0 a() {
        a aVar = a.a;
        return a.b;
    }
}
