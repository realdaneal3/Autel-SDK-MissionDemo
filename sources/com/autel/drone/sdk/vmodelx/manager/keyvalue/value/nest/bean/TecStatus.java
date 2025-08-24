package com.autel.drone.sdk.vmodelx.manager.keyvalue.value.nest.bean;

import autel.protocol.MessageTypeOuterClass;
import com.autel.base.proguard.r0;
import io.netty.buffer.AbstractByteBufAllocator;
import io.netty.channel.internal.ChannelUtils;
import io.netty.handler.codec.compression.Lz4Constants;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv = {1, 5, 1}, k = 1, xi = 48, d1 = {"�� \n\u0002\u0018\u0002\n\u0002\u0010��\n��\n\u0002\u0010\b\n\u0002\bx\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n��\b\u0086\b\u0018��2\u00020\u0001B§\u0002\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0003\u0012\b\b\u0002\u0010\b\u001a\u00020\u0003\u0012\b\b\u0002\u0010\t\u001a\u00020\u0003\u0012\b\b\u0002\u0010\n\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u000b\u001a\u00020\u0003\u0012\b\b\u0002\u0010\f\u001a\u00020\u0003\u0012\b\b\u0002\u0010\r\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u000e\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u000f\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0010\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0011\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0012\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0013\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0014\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0015\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0016\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0017\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0018\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0019\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u001a\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u001b\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u001c\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u001d\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u001e\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u001f\u001a\u00020\u0003¢\u0006\u0002\u0010 J\t\u0010]\u001a\u00020\u0003HÆ\u0003J\t\u0010^\u001a\u00020\u0003HÆ\u0003J\t\u0010_\u001a\u00020\u0003HÆ\u0003J\t\u0010`\u001a\u00020\u0003HÆ\u0003J\t\u0010a\u001a\u00020\u0003HÆ\u0003J\t\u0010b\u001a\u00020\u0003HÆ\u0003J\t\u0010c\u001a\u00020\u0003HÆ\u0003J\t\u0010d\u001a\u00020\u0003HÆ\u0003J\t\u0010e\u001a\u00020\u0003HÆ\u0003J\t\u0010f\u001a\u00020\u0003HÆ\u0003J\t\u0010g\u001a\u00020\u0003HÆ\u0003J\t\u0010h\u001a\u00020\u0003HÆ\u0003J\t\u0010i\u001a\u00020\u0003HÆ\u0003J\t\u0010j\u001a\u00020\u0003HÆ\u0003J\t\u0010k\u001a\u00020\u0003HÆ\u0003J\t\u0010l\u001a\u00020\u0003HÆ\u0003J\t\u0010m\u001a\u00020\u0003HÆ\u0003J\t\u0010n\u001a\u00020\u0003HÆ\u0003J\t\u0010o\u001a\u00020\u0003HÆ\u0003J\t\u0010p\u001a\u00020\u0003HÆ\u0003J\t\u0010q\u001a\u00020\u0003HÆ\u0003J\t\u0010r\u001a\u00020\u0003HÆ\u0003J\t\u0010s\u001a\u00020\u0003HÆ\u0003J\t\u0010t\u001a\u00020\u0003HÆ\u0003J\t\u0010u\u001a\u00020\u0003HÆ\u0003J\t\u0010v\u001a\u00020\u0003HÆ\u0003J\t\u0010w\u001a\u00020\u0003HÆ\u0003J\t\u0010x\u001a\u00020\u0003HÆ\u0003J\t\u0010y\u001a\u00020\u0003HÆ\u0003J«\u0002\u0010z\u001a\u00020��2\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\u00032\b\b\u0002\u0010\t\u001a\u00020\u00032\b\b\u0002\u0010\n\u001a\u00020\u00032\b\b\u0002\u0010\u000b\u001a\u00020\u00032\b\b\u0002\u0010\f\u001a\u00020\u00032\b\b\u0002\u0010\r\u001a\u00020\u00032\b\b\u0002\u0010\u000e\u001a\u00020\u00032\b\b\u0002\u0010\u000f\u001a\u00020\u00032\b\b\u0002\u0010\u0010\u001a\u00020\u00032\b\b\u0002\u0010\u0011\u001a\u00020\u00032\b\b\u0002\u0010\u0012\u001a\u00020\u00032\b\b\u0002\u0010\u0013\u001a\u00020\u00032\b\b\u0002\u0010\u0014\u001a\u00020\u00032\b\b\u0002\u0010\u0015\u001a\u00020\u00032\b\b\u0002\u0010\u0016\u001a\u00020\u00032\b\b\u0002\u0010\u0017\u001a\u00020\u00032\b\b\u0002\u0010\u0018\u001a\u00020\u00032\b\b\u0002\u0010\u0019\u001a\u00020\u00032\b\b\u0002\u0010\u001a\u001a\u00020\u00032\b\b\u0002\u0010\u001b\u001a\u00020\u00032\b\b\u0002\u0010\u001c\u001a\u00020\u00032\b\b\u0002\u0010\u001d\u001a\u00020\u00032\b\b\u0002\u0010\u001e\u001a\u00020\u00032\b\b\u0002\u0010\u001f\u001a\u00020\u0003HÆ\u0001J\u0013\u0010{\u001a\u00020|2\b\u0010}\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010~\u001a\u00020\u0003HÖ\u0001J\n\u0010\u007f\u001a\u00030\u0080\u0001HÖ\u0001R\u001a\u0010\u0012\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\b!\u0010\"\"\u0004\b#\u0010$R\u001a\u0010\u0010\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\b%\u0010\"\"\u0004\b&\u0010$R\u001a\u0010\u0019\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\b'\u0010\"\"\u0004\b(\u0010$R\u001a\u0010\u0004\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\b)\u0010\"\"\u0004\b*\u0010$R\u001a\u0010\f\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\b+\u0010\"\"\u0004\b,\u0010$R\u001a\u0010\u0016\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\b-\u0010\"\"\u0004\b.\u0010$R\u001a\u0010\u0014\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\b/\u0010\"\"\u0004\b0\u0010$R\u001a\u0010\b\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\b1\u0010\"\"\u0004\b2\u0010$R\u001a\u0010\u0017\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\b3\u0010\"\"\u0004\b4\u0010$R\u001a\u0010\u0011\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\b5\u0010\"\"\u0004\b6\u0010$R\u001a\u0010\u0018\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\b7\u0010\"\"\u0004\b8\u0010$R\u001a\u0010\u0013\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\b9\u0010\"\"\u0004\b:\u0010$R\u001a\u0010\u001f\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\b;\u0010\"\"\u0004\b<\u0010$R\u001a\u0010\u000f\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\b=\u0010\"\"\u0004\b>\u0010$R\u001a\u0010\u0007\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\b?\u0010\"\"\u0004\b@\u0010$R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\bA\u0010\"\"\u0004\bB\u0010$R\u001a\u0010\r\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\bC\u0010\"\"\u0004\bD\u0010$R\u001a\u0010\u000b\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\bE\u0010\"\"\u0004\bF\u0010$R\u001a\u0010\u000e\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\bG\u0010\"\"\u0004\bH\u0010$R\u001a\u0010\u0015\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\bI\u0010\"\"\u0004\bJ\u0010$R\u001a\u0010\u0006\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\bK\u0010\"\"\u0004\bL\u0010$R\u001a\u0010\t\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\bM\u0010\"\"\u0004\bN\u0010$R\u001a\u0010\n\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\bO\u0010\"\"\u0004\bP\u0010$R\u001a\u0010\u001a\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\bQ\u0010\"\"\u0004\bR\u0010$R\u001a\u0010\u001b\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\bS\u0010\"\"\u0004\bT\u0010$R\u001a\u0010\u001c\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\bU\u0010\"\"\u0004\bV\u0010$R\u001a\u0010\u001d\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\bW\u0010\"\"\u0004\bX\u0010$R\u001a\u0010\u001e\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\bY\u0010\"\"\u0004\bZ\u0010$R\u001a\u0010\u0005\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\b[\u0010\"\"\u0004\b\\\u0010$¨\u0006\u0081\u0001"}, d2 = {"Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/nest/bean/TecStatus;", "", "err_code", "", "alert_code", "work_sta", "ifan_sta", "efan_sta", "cmp_sta", "iw_temp", "pump_sta", "ext_temp", "cds_temp", "evat_temp", "ifan_rpm", "efan_rpm", "ac_in_vol", "dc_in_vol", "ac_current", "dev_runtime", "cmp_runtime", "ifan_runtime", "cmp_run_cnt", "dc_current", "dc_watt", "ac_watt", "srfgrt_cap", "tec1_base_current", "tec1_current", "tec2_base_current", "tec2_current", "duty", "(IIIIIIIIIIIIIIIIIIIIIIIIIIIII)V", "getAc_current", "()I", "setAc_current", "(I)V", "getAc_in_vol", "setAc_in_vol", "getAc_watt", "setAc_watt", "getAlert_code", "setAlert_code", "getCds_temp", "setCds_temp", "getCmp_run_cnt", "setCmp_run_cnt", "getCmp_runtime", "setCmp_runtime", "getCmp_sta", "setCmp_sta", "getDc_current", "setDc_current", "getDc_in_vol", "setDc_in_vol", "getDc_watt", "setDc_watt", "getDev_runtime", "setDev_runtime", "getDuty", "setDuty", "getEfan_rpm", "setEfan_rpm", "getEfan_sta", "setEfan_sta", "getErr_code", "setErr_code", "getEvat_temp", "setEvat_temp", "getExt_temp", "setExt_temp", "getIfan_rpm", "setIfan_rpm", "getIfan_runtime", "setIfan_runtime", "getIfan_sta", "setIfan_sta", "getIw_temp", "setIw_temp", "getPump_sta", "setPump_sta", "getSrfgrt_cap", "setSrfgrt_cap", "getTec1_base_current", "setTec1_base_current", "getTec1_current", "setTec1_current", "getTec2_base_current", "setTec2_base_current", "getTec2_current", "setTec2_current", "getWork_sta", "setWork_sta", "component1", "component10", "component11", "component12", "component13", "component14", "component15", "component16", "component17", "component18", "component19", "component2", "component20", "component21", "component22", "component23", "component24", "component25", "component26", "component27", "component28", "component29", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "equals", "", "other", "hashCode", "toString", "", "expose_release"})
/* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/vmodelx/manager/keyvalue/value/nest/bean/TecStatus.class */
public final class TecStatus {
    private int err_code;
    private int alert_code;
    private int work_sta;
    private int ifan_sta;
    private int efan_sta;
    private int cmp_sta;
    private int iw_temp;
    private int pump_sta;
    private int ext_temp;
    private int cds_temp;
    private int evat_temp;
    private int ifan_rpm;
    private int efan_rpm;
    private int ac_in_vol;
    private int dc_in_vol;
    private int ac_current;
    private int dev_runtime;
    private int cmp_runtime;
    private int ifan_runtime;
    private int cmp_run_cnt;
    private int dc_current;
    private int dc_watt;
    private int ac_watt;
    private int srfgrt_cap;
    private int tec1_base_current;
    private int tec1_current;
    private int tec2_base_current;
    private int tec2_current;
    private int duty;

