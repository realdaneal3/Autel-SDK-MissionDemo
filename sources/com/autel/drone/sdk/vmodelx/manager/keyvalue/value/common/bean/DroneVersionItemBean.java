package com.autel.drone.sdk.vmodelx.manager.keyvalue.value.common.bean;

import com.autel.base.proguard.r0;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.common.enums.DroneComponentEnum;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.common.enums.DroneComponentIdEnum;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv = {1, 5, 1}, k = 1, xi = 48, d1 = {"��0\n\u0002\u0018\u0002\n\u0002\u0010��\n��\n\u0002\u0018\u0002\n��\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b'\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018��2\u00020\u0001Bk\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\t\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\f\u001a\u00020\r\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u0005¢\u0006\u0002\u0010\u000fJ\t\u0010*\u001a\u00020\u0003HÆ\u0003J\u000b\u0010+\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010,\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010-\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\t\u0010.\u001a\u00020\tHÆ\u0003J\u000b\u0010/\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u00100\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\t\u00101\u001a\u00020\rHÆ\u0003J\u000b\u00102\u001a\u0004\u0018\u00010\u0005HÆ\u0003Jo\u00103\u001a\u00020��2\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\b\u001a\u00020\t2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\f\u001a\u00020\r2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0013\u00104\u001a\u0002052\b\u00106\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u00107\u001a\u00020\tHÖ\u0001J\t\u00108\u001a\u00020\u0005HÖ\u0001R\u001c\u0010\u000e\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017R\u001a\u0010\b\u001a\u00020\tX\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u001bR\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\b\u001c\u0010\u0011\"\u0004\b\u001d\u0010\u0013R\u001a\u0010\f\u001a\u00020\rX\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\b\u001e\u0010\u001f\"\u0004\b \u0010!R\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\b\"\u0010\u0011\"\u0004\b#\u0010\u0013R\u001c\u0010\u000b\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\b$\u0010\u0011\"\u0004\b%\u0010\u0013R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\b&\u0010\u0011\"\u0004\b'\u0010\u0013R\u001c\u0010\n\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\b(\u0010\u0011\"\u0004\b)\u0010\u0013¨\u00069"}, d2 = {"Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/common/bean/DroneVersionItemBean;", "", "componentID", "Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/common/enums/DroneComponentIdEnum;", "componentSN", "", "hardwareVersion", "softwareVersion", "componentModel", "", "strComponentModel", "label", "componentType", "Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/common/enums/DroneComponentEnum;", "bootloaderVersion", "(Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/common/enums/DroneComponentIdEnum;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/common/enums/DroneComponentEnum;Ljava/lang/String;)V", "getBootloaderVersion", "()Ljava/lang/String;", "setBootloaderVersion", "(Ljava/lang/String;)V", "getComponentID", "()Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/common/enums/DroneComponentIdEnum;", "setComponentID", "(Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/common/enums/DroneComponentIdEnum;)V", "getComponentModel", "()I", "setComponentModel", "(I)V", "getComponentSN", "setComponentSN", "getComponentType", "()Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/common/enums/DroneComponentEnum;", "setComponentType", "(Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/common/enums/DroneComponentEnum;)V", "getHardwareVersion", "setHardwareVersion", "getLabel", "setLabel", "getSoftwareVersion", "setSoftwareVersion", "getStrComponentModel", "setStrComponentModel", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "equals", "", "other", "hashCode", "toString", "expose_release"})
/* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/vmodelx/manager/keyvalue/value/common/bean/DroneVersionItemBean.class */
public final class DroneVersionItemBean {

    @NotNull
    private DroneComponentIdEnum componentID;

    @Nullable
    private String componentSN;

    @Nullable
    private String hardwareVersion;

    @Nullable
    private String softwareVersion;
    private int componentModel;

    @Nullable
    private String strComponentModel;

    @Nullable
    private String label;

    @NotNull
    private DroneComponentEnum componentType;

    @Nullable
    private String bootloaderVersion;

