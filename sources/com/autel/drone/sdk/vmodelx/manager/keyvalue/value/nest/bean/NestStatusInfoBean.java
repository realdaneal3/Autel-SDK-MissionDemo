package com.autel.drone.sdk.vmodelx.manager.keyvalue.value.nest.bean;

import io.netty.channel.internal.ChannelUtils;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv = {1, 5, 1}, k = 1, xi = 48, d1 = {"��r\n\u0002\u0018\u0002\n\u0002\u0010��\n��\n\u0002\u0018\u0002\n��\n\u0002\u0018\u0002\n��\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n��\n\u0002\u0018\u0002\n��\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n��\n\u0002\u0018\u0002\n��\n\u0002\u0018\u0002\n��\n\u0002\u0018\u0002\n��\n\u0002\u0018\u0002\n��\n\u0002\u0018\u0002\n��\n\u0002\u0018\u0002\n\u0002\bJ\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n��\n\u0002\u0010\u000e\n��\b\u0086\b\u0018��2\u00020\u0001B¹\u0001\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\f\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u000e\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u000e\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0011\u0012\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0013\u0012\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u0015\u0012\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u0017\u0012\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u0019\u0012\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\u001b\u0012\n\b\u0002\u0010\u001c\u001a\u0004\u0018\u00010\u001d¢\u0006\u0002\u0010\u001eJ\u000b\u0010W\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010X\u001a\u0004\u0018\u00010\u0013HÆ\u0003J\u000b\u0010Y\u001a\u0004\u0018\u00010\u0015HÆ\u0003J\u000b\u0010Z\u001a\u0004\u0018\u00010\u0017HÆ\u0003J\u000b\u0010[\u001a\u0004\u0018\u00010\u0019HÆ\u0003J\u000b\u0010\\\u001a\u0004\u0018\u00010\u001bHÆ\u0003J\u000b\u0010]\u001a\u0004\u0018\u00010\u001dHÆ\u0003J\u000b\u0010^\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010_\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u000b\u0010`\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u000b\u0010a\u001a\u0004\u0018\u00010\nHÆ\u0003J\u000b\u0010b\u001a\u0004\u0018\u00010\fHÆ\u0003J\u000b\u0010c\u001a\u0004\u0018\u00010\u000eHÆ\u0003J\u000b\u0010d\u001a\u0004\u0018\u00010\u000eHÆ\u0003J\u000b\u0010e\u001a\u0004\u0018\u00010\u0011HÆ\u0003J½\u0001\u0010f\u001a\u00020��2\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\f2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u000e2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u00112\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u00132\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u00152\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u00172\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u00192\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\u001b2\n\b\u0002\u0010\u001c\u001a\u0004\u0018\u00010\u001dHÆ\u0001J\u0013\u0010g\u001a\u00020h2\b\u0010i\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010j\u001a\u00020kHÖ\u0001J\b\u0010l\u001a\u00020mH\u0016R\u001c\u0010\u0010\u001a\u0004\u0018\u00010\u0011X\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\b\u001f\u0010 \"\u0004\b!\u0010\"R\u001c\u0010\t\u001a\u0004\u0018\u00010\nX\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\b#\u0010$\"\u0004\b%\u0010&R\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\b'\u0010(\"\u0004\b)\u0010*R\u001c\u0010\b\u001a\u0004\u0018\u00010\u0007X\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\b+\u0010(\"\u0004\b,\u0010*R\u001c\u0010\u001c\u001a\u0004\u0018\u00010\u001dX\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\b-\u0010.\"\u0004\b/\u00100R\u001c\u0010\u0018\u001a\u0004\u0018\u00010\u0019X\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\b1\u00102\"\u0004\b3\u00104R\u001c\u0010\u000b\u001a\u0004\u0018\u00010\fX\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\b5\u00106\"\u0004\b7\u00108R\u001c\u0010\u0012\u001a\u0004\u0018\u00010\u0013X\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\b9\u0010:\"\u0004\b;\u0010<R\u001c\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\b=\u0010>\"\u0004\b?\u0010@R\u001c\u0010\u001a\u001a\u0004\u0018\u00010\u001bX\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\bA\u0010B\"\u0004\bC\u0010DR\u001c\u0010\u0016\u001a\u0004\u0018\u00010\u0017X\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\bE\u0010F\"\u0004\bG\u0010HR\u001c\u0010\r\u001a\u0004\u0018\u00010\u000eX\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\bI\u0010J\"\u0004\bK\u0010LR\u001c\u0010\u000f\u001a\u0004\u0018\u00010\u000eX\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\bM\u0010J\"\u0004\bN\u0010LR\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\bO\u0010P\"\u0004\bQ\u0010RR\u001c\u0010\u0014\u001a\u0004\u0018\u00010\u0015X\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\bS\u0010T\"\u0004\bU\u0010V¨\u0006n"}, d2 = {"Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/nest/bean/NestStatusInfoBean;", "", "power", "Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/nest/bean/PowerStatus;", "uav", "Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/nest/bean/BatteryStatus;", "chg0", "Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/nest/bean/ChargeStatus;", "chg1", "bat_stby", "Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/nest/bean/BatteryStandbyStatus;", "motor", "Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/nest/bean/MotorStatus;", "temp0", "Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/nest/bean/TemperatureStatus;", "temp1", "atmos", "Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/nest/bean/AtmosStatus;", "mpu", "Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/nest/bean/MpuStatus;", "water", "Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/nest/bean/WaterStatus;", "tec", "Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/nest/bean/TecStatus;", "led", "Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/nest/bean/LedStatus;", "sys_mode", "Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/nest/bean/SystemMode;", "fan_status", "Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/nest/bean/FanStatus;", "(Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/nest/bean/PowerStatus;Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/nest/bean/BatteryStatus;Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/nest/bean/ChargeStatus;Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/nest/bean/ChargeStatus;Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/nest/bean/BatteryStandbyStatus;Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/nest/bean/MotorStatus;Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/nest/bean/TemperatureStatus;Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/nest/bean/TemperatureStatus;Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/nest/bean/AtmosStatus;Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/nest/bean/MpuStatus;Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/nest/bean/WaterStatus;Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/nest/bean/TecStatus;Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/nest/bean/LedStatus;Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/nest/bean/SystemMode;Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/nest/bean/FanStatus;)V", "getAtmos", "()Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/nest/bean/AtmosStatus;", "setAtmos", "(Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/nest/bean/AtmosStatus;)V", "getBat_stby", "()Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/nest/bean/BatteryStandbyStatus;", "setBat_stby", "(Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/nest/bean/BatteryStandbyStatus;)V", "getChg0", "()Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/nest/bean/ChargeStatus;", "setChg0", "(Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/nest/bean/ChargeStatus;)V", "getChg1", "setChg1", "getFan_status", "()Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/nest/bean/FanStatus;", "setFan_status", "(Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/nest/bean/FanStatus;)V", "getLed", "()Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/nest/bean/LedStatus;", "setLed", "(Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/nest/bean/LedStatus;)V", "getMotor", "()Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/nest/bean/MotorStatus;", "setMotor", "(Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/nest/bean/MotorStatus;)V", "getMpu", "()Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/nest/bean/MpuStatus;", "setMpu", "(Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/nest/bean/MpuStatus;)V", "getPower", "()Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/nest/bean/PowerStatus;", "setPower", "(Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/nest/bean/PowerStatus;)V", "getSys_mode", "()Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/nest/bean/SystemMode;", "setSys_mode", "(Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/nest/bean/SystemMode;)V", "getTec", "()Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/nest/bean/TecStatus;", "setTec", "(Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/nest/bean/TecStatus;)V", "getTemp0", "()Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/nest/bean/TemperatureStatus;", "setTemp0", "(Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/nest/bean/TemperatureStatus;)V", "getTemp1", "setTemp1", "getUav", "()Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/nest/bean/BatteryStatus;", "setUav", "(Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/nest/bean/BatteryStatus;)V", "getWater", "()Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/nest/bean/WaterStatus;", "setWater", "(Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/nest/bean/WaterStatus;)V", "component1", "component10", "component11", "component12", "component13", "component14", "component15", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "equals", "", "other", "hashCode", "", "toString", "", "expose_release"})
/* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/vmodelx/manager/keyvalue/value/nest/bean/NestStatusInfoBean.class */
public final class NestStatusInfoBean {