    public TecStatus(int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8, int i9, int i10, int i11, int i12, int i13, int i14, int i15, int i16, int i17, int i18, int i19, int i20, int i21, int i22, int i23, int i24, int i25, int i26, int i27, int i28, int i29) {
        this.err_code = i;
        this.alert_code = i2;
        this.work_sta = i3;
        this.ifan_sta = i4;
        this.efan_sta = i5;
        this.cmp_sta = i6;
        this.iw_temp = i7;
        this.pump_sta = i8;
        this.ext_temp = i9;
        this.cds_temp = i10;
        this.evat_temp = i11;
        this.ifan_rpm = i12;
        this.efan_rpm = i13;
        this.ac_in_vol = i14;
        this.dc_in_vol = i15;
        this.ac_current = i16;
        this.dev_runtime = i17;
        this.cmp_runtime = i18;
        this.ifan_runtime = i19;
        this.cmp_run_cnt = i20;
        this.dc_current = i21;
        this.dc_watt = i22;
        this.ac_watt = i23;
        this.srfgrt_cap = i24;
        this.tec1_base_current = i25;
        this.tec1_current = i26;
        this.tec2_base_current = i27;
        this.tec2_current = i28;
        this.duty = i29;
    }

    public /* synthetic */ TecStatus(int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8, int i9, int i10, int i11, int i12, int i13, int i14, int i15, int i16, int i17, int i18, int i19, int i20, int i21, int i22, int i23, int i24, int i25, int i26, int i27, int i28, int i29, int i30, DefaultConstructorMarker defaultConstructorMarker) {
        this((i30 & 1) != 0 ? 0 : i, (i30 & 2) != 0 ? 0 : i2, (i30 & 4) != 0 ? 0 : i3, (i30 & 8) != 0 ? 0 : i4, (i30 & 16) != 0 ? 0 : i5, (i30 & 32) != 0 ? 0 : i6, (i30 & 64) != 0 ? 0 : i7, (i30 & 128) != 0 ? 0 : i8, (i30 & 256) != 0 ? 0 : i9, (i30 & 512) != 0 ? 0 : i10, (i30 & 1024) != 0 ? 0 : i11, (i30 & 2048) != 0 ? 0 : i12, (i30 & ChannelUtils.MAX_BYTES_PER_GATHERING_WRITE_ATTEMPTED_LOW_THRESHOLD) != 0 ? 0 : i13, (i30 & 8192) != 0 ? 0 : i14, (i30 & 16384) != 0 ? 0 : i15, (i30 & 32768) != 0 ? 0 : i16, (i30 & 65536) != 0 ? 0 : i17, (i30 & MessageTypeOuterClass.MessageType.CAMERA_REBOOT_MSG_VALUE) != 0 ? 0 : i18, (i30 & 262144) != 0 ? 0 : i19, (i30 & MessageTypeOuterClass.MessageType.GIMBAL_HEART_BEAT_MSG_VALUE) != 0 ? 0 : i20, (i30 & 1048576) != 0 ? 0 : i21, (i30 & 2097152) != 0 ? 0 : i22, (i30 & AbstractByteBufAllocator.CALCULATE_THRESHOLD) != 0 ? 0 : i23, (i30 & 8388608) != 0 ? 0 : i24, (i30 & 16777216) != 0 ? 0 : i25, (i30 & Lz4Constants.MAX_BLOCK_SIZE) != 0 ? 0 : i26, (i30 & 67108864) != 0 ? 0 : i27, (i30 & 134217728) != 0 ? 0 : i28, (i30 & 268435456) != 0 ? 0 : i29);
    }

