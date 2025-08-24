package com.autel.drone.sdk.vmodelx.manager.keyvalue.key;

import com.autel.base.proguard.a;
import com.autel.drone.sdk.pbprotocol.constants.MessageTypeConstant;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.converter.AutelIntToBoolConverter;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.key.base.AutelKeyInfo;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.key.base.ComponentType;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

@Metadata(mv = {1, 5, 1}, k = 1, xi = 48, d1 = {"�� \n\u0002\u0018\u0002\n\u0002\u0010��\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018��2\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u0017\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\b\n��\u001a\u0004\b\u0006\u0010\u0007R\u0017\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\b\n��\u001a\u0004\b\t\u0010\u0007R\u0017\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\b\n��\u001a\u0004\b\u000b\u0010\u0007R\u0011\u0010\f\u001a\u00020\r¢\u0006\b\n��\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, d2 = {"Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/key/MissionManagerKey;", "", "()V", "KeyPreciseLand", "Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/key/base/AutelKeyInfo;", "", "getKeyPreciseLand", "()Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/key/base/AutelKeyInfo;", "KeyRadarFusion", "getKeyRadarFusion", "KeyReturnObsEnable", "getKeyReturnObsEnable", "component", "Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/key/base/ComponentType;", "getComponent", "()Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/key/base/ComponentType;", "expose_release"})
/* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/vmodelx/manager/keyvalue/key/MissionManagerKey.class */
public final class MissionManagerKey {

    @NotNull
    public static final MissionManagerKey INSTANCE = new MissionManagerKey();

    @NotNull
    private static final ComponentType component;

    @NotNull
    private static final AutelKeyInfo<Boolean> KeyRadarFusion;

    @NotNull
    private static final AutelKeyInfo<Boolean> KeyPreciseLand;

    @NotNull
    private static final AutelKeyInfo<Boolean> KeyReturnObsEnable;

    private MissionManagerKey() {
    }

    static {
        ComponentType componentType = ComponentType.MISSION_MANAGER;
        component = componentType;
        KeyRadarFusion = a.a(new AutelKeyInfo(componentType.getValue(), MessageTypeConstant.MISSION_MANAGER_RADAR_FUSION, new AutelIntToBoolConverter()), true, true, "AutelKeyInfo(\n          …canSet(true).canGet(true)");
        KeyPreciseLand = a.a(new AutelKeyInfo(componentType.getValue(), MessageTypeConstant.MISSION_MANAGER_PRECISE_LAND_ENABLE, new AutelIntToBoolConverter()), true, true, "AutelKeyInfo(\n          …canSet(true).canGet(true)");
        KeyReturnObsEnable = a.a(new AutelKeyInfo(componentType.getValue(), MessageTypeConstant.MISSION_MANAGER_RETURN_OBS_ENABLE, new AutelIntToBoolConverter()), true, true, "AutelKeyInfo(\n          …canSet(true).canGet(true)");
    }

    @NotNull
    public final ComponentType getComponent() {
        return component;
    }

    @NotNull
    public final AutelKeyInfo<Boolean> getKeyRadarFusion() {
        return KeyRadarFusion;
    }

    @NotNull
    public final AutelKeyInfo<Boolean> getKeyPreciseLand() {
        return KeyPreciseLand;
    }

    @NotNull
    public final AutelKeyInfo<Boolean> getKeyReturnObsEnable() {
        return KeyReturnObsEnable;
    }
}
