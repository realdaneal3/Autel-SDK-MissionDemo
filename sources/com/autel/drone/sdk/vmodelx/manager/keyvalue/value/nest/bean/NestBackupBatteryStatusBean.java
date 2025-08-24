package com.autel.drone.sdk.vmodelx.manager.keyvalue.value.nest.bean;

import autel.protocol.MessageTypeOuterClass;
import com.autel.base.proguard.r0;
import io.netty.channel.internal.ChannelUtils;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv = {1, 5, 1}, k = 1, xi = 48, d1 = {"��(\n\u0002\u0018\u0002\n\u0002\u0010��\n��\n\u0002\u0010\b\n\u0002\b\u000e\n\u0002\u0010 \n\u0002\bD\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n��\b\u0086\b\u0018��2\u00020\u0001BÍ\u0001\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0003\u0012\b\b\u0002\u0010\b\u001a\u00020\u0003\u0012\b\b\u0002\u0010\t\u001a\u00020\u0003\u0012\b\b\u0002\u0010\n\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u000b\u001a\u00020\u0003\u0012\b\b\u0002\u0010\f\u001a\u00020\u0003\u0012\b\b\u0002\u0010\r\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u000e\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u000f\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0010\u001a\u00020\u0003\u0012\u0010\b\u0002\u0010\u0011\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0012\u0012\u0010\b\u0002\u0010\u0013\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0012\u0012\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u0016J\t\u0010B\u001a\u00020\u0003HÆ\u0003J\t\u0010C\u001a\u00020\u0003HÆ\u0003J\t\u0010D\u001a\u00020\u0003HÆ\u0003J\t\u0010E\u001a\u00020\u0003HÆ\u0003J\t\u0010F\u001a\u00020\u0003HÆ\u0003J\t\u0010G\u001a\u00020\u0003HÆ\u0003J\u0011\u0010H\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0012HÆ\u0003J\u0011\u0010I\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0012HÆ\u0003J\u0010\u0010J\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010*J\u0010\u0010K\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010*J\t\u0010L\u001a\u00020\u0003HÆ\u0003J\t\u0010M\u001a\u00020\u0003HÆ\u0003J\t\u0010N\u001a\u00020\u0003HÆ\u0003J\t\u0010O\u001a\u00020\u0003HÆ\u0003J\t\u0010P\u001a\u00020\u0003HÆ\u0003J\t\u0010Q\u001a\u00020\u0003HÆ\u0003J\t\u0010R\u001a\u00020\u0003HÆ\u0003J\t\u0010S\u001a\u00020\u0003HÆ\u0003JÖ\u0001\u0010T\u001a\u00020��2\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\u00032\b\b\u0002\u0010\t\u001a\u00020\u00032\b\b\u0002\u0010\n\u001a\u00020\u00032\b\b\u0002\u0010\u000b\u001a\u00020\u00032\b\b\u0002\u0010\f\u001a\u00020\u00032\b\b\u0002\u0010\r\u001a\u00020\u00032\b\b\u0002\u0010\u000e\u001a\u00020\u00032\b\b\u0002\u0010\u000f\u001a\u00020\u00032\b\b\u0002\u0010\u0010\u001a\u00020\u00032\u0010\b\u0002\u0010\u0011\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00122\u0010\b\u0002\u0010\u0013\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00122\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u0003HÆ\u0001¢\u0006\u0002\u0010UJ\u0013\u0010V\u001a\u00020W2\b\u0010X\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010Y\u001a\u00020\u0003HÖ\u0001J\t\u0010Z\u001a\u00020[HÖ\u0001R\u001a\u0010\f\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001aR\u001a\u0010\u000b\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\b\u001b\u0010\u0018\"\u0004\b\u001c\u0010\u001aR\"\u0010\u0013\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0012X\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\b\u001d\u0010\u001e\"\u0004\b\u001f\u0010 R\u001a\u0010\u0007\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\b!\u0010\u0018\"\u0004\b\"\u0010\u001aR\u001a\u0010\u0004\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\b#\u0010\u0018\"\u0004\b$\u0010\u001aR\u001a\u0010\t\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\b%\u0010\u0018\"\u0004\b&\u0010\u001aR\u001a\u0010\b\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\b'\u0010\u0018\"\u0004\b(\u0010\u001aR\u001e\u0010\u0014\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u0010\n\u0002\u0010-\u001a\u0004\b)\u0010*\"\u0004\b+\u0010,R\u001e\u0010\u0015\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u0010\n\u0002\u0010-\u001a\u0004\b.\u0010*\"\u0004\b/\u0010,R\u001a\u0010\u000f\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\b0\u0010\u0018\"\u0004\b1\u0010\u001aR\u001a\u0010\n\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\b2\u0010\u0018\"\u0004\b3\u0010\u001aR\u001a\u0010\u0010\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\b4\u0010\u0018\"\u0004\b5\u0010\u001aR\u001a\u0010\r\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\b6\u0010\u0018\"\u0004\b7\u0010\u001aR\u001a\u0010\u0005\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\b8\u0010\u0018\"\u0004\b9\u0010\u001aR\u001a\u0010\u0006\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\b:\u0010\u0018\"\u0004\b;\u0010\u001aR\u001a\u0010\u000e\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\b<\u0010\u0018\"\u0004\b=\u0010\u001aR\"\u0010\u0011\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0012X\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\b>\u0010\u001e\"\u0004\b?\u0010 R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\b@\u0010\u0018\"\u0004\bA\u0010\u001a¨\u0006\\"}, d2 = {"Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/nest/bean/NestBackupBatteryStatusBean;", "", "voltage", "", "current", "remain_cap", "rsoc", "cell_num", "design_cap", "cycle_cnt", "manus_date", "balance_sta_l", "balance_sta_h", "protect_sta", "soft_ver", "fet_sta", "ntc_num", "temperature", "", "bat_cell_voltage", "fetStaCharge", "fetStaDisCharge", "(IIIIIIIIIIIIIILjava/util/List;Ljava/util/List;Ljava/lang/Integer;Ljava/lang/Integer;)V", "getBalance_sta_h", "()I", "setBalance_sta_h", "(I)V", "getBalance_sta_l", "setBalance_sta_l", "getBat_cell_voltage", "()Ljava/util/List;", "setBat_cell_voltage", "(Ljava/util/List;)V", "getCell_num", "setCell_num", "getCurrent", "setCurrent", "getCycle_cnt", "setCycle_cnt", "getDesign_cap", "setDesign_cap", "getFetStaCharge", "()Ljava/lang/Integer;", "setFetStaCharge", "(Ljava/lang/Integer;)V", "Ljava/lang/Integer;", "getFetStaDisCharge", "setFetStaDisCharge", "getFet_sta", "setFet_sta", "getManus_date", "setManus_date", "getNtc_num", "setNtc_num", "getProtect_sta", "setProtect_sta", "getRemain_cap", "setRemain_cap", "getRsoc", "setRsoc", "getSoft_ver", "setSoft_ver", "getTemperature", "setTemperature", "getVoltage", "setVoltage", "component1", "component10", "component11", "component12", "component13", "component14", "component15", "component16", "component17", "component18", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "(IIIIIIIIIIIIIILjava/util/List;Ljava/util/List;Ljava/lang/Integer;Ljava/lang/Integer;)Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/nest/bean/NestBackupBatteryStatusBean;", "equals", "", "other", "hashCode", "toString", "", "expose_release"})
/* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/vmodelx/manager/keyvalue/value/nest/bean/NestBackupBatteryStatusBean.class */
public final class NestBackupBatteryStatusBean {
    private int voltage;
    private int current;
    private int remain_cap;
    private int rsoc;
    private int cell_num;
    private int design_cap;
    private int cycle_cnt;
    private int manus_date;
    private int balance_sta_l;
    private int balance_sta_h;
    private int protect_sta;
    private int soft_ver;
    private int fet_sta;
    private int ntc_num;