    @Nullable
    private PowerStatus power;

    @Nullable
    private BatteryStatus uav;

    @Nullable
    private ChargeStatus chg0;

    @Nullable
    private ChargeStatus chg1;

    @Nullable
    private BatteryStandbyStatus bat_stby;

    @Nullable
    private MotorStatus motor;

    @Nullable
    private TemperatureStatus temp0;

    @Nullable
    private TemperatureStatus temp1;

    @Nullable
    private AtmosStatus atmos;

    @Nullable
    private MpuStatus mpu;

    @Nullable
    private WaterStatus water;

    @Nullable
    private TecStatus tec;

    @Nullable
    private LedStatus led;

    @Nullable
    private SystemMode sys_mode;

    @Nullable
    private FanStatus fan_status;

    public NestStatusInfoBean(@Nullable PowerStatus powerStatus, @Nullable BatteryStatus batteryStatus, @Nullable ChargeStatus chargeStatus, @Nullable ChargeStatus chargeStatus2, @Nullable BatteryStandbyStatus batteryStandbyStatus, @Nullable MotorStatus motorStatus, @Nullable TemperatureStatus temperatureStatus, @Nullable TemperatureStatus temperatureStatus2, @Nullable AtmosStatus atmosStatus, @Nullable MpuStatus mpuStatus, @Nullable WaterStatus waterStatus, @Nullable TecStatus tecStatus, @Nullable LedStatus ledStatus, @Nullable SystemMode systemMode, @Nullable FanStatus fanStatus) {
        this.power = powerStatus;
        this.uav = batteryStatus;
        this.chg0 = chargeStatus;
        this.chg1 = chargeStatus2;
        this.bat_stby = batteryStandbyStatus;
        this.motor = motorStatus;
        this.temp0 = temperatureStatus;
        this.temp1 = temperatureStatus2;
        this.atmos = atmosStatus;
        this.mpu = mpuStatus;
        this.water = waterStatus;
        this.tec = tecStatus;
        this.led = ledStatus;
        this.sys_mode = systemMode;
        this.fan_status = fanStatus;
    }

