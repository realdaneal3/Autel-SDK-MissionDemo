package com.autel.drone.sdk.vmodelx.manager.keyvalue.value.camera.bean;

import com.autel.base.proguard.r0;
import com.autel.base.proguard.t;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.camera.enums.ApertureModeEnum;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.camera.enums.ISOModeEnum;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.camera.enums.ShutterModeEnum;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.camera.enums.WhiteBalanceEnum;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv = {1, 5, 1}, k = 1, xi = 48, d1 = {"��H\n\u0002\u0018\u0002\n\u0002\u0010��\n��\n\u0002\u0010\b\n��\n\u0002\u0018\u0002\n��\n\u0002\u0018\u0002\n��\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0006\n��\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b4\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n��\b\u0086\b\u0018��2\u00020\u0001Bu\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007\u0012\b\b\u0002\u0010\b\u001a\u00020\t\u0012\b\b\u0002\u0010\n\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u000b\u001a\u00020\f\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u000e\u0012\b\b\u0002\u0010\u000f\u001a\u00020\f\u0012\b\b\u0002\u0010\u0010\u001a\u00020\u0011\u0012\b\b\u0002\u0010\u0012\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0013\u001a\u00020\u0003¢\u0006\u0002\u0010\u0014J\t\u00109\u001a\u00020\u0003HÆ\u0003J\t\u0010:\u001a\u00020\u0003HÆ\u0003J\t\u0010;\u001a\u00020\u0003HÆ\u0003J\t\u0010<\u001a\u00020\u0005HÆ\u0003J\t\u0010=\u001a\u00020\u0007HÆ\u0003J\t\u0010>\u001a\u00020\tHÆ\u0003J\t\u0010?\u001a\u00020\u0003HÆ\u0003J\t\u0010@\u001a\u00020\fHÆ\u0003J\u000b\u0010A\u001a\u0004\u0018\u00010\u000eHÆ\u0003J\t\u0010B\u001a\u00020\fHÆ\u0003J\t\u0010C\u001a\u00020\u0011HÆ\u0003Jy\u0010D\u001a\u00020��2\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\u00032\b\b\u0002\u0010\u000b\u001a\u00020\f2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u000e2\b\b\u0002\u0010\u000f\u001a\u00020\f2\b\b\u0002\u0010\u0010\u001a\u00020\u00112\b\b\u0002\u0010\u0012\u001a\u00020\u00032\b\b\u0002\u0010\u0013\u001a\u00020\u0003HÆ\u0001J\u0013\u0010E\u001a\u00020F2\b\u0010G\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010H\u001a\u00020\u0003HÖ\u0001J\t\u0010I\u001a\u00020JHÖ\u0001R\u001a\u0010\u0006\u001a\u00020\u0007X\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018R\u001a\u0010\u000b\u001a\u00020\fX\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001cR\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\b\u001d\u0010\u001e\"\u0004\b\u001f\u0010 R\u001a\u0010\u0012\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\b!\u0010\u001e\"\u0004\b\"\u0010 R\u001a\u0010\u000f\u001a\u00020\fX\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\b#\u0010\u001a\"\u0004\b$\u0010\u001cR\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\b%\u0010&\"\u0004\b'\u0010(R\u001a\u0010\n\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\b)\u0010\u001e\"\u0004\b*\u0010 R\u001a\u0010\b\u001a\u00020\tX\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\b+\u0010,\"\u0004\b-\u0010.R\u001c\u0010\r\u001a\u0004\u0018\u00010\u000eX\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\b/\u00100\"\u0004\b1\u00102R\u001a\u0010\u0010\u001a\u00020\u0011X\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\b3\u00104\"\u0004\b5\u00106R\u001a\u0010\u0013\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\b7\u0010\u001e\"\u0004\b8\u0010 ¨\u0006K"}, d2 = {"Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/camera/bean/ProfessionalParamInfoBean;", "", "cameraID", "", "isoMode", "Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/camera/enums/ISOModeEnum;", "apertureMode", "Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/camera/enums/ApertureModeEnum;", "shutterMode", "Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/camera/enums/ShutterModeEnum;", "isoValue", "apertureValue", "", "shutterSpeed", "Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/camera/bean/ShutterSpeedBean;", "exposureValue", "whiteMode", "Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/camera/enums/WhiteBalanceEnum;", "colorTemperature", "zoomValue", "(ILcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/camera/enums/ISOModeEnum;Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/camera/enums/ApertureModeEnum;Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/camera/enums/ShutterModeEnum;IDLcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/camera/bean/ShutterSpeedBean;DLcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/camera/enums/WhiteBalanceEnum;II)V", "getApertureMode", "()Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/camera/enums/ApertureModeEnum;", "setApertureMode", "(Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/camera/enums/ApertureModeEnum;)V", "getApertureValue", "()D", "setApertureValue", "(D)V", "getCameraID", "()I", "setCameraID", "(I)V", "getColorTemperature", "setColorTemperature", "getExposureValue", "setExposureValue", "getIsoMode", "()Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/camera/enums/ISOModeEnum;", "setIsoMode", "(Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/camera/enums/ISOModeEnum;)V", "getIsoValue", "setIsoValue", "getShutterMode", "()Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/camera/enums/ShutterModeEnum;", "setShutterMode", "(Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/camera/enums/ShutterModeEnum;)V", "getShutterSpeed", "()Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/camera/bean/ShutterSpeedBean;", "setShutterSpeed", "(Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/camera/bean/ShutterSpeedBean;)V", "getWhiteMode", "()Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/camera/enums/WhiteBalanceEnum;", "setWhiteMode", "(Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/camera/enums/WhiteBalanceEnum;)V", "getZoomValue", "setZoomValue", "component1", "component10", "component11", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "equals", "", "other", "hashCode", "toString", "", "expose_release"})
/* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/vmodelx/manager/keyvalue/value/camera/bean/ProfessionalParamInfoBean.class */
public final class ProfessionalParamInfoBean {
    private int cameraID;

