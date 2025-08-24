package com.autel.drone.sdk.http.http_interface;

import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

@Metadata(mv = {1, 5, 1}, k = 1, xi = 48, d1 = {"��\u001a\n\u0002\u0018\u0002\n��\n\u0002\u0010��\n��\n\u0002\u0010\u0002\n��\n\u0002\u0010\u0003\n\u0002\b\u0004\bf\u0018��*\u0004\b��\u0010\u00012\u00020\u0002J\u0010\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H&J\u0015\u0010\u0007\u001a\u00020\u00042\u0006\u0010\b\u001a\u00028��H&¢\u0006\u0002\u0010\t¨\u0006\n"}, d2 = {"Lcom/autel/drone/sdk/http/http_interface/IAutelApiListener;", "T", "", "onFailure", "", "err", "", "onSuccess", "result", "(Ljava/lang/Object;)V", "libbase_release"})
/* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/http/http_interface/IAutelApiListener.class */
public interface IAutelApiListener<T> {
    void onFailure(@NotNull Throwable th);

    void onSuccess(T t);
}
