package com.autel.drone.sdk.vmodelx.nest.entity;

import autel.protocol.MessageTypeOuterClass;
import com.autel.base.proguard.r0;
import io.netty.channel.internal.ChannelUtils;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv = {1, 5, 1}, k = 1, xi = 48, d1 = {"��f\n\u0002\u0018\u0002\n\u0002\u0010��\n��\n\u0002\u0018\u0002\n��\n\u0002\u0018\u0002\n��\n\u0002\u0018\u0002\n��\n\u0002\u0018\u0002\n��\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n��\n\u0002\u0018\u0002\n��\n\u0002\u0010\b\n��\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n��\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n��\n\u0002\u0010\u000b\n\u0002\bf\n\u0002\u0010\u000e\n��\b\u0086\b\u0018��2\u00020\u0001Bÿ\u0001\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000b\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u000e\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0010\u0012\b\b\u0002\u0010\u0011\u001a\u00020\u0012\u0012\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u0014\u0012\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u0014\u0012\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u0017\u0012\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u0019\u0012\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\u0019\u0012\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\u001c\u0012\n\b\u0002\u0010\u001d\u001a\u0004\u0018\u00010\u001e\u0012\n\b\u0002\u0010\u001f\u001a\u0004\u0018\u00010\u001e\u0012\n\b\u0002\u0010 \u001a\u0004\u0018\u00010\u001e\u0012\n\b\u0002\u0010!\u001a\u0004\u0018\u00010\u001e\u0012\n\b\u0002\u0010\"\u001a\u0004\u0018\u00010\u001e\u0012\n\b\u0002\u0010#\u001a\u0004\u0018\u00010\u001e¢\u0006\u0002\u0010$J\u000b\u0010j\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010k\u001a\u0004\u0018\u00010\u0014HÆ\u0003J\u000b\u0010l\u001a\u0004\u0018\u00010\u0014HÆ\u0003J\u000b\u0010m\u001a\u0004\u0018\u00010\u0017HÆ\u0003J\u000b\u0010n\u001a\u0004\u0018\u00010\u0019HÆ\u0003J\u000b\u0010o\u001a\u0004\u0018\u00010\u0019HÆ\u0003J\u000b\u0010p\u001a\u0004\u0018\u00010\u001cHÆ\u0003J\u0010\u0010q\u001a\u0004\u0018\u00010\u001eHÆ\u0003¢\u0006\u0002\u0010DJ\u0010\u0010r\u001a\u0004\u0018\u00010\u001eHÆ\u0003¢\u0006\u0002\u0010DJ\u0010\u0010s\u001a\u0004\u0018\u00010\u001eHÆ\u0003¢\u0006\u0002\u0010DJ\u0010\u0010t\u001a\u0004\u0018\u00010\u001eHÆ\u0003¢\u0006\u0002\u0010DJ\u000b\u0010u\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u0010\u0010v\u001a\u0004\u0018\u00010\u001eHÆ\u0003¢\u0006\u0002\u0010DJ\u0010\u0010w\u001a\u0004\u0018\u00010\u001eHÆ\u0003¢\u0006\u0002\u0010DJ\u000b\u0010x\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u000b\u0010y\u001a\u0004\u0018\u00010\tHÆ\u0003J\u000b\u0010z\u001a\u0004\u0018\u00010\u000bHÆ\u0003J\u000b\u0010{\u001a\u0004\u0018\u00010\u000bHÆ\u0003J\u000b\u0010|\u001a\u0004\u0018\u00010\u000eHÆ\u0003J\u000b\u0010}\u001a\u0004\u0018\u00010\u0010HÆ\u0003J\t\u0010~\u001a\u00020\u0012HÆ\u0003J\u0089\u0002\u0010\u007f\u001a\u00020��2\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000b2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u000e2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u00102\b\b\u0002\u0010\u0011\u001a\u00020\u00122\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u00142\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u00142\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u00172\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u00192\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\u00192\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\u001c2\n\b\u0002\u0010\u001d\u001a\u0004\u0018\u00010\u001e2\n\b\u0002\u0010\u001f\u001a\u0004\u0018\u00010\u001e2\n\b\u0002\u0010 \u001a\u0004\u0018\u00010\u001e2\n\b\u0002\u0010!\u001a\u0004\u0018\u00010\u001e2\n\b\u0002\u0010\"\u001a\u0004\u0018\u00010\u001e2\n\b\u0002\u0010#\u001a\u0004\u0018\u00010\u001eHÆ\u0001¢\u0006\u0003\u0010\u0080\u0001J\u0015\u0010\u0081\u0001\u001a\u00020\u001e2\t\u0010\u0082\u0001\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\n\u0010\u0083\u0001\u001a\u00020\u0012HÖ\u0001J\n\u0010\u0084\u0001\u001a\u00030\u0085\u0001H\u0016R\u001c\u0010\u0016\u001a\u0004\u0018\u00010\u0017X\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\b%\u0010&\"\u0004\b'\u0010(R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\b)\u0010*\"\u0004\b+\u0010,R\u001c\u0010\r\u001a\u0004\u0018\u00010\u000eX\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\b-\u0010.\"\u0004\b/\u00100R\u001c\u0010\b\u001a\u0004\u0018\u00010\tX\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\b1\u00102\"\u0004\b3\u00104R\u001c\u0010\n\u001a\u0004\u0018\u00010\u000bX\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\b5\u00106\"\u0004\b7\u00108R\u001c\u0010\f\u001a\u0004\u0018\u00010\u000bX\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\b9\u00106\"\u0004\b:\u00108R\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\b;\u0010<\"\u0004\b=\u0010>R\u001c\u0010\u0013\u001a\u0004\u0018\u00010\u0014X\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\b?\u0010@\"\u0004\bA\u0010BR\u001e\u0010\u001d\u001a\u0004\u0018\u00010\u001eX\u0086\u000e¢\u0006\u0010\n\u0002\u0010G\u001a\u0004\bC\u0010D\"\u0004\bE\u0010FR\u001a\u0010\u0011\u001a\u00020\u0012X\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\bH\u0010I\"\u0004\bJ\u0010KR\u001c\u0010\u000f\u001a\u0004\u0018\u00010\u0010X\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\bL\u0010M\"\u0004\bN\u0010OR\u001e\u0010\u001f\u001a\u0004\u0018\u00010\u001eX\u0086\u000e¢\u0006\u0010\n\u0002\u0010G\u001a\u0004\bP\u0010D\"\u0004\bQ\u0010FR\u001c\u0010\u0018\u001a\u0004\u0018\u00010\u0019X\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\bR\u0010S\"\u0004\bT\u0010UR\u001c\u0010\u0015\u001a\u0004\u0018\u00010\u0014X\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\bV\u0010@\"\u0004\bW\u0010BR\u001c\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\bX\u0010Y\"\u0004\bZ\u0010[R\u001c\u0010\u001b\u001a\u0004\u0018\u00010\u001cX\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\b\\\u0010]\"\u0004\b^\u0010_R\u001c\u0010\u001a\u001a\u0004\u0018\u00010\u0019X\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\b`\u0010S\"\u0004\ba\u0010UR\u001e\u0010!\u001a\u0004\u0018\u00010\u001eX\u0086\u000e¢\u0006\u0010\n\u0002\u0010G\u001a\u0004\bb\u0010D\"\u0004\bc\u0010FR\u001e\u0010 \u001a\u0004\u0018\u00010\u001eX\u0086\u000e¢\u0006\u0010\n\u0002\u0010G\u001a\u0004\bd\u0010D\"\u0004\be\u0010FR\u001e\u0010#\u001a\u0004\u0018\u00010\u001eX\u0086\u000e¢\u0006\u0010\n\u0002\u0010G\u001a\u0004\bf\u0010D\"\u0004\bg\u0010FR\u001e\u0010\"\u001a\u0004\u0018\u00010\u001eX\u0086\u000e¢\u0006\u0010\n\u0002\u0010G\u001a\u0004\bh\u0010D\"\u0004\bi\u0010F¨\u0006\u0086\u0001"}, d2 = {"Lcom/autel/drone/sdk/vmodelx/nest/entity/AutelNestInfo;", "", "powerStatusInfo", "Lcom/autel/drone/sdk/vmodelx/nest/entity/PowerStatusInfo;", "autoMode", "Lcom/autel/drone/sdk/vmodelx/nest/entity/AutoModeEnum;", "chargeMode", "Lcom/autel/drone/sdk/vmodelx/nest/entity/ChargeModeEnum;", "batteryStatusInfo", "Lcom/autel/drone/sdk/vmodelx/nest/entity/BatteryStatusInfo;", "chargeInfoA", "Lcom/autel/drone/sdk/vmodelx/nest/entity/ChargeInfo;", "chargeInfoB", "backupBatteryStatus", "Lcom/autel/drone/sdk/vmodelx/nest/entity/BackupBatteryStatusInfo;", "motorCommandStatus", "Lcom/autel/drone/sdk/vmodelx/nest/entity/MotorCommandStatus;", "motorCode", "", "inTempStatus", "Lcom/autel/drone/sdk/vmodelx/nest/entity/TempStatus;", "outTempStatus", "atmosStatus", "Lcom/autel/drone/sdk/vmodelx/nest/entity/AtmosStatus;", "mpuStatus", "Lcom/autel/drone/sdk/vmodelx/nest/entity/SensorStatus;", "waterStatus", "tecStatus", "Lcom/autel/drone/sdk/vmodelx/nest/entity/TecStatus;", "ledStatus", "", "motorPowerWarning", "zBarLeftFrontWarning", "zBarLeftBackWarning", "zBarRightFrontWarning", "zBarRightBackWarning", "(Lcom/autel/drone/sdk/vmodelx/nest/entity/PowerStatusInfo;Lcom/autel/drone/sdk/vmodelx/nest/entity/AutoModeEnum;Lcom/autel/drone/sdk/vmodelx/nest/entity/ChargeModeEnum;Lcom/autel/drone/sdk/vmodelx/nest/entity/BatteryStatusInfo;Lcom/autel/drone/sdk/vmodelx/nest/entity/ChargeInfo;Lcom/autel/drone/sdk/vmodelx/nest/entity/ChargeInfo;Lcom/autel/drone/sdk/vmodelx/nest/entity/BackupBatteryStatusInfo;Lcom/autel/drone/sdk/vmodelx/nest/entity/MotorCommandStatus;ILcom/autel/drone/sdk/vmodelx/nest/entity/TempStatus;Lcom/autel/drone/sdk/vmodelx/nest/entity/TempStatus;Lcom/autel/drone/sdk/vmodelx/nest/entity/AtmosStatus;Lcom/autel/drone/sdk/vmodelx/nest/entity/SensorStatus;Lcom/autel/drone/sdk/vmodelx/nest/entity/SensorStatus;Lcom/autel/drone/sdk/vmodelx/nest/entity/TecStatus;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;)V", "getAtmosStatus", "()Lcom/autel/drone/sdk/vmodelx/nest/entity/AtmosStatus;", "setAtmosStatus", "(Lcom/autel/drone/sdk/vmodelx/nest/entity/AtmosStatus;)V", "getAutoMode", "()Lcom/autel/drone/sdk/vmodelx/nest/entity/AutoModeEnum;", "setAutoMode", "(Lcom/autel/drone/sdk/vmodelx/nest/entity/AutoModeEnum;)V", "getBackupBatteryStatus", "()Lcom/autel/drone/sdk/vmodelx/nest/entity/BackupBatteryStatusInfo;", "setBackupBatteryStatus", "(Lcom/autel/drone/sdk/vmodelx/nest/entity/BackupBatteryStatusInfo;)V", "getBatteryStatusInfo", "()Lcom/autel/drone/sdk/vmodelx/nest/entity/BatteryStatusInfo;", "setBatteryStatusInfo", "(Lcom/autel/drone/sdk/vmodelx/nest/entity/BatteryStatusInfo;)V", "getChargeInfoA", "()Lcom/autel/drone/sdk/vmodelx/nest/entity/ChargeInfo;", "setChargeInfoA", "(Lcom/autel/drone/sdk/vmodelx/nest/entity/ChargeInfo;)V", "getChargeInfoB", "setChargeInfoB", "getChargeMode", "()Lcom/autel/drone/sdk/vmodelx/nest/entity/ChargeModeEnum;", "setChargeMode", "(Lcom/autel/drone/sdk/vmodelx/nest/entity/ChargeModeEnum;)V", "getInTempStatus", "()Lcom/autel/drone/sdk/vmodelx/nest/entity/TempStatus;", "setInTempStatus", "(Lcom/autel/drone/sdk/vmodelx/nest/entity/TempStatus;)V", "getLedStatus", "()Ljava/lang/Boolean;", "setLedStatus", "(Ljava/lang/Boolean;)V", "Ljava/lang/Boolean;", "getMotorCode", "()I", "setMotorCode", "(I)V", "getMotorCommandStatus", "()Lcom/autel/drone/sdk/vmodelx/nest/entity/MotorCommandStatus;", "setMotorCommandStatus", "(Lcom/autel/drone/sdk/vmodelx/nest/entity/MotorCommandStatus;)V", "getMotorPowerWarning", "setMotorPowerWarning", "getMpuStatus", "()Lcom/autel/drone/sdk/vmodelx/nest/entity/SensorStatus;", "setMpuStatus", "(Lcom/autel/drone/sdk/vmodelx/nest/entity/SensorStatus;)V", "getOutTempStatus", "setOutTempStatus", "getPowerStatusInfo", "()Lcom/autel/drone/sdk/vmodelx/nest/entity/PowerStatusInfo;", "setPowerStatusInfo", "(Lcom/autel/drone/sdk/vmodelx/nest/entity/PowerStatusInfo;)V", "getTecStatus", "()Lcom/autel/drone/sdk/vmodelx/nest/entity/TecStatus;", "setTecStatus", "(Lcom/autel/drone/sdk/vmodelx/nest/entity/TecStatus;)V", "getWaterStatus", "setWaterStatus", "getZBarLeftBackWarning", "setZBarLeftBackWarning", "getZBarLeftFrontWarning", "setZBarLeftFrontWarning", "getZBarRightBackWarning", "setZBarRightBackWarning", "getZBarRightFrontWarning", "setZBarRightFrontWarning", "component1", "component10", "component11", "component12", "component13", "component14", "component15", "component16", "component17", "component18", "component19", "component2", "component20", "component21", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "(Lcom/autel/drone/sdk/vmodelx/nest/entity/PowerStatusInfo;Lcom/autel/drone/sdk/vmodelx/nest/entity/AutoModeEnum;Lcom/autel/drone/sdk/vmodelx/nest/entity/ChargeModeEnum;Lcom/autel/drone/sdk/vmodelx/nest/entity/BatteryStatusInfo;Lcom/autel/drone/sdk/vmodelx/nest/entity/ChargeInfo;Lcom/autel/drone/sdk/vmodelx/nest/entity/ChargeInfo;Lcom/autel/drone/sdk/vmodelx/nest/entity/BackupBatteryStatusInfo;Lcom/autel/drone/sdk/vmodelx/nest/entity/MotorCommandStatus;ILcom/autel/drone/sdk/vmodelx/nest/entity/TempStatus;Lcom/autel/drone/sdk/vmodelx/nest/entity/TempStatus;Lcom/autel/drone/sdk/vmodelx/nest/entity/AtmosStatus;Lcom/autel/drone/sdk/vmodelx/nest/entity/SensorStatus;Lcom/autel/drone/sdk/vmodelx/nest/entity/SensorStatus;Lcom/autel/drone/sdk/vmodelx/nest/entity/TecStatus;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;)Lcom/autel/drone/sdk/vmodelx/nest/entity/AutelNestInfo;", "equals", "other", "hashCode", "toString", "", "expose_release"})
/* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/vmodelx/nest/entity/AutelNestInfo.class */
public final class AutelNestInfo {