    public static /* synthetic */ TecStatus copy$default(TecStatus tecStatus, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8, int i9, int i10, int i11, int i12, int i13, int i14, int i15, int i16, int i17, int i18, int i19, int i20, int i21, int i22, int i23, int i24, int i25, int i26, int i27, int i28, int i29, int i30, Object obj) {
        if ((i30 & 1) != 0) {
            i = tecStatus.err_code;
        }
        if ((i30 & 2) != 0) {
            i2 = tecStatus.alert_code;
        }
        if ((i30 & 4) != 0) {
            i3 = tecStatus.work_sta;
        }
        if ((i30 & 8) != 0) {
            i4 = tecStatus.ifan_sta;
        }
        if ((i30 & 16) != 0) {
            i5 = tecStatus.efan_sta;
        }
        if ((i30 & 32) != 0) {
            i6 = tecStatus.cmp_sta;
        }
        if ((i30 & 64) != 0) {
            i7 = tecStatus.iw_temp;
        }
        if ((i30 & 128) != 0) {
            i8 = tecStatus.pump_sta;
        }
        if ((i30 & 256) != 0) {
            i9 = tecStatus.ext_temp;
        }
        if ((i30 & 512) != 0) {
            i10 = tecStatus.cds_temp;
        }
        if ((i30 & 1024) != 0) {
            i11 = tecStatus.evat_temp;
        }
        if ((i30 & 2048) != 0) {
            i12 = tecStatus.ifan_rpm;
        }
        if ((i30 & ChannelUtils.MAX_BYTES_PER_GATHERING_WRITE_ATTEMPTED_LOW_THRESHOLD) != 0) {
            i13 = tecStatus.efan_rpm;
        }
        if ((i30 & 8192) != 0) {
            i14 = tecStatus.ac_in_vol;
        }
        if ((i30 & 16384) != 0) {
            i15 = tecStatus.dc_in_vol;
        }
        if ((i30 & 32768) != 0) {
            i16 = tecStatus.ac_current;
        }
        if ((i30 & 65536) != 0) {
            i17 = tecStatus.dev_runtime;
        }
        if ((i30 & MessageTypeOuterClass.MessageType.CAMERA_REBOOT_MSG_VALUE) != 0) {
            i18 = tecStatus.cmp_runtime;
        }
        if ((i30 & 262144) != 0) {
            i19 = tecStatus.ifan_runtime;
        }
        if ((i30 & MessageTypeOuterClass.MessageType.GIMBAL_HEART_BEAT_MSG_VALUE) != 0) {
            i20 = tecStatus.cmp_run_cnt;
        }
        if ((i30 & 1048576) != 0) {
            i21 = tecStatus.dc_current;
        }
        if ((i30 & 2097152) != 0) {
            i22 = tecStatus.dc_watt;
        }
        if ((i30 & AbstractByteBufAllocator.CALCULATE_THRESHOLD) != 0) {
            i23 = tecStatus.ac_watt;
        }
        if ((i30 & 8388608) != 0) {
            i24 = tecStatus.srfgrt_cap;
        }
        if ((i30 & 16777216) != 0) {
            i25 = tecStatus.tec1_base_current;
        }
        if ((i30 & Lz4Constants.MAX_BLOCK_SIZE) != 0) {
            i26 = tecStatus.tec1_current;
        }
        if ((i30 & 67108864) != 0) {
            i27 = tecStatus.tec2_base_current;
        }
        if ((i30 & 134217728) != 0) {
            i28 = tecStatus.tec2_current;
        }
        if ((i30 & 268435456) != 0) {
            i29 = tecStatus.duty;
        }
        return tecStatus.copy(i, i2, i3, i4, i5, i6, i7, i8, i9, i10, i11, i12, i13, i14, i15, i16, i17, i18, i19, i20, i21, i22, i23, i24, i25, i26, i27, i28, i29);
    }

