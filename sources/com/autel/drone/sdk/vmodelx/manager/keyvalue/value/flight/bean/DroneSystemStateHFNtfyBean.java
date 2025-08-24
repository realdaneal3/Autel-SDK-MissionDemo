package com.autel.drone.sdk.vmodelx.manager.keyvalue.value.flight.bean;

import autel.protocol.MessageTypeOuterClass;
import com.autel.base.proguard.r0;
import com.autel.base.proguard.t;
import com.autel.base.proguard.y;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.flight.enums.DroneFlightModeEnum;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.flight.enums.DroneWorkModeEnum;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.flight.enums.DroneWorkStateEnum;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.flight.enums.FlightControlMainModeEnum;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.flight.enums.TrackWorkStateEnum;
import io.netty.channel.internal.ChannelUtils;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv = {1, 5, 1}, k = 1, xi = 48, d1 = {"��V\n\u0002\u0018\u0002\n\u0002\u0010��\n��\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n��\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n��\n\u0002\u0018\u0002\n��\n\u0002\u0018\u0002\n��\n\u0002\u0018\u0002\n��\n\u0002\u0018\u0002\n\u0002\bV\n\u0002\u0010\u000e\n��\b\u0086\b\u0018��2\u00020\u0001BÑ\u0001\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0006\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0002\u0010\b\u001a\u00020\u0006\u0012\b\b\u0002\u0010\t\u001a\u00020\u0006\u0012\b\b\u0002\u0010\n\u001a\u00020\u0006\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\f\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\f\u0012\b\b\u0002\u0010\u000e\u001a\u00020\u0006\u0012\b\b\u0002\u0010\u000f\u001a\u00020\u0006\u0012\b\b\u0002\u0010\u0010\u001a\u00020\u0011\u0012\b\b\u0002\u0010\u0012\u001a\u00020\u0013\u0012\b\b\u0002\u0010\u0014\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0015\u001a\u00020\u0016\u0012\b\b\u0002\u0010\u0017\u001a\u00020\u0018\u0012\b\b\u0002\u0010\u0019\u001a\u00020\u001a\u0012\b\b\u0002\u0010\u001b\u001a\u00020\u001c\u0012\b\b\u0002\u0010\u001d\u001a\u00020\u001e\u0012\b\b\u0002\u0010\u001f\u001a\u00020\u0013¢\u0006\u0002\u0010 J\t\u0010\\\u001a\u00020\u0003HÆ\u0003J\t\u0010]\u001a\u00020\u0006HÆ\u0003J\t\u0010^\u001a\u00020\u0006HÆ\u0003J\t\u0010_\u001a\u00020\u0011HÆ\u0003J\t\u0010`\u001a\u00020\u0013HÆ\u0003J\t\u0010a\u001a\u00020\u0003HÆ\u0003J\t\u0010b\u001a\u00020\u0016HÆ\u0003J\t\u0010c\u001a\u00020\u0018HÆ\u0003J\t\u0010d\u001a\u00020\u001aHÆ\u0003J\t\u0010e\u001a\u00020\u001cHÆ\u0003J\t\u0010f\u001a\u00020\u001eHÆ\u0003J\t\u0010g\u001a\u00020\u0003HÆ\u0003J\t\u0010h\u001a\u00020\u0013HÆ\u0003J\t\u0010i\u001a\u00020\u0006HÆ\u0003J\t\u0010j\u001a\u00020\u0006HÆ\u0003J\t\u0010k\u001a\u00020\u0006HÆ\u0003J\t\u0010l\u001a\u00020\u0006HÆ\u0003J\t\u0010m\u001a\u00020\u0006HÆ\u0003J\u000b\u0010n\u001a\u0004\u0018\u00010\fHÆ\u0003J\u000b\u0010o\u001a\u0004\u0018\u00010\fHÆ\u0003JÕ\u0001\u0010p\u001a\u00020��2\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\b\u001a\u00020\u00062\b\b\u0002\u0010\t\u001a\u00020\u00062\b\b\u0002\u0010\n\u001a\u00020\u00062\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\f2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\f2\b\b\u0002\u0010\u000e\u001a\u00020\u00062\b\b\u0002\u0010\u000f\u001a\u00020\u00062\b\b\u0002\u0010\u0010\u001a\u00020\u00112\b\b\u0002\u0010\u0012\u001a\u00020\u00132\b\b\u0002\u0010\u0014\u001a\u00020\u00032\b\b\u0002\u0010\u0015\u001a\u00020\u00162\b\b\u0002\u0010\u0017\u001a\u00020\u00182\b\b\u0002\u0010\u0019\u001a\u00020\u001a2\b\b\u0002\u0010\u001b\u001a\u00020\u001c2\b\b\u0002\u0010\u001d\u001a\u00020\u001e2\b\b\u0002\u0010\u001f\u001a\u00020\u0013HÆ\u0001J\u0013\u0010q\u001a\u00020\u00132\b\u0010r\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010s\u001a\u00020\u0011HÖ\u0001J\t\u0010t\u001a\u00020uHÖ\u0001R\u001a\u0010\u0005\u001a\u00020\u0006X\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\b!\u0010\"\"\u0004\b#\u0010$R\u001a\u0010\u0007\u001a\u00020\u0006X\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\b%\u0010\"\"\u0004\b&\u0010$R\u001a\u0010\u000e\u001a\u00020\u0006X\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\b'\u0010\"\"\u0004\b(\u0010$R\u001c\u0010\u000b\u001a\u0004\u0018\u00010\fX\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\b)\u0010*\"\u0004\b+\u0010,R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\b-\u0010.\"\u0004\b/\u00100R\u001a\u0010\u0004\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\b1\u0010.\"\u0004\b2\u00100R\u001a\u0010\u0019\u001a\u00020\u001aX\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\b3\u00104\"\u0004\b5\u00106R\u001a\u0010\u001b\u001a\u00020\u001cX\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\b7\u00108\"\u0004\b9\u0010:R\u001a\u0010\u0015\u001a\u00020\u0016X\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\b;\u0010<\"\u0004\b=\u0010>R\u001c\u0010\r\u001a\u0004\u0018\u00010\fX\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\b?\u0010*\"\u0004\b@\u0010,R\u001a\u0010\u001f\u001a\u00020\u0013X\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\b\u001f\u0010A\"\u0004\bB\u0010CR\u001a\u0010\u0010\u001a\u00020\u0011X\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\bD\u0010E\"\u0004\bF\u0010GR\u001a\u0010\u0012\u001a\u00020\u0013X\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\bH\u0010A\"\u0004\bI\u0010CR\u001a\u0010\u0017\u001a\u00020\u0018X\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\bJ\u0010K\"\u0004\bL\u0010MR\u001a\u0010\u0014\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\bN\u0010.\"\u0004\bO\u00100R\u001a\u0010\u001d\u001a\u00020\u001eX\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\bP\u0010Q\"\u0004\bR\u0010SR\u001a\u0010\u000f\u001a\u00020\u0006X\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\bT\u0010\"\"\u0004\bU\u0010$R\u001a\u0010\b\u001a\u00020\u0006X\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\bV\u0010\"\"\u0004\bW\u0010$R\u001a\u0010\t\u001a\u00020\u0006X\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\bX\u0010\"\"\u0004\bY\u0010$R\u001a\u0010\n\u001a\u00020\u0006X\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\bZ\u0010\"\"\u0004\b[\u0010$¨\u0006v"}, d2 = {"Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/flight/bean/DroneSystemStateHFNtfyBean;", "", "droneLatitude", "", "droneLongitude", "altitude", "", "altitudeMSL", "velocityX", "velocityY", "velocityZ", "droneAttitude", "Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/flight/bean/DroneAttitudeBean;", "gimbalAttitude", "distance", "ultrasoundAltitude", "laserDistance", "", "laserDistanceIsValid", "", "radarHight", "flightMode", "Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/flight/enums/DroneFlightModeEnum;", "mainMode", "Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/flight/enums/FlightControlMainModeEnum;", "droneWorkMode", "Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/flight/enums/DroneWorkModeEnum;", "droneWorkStatus", "Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/flight/enums/DroneWorkStateEnum;", "trackWorkStatus", "Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/flight/enums/TrackWorkStateEnum;", "isGpsOpen", "(DDFFFFFLcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/flight/bean/DroneAttitudeBean;Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/flight/bean/DroneAttitudeBean;FFIZDLcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/flight/enums/DroneFlightModeEnum;Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/flight/enums/FlightControlMainModeEnum;Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/flight/enums/DroneWorkModeEnum;Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/flight/enums/DroneWorkStateEnum;Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/flight/enums/TrackWorkStateEnum;Z)V", "getAltitude", "()F", "setAltitude", "(F)V", "getAltitudeMSL", "setAltitudeMSL", "getDistance", "setDistance", "getDroneAttitude", "()Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/flight/bean/DroneAttitudeBean;", "setDroneAttitude", "(Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/flight/bean/DroneAttitudeBean;)V", "getDroneLatitude", "()D", "setDroneLatitude", "(D)V", "getDroneLongitude", "setDroneLongitude", "getDroneWorkMode", "()Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/flight/enums/DroneWorkModeEnum;", "setDroneWorkMode", "(Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/flight/enums/DroneWorkModeEnum;)V", "getDroneWorkStatus", "()Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/flight/enums/DroneWorkStateEnum;", "setDroneWorkStatus", "(Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/flight/enums/DroneWorkStateEnum;)V", "getFlightMode", "()Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/flight/enums/DroneFlightModeEnum;", "setFlightMode", "(Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/flight/enums/DroneFlightModeEnum;)V", "getGimbalAttitude", "setGimbalAttitude", "()Z", "setGpsOpen", "(Z)V", "getLaserDistance", "()I", "setLaserDistance", "(I)V", "getLaserDistanceIsValid", "setLaserDistanceIsValid", "getMainMode", "()Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/flight/enums/FlightControlMainModeEnum;", "setMainMode", "(Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/flight/enums/FlightControlMainModeEnum;)V", "getRadarHight", "setRadarHight", "getTrackWorkStatus", "()Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/flight/enums/TrackWorkStateEnum;", "setTrackWorkStatus", "(Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/flight/enums/TrackWorkStateEnum;)V", "getUltrasoundAltitude", "setUltrasoundAltitude", "getVelocityX", "setVelocityX", "getVelocityY", "setVelocityY", "getVelocityZ", "setVelocityZ", "component1", "component10", "component11", "component12", "component13", "component14", "component15", "component16", "component17", "component18", "component19", "component2", "component20", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "equals", "other", "hashCode", "toString", "", "expose_release"})
/* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/vmodelx/manager/keyvalue/value/flight/bean/DroneSystemStateHFNtfyBean.class */
public final class DroneSystemStateHFNtfyBean {
    private double droneLatitude;
    private double droneLongitude;
    private float altitude;
    private float altitudeMSL;
    private float velocityX;
    private float velocityY;
    private float velocityZ;

