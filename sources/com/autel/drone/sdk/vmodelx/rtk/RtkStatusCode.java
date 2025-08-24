package com.autel.drone.sdk.vmodelx.rtk;

import com.autel.drone.sdk.libbase.error.IAutelCode;
import kotlin.Metadata;
import org.jetbrains.annotations.Nullable;

@Metadata(mv = {1, 5, 1}, k = 1, xi = 48, d1 = {"��\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0018\u0002\n��\n\u0002\u0010\b\n��\n\u0002\u0010\u000e\n\u0002\b\r\b\u0086\u0001\u0018��2\b\u0012\u0004\u0012\u00020��0\u00012\u00020\u0002B\u0019\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\u0002\u0010\u0007R\u001a\u0010\u0003\u001a\u00020\u0004X\u0096\u000e¢\u0006\u000e\n��\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bR\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012¨\u0006\u0013"}, d2 = {"Lcom/autel/drone/sdk/vmodelx/rtk/RtkStatusCode;", "", "Lcom/autel/drone/sdk/libbase/error/IAutelCode;", "code", "", "msg", "", "(Ljava/lang/String;IILjava/lang/String;)V", "getCode", "()I", "setCode", "(I)V", "getMsg", "()Ljava/lang/String;", "setMsg", "(Ljava/lang/String;)V", "UNKNOWN", "ACCOUNT_NOT_EXIST", "ACCOUNT_AUTOR_FAILED", "expose_release"})
/* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/vmodelx/rtk/RtkStatusCode.class */
public enum RtkStatusCode implements IAutelCode {
    UNKNOWN(0, "未知"),
    ACCOUNT_NOT_EXIST(-5000, "Account is not exist"),
    ACCOUNT_AUTOR_FAILED(-1000, "Account is not exist");

    private int code;

    @Nullable
    private String msg;

    RtkStatusCode(int i, String str) {
        this.code = i;
        this.msg = str;
    }

    @Override // com.autel.drone.sdk.libbase.error.IAutelCode
    public int getCode() {
        return this.code;
    }

    @Override // com.autel.drone.sdk.libbase.error.IAutelCode
    public void setCode(int i) {
        this.code = i;
    }

    @Nullable
    public final String getMsg() {
        return this.msg;
    }

    public final void setMsg(@Nullable String str) {
        this.msg = str;
    }
}
