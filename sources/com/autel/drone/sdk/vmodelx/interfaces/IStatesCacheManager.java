package com.autel.drone.sdk.vmodelx.interfaces;

import com.autel.drone.sdk.vmodelx.manager.keyvalue.key.base.AutelKey;
import io.netty.handler.ssl.SslContext;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

@Metadata(mv = {1, 5, 1}, k = 1, xi = 48, d1 = {"��\u001c\n\u0002\u0018\u0002\n\u0002\u0010��\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\bf\u0018��2\u00020\u0001J!\u0010\u0002\u001a\u0002H\u0003\"\u0004\b��\u0010\u00032\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u0002H\u00030\u0005H&¢\u0006\u0002\u0010\u0006J\b\u0010\u0007\u001a\u00020\bH&J)\u0010\t\u001a\u00020\b\"\u0004\b��\u0010\u00032\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u0002H\u00030\u00052\u0006\u0010\n\u001a\u0002H\u0003H&¢\u0006\u0002\u0010\u000b¨\u0006\f"}, d2 = {"Lcom/autel/drone/sdk/vmodelx/interfaces/IStatesCacheManager;", "", "getKeyState", "Result", SslContext.ALIAS, "Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/key/base/AutelKey;", "(Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/key/base/AutelKey;)Ljava/lang/Object;", "resetAllKeyStates", "", "saveKeyState", "stateValue", "(Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/key/base/AutelKey;Ljava/lang/Object;)V", "expose_release"})
/* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/vmodelx/interfaces/IStatesCacheManager.class */
public interface IStatesCacheManager {
    <Result> void saveKeyState(@NotNull AutelKey<Result> autelKey, Result result);

    <Result> Result getKeyState(@NotNull AutelKey<Result> autelKey);

    void resetAllKeyStates();
}