    @NotNull
    private ISOModeEnum isoMode;

    @NotNull
    private ApertureModeEnum apertureMode;

    @NotNull
    private ShutterModeEnum shutterMode;
    private int isoValue;
    private double apertureValue;

    @Nullable
    private ShutterSpeedBean shutterSpeed;
    private double exposureValue;

    @NotNull
    private WhiteBalanceEnum whiteMode;
    private int colorTemperature;
    private int zoomValue;

    public ProfessionalParamInfoBean(int i, @NotNull ISOModeEnum iSOModeEnum, @NotNull ApertureModeEnum apertureModeEnum, @NotNull ShutterModeEnum shutterModeEnum, int i2, double d, @Nullable ShutterSpeedBean shutterSpeedBean, double d2, @NotNull WhiteBalanceEnum whiteBalanceEnum, int i3, int i4) {
        Intrinsics.checkNotNullParameter(iSOModeEnum, "isoMode");
        Intrinsics.checkNotNullParameter(apertureModeEnum, "apertureMode");
        Intrinsics.checkNotNullParameter(shutterModeEnum, "shutterMode");
        Intrinsics.checkNotNullParameter(whiteBalanceEnum, "whiteMode");
        this.cameraID = i;
        this.isoMode = iSOModeEnum;
        this.apertureMode = apertureModeEnum;
        this.shutterMode = shutterModeEnum;
        this.isoValue = i2;
        this.apertureValue = d;
        this.shutterSpeed = shutterSpeedBean;
        this.exposureValue = d2;
        this.whiteMode = whiteBalanceEnum;
        this.colorTemperature = i3;
        this.zoomValue = i4;
    }

    public /* synthetic */ ProfessionalParamInfoBean(int i, ISOModeEnum iSOModeEnum, ApertureModeEnum apertureModeEnum, ShutterModeEnum shutterModeEnum, int i2, double d, ShutterSpeedBean shutterSpeedBean, double d2, WhiteBalanceEnum whiteBalanceEnum, int i3, int i4, int i5, DefaultConstructorMarker defaultConstructorMarker) {
        this((i5 & 1) != 0 ? 0 : i, (i5 & 2) != 0 ? ISOModeEnum.AUTO : iSOModeEnum, (i5 & 4) != 0 ? ApertureModeEnum.AUTO : apertureModeEnum, (i5 & 8) != 0 ? ShutterModeEnum.AUTO : shutterModeEnum, (i5 & 16) != 0 ? 0 : i2, (i5 & 32) != 0 ? 0.0d : d, (i5 & 64) != 0 ? null : shutterSpeedBean, (i5 & 128) != 0 ? 0.0d : d2, (i5 & 256) != 0 ? WhiteBalanceEnum.UNKNOWN : whiteBalanceEnum, (i5 & 512) != 0 ? 0 : i3, (i5 & 1024) != 0 ? 0 : i4);
    }