    public TecStatus() {
        this(0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 536870911, null);
    }

    public final int getErr_code() {
        return this.err_code;
    }

    public final void setErr_code(int i) {
        this.err_code = i;
    }

    public final int getAlert_code() {
        return this.alert_code;
    }

    public final void setAlert_code(int i) {
        this.alert_code = i;
    }

    public final int getWork_sta() {
        return this.work_sta;
    }

    public final void setWork_sta(int i) {
        this.work_sta = i;
    }

    public final int getIfan_sta() {
        return this.ifan_sta;
    }

    public final void setIfan_sta(int i) {
        this.ifan_sta = i;
    }

    public final int getEfan_sta() {
        return this.efan_sta;
    }

    public final void setEfan_sta(int i) {
        this.efan_sta = i;
    }

    public final int getCmp_sta() {
        return this.cmp_sta;
    }

    public final void setCmp_sta(int i) {
        this.cmp_sta = i;
    }

    public final int getIw_temp() {
        return this.iw_temp;
    }

    public final void setIw_temp(int i) {
        this.iw_temp = i;
    }

    public final int getPump_sta() {
        return this.pump_sta;
    }

    public final void setPump_sta(int i) {
        this.pump_sta = i;
    }

    public final int getExt_temp() {
        return this.ext_temp;
    }