    public DroneVersionItemBean(@NotNull DroneComponentIdEnum droneComponentIdEnum, @Nullable String str, @Nullable String str2, @Nullable String str3, int i, @Nullable String str4, @Nullable String str5, @NotNull DroneComponentEnum droneComponentEnum, @Nullable String str6) {
        Intrinsics.checkNotNullParameter(droneComponentIdEnum, "componentID");
        Intrinsics.checkNotNullParameter(droneComponentEnum, "componentType");
        this.componentID = droneComponentIdEnum;
        this.componentSN = str;
        this.hardwareVersion = str2;
        this.softwareVersion = str3;
        this.componentModel = i;
        this.strComponentModel = str4;
        this.label = str5;
        this.componentType = droneComponentEnum;
        this.bootloaderVersion = str6;
    }

    public /* synthetic */ DroneVersionItemBean(DroneComponentIdEnum droneComponentIdEnum, String str, String str2, String str3, int i, String str4, String str5, DroneComponentEnum droneComponentEnum, String str6, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? DroneComponentIdEnum.NONE : droneComponentIdEnum, (i2 & 2) != 0 ? null : str, (i2 & 4) != 0 ? null : str2, (i2 & 8) != 0 ? null : str3, (i2 & 16) != 0 ? 0 : i, (i2 & 32) != 0 ? null : str4, (i2 & 64) != 0 ? null : str5, (i2 & 128) != 0 ? DroneComponentEnum.UNKNOWN : droneComponentEnum, (i2 & 256) != 0 ? null : str6);
    }

    public static /* synthetic */ DroneVersionItemBean copy$default(DroneVersionItemBean droneVersionItemBean, DroneComponentIdEnum droneComponentIdEnum, String str, String str2, String str3, int i, String str4, String str5, DroneComponentEnum droneComponentEnum, String str6, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            droneComponentIdEnum = droneVersionItemBean.componentID;
        }
        if ((i2 & 2) != 0) {
            str = droneVersionItemBean.componentSN;
        }
        if ((i2 & 4) != 0) {
            str2 = droneVersionItemBean.hardwareVersion;
        }
        if ((i2 & 8) != 0) {
            str3 = droneVersionItemBean.softwareVersion;
        }
        if ((i2 & 16) != 0) {
            i = droneVersionItemBean.componentModel;
        }
        if ((i2 & 32) != 0) {
            str4 = droneVersionItemBean.strComponentModel;
        }
        if ((i2 & 64) != 0) {
            str5 = droneVersionItemBean.label;
        }
        if ((i2 & 128) != 0) {
            droneComponentEnum = droneVersionItemBean.componentType;
        }
        if ((i2 & 256) != 0) {
            str6 = droneVersionItemBean.bootloaderVersion;
        }
        return droneVersionItemBean.copy(droneComponentIdEnum, str, str2, str3, i, str4, str5, droneComponentEnum, str6);
    }

    public DroneVersionItemBean() {
        this(null, null, null, null, 0, null, null, null, null, 511, null);
    }

    @NotNull
    public final DroneComponentIdEnum getComponentID() {
        return this.componentID;
    }

    public final void setComponentID(@NotNull DroneComponentIdEnum droneComponentIdEnum) {
        Intrinsics.checkNotNullParameter(droneComponentIdEnum, "<set-?>");
        this.componentID = droneComponentIdEnum;
    }

    @Nullable
    public final String getComponentSN() {
        return this.componentSN;
    }

    public final void setComponentSN(@Nullable String str) {
        this.componentSN = str;
    }

    @Nullable
    public final String getHardwareVersion() {
        return this.hardwareVersion;
    }

    public final void setHardwareVersion(@Nullable String str) {
        this.hardwareVersion = str;
    }

    @Nullable
    public final String getSoftwareVersion() {
        return this.softwareVersion;
    }

    public final void setSoftwareVersion(@Nullable String str) {
        this.softwareVersion = str;
    }

    public final int getComponentModel() {
        return this.componentModel;
    }

    public final void setComponentModel(int i) {
        this.componentModel = i;
    }

    @Nullable
    public final String getStrComponentModel() {
        return this.strComponentModel;
    }

    public final void setStrComponentModel(@Nullable String str) {
        this.strComponentModel = str;
    }

    @Nullable
    public final String getLabel() {
        return this.label;
    }

    public final void setLabel(@Nullable String str) {
        this.label = str;
    }

    @NotNull
    public final DroneComponentEnum getComponentType() {
        return this.componentType;
    }

    public final void setComponentType(@NotNull DroneComponentEnum droneComponentEnum) {
        Intrinsics.checkNotNullParameter(droneComponentEnum, "<set-?>");
        this.componentType = droneComponentEnum;
    }

    @Nullable
    public final String getBootloaderVersion() {
        return this.bootloaderVersion;
    }

    public final void setBootloaderVersion(@Nullable String str) {
        this.bootloaderVersion = str;
    }

    @NotNull
    public final DroneComponentIdEnum component1() {
        return this.componentID;
    }

    @Nullable
    public final String component2() {
        return this.componentSN;
    }

    @Nullable
    public final String component3() {
        return this.hardwareVersion;
    }

    @Nullable
    public final String component4() {
        return this.softwareVersion;
    }

    public final int component5() {
        return this.componentModel;
    }

    @Nullable
    public final String component6() {
        return this.strComponentModel;
    }

    @Nullable
    public final String component7() {
        return this.label;
    }

    @NotNull
    public final DroneComponentEnum component8() {
        return this.componentType;
    }

    @Nullable
    public final String component9() {
        return this.bootloaderVersion;
    }

    @NotNull
    public final DroneVersionItemBean copy(@NotNull DroneComponentIdEnum droneComponentIdEnum, @Nullable String str, @Nullable String str2, @Nullable String str3, int i, @Nullable String str4, @Nullable String str5, @NotNull DroneComponentEnum droneComponentEnum, @Nullable String str6) {
        Intrinsics.checkNotNullParameter(droneComponentIdEnum, "componentID");
        Intrinsics.checkNotNullParameter(droneComponentEnum, "componentType");
        return new DroneVersionItemBean(droneComponentIdEnum, str, str2, str3, i, str4, str5, droneComponentEnum, str6);
    }

    @NotNull
    public String toString() {
        return "DroneVersionItemBean(componentID=" + this.componentID + ", componentSN=" + this.componentSN + ", hardwareVersion=" + this.hardwareVersion + ", softwareVersion=" + this.softwareVersion + ", componentModel=" + this.componentModel + ", strComponentModel=" + this.strComponentModel + ", label=" + this.label + ", componentType=" + this.componentType + ", bootloaderVersion=" + this.bootloaderVersion + ")";
    }

    public int hashCode() {
        int iHashCode = this.componentID.hashCode() * 31;
        String str = this.componentSN;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.hardwareVersion;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.softwareVersion;
        int iA = r0.a(this.componentModel, (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31, 31);
        String str4 = this.strComponentModel;
        int iHashCode4 = (iA + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.label;
        int iHashCode5 = (this.componentType.hashCode() + ((iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31)) * 31;
        String str6 = this.bootloaderVersion;
        return iHashCode5 + (str6 == null ? 0 : str6.hashCode());
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof DroneVersionItemBean)) {
            return false;
        }
        DroneVersionItemBean droneVersionItemBean = (DroneVersionItemBean) obj;
        return this.componentID == droneVersionItemBean.componentID && Intrinsics.areEqual(this.componentSN, droneVersionItemBean.componentSN) && Intrinsics.areEqual(this.hardwareVersion, droneVersionItemBean.hardwareVersion) && Intrinsics.areEqual(this.softwareVersion, droneVersionItemBean.softwareVersion) && this.componentModel == droneVersionItemBean.componentModel && Intrinsics.areEqual(this.strComponentModel, droneVersionItemBean.strComponentModel) && Intrinsics.areEqual(this.label, droneVersionItemBean.label) && this.componentType == droneVersionItemBean.componentType && Intrinsics.areEqual(this.bootloaderVersion, droneVersionItemBean.bootloaderVersion);
    }
}
