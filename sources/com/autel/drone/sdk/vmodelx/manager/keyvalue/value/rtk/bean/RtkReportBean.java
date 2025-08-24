package com.autel.drone.sdk.vmodelx.manager.keyvalue.value.rtk.bean;

import autel.protocol.MessageTypeOuterClass;
import com.autel.base.proguard.r0;
import com.autel.base.proguard.t;
import com.autel.base.proguard.y;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.rtk.enums.RTKCoordinateEnum;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.rtk.enums.RTKSignalEnum;
import io.netty.channel.internal.ChannelUtils;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv = {1, 5, 1}, k = 1, xi = 48, d1 = {"��>\n\u0002\u0018\u0002\n\u0002\u0010��\n��\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\r\n\u0002\u0018\u0002\n��\n\u0002\u0018\u0002\n\u0002\bI\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n��\b\u0086\b\u0018��2\u00020\u0001BÍ\u0001\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0006\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0002\u0010\b\u001a\u00020\u0006\u0012\b\b\u0002\u0010\t\u001a\u00020\n\u0012\b\b\u0002\u0010\u000b\u001a\u00020\n\u0012\b\b\u0002\u0010\f\u001a\u00020\n\u0012\b\b\u0002\u0010\r\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u000e\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u000f\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0010\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0011\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0012\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0013\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0014\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0015\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0016\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0017\u001a\u00020\u0018\u0012\b\b\u0002\u0010\u0019\u001a\u00020\u001a¢\u0006\u0002\u0010\u001bJ\t\u0010N\u001a\u00020\u0003HÆ\u0003J\t\u0010O\u001a\u00020\u0003HÆ\u0003J\t\u0010P\u001a\u00020\u0003HÆ\u0003J\t\u0010Q\u001a\u00020\u0003HÆ\u0003J\t\u0010R\u001a\u00020\u0003HÆ\u0003J\t\u0010S\u001a\u00020\u0003HÆ\u0003J\t\u0010T\u001a\u00020\u0003HÆ\u0003J\t\u0010U\u001a\u00020\u0003HÆ\u0003J\t\u0010V\u001a\u00020\u0003HÆ\u0003J\t\u0010W\u001a\u00020\u0003HÆ\u0003J\t\u0010X\u001a\u00020\u0018HÆ\u0003J\t\u0010Y\u001a\u00020\u0003HÆ\u0003J\t\u0010Z\u001a\u00020\u001aHÆ\u0003J\t\u0010[\u001a\u00020\u0006HÆ\u0003J\t\u0010\\\u001a\u00020\u0006HÆ\u0003J\t\u0010]\u001a\u00020\u0006HÆ\u0003J\t\u0010^\u001a\u00020\nHÆ\u0003J\t\u0010_\u001a\u00020\nHÆ\u0003J\t\u0010`\u001a\u00020\nHÆ\u0003J\t\u0010a\u001a\u00020\u0003HÆ\u0003JÑ\u0001\u0010b\u001a\u00020��2\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\b\u001a\u00020\u00062\b\b\u0002\u0010\t\u001a\u00020\n2\b\b\u0002\u0010\u000b\u001a\u00020\n2\b\b\u0002\u0010\f\u001a\u00020\n2\b\b\u0002\u0010\r\u001a\u00020\u00032\b\b\u0002\u0010\u000e\u001a\u00020\u00032\b\b\u0002\u0010\u000f\u001a\u00020\u00032\b\b\u0002\u0010\u0010\u001a\u00020\u00032\b\b\u0002\u0010\u0011\u001a\u00020\u00032\b\b\u0002\u0010\u0012\u001a\u00020\u00032\b\b\u0002\u0010\u0013\u001a\u00020\u00032\b\b\u0002\u0010\u0014\u001a\u00020\u00032\b\b\u0002\u0010\u0015\u001a\u00020\u00032\b\b\u0002\u0010\u0016\u001a\u00020\u00032\b\b\u0002\u0010\u0017\u001a\u00020\u00182\b\b\u0002\u0010\u0019\u001a\u00020\u001aHÆ\u0001J\u0013\u0010c\u001a\u00020d2\b\u0010e\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010f\u001a\u00020\u0003HÖ\u0001J\b\u0010g\u001a\u00020hH\u0016R\u001a\u0010\u0010\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\b\u001c\u0010\u001d\"\u0004\b\u001e\u0010\u001fR\u001a\u0010\u0019\u001a\u00020\u001aX\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\b \u0010!\"\u0004\b\"\u0010#R\u001a\u0010\u0015\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\b$\u0010\u001d\"\u0004\b%\u0010\u001fR\u001a\u0010\u0012\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\b&\u0010\u001d\"\u0004\b'\u0010\u001fR\u001a\u0010\u0011\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\b(\u0010\u001d\"\u0004\b)\u0010\u001fR\u001a\u0010\u000f\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\b*\u0010\u001d\"\u0004\b+\u0010\u001fR\u001a\u0010\b\u001a\u00020\u0006X\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\b,\u0010-\"\u0004\b.\u0010/R\u001a\u0010\f\u001a\u00020\nX\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\b0\u00101\"\u0004\b2\u00103R\u001a\u0010\u0013\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\b4\u0010\u001d\"\u0004\b5\u0010\u001fR\u001a\u0010\u0005\u001a\u00020\u0006X\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\b6\u0010-\"\u0004\b7\u0010/R\u001a\u0010\t\u001a\u00020\nX\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\b8\u00101\"\u0004\b9\u00103R\u001a\u0010\u0016\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\b:\u0010\u001d\"\u0004\b;\u0010\u001fR\u001a\u0010\u0007\u001a\u00020\u0006X\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\b<\u0010-\"\u0004\b=\u0010/R\u001a\u0010\u000b\u001a\u00020\nX\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\b>\u00101\"\u0004\b?\u00103R\u001a\u0010\u0004\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\b@\u0010\u001d\"\u0004\bA\u0010\u001fR\u001a\u0010\u0014\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\bB\u0010\u001d\"\u0004\bC\u0010\u001fR\u001a\u0010\u0017\u001a\u00020\u0018X\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\bD\u0010E\"\u0004\bF\u0010GR\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\bH\u0010\u001d\"\u0004\bI\u0010\u001fR\u001a\u0010\u000e\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\bJ\u0010\u001d\"\u0004\bK\u0010\u001fR\u001a\u0010\r\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\bL\u0010\u001d\"\u0004\bM\u0010\u001f¨\u0006i"}, d2 = {"Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/rtk/bean/RtkReportBean;", "", "solState", "", "posType", "lat", "", "lon", "hgt", "latSigma", "", "lonSigma", "hgtSigma", "svCnt", "solnSVs", "gpsCnt", "beidouCnt", "glonassCnt", "galileoCnt", "inPos", "rtkUsed", "fixSta", "locationType", "signalType", "Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/rtk/enums/RTKSignalEnum;", "coordinateSys", "Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/rtk/enums/RTKCoordinateEnum;", "(IIDDDFFFIIIIIIIIIILcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/rtk/enums/RTKSignalEnum;Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/rtk/enums/RTKCoordinateEnum;)V", "getBeidouCnt", "()I", "setBeidouCnt", "(I)V", "getCoordinateSys", "()Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/rtk/enums/RTKCoordinateEnum;", "setCoordinateSys", "(Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/rtk/enums/RTKCoordinateEnum;)V", "getFixSta", "setFixSta", "getGalileoCnt", "setGalileoCnt", "getGlonassCnt", "setGlonassCnt", "getGpsCnt", "setGpsCnt", "getHgt", "()D", "setHgt", "(D)V", "getHgtSigma", "()F", "setHgtSigma", "(F)V", "getInPos", "setInPos", "getLat", "setLat", "getLatSigma", "setLatSigma", "getLocationType", "setLocationType", "getLon", "setLon", "getLonSigma", "setLonSigma", "getPosType", "setPosType", "getRtkUsed", "setRtkUsed", "getSignalType", "()Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/rtk/enums/RTKSignalEnum;", "setSignalType", "(Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/rtk/enums/RTKSignalEnum;)V", "getSolState", "setSolState", "getSolnSVs", "setSolnSVs", "getSvCnt", "setSvCnt", "component1", "component10", "component11", "component12", "component13", "component14", "component15", "component16", "component17", "component18", "component19", "component2", "component20", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "equals", "", "other", "hashCode", "toString", "", "expose_release"})
/* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/vmodelx/manager/keyvalue/value/rtk/bean/RtkReportBean.class */
public final class RtkReportBean {
    private int solState;
    private int posType;
    private double lat;
    private double lon;
    private double hgt;
    private float latSigma;
    private float lonSigma;
    private float hgtSigma;
    private int svCnt;
    private int solnSVs;
    private int gpsCnt;
    private int beidouCnt;
    private int glonassCnt;
    private int galileoCnt;
    private int inPos;
    private int rtkUsed;
    private int fixSta;
    private int locationType;

