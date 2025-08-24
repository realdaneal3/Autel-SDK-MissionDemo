package com.autel.drone.sdk.vmodelx.manager.keyvalue.key;

import com.autel.base.proguard.a;
import com.autel.base.proguard.d;
import com.autel.drone.sdk.pbprotocol.constants.MessageTypeConstant;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.converter.AutelIntConvert;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.converter.AutelIntToBoolConverter;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.key.base.AutelKeyInfo;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

@Metadata(mv = {1, 5, 1}, k = 1, xi = 48, d1 = {"�� \n\u0002\u0018\u0002\n\u0002\u0010��\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\bÆ\u0002\u0018��2\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u0017\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\b\n��\u001a\u0004\b\u0006\u0010\u0007R\u0017\u0010\b\u001a\b\u0012\u0004\u0012\u00020\t0\u0004¢\u0006\b\n��\u001a\u0004\b\n\u0010\u0007¨\u0006\u000b"}, d2 = {"Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/key/AutonomyKey;", "", "()V", "KeyAutonomyMifBagRecordEnable", "Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/key/base/AutelKeyInfo;", "", "getKeyAutonomyMifBagRecordEnable", "()Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/key/base/AutelKeyInfo;", "KeyPlannerBagRecordEnable", "", "getKeyPlannerBagRecordEnable", "expose_release"})
/* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/vmodelx/manager/keyvalue/key/AutonomyKey.class */
public final class AutonomyKey {

    @NotNull
    public static final AutonomyKey INSTANCE = new AutonomyKey();

    @NotNull
    private static final AutelKeyInfo<Integer> KeyAutonomyMifBagRecordEnable;

    @NotNull
    private static final AutelKeyInfo<Boolean> KeyPlannerBagRecordEnable;

    private AutonomyKey() {
    }

    static {
        MissionManagerKey missionManagerKey = MissionManagerKey.INSTANCE;
        KeyAutonomyMifBagRecordEnable = a.a(new AutelKeyInfo(missionManagerKey.getComponent().getValue(), MessageTypeConstant.AUTONOMY_MIF_BAG_RECORD_ENABLE, new AutelIntConvert()), true, true, "AutelKeyInfo(\n        Mi…canSet(true).canGet(true)");
        KeyPlannerBagRecordEnable = d.a(new AutelKeyInfo(missionManagerKey.getComponent().getValue(), MessageTypeConstant.PLANNER_BAG_RECORD_ENABLE, new AutelIntToBoolConverter()), true, true, "AutelKeyInfo(\n          …canGet(true).canSet(true)");
    }

    @NotNull
    public final AutelKeyInfo<Integer> getKeyAutonomyMifBagRecordEnable() {
        return KeyAutonomyMifBagRecordEnable;
    }

    @NotNull
    public final AutelKeyInfo<Boolean> getKeyPlannerBagRecordEnable() {
        return KeyPlannerBagRecordEnable;
    }
}
