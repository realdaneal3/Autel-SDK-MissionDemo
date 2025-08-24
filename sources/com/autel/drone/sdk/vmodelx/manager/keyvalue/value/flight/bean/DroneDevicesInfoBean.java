package com.autel.drone.sdk.vmodelx.manager.keyvalue.value.flight.bean;

import autel.protocol.MessageTypeOuterClass;
import com.autel.base.proguard.r0;
import io.netty.channel.internal.ChannelUtils;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv = {1, 5, 1}, k = 1, xi = 48, d1 = {"�� \n\u0002\u0018\u0002\n\u0002\u0010��\n��\n\u0002\u0010\b\n��\n\u0002\u0010\u000e\n\u0002\bQ\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018��2\u00020\u0001Bå\u0001\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0003\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u0005¢\u0006\u0002\u0010\u0017J\t\u0010B\u001a\u00020\u0003HÆ\u0003J\u000b\u0010C\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010D\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010E\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010F\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010G\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010H\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010I\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010J\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010K\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010L\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010M\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010N\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\t\u0010O\u001a\u00020\u0003HÆ\u0003J\u000b\u0010P\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010Q\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010R\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010S\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010T\u001a\u0004\u0018\u00010\u0005HÆ\u0003Jé\u0001\u0010U\u001a\u00020��2\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0013\u0010V\u001a\u00020W2\b\u0010X\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010Y\u001a\u00020\u0003HÖ\u0001J\t\u0010Z\u001a\u00020\u0005HÖ\u0001R\u001c\u0010\n\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u001bR\u001c\u0010\u000b\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\b\u001c\u0010\u0019\"\u0004\b\u001d\u0010\u001bR\u001c\u0010\b\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\b\u001e\u0010\u0019\"\u0004\b\u001f\u0010\u001bR\u001a\u0010\u0007\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\b \u0010!\"\u0004\b\"\u0010#R\u001c\u0010\t\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\b$\u0010\u0019\"\u0004\b%\u0010\u001bR\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\b&\u0010!\"\u0004\b'\u0010#R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\b(\u0010\u0019\"\u0004\b)\u0010\u001bR\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\b*\u0010\u0019\"\u0004\b+\u0010\u001bR\u001c\u0010\u000e\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\b,\u0010\u0019\"\u0004\b-\u0010\u001bR\u001c\u0010\u000f\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\b.\u0010\u0019\"\u0004\b/\u0010\u001bR\u001c\u0010\u0014\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\b0\u0010\u0019\"\u0004\b1\u0010\u001bR\u001c\u0010\u0015\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\b2\u0010\u0019\"\u0004\b3\u0010\u001bR\u001c\u0010\u0016\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\b4\u0010\u0019\"\u0004\b5\u0010\u001bR\u001c\u0010\f\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\b6\u0010\u0019\"\u0004\b7\u0010\u001bR\u001c\u0010\r\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\b8\u0010\u0019\"\u0004\b9\u0010\u001bR\u001c\u0010\u0012\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\b:\u0010\u0019\"\u0004\b;\u0010\u001bR\u001c\u0010\u0013\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\b<\u0010\u0019\"\u0004\b=\u0010\u001bR\u001c\u0010\u0010\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\b>\u0010\u0019\"\u0004\b?\u0010\u001bR\u001c\u0010\u0011\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\b@\u0010\u0019\"\u0004\bA\u0010\u001b¨\u0006["}, d2 = {"Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/flight/bean/DroneDevicesInfoBean;", "", "deviceType", "", "droneSN", "", "droneVersion", "cameraType", "cameraSN", "cameraVersion", "batterySN", "batteryVersion", "gimbalSN", "gimbalVersion", "dspSN", "dspVersion", "visualSN", "visualVersion", "sonarSN", "sonarVersion", "eSCSN", "eSCVersion", "firmwareVersion", "(ILjava/lang/String;Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getBatterySN", "()Ljava/lang/String;", "setBatterySN", "(Ljava/lang/String;)V", "getBatteryVersion", "setBatteryVersion", "getCameraSN", "setCameraSN", "getCameraType", "()I", "setCameraType", "(I)V", "getCameraVersion", "setCameraVersion", "getDeviceType", "setDeviceType", "getDroneSN", "setDroneSN", "getDroneVersion", "setDroneVersion", "getDspSN", "setDspSN", "getDspVersion", "setDspVersion", "getESCSN", "setESCSN", "getESCVersion", "setESCVersion", "getFirmwareVersion", "setFirmwareVersion", "getGimbalSN", "setGimbalSN", "getGimbalVersion", "setGimbalVersion", "getSonarSN", "setSonarSN", "getSonarVersion", "setSonarVersion", "getVisualSN", "setVisualSN", "getVisualVersion", "setVisualVersion", "component1", "component10", "component11", "component12", "component13", "component14", "component15", "component16", "component17", "component18", "component19", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "equals", "", "other", "hashCode", "toString", "expose_release"})
/* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/vmodelx/manager/keyvalue/value/flight/bean/DroneDevicesInfoBean.class */
public final class DroneDevicesInfoBean {
    private int deviceType;