    @Nullable
    private List<Integer> temperature;

    @Nullable
    private List<Integer> bat_cell_voltage;

    @Nullable
    private Integer fetStaCharge;

    @Nullable
    private Integer fetStaDisCharge;

    public NestBackupBatteryStatusBean(int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8, int i9, int i10, int i11, int i12, int i13, int i14, @Nullable List<Integer> list, @Nullable List<Integer> list2, @Nullable Integer num, @Nullable Integer num2) {
        this.voltage = i;
        this.current = i2;
        this.remain_cap = i3;
        this.rsoc = i4;
        this.cell_num = i5;
        this.design_cap = i6;
        this.cycle_cnt = i7;
        this.manus_date = i8;
        this.balance_sta_l = i9;
        this.balance_sta_h = i10;
        this.protect_sta = i11;
        this.soft_ver = i12;
        this.fet_sta = i13;
        this.ntc_num = i14;
        this.temperature = list;
        this.bat_cell_voltage = list2;
        this.fetStaCharge = num;
        this.fetStaDisCharge = num2;
    }

    public /* synthetic */ NestBackupBatteryStatusBean(int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8, int i9, int i10, int i11, int i12, int i13, int i14, List list, List list2, Integer num, Integer num2, int i15, DefaultConstructorMarker defaultConstructorMarker) {
        this((i15 & 1) != 0 ? 0 : i, (i15 & 2) != 0 ? 0 : i2, (i15 & 4) != 0 ? 0 : i3, (i15 & 8) != 0 ? 0 : i4, (i15 & 16) != 0 ? 0 : i5, (i15 & 32) != 0 ? 0 : i6, (i15 & 64) != 0 ? 0 : i7, (i15 & 128) != 0 ? 0 : i8, (i15 & 256) != 0 ? 0 : i9, (i15 & 512) != 0 ? 0 : i10, (i15 & 1024) != 0 ? 0 : i11, (i15 & 2048) != 0 ? 0 : i12, (i15 & ChannelUtils.MAX_BYTES_PER_GATHERING_WRITE_ATTEMPTED_LOW_THRESHOLD) != 0 ? 0 : i13, (i15 & 8192) != 0 ? 0 : i14, (i15 & 16384) != 0 ? null : list, (i15 & 32768) != 0 ? null : list2, (i15 & 65536) != 0 ? 0 : num, (i15 & MessageTypeOuterClass.MessageType.CAMERA_REBOOT_MSG_VALUE) != 0 ? 0 : num2);
    }

