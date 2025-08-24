package com.autel.drone.sdk.vmodelx.manager.keyvalue.value.camera.bean;

import autel.protocol.VersionMessage;
import com.autel.base.proguard.r0;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv = {1, 5, 1}, k = 1, xi = 48, d1 = {"�� \n\u0002\u0018\u0002\n\u0002\u0010��\n��\n\u0002\u0010\b\n��\n\u0002\u0010\u000e\n\u0002\b-\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018��2\u00020\u0001By\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0003\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u0005¢\u0006\u0002\u0010\u000eJ\t\u0010'\u001a\u00020\u0003HÆ\u0003J\u000b\u0010(\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010)\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010*\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\t\u0010+\u001a\u00020\u0003HÆ\u0003J\u000b\u0010,\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010-\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010.\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010/\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u00100\u001a\u0004\u0018\u00010\u0005HÆ\u0003J}\u00101\u001a\u00020��2\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0013\u00102\u001a\u0002032\b\u00104\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u00105\u001a\u00020\u0003HÖ\u0001J\t\u00106\u001a\u00020\u0005HÖ\u0001R\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\b\u0013\u0010\u0010\"\u0004\b\u0014\u0010\u0012R\u001c\u0010\t\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\b\u0015\u0010\u0010\"\u0004\b\u0016\u0010\u0012R\u001c\u0010\u000b\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\b\u0017\u0010\u0010\"\u0004\b\u0018\u0010\u0012R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001cR\u001c\u0010\f\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\b\u001d\u0010\u0010\"\u0004\b\u001e\u0010\u0012R\u001c\u0010\r\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\b\u001f\u0010\u0010\"\u0004\b \u0010\u0012R\u001c\u0010\b\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\b!\u0010\u0010\"\u0004\b\"\u0010\u0012R\u001a\u0010\u0007\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\b#\u0010\u001a\"\u0004\b$\u0010\u001cR\u001c\u0010\n\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\b%\u0010\u0010\"\u0004\b&\u0010\u0012¨\u00067"}, d2 = {"Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/camera/bean/DeviceInfoBean;", "", "identifyCode", "", "deviceType", "", "deviceModel", "protocolVersion", "manufacturer", "firmwareVersion", "serialNumber", "hardwareId", "lensModel", "lensSoftVersion", "(ILjava/lang/String;Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getDeviceModel", "()Ljava/lang/String;", "setDeviceModel", "(Ljava/lang/String;)V", "getDeviceType", "setDeviceType", "getFirmwareVersion", "setFirmwareVersion", "getHardwareId", "setHardwareId", "getIdentifyCode", "()I", "setIdentifyCode", "(I)V", "getLensModel", "setLensModel", "getLensSoftVersion", "setLensSoftVersion", "getManufacturer", "setManufacturer", "getProtocolVersion", "setProtocolVersion", "getSerialNumber", "setSerialNumber", "component1", "component10", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "equals", "", "other", "hashCode", "toString", "expose_release"})
/* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/vmodelx/manager/keyvalue/value/camera/bean/DeviceInfoBean.class */
public final class DeviceInfoBean {
    private int identifyCode;

    @Nullable
    private String deviceType;

    @Nullable
    private String deviceModel;
    private int protocolVersion;

    @Nullable
    private String manufacturer;

    @Nullable
    private String firmwareVersion;

    @Nullable
    private String serialNumber;

    @Nullable
    private String hardwareId;

    @Nullable
    private String lensModel;

    @Nullable
    private String lensSoftVersion;

    public DeviceInfoBean(int i, @Nullable String str, @Nullable String str2, int i2, @Nullable String str3, @Nullable String str4, @Nullable String str5, @Nullable String str6, @Nullable String str7, @Nullable String str8) {
        this.identifyCode = i;
        this.deviceType = str;
        this.deviceModel = str2;
        this.protocolVersion = i2;
        this.manufacturer = str3;
        this.firmwareVersion = str4;
        this.serialNumber = str5;
        this.hardwareId = str6;
        this.lensModel = str7;
        this.lensSoftVersion = str8;
    }

    public /* synthetic */ DeviceInfoBean(int i, String str, String str2, int i2, String str3, String str4, String str5, String str6, String str7, String str8, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this((i3 & 1) != 0 ? 0 : i, (i3 & 2) != 0 ? null : str, (i3 & 4) != 0 ? null : str2, (i3 & 8) != 0 ? 0 : i2, (i3 & 16) != 0 ? null : str3, (i3 & 32) != 0 ? null : str4, (i3 & 64) != 0 ? null : str5, (i3 & 128) != 0 ? null : str6, (i3 & 256) != 0 ? null : str7, (i3 & 512) != 0 ? null : str8);
    }