    @NotNull
    private RTKSignalEnum signalType;

    @NotNull
    private RTKCoordinateEnum coordinateSys;

    public RtkReportBean(int i, int i2, double d, double d2, double d3, float f, float f2, float f3, int i3, int i4, int i5, int i6, int i7, int i8, int i9, int i10, int i11, int i12, @NotNull RTKSignalEnum rTKSignalEnum, @NotNull RTKCoordinateEnum rTKCoordinateEnum) {
        Intrinsics.checkNotNullParameter(rTKSignalEnum, "signalType");
        Intrinsics.checkNotNullParameter(rTKCoordinateEnum, "coordinateSys");
        this.solState = i;
        this.posType = i2;
        this.lat = d;
        this.lon = d2;
        this.hgt = d3;
        this.latSigma = f;
        this.lonSigma = f2;
        this.hgtSigma = f3;
        this.svCnt = i3;
        this.solnSVs = i4;
        this.gpsCnt = i5;
        this.beidouCnt = i6;
        this.glonassCnt = i7;
        this.galileoCnt = i8;
        this.inPos = i9;
        this.rtkUsed = i10;
        this.fixSta = i11;
        this.locationType = i12;
        this.signalType = rTKSignalEnum;
        this.coordinateSys = rTKCoordinateEnum;
    }