    public static /* synthetic */ NestBackupBatteryStatusBean copy$default(NestBackupBatteryStatusBean nestBackupBatteryStatusBean, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8, int i9, int i10, int i11, int i12, int i13, int i14, List list, List list2, Integer num, Integer num2, int i15, Object obj) {
        if ((i15 & 1) != 0) {
            i = nestBackupBatteryStatusBean.voltage;
        }
        if ((i15 & 2) != 0) {
            i2 = nestBackupBatteryStatusBean.current;
        }
        if ((i15 & 4) != 0) {
            i3 = nestBackupBatteryStatusBean.remain_cap;
        }
        if ((i15 & 8) != 0) {
            i4 = nestBackupBatteryStatusBean.rsoc;
        }
        if ((i15 & 16) != 0) {
            i5 = nestBackupBatteryStatusBean.cell_num;
        }
        if ((i15 & 32) != 0) {
            i6 = nestBackupBatteryStatusBean.design_cap;
        }
        if ((i15 & 64) != 0) {
            i7 = nestBackupBatteryStatusBean.cycle_cnt;
        }
        if ((i15 & 128) != 0) {
            i8 = nestBackupBatteryStatusBean.manus_date;
        }
        if ((i15 & 256) != 0) {
            i9 = nestBackupBatteryStatusBean.balance_sta_l;
        }
        if ((i15 & 512) != 0) {
            i10 = nestBackupBatteryStatusBean.balance_sta_h;
        }
        if ((i15 & 1024) != 0) {
            i11 = nestBackupBatteryStatusBean.protect_sta;
        }
        if ((i15 & 2048) != 0) {
            i12 = nestBackupBatteryStatusBean.soft_ver;
        }
        if ((i15 & ChannelUtils.MAX_BYTES_PER_GATHERING_WRITE_ATTEMPTED_LOW_THRESHOLD) != 0) {
            i13 = nestBackupBatteryStatusBean.fet_sta;
        }
        if ((i15 & 8192) != 0) {
            i14 = nestBackupBatteryStatusBean.ntc_num;
        }
        if ((i15 & 16384) != 0) {
            list = nestBackupBatteryStatusBean.temperature;
        }
        if ((i15 & 32768) != 0) {
            list2 = nestBackupBatteryStatusBean.bat_cell_voltage;
        }
        if ((i15 & 65536) != 0) {
            num = nestBackupBatteryStatusBean.fetStaCharge;
        }
        if ((i15 & MessageTypeOuterClass.MessageType.CAMERA_REBOOT_MSG_VALUE) != 0) {
            num2 = nestBackupBatteryStatusBean.fetStaDisCharge;
        }
        return nestBackupBatteryStatusBean.copy(i, i2, i3, i4, i5, i6, i7, i8, i9, i10, i11, i12, i13, i14, list, list2, num, num2);
    }

