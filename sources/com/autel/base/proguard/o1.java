package com.autel.base.proguard;

import com.autel.base.proguard.q1;
import com.autel.video.NetWorkProxyJni;
import java.io.FileInputStream;
import java.io.IOException;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* loaded from: expose-release.aar:classes.jar:com/autel/base/proguard/o1.class */
public final class o1 extends r1 {

    @NotNull
    public final FileInputStream k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o1(@NotNull String str, @Nullable v vVar, @NotNull n1 n1Var, @NotNull FileInputStream fileInputStream) {
        super(str, 98304, vVar, n1Var);
        Intrinsics.checkNotNullParameter(str, "tag");
        Intrinsics.checkNotNullParameter(n1Var, "device");
        Intrinsics.checkNotNullParameter(fileInputStream, "mInputStream");
        this.k = fileInputStream;
    }

    @Override // com.autel.base.proguard.r1
    public final boolean a(@NotNull String str, @NotNull byte[] bArr) throws IOException {
        Intrinsics.checkNotNullParameter(str, "name");
        Intrinsics.checkNotNullParameter(bArr, "buffer");
        int i = this.k.read(bArr);
        if (i <= 0) {
            return false;
        }
        NetWorkProxyJni.b(bArr, i);
        q1.a aVar = q1.a;
        if (q1.b == null) {
            q1.b = new q1();
        }
        q1 q1Var = q1.b;
        Intrinsics.checkNotNull(q1Var);
        q1Var.getClass();
        Intrinsics.checkNotNullParameter("UsbAccessoryReceive", "tag");
        Intrinsics.checkNotNullParameter(bArr, "buffer");
        return true;
    }
}