    @Nullable
    private String droneSN;

    @Nullable
    private String droneVersion;
    private int cameraType;

    @Nullable
    private String cameraSN;

    @Nullable
    private String cameraVersion;

    @Nullable
    private String batterySN;

    @Nullable
    private String batteryVersion;

    @Nullable
    private String gimbalSN;

    @Nullable
    private String gimbalVersion;

    @Nullable
    private String dspSN;

    @Nullable
    private String dspVersion;

    @Nullable
    private String visualSN;

    @Nullable
    private String visualVersion;

    @Nullable
    private String sonarSN;

    @Nullable
    private String sonarVersion;

    @Nullable
    private String eSCSN;

    @Nullable
    private String eSCVersion;

    @Nullable
    private String firmwareVersion;

    public DroneDevicesInfoBean(int i, @Nullable String str, @Nullable String str2, int i2, @Nullable String str3, @Nullable String str4, @Nullable String str5, @Nullable String str6, @Nullable String str7, @Nullable String str8, @Nullable String str9, @Nullable String str10, @Nullable String str11, @Nullable String str12, @Nullable String str13, @Nullable String str14, @Nullable String str15, @Nullable String str16, @Nullable String str17) {
        this.deviceType = i;
        this.droneSN = str;
        this.droneVersion = str2;
        this.cameraType = i2;
        this.cameraSN = str3;
        this.cameraVersion = str4;
        this.batterySN = str5;
        this.batteryVersion = str6;
        this.gimbalSN = str7;
        this.gimbalVersion = str8;
        this.dspSN = str9;
        this.dspVersion = str10;
        this.visualSN = str11;
        this.visualVersion = str12;
        this.sonarSN = str13;
        this.sonarVersion = str14;
        this.eSCSN = str15;
        this.eSCVersion = str16;
        this.firmwareVersion = str17;
    }

    public /* synthetic */ DroneDevicesInfoBean(int i, String str, String str2, int i2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11, String str12, String str13, String str14, String str15, String str16, String str17, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this((i3 & 1) != 0 ? 0 : i, (i3 & 2) != 0 ? null : str, (i3 & 4) != 0 ? null : str2, (i3 & 8) != 0 ? 0 : i2, (i3 & 16) != 0 ? null : str3, (i3 & 32) != 0 ? null : str4, (i3 & 64) != 0 ? null : str5, (i3 & 128) != 0 ? null : str6, (i3 & 256) != 0 ? null : str7, (i3 & 512) != 0 ? null : str8, (i3 & 1024) != 0 ? null : str9, (i3 & 2048) != 0 ? null : str10, (i3 & ChannelUtils.MAX_BYTES_PER_GATHERING_WRITE_ATTEMPTED_LOW_THRESHOLD) != 0 ? null : str11, (i3 & 8192) != 0 ? null : str12, (i3 & 16384) != 0 ? null : str13, (i3 & 32768) != 0 ? null : str14, (i3 & 65536) != 0 ? null : str15, (i3 & MessageTypeOuterClass.MessageType.CAMERA_REBOOT_MSG_VALUE) != 0 ? null : str16, (i3 & 262144) != 0 ? null : str17);
    }

