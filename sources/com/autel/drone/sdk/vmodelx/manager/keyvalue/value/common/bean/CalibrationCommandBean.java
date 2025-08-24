package com.autel.drone.sdk.vmodelx.manager.keyvalue.value.common.bean;

import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.common.enums.CalibrationTypeEnum;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.common.enums.CmdEnum;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv = {1, 5, 1}, k = 1, xi = 48, d1 = {"��,\n\u0002\u0018\u0002\n\u0002\u0010��\n��\n\u0002\u0018\u0002\n��\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n��\n\u0002\u0010\u000e\n��\b\u0086\b\u0018��2\u00020\u0001B\u0019\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u0011\u001a\u00020��2\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001J\t\u0010\u0017\u001a\u00020\u0018HÖ\u0001R\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000e¨\u0006\u0019"}, d2 = {"Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/common/bean/CalibrationCommandBean;", "", "type", "Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/common/enums/CalibrationTypeEnum;", "cmd", "Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/common/enums/CmdEnum;", "(Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/common/enums/CalibrationTypeEnum;Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/common/enums/CmdEnum;)V", "getCmd", "()Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/common/enums/CmdEnum;", "setCmd", "(Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/common/enums/CmdEnum;)V", "getType", "()Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/common/enums/CalibrationTypeEnum;", "setType", "(Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/common/enums/CalibrationTypeEnum;)V", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "", "expose_release"})
/* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/vmodelx/manager/keyvalue/value/common/bean/CalibrationCommandBean.class */
public final class CalibrationCommandBean {

    @NotNull
    private CalibrationTypeEnum type;

    @NotNull
    private CmdEnum cmd;

    public CalibrationCommandBean(@NotNull CalibrationTypeEnum calibrationTypeEnum, @NotNull CmdEnum cmdEnum) {
        Intrinsics.checkNotNullParameter(calibrationTypeEnum, "type");
        Intrinsics.checkNotNullParameter(cmdEnum, "cmd");
        this.type = calibrationTypeEnum;
        this.cmd = cmdEnum;
    }

    public /* synthetic */ CalibrationCommandBean(CalibrationTypeEnum calibrationTypeEnum, CmdEnum cmdEnum, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? CalibrationTypeEnum.UNKNOWN : calibrationTypeEnum, (i & 2) != 0 ? CmdEnum.UNKNOWN : cmdEnum);
    }

    public static /* synthetic */ CalibrationCommandBean copy$default(CalibrationCommandBean calibrationCommandBean, CalibrationTypeEnum calibrationTypeEnum, CmdEnum cmdEnum, int i, Object obj) {
        if ((i & 1) != 0) {
            calibrationTypeEnum = calibrationCommandBean.type;
        }
        if ((i & 2) != 0) {
            cmdEnum = calibrationCommandBean.cmd;
        }
        return calibrationCommandBean.copy(calibrationTypeEnum, cmdEnum);
    }

    public CalibrationCommandBean() {
        this(null, null, 3, null);
    }

    @NotNull
    public final CalibrationTypeEnum getType() {
        return this.type;
    }

    public final void setType(@NotNull CalibrationTypeEnum calibrationTypeEnum) {
        Intrinsics.checkNotNullParameter(calibrationTypeEnum, "<set-?>");
        this.type = calibrationTypeEnum;
    }

    @NotNull
    public final CmdEnum getCmd() {
        return this.cmd;
    }

    public final void setCmd(@NotNull CmdEnum cmdEnum) {
        Intrinsics.checkNotNullParameter(cmdEnum, "<set-?>");
        this.cmd = cmdEnum;
    }

    @NotNull
    public final CalibrationTypeEnum component1() {
        return this.type;
    }

    @NotNull
    public final CmdEnum component2() {
        return this.cmd;
    }

    @NotNull
    public final CalibrationCommandBean copy(@NotNull CalibrationTypeEnum calibrationTypeEnum, @NotNull CmdEnum cmdEnum) {
        Intrinsics.checkNotNullParameter(calibrationTypeEnum, "type");
        Intrinsics.checkNotNullParameter(cmdEnum, "cmd");
        return new CalibrationCommandBean(calibrationTypeEnum, cmdEnum);
    }

    @NotNull
    public String toString() {
        return "CalibrationCommandBean(type=" + this.type + ", cmd=" + this.cmd + ")";
    }

    public int hashCode() {
        return this.cmd.hashCode() + (this.type.hashCode() * 31);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof CalibrationCommandBean)) {
            return false;
        }
        CalibrationCommandBean calibrationCommandBean = (CalibrationCommandBean) obj;
        return this.type == calibrationCommandBean.type && this.cmd == calibrationCommandBean.cmd;
    }
}