    public /* synthetic */ RtkReportBean(int i, int i2, double d, double d2, double d3, float f, float f2, float f3, int i3, int i4, int i5, int i6, int i7, int i8, int i9, int i10, int i11, int i12, RTKSignalEnum rTKSignalEnum, RTKCoordinateEnum rTKCoordinateEnum, int i13, DefaultConstructorMarker defaultConstructorMarker) {
        this((i13 & 1) != 0 ? 0 : i, (i13 & 2) != 0 ? 0 : i2, (i13 & 4) != 0 ? 0.0d : d, (i13 & 8) != 0 ? 0.0d : d2, (i13 & 16) != 0 ? 0.0d : d3, (i13 & 32) != 0 ? 0.0f : f, (i13 & 64) != 0 ? 0.0f : f2, (i13 & 128) != 0 ? 0.0f : f3, (i13 & 256) != 0 ? 0 : i3, (i13 & 512) != 0 ? 0 : i4, (i13 & 1024) != 0 ? 0 : i5, (i13 & 2048) != 0 ? 0 : i6, (i13 & ChannelUtils.MAX_BYTES_PER_GATHERING_WRITE_ATTEMPTED_LOW_THRESHOLD) != 0 ? 0 : i7, (i13 & 8192) != 0 ? 0 : i8, (i13 & 16384) != 0 ? 0 : i9, (i13 & 32768) != 0 ? 0 : i10, (i13 & 65536) != 0 ? 0 : i11, (i13 & MessageTypeOuterClass.MessageType.CAMERA_REBOOT_MSG_VALUE) != 0 ? 0 : i12, (i13 & 262144) != 0 ? RTKSignalEnum.SELF_NETWORK : rTKSignalEnum, (i13 & MessageTypeOuterClass.MessageType.GIMBAL_HEART_BEAT_MSG_VALUE) != 0 ? RTKCoordinateEnum.MOBILE_STATION : rTKCoordinateEnum);
    }

