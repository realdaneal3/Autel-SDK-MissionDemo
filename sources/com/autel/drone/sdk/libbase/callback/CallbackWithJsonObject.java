package com.autel.drone.sdk.libbase.callback;

import com.autel.drone.sdk.libbase.error.AutelError;
import com.google.gson.JsonObject;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv = {1, 5, 1}, k = 1, xi = 48, d1 = {"��\u001e\n\u0002\u0018\u0002\n\u0002\u0010��\n��\n\u0002\u0010\u0002\n��\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n��\bf\u0018��2\u00020\u0001J\u0012\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H&J\u0010\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\bH&¨\u0006\t"}, d2 = {"Lcom/autel/drone/sdk/libbase/callback/CallbackWithJsonObject;", "", "onFailure", "", "error", "Lcom/autel/drone/sdk/libbase/error/AutelError;", "onSuccess", "data", "Lcom/google/gson/JsonObject;", "libbase_release"})
/* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/libbase/callback/CallbackWithJsonObject.class */
public interface CallbackWithJsonObject {
    void onSuccess(@NotNull JsonObject jsonObject);

    void onFailure(@Nullable AutelError autelError);
}
