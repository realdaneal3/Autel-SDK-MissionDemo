package com.autel.drone.sdk.vmodelx.manager.keyvalue.value.rtk.bean;

import com.autel.base.proguard.r0;
import com.autel.base.proguard.t;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv = {1, 5, 1}, k = 1, xi = 48, d1 = {"��&\n\u0002\u0018\u0002\n\u0002\u0010��\n��\n\u0002\u0010\b\n��\n\u0002\u0010\u0006\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b-\n\u0002\u0010\u000e\n��\b\u0086\b\u0018��2\u00020\u0001Bs\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0005\u0012\b\b\u0002\u0010\t\u001a\u00020\u0005\u0012\b\b\u0002\u0010\n\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u000b\u001a\u00020\u0003\u0012\b\b\u0002\u0010\f\u001a\u00020\r\u0012\b\b\u0002\u0010\u000e\u001a\u00020\r\u0012\b\b\u0002\u0010\u000f\u001a\u00020\r¢\u0006\u0002\u0010\u0010J\t\u0010+\u001a\u00020\u0003HÆ\u0003J\t\u0010,\u001a\u00020\rHÆ\u0003J\t\u0010-\u001a\u00020\rHÆ\u0003J\t\u0010.\u001a\u00020\u0005HÆ\u0003J\t\u0010/\u001a\u00020\u0005HÆ\u0003J\t\u00100\u001a\u00020\u0005HÆ\u0003J\t\u00101\u001a\u00020\u0005HÆ\u0003J\t\u00102\u001a\u00020\u0005HÆ\u0003J\t\u00103\u001a\u00020\u0005HÆ\u0003J\t\u00104\u001a\u00020\u0003HÆ\u0003J\t\u00105\u001a\u00020\rHÆ\u0003Jw\u00106\u001a\u00020��2\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u00052\b\b\u0002\u0010\b\u001a\u00020\u00052\b\b\u0002\u0010\t\u001a\u00020\u00052\b\b\u0002\u0010\n\u001a\u00020\u00052\b\b\u0002\u0010\u000b\u001a\u00020\u00032\b\b\u0002\u0010\f\u001a\u00020\r2\b\b\u0002\u0010\u000e\u001a\u00020\r2\b\b\u0002\u0010\u000f\u001a\u00020\rHÆ\u0001J\u0013\u00107\u001a\u00020\r2\b\u00108\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u00109\u001a\u00020\u0003HÖ\u0001J\b\u0010:\u001a\u00020;H\u0016R\u001a\u0010\u0007\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\n\u0010\u0013R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017R\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\b\u0018\u0010\u0012\"\u0004\b\u0019\u0010\u0013R\u001a\u0010\u0006\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\b\u001a\u0010\u0012\"\u0004\b\t\u0010\u0013R\u001a\u0010\f\u001a\u00020\rX\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\b\u001b\u0010\u001c\"\u0004\b\u001d\u0010\u001eR\u001a\u0010\u000e\u001a\u00020\rX\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\b\u001f\u0010\u001c\"\u0004\b \u0010\u001eR\u001a\u0010\u000f\u001a\u00020\rX\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\b!\u0010\u001c\"\u0004\b\"\u0010\u001eR\u001a\u0010\n\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\b#\u0010\u0012\"\u0004\b$\u0010\u0013R\u001a\u0010\b\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\b%\u0010\u0012\"\u0004\b&\u0010\u0013R\u001a\u0010\t\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\b'\u0010\u0012\"\u0004\b(\u0010\u0013R\u001a\u0010\u000b\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\b)\u0010\u0015\"\u0004\b*\u0010\u0017¨\u0006<"}, d2 = {"Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/rtk/bean/NestRtkStatusInfo;", "", "fixStatus", "", "latitude", "", "longitudeval", "altitudeval", "setLatitudeval", "setLongitudeval", "setAltitudeval", "workMode", "rtcmIsValidval", "", "rtcmSwitch", "rtkDebug", "(IDDDDDDIZZZ)V", "getAltitudeval", "()D", "(D)V", "getFixStatus", "()I", "setFixStatus", "(I)V", "getLatitude", "setLatitude", "getLongitudeval", "getRtcmIsValidval", "()Z", "setRtcmIsValidval", "(Z)V", "getRtcmSwitch", "setRtcmSwitch", "getRtkDebug", "setRtkDebug", "getSetAltitudeval", "setSetAltitudeval", "getSetLatitudeval", "setSetLatitudeval", "getSetLongitudeval", "setSetLongitudeval", "getWorkMode", "setWorkMode", "component1", "component10", "component11", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "equals", "other", "hashCode", "toString", "", "expose_release"})
/* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/vmodelx/manager/keyvalue/value/rtk/bean/NestRtkStatusInfo.class */
public final class NestRtkStatusInfo {
    private int fixStatus;
    private double latitude;
    private double longitudeval;
    private double altitudeval;
    private double setLatitudeval;
    private double setLongitudeval;
    private double setAltitudeval;
    private int workMode;
    private boolean rtcmIsValidval;
    private boolean rtcmSwitch;
    private boolean rtkDebug;

