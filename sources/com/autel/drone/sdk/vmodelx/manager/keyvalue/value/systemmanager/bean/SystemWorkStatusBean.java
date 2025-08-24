package com.autel.drone.sdk.vmodelx.manager.keyvalue.value.systemmanager.bean;

import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.systemmanager.enums.SystemDebugPlatformEnum;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.systemmanager.enums.SystemWorkStatusEnum;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv = {1, 5, 1}, k = 1, xi = 48, d1 = {"��,\n\u0002\u0018\u0002\n\u0002\u0010��\n��\n\u0002\u0018\u0002\n��\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n��\n\u0002\u0010\u000e\n��\b\u0086\b\u0018��2\u00020\u0001B\u0019\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u0011\u001a\u00020��2\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001J\t\u0010\u0017\u001a\u00020\u0018HÖ\u0001R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000e¨\u0006\u0019"}, d2 = {"Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/systemmanager/bean/SystemWorkStatusBean;", "", "platform", "Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/systemmanager/enums/SystemDebugPlatformEnum;", "systemWorkMode", "Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/systemmanager/enums/SystemWorkStatusEnum;", "(Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/systemmanager/enums/SystemDebugPlatformEnum;Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/systemmanager/enums/SystemWorkStatusEnum;)V", "getPlatform", "()Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/systemmanager/enums/SystemDebugPlatformEnum;", "setPlatform", "(Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/systemmanager/enums/SystemDebugPlatformEnum;)V", "getSystemWorkMode", "()Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/systemmanager/enums/SystemWorkStatusEnum;", "setSystemWorkMode", "(Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/systemmanager/enums/SystemWorkStatusEnum;)V", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "", "expose_release"})
/* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/vmodelx/manager/keyvalue/value/systemmanager/bean/SystemWorkStatusBean.class */
public final class SystemWorkStatusBean {

    @NotNull
    private SystemDebugPlatformEnum platform;

    @NotNull
    private SystemWorkStatusEnum systemWorkMode;

    public SystemWorkStatusBean(@NotNull SystemDebugPlatformEnum systemDebugPlatformEnum, @NotNull SystemWorkStatusEnum systemWorkStatusEnum) {
        Intrinsics.checkNotNullParameter(systemDebugPlatformEnum, "platform");
        Intrinsics.checkNotNullParameter(systemWorkStatusEnum, "systemWorkMode");
        this.platform = systemDebugPlatformEnum;
        this.systemWorkMode = systemWorkStatusEnum;
    }

    public /* synthetic */ SystemWorkStatusBean(SystemDebugPlatformEnum systemDebugPlatformEnum, SystemWorkStatusEnum systemWorkStatusEnum, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? SystemDebugPlatformEnum.UNKNOWN : systemDebugPlatformEnum, (i & 2) != 0 ? SystemWorkStatusEnum.UNKNOWN : systemWorkStatusEnum);
    }

    public static /* synthetic */ SystemWorkStatusBean copy$default(SystemWorkStatusBean systemWorkStatusBean, SystemDebugPlatformEnum systemDebugPlatformEnum, SystemWorkStatusEnum systemWorkStatusEnum, int i, Object obj) {
        if ((i & 1) != 0) {
            systemDebugPlatformEnum = systemWorkStatusBean.platform;
        }
        if ((i & 2) != 0) {
            systemWorkStatusEnum = systemWorkStatusBean.systemWorkMode;
        }
        return systemWorkStatusBean.copy(systemDebugPlatformEnum, systemWorkStatusEnum);
    }

    public SystemWorkStatusBean() {
        this(null, null, 3, null);
    }

    @NotNull
    public final SystemDebugPlatformEnum getPlatform() {
        return this.platform;
    }

    public final void setPlatform(@NotNull SystemDebugPlatformEnum systemDebugPlatformEnum) {
        Intrinsics.checkNotNullParameter(systemDebugPlatformEnum, "<set-?>");
        this.platform = systemDebugPlatformEnum;
    }

    @NotNull
    public final SystemWorkStatusEnum getSystemWorkMode() {
        return this.systemWorkMode;
    }

    public final void setSystemWorkMode(@NotNull SystemWorkStatusEnum systemWorkStatusEnum) {
        Intrinsics.checkNotNullParameter(systemWorkStatusEnum, "<set-?>");
        this.systemWorkMode = systemWorkStatusEnum;
    }

    @NotNull
    public final SystemDebugPlatformEnum component1() {
        return this.platform;
    }

    @NotNull
    public final SystemWorkStatusEnum component2() {
        return this.systemWorkMode;
    }

    @NotNull
    public final SystemWorkStatusBean copy(@NotNull SystemDebugPlatformEnum systemDebugPlatformEnum, @NotNull SystemWorkStatusEnum systemWorkStatusEnum) {
        Intrinsics.checkNotNullParameter(systemDebugPlatformEnum, "platform");
        Intrinsics.checkNotNullParameter(systemWorkStatusEnum, "systemWorkMode");
        return new SystemWorkStatusBean(systemDebugPlatformEnum, systemWorkStatusEnum);
    }

    @NotNull
    public String toString() {
        return "SystemWorkStatusBean(platform=" + this.platform + ", systemWorkMode=" + this.systemWorkMode + ")";
    }

    public int hashCode() {
        return this.systemWorkMode.hashCode() + (this.platform.hashCode() * 31);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SystemWorkStatusBean)) {
            return false;
        }
        SystemWorkStatusBean systemWorkStatusBean = (SystemWorkStatusBean) obj;
        return this.platform == systemWorkStatusBean.platform && this.systemWorkMode == systemWorkStatusBean.systemWorkMode;
    }
}