    public final void setExt_temp(int i) {
        this.ext_temp = i;
    }

    public final int getCds_temp() {
        return this.cds_temp;
    }

    public final void setCds_temp(int i) {
        this.cds_temp = i;
    }

    public final int getEvat_temp() {
        return this.evat_temp;
    }

    public final void setEvat_temp(int i) {
        this.evat_temp = i;
    }

    public final int getIfan_rpm() {
        return this.ifan_rpm;
    }

    public final void setIfan_rpm(int i) {
        this.ifan_rpm = i;
    }

    public final int getEfan_rpm() {
        return this.efan_rpm;
    }

    public final void setEfan_rpm(int i) {
        this.efan_rpm = i;
    }

    public final int getAc_in_vol() {
        return this.ac_in_vol;
    }

    public final void setAc_in_vol(int i) {
        this.ac_in_vol = i;
    }

    public final int getDc_in_vol() {
        return this.dc_in_vol;
    }

    public final void setDc_in_vol(int i) {
        this.dc_in_vol = i;
    }

    public final int getAc_current() {
        return this.ac_current;
    }

    public final void setAc_current(int i) {
        this.ac_current = i;
    }

    public final int getDev_runtime() {
        return this.dev_runtime;
    }

    public final void setDev_runtime(int i) {
        this.dev_runtime = i;
    }

