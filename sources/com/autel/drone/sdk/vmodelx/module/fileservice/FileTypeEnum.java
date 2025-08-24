package com.autel.drone.sdk.vmodelx.module.fileservice;

import kotlin.Metadata;

@Metadata(mv = {1, 5, 1}, k = 1, xi = 48, d1 = {"��\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n��\n\u0002\u0010\b\n\u0002\b\u0010\b\u0086\u0001\u0018��2\b\u0012\u0004\u0012\u00020��0\u0001B\u000f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012¨\u0006\u0013"}, d2 = {"Lcom/autel/drone/sdk/vmodelx/module/fileservice/FileTypeEnum;", "", "value", "", "(Ljava/lang/String;II)V", "getValue", "()I", "setValue", "(I)V", "OTA", "ELEVATION", "FIXED_NO_FLY_ZONE", "TEMP_NO_FLY_ZONE", "AUTHORIZED_ZONE", "ELECTRIC_BARRIER", "MISSION", "ALBUM", "MISSION_AUDIO", "UNKNOWN", "expose_release"})
/* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/vmodelx/module/fileservice/FileTypeEnum.class */
public enum FileTypeEnum {
    OTA(0),
    ELEVATION(1),
    FIXED_NO_FLY_ZONE(2),
    TEMP_NO_FLY_ZONE(3),
    AUTHORIZED_ZONE(4),
    ELECTRIC_BARRIER(5),
    MISSION(6),
    ALBUM(7),
    MISSION_AUDIO(8),
    UNKNOWN(-1);

    private int value;

    FileTypeEnum(int i) {
        this.value = i;
    }

    public final int getValue() {
        return this.value;
    }

    public final void setValue(int i) {
        this.value = i;
    }
}