    public static /* synthetic */ RtkReportBean copy$default(RtkReportBean rtkReportBean, int i, int i2, double d, double d2, double d3, float f, float f2, float f3, int i3, int i4, int i5, int i6, int i7, int i8, int i9, int i10, int i11, int i12, RTKSignalEnum rTKSignalEnum, RTKCoordinateEnum rTKCoordinateEnum, int i13, Object obj) {
        if ((i13 & 1) != 0) {
            i = rtkReportBean.solState;
        }
        if ((i13 & 2) != 0) {
            i2 = rtkReportBean.posType;
        }
        if ((i13 & 4) != 0) {
            d = rtkReportBean.lat;
        }
        if ((i13 & 8) != 0) {
            d2 = rtkReportBean.lon;
        }
        if ((i13 & 16) != 0) {
            d3 = rtkReportBean.hgt;
        }
        if ((i13 & 32) != 0) {
            f = rtkReportBean.latSigma;
        }
        if ((i13 & 64) != 0) {
            f2 = rtkReportBean.lonSigma;
        }
        if ((i13 & 128) != 0) {
            f3 = rtkReportBean.hgtSigma;
        }
        if ((i13 & 256) != 0) {
            i3 = rtkReportBean.svCnt;
        }
        if ((i13 & 512) != 0) {
            i4 = rtkReportBean.solnSVs;
        }
        if ((i13 & 1024) != 0) {
            i5 = rtkReportBean.gpsCnt;
        }
        if ((i13 & 2048) != 0) {
            i6 = rtkReportBean.beidouCnt;
        }
        if ((i13 & ChannelUtils.MAX_BYTES_PER_GATHERING_WRITE_ATTEMPTED_LOW_THRESHOLD) != 0) {
            i7 = rtkReportBean.glonassCnt;
        }
        if ((i13 & 8192) != 0) {
            i8 = rtkReportBean.galileoCnt;
        }
        if ((i13 & 16384) != 0) {
            i9 = rtkReportBean.inPos;
        }
        if ((i13 & 32768) != 0) {
            i10 = rtkReportBean.rtkUsed;
        }
        if ((i13 & 65536) != 0) {
            i11 = rtkReportBean.fixSta;
        }
        if ((i13 & MessageTypeOuterClass.MessageType.CAMERA_REBOOT_MSG_VALUE) != 0) {
            i12 = rtkReportBean.locationType;
        }
        if ((i13 & 262144) != 0) {
            rTKSignalEnum = rtkReportBean.signalType;
        }
        if ((i13 & MessageTypeOuterClass.MessageType.GIMBAL_HEART_BEAT_MSG_VALUE) != 0) {
            rTKCoordinateEnum = rtkReportBean.coordinateSys;
        }
        return rtkReportBean.copy(i, i2, d, d2, d3, f, f2, f3, i3, i4, i5, i6, i7, i8, i9, i10, i11, i12, rTKSignalEnum, rTKCoordinateEnum);
    }

    public RtkReportBean() {
        this(0, 0, 0.0d, 0.0d, 0.0d, 0.0f, 0.0f, 0.0f, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, null, null, 1048575, null);
    }

    public final int getSolState() {
        return this.solState;
    }

    public final void setSolState(int i) {
        this.solState = i;
    }

    public final int getPosType() {
        return this.posType;
    }

    public final void setPosType(int i) {
        this.posType = i;
    }

    public final double getLat() {
        return this.lat;
    }

    public final void setLat(double d) {
        this.lat = d;
    }

    public final double getLon() {
        return this.lon;
    }

    public final void setLon(double d) {
        this.lon = d;
    }

    public final double getHgt() {
        return this.hgt;
    }

    public final void setHgt(double d) {
        this.hgt = d;
    }

    public final float getLatSigma() {
        return this.latSigma;
    }

    public final void setLatSigma(float f) {
        this.latSigma = f;
    }

    public final float getLonSigma() {
        return this.lonSigma;
    }

    public final void setLonSigma(float f) {
        this.lonSigma = f;
    }

    public final float getHgtSigma() {
        return this.hgtSigma;
    }

