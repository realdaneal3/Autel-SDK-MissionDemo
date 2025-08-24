package com.autel.drone.sdk.vmodelx.manager;

import com.autel.drone.sdk.vmodelx.interfaces.IStatesCacheManager;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.key.base.AutelKey;
import io.netty.handler.ssl.SslContext;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(mv = {1, 5, 1}, k = 1, xi = 48, d1 = {"��0\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010��\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\u0018��2\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J!\u0010\b\u001a\u0002H\t\"\u0004\b��\u0010\t2\f\u0010\n\u001a\b\u0012\u0004\u0012\u0002H\t0\u000bH\u0016¢\u0006\u0002\u0010\fJ\b\u0010\r\u001a\u00020\u000eH\u0016J)\u0010\u000f\u001a\u00020\u000e\"\u0004\b��\u0010\t2\f\u0010\n\u001a\b\u0012\u0004\u0012\u0002H\t0\u000b2\u0006\u0010\u0010\u001a\u0002H\tH\u0016¢\u0006\u0002\u0010\u0011R*\u0010\u0003\u001a\u001e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004j\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0006`\u0007X\u0082\u000e¢\u0006\u0002\n��¨\u0006\u0012"}, d2 = {"Lcom/autel/drone/sdk/vmodelx/manager/StatesCacheManager;", "Lcom/autel/drone/sdk/vmodelx/interfaces/IStatesCacheManager;", "()V", "statesCacheMap", "Ljava/util/HashMap;", "", "", "Lkotlin/collections/HashMap;", "getKeyState", "Result", SslContext.ALIAS, "Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/key/base/AutelKey;", "(Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/key/base/AutelKey;)Ljava/lang/Object;", "resetAllKeyStates", "", "saveKeyState", "stateValue", "(Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/key/base/AutelKey;Ljava/lang/Object;)V", "expose_release"})
/* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/vmodelx/manager/StatesCacheManager.class */
public final class StatesCacheManager implements IStatesCacheManager {

    @NotNull
    private HashMap<String, Object> statesCacheMap = new HashMap<>();

    @Override // com.autel.drone.sdk.vmodelx.interfaces.IStatesCacheManager
    public <Result> void saveKeyState(@NotNull AutelKey<Result> autelKey, Result result) {
        Intrinsics.checkNotNullParameter(autelKey, SslContext.ALIAS);
        HashMap<String, Object> map = this.statesCacheMap;
        String autelKeyString = autelKey.getAutelKeyString();
        Intrinsics.checkNotNullExpressionValue(autelKeyString, "key.autelKeyString");
        Intrinsics.checkNotNull(result);
        map.put(autelKeyString, result);
    }

    @Override // com.autel.drone.sdk.vmodelx.interfaces.IStatesCacheManager
    public <Result> Result getKeyState(@NotNull AutelKey<Result> autelKey) {
        Intrinsics.checkNotNullParameter(autelKey, SslContext.ALIAS);
        return (Result) this.statesCacheMap.get(autelKey.getAutelKeyString());
    }

    @Override // com.autel.drone.sdk.vmodelx.interfaces.IStatesCacheManager
    public void resetAllKeyStates() {
        this.statesCacheMap.clear();
    }
}
