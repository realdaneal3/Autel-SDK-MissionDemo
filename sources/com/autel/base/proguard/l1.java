package com.autel.base.proguard;

import java.io.IOException;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* loaded from: expose-release.aar:classes.jar:com/autel/base/proguard/l1.class */
public final class l1 extends Lambda implements Function0<Unit> {
    public final /* synthetic */ n1 a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l1(n1 n1Var) {
        super(0);
        this.a = n1Var;
    }

    public final Object invoke() throws IOException {
        this.a.c.close();
        return Unit.INSTANCE;
    }
}