    public final int getCmp_runtime() {
        return this.cmp_runtime;
    }

    public final void setCmp_runtime(int i) {
        this.cmp_runtime = i;
    }

    public final int getIfan_runtime() {
        return this.ifan_runtime;
    }

    public final void setIfan_runtime(int i) {
        this.ifan_runtime = i;
    }

    public final int getCmp_run_cnt() {
        return this.cmp_run_cnt;
    }

    public final void setCmp_run_cnt(int i) {
        this.cmp_run_cnt = i;
    }

    public final int getDc_current() {
        return this.dc_current;
    }

    public final void setDc_current(int i) {
        this.dc_current = i;
    }

    public final int getDc_watt() {
        return this.dc_watt;
    }

    public final void setDc_watt(int i) {
        this.dc_watt = i;
    }

    public final int getAc_watt() {
        return this.ac_watt;
    }

    public final void setAc_watt(int i) {
        this.ac_watt = i;
    }

    public final int getSrfgrt_cap() {
        return this.srfgrt_cap;
    }

    public final void setSrfgrt_cap(int i) {
        this.srfgrt_cap = i;
    }

    public final int getTec1_base_current() {
        return this.tec1_base_current;
    }

    public final void setTec1_base_current(int i) {
        this.tec1_base_current = i;
    }

    public final int getTec1_current() {
        return this.tec1_current;
    }

    public final void setTec1_current(int i) {
        this.tec1_current = i;
    }

    public final int getTec2_base_current() {
        return this.tec2_base_current;
    }

    public final void setTec2_base_current(int i) {
        this.tec2_base_current = i;
    }

    public final int getTec2_current() {
        return this.tec2_current;
    }

    public final void setTec2_current(int i) {
        this.tec2_current = i;
    }

    public final int getDuty() {
        return this.duty;
    }

    public final void setDuty(int i) {
        this.duty = i;
    }

    public final int component1() {
        return this.err_code;
    }

    public final int component2() {
        return this.alert_code;
    }

    public final int component3() {
        return this.work_sta;
    }

    public final int component4() {
        return this.ifan_sta;
    }

    public final int component5() {
        return this.efan_sta;
    }

    public final int component6() {
        return this.cmp_sta;
    }

    public final int component7() {
        return this.iw_temp;
    }

    public final int component8() {
        return this.pump_sta;
    }

    public final int component9() {
        return this.ext_temp;
    }

    public final int component10() {
        return this.cds_temp;
    }

    public final int component11() {
        return this.evat_temp;
    }

    public final int component12() {
        return this.ifan_rpm;
    }

    public final int component13() {
        return this.efan_rpm;
    }

    public final int component14() {
        return this.ac_in_vol;
    }

    public final int component15() {
        return this.dc_in_vol;
    }

    public final int component16() {
        return this.ac_current;
    }

    public final int component17() {
        return this.dev_runtime;
    }

    public final int component18() {
        return this.cmp_runtime;
    }

    public final int component19() {
        return this.ifan_runtime;
    }

    public final int component20() {
        return this.cmp_run_cnt;
    }

    public final int component21() {
        return this.dc_current;
    }

    public final int component22() {
        return this.dc_watt;
    }

    public final int component23() {
        return this.ac_watt;
    }

    public final int component24() {
        return this.srfgrt_cap;
    }

    public final int component25() {
        return this.tec1_base_current;
    }

    public final int component26() {
        return this.tec1_current;
    }

    public final int component27() {
        return this.tec2_base_current;
    }

    public final int component28() {
        return this.tec2_current;
    }

    public final int component29() {
        return this.duty;
    }

    @NotNull
    public final TecStatus copy(int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8, int i9, int i10, int i11, int i12, int i13, int i14, int i15, int i16, int i17, int i18, int i19, int i20, int i21, int i22, int i23, int i24, int i25, int i26, int i27, int i28, int i29) {
        return new TecStatus(i, i2, i3, i4, i5, i6, i7, i8, i9, i10, i11, i12, i13, i14, i15, i16, i17, i18, i19, i20, i21, i22, i23, i24, i25, i26, i27, i28, i29);
    }