    public static /* synthetic */ DroneDevicesInfoBean copy$default(DroneDevicesInfoBean droneDevicesInfoBean, int i, String str, String str2, int i2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11, String str12, String str13, String str14, String str15, String str16, String str17, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            i = droneDevicesInfoBean.deviceType;
        }
        if ((i3 & 2) != 0) {
            str = droneDevicesInfoBean.droneSN;
        }
        if ((i3 & 4) != 0) {
            str2 = droneDevicesInfoBean.droneVersion;
        }
        if ((i3 & 8) != 0) {
            i2 = droneDevicesInfoBean.cameraType;
        }
        if ((i3 & 16) != 0) {
            str3 = droneDevicesInfoBean.cameraSN;
        }
        if ((i3 & 32) != 0) {
            str4 = droneDevicesInfoBean.cameraVersion;
        }
        if ((i3 & 64) != 0) {
            str5 = droneDevicesInfoBean.batterySN;
        }
        if ((i3 & 128) != 0) {
            str6 = droneDevicesInfoBean.batteryVersion;
        }
        if ((i3 & 256) != 0) {
            str7 = droneDevicesInfoBean.gimbalSN;
        }
        if ((i3 & 512) != 0) {
            str8 = droneDevicesInfoBean.gimbalVersion;
        }
        if ((i3 & 1024) != 0) {
            str9 = droneDevicesInfoBean.dspSN;
        }
        if ((i3 & 2048) != 0) {
            str10 = droneDevicesInfoBean.dspVersion;
        }
        if ((i3 & ChannelUtils.MAX_BYTES_PER_GATHERING_WRITE_ATTEMPTED_LOW_THRESHOLD) != 0) {
            str11 = droneDevicesInfoBean.visualSN;
        }
        if ((i3 & 8192) != 0) {
            str12 = droneDevicesInfoBean.visualVersion;
        }
        if ((i3 & 16384) != 0) {
            str13 = droneDevicesInfoBean.sonarSN;
        }
        if ((i3 & 32768) != 0) {
            str14 = droneDevicesInfoBean.sonarVersion;
        }
        if ((i3 & 65536) != 0) {
            str15 = droneDevicesInfoBean.eSCSN;
        }
        if ((i3 & MessageTypeOuterClass.MessageType.CAMERA_REBOOT_MSG_VALUE) != 0) {
            str16 = droneDevicesInfoBean.eSCVersion;
        }
        if ((i3 & 262144) != 0) {
            str17 = droneDevicesInfoBean.firmwareVersion;
        }
        return droneDevicesInfoBean.copy(i, str, str2, i2, str3, str4, str5, str6, str7, str8, str9, str10, str11, str12, str13, str14, str15, str16, str17);
    }

    public DroneDevicesInfoBean() {
        this(0, null, null, 0, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 524287, null);
    }

    public final int getDeviceType() {
        return this.deviceType;
    }

    public final void setDeviceType(int i) {
        this.deviceType = i;
    }

    @Nullable
    public final String getDroneSN() {
        return this.droneSN;
    }

    public final void setDroneSN(@Nullable String str) {
        this.droneSN = str;
    }

    @Nullable
    public final String getDroneVersion() {
        return this.droneVersion;
    }

    public final void setDroneVersion(@Nullable String str) {
        this.droneVersion = str;
    }

    public final int getCameraType() {
        return this.cameraType;
    }

    public final void setCameraType(int i) {
        this.cameraType = i;
    }

    @Nullable
    public final String getCameraSN() {
        return this.cameraSN;
    }

    public final void setCameraSN(@Nullable String str) {
        this.cameraSN = str;
    }

    @Nullable
    public final String getCameraVersion() {
        return this.cameraVersion;
    }

    public final void setCameraVersion(@Nullable String str) {
        this.cameraVersion = str;
    }

    @Nullable
    public final String getBatterySN() {
        return this.batterySN;
    }

    public final void setBatterySN(@Nullable String str) {
        this.batterySN = str;
    }

    @Nullable
    public final String getBatteryVersion() {
        return this.batteryVersion;
    }

    public final void setBatteryVersion(@Nullable String str) {
        this.batteryVersion = str;
    }

    @Nullable
    public final String getGimbalSN() {
        return this.gimbalSN;
    }

    public final void setGimbalSN(@Nullable String str) {
        this.gimbalSN = str;
    }

    @Nullable
    public final String getGimbalVersion() {
        return this.gimbalVersion;
    }

    public final void setGimbalVersion(@Nullable String str) {
        this.gimbalVersion = str;
    }

    @Nullable
    public final String getDspSN() {
        return this.dspSN;
    }

    public final void setDspSN(@Nullable String str) {
        this.dspSN = str;
    }

    @Nullable
    public final String getDspVersion() {
        return this.dspVersion;
    }

    public final void setDspVersion(@Nullable String str) {
        this.dspVersion = str;
    }

    @Nullable
    public final String getVisualSN() {
        return this.visualSN;
    }

    public final void setVisualSN(@Nullable String str) {
        this.visualSN = str;
    }

    @Nullable
    public final String getVisualVersion() {
        return this.visualVersion;
    }

    public final void setVisualVersion(@Nullable String str) {
        this.visualVersion = str;
    }

    @Nullable
    public final String getSonarSN() {
        return this.sonarSN;
    }

    public final void setSonarSN(@Nullable String str) {
        this.sonarSN = str;
    }

    @Nullable
    public final String getSonarVersion() {
        return this.sonarVersion;
    }

    public final void setSonarVersion(@Nullable String str) {
        this.sonarVersion = str;
    }

    @Nullable
    public final String getESCSN() {
        return this.eSCSN;
    }

    public final void setESCSN(@Nullable String str) {
        this.eSCSN = str;
    }

    @Nullable
    public final String getESCVersion() {
        return this.eSCVersion;
    }

    public final void setESCVersion(@Nullable String str) {
        this.eSCVersion = str;
    }

    @Nullable
    public final String getFirmwareVersion() {
        return this.firmwareVersion;
    }

    public final void setFirmwareVersion(@Nullable String str) {
        this.firmwareVersion = str;
    }

    public final int component1() {
        return this.deviceType;
    }

    @Nullable
    public final String component2() {
        return this.droneSN;
    }

    @Nullable
    public final String component3() {
        return this.droneVersion;
    }

    public final int component4() {
        return this.cameraType;
    }

    @Nullable
    public final String component5() {
        return this.cameraSN;
    }

    @Nullable
    public final String component6() {
        return this.cameraVersion;
    }

    @Nullable
    public final String component7() {
        return this.batterySN;
    }

    @Nullable
    public final String component8() {
        return this.batteryVersion;
    }

    @Nullable
    public final String component9() {
        return this.gimbalSN;
    }

    @Nullable
    public final String component10() {
        return this.gimbalVersion;
    }

    @Nullable
    public final String component11() {
        return this.dspSN;
    }

    @Nullable
    public final String component12() {
        return this.dspVersion;
    }

    @Nullable
    public final String component13() {
        return this.visualSN;
    }

    @Nullable
    public final String component14() {
        return this.visualVersion;
    }

    @Nullable
    public final String component15() {
        return this.sonarSN;
    }

    @Nullable
    public final String component16() {
        return this.sonarVersion;
    }

    @Nullable
    public final String component17() {
        return this.eSCSN;
    }

    @Nullable
    public final String component18() {
        return this.eSCVersion;
    }

    @Nullable
    public final String component19() {
        return this.firmwareVersion;
    }

    @NotNull
    public final DroneDevicesInfoBean copy(int i, @Nullable String str, @Nullable String str2, int i2, @Nullable String str3, @Nullable String str4, @Nullable String str5, @Nullable String str6, @Nullable String str7, @Nullable String str8, @Nullable String str9, @Nullable String str10, @Nullable String str11, @Nullable String str12, @Nullable String str13, @Nullable String str14, @Nullable String str15, @Nullable String str16, @Nullable String str17) {
        return new DroneDevicesInfoBean(i, str, str2, i2, str3, str4, str5, str6, str7, str8, str9, str10, str11, str12, str13, str14, str15, str16, str17);
    }

    @NotNull
    public String toString() {
        return "DroneDevicesInfoBean(deviceType=" + this.deviceType + ", droneSN=" + this.droneSN + ", droneVersion=" + this.droneVersion + ", cameraType=" + this.cameraType + ", cameraSN=" + this.cameraSN + ", cameraVersion=" + this.cameraVersion + ", batterySN=" + this.batterySN + ", batteryVersion=" + this.batteryVersion + ", gimbalSN=" + this.gimbalSN + ", gimbalVersion=" + this.gimbalVersion + ", dspSN=" + this.dspSN + ", dspVersion=" + this.dspVersion + ", visualSN=" + this.visualSN + ", visualVersion=" + this.visualVersion + ", sonarSN=" + this.sonarSN + ", sonarVersion=" + this.sonarVersion + ", eSCSN=" + this.eSCSN + ", eSCVersion=" + this.eSCVersion + ", firmwareVersion=" + this.firmwareVersion + ")";
    }

    public int hashCode() {
        int iHashCode = Integer.hashCode(this.deviceType) * 31;
        String str = this.droneSN;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.droneVersion;
        int iA = r0.a(this.cameraType, (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31, 31);
        String str3 = this.cameraSN;
        int iHashCode3 = (iA + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.cameraVersion;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.batterySN;
        int iHashCode5 = (iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.batteryVersion;
        int iHashCode6 = (iHashCode5 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.gimbalSN;
        int iHashCode7 = (iHashCode6 + (str7 == null ? 0 : str7.hashCode())) * 31;
        String str8 = this.gimbalVersion;
        int iHashCode8 = (iHashCode7 + (str8 == null ? 0 : str8.hashCode())) * 31;
        String str9 = this.dspSN;
        int iHashCode9 = (iHashCode8 + (str9 == null ? 0 : str9.hashCode())) * 31;
        String str10 = this.dspVersion;
        int iHashCode10 = (iHashCode9 + (str10 == null ? 0 : str10.hashCode())) * 31;
        String str11 = this.visualSN;
        int iHashCode11 = (iHashCode10 + (str11 == null ? 0 : str11.hashCode())) * 31;
        String str12 = this.visualVersion;
        int iHashCode12 = (iHashCode11 + (str12 == null ? 0 : str12.hashCode())) * 31;
        String str13 = this.sonarSN;
        int iHashCode13 = (iHashCode12 + (str13 == null ? 0 : str13.hashCode())) * 31;
        String str14 = this.sonarVersion;
        int iHashCode14 = (iHashCode13 + (str14 == null ? 0 : str14.hashCode())) * 31;
        String str15 = this.eSCSN;
        int iHashCode15 = (iHashCode14 + (str15 == null ? 0 : str15.hashCode())) * 31;
        String str16 = this.eSCVersion;
        int iHashCode16 = (iHashCode15 + (str16 == null ? 0 : str16.hashCode())) * 31;
        String str17 = this.firmwareVersion;
        return iHashCode16 + (str17 == null ? 0 : str17.hashCode());
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof DroneDevicesInfoBean)) {
            return false;
        }
        DroneDevicesInfoBean droneDevicesInfoBean = (DroneDevicesInfoBean) obj;
        return this.deviceType == droneDevicesInfoBean.deviceType && Intrinsics.areEqual(this.droneSN, droneDevicesInfoBean.droneSN) && Intrinsics.areEqual(this.droneVersion, droneDevicesInfoBean.droneVersion) && this.cameraType == droneDevicesInfoBean.cameraType && Intrinsics.areEqual(this.cameraSN, droneDevicesInfoBean.cameraSN) && Intrinsics.areEqual(this.cameraVersion, droneDevicesInfoBean.cameraVersion) && Intrinsics.areEqual(this.batterySN, droneDevicesInfoBean.batterySN) && Intrinsics.areEqual(this.batteryVersion, droneDevicesInfoBean.batteryVersion) && Intrinsics.areEqual(this.gimbalSN, droneDevicesInfoBean.gimbalSN) && Intrinsics.areEqual(this.gimbalVersion, droneDevicesInfoBean.gimbalVersion) && Intrinsics.areEqual(this.dspSN, droneDevicesInfoBean.dspSN) && Intrinsics.areEqual(this.dspVersion, droneDevicesInfoBean.dspVersion) && Intrinsics.areEqual(this.visualSN, droneDevicesInfoBean.visualSN) && Intrinsics.areEqual(this.visualVersion, droneDevicesInfoBean.visualVersion) && Intrinsics.areEqual(this.sonarSN, droneDevicesInfoBean.sonarSN) && Intrinsics.areEqual(this.sonarVersion, droneDevicesInfoBean.sonarVersion) && Intrinsics.areEqual(this.eSCSN, droneDevicesInfoBean.eSCSN) && Intrinsics.areEqual(this.eSCVersion, droneDevicesInfoBean.eSCVersion) && Intrinsics.areEqual(this.firmwareVersion, droneDevicesInfoBean.firmwareVersion);
    }
}
