package com.autel.base.proguard;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* loaded from: expose-release.aar:classes.jar:com/autel/base/proguard/m1.class */
public final class m1 extends Lambda implements Function0<Unit> {
    public static final m1 a = new m1();

    public m1() {
        super(0);
    }

    public final Object invoke() throws InterruptedException {
        Thread.sleep(200L);
        return Unit.INSTANCE;
    }
}