    @NotNull
    public String toString() {
        return "TecStatus(err_code=" + this.err_code + ", alert_code=" + this.alert_code + ", work_sta=" + this.work_sta + ", ifan_sta=" + this.ifan_sta + ", efan_sta=" + this.efan_sta + ", cmp_sta=" + this.cmp_sta + ", iw_temp=" + this.iw_temp + ", pump_sta=" + this.pump_sta + ", ext_temp=" + this.ext_temp + ", cds_temp=" + this.cds_temp + ", evat_temp=" + this.evat_temp + ", ifan_rpm=" + this.ifan_rpm + ", efan_rpm=" + this.efan_rpm + ", ac_in_vol=" + this.ac_in_vol + ", dc_in_vol=" + this.dc_in_vol + ", ac_current=" + this.ac_current + ", dev_runtime=" + this.dev_runtime + ", cmp_runtime=" + this.cmp_runtime + ", ifan_runtime=" + this.ifan_runtime + ", cmp_run_cnt=" + this.cmp_run_cnt + ", dc_current=" + this.dc_current + ", dc_watt=" + this.dc_watt + ", ac_watt=" + this.ac_watt + ", srfgrt_cap=" + this.srfgrt_cap + ", tec1_base_current=" + this.tec1_base_current + ", tec1_current=" + this.tec1_current + ", tec2_base_current=" + this.tec2_base_current + ", tec2_current=" + this.tec2_current + ", duty=" + this.duty + ")";
    }

    public int hashCode() {
        return Integer.hashCode(this.duty) + r0.a(this.tec2_current, r0.a(this.tec2_base_current, r0.a(this.tec1_current, r0.a(this.tec1_base_current, r0.a(this.srfgrt_cap, r0.a(this.ac_watt, r0.a(this.dc_watt, r0.a(this.dc_current, r0.a(this.cmp_run_cnt, r0.a(this.ifan_runtime, r0.a(this.cmp_runtime, r0.a(this.dev_runtime, r0.a(this.ac_current, r0.a(this.dc_in_vol, r0.a(this.ac_in_vol, r0.a(this.efan_rpm, r0.a(this.ifan_rpm, r0.a(this.evat_temp, r0.a(this.cds_temp, r0.a(this.ext_temp, r0.a(this.pump_sta, r0.a(this.iw_temp, r0.a(this.cmp_sta, r0.a(this.efan_sta, r0.a(this.ifan_sta, r0.a(this.work_sta, r0.a(this.alert_code, Integer.hashCode(this.err_code) * 31, 31), 31), 31), 31), 31), 31), 31), 31), 31), 31), 31), 31), 31), 31), 31), 31), 31), 31), 31), 31), 31), 31), 31), 31), 31), 31), 31);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof TecStatus)) {
            return false;
        }
        TecStatus tecStatus = (TecStatus) obj;
        return this.err_code == tecStatus.err_code && this.alert_code == tecStatus.alert_code && this.work_sta == tecStatus.work_sta && this.ifan_sta == tecStatus.ifan_sta && this.efan_sta == tecStatus.efan_sta && this.cmp_sta == tecStatus.cmp_sta && this.iw_temp == tecStatus.iw_temp && this.pump_sta == tecStatus.pump_sta && this.ext_temp == tecStatus.ext_temp && this.cds_temp == tecStatus.cds_temp && this.evat_temp == tecStatus.evat_temp && this.ifan_rpm == tecStatus.ifan_rpm && this.efan_rpm == tecStatus.efan_rpm && this.ac_in_vol == tecStatus.ac_in_vol && this.dc_in_vol == tecStatus.dc_in_vol && this.ac_current == tecStatus.ac_current && this.dev_runtime == tecStatus.dev_runtime && this.cmp_runtime == tecStatus.cmp_runtime && this.ifan_runtime == tecStatus.ifan_runtime && this.cmp_run_cnt == tecStatus.cmp_run_cnt && this.dc_current == tecStatus.dc_current && this.dc_watt == tecStatus.dc_watt && this.ac_watt == tecStatus.ac_watt && this.srfgrt_cap == tecStatus.srfgrt_cap && this.tec1_base_current == tecStatus.tec1_base_current && this.tec1_current == tecStatus.tec1_current && this.tec2_base_current == tecStatus.tec2_base_current && this.tec2_current == tecStatus.tec2_current && this.duty == tecStatus.duty;
    }
}
