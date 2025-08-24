package com.autel.drone.sdk.vmodelx.manager.keyvalue.value.aiservice.enums;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(mv = {1, 5, 1}, k = 1, xi = 48, d1 = {"��\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n��\n\u0002\u0010\b\n��\n\u0002\u0010\u000e\n\u0002\b\u000e\b\u0086\u0001\u0018��2\b\u0012\u0004\u0012\u00020��0\u0001B\u0017\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006R\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012¨\u0006\u0013"}, d2 = {"Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/aiservice/enums/AiDetectSceneTypeEnum;", "", "value", "", "info", "", "(Ljava/lang/String;IILjava/lang/String;)V", "getInfo", "()Ljava/lang/String;", "setInfo", "(Ljava/lang/String;)V", "getValue", "()I", "setValue", "(I)V", "SCENE_TYPE_UNIVERSAL", "SCENE_TYPE_SECURITY", "SCENE_TYPE_GRID", "UNRECOGNIZED", "expose_release"})
/* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/vmodelx/manager/keyvalue/value/aiservice/enums/AiDetectSceneTypeEnum.class */
public enum AiDetectSceneTypeEnum {
    SCENE_TYPE_UNIVERSAL(0, "通用"),
    SCENE_TYPE_SECURITY(1, "安防"),
    SCENE_TYPE_GRID(2, "电网场景/电力巡检场景"),
    UNRECOGNIZED(-1, "未识别");

    private int value;

    @NotNull
    private String info;

    AiDetectSceneTypeEnum(int i, String str) {
        this.value = i;
        this.info = str;
    }

    public final int getValue() {
        return this.value;
    }

    public final void setValue(int i) {
        this.value = i;
    }

    @NotNull
    public final String getInfo() {
        return this.info;
    }

    public final void setInfo(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.info = str;
    }
}
