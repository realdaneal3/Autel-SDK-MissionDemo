package com.autel.drone.sdk.vmodelx.interfaces;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import org.jetbrains.annotations.NotNull;

@Metadata(mv = {1, 5, 1}, k = 1, xi = 48, d1 = {"��\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n��\n\u0002\u0010\u0002\n��\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n��\bf\u0018��2\u00020\u0001J\u001c\u0010\u0002\u001a\u00020\u00032\u0012\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00030\u0005H&¨\u0006\u0007"}, d2 = {"Lcom/autel/drone/sdk/vmodelx/interfaces/IAutelRemoteDevice;", "Lcom/autel/drone/sdk/vmodelx/interfaces/IBaseDevice;", "getRemoteSn", "", "onSuccess", "Lkotlin/Function1;", "", "expose_release"})
/* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/vmodelx/interfaces/IAutelRemoteDevice.class */
public interface IAutelRemoteDevice extends IBaseDevice {
    void getRemoteSn(@NotNull Function1<? super String, Unit> function1);
}