    public NestRtkStatusInfo(int i, double d, double d2, double d3, double d4, double d5, double d6, int i2, boolean z, boolean z2, boolean z3) {
        this.fixStatus = i;
        this.latitude = d;
        this.longitudeval = d2;
        this.altitudeval = d3;
        this.setLatitudeval = d4;
        this.setLongitudeval = d5;
        this.setAltitudeval = d6;
        this.workMode = i2;
        this.rtcmIsValidval = z;
        this.rtcmSwitch = z2;
        this.rtkDebug = z3;
    }

    public /* synthetic */ NestRtkStatusInfo(int i, double d, double d2, double d3, double d4, double d5, double d6, int i2, boolean z, boolean z2, boolean z3, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this((i3 & 1) != 0 ? 0 : i, (i3 & 2) != 0 ? 0.0d : d, (i3 & 4) != 0 ? 0.0d : d2, (i3 & 8) != 0 ? 0.0d : d3, (i3 & 16) != 0 ? 0.0d : d4, (i3 & 32) != 0 ? 0.0d : d5, (i3 & 64) != 0 ? 0.0d : d6, (i3 & 128) != 0 ? 0 : i2, (i3 & 256) != 0 ? false : z, (i3 & 512) != 0 ? false : z2, (i3 & 1024) != 0 ? false : z3);
    }