    @Nullable
    private PowerStatusInfo powerStatusInfo;

    @Nullable
    private AutoModeEnum autoMode;

    @Nullable
    private ChargeModeEnum chargeMode;

    @Nullable
    private BatteryStatusInfo batteryStatusInfo;

    @Nullable
    private ChargeInfo chargeInfoA;

    @Nullable
    private ChargeInfo chargeInfoB;

    @Nullable
    private BackupBatteryStatusInfo backupBatteryStatus;

    @Nullable
    private MotorCommandStatus motorCommandStatus;
    private int motorCode;

    @Nullable
    private TempStatus inTempStatus;

    @Nullable
    private TempStatus outTempStatus;

    @Nullable
    private AtmosStatus atmosStatus;

    @Nullable
    private SensorStatus mpuStatus;

    @Nullable
    private SensorStatus waterStatus;

    @Nullable
    private TecStatus tecStatus;

    @Nullable
    private Boolean ledStatus;

    @Nullable
    private Boolean motorPowerWarning;

    @Nullable
    private Boolean zBarLeftFrontWarning;

    @Nullable
    private Boolean zBarLeftBackWarning;

    @Nullable
    private Boolean zBarRightFrontWarning;

    @Nullable
    private Boolean zBarRightBackWarning;

    public AutelNestInfo(@Nullable PowerStatusInfo powerStatusInfo, @Nullable AutoModeEnum autoModeEnum, @Nullable ChargeModeEnum chargeModeEnum, @Nullable BatteryStatusInfo batteryStatusInfo, @Nullable ChargeInfo chargeInfo, @Nullable ChargeInfo chargeInfo2, @Nullable BackupBatteryStatusInfo backupBatteryStatusInfo, @Nullable MotorCommandStatus motorCommandStatus, int i, @Nullable TempStatus tempStatus, @Nullable TempStatus tempStatus2, @Nullable AtmosStatus atmosStatus, @Nullable SensorStatus sensorStatus, @Nullable SensorStatus sensorStatus2, @Nullable TecStatus tecStatus, @Nullable Boolean bool, @Nullable Boolean bool2, @Nullable Boolean bool3, @Nullable Boolean bool4, @Nullable Boolean bool5, @Nullable Boolean bool6) {
        this.powerStatusInfo = powerStatusInfo;
        this.autoMode = autoModeEnum;
        this.chargeMode = chargeModeEnum;
        this.batteryStatusInfo = batteryStatusInfo;
        this.chargeInfoA = chargeInfo;
        this.chargeInfoB = chargeInfo2;
        this.backupBatteryStatus = backupBatteryStatusInfo;
        this.motorCommandStatus = motorCommandStatus;
        this.motorCode = i;
        this.inTempStatus = tempStatus;
        this.outTempStatus = tempStatus2;
        this.atmosStatus = atmosStatus;
        this.mpuStatus = sensorStatus;
        this.waterStatus = sensorStatus2;
        this.tecStatus = tecStatus;
        this.ledStatus = bool;
        this.motorPowerWarning = bool2;
        this.zBarLeftFrontWarning = bool3;
        this.zBarLeftBackWarning = bool4;
        this.zBarRightFrontWarning = bool5;
        this.zBarRightBackWarning = bool6;
    }

