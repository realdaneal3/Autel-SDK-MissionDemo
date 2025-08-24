package com.autel.drone.sdk.libbase.callback;

import com.autel.drone.sdk.libbase.error.IAutelCode;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv = {1, 5, 1}, k = 1, xi = 48, d1 = {"��\u001a\n\u0002\u0018\u0002\n��\n\u0002\u0010��\n��\n\u0002\u0010\u0002\n��\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018��*\u0004\b��\u0010\u00012\u00020\u0002J\u001f\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\b\u0010\u0007\u001a\u0004\u0018\u00018��H&¢\u0006\u0002\u0010\b¨\u0006\t"}, d2 = {"Lcom/autel/drone/sdk/libbase/callback/CallbackWithParam;", "T", "", "onResult", "", "code", "Lcom/autel/drone/sdk/libbase/error/IAutelCode;", "data", "(Lcom/autel/drone/sdk/libbase/error/IAutelCode;Ljava/lang/Object;)V", "libbase_release"})
/* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/libbase/callback/CallbackWithParam.class */
public interface CallbackWithParam<T> {
    void onResult(@NotNull IAutelCode iAutelCode, @Nullable T t);
}