    public static /* synthetic */ NestRtkStatusInfo copy$default(NestRtkStatusInfo nestRtkStatusInfo, int i, double d, double d2, double d3, double d4, double d5, double d6, int i2, boolean z, boolean z2, boolean z3, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            i = nestRtkStatusInfo.fixStatus;
        }
        if ((i3 & 2) != 0) {
            d = nestRtkStatusInfo.latitude;
        }
        if ((i3 & 4) != 0) {
            d2 = nestRtkStatusInfo.longitudeval;
        }
        if ((i3 & 8) != 0) {
            d3 = nestRtkStatusInfo.altitudeval;
        }
        if ((i3 & 16) != 0) {
            d4 = nestRtkStatusInfo.setLatitudeval;
        }
        if ((i3 & 32) != 0) {
            d5 = nestRtkStatusInfo.setLongitudeval;
        }
        if ((i3 & 64) != 0) {
            d6 = nestRtkStatusInfo.setAltitudeval;
        }
        if ((i3 & 128) != 0) {
            i2 = nestRtkStatusInfo.workMode;
        }
        if ((i3 & 256) != 0) {
            z = nestRtkStatusInfo.rtcmIsValidval;
        }
        if ((i3 & 512) != 0) {
            z2 = nestRtkStatusInfo.rtcmSwitch;
        }
        if ((i3 & 1024) != 0) {
            z3 = nestRtkStatusInfo.rtkDebug;
        }
        return nestRtkStatusInfo.copy(i, d, d2, d3, d4, d5, d6, i2, z, z2, z3);
    }

    public NestRtkStatusInfo() {
        this(0, 0.0d, 0.0d, 0.0d, 0.0d, 0.0d, 0.0d, 0, false, false, false, 2047, null);
    }

    public final int getFixStatus() {
        return this.fixStatus;
    }

    public final void setFixStatus(int i) {
        this.fixStatus = i;
    }

    public final double getLatitude() {
        return this.latitude;
    }

    public final void setLatitude(double d) {
        this.latitude = d;
    }

    public final double getLongitudeval() {
        return this.longitudeval;
    }

    public final void setLongitudeval(double d) {
        this.longitudeval = d;
    }

    public final double getAltitudeval() {
        return this.altitudeval;
    }

    public final void setAltitudeval(double d) {
        this.altitudeval = d;
    }

    public final double getSetLatitudeval() {
        return this.setLatitudeval;
    }

    public final void setSetLatitudeval(double d) {
        this.setLatitudeval = d;
    }

    public final double getSetLongitudeval() {
        return this.setLongitudeval;
    }

    public final void setSetLongitudeval(double d) {
        this.setLongitudeval = d;
    }

    public final double getSetAltitudeval() {
        return this.setAltitudeval;
    }

    public final void setSetAltitudeval(double d) {
        this.setAltitudeval = d;
    }

    public final int getWorkMode() {
        return this.workMode;
    }

    public final void setWorkMode(int i) {
        this.workMode = i;
    }

    public final boolean getRtcmIsValidval() {
        return this.rtcmIsValidval;
    }

    public final void setRtcmIsValidval(boolean z) {
        this.rtcmIsValidval = z;
    }

    public final boolean getRtcmSwitch() {
        return this.rtcmSwitch;
    }

    public final void setRtcmSwitch(boolean z) {
        this.rtcmSwitch = z;
    }

    public final boolean getRtkDebug() {
        return this.rtkDebug;
    }

    public final void setRtkDebug(boolean z) {
        this.rtkDebug = z;
    }

    @NotNull
    public String toString() {
        int i = this.fixStatus;
        double d = this.latitude;
        double d2 = this.longitudeval;
        double d3 = this.altitudeval;
        double d4 = this.setLatitudeval;
        double d5 = this.setLongitudeval;
        double d6 = this.setAltitudeval;
        int i2 = this.workMode;
        boolean z = this.rtcmIsValidval;
        boolean z2 = this.rtcmSwitch;
        boolean z3 = this.rtkDebug;
        return "NestRtkStatusInfo(fixStatus=" + i + ", latitude=" + d + ", longitudeval=" + i + ", altitudeval=" + d2 + ", setLatitudeval=" + i + ", setLongitudeval=" + d3 + ", setAltitudeval=" + i + ", workMode=" + d4 + ", rtcmIsValidval=" + i + ", rtcmSwitch=" + d5 + ", rtkDebug=" + i + ")";
    }

    public final int component1() {
        return this.fixStatus;
    }

    public final double component2() {
        return this.latitude;
    }

    public final double component3() {
        return this.longitudeval;
    }

    public final double component4() {
        return this.altitudeval;
    }

    public final double component5() {
        return this.setLatitudeval;
    }

    public final double component6() {
        return this.setLongitudeval;
    }

    public final double component7() {
        return this.setAltitudeval;
    }

    public final int component8() {
        return this.workMode;
    }

    public final boolean component9() {
        return this.rtcmIsValidval;
    }

    public final boolean component10() {
        return this.rtcmSwitch;
    }

    public final boolean component11() {
        return this.rtkDebug;
    }

    @NotNull
    public final NestRtkStatusInfo copy(int i, double d, double d2, double d3, double d4, double d5, double d6, int i2, boolean z, boolean z2, boolean z3) {
        return new NestRtkStatusInfo(i, d, d2, d3, d4, d5, d6, i2, z, z2, z3);
    }

    public int hashCode() {
        int iA = r0.a(this.workMode, t.a(this.setAltitudeval, t.a(this.setLongitudeval, t.a(this.setLatitudeval, t.a(this.altitudeval, t.a(this.longitudeval, t.a(this.latitude, Integer.hashCode(this.fixStatus) * 31, 31), 31), 31), 31), 31), 31), 31);
        boolean z = this.rtcmIsValidval;
        int i = z ? 1 : 0;
        if (z) {
            i = 1;
        }
        int i2 = (iA + i) * 31;
        boolean z2 = this.rtcmSwitch;
        int i3 = z2 ? 1 : 0;
        if (z2) {
            i3 = 1;
        }
        int i4 = (i2 + i3) * 31;
        boolean z3 = this.rtkDebug;
        int i5 = z3 ? 1 : 0;
        if (z3) {
            i5 = 1;
        }
        return i4 + i5;
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof NestRtkStatusInfo)) {
            return false;
        }
        NestRtkStatusInfo nestRtkStatusInfo = (NestRtkStatusInfo) obj;
        return this.fixStatus == nestRtkStatusInfo.fixStatus && Intrinsics.areEqual(Double.valueOf(this.latitude), Double.valueOf(nestRtkStatusInfo.latitude)) && Intrinsics.areEqual(Double.valueOf(this.longitudeval), Double.valueOf(nestRtkStatusInfo.longitudeval)) && Intrinsics.areEqual(Double.valueOf(this.altitudeval), Double.valueOf(nestRtkStatusInfo.altitudeval)) && Intrinsics.areEqual(Double.valueOf(this.setLatitudeval), Double.valueOf(nestRtkStatusInfo.setLatitudeval)) && Intrinsics.areEqual(Double.valueOf(this.setLongitudeval), Double.valueOf(nestRtkStatusInfo.setLongitudeval)) && Intrinsics.areEqual(Double.valueOf(this.setAltitudeval), Double.valueOf(nestRtkStatusInfo.setAltitudeval)) && this.workMode == nestRtkStatusInfo.workMode && this.rtcmIsValidval == nestRtkStatusInfo.rtcmIsValidval && this.rtcmSwitch == nestRtkStatusInfo.rtcmSwitch && this.rtkDebug == nestRtkStatusInfo.rtkDebug;
    }
}
