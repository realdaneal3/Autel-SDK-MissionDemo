package com.autel.drone.sdk.vmodelx.manager.keyvalue.value.systemmanager.bean;

import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.systemmanager.enums.SystemDebugCmdEnum;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.systemmanager.enums.SystemDebugPlatformEnum;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv = {1, 5, 1}, k = 1, xi = 48, d1 = {"��.\n\u0002\u0018\u0002\n\u0002\u0010��\n��\n\u0002\u0018\u0002\n��\n\u0002\u0010\u000e\n��\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u001a\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018��2\u00020\u0001B;\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\t\u001a\u00020\n¢\u0006\u0002\u0010\u000bJ\t\u0010\u001e\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u001f\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\t\u0010 \u001a\u00020\u0007HÆ\u0003J\u000b\u0010!\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\t\u0010\"\u001a\u00020\nHÆ\u0003J?\u0010#\u001a\u00020��2\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\t\u001a\u00020\nHÆ\u0001J\u0013\u0010$\u001a\u00020%2\b\u0010&\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010'\u001a\u00020\nHÖ\u0001J\t\u0010(\u001a\u00020\u0005HÖ\u0001R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR\u001c\u0010\b\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\b\u0014\u0010\u0011\"\u0004\b\u0015\u0010\u0013R\u001a\u0010\u0006\u001a\u00020\u0007X\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\u0019R\u001a\u0010\t\u001a\u00020\nX\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\b\u001a\u0010\u001b\"\u0004\b\u001c\u0010\u001d¨\u0006)"}, d2 = {"Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/systemmanager/bean/SystemDebugBean;", "", "command", "Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/systemmanager/enums/SystemDebugCmdEnum;", "parameter", "", "platform", "Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/systemmanager/enums/SystemDebugPlatformEnum;", "fullPath", "response", "", "(Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/systemmanager/enums/SystemDebugCmdEnum;Ljava/lang/String;Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/systemmanager/enums/SystemDebugPlatformEnum;Ljava/lang/String;I)V", "getCommand", "()Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/systemmanager/enums/SystemDebugCmdEnum;", "setCommand", "(Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/systemmanager/enums/SystemDebugCmdEnum;)V", "getFullPath", "()Ljava/lang/String;", "setFullPath", "(Ljava/lang/String;)V", "getParameter", "setParameter", "getPlatform", "()Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/systemmanager/enums/SystemDebugPlatformEnum;", "setPlatform", "(Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/systemmanager/enums/SystemDebugPlatformEnum;)V", "getResponse", "()I", "setResponse", "(I)V", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "hashCode", "toString", "expose_release"})
/* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/vmodelx/manager/keyvalue/value/systemmanager/bean/SystemDebugBean.class */
public final class SystemDebugBean {

    @NotNull
    private SystemDebugCmdEnum command;

    @Nullable
    private String parameter;

    @NotNull
    private SystemDebugPlatformEnum platform;

    @Nullable
    private String fullPath;
    private int response;

    public SystemDebugBean(@NotNull SystemDebugCmdEnum systemDebugCmdEnum, @Nullable String str, @NotNull SystemDebugPlatformEnum systemDebugPlatformEnum, @Nullable String str2, int i) {
        Intrinsics.checkNotNullParameter(systemDebugCmdEnum, "command");
        Intrinsics.checkNotNullParameter(systemDebugPlatformEnum, "platform");
        this.command = systemDebugCmdEnum;
        this.parameter = str;
        this.platform = systemDebugPlatformEnum;
        this.fullPath = str2;
        this.response = i;
    }