    public NestBackupBatteryStatusBean() {
        this(0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, null, null, null, null, 262143, null);
    }

    public final int getVoltage() {
        return this.voltage;
    }

    public final void setVoltage(int i) {
        this.voltage = i;
    }

    public final int getCurrent() {
        return this.current;
    }

    public final void setCurrent(int i) {
        this.current = i;
    }

    public final int getRemain_cap() {
        return this.remain_cap;
    }

    public final void setRemain_cap(int i) {
        this.remain_cap = i;
    }

    public final int getRsoc() {
        return this.rsoc;
    }

    public final void setRsoc(int i) {
        this.rsoc = i;
    }

    public final int getCell_num() {
        return this.cell_num;
    }

    public final void setCell_num(int i) {
        this.cell_num = i;
    }

    public final int getDesign_cap() {
        return this.design_cap;
    }

    public final void setDesign_cap(int i) {
        this.design_cap = i;
    }

    public final int getCycle_cnt() {
        return this.cycle_cnt;
    }

    public final void setCycle_cnt(int i) {
        this.cycle_cnt = i;
    }

    public final int getManus_date() {
        return this.manus_date;
    }

    public final void setManus_date(int i) {
        this.manus_date = i;
    }

    public final int getBalance_sta_l() {
        return this.balance_sta_l;
    }

    public final void setBalance_sta_l(int i) {
        this.balance_sta_l = i;
    }

    public final int getBalance_sta_h() {
        return this.balance_sta_h;
    }

    public final void setBalance_sta_h(int i) {
        this.balance_sta_h = i;
    }

    public final int getProtect_sta() {
        return this.protect_sta;
    }

    public final void setProtect_sta(int i) {
        this.protect_sta = i;
    }

    public final int getSoft_ver() {
        return this.soft_ver;
    }

    public final void setSoft_ver(int i) {
        this.soft_ver = i;
    }

    public final int getFet_sta() {
        return this.fet_sta;
    }

    public final void setFet_sta(int i) {
        this.fet_sta = i;
    }

    public final int getNtc_num() {
        return this.ntc_num;
    }

    public final void setNtc_num(int i) {
        this.ntc_num = i;
    }

    @Nullable
    public final List<Integer> getTemperature() {
        return this.temperature;
    }

    public final void setTemperature(@Nullable List<Integer> list) {
        this.temperature = list;
    }

    @Nullable
    public final List<Integer> getBat_cell_voltage() {
        return this.bat_cell_voltage;
    }

    public final void setBat_cell_voltage(@Nullable List<Integer> list) {
        this.bat_cell_voltage = list;
    }

    @Nullable
    public final Integer getFetStaCharge() {
        return this.fetStaCharge;
    }

    public final void setFetStaCharge(@Nullable Integer num) {
        this.fetStaCharge = num;
    }

    @Nullable
    public final Integer getFetStaDisCharge() {
        return this.fetStaDisCharge;
    }

    public final void setFetStaDisCharge(@Nullable Integer num) {
        this.fetStaDisCharge = num;
    }

    public final int component1() {
        return this.voltage;
    }

    public final int component2() {
        return this.current;
    }

    public final int component3() {
        return this.remain_cap;
    }

    public final int component4() {
        return this.rsoc;
    }

    public final int component5() {
        return this.cell_num;
    }

    public final int component6() {
        return this.design_cap;
    }

    public final int component7() {
        return this.cycle_cnt;
    }

    public final int component8() {
        return this.manus_date;
    }

    public final int component9() {
        return this.balance_sta_l;
    }

    public final int component10() {
        return this.balance_sta_h;
    }

    public final int component11() {
        return this.protect_sta;
    }

    public final int component12() {
        return this.soft_ver;
    }

    public final int component13() {
        return this.fet_sta;
    }

    public final int component14() {
        return this.ntc_num;
    }

    @Nullable
    public final List<Integer> component15() {
        return this.temperature;
    }

    @Nullable
    public final List<Integer> component16() {
        return this.bat_cell_voltage;
    }