    public /* synthetic */ AutelNestInfo(PowerStatusInfo powerStatusInfo, AutoModeEnum autoModeEnum, ChargeModeEnum chargeModeEnum, BatteryStatusInfo batteryStatusInfo, ChargeInfo chargeInfo, ChargeInfo chargeInfo2, BackupBatteryStatusInfo backupBatteryStatusInfo, MotorCommandStatus motorCommandStatus, int i, TempStatus tempStatus, TempStatus tempStatus2, AtmosStatus atmosStatus, SensorStatus sensorStatus, SensorStatus sensorStatus2, TecStatus tecStatus, Boolean bool, Boolean bool2, Boolean bool3, Boolean bool4, Boolean bool5, Boolean bool6, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? null : powerStatusInfo, (i2 & 2) != 0 ? AutoModeEnum.NORMAL : autoModeEnum, (i2 & 4) != 0 ? ChargeModeEnum.INIT : chargeModeEnum, (i2 & 8) != 0 ? null : batteryStatusInfo, (i2 & 16) != 0 ? null : chargeInfo, (i2 & 32) != 0 ? null : chargeInfo2, (i2 & 64) != 0 ? null : backupBatteryStatusInfo, (i2 & 128) != 0 ? null : motorCommandStatus, (i2 & 256) != 0 ? 0 : i, (i2 & 512) != 0 ? null : tempStatus, (i2 & 1024) != 0 ? null : tempStatus2, (i2 & 2048) != 0 ? null : atmosStatus, (i2 & ChannelUtils.MAX_BYTES_PER_GATHERING_WRITE_ATTEMPTED_LOW_THRESHOLD) != 0 ? null : sensorStatus, (i2 & 8192) != 0 ? null : sensorStatus2, (i2 & 16384) != 0 ? null : tecStatus, (i2 & 32768) != 0 ? null : bool, (i2 & 65536) != 0 ? Boolean.FALSE : bool2, (i2 & MessageTypeOuterClass.MessageType.CAMERA_REBOOT_MSG_VALUE) != 0 ? Boolean.FALSE : bool3, (i2 & 262144) != 0 ? Boolean.FALSE : bool4, (i2 & MessageTypeOuterClass.MessageType.GIMBAL_HEART_BEAT_MSG_VALUE) != 0 ? Boolean.FALSE : bool5, (i2 & 1048576) != 0 ? Boolean.FALSE : bool6);
    }

    public static /* synthetic */ AutelNestInfo copy$default(AutelNestInfo autelNestInfo, PowerStatusInfo powerStatusInfo, AutoModeEnum autoModeEnum, ChargeModeEnum chargeModeEnum, BatteryStatusInfo batteryStatusInfo, ChargeInfo chargeInfo, ChargeInfo chargeInfo2, BackupBatteryStatusInfo backupBatteryStatusInfo, MotorCommandStatus motorCommandStatus, int i, TempStatus tempStatus, TempStatus tempStatus2, AtmosStatus atmosStatus, SensorStatus sensorStatus, SensorStatus sensorStatus2, TecStatus tecStatus, Boolean bool, Boolean bool2, Boolean bool3, Boolean bool4, Boolean bool5, Boolean bool6, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            powerStatusInfo = autelNestInfo.powerStatusInfo;
        }
        if ((i2 & 2) != 0) {
            autoModeEnum = autelNestInfo.autoMode;
        }
        if ((i2 & 4) != 0) {
            chargeModeEnum = autelNestInfo.chargeMode;
        }
        if ((i2 & 8) != 0) {
            batteryStatusInfo = autelNestInfo.batteryStatusInfo;
        }
        if ((i2 & 16) != 0) {
            chargeInfo = autelNestInfo.chargeInfoA;
        }
        if ((i2 & 32) != 0) {
            chargeInfo2 = autelNestInfo.chargeInfoB;
        }
        if ((i2 & 64) != 0) {
            backupBatteryStatusInfo = autelNestInfo.backupBatteryStatus;
        }
        if ((i2 & 128) != 0) {
            motorCommandStatus = autelNestInfo.motorCommandStatus;
        }
        if ((i2 & 256) != 0) {
            i = autelNestInfo.motorCode;
        }
        if ((i2 & 512) != 0) {
            tempStatus = autelNestInfo.inTempStatus;
        }
        if ((i2 & 1024) != 0) {
            tempStatus2 = autelNestInfo.outTempStatus;
        }
        if ((i2 & 2048) != 0) {
            atmosStatus = autelNestInfo.atmosStatus;
        }
        if ((i2 & ChannelUtils.MAX_BYTES_PER_GATHERING_WRITE_ATTEMPTED_LOW_THRESHOLD) != 0) {
            sensorStatus = autelNestInfo.mpuStatus;
        }
        if ((i2 & 8192) != 0) {
            sensorStatus2 = autelNestInfo.waterStatus;
        }
        if ((i2 & 16384) != 0) {
            tecStatus = autelNestInfo.tecStatus;
        }
        if ((i2 & 32768) != 0) {
            bool = autelNestInfo.ledStatus;
        }
        if ((i2 & 65536) != 0) {
            bool2 = autelNestInfo.motorPowerWarning;
        }
        if ((i2 & MessageTypeOuterClass.MessageType.CAMERA_REBOOT_MSG_VALUE) != 0) {
            bool3 = autelNestInfo.zBarLeftFrontWarning;
        }
        if ((i2 & 262144) != 0) {
            bool4 = autelNestInfo.zBarLeftBackWarning;
        }
        if ((i2 & MessageTypeOuterClass.MessageType.GIMBAL_HEART_BEAT_MSG_VALUE) != 0) {
            bool5 = autelNestInfo.zBarRightFrontWarning;
        }
        if ((i2 & 1048576) != 0) {
            bool6 = autelNestInfo.zBarRightBackWarning;
        }
        return autelNestInfo.copy(powerStatusInfo, autoModeEnum, chargeModeEnum, batteryStatusInfo, chargeInfo, chargeInfo2, backupBatteryStatusInfo, motorCommandStatus, i, tempStatus, tempStatus2, atmosStatus, sensorStatus, sensorStatus2, tecStatus, bool, bool2, bool3, bool4, bool5, bool6);
    }

    public AutelNestInfo() {
        this(null, null, null, null, null, null, null, null, 0, null, null, null, null, null, null, null, null, null, null, null, null, 2097151, null);
    }

    @Nullable
    public final PowerStatusInfo getPowerStatusInfo() {
        return this.powerStatusInfo;
    }

    public final void setPowerStatusInfo(@Nullable PowerStatusInfo powerStatusInfo) {
        this.powerStatusInfo = powerStatusInfo;
    }

    @Nullable
    public final AutoModeEnum getAutoMode() {
        return this.autoMode;
    }

    public final void setAutoMode(@Nullable AutoModeEnum autoModeEnum) {
        this.autoMode = autoModeEnum;
    }

    @Nullable
    public final ChargeModeEnum getChargeMode() {
        return this.chargeMode;
    }

    public final void setChargeMode(@Nullable ChargeModeEnum chargeModeEnum) {
        this.chargeMode = chargeModeEnum;
    }

    @Nullable
    public final BatteryStatusInfo getBatteryStatusInfo() {
        return this.batteryStatusInfo;
    }

    public final void setBatteryStatusInfo(@Nullable BatteryStatusInfo batteryStatusInfo) {
        this.batteryStatusInfo = batteryStatusInfo;
    }

    @Nullable
    public final ChargeInfo getChargeInfoA() {
        return this.chargeInfoA;
    }

    public final void setChargeInfoA(@Nullable ChargeInfo chargeInfo) {
        this.chargeInfoA = chargeInfo;
    }

    @Nullable
    public final ChargeInfo getChargeInfoB() {
        return this.chargeInfoB;
    }

    public final void setChargeInfoB(@Nullable ChargeInfo chargeInfo) {
        this.chargeInfoB = chargeInfo;
    }

    @Nullable
    public final BackupBatteryStatusInfo getBackupBatteryStatus() {
        return this.backupBatteryStatus;
    }

    public final void setBackupBatteryStatus(@Nullable BackupBatteryStatusInfo backupBatteryStatusInfo) {
        this.backupBatteryStatus = backupBatteryStatusInfo;
    }

    @Nullable
    public final MotorCommandStatus getMotorCommandStatus() {
        return this.motorCommandStatus;
    }

    public final void setMotorCommandStatus(@Nullable MotorCommandStatus motorCommandStatus) {
        this.motorCommandStatus = motorCommandStatus;
    }

    public final int getMotorCode() {
        return this.motorCode;
    }

    public final void setMotorCode(int i) {
        this.motorCode = i;
    }

    @Nullable
    public final TempStatus getInTempStatus() {
        return this.inTempStatus;
    }

    public final void setInTempStatus(@Nullable TempStatus tempStatus) {
        this.inTempStatus = tempStatus;
    }

    @Nullable
    public final TempStatus getOutTempStatus() {
        return this.outTempStatus;
    }

    public final void setOutTempStatus(@Nullable TempStatus tempStatus) {
        this.outTempStatus = tempStatus;
    }

    @Nullable
    public final AtmosStatus getAtmosStatus() {
        return this.atmosStatus;
    }

    public final void setAtmosStatus(@Nullable AtmosStatus atmosStatus) {
        this.atmosStatus = atmosStatus;
    }

    @Nullable
    public final SensorStatus getMpuStatus() {
        return this.mpuStatus;
    }

    public final void setMpuStatus(@Nullable SensorStatus sensorStatus) {
        this.mpuStatus = sensorStatus;
    }

    @Nullable
    public final SensorStatus getWaterStatus() {
        return this.waterStatus;
    }

    public final void setWaterStatus(@Nullable SensorStatus sensorStatus) {
        this.waterStatus = sensorStatus;
    }

    @Nullable
    public final TecStatus getTecStatus() {
        return this.tecStatus;
    }

    public final void setTecStatus(@Nullable TecStatus tecStatus) {
        this.tecStatus = tecStatus;
    }

    @Nullable
    public final Boolean getLedStatus() {
        return this.ledStatus;
    }

    public final void setLedStatus(@Nullable Boolean bool) {
        this.ledStatus = bool;
    }

    @Nullable
    public final Boolean getMotorPowerWarning() {
        return this.motorPowerWarning;
    }

    public final void setMotorPowerWarning(@Nullable Boolean bool) {
        this.motorPowerWarning = bool;
    }

    @Nullable
    public final Boolean getZBarLeftFrontWarning() {
        return this.zBarLeftFrontWarning;
    }

    public final void setZBarLeftFrontWarning(@Nullable Boolean bool) {
        this.zBarLeftFrontWarning = bool;
    }

    @Nullable
    public final Boolean getZBarLeftBackWarning() {
        return this.zBarLeftBackWarning;
    }

    public final void setZBarLeftBackWarning(@Nullable Boolean bool) {
        this.zBarLeftBackWarning = bool;
    }

    @Nullable
    public final Boolean getZBarRightFrontWarning() {
        return this.zBarRightFrontWarning;
    }

    public final void setZBarRightFrontWarning(@Nullable Boolean bool) {
        this.zBarRightFrontWarning = bool;
    }

    @Nullable
    public final Boolean getZBarRightBackWarning() {
        return this.zBarRightBackWarning;
    }

    public final void setZBarRightBackWarning(@Nullable Boolean bool) {
        this.zBarRightBackWarning = bool;
    }

    @NotNull
    public String toString() {
        return "AutelNestInfo(powerStatusInfo=" + this.powerStatusInfo + ", autoMode=" + this.autoMode + ", chargeMode=" + this.chargeMode + ", batteryStatusInfo=" + this.batteryStatusInfo + ", chargeInfoA=" + this.chargeInfoA + ", chargeInfoB=" + this.chargeInfoB + ", backupBatteryStatus=" + this.backupBatteryStatus + ", motorCommandStatus=" + this.motorCommandStatus + ", motorCode=" + this.motorCode + ", inTempStatus=" + this.inTempStatus + ", outTempStatus=" + this.outTempStatus + ", atmosStatus=" + this.atmosStatus + ", mpuStatus=" + this.mpuStatus + ", waterStatus=" + this.waterStatus + ", tecStatus=" + this.tecStatus + ",  ledStatus=" + this.ledStatus + ", motorPowerWarning=" + this.motorPowerWarning + ", zBarLeftFrontWarning=" + this.zBarLeftFrontWarning + ", zBarLeftBackWarning=" + this.zBarLeftBackWarning + ", zBarRightFrontWarning=" + this.zBarRightFrontWarning + ", zBarRightBackWarning=" + this.zBarRightBackWarning + ")";
    }

    @Nullable
    public final PowerStatusInfo component1() {
        return this.powerStatusInfo;
    }

    @Nullable
    public final AutoModeEnum component2() {
        return this.autoMode;
    }

    @Nullable
    public final ChargeModeEnum component3() {
        return this.chargeMode;
    }

    @Nullable
    public final BatteryStatusInfo component4() {
        return this.batteryStatusInfo;
    }

    @Nullable
    public final ChargeInfo component5() {
        return this.chargeInfoA;
    }

    @Nullable
    public final ChargeInfo component6() {
        return this.chargeInfoB;
    }

    @Nullable
    public final BackupBatteryStatusInfo component7() {
        return this.backupBatteryStatus;
    }

    @Nullable
    public final MotorCommandStatus component8() {
        return this.motorCommandStatus;
    }

    public final int component9() {
        return this.motorCode;
    }

    @Nullable
    public final TempStatus component10() {
        return this.inTempStatus;
    }

    @Nullable
    public final TempStatus component11() {
        return this.outTempStatus;
    }

    @Nullable
    public final AtmosStatus component12() {
        return this.atmosStatus;
    }

    @Nullable
    public final SensorStatus component13() {
        return this.mpuStatus;
    }

    @Nullable
    public final SensorStatus component14() {
        return this.waterStatus;
    }

    @Nullable
    public final TecStatus component15() {
        return this.tecStatus;
    }

    @Nullable
    public final Boolean component16() {
        return this.ledStatus;
    }

    @Nullable
    public final Boolean component17() {
        return this.motorPowerWarning;
    }

    @Nullable
    public final Boolean component18() {
        return this.zBarLeftFrontWarning;
    }

    @Nullable
    public final Boolean component19() {
        return this.zBarLeftBackWarning;
    }

    @Nullable
    public final Boolean component20() {
        return this.zBarRightFrontWarning;
    }

    @Nullable
    public final Boolean component21() {
        return this.zBarRightBackWarning;
    }

    @NotNull
    public final AutelNestInfo copy(@Nullable PowerStatusInfo powerStatusInfo, @Nullable AutoModeEnum autoModeEnum, @Nullable ChargeModeEnum chargeModeEnum, @Nullable BatteryStatusInfo batteryStatusInfo, @Nullable ChargeInfo chargeInfo, @Nullable ChargeInfo chargeInfo2, @Nullable BackupBatteryStatusInfo backupBatteryStatusInfo, @Nullable MotorCommandStatus motorCommandStatus, int i, @Nullable TempStatus tempStatus, @Nullable TempStatus tempStatus2, @Nullable AtmosStatus atmosStatus, @Nullable SensorStatus sensorStatus, @Nullable SensorStatus sensorStatus2, @Nullable TecStatus tecStatus, @Nullable Boolean bool, @Nullable Boolean bool2, @Nullable Boolean bool3, @Nullable Boolean bool4, @Nullable Boolean bool5, @Nullable Boolean bool6) {
        return new AutelNestInfo(powerStatusInfo, autoModeEnum, chargeModeEnum, batteryStatusInfo, chargeInfo, chargeInfo2, backupBatteryStatusInfo, motorCommandStatus, i, tempStatus, tempStatus2, atmosStatus, sensorStatus, sensorStatus2, tecStatus, bool, bool2, bool3, bool4, bool5, bool6);
    }

    public int hashCode() {
        PowerStatusInfo powerStatusInfo = this.powerStatusInfo;
        int iHashCode = (powerStatusInfo == null ? 0 : powerStatusInfo.hashCode()) * 31;
        AutoModeEnum autoModeEnum = this.autoMode;
        int iHashCode2 = (iHashCode + (autoModeEnum == null ? 0 : autoModeEnum.hashCode())) * 31;
        ChargeModeEnum chargeModeEnum = this.chargeMode;
        int iHashCode3 = (iHashCode2 + (chargeModeEnum == null ? 0 : chargeModeEnum.hashCode())) * 31;
        BatteryStatusInfo batteryStatusInfo = this.batteryStatusInfo;
        int iHashCode4 = (iHashCode3 + (batteryStatusInfo == null ? 0 : batteryStatusInfo.hashCode())) * 31;
        ChargeInfo chargeInfo = this.chargeInfoA;
        int iHashCode5 = (iHashCode4 + (chargeInfo == null ? 0 : chargeInfo.hashCode())) * 31;
        ChargeInfo chargeInfo2 = this.chargeInfoB;
        int iHashCode6 = (iHashCode5 + (chargeInfo2 == null ? 0 : chargeInfo2.hashCode())) * 31;
        BackupBatteryStatusInfo backupBatteryStatusInfo = this.backupBatteryStatus;
        int iHashCode7 = (iHashCode6 + (backupBatteryStatusInfo == null ? 0 : backupBatteryStatusInfo.hashCode())) * 31;
        MotorCommandStatus motorCommandStatus = this.motorCommandStatus;
        int iA = r0.a(this.motorCode, (iHashCode7 + (motorCommandStatus == null ? 0 : motorCommandStatus.hashCode())) * 31, 31);
        TempStatus tempStatus = this.inTempStatus;
        int iHashCode8 = (iA + (tempStatus == null ? 0 : tempStatus.hashCode())) * 31;
        TempStatus tempStatus2 = this.outTempStatus;
        int iHashCode9 = (iHashCode8 + (tempStatus2 == null ? 0 : tempStatus2.hashCode())) * 31;
        AtmosStatus atmosStatus = this.atmosStatus;
        int iHashCode10 = (iHashCode9 + (atmosStatus == null ? 0 : atmosStatus.hashCode())) * 31;
        SensorStatus sensorStatus = this.mpuStatus;
        int iHashCode11 = (iHashCode10 + (sensorStatus == null ? 0 : sensorStatus.hashCode())) * 31;
        SensorStatus sensorStatus2 = this.waterStatus;
        int iHashCode12 = (iHashCode11 + (sensorStatus2 == null ? 0 : sensorStatus2.hashCode())) * 31;
        TecStatus tecStatus = this.tecStatus;
        int iHashCode13 = (iHashCode12 + (tecStatus == null ? 0 : tecStatus.hashCode())) * 31;
        Boolean bool = this.ledStatus;
        int iHashCode14 = (iHashCode13 + (bool == null ? 0 : bool.hashCode())) * 31;
        Boolean bool2 = this.motorPowerWarning;
        int iHashCode15 = (iHashCode14 + (bool2 == null ? 0 : bool2.hashCode())) * 31;
        Boolean bool3 = this.zBarLeftFrontWarning;
        int iHashCode16 = (iHashCode15 + (bool3 == null ? 0 : bool3.hashCode())) * 31;
        Boolean bool4 = this.zBarLeftBackWarning;
        int iHashCode17 = (iHashCode16 + (bool4 == null ? 0 : bool4.hashCode())) * 31;
        Boolean bool5 = this.zBarRightFrontWarning;
        int iHashCode18 = (iHashCode17 + (bool5 == null ? 0 : bool5.hashCode())) * 31;
        Boolean bool6 = this.zBarRightBackWarning;
        return iHashCode18 + (bool6 == null ? 0 : bool6.hashCode());
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AutelNestInfo)) {
            return false;
        }
        AutelNestInfo autelNestInfo = (AutelNestInfo) obj;
        return Intrinsics.areEqual(this.powerStatusInfo, autelNestInfo.powerStatusInfo) && this.autoMode == autelNestInfo.autoMode && this.chargeMode == autelNestInfo.chargeMode && Intrinsics.areEqual(this.batteryStatusInfo, autelNestInfo.batteryStatusInfo) && Intrinsics.areEqual(this.chargeInfoA, autelNestInfo.chargeInfoA) && Intrinsics.areEqual(this.chargeInfoB, autelNestInfo.chargeInfoB) && Intrinsics.areEqual(this.backupBatteryStatus, autelNestInfo.backupBatteryStatus) && Intrinsics.areEqual(this.motorCommandStatus, autelNestInfo.motorCommandStatus) && this.motorCode == autelNestInfo.motorCode && Intrinsics.areEqual(this.inTempStatus, autelNestInfo.inTempStatus) && Intrinsics.areEqual(this.outTempStatus, autelNestInfo.outTempStatus) && Intrinsics.areEqual(this.atmosStatus, autelNestInfo.atmosStatus) && Intrinsics.areEqual(this.mpuStatus, autelNestInfo.mpuStatus) && Intrinsics.areEqual(this.waterStatus, autelNestInfo.waterStatus) && Intrinsics.areEqual(this.tecStatus, autelNestInfo.tecStatus) && Intrinsics.areEqual(this.ledStatus, autelNestInfo.ledStatus) && Intrinsics.areEqual(this.motorPowerWarning, autelNestInfo.motorPowerWarning) && Intrinsics.areEqual(this.zBarLeftFrontWarning, autelNestInfo.zBarLeftFrontWarning) && Intrinsics.areEqual(this.zBarLeftBackWarning, autelNestInfo.zBarLeftBackWarning) && Intrinsics.areEqual(this.zBarRightFrontWarning, autelNestInfo.zBarRightFrontWarning) && Intrinsics.areEqual(this.zBarRightBackWarning, autelNestInfo.zBarRightBackWarning);
    }
}
