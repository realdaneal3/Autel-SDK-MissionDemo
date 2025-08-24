package com.autel.drone.sdk.pbprotocol.constants;

import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

@Metadata(mv = {1, 5, 1}, k = 1, xi = 48, d1 = {"��\u0014\n\u0002\u0018\u0002\n\u0002\u0010��\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\bÆ\u0002\u0018��2\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n��R\u000e\u0010\u0005\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n��R\u000e\u0010\u0006\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n��¨\u0006\u0007"}, d2 = {"Lcom/autel/drone/sdk/pbprotocol/constants/BatteryConstant;", "", "()V", "BATTERY_DISCHARGE_COUNT_MSG", "", "BATTERY_DISCHARGE_DAY_MSG", BatteryConstant.BATTERY_PROTECTION_MSG, "protocol_release"})
/* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/pbprotocol/constants/BatteryConstant.class */
public final class BatteryConstant {

    @NotNull
    public static final BatteryConstant INSTANCE = new BatteryConstant();

    @NotNull
    public static final String BATTERY_DISCHARGE_DAY_MSG = "BatteryStatus";

    @NotNull
    public static final String BATTERY_DISCHARGE_COUNT_MSG = "BatteryWarning";

    @NotNull
    public static final String BATTERY_PROTECTION_MSG = "BATTERY_PROTECTION_MSG";

    private BatteryConstant() {
    }
}