    public final void setHgtSigma(float f) {
        this.hgtSigma = f;
    }

    public final int getSvCnt() {
        return this.svCnt;
    }

    public final void setSvCnt(int i) {
        this.svCnt = i;
    }

    public final int getSolnSVs() {
        return this.solnSVs;
    }

    public final void setSolnSVs(int i) {
        this.solnSVs = i;
    }

    public final int getGpsCnt() {
        return this.gpsCnt;
    }

    public final void setGpsCnt(int i) {
        this.gpsCnt = i;
    }

    public final int getBeidouCnt() {
        return this.beidouCnt;
    }

    public final void setBeidouCnt(int i) {
        this.beidouCnt = i;
    }

    public final int getGlonassCnt() {
        return this.glonassCnt;
    }

    public final void setGlonassCnt(int i) {
        this.glonassCnt = i;
    }

    public final int getGalileoCnt() {
        return this.galileoCnt;
    }

    public final void setGalileoCnt(int i) {
        this.galileoCnt = i;
    }

    public final int getInPos() {
        return this.inPos;
    }

    public final void setInPos(int i) {
        this.inPos = i;
    }

    public final int getRtkUsed() {
        return this.rtkUsed;
    }

    public final void setRtkUsed(int i) {
        this.rtkUsed = i;
    }

    public final int getFixSta() {
        return this.fixSta;
    }

    public final void setFixSta(int i) {
        this.fixSta = i;
    }

    public final int getLocationType() {
        return this.locationType;
    }

    public final void setLocationType(int i) {
        this.locationType = i;
    }

    @NotNull
    public final RTKSignalEnum getSignalType() {
        return this.signalType;
    }

    public final void setSignalType(@NotNull RTKSignalEnum rTKSignalEnum) {
        Intrinsics.checkNotNullParameter(rTKSignalEnum, "<set-?>");
        this.signalType = rTKSignalEnum;
    }

    @NotNull
    public final RTKCoordinateEnum getCoordinateSys() {
        return this.coordinateSys;
    }

    public final void setCoordinateSys(@NotNull RTKCoordinateEnum rTKCoordinateEnum) {
        Intrinsics.checkNotNullParameter(rTKCoordinateEnum, "<set-?>");
        this.coordinateSys = rTKCoordinateEnum;
    }

    @NotNull
    public String toString() {
        int i = this.solState;
        int i2 = this.posType;
        double d = this.lat;
        double d2 = this.lon;
        double d3 = this.hgt;
        float f = this.latSigma;
        float f2 = this.lonSigma;
        float f3 = this.hgtSigma;
        int i3 = this.svCnt;
        int i4 = this.solnSVs;
        int i5 = this.gpsCnt;
        int i6 = this.beidouCnt;
        int i7 = this.glonassCnt;
        int i8 = this.galileoCnt;
        int i9 = this.inPos;
        int i10 = this.rtkUsed;
        int i11 = this.fixSta;
        int i12 = this.locationType;
        RTKSignalEnum rTKSignalEnum = this.signalType;
        RTKCoordinateEnum rTKCoordinateEnum = this.coordinateSys;
        return "RtkReportBean(solState=" + i + ", posType=" + i2 + ", lat=" + d + ", lon=" + i + ", hgt=" + d2 + ", latSigma=" + i + ", lonSigma=" + d3 + ", hgtSigma=" + i + ", svCnt=" + f + ", solnSVs=" + f2 + ", gpsCnt=" + f3 + ", beidouCnt=" + i3 + ", glonassCnt=" + i4 + ", galileoCnt=" + i5 + ", inPos=" + i6 + ", rtkUsed=" + i7 + ", fixSta=" + i8 + ", locationType=" + i9 + ", signalType=" + i10 + ", coordinateSys=" + i11 + ")";
    }

    public final int component1() {
        return this.solState;
    }

    public final int component2() {
        return this.posType;
    }

    public final double component3() {
        return this.lat;
    }

    public final double component4() {
        return this.lon;
    }

    public final double component5() {
        return this.hgt;
    }

    public final float component6() {
        return this.latSigma;
    }

