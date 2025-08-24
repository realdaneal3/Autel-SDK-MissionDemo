package com.autel.drone.sdk.vmodelx.interfaces;

import com.autel.base.proguard.h1;
import com.autel.drone.sdk.pbprotocol.ProtoProtocol;
import com.autel.drone.sdk.pbprotocol.interaction.config.Config;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

@Metadata(mv = {1, 5, 1}, bv = {}, k = 1, d1 = {"��.\n\u0002\u0018\u0002\n\u0002\u0010��\n\u0002\u0018\u0002\n��\n\u0002\u0018\u0002\n��\n\u0002\u0010\b\n��\n\u0002\u0018\u0002\n��\n\u0002\u0018\u0002\n��\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018��2\u00020\u0001J\b\u0010\u0003\u001a\u00020\u0002H&J\b\u0010\u0005\u001a\u00020\u0004H&J\b\u0010\u0007\u001a\u00020\u0006H&J\b\u0010\t\u001a\u00020\bH&J\b\u0010\u000b\u001a\u00020\nH&J\b\u0010\r\u001a\u00020\fH&¨\u0006\u000e"}, d2 = {"Lcom/autel/drone/sdk/vmodelx/interfaces/IBaseDevice;", "", "Lcom/autel/drone/sdk/vmodelx/interfaces/IKeyManager;", "getKeyManager", "Lcom/autel/drone/sdk/vmodelx/interfaces/IStatesCacheManager;", "getStatesCacheManager", "", "deviceNumber", "Lcom/autel/base/proguard/h1;", "type", "Lcom/autel/drone/sdk/pbprotocol/interaction/config/Config;", "getConfig", "Lcom/autel/drone/sdk/pbprotocol/ProtoProtocol;", "getProtoProtocol", "expose_release"})
/* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/vmodelx/interfaces/IBaseDevice.class */
public interface IBaseDevice {
    @NotNull
    IKeyManager getKeyManager();

    @NotNull
    IStatesCacheManager getStatesCacheManager();

    int deviceNumber();

    @NotNull
    h1 type();

    @NotNull
    Config getConfig();

    @NotNull
    ProtoProtocol getProtoProtocol();
}