    public /* synthetic */ NestStatusInfoBean(PowerStatus powerStatus, BatteryStatus batteryStatus, ChargeStatus chargeStatus, ChargeStatus chargeStatus2, BatteryStandbyStatus batteryStandbyStatus, MotorStatus motorStatus, TemperatureStatus temperatureStatus, TemperatureStatus temperatureStatus2, AtmosStatus atmosStatus, MpuStatus mpuStatus, WaterStatus waterStatus, TecStatus tecStatus, LedStatus ledStatus, SystemMode systemMode, FanStatus fanStatus, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : powerStatus, (i & 2) != 0 ? null : batteryStatus, (i & 4) != 0 ? null : chargeStatus, (i & 8) != 0 ? null : chargeStatus2, (i & 16) != 0 ? null : batteryStandbyStatus, (i & 32) != 0 ? null : motorStatus, (i & 64) != 0 ? null : temperatureStatus, (i & 128) != 0 ? null : temperatureStatus2, (i & 256) != 0 ? null : atmosStatus, (i & 512) != 0 ? null : mpuStatus, (i & 1024) != 0 ? null : waterStatus, (i & 2048) != 0 ? null : tecStatus, (i & ChannelUtils.MAX_BYTES_PER_GATHERING_WRITE_ATTEMPTED_LOW_THRESHOLD) != 0 ? null : ledStatus, (i & 8192) != 0 ? null : systemMode, (i & 16384) != 0 ? null : fanStatus);
    }

    public static /* synthetic */ NestStatusInfoBean copy$default(NestStatusInfoBean nestStatusInfoBean, PowerStatus powerStatus, BatteryStatus batteryStatus, ChargeStatus chargeStatus, ChargeStatus chargeStatus2, BatteryStandbyStatus batteryStandbyStatus, MotorStatus motorStatus, TemperatureStatus temperatureStatus, TemperatureStatus temperatureStatus2, AtmosStatus atmosStatus, MpuStatus mpuStatus, WaterStatus waterStatus, TecStatus tecStatus, LedStatus ledStatus, SystemMode systemMode, FanStatus fanStatus, int i, Object obj) {
        if ((i & 1) != 0) {
            powerStatus = nestStatusInfoBean.power;
        }
        if ((i & 2) != 0) {
            batteryStatus = nestStatusInfoBean.uav;
        }
        if ((i & 4) != 0) {
            chargeStatus = nestStatusInfoBean.chg0;
        }
        if ((i & 8) != 0) {
            chargeStatus2 = nestStatusInfoBean.chg1;
        }
        if ((i & 16) != 0) {
            batteryStandbyStatus = nestStatusInfoBean.bat_stby;
        }
        if ((i & 32) != 0) {
            motorStatus = nestStatusInfoBean.motor;
        }
        if ((i & 64) != 0) {
            temperatureStatus = nestStatusInfoBean.temp0;
        }
        if ((i & 128) != 0) {
            temperatureStatus2 = nestStatusInfoBean.temp1;
        }
        if ((i & 256) != 0) {
            atmosStatus = nestStatusInfoBean.atmos;
        }
        if ((i & 512) != 0) {
            mpuStatus = nestStatusInfoBean.mpu;
        }
        if ((i & 1024) != 0) {
            waterStatus = nestStatusInfoBean.water;
        }
        if ((i & 2048) != 0) {
            tecStatus = nestStatusInfoBean.tec;
        }
        if ((i & ChannelUtils.MAX_BYTES_PER_GATHERING_WRITE_ATTEMPTED_LOW_THRESHOLD) != 0) {
            ledStatus = nestStatusInfoBean.led;
        }
        if ((i & 8192) != 0) {
            systemMode = nestStatusInfoBean.sys_mode;
        }
        if ((i & 16384) != 0) {
            fanStatus = nestStatusInfoBean.fan_status;
        }
        return nestStatusInfoBean.copy(powerStatus, batteryStatus, chargeStatus, chargeStatus2, batteryStandbyStatus, motorStatus, temperatureStatus, temperatureStatus2, atmosStatus, mpuStatus, waterStatus, tecStatus, ledStatus, systemMode, fanStatus);
    }

    public NestStatusInfoBean() {
        this(null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 32767, null);
    }

    @Nullable
    public final PowerStatus getPower() {
        return this.power;
    }

    public final void setPower(@Nullable PowerStatus powerStatus) {
        this.power = powerStatus;
    }

    @Nullable
    public final BatteryStatus getUav() {
        return this.uav;
    }

    public final void setUav(@Nullable BatteryStatus batteryStatus) {
        this.uav = batteryStatus;
    }

    @Nullable
    public final ChargeStatus getChg0() {
        return this.chg0;
    }

    public final void setChg0(@Nullable ChargeStatus chargeStatus) {
        this.chg0 = chargeStatus;
    }

    @Nullable
    public final ChargeStatus getChg1() {
        return this.chg1;
    }

    public final void setChg1(@Nullable ChargeStatus chargeStatus) {
        this.chg1 = chargeStatus;
    }

    @Nullable
    public final BatteryStandbyStatus getBat_stby() {
        return this.bat_stby;
    }

    public final void setBat_stby(@Nullable BatteryStandbyStatus batteryStandbyStatus) {
        this.bat_stby = batteryStandbyStatus;
    }

    @Nullable
    public final MotorStatus getMotor() {
        return this.motor;
    }

    public final void setMotor(@Nullable MotorStatus motorStatus) {
        this.motor = motorStatus;
    }

    @Nullable
    public final TemperatureStatus getTemp0() {
        return this.temp0;
    }

    public final void setTemp0(@Nullable TemperatureStatus temperatureStatus) {
        this.temp0 = temperatureStatus;
    }

    @Nullable
    public final TemperatureStatus getTemp1() {
        return this.temp1;
    }

    public final void setTemp1(@Nullable TemperatureStatus temperatureStatus) {
        this.temp1 = temperatureStatus;
    }

    @Nullable
    public final AtmosStatus getAtmos() {
        return this.atmos;
    }

    public final void setAtmos(@Nullable AtmosStatus atmosStatus) {
        this.atmos = atmosStatus;
    }

    @Nullable
    public final MpuStatus getMpu() {
        return this.mpu;
    }

    public final void setMpu(@Nullable MpuStatus mpuStatus) {
        this.mpu = mpuStatus;
    }

    @Nullable
    public final WaterStatus getWater() {
        return this.water;
    }

    public final void setWater(@Nullable WaterStatus waterStatus) {
        this.water = waterStatus;
    }

    @Nullable
    public final TecStatus getTec() {
        return this.tec;
    }

    public final void setTec(@Nullable TecStatus tecStatus) {
        this.tec = tecStatus;
    }

    @Nullable
    public final LedStatus getLed() {
        return this.led;
    }

    public final void setLed(@Nullable LedStatus ledStatus) {
        this.led = ledStatus;
    }

    @Nullable
    public final SystemMode getSys_mode() {
        return this.sys_mode;
    }

    public final void setSys_mode(@Nullable SystemMode systemMode) {
        this.sys_mode = systemMode;
    }

    @Nullable
    public final FanStatus getFan_status() {
        return this.fan_status;
    }

    public final void setFan_status(@Nullable FanStatus fanStatus) {
        this.fan_status = fanStatus;
    }

    @NotNull
    public String toString() {
        return "NestStatusInfoBean(power=" + this.power + ", uav=" + this.uav + ", chg0=" + this.chg0 + ", chg1=" + this.chg1 + ", bat_stby=" + this.bat_stby + ", motor=" + this.motor + ", temp0=" + this.temp0 + ", temp1=" + this.temp1 + ", atmos=" + this.atmos + ", mpu=" + this.mpu + ", water=" + this.water + ", tec=" + this.tec + ", led=" + this.led + ", sys_mode=" + this.sys_mode + ", fan_status=" + this.fan_status + ")";
    }

    @Nullable
    public final PowerStatus component1() {
        return this.power;
    }

    @Nullable
    public final BatteryStatus component2() {
        return this.uav;
    }

    @Nullable
    public final ChargeStatus component3() {
        return this.chg0;
    }

    @Nullable
    public final ChargeStatus component4() {
        return this.chg1;
    }

    @Nullable
    public final BatteryStandbyStatus component5() {
        return this.bat_stby;
    }

    @Nullable
    public final MotorStatus component6() {
        return this.motor;
    }

    @Nullable
    public final TemperatureStatus component7() {
        return this.temp0;
    }

    @Nullable
    public final TemperatureStatus component8() {
        return this.temp1;
    }

    @Nullable
    public final AtmosStatus component9() {
        return this.atmos;
    }

    @Nullable
    public final MpuStatus component10() {
        return this.mpu;
    }

    @Nullable
    public final WaterStatus component11() {
        return this.water;
    }

    @Nullable
    public final TecStatus component12() {
        return this.tec;
    }

    @Nullable
    public final LedStatus component13() {
        return this.led;
    }

    @Nullable
    public final SystemMode component14() {
        return this.sys_mode;
    }

    @Nullable
    public final FanStatus component15() {
        return this.fan_status;
    }

    @NotNull
    public final NestStatusInfoBean copy(@Nullable PowerStatus powerStatus, @Nullable BatteryStatus batteryStatus, @Nullable ChargeStatus chargeStatus, @Nullable ChargeStatus chargeStatus2, @Nullable BatteryStandbyStatus batteryStandbyStatus, @Nullable MotorStatus motorStatus, @Nullable TemperatureStatus temperatureStatus, @Nullable TemperatureStatus temperatureStatus2, @Nullable AtmosStatus atmosStatus, @Nullable MpuStatus mpuStatus, @Nullable WaterStatus waterStatus, @Nullable TecStatus tecStatus, @Nullable LedStatus ledStatus, @Nullable SystemMode systemMode, @Nullable FanStatus fanStatus) {
        return new NestStatusInfoBean(powerStatus, batteryStatus, chargeStatus, chargeStatus2, batteryStandbyStatus, motorStatus, temperatureStatus, temperatureStatus2, atmosStatus, mpuStatus, waterStatus, tecStatus, ledStatus, systemMode, fanStatus);
    }

    public int hashCode() {
        PowerStatus powerStatus = this.power;
        int iHashCode = (powerStatus == null ? 0 : powerStatus.hashCode()) * 31;
        BatteryStatus batteryStatus = this.uav;
        int iHashCode2 = (iHashCode + (batteryStatus == null ? 0 : batteryStatus.hashCode())) * 31;
        ChargeStatus chargeStatus = this.chg0;
        int iHashCode3 = (iHashCode2 + (chargeStatus == null ? 0 : chargeStatus.hashCode())) * 31;
        ChargeStatus chargeStatus2 = this.chg1;
        int iHashCode4 = (iHashCode3 + (chargeStatus2 == null ? 0 : chargeStatus2.hashCode())) * 31;
        BatteryStandbyStatus batteryStandbyStatus = this.bat_stby;
        int iHashCode5 = (iHashCode4 + (batteryStandbyStatus == null ? 0 : batteryStandbyStatus.hashCode())) * 31;
        MotorStatus motorStatus = this.motor;
        int iHashCode6 = (iHashCode5 + (motorStatus == null ? 0 : motorStatus.hashCode())) * 31;
        TemperatureStatus temperatureStatus = this.temp0;
        int iHashCode7 = (iHashCode6 + (temperatureStatus == null ? 0 : temperatureStatus.hashCode())) * 31;
        TemperatureStatus temperatureStatus2 = this.temp1;
        int iHashCode8 = (iHashCode7 + (temperatureStatus2 == null ? 0 : temperatureStatus2.hashCode())) * 31;
        AtmosStatus atmosStatus = this.atmos;
        int iHashCode9 = (iHashCode8 + (atmosStatus == null ? 0 : atmosStatus.hashCode())) * 31;
        MpuStatus mpuStatus = this.mpu;
        int iHashCode10 = (iHashCode9 + (mpuStatus == null ? 0 : mpuStatus.hashCode())) * 31;
        WaterStatus waterStatus = this.water;
        int iHashCode11 = (iHashCode10 + (waterStatus == null ? 0 : waterStatus.hashCode())) * 31;
        TecStatus tecStatus = this.tec;
        int iHashCode12 = (iHashCode11 + (tecStatus == null ? 0 : tecStatus.hashCode())) * 31;
        LedStatus ledStatus = this.led;
        int iHashCode13 = (iHashCode12 + (ledStatus == null ? 0 : ledStatus.hashCode())) * 31;
        SystemMode systemMode = this.sys_mode;
        int iHashCode14 = (iHashCode13 + (systemMode == null ? 0 : systemMode.hashCode())) * 31;
        FanStatus fanStatus = this.fan_status;
        return iHashCode14 + (fanStatus == null ? 0 : fanStatus.hashCode());
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof NestStatusInfoBean)) {
            return false;
        }
        NestStatusInfoBean nestStatusInfoBean = (NestStatusInfoBean) obj;
        return Intrinsics.areEqual(this.power, nestStatusInfoBean.power) && Intrinsics.areEqual(this.uav, nestStatusInfoBean.uav) && Intrinsics.areEqual(this.chg0, nestStatusInfoBean.chg0) && Intrinsics.areEqual(this.chg1, nestStatusInfoBean.chg1) && Intrinsics.areEqual(this.bat_stby, nestStatusInfoBean.bat_stby) && Intrinsics.areEqual(this.motor, nestStatusInfoBean.motor) && Intrinsics.areEqual(this.temp0, nestStatusInfoBean.temp0) && Intrinsics.areEqual(this.temp1, nestStatusInfoBean.temp1) && Intrinsics.areEqual(this.atmos, nestStatusInfoBean.atmos) && Intrinsics.areEqual(this.mpu, nestStatusInfoBean.mpu) && Intrinsics.areEqual(this.water, nestStatusInfoBean.water) && Intrinsics.areEqual(this.tec, nestStatusInfoBean.tec) && Intrinsics.areEqual(this.led, nestStatusInfoBean.led) && Intrinsics.areEqual(this.sys_mode, nestStatusInfoBean.sys_mode) && Intrinsics.areEqual(this.fan_status, nestStatusInfoBean.fan_status);
    }
}
