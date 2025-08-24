package com.autel.drone.sdk.vmodelx.manager.keyvalue.key;

import com.autel.base.proguard.a;
import com.autel.drone.sdk.pbprotocol.constants.MessageTypeConstant;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.converter.AutelIntConvert;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.key.base.AutelKeyInfo;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.key.base.ComponentType;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

@Metadata(mv = {1, 5, 1}, k = 1, xi = 48, d1 = {"��\u001e\n\u0002\u0018\u0002\n\u0002\u0010��\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n��\bÆ\u0002\u0018��2\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u0017\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\b\n��\u001a\u0004\b\u0006\u0010\u0007R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n��¨\u0006\n"}, d2 = {"Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/key/RadarPropertyKey;", "", "()V", MessageTypeConstant.RADAR_CALIB_STATE, "Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/key/base/AutelKeyInfo;", "", "getRADAR_CALIB_STATE", "()Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/key/base/AutelKeyInfo;", "component", "Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/key/base/ComponentType;", "expose_release"})
/* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/vmodelx/manager/keyvalue/key/RadarPropertyKey.class */
public final class RadarPropertyKey {

    @NotNull
    public static final RadarPropertyKey INSTANCE = new RadarPropertyKey();

    @NotNull
    private static final ComponentType component;

    @NotNull
    private static final AutelKeyInfo<Integer> RADAR_CALIB_STATE;

    private RadarPropertyKey() {
    }

    static {
        ComponentType componentType = ComponentType.RadarProxy;
        component = componentType;
        RADAR_CALIB_STATE = a.a(new AutelKeyInfo(componentType.getValue(), MessageTypeConstant.RADAR_CALIB_STATE, new AutelIntConvert()), true, true, "AutelKeyInfo(\n        co…canSet(true).canGet(true)");
    }

    @NotNull
    public final AutelKeyInfo<Integer> getRADAR_CALIB_STATE() {
        return RADAR_CALIB_STATE;
    }
}