    @Nullable
    public final Integer component17() {
        return this.fetStaCharge;
    }

    @Nullable
    public final Integer component18() {
        return this.fetStaDisCharge;
    }

    @NotNull
    public final NestBackupBatteryStatusBean copy(int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8, int i9, int i10, int i11, int i12, int i13, int i14, @Nullable List<Integer> list, @Nullable List<Integer> list2, @Nullable Integer num, @Nullable Integer num2) {
        return new NestBackupBatteryStatusBean(i, i2, i3, i4, i5, i6, i7, i8, i9, i10, i11, i12, i13, i14, list, list2, num, num2);
    }

    @NotNull
    public String toString() {
        return "NestBackupBatteryStatusBean(voltage=" + this.voltage + ", current=" + this.current + ", remain_cap=" + this.remain_cap + ", rsoc=" + this.rsoc + ", cell_num=" + this.cell_num + ", design_cap=" + this.design_cap + ", cycle_cnt=" + this.cycle_cnt + ", manus_date=" + this.manus_date + ", balance_sta_l=" + this.balance_sta_l + ", balance_sta_h=" + this.balance_sta_h + ", protect_sta=" + this.protect_sta + ", soft_ver=" + this.soft_ver + ", fet_sta=" + this.fet_sta + ", ntc_num=" + this.ntc_num + ", temperature=" + this.temperature + ", bat_cell_voltage=" + this.bat_cell_voltage + ", fetStaCharge=" + this.fetStaCharge + ", fetStaDisCharge=" + this.fetStaDisCharge + ")";
    }

    public int hashCode() {
        int iA = r0.a(this.ntc_num, r0.a(this.fet_sta, r0.a(this.soft_ver, r0.a(this.protect_sta, r0.a(this.balance_sta_h, r0.a(this.balance_sta_l, r0.a(this.manus_date, r0.a(this.cycle_cnt, r0.a(this.design_cap, r0.a(this.cell_num, r0.a(this.rsoc, r0.a(this.remain_cap, r0.a(this.current, Integer.hashCode(this.voltage) * 31, 31), 31), 31), 31), 31), 31), 31), 31), 31), 31), 31), 31), 31);
        List<Integer> list = this.temperature;
        int iHashCode = (iA + (list == null ? 0 : list.hashCode())) * 31;
        List<Integer> list2 = this.bat_cell_voltage;
        int iHashCode2 = (iHashCode + (list2 == null ? 0 : list2.hashCode())) * 31;
        Integer num = this.fetStaCharge;
        int iHashCode3 = (iHashCode2 + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.fetStaDisCharge;
        return iHashCode3 + (num2 == null ? 0 : num2.hashCode());
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof NestBackupBatteryStatusBean)) {
            return false;
        }
        NestBackupBatteryStatusBean nestBackupBatteryStatusBean = (NestBackupBatteryStatusBean) obj;
        return this.voltage == nestBackupBatteryStatusBean.voltage && this.current == nestBackupBatteryStatusBean.current && this.remain_cap == nestBackupBatteryStatusBean.remain_cap && this.rsoc == nestBackupBatteryStatusBean.rsoc && this.cell_num == nestBackupBatteryStatusBean.cell_num && this.design_cap == nestBackupBatteryStatusBean.design_cap && this.cycle_cnt == nestBackupBatteryStatusBean.cycle_cnt && this.manus_date == nestBackupBatteryStatusBean.manus_date && this.balance_sta_l == nestBackupBatteryStatusBean.balance_sta_l && this.balance_sta_h == nestBackupBatteryStatusBean.balance_sta_h && this.protect_sta == nestBackupBatteryStatusBean.protect_sta && this.soft_ver == nestBackupBatteryStatusBean.soft_ver && this.fet_sta == nestBackupBatteryStatusBean.fet_sta && this.ntc_num == nestBackupBatteryStatusBean.ntc_num && Intrinsics.areEqual(this.temperature, nestBackupBatteryStatusBean.temperature) && Intrinsics.areEqual(this.bat_cell_voltage, nestBackupBatteryStatusBean.bat_cell_voltage) && Intrinsics.areEqual(this.fetStaCharge, nestBackupBatteryStatusBean.fetStaCharge) && Intrinsics.areEqual(this.fetStaDisCharge, nestBackupBatteryStatusBean.fetStaDisCharge);
    }
}
