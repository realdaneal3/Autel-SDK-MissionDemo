package com.autel.drone.sdk.vmodelx.manager.keyvalue.value.systemmanager.bean;

import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.systemmanager.enums.SystemCoreIndexEnum;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.systemmanager.enums.SystemCoreTypeEnum;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.systemmanager.enums.SystemDebugPlatformEnum;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv = {1, 5, 1}, k = 1, xi = 48, d1 = {"��<\n\u0002\u0018\u0002\n\u0002\u0010��\n��\n\u0002\u0018\u0002\n��\n\u0002\u0018\u0002\n��\n\u0002\u0018\u0002\n��\n\u0002\u0010 \n\u0002\u0010\u0007\n\u0002\b\u0017\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n��\n\u0002\u0010\u000e\n��\b\u0086\b\u0018��2\u00020\u0001B3\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007\u0012\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\t¢\u0006\u0002\u0010\u000bJ\t\u0010\u001c\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001d\u001a\u00020\u0005HÆ\u0003J\t\u0010\u001e\u001a\u00020\u0007HÆ\u0003J\u000f\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\n0\tHÆ\u0003J7\u0010 \u001a\u00020��2\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\tHÆ\u0001J\u0013\u0010!\u001a\u00020\"2\b\u0010#\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010$\u001a\u00020%HÖ\u0001J\t\u0010&\u001a\u00020'HÖ\u0001R\u001a\u0010\u0006\u001a\u00020\u0007X\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013R \u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\tX\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u001b¨\u0006("}, d2 = {"Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/systemmanager/bean/SystemStatusDataAtomBean;", "", "platform", "Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/systemmanager/enums/SystemDebugPlatformEnum;", "coreType", "Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/systemmanager/enums/SystemCoreTypeEnum;", "coreIndex", "Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/systemmanager/enums/SystemCoreIndexEnum;", "dataList", "", "", "(Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/systemmanager/enums/SystemDebugPlatformEnum;Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/systemmanager/enums/SystemCoreTypeEnum;Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/systemmanager/enums/SystemCoreIndexEnum;Ljava/util/List;)V", "getCoreIndex", "()Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/systemmanager/enums/SystemCoreIndexEnum;", "setCoreIndex", "(Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/systemmanager/enums/SystemCoreIndexEnum;)V", "getCoreType", "()Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/systemmanager/enums/SystemCoreTypeEnum;", "setCoreType", "(Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/systemmanager/enums/SystemCoreTypeEnum;)V", "getDataList", "()Ljava/util/List;", "setDataList", "(Ljava/util/List;)V", "getPlatform", "()Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/systemmanager/enums/SystemDebugPlatformEnum;", "setPlatform", "(Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/systemmanager/enums/SystemDebugPlatformEnum;)V", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "", "toString", "", "expose_release"})
/* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/vmodelx/manager/keyvalue/value/systemmanager/bean/SystemStatusDataAtomBean.class */
public final class SystemStatusDataAtomBean {

    @NotNull
    private SystemDebugPlatformEnum platform;

    @NotNull
    private SystemCoreTypeEnum coreType;

    @NotNull
    private SystemCoreIndexEnum coreIndex;

    @NotNull
    private List<Float> dataList;

    public SystemStatusDataAtomBean(@NotNull SystemDebugPlatformEnum systemDebugPlatformEnum, @NotNull SystemCoreTypeEnum systemCoreTypeEnum, @NotNull SystemCoreIndexEnum systemCoreIndexEnum, @NotNull List<Float> list) {
        Intrinsics.checkNotNullParameter(systemDebugPlatformEnum, "platform");
        Intrinsics.checkNotNullParameter(systemCoreTypeEnum, "coreType");
        Intrinsics.checkNotNullParameter(systemCoreIndexEnum, "coreIndex");
        Intrinsics.checkNotNullParameter(list, "dataList");
        this.platform = systemDebugPlatformEnum;
        this.coreType = systemCoreTypeEnum;
        this.coreIndex = systemCoreIndexEnum;
        this.dataList = list;
    }

