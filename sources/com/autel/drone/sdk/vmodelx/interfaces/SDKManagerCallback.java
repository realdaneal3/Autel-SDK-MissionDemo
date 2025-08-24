package com.autel.drone.sdk.vmodelx.interfaces;

import com.autel.drone.sdk.libbase.error.AutelError;
import kotlin.Metadata;
import org.jetbrains.annotations.Nullable;

@Metadata(mv = {1, 5, 1}, k = 1, xi = 48, d1 = {"��\u0018\n\u0002\u0018\u0002\n\u0002\u0010��\n��\n\u0002\u0010\u0002\n��\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018��2\u00020\u0001J\u0012\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H&J\b\u0010\u0006\u001a\u00020\u0003H&¨\u0006\u0007"}, d2 = {"Lcom/autel/drone/sdk/vmodelx/interfaces/SDKManagerCallback;", "", "onRegisterFailure", "", "error", "Lcom/autel/drone/sdk/libbase/error/AutelError;", "onRegisterSuccess", "expose_release"})
/* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/vmodelx/interfaces/SDKManagerCallback.class */
public interface SDKManagerCallback {
    void onRegisterSuccess();

    void onRegisterFailure(@Nullable AutelError autelError);
}