    public /* synthetic */ SystemDebugBean(SystemDebugCmdEnum systemDebugCmdEnum, String str, SystemDebugPlatformEnum systemDebugPlatformEnum, String str2, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? SystemDebugCmdEnum.UNKNOWN : systemDebugCmdEnum, (i2 & 2) != 0 ? null : str, (i2 & 4) != 0 ? SystemDebugPlatformEnum.UNKNOWN : systemDebugPlatformEnum, (i2 & 8) != 0 ? null : str2, (i2 & 16) != 0 ? 0 : i);
    }

    public static /* synthetic */ SystemDebugBean copy$default(SystemDebugBean systemDebugBean, SystemDebugCmdEnum systemDebugCmdEnum, String str, SystemDebugPlatformEnum systemDebugPlatformEnum, String str2, int i, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            systemDebugCmdEnum = systemDebugBean.command;
        }
        if ((i2 & 2) != 0) {
            str = systemDebugBean.parameter;
        }
        if ((i2 & 4) != 0) {
            systemDebugPlatformEnum = systemDebugBean.platform;
        }
        if ((i2 & 8) != 0) {
            str2 = systemDebugBean.fullPath;
        }
        if ((i2 & 16) != 0) {
            i = systemDebugBean.response;
        }
        return systemDebugBean.copy(systemDebugCmdEnum, str, systemDebugPlatformEnum, str2, i);
    }

    public SystemDebugBean() {
        this(null, null, null, null, 0, 31, null);
    }

    @NotNull
    public final SystemDebugCmdEnum getCommand() {
        return this.command;
    }

    public final void setCommand(@NotNull SystemDebugCmdEnum systemDebugCmdEnum) {
        Intrinsics.checkNotNullParameter(systemDebugCmdEnum, "<set-?>");
        this.command = systemDebugCmdEnum;
    }

    @Nullable
    public final String getParameter() {
        return this.parameter;
    }

    public final void setParameter(@Nullable String str) {
        this.parameter = str;
    }

    @NotNull
    public final SystemDebugPlatformEnum getPlatform() {
        return this.platform;
    }

    public final void setPlatform(@NotNull SystemDebugPlatformEnum systemDebugPlatformEnum) {
        Intrinsics.checkNotNullParameter(systemDebugPlatformEnum, "<set-?>");
        this.platform = systemDebugPlatformEnum;
    }

    @Nullable
    public final String getFullPath() {
        return this.fullPath;
    }

    public final void setFullPath(@Nullable String str) {
        this.fullPath = str;
    }

    public final int getResponse() {
        return this.response;
    }

    public final void setResponse(int i) {
        this.response = i;
    }

    @NotNull
    public final SystemDebugCmdEnum component1() {
        return this.command;
    }

    @Nullable
    public final String component2() {
        return this.parameter;
    }

    @NotNull
    public final SystemDebugPlatformEnum component3() {
        return this.platform;
    }

    @Nullable
    public final String component4() {
        return this.fullPath;
    }

    public final int component5() {
        return this.response;
    }

    @NotNull
    public final SystemDebugBean copy(@NotNull SystemDebugCmdEnum systemDebugCmdEnum, @Nullable String str, @NotNull SystemDebugPlatformEnum systemDebugPlatformEnum, @Nullable String str2, int i) {
        Intrinsics.checkNotNullParameter(systemDebugCmdEnum, "command");
        Intrinsics.checkNotNullParameter(systemDebugPlatformEnum, "platform");
        return new SystemDebugBean(systemDebugCmdEnum, str, systemDebugPlatformEnum, str2, i);
    }

    @NotNull
    public String toString() {
        return "SystemDebugBean(command=" + this.command + ", parameter=" + this.parameter + ", platform=" + this.platform + ", fullPath=" + this.fullPath + ", response=" + this.response + ")";
    }

    public int hashCode() {
        int iHashCode = this.command.hashCode() * 31;
        String str = this.parameter;
        int iHashCode2 = (this.platform.hashCode() + ((iHashCode + (str == null ? 0 : str.hashCode())) * 31)) * 31;
        String str2 = this.fullPath;
        return Integer.hashCode(this.response) + ((iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SystemDebugBean)) {
            return false;
        }
        SystemDebugBean systemDebugBean = (SystemDebugBean) obj;
        return this.command == systemDebugBean.command && Intrinsics.areEqual(this.parameter, systemDebugBean.parameter) && this.platform == systemDebugBean.platform && Intrinsics.areEqual(this.fullPath, systemDebugBean.fullPath) && this.response == systemDebugBean.response;
    }
}