    @Nullable
    private DroneAttitudeBean droneAttitude;

    @Nullable
    private DroneAttitudeBean gimbalAttitude;
    private float distance;
    private float ultrasoundAltitude;
    private int laserDistance;
    private boolean laserDistanceIsValid;
    private double radarHight;

    @NotNull
    private DroneFlightModeEnum flightMode;

    @NotNull
    private FlightControlMainModeEnum mainMode;

    @NotNull
    private DroneWorkModeEnum droneWorkMode;

    @NotNull
    private DroneWorkStateEnum droneWorkStatus;

    @NotNull
    private TrackWorkStateEnum trackWorkStatus;
    private boolean isGpsOpen;

    public DroneSystemStateHFNtfyBean(double d, double d2, float f, float f2, float f3, float f4, float f5, @Nullable DroneAttitudeBean droneAttitudeBean, @Nullable DroneAttitudeBean droneAttitudeBean2, float f6, float f7, int i, boolean z, double d3, @NotNull DroneFlightModeEnum droneFlightModeEnum, @NotNull FlightControlMainModeEnum flightControlMainModeEnum, @NotNull DroneWorkModeEnum droneWorkModeEnum, @NotNull DroneWorkStateEnum droneWorkStateEnum, @NotNull TrackWorkStateEnum trackWorkStateEnum, boolean z2) {
        Intrinsics.checkNotNullParameter(droneFlightModeEnum, "flightMode");
        Intrinsics.checkNotNullParameter(flightControlMainModeEnum, "mainMode");
        Intrinsics.checkNotNullParameter(droneWorkModeEnum, "droneWorkMode");
        Intrinsics.checkNotNullParameter(droneWorkStateEnum, "droneWorkStatus");
        Intrinsics.checkNotNullParameter(trackWorkStateEnum, "trackWorkStatus");
        this.droneLatitude = d;
        this.droneLongitude = d2;
        this.altitude = f;
        this.altitudeMSL = f2;
        this.velocityX = f3;
        this.velocityY = f4;
        this.velocityZ = f5;
        this.droneAttitude = droneAttitudeBean;
        this.gimbalAttitude = droneAttitudeBean2;
        this.distance = f6;
        this.ultrasoundAltitude = f7;
        this.laserDistance = i;
        this.laserDistanceIsValid = z;
        this.radarHight = d3;
        this.flightMode = droneFlightModeEnum;
        this.mainMode = flightControlMainModeEnum;
        this.droneWorkMode = droneWorkModeEnum;
        this.droneWorkStatus = droneWorkStateEnum;
        this.trackWorkStatus = trackWorkStateEnum;
        this.isGpsOpen = z2;
    }