    public /* synthetic */ SystemStatusDataAtomBean(SystemDebugPlatformEnum systemDebugPlatformEnum, SystemCoreTypeEnum systemCoreTypeEnum, SystemCoreIndexEnum systemCoreIndexEnum, List list, int i, DefaultConstructorMarker defaultConstructorMarker) {
        systemDebugPlatformEnum = (i & 1) != 0 ? SystemDebugPlatformEnum.UNKNOWN : systemDebugPlatformEnum;
        systemCoreTypeEnum = (i & 2) != 0 ? SystemCoreTypeEnum.UNKNOWN : systemCoreTypeEnum;
        systemCoreIndexEnum = (i & 4) != 0 ? SystemCoreIndexEnum.CORE_0 : systemCoreIndexEnum;
        if ((i & 8) != 0) {
            list = arrayList;
            ArrayList arrayList = new ArrayList();
        }
        this(systemDebugPlatformEnum, systemCoreTypeEnum, systemCoreIndexEnum, list);
    }

    public static /* synthetic */ SystemStatusDataAtomBean copy$default(SystemStatusDataAtomBean systemStatusDataAtomBean, SystemDebugPlatformEnum systemDebugPlatformEnum, SystemCoreTypeEnum systemCoreTypeEnum, SystemCoreIndexEnum systemCoreIndexEnum, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            systemDebugPlatformEnum = systemStatusDataAtomBean.platform;
        }
        if ((i & 2) != 0) {
            systemCoreTypeEnum = systemStatusDataAtomBean.coreType;
        }
        if ((i & 4) != 0) {
            systemCoreIndexEnum = systemStatusDataAtomBean.coreIndex;
        }
        if ((i & 8) != 0) {
            list = systemStatusDataAtomBean.dataList;
        }
        return systemStatusDataAtomBean.copy(systemDebugPlatformEnum, systemCoreTypeEnum, systemCoreIndexEnum, list);
    }

    public SystemStatusDataAtomBean() {
        this(null, null, null, null, 15, null);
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
    public final SystemCoreTypeEnum getCoreType() {
        return this.coreType;
    }

    public final void setCoreType(@NotNull SystemCoreTypeEnum systemCoreTypeEnum) {
        Intrinsics.checkNotNullParameter(systemCoreTypeEnum, "<set-?>");
        this.coreType = systemCoreTypeEnum;
    }

    @NotNull
    public final SystemCoreIndexEnum getCoreIndex() {
        return this.coreIndex;
    }

    public final void setCoreIndex(@NotNull SystemCoreIndexEnum systemCoreIndexEnum) {
        Intrinsics.checkNotNullParameter(systemCoreIndexEnum, "<set-?>");
        this.coreIndex = systemCoreIndexEnum;
    }

    @NotNull
    public final List<Float> getDataList() {
        return this.dataList;
    }

    public final void setDataList(@NotNull List<Float> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.dataList = list;
    }

    @NotNull
    public final SystemDebugPlatformEnum component1() {
        return this.platform;
    }

    @NotNull
    public final SystemCoreTypeEnum component2() {
        return this.coreType;
    }

    @NotNull
    public final SystemCoreIndexEnum component3() {
        return this.coreIndex;
    }

    @NotNull
    public final List<Float> component4() {
        return this.dataList;
    }

    @NotNull
    public final SystemStatusDataAtomBean copy(@NotNull SystemDebugPlatformEnum systemDebugPlatformEnum, @NotNull SystemCoreTypeEnum systemCoreTypeEnum, @NotNull SystemCoreIndexEnum systemCoreIndexEnum, @NotNull List<Float> list) {
        Intrinsics.checkNotNullParameter(systemDebugPlatformEnum, "platform");
        Intrinsics.checkNotNullParameter(systemCoreTypeEnum, "coreType");
        Intrinsics.checkNotNullParameter(systemCoreIndexEnum, "coreIndex");
        Intrinsics.checkNotNullParameter(list, "dataList");
        return new SystemStatusDataAtomBean(systemDebugPlatformEnum, systemCoreTypeEnum, systemCoreIndexEnum, list);
    }

    @NotNull
    public String toString() {
        return "SystemStatusDataAtomBean(platform=" + this.platform + ", coreType=" + this.coreType + ", coreIndex=" + this.coreIndex + ", dataList=" + this.dataList + ")";
    }

    public int hashCode() {
        return this.dataList.hashCode() + ((this.coreIndex.hashCode() + ((this.coreType.hashCode() + (this.platform.hashCode() * 31)) * 31)) * 31);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SystemStatusDataAtomBean)) {
            return false;
        }
        SystemStatusDataAtomBean systemStatusDataAtomBean = (SystemStatusDataAtomBean) obj;
        return this.platform == systemStatusDataAtomBean.platform && this.coreType == systemStatusDataAtomBean.coreType && this.coreIndex == systemStatusDataAtomBean.coreIndex && Intrinsics.areEqual(this.dataList, systemStatusDataAtomBean.dataList);
    }
}
