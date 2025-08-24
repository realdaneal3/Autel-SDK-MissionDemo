package com.autel.base.proguard;

import com.autel.base.proguard.q1;
import com.autel.video.NetWorkProxyJni;
import java.io.FileOutputStream;
import java.io.IOException;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* loaded from: expose-release.aar:classes.jar:com/autel/base/proguard/p1.class */
public final class p1 extends r1 {

    @NotNull
    public final FileOutputStream k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p1(@NotNull String str, @Nullable v vVar, @NotNull n1 n1Var, @NotNull FileOutputStream fileOutputStream) {
        super(str, 16384, vVar, n1Var);
        Intrinsics.checkNotNullParameter(str, "tag");
        Intrinsics.checkNotNullParameter(n1Var, "device");
        Intrinsics.checkNotNullParameter(fileOutputStream, "mOutputStream");
        this.k = fileOutputStream;
    }

    @Override // com.autel.base.proguard.r1
    public final boolean a(@NotNull String str, @NotNull byte[] bArr) throws IOException {
        Intrinsics.checkNotNullParameter(str, "name");
        Intrinsics.checkNotNullParameter(bArr, "buffer");
        int iA = NetWorkProxyJni.a(bArr, this.b);
        int i = iA;
        if (iA <= 0) {
            return false;
        }
        q1.a aVar = q1.a;
        if (q1.b == null) {
            q1.b = new q1();
        }
        q1 q1Var = q1.b;
        Intrinsics.checkNotNull(q1Var);
        q1Var.getClass();
        Intrinsics.checkNotNullParameter("UsbAccessorySend", "tag");
        Intrinsics.checkNotNullParameter(bArr, "buffer");
        int i2 = i % 4;
        if (i2 != 0) {
            int i3 = 4 - i2;
            int i4 = 0;
            if (i3 > 0) {
                while (true) {
                    int i5 = i4 + 1;
                    bArr[i + i4] = 0;
                    if (i5 >= i3) {
                        break;
                    }
                    i4 = i5;
                }
            }
            i += i3;
        }
        this.k.write(bArr, 0, i);
        return true;
    }
}