    public final float component7() {
        return this.lonSigma;
    }

    public final float component8() {
        return this.hgtSigma;
    }

    public final int component9() {
        return this.svCnt;
    }

    public final int component10() {
        return this.solnSVs;
    }

    public final int component11() {
        return this.gpsCnt;
    }

    public final int component12() {
        return this.beidouCnt;
    }

    public final int component13() {
        return this.glonassCnt;
    }

    public final int component14() {
        return this.galileoCnt;
    }

    public final int component15() {
        return this.inPos;
    }

    public final int component16() {
        return this.rtkUsed;
    }

    public final int component17() {
        return this.fixSta;
    }

    public final int component18() {
        return this.locationType;
    }

    @NotNull
    public final RTKSignalEnum component19() {
        return this.signalType;
    }

    @NotNull
    public final RTKCoordinateEnum component20() {
        return this.coordinateSys;
    }

    @NotNull
    public final RtkReportBean copy(int i, int i2, double d, double d2, double d3, float f, float f2, float f3, int i3, int i4, int i5, int i6, int i7, int i8, int i9, int i10, int i11, int i12, @NotNull RTKSignalEnum rTKSignalEnum, @NotNull RTKCoordinateEnum rTKCoordinateEnum) {
        Intrinsics.checkNotNullParameter(rTKSignalEnum, "signalType");
        Intrinsics.checkNotNullParameter(rTKCoordinateEnum, "coordinateSys");
        return new RtkReportBean(i, i2, d, d2, d3, f, f2, f3, i3, i4, i5, i6, i7, i8, i9, i10, i11, i12, rTKSignalEnum, rTKCoordinateEnum);
    }

    public int hashCode() {
        return this.coordinateSys.hashCode() + ((this.signalType.hashCode() + r0.a(this.locationType, r0.a(this.fixSta, r0.a(this.rtkUsed, r0.a(this.inPos, r0.a(this.galileoCnt, r0.a(this.glonassCnt, r0.a(this.beidouCnt, r0.a(this.gpsCnt, r0.a(this.solnSVs, r0.a(this.svCnt, y.a(this.hgtSigma, y.a(this.lonSigma, y.a(this.latSigma, t.a(this.hgt, t.a(this.lon, t.a(this.lat, r0.a(this.posType, Integer.hashCode(this.solState) * 31, 31), 31), 31), 31), 31), 31), 31), 31), 31), 31), 31), 31), 31), 31), 31), 31), 31)) * 31);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof RtkReportBean)) {
            return false;
        }
        RtkReportBean rtkReportBean = (RtkReportBean) obj;
        return this.solState == rtkReportBean.solState && this.posType == rtkReportBean.posType && Intrinsics.areEqual(Double.valueOf(this.lat), Double.valueOf(rtkReportBean.lat)) && Intrinsics.areEqual(Double.valueOf(this.lon), Double.valueOf(rtkReportBean.lon)) && Intrinsics.areEqual(Double.valueOf(this.hgt), Double.valueOf(rtkReportBean.hgt)) && Intrinsics.areEqual(Float.valueOf(this.latSigma), Float.valueOf(rtkReportBean.latSigma)) && Intrinsics.areEqual(Float.valueOf(this.lonSigma), Float.valueOf(rtkReportBean.lonSigma)) && Intrinsics.areEqual(Float.valueOf(this.hgtSigma), Float.valueOf(rtkReportBean.hgtSigma)) && this.svCnt == rtkReportBean.svCnt && this.solnSVs == rtkReportBean.solnSVs && this.gpsCnt == rtkReportBean.gpsCnt && this.beidouCnt == rtkReportBean.beidouCnt && this.glonassCnt == rtkReportBean.glonassCnt && this.galileoCnt == rtkReportBean.galileoCnt && this.inPos == rtkReportBean.inPos && this.rtkUsed == rtkReportBean.rtkUsed && this.fixSta == rtkReportBean.fixSta && this.locationType == rtkReportBean.locationType && this.signalType == rtkReportBean.signalType && this.coordinateSys == rtkReportBean.coordinateSys;
    }
}