    public /* synthetic */ DroneSystemStateHFNtfyBean(double d, double d2, float f, float f2, float f3, float f4, float f5, DroneAttitudeBean droneAttitudeBean, DroneAttitudeBean droneAttitudeBean2, float f6, float f7, int i, boolean z, double d3, DroneFlightModeEnum droneFlightModeEnum, FlightControlMainModeEnum flightControlMainModeEnum, DroneWorkModeEnum droneWorkModeEnum, DroneWorkStateEnum droneWorkStateEnum, TrackWorkStateEnum trackWorkStateEnum, boolean z2, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? 0.0d : d, (i2 & 2) != 0 ? 0.0d : d2, (i2 & 4) != 0 ? 0.0f : f, (i2 & 8) != 0 ? 0.0f : f2, (i2 & 16) != 0 ? 0.0f : f3, (i2 & 32) != 0 ? 0.0f : f4, (i2 & 64) != 0 ? 0.0f : f5, (i2 & 128) != 0 ? null : droneAttitudeBean, (i2 & 256) != 0 ? null : droneAttitudeBean2, (i2 & 512) != 0 ? 0.0f : f6, (i2 & 1024) != 0 ? 0.0f : f7, (i2 & 2048) != 0 ? 0 : i, (i2 & ChannelUtils.MAX_BYTES_PER_GATHERING_WRITE_ATTEMPTED_LOW_THRESHOLD) != 0 ? false : z, (i2 & 8192) != 0 ? 0.0d : d3, (i2 & 16384) != 0 ? DroneFlightModeEnum.UNKNOWN : droneFlightModeEnum, (i2 & 32768) != 0 ? FlightControlMainModeEnum.UNKNOWN : flightControlMainModeEnum, (i2 & 65536) != 0 ? DroneWorkModeEnum.UNKNOWN : droneWorkModeEnum, (i2 & MessageTypeOuterClass.MessageType.CAMERA_REBOOT_MSG_VALUE) != 0 ? DroneWorkStateEnum.UNKNOWN : droneWorkStateEnum, (i2 & 262144) != 0 ? TrackWorkStateEnum.EXIT_FOLLOW : trackWorkStateEnum, (i2 & MessageTypeOuterClass.MessageType.GIMBAL_HEART_BEAT_MSG_VALUE) != 0 ? false : z2);
    }

    public static /* synthetic */ DroneSystemStateHFNtfyBean copy$default(DroneSystemStateHFNtfyBean droneSystemStateHFNtfyBean, double d, double d2, float f, float f2, float f3, float f4, float f5, DroneAttitudeBean droneAttitudeBean, DroneAttitudeBean droneAttitudeBean2, float f6, float f7, int i, boolean z, double d3, DroneFlightModeEnum droneFlightModeEnum, FlightControlMainModeEnum flightControlMainModeEnum, DroneWorkModeEnum droneWorkModeEnum, DroneWorkStateEnum droneWorkStateEnum, TrackWorkStateEnum trackWorkStateEnum, boolean z2, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            d = droneSystemStateHFNtfyBean.droneLatitude;
        }
        if ((i2 & 2) != 0) {
            d2 = droneSystemStateHFNtfyBean.droneLongitude;
        }
        if ((i2 & 4) != 0) {
            f = droneSystemStateHFNtfyBean.altitude;
        }
        if ((i2 & 8) != 0) {
            f2 = droneSystemStateHFNtfyBean.altitudeMSL;
        }
        if ((i2 & 16) != 0) {
            f3 = droneSystemStateHFNtfyBean.velocityX;
        }
        if ((i2 & 32) != 0) {
            f4 = droneSystemStateHFNtfyBean.velocityY;
        }
        if ((i2 & 64) != 0) {
            f5 = droneSystemStateHFNtfyBean.velocityZ;
        }
        if ((i2 & 128) != 0) {
            droneAttitudeBean = droneSystemStateHFNtfyBean.droneAttitude;
        }
        if ((i2 & 256) != 0) {
            droneAttitudeBean2 = droneSystemStateHFNtfyBean.gimbalAttitude;
        }
        if ((i2 & 512) != 0) {
            f6 = droneSystemStateHFNtfyBean.distance;
        }
        if ((i2 & 1024) != 0) {
            f7 = droneSystemStateHFNtfyBean.ultrasoundAltitude;
        }
        if ((i2 & 2048) != 0) {
            i = droneSystemStateHFNtfyBean.laserDistance;
        }
        if ((i2 & ChannelUtils.MAX_BYTES_PER_GATHERING_WRITE_ATTEMPTED_LOW_THRESHOLD) != 0) {
            z = droneSystemStateHFNtfyBean.laserDistanceIsValid;
        }
        if ((i2 & 8192) != 0) {
            d3 = droneSystemStateHFNtfyBean.radarHight;
        }
        if ((i2 & 16384) != 0) {
            droneFlightModeEnum = droneSystemStateHFNtfyBean.flightMode;
        }
        if ((i2 & 32768) != 0) {
            flightControlMainModeEnum = droneSystemStateHFNtfyBean.mainMode;
        }
        if ((i2 & 65536) != 0) {
            droneWorkModeEnum = droneSystemStateHFNtfyBean.droneWorkMode;
        }
        if ((i2 & MessageTypeOuterClass.MessageType.CAMERA_REBOOT_MSG_VALUE) != 0) {
            droneWorkStateEnum = droneSystemStateHFNtfyBean.droneWorkStatus;
        }
        if ((i2 & 262144) != 0) {
            trackWorkStateEnum = droneSystemStateHFNtfyBean.trackWorkStatus;
        }
        if ((i2 & MessageTypeOuterClass.MessageType.GIMBAL_HEART_BEAT_MSG_VALUE) != 0) {
            z2 = droneSystemStateHFNtfyBean.isGpsOpen;
        }
        return droneSystemStateHFNtfyBean.copy(d, d2, f, f2, f3, f4, f5, droneAttitudeBean, droneAttitudeBean2, f6, f7, i, z, d3, droneFlightModeEnum, flightControlMainModeEnum, droneWorkModeEnum, droneWorkStateEnum, trackWorkStateEnum, z2);
    }

    public DroneSystemStateHFNtfyBean() {
        this(0.0d, 0.0d, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, 0.0f, 0.0f, 0, false, 0.0d, null, null, null, null, null, false, 1048575, null);
    }

    public final double getDroneLatitude() {
        return this.droneLatitude;
    }

    public final void setDroneLatitude(double d) {
        this.droneLatitude = d;
    }

    public final double getDroneLongitude() {
        return this.droneLongitude;
    }

    public final void setDroneLongitude(double d) {
        this.droneLongitude = d;
    }

    public final float getAltitude() {
        return this.altitude;
    }

    public final void setAltitude(float f) {
        this.altitude = f;
    }

    public final float getAltitudeMSL() {
        return this.altitudeMSL;
    }

    public final void setAltitudeMSL(float f) {
        this.altitudeMSL = f;
    }

    public final float getVelocityX() {
        return this.velocityX;
    }

    public final void setVelocityX(float f) {
        this.velocityX = f;
    }

    public final float getVelocityY() {
        return this.velocityY;
    }

    public final void setVelocityY(float f) {
        this.velocityY = f;
    }

    public final float getVelocityZ() {
        return this.velocityZ;
    }

    public final void setVelocityZ(float f) {
        this.velocityZ = f;
    }

    @Nullable
    public final DroneAttitudeBean getDroneAttitude() {
        return this.droneAttitude;
    }

    public final void setDroneAttitude(@Nullable DroneAttitudeBean droneAttitudeBean) {
        this.droneAttitude = droneAttitudeBean;
    }

    @Nullable
    public final DroneAttitudeBean getGimbalAttitude() {
        return this.gimbalAttitude;
    }

    public final void setGimbalAttitude(@Nullable DroneAttitudeBean droneAttitudeBean) {
        this.gimbalAttitude = droneAttitudeBean;
    }

    public final float getDistance() {
        return this.distance;
    }

    public final void setDistance(float f) {
        this.distance = f;
    }

    public final float getUltrasoundAltitude() {
        return this.ultrasoundAltitude;
    }

    public final void setUltrasoundAltitude(float f) {
        this.ultrasoundAltitude = f;
    }

    public final int getLaserDistance() {
        return this.laserDistance;
    }

    public final void setLaserDistance(int i) {
        this.laserDistance = i;
    }

    public final boolean getLaserDistanceIsValid() {
        return this.laserDistanceIsValid;
    }

    public final void setLaserDistanceIsValid(boolean z) {
        this.laserDistanceIsValid = z;
    }

    public final double getRadarHight() {
        return this.radarHight;
    }

    public final void setRadarHight(double d) {
        this.radarHight = d;
    }

    @NotNull
    public final DroneFlightModeEnum getFlightMode() {
        return this.flightMode;
    }

    public final void setFlightMode(@NotNull DroneFlightModeEnum droneFlightModeEnum) {
        Intrinsics.checkNotNullParameter(droneFlightModeEnum, "<set-?>");
        this.flightMode = droneFlightModeEnum;
    }

    @NotNull
    public final FlightControlMainModeEnum getMainMode() {
        return this.mainMode;
    }

    public final void setMainMode(@NotNull FlightControlMainModeEnum flightControlMainModeEnum) {
        Intrinsics.checkNotNullParameter(flightControlMainModeEnum, "<set-?>");
        this.mainMode = flightControlMainModeEnum;
    }

    @NotNull
    public final DroneWorkModeEnum getDroneWorkMode() {
        return this.droneWorkMode;
    }

    public final void setDroneWorkMode(@NotNull DroneWorkModeEnum droneWorkModeEnum) {
        Intrinsics.checkNotNullParameter(droneWorkModeEnum, "<set-?>");
        this.droneWorkMode = droneWorkModeEnum;
    }

    @NotNull
    public final DroneWorkStateEnum getDroneWorkStatus() {
        return this.droneWorkStatus;
    }

    public final void setDroneWorkStatus(@NotNull DroneWorkStateEnum droneWorkStateEnum) {
        Intrinsics.checkNotNullParameter(droneWorkStateEnum, "<set-?>");
        this.droneWorkStatus = droneWorkStateEnum;
    }

    @NotNull
    public final TrackWorkStateEnum getTrackWorkStatus() {
        return this.trackWorkStatus;
    }

    public final void setTrackWorkStatus(@NotNull TrackWorkStateEnum trackWorkStateEnum) {
        Intrinsics.checkNotNullParameter(trackWorkStateEnum, "<set-?>");
        this.trackWorkStatus = trackWorkStateEnum;
    }

    public final boolean isGpsOpen() {
        return this.isGpsOpen;
    }

    public final void setGpsOpen(boolean z) {
        this.isGpsOpen = z;
    }

    public final double component1() {
        return this.droneLatitude;
    }

    public final double component2() {
        return this.droneLongitude;
    }

    public final float component3() {
        return this.altitude;
    }

    public final float component4() {
        return this.altitudeMSL;
    }

    public final float component5() {
        return this.velocityX;
    }

    public final float component6() {
        return this.velocityY;
    }

    public final float component7() {
        return this.velocityZ;
    }

    @Nullable
    public final DroneAttitudeBean component8() {
        return this.droneAttitude;
    }

    @Nullable
    public final DroneAttitudeBean component9() {
        return this.gimbalAttitude;
    }

    public final float component10() {
        return this.distance;
    }

    public final float component11() {
        return this.ultrasoundAltitude;
    }

    public final int component12() {
        return this.laserDistance;
    }

    public final boolean component13() {
        return this.laserDistanceIsValid;
    }

    public final double component14() {
        return this.radarHight;
    }

    @NotNull
    public final DroneFlightModeEnum component15() {
        return this.flightMode;
    }

    @NotNull
    public final FlightControlMainModeEnum component16() {
        return this.mainMode;
    }

    @NotNull
    public final DroneWorkModeEnum component17() {
        return this.droneWorkMode;
    }

    @NotNull
    public final DroneWorkStateEnum component18() {
        return this.droneWorkStatus;
    }

    @NotNull
    public final TrackWorkStateEnum component19() {
        return this.trackWorkStatus;
    }

    public final boolean component20() {
        return this.isGpsOpen;
    }

    @NotNull
    public final DroneSystemStateHFNtfyBean copy(double d, double d2, float f, float f2, float f3, float f4, float f5, @Nullable DroneAttitudeBean droneAttitudeBean, @Nullable DroneAttitudeBean droneAttitudeBean2, float f6, float f7, int i, boolean z, double d3, @NotNull DroneFlightModeEnum droneFlightModeEnum, @NotNull FlightControlMainModeEnum flightControlMainModeEnum, @NotNull DroneWorkModeEnum droneWorkModeEnum, @NotNull DroneWorkStateEnum droneWorkStateEnum, @NotNull TrackWorkStateEnum trackWorkStateEnum, boolean z2) {
        Intrinsics.checkNotNullParameter(droneFlightModeEnum, "flightMode");
        Intrinsics.checkNotNullParameter(flightControlMainModeEnum, "mainMode");
        Intrinsics.checkNotNullParameter(droneWorkModeEnum, "droneWorkMode");
        Intrinsics.checkNotNullParameter(droneWorkStateEnum, "droneWorkStatus");
        Intrinsics.checkNotNullParameter(trackWorkStateEnum, "trackWorkStatus");
        return new DroneSystemStateHFNtfyBean(d, d2, f, f2, f3, f4, f5, droneAttitudeBean, droneAttitudeBean2, f6, f7, i, z, d3, droneFlightModeEnum, flightControlMainModeEnum, droneWorkModeEnum, droneWorkStateEnum, trackWorkStateEnum, z2);
    }

    @NotNull
    public String toString() {
        double d = this.droneLatitude;
        double d2 = this.droneLongitude;
        float f = this.altitude;
        float f2 = this.altitudeMSL;
        float f3 = this.velocityX;
        float f4 = this.velocityY;
        float f5 = this.velocityZ;
        DroneAttitudeBean droneAttitudeBean = this.droneAttitude;
        DroneAttitudeBean droneAttitudeBean2 = this.gimbalAttitude;
        float f6 = this.distance;
        float f7 = this.ultrasoundAltitude;
        int i = this.laserDistance;
        boolean z = this.laserDistanceIsValid;
        double d3 = this.radarHight;
        DroneFlightModeEnum droneFlightModeEnum = this.flightMode;
        FlightControlMainModeEnum flightControlMainModeEnum = this.mainMode;
        DroneWorkModeEnum droneWorkModeEnum = this.droneWorkMode;
        DroneWorkStateEnum droneWorkStateEnum = this.droneWorkStatus;
        TrackWorkStateEnum trackWorkStateEnum = this.trackWorkStatus;
        boolean z2 = this.isGpsOpen;
        return "DroneSystemStateHFNtfyBean(droneLatitude=" + d + ", droneLongitude=" + d + ", altitude=" + d2 + ", altitudeMSL=" + d + ", velocityX=" + f + ", velocityY=" + f2 + ", velocityZ=" + f3 + ", droneAttitude=" + f4 + ", gimbalAttitude=" + f5 + ", distance=" + droneAttitudeBean + ", ultrasoundAltitude=" + droneAttitudeBean2 + ", laserDistance=" + f6 + ", laserDistanceIsValid=" + f7 + ", radarHight=" + i + ", flightMode=" + z + ", mainMode=" + d3 + ", droneWorkMode=" + d + ", droneWorkStatus=" + droneFlightModeEnum + ", trackWorkStatus=" + flightControlMainModeEnum + ", isGpsOpen=" + droneWorkModeEnum + ")";
    }

    public int hashCode() {
        int iA = y.a(this.velocityZ, y.a(this.velocityY, y.a(this.velocityX, y.a(this.altitudeMSL, y.a(this.altitude, t.a(this.droneLongitude, Double.hashCode(this.droneLatitude) * 31, 31), 31), 31), 31), 31), 31);
        DroneAttitudeBean droneAttitudeBean = this.droneAttitude;
        int iHashCode = (iA + (droneAttitudeBean == null ? 0 : droneAttitudeBean.hashCode())) * 31;
        DroneAttitudeBean droneAttitudeBean2 = this.gimbalAttitude;
        int iA2 = r0.a(this.laserDistance, y.a(this.ultrasoundAltitude, y.a(this.distance, (iHashCode + (droneAttitudeBean2 == null ? 0 : droneAttitudeBean2.hashCode())) * 31, 31), 31), 31);
        boolean z = this.laserDistanceIsValid;
        int i = z ? 1 : 0;
        if (z) {
            i = 1;
        }
        int iHashCode2 = (this.trackWorkStatus.hashCode() + ((this.droneWorkStatus.hashCode() + ((this.droneWorkMode.hashCode() + ((this.mainMode.hashCode() + ((this.flightMode.hashCode() + t.a(this.radarHight, (iA2 + i) * 31, 31)) * 31)) * 31)) * 31)) * 31)) * 31;
        boolean z2 = this.isGpsOpen;
        int i2 = z2 ? 1 : 0;
        if (z2) {
            i2 = 1;
        }
        return iHashCode2 + i2;
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof DroneSystemStateHFNtfyBean)) {
            return false;
        }
        DroneSystemStateHFNtfyBean droneSystemStateHFNtfyBean = (DroneSystemStateHFNtfyBean) obj;
        return Intrinsics.areEqual(Double.valueOf(this.droneLatitude), Double.valueOf(droneSystemStateHFNtfyBean.droneLatitude)) && Intrinsics.areEqual(Double.valueOf(this.droneLongitude), Double.valueOf(droneSystemStateHFNtfyBean.droneLongitude)) && Intrinsics.areEqual(Float.valueOf(this.altitude), Float.valueOf(droneSystemStateHFNtfyBean.altitude)) && Intrinsics.areEqual(Float.valueOf(this.altitudeMSL), Float.valueOf(droneSystemStateHFNtfyBean.altitudeMSL)) && Intrinsics.areEqual(Float.valueOf(this.velocityX), Float.valueOf(droneSystemStateHFNtfyBean.velocityX)) && Intrinsics.areEqual(Float.valueOf(this.velocityY), Float.valueOf(droneSystemStateHFNtfyBean.velocityY)) && Intrinsics.areEqual(Float.valueOf(this.velocityZ), Float.valueOf(droneSystemStateHFNtfyBean.velocityZ)) && Intrinsics.areEqual(this.droneAttitude, droneSystemStateHFNtfyBean.droneAttitude) && Intrinsics.areEqual(this.gimbalAttitude, droneSystemStateHFNtfyBean.gimbalAttitude) && Intrinsics.areEqual(Float.valueOf(this.distance), Float.valueOf(droneSystemStateHFNtfyBean.distance)) && Intrinsics.areEqual(Float.valueOf(this.ultrasoundAltitude), Float.valueOf(droneSystemStateHFNtfyBean.ultrasoundAltitude)) && this.laserDistance == droneSystemStateHFNtfyBean.laserDistance && this.laserDistanceIsValid == droneSystemStateHFNtfyBean.laserDistanceIsValid && Intrinsics.areEqual(Double.valueOf(this.radarHight), Double.valueOf(droneSystemStateHFNtfyBean.radarHight)) && this.flightMode == droneSystemStateHFNtfyBean.flightMode && this.mainMode == droneSystemStateHFNtfyBean.mainMode && this.droneWorkMode == droneSystemStateHFNtfyBean.droneWorkMode && this.droneWorkStatus == droneSystemStateHFNtfyBean.droneWorkStatus && this.trackWorkStatus == droneSystemStateHFNtfyBean.trackWorkStatus && this.isGpsOpen == droneSystemStateHFNtfyBean.isGpsOpen;
    }
}
