package com.autel.drone.sdk.vmodelx.nest.entity;

import kotlin.Metadata;

@Metadata(mv = {1, 5, 1}, k = 1, xi = 48, d1 = {"��\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n��\n\u0002\u0010\b\n\u0002\b\n\b\u0086\u0001\u0018��2\b\u0012\u0004\u0012\u00020��0\u0001B\u000f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\f¨\u0006\r"}, d2 = {"Lcom/autel/drone/sdk/vmodelx/nest/entity/AutoModeEnum;", "", "state", "", "(Ljava/lang/String;II)V", "getState", "()I", "setState", "(I)V", "NORMAL", "AUTO_PRE_TAKEOFF", "AUTO_PRE_LAND", "STOP", "expose_release"})
/* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/vmodelx/nest/entity/AutoModeEnum.class */
public enum AutoModeEnum {
    NORMAL(0),
    AUTO_PRE_TAKEOFF(1),
    AUTO_PRE_LAND(2),
    STOP(3);

    private int state;

    AutoModeEnum(int i) {
        this.state = i;
    }

    public final int getState() {
        return this.state;
    }

    public final void setState(int i) {
        this.state = i;
    }
}