    public static /* synthetic */ DeviceInfoBean copy$default(DeviceInfoBean deviceInfoBean, int i, String str, String str2, int i2, String str3, String str4, String str5, String str6, String str7, String str8, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            i = deviceInfoBean.identifyCode;
        }
        if ((i3 & 2) != 0) {
            str = deviceInfoBean.deviceType;
        }
        if ((i3 & 4) != 0) {
            str2 = deviceInfoBean.deviceModel;
        }
        if ((i3 & 8) != 0) {
            i2 = deviceInfoBean.protocolVersion;
        }
        if ((i3 & 16) != 0) {
            str3 = deviceInfoBean.manufacturer;
        }
        if ((i3 & 32) != 0) {
            str4 = deviceInfoBean.firmwareVersion;
        }
        if ((i3 & 64) != 0) {
            str5 = deviceInfoBean.serialNumber;
        }
        if ((i3 & 128) != 0) {
            str6 = deviceInfoBean.hardwareId;
        }
        if ((i3 & 256) != 0) {
            str7 = deviceInfoBean.lensModel;
        }
        if ((i3 & 512) != 0) {
            str8 = deviceInfoBean.lensSoftVersion;
        }
        return deviceInfoBean.copy(i, str, str2, i2, str3, str4, str5, str6, str7, str8);
    }

    public DeviceInfoBean() {
        this(0, null, null, 0, null, null, null, null, null, null, VersionMessage.DRONE_COMPONENT_TYPE.COMPONENT_TYPE_MICRO_FTP_VALUE, null);
    }

    public final int getIdentifyCode() {
        return this.identifyCode;
    }

    public final void setIdentifyCode(int i) {
        this.identifyCode = i;
    }

    @Nullable
    public final String getDeviceType() {
        return this.deviceType;
    }

    public final void setDeviceType(@Nullable String str) {
        this.deviceType = str;
    }

    @Nullable
    public final String getDeviceModel() {
        return this.deviceModel;
    }

    public final void setDeviceModel(@Nullable String str) {
        this.deviceModel = str;
    }

    public final int getProtocolVersion() {
        return this.protocolVersion;
    }

    public final void setProtocolVersion(int i) {
        this.protocolVersion = i;
    }

    @Nullable
    public final String getManufacturer() {
        return this.manufacturer;
    }

    public final void setManufacturer(@Nullable String str) {
        this.manufacturer = str;
    }

    @Nullable
    public final String getFirmwareVersion() {
        return this.firmwareVersion;
    }

    public final void setFirmwareVersion(@Nullable String str) {
        this.firmwareVersion = str;
    }

    @Nullable
    public final String getSerialNumber() {
        return this.serialNumber;
    }

    public final void setSerialNumber(@Nullable String str) {
        this.serialNumber = str;
    }

    @Nullable
    public final String getHardwareId() {
        return this.hardwareId;
    }

    public final void setHardwareId(@Nullable String str) {
        this.hardwareId = str;
    }

    @Nullable
    public final String getLensModel() {
        return this.lensModel;
    }

    public final void setLensModel(@Nullable String str) {
        this.lensModel = str;
    }

    @Nullable
    public final String getLensSoftVersion() {
        return this.lensSoftVersion;
    }

    public final void setLensSoftVersion(@Nullable String str) {
        this.lensSoftVersion = str;
    }

    public final int component1() {
        return this.identifyCode;
    }

    @Nullable
    public final String component2() {
        return this.deviceType;
    }

    @Nullable
    public final String component3() {
        return this.deviceModel;
    }

    public final int component4() {
        return this.protocolVersion;
    }

    @Nullable
    public final String component5() {
        return this.manufacturer;
    }

    @Nullable
    public final String component6() {
        return this.firmwareVersion;
    }

    @Nullable
    public final String component7() {
        return this.serialNumber;
    }

    @Nullable
    public final String component8() {
        return this.hardwareId;
    }

    @Nullable
    public final String component9() {
        return this.lensModel;
    }

    @Nullable
    public final String component10() {
        return this.lensSoftVersion;
    }

    @NotNull
    public final DeviceInfoBean copy(int i, @Nullable String str, @Nullable String str2, int i2, @Nullable String str3, @Nullable String str4, @Nullable String str5, @Nullable String str6, @Nullable String str7, @Nullable String str8) {
        return new DeviceInfoBean(i, str, str2, i2, str3, str4, str5, str6, str7, str8);
    }

    @NotNull
    public String toString() {
        return "DeviceInfoBean(identifyCode=" + this.identifyCode + ", deviceType=" + this.deviceType + ", deviceModel=" + this.deviceModel + ", protocolVersion=" + this.protocolVersion + ", manufacturer=" + this.manufacturer + ", firmwareVersion=" + this.firmwareVersion + ", serialNumber=" + this.serialNumber + ", hardwareId=" + this.hardwareId + ", lensModel=" + this.lensModel + ", lensSoftVersion=" + this.lensSoftVersion + ")";
    }

    public int hashCode() {
        int iHashCode = Integer.hashCode(this.identifyCode) * 31;
        String str = this.deviceType;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.deviceModel;
        int iA = r0.a(this.protocolVersion, (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31, 31);
        String str3 = this.manufacturer;
        int iHashCode3 = (iA + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.firmwareVersion;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.serialNumber;
        int iHashCode5 = (iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.hardwareId;
        int iHashCode6 = (iHashCode5 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.lensModel;
        int iHashCode7 = (iHashCode6 + (str7 == null ? 0 : str7.hashCode())) * 31;
        String str8 = this.lensSoftVersion;
        return iHashCode7 + (str8 == null ? 0 : str8.hashCode());
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof DeviceInfoBean)) {
            return false;
        }
        DeviceInfoBean deviceInfoBean = (DeviceInfoBean) obj;
        return this.identifyCode == deviceInfoBean.identifyCode && Intrinsics.areEqual(this.deviceType, deviceInfoBean.deviceType) && Intrinsics.areEqual(this.deviceModel, deviceInfoBean.deviceModel) && this.protocolVersion == deviceInfoBean.protocolVersion && Intrinsics.areEqual(this.manufacturer, deviceInfoBean.manufacturer) && Intrinsics.areEqual(this.firmwareVersion, deviceInfoBean.firmwareVersion) && Intrinsics.areEqual(this.serialNumber, deviceInfoBean.serialNumber) && Intrinsics.areEqual(this.hardwareId, deviceInfoBean.hardwareId) && Intrinsics.areEqual(this.lensModel, deviceInfoBean.lensModel) && Intrinsics.areEqual(this.lensSoftVersion, deviceInfoBean.lensSoftVersion);
    }
}