    public static /* synthetic */ ProfessionalParamInfoBean copy$default(ProfessionalParamInfoBean professionalParamInfoBean, int i, ISOModeEnum iSOModeEnum, ApertureModeEnum apertureModeEnum, ShutterModeEnum shutterModeEnum, int i2, double d, ShutterSpeedBean shutterSpeedBean, double d2, WhiteBalanceEnum whiteBalanceEnum, int i3, int i4, int i5, Object obj) {
        if ((i5 & 1) != 0) {
            i = professionalParamInfoBean.cameraID;
        }
        if ((i5 & 2) != 0) {
            iSOModeEnum = professionalParamInfoBean.isoMode;
        }
        if ((i5 & 4) != 0) {
            apertureModeEnum = professionalParamInfoBean.apertureMode;
        }
        if ((i5 & 8) != 0) {
            shutterModeEnum = professionalParamInfoBean.shutterMode;
        }
        if ((i5 & 16) != 0) {
            i2 = professionalParamInfoBean.isoValue;
        }
        if ((i5 & 32) != 0) {
            d = professionalParamInfoBean.apertureValue;
        }
        if ((i5 & 64) != 0) {
            shutterSpeedBean = professionalParamInfoBean.shutterSpeed;
        }
        if ((i5 & 128) != 0) {
            d2 = professionalParamInfoBean.exposureValue;
        }
        if ((i5 & 256) != 0) {
            whiteBalanceEnum = professionalParamInfoBean.whiteMode;
        }
        if ((i5 & 512) != 0) {
            i3 = professionalParamInfoBean.colorTemperature;
        }
        if ((i5 & 1024) != 0) {
            i4 = professionalParamInfoBean.zoomValue;
        }
        return professionalParamInfoBean.copy(i, iSOModeEnum, apertureModeEnum, shutterModeEnum, i2, d, shutterSpeedBean, d2, whiteBalanceEnum, i3, i4);
    }

    public ProfessionalParamInfoBean() {
        this(0, null, null, null, 0, 0.0d, null, 0.0d, null, 0, 0, 2047, null);
    }

    public final int getCameraID() {
        return this.cameraID;
    }

    public final void setCameraID(int i) {
        this.cameraID = i;
    }

    @NotNull
    public final ISOModeEnum getIsoMode() {
        return this.isoMode;
    }

    public final void setIsoMode(@NotNull ISOModeEnum iSOModeEnum) {
        Intrinsics.checkNotNullParameter(iSOModeEnum, "<set-?>");
        this.isoMode = iSOModeEnum;
    }

    @NotNull
    public final ApertureModeEnum getApertureMode() {
        return this.apertureMode;
    }

    public final void setApertureMode(@NotNull ApertureModeEnum apertureModeEnum) {
        Intrinsics.checkNotNullParameter(apertureModeEnum, "<set-?>");
        this.apertureMode = apertureModeEnum;
    }

    @NotNull
    public final ShutterModeEnum getShutterMode() {
        return this.shutterMode;
    }

    public final void setShutterMode(@NotNull ShutterModeEnum shutterModeEnum) {
        Intrinsics.checkNotNullParameter(shutterModeEnum, "<set-?>");
        this.shutterMode = shutterModeEnum;
    }

    public final int getIsoValue() {
        return this.isoValue;
    }

    public final void setIsoValue(int i) {
        this.isoValue = i;
    }

    public final double getApertureValue() {
        return this.apertureValue;
    }

    public final void setApertureValue(double d) {
        this.apertureValue = d;
    }

    @Nullable
    public final ShutterSpeedBean getShutterSpeed() {
        return this.shutterSpeed;
    }

    public final void setShutterSpeed(@Nullable ShutterSpeedBean shutterSpeedBean) {
        this.shutterSpeed = shutterSpeedBean;
    }

    public final double getExposureValue() {
        return this.exposureValue;
    }

    public final void setExposureValue(double d) {
        this.exposureValue = d;
    }

    @NotNull
    public final WhiteBalanceEnum getWhiteMode() {
        return this.whiteMode;
    }

    public final void setWhiteMode(@NotNull WhiteBalanceEnum whiteBalanceEnum) {
        Intrinsics.checkNotNullParameter(whiteBalanceEnum, "<set-?>");
        this.whiteMode = whiteBalanceEnum;
    }

    public final int getColorTemperature() {
        return this.colorTemperature;
    }

    public final void setColorTemperature(int i) {
        this.colorTemperature = i;
    }

    public final int getZoomValue() {
        return this.zoomValue;
    }

    public final void setZoomValue(int i) {
        this.zoomValue = i;
    }

    public final int component1() {
        return this.cameraID;
    }

    @NotNull
    public final ISOModeEnum component2() {
        return this.isoMode;
    }

    @NotNull
    public final ApertureModeEnum component3() {
        return this.apertureMode;
    }

    @NotNull
    public final ShutterModeEnum component4() {
        return this.shutterMode;
    }

    public final int component5() {
        return this.isoValue;
    }

    public final double component6() {
        return this.apertureValue;
    }

    @Nullable
    public final ShutterSpeedBean component7() {
        return this.shutterSpeed;
    }

    public final double component8() {
        return this.exposureValue;
    }

    @NotNull
    public final WhiteBalanceEnum component9() {
        return this.whiteMode;
    }

    public final int component10() {
        return this.colorTemperature;
    }

    public final int component11() {
        return this.zoomValue;
    }

    @NotNull
    public final ProfessionalParamInfoBean copy(int i, @NotNull ISOModeEnum iSOModeEnum, @NotNull ApertureModeEnum apertureModeEnum, @NotNull ShutterModeEnum shutterModeEnum, int i2, double d, @Nullable ShutterSpeedBean shutterSpeedBean, double d2, @NotNull WhiteBalanceEnum whiteBalanceEnum, int i3, int i4) {
        Intrinsics.checkNotNullParameter(iSOModeEnum, "isoMode");
        Intrinsics.checkNotNullParameter(apertureModeEnum, "apertureMode");
        Intrinsics.checkNotNullParameter(shutterModeEnum, "shutterMode");
        Intrinsics.checkNotNullParameter(whiteBalanceEnum, "whiteMode");
        return new ProfessionalParamInfoBean(i, iSOModeEnum, apertureModeEnum, shutterModeEnum, i2, d, shutterSpeedBean, d2, whiteBalanceEnum, i3, i4);
    }

    @NotNull
    public String toString() {
        int i = this.cameraID;
        ISOModeEnum iSOModeEnum = this.isoMode;
        ApertureModeEnum apertureModeEnum = this.apertureMode;
        ShutterModeEnum shutterModeEnum = this.shutterMode;
        int i2 = this.isoValue;
        double d = this.apertureValue;
        ShutterSpeedBean shutterSpeedBean = this.shutterSpeed;
        double d2 = this.exposureValue;
        WhiteBalanceEnum whiteBalanceEnum = this.whiteMode;
        int i3 = this.colorTemperature;
        int i4 = this.zoomValue;
        return "ProfessionalParamInfoBean(cameraID=" + i + ", isoMode=" + iSOModeEnum + ", apertureMode=" + apertureModeEnum + ", shutterMode=" + shutterModeEnum + ", isoValue=" + i2 + ", apertureValue=" + d + ", shutterSpeed=" + i + ", exposureValue=" + shutterSpeedBean + ", whiteMode=" + d2 + ", colorTemperature=" + i + ", zoomValue=" + whiteBalanceEnum + ")";
    }

    public int hashCode() {
        int iA = t.a(this.apertureValue, r0.a(this.isoValue, (this.shutterMode.hashCode() + ((this.apertureMode.hashCode() + ((this.isoMode.hashCode() + (Integer.hashCode(this.cameraID) * 31)) * 31)) * 31)) * 31, 31), 31);
        ShutterSpeedBean shutterSpeedBean = this.shutterSpeed;
        return Integer.hashCode(this.zoomValue) + r0.a(this.colorTemperature, (this.whiteMode.hashCode() + t.a(this.exposureValue, (iA + (shutterSpeedBean == null ? 0 : shutterSpeedBean.hashCode())) * 31, 31)) * 31, 31);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ProfessionalParamInfoBean)) {
            return false;
        }
        ProfessionalParamInfoBean professionalParamInfoBean = (ProfessionalParamInfoBean) obj;
        return this.cameraID == professionalParamInfoBean.cameraID && this.isoMode == professionalParamInfoBean.isoMode && this.apertureMode == professionalParamInfoBean.apertureMode && this.shutterMode == professionalParamInfoBean.shutterMode && this.isoValue == professionalParamInfoBean.isoValue && Intrinsics.areEqual(Double.valueOf(this.apertureValue), Double.valueOf(professionalParamInfoBean.apertureValue)) && Intrinsics.areEqual(this.shutterSpeed, professionalParamInfoBean.shutterSpeed) && Intrinsics.areEqual(Double.valueOf(this.exposureValue), Double.valueOf(professionalParamInfoBean.exposureValue)) && this.whiteMode == professionalParamInfoBean.whiteMode && this.colorTemperature == professionalParamInfoBean.colorTemperature && this.zoomValue == professionalParamInfoBean.zoomValue;
    }
}
