package com.autel.drone.sdk.vmodelx.manager.keyvalue.value.camera.bean;

import com.autel.base.proguard.t;
import com.autel.base.proguard.y;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.camera.enums.CameraWorkModeEnum;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.camera.enums.DisplayModeEnum;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.camera.enums.PatternModeEnum;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.camera.enums.RecordModeEnum;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.camera.enums.StorageTypeEnum;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.camera.enums.SystemStatusEnum;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.camera.enums.TakePhotoModeEnum;
import io.netty.channel.internal.ChannelUtils;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv = {1, 5, 1}, k = 1, xi = 48, d1 = {"��Z\n\u0002\u0018\u0002\n\u0002\u0010��\n��\n\u0002\u0010\u000e\n��\n\u0002\u0018\u0002\n��\n\u0002\u0018\u0002\n��\n\u0002\u0018\u0002\n��\n\u0002\u0018\u0002\n��\n\u0002\u0018\u0002\n��\n\u0002\u0018\u0002\n��\n\u0002\u0018\u0002\n��\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b@\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018��2\u00020\u0001B\u0089\u0001\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007\u0012\b\b\u0002\u0010\b\u001a\u00020\t\u0012\b\b\u0002\u0010\n\u001a\u00020\u000b\u0012\b\b\u0002\u0010\f\u001a\u00020\r\u0012\b\b\u0002\u0010\u000e\u001a\u00020\u000f\u0012\b\b\u0002\u0010\u0010\u001a\u00020\u0011\u0012\b\b\u0002\u0010\u0012\u001a\u00020\u0013\u0012\b\b\u0002\u0010\u0014\u001a\u00020\u0013\u0012\b\b\u0002\u0010\u0015\u001a\u00020\u0016\u0012\b\b\u0002\u0010\u0017\u001a\u00020\u0016\u0012\b\b\u0002\u0010\u0018\u001a\u00020\u0019¢\u0006\u0002\u0010\u001aJ\u000b\u0010K\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010L\u001a\u00020\u0013HÆ\u0003J\t\u0010M\u001a\u00020\u0016HÆ\u0003J\t\u0010N\u001a\u00020\u0016HÆ\u0003J\t\u0010O\u001a\u00020\u0019HÆ\u0003J\t\u0010P\u001a\u00020\u0005HÆ\u0003J\t\u0010Q\u001a\u00020\u0007HÆ\u0003J\t\u0010R\u001a\u00020\tHÆ\u0003J\t\u0010S\u001a\u00020\u000bHÆ\u0003J\t\u0010T\u001a\u00020\rHÆ\u0003J\t\u0010U\u001a\u00020\u000fHÆ\u0003J\t\u0010V\u001a\u00020\u0011HÆ\u0003J\t\u0010W\u001a\u00020\u0013HÆ\u0003J\u008d\u0001\u0010X\u001a\u00020��2\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\u000b2\b\b\u0002\u0010\f\u001a\u00020\r2\b\b\u0002\u0010\u000e\u001a\u00020\u000f2\b\b\u0002\u0010\u0010\u001a\u00020\u00112\b\b\u0002\u0010\u0012\u001a\u00020\u00132\b\b\u0002\u0010\u0014\u001a\u00020\u00132\b\b\u0002\u0010\u0015\u001a\u00020\u00162\b\b\u0002\u0010\u0017\u001a\u00020\u00162\b\b\u0002\u0010\u0018\u001a\u00020\u0019HÆ\u0001J\u0013\u0010Y\u001a\u00020Z2\b\u0010[\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\\\u001a\u00020\u0019HÖ\u0001J\t\u0010]\u001a\u00020\u0003HÖ\u0001R\u001a\u0010\u0006\u001a\u00020\u0007X\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\b\u001b\u0010\u001c\"\u0004\b\u001d\u0010\u001eR\u001c\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\b\u001f\u0010 \"\u0004\b!\u0010\"R\u001a\u0010\n\u001a\u00020\u000bX\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\b#\u0010$\"\u0004\b%\u0010&R\u001a\u0010\u0017\u001a\u00020\u0016X\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\b'\u0010(\"\u0004\b)\u0010*R\u001a\u0010\u0012\u001a\u00020\u0013X\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\b+\u0010,\"\u0004\b-\u0010.R\u001a\u0010\u0014\u001a\u00020\u0013X\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\b/\u0010,\"\u0004\b0\u0010.R\u001a\u0010\b\u001a\u00020\tX\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\b1\u00102\"\u0004\b3\u00104R\u001a\u0010\u0018\u001a\u00020\u0019X\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\b5\u00106\"\u0004\b7\u00108R\u001a\u0010\u000e\u001a\u00020\u000fX\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\b9\u0010:\"\u0004\b;\u0010<R\u001a\u0010\u0015\u001a\u00020\u0016X\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\b=\u0010(\"\u0004\b>\u0010*R\u001a\u0010\f\u001a\u00020\rX\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\b?\u0010@\"\u0004\bA\u0010BR\u001a\u0010\u0010\u001a\u00020\u0011X\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\bC\u0010D\"\u0004\bE\u0010FR\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\bG\u0010H\"\u0004\bI\u0010J¨\u0006^"}, d2 = {"Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/camera/bean/CameraStatusBean;", "", "deviceType", "", "systemStatus", "Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/camera/enums/SystemStatusEnum;", "currentMode", "Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/camera/enums/CameraWorkModeEnum;", "pattern", "Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/camera/enums/PatternModeEnum;", "displayMode", "Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/camera/enums/DisplayModeEnum;", "recordMode", "Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/camera/enums/RecordModeEnum;", "photoTakingMode", "Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/camera/enums/TakePhotoModeEnum;", "storageType", "Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/camera/enums/StorageTypeEnum;", "fovH", "", "fovV", "pixelSize", "", "focalLength", "photoIntervalMin", "", "(Ljava/lang/String;Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/camera/enums/SystemStatusEnum;Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/camera/enums/CameraWorkModeEnum;Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/camera/enums/PatternModeEnum;Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/camera/enums/DisplayModeEnum;Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/camera/enums/RecordModeEnum;Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/camera/enums/TakePhotoModeEnum;Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/camera/enums/StorageTypeEnum;FFDDI)V", "getCurrentMode", "()Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/camera/enums/CameraWorkModeEnum;", "setCurrentMode", "(Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/camera/enums/CameraWorkModeEnum;)V", "getDeviceType", "()Ljava/lang/String;", "setDeviceType", "(Ljava/lang/String;)V", "getDisplayMode", "()Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/camera/enums/DisplayModeEnum;", "setDisplayMode", "(Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/camera/enums/DisplayModeEnum;)V", "getFocalLength", "()D", "setFocalLength", "(D)V", "getFovH", "()F", "setFovH", "(F)V", "getFovV", "setFovV", "getPattern", "()Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/camera/enums/PatternModeEnum;", "setPattern", "(Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/camera/enums/PatternModeEnum;)V", "getPhotoIntervalMin", "()I", "setPhotoIntervalMin", "(I)V", "getPhotoTakingMode", "()Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/camera/enums/TakePhotoModeEnum;", "setPhotoTakingMode", "(Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/camera/enums/TakePhotoModeEnum;)V", "getPixelSize", "setPixelSize", "getRecordMode", "()Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/camera/enums/RecordModeEnum;", "setRecordMode", "(Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/camera/enums/RecordModeEnum;)V", "getStorageType", "()Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/camera/enums/StorageTypeEnum;", "setStorageType", "(Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/camera/enums/StorageTypeEnum;)V", "getSystemStatus", "()Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/camera/enums/SystemStatusEnum;", "setSystemStatus", "(Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/camera/enums/SystemStatusEnum;)V", "component1", "component10", "component11", "component12", "component13", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "equals", "", "other", "hashCode", "toString", "expose_release"})
/* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/vmodelx/manager/keyvalue/value/camera/bean/CameraStatusBean.class */
public final class CameraStatusBean {

    @Nullable
    private String deviceType;

    @NotNull
    private SystemStatusEnum systemStatus;

    @NotNull
    private CameraWorkModeEnum currentMode;

    @NotNull
    private PatternModeEnum pattern;

    @NotNull
    private DisplayModeEnum displayMode;

    @NotNull
    private RecordModeEnum recordMode;

    @NotNull
    private TakePhotoModeEnum photoTakingMode;

    @NotNull
    private StorageTypeEnum storageType;
    private float fovH;
    private float fovV;
    private double pixelSize;
    private double focalLength;
    private int photoIntervalMin;

    public CameraStatusBean(@Nullable String str, @NotNull SystemStatusEnum systemStatusEnum, @NotNull CameraWorkModeEnum cameraWorkModeEnum, @NotNull PatternModeEnum patternModeEnum, @NotNull DisplayModeEnum displayModeEnum, @NotNull RecordModeEnum recordModeEnum, @NotNull TakePhotoModeEnum takePhotoModeEnum, @NotNull StorageTypeEnum storageTypeEnum, float f, float f2, double d, double d2, int i) {
        Intrinsics.checkNotNullParameter(systemStatusEnum, "systemStatus");
        Intrinsics.checkNotNullParameter(cameraWorkModeEnum, "currentMode");
        Intrinsics.checkNotNullParameter(patternModeEnum, "pattern");
        Intrinsics.checkNotNullParameter(displayModeEnum, "displayMode");
        Intrinsics.checkNotNullParameter(recordModeEnum, "recordMode");
        Intrinsics.checkNotNullParameter(takePhotoModeEnum, "photoTakingMode");
        Intrinsics.checkNotNullParameter(storageTypeEnum, "storageType");
        this.deviceType = str;
        this.systemStatus = systemStatusEnum;
        this.currentMode = cameraWorkModeEnum;
        this.pattern = patternModeEnum;
        this.displayMode = displayModeEnum;
        this.recordMode = recordModeEnum;
        this.photoTakingMode = takePhotoModeEnum;
        this.storageType = storageTypeEnum;
        this.fovH = f;
        this.fovV = f2;
        this.pixelSize = d;
        this.focalLength = d2;
        this.photoIntervalMin = i;
    }

    public /* synthetic */ CameraStatusBean(String str, SystemStatusEnum systemStatusEnum, CameraWorkModeEnum cameraWorkModeEnum, PatternModeEnum patternModeEnum, DisplayModeEnum displayModeEnum, RecordModeEnum recordModeEnum, TakePhotoModeEnum takePhotoModeEnum, StorageTypeEnum storageTypeEnum, float f, float f2, double d, double d2, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? null : str, (i2 & 2) != 0 ? SystemStatusEnum.UNKNOWN : systemStatusEnum, (i2 & 4) != 0 ? CameraWorkModeEnum.UNKNOWN : cameraWorkModeEnum, (i2 & 8) != 0 ? PatternModeEnum.UNKNOWN : patternModeEnum, (i2 & 16) != 0 ? DisplayModeEnum.UNKNOWN : displayModeEnum, (i2 & 32) != 0 ? RecordModeEnum.UNKNOWN : recordModeEnum, (i2 & 64) != 0 ? TakePhotoModeEnum.UNKNOWN : takePhotoModeEnum, (i2 & 128) != 0 ? StorageTypeEnum.UNKNOWN : storageTypeEnum, (i2 & 256) != 0 ? 0.0f : f, (i2 & 512) != 0 ? 0.0f : f2, (i2 & 1024) != 0 ? 0.0d : d, (i2 & 2048) != 0 ? 0.0d : d2, (i2 & ChannelUtils.MAX_BYTES_PER_GATHERING_WRITE_ATTEMPTED_LOW_THRESHOLD) != 0 ? 0 : i);
    }

    public static /* synthetic */ CameraStatusBean copy$default(CameraStatusBean cameraStatusBean, String str, SystemStatusEnum systemStatusEnum, CameraWorkModeEnum cameraWorkModeEnum, PatternModeEnum patternModeEnum, DisplayModeEnum displayModeEnum, RecordModeEnum recordModeEnum, TakePhotoModeEnum takePhotoModeEnum, StorageTypeEnum storageTypeEnum, float f, float f2, double d, double d2, int i, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = cameraStatusBean.deviceType;
        }
        if ((i2 & 2) != 0) {
            systemStatusEnum = cameraStatusBean.systemStatus;
        }
        if ((i2 & 4) != 0) {
            cameraWorkModeEnum = cameraStatusBean.currentMode;
        }
        if ((i2 & 8) != 0) {
            patternModeEnum = cameraStatusBean.pattern;
        }
        if ((i2 & 16) != 0) {
            displayModeEnum = cameraStatusBean.displayMode;
        }
        if ((i2 & 32) != 0) {
            recordModeEnum = cameraStatusBean.recordMode;
        }
        if ((i2 & 64) != 0) {
            takePhotoModeEnum = cameraStatusBean.photoTakingMode;
        }
        if ((i2 & 128) != 0) {
            storageTypeEnum = cameraStatusBean.storageType;
        }
        if ((i2 & 256) != 0) {
            f = cameraStatusBean.fovH;
        }
        if ((i2 & 512) != 0) {
            f2 = cameraStatusBean.fovV;
        }
        if ((i2 & 1024) != 0) {
            d = cameraStatusBean.pixelSize;
        }
        if ((i2 & 2048) != 0) {
            d2 = cameraStatusBean.focalLength;
        }
        if ((i2 & ChannelUtils.MAX_BYTES_PER_GATHERING_WRITE_ATTEMPTED_LOW_THRESHOLD) != 0) {
            i = cameraStatusBean.photoIntervalMin;
        }
        return cameraStatusBean.copy(str, systemStatusEnum, cameraWorkModeEnum, patternModeEnum, displayModeEnum, recordModeEnum, takePhotoModeEnum, storageTypeEnum, f, f2, d, d2, i);
    }

    public CameraStatusBean() {
        this(null, null, null, null, null, null, null, null, 0.0f, 0.0f, 0.0d, 0.0d, 0, 8191, null);
    }

    @Nullable
    public final String getDeviceType() {
        return this.deviceType;
    }

    public final void setDeviceType(@Nullable String str) {
        this.deviceType = str;
    }

    @NotNull
    public final SystemStatusEnum getSystemStatus() {
        return this.systemStatus;
    }

    public final void setSystemStatus(@NotNull SystemStatusEnum systemStatusEnum) {
        Intrinsics.checkNotNullParameter(systemStatusEnum, "<set-?>");
        this.systemStatus = systemStatusEnum;
    }

    @NotNull
    public final CameraWorkModeEnum getCurrentMode() {
        return this.currentMode;
    }

    public final void setCurrentMode(@NotNull CameraWorkModeEnum cameraWorkModeEnum) {
        Intrinsics.checkNotNullParameter(cameraWorkModeEnum, "<set-?>");
        this.currentMode = cameraWorkModeEnum;
    }

    @NotNull
    public final PatternModeEnum getPattern() {
        return this.pattern;
    }

    public final void setPattern(@NotNull PatternModeEnum patternModeEnum) {
        Intrinsics.checkNotNullParameter(patternModeEnum, "<set-?>");
        this.pattern = patternModeEnum;
    }

    @NotNull
    public final DisplayModeEnum getDisplayMode() {
        return this.displayMode;
    }

    public final void setDisplayMode(@NotNull DisplayModeEnum displayModeEnum) {
        Intrinsics.checkNotNullParameter(displayModeEnum, "<set-?>");
        this.displayMode = displayModeEnum;
    }

    @NotNull
    public final RecordModeEnum getRecordMode() {
        return this.recordMode;
    }

    public final void setRecordMode(@NotNull RecordModeEnum recordModeEnum) {
        Intrinsics.checkNotNullParameter(recordModeEnum, "<set-?>");
        this.recordMode = recordModeEnum;
    }

    @NotNull
    public final TakePhotoModeEnum getPhotoTakingMode() {
        return this.photoTakingMode;
    }

    public final void setPhotoTakingMode(@NotNull TakePhotoModeEnum takePhotoModeEnum) {
        Intrinsics.checkNotNullParameter(takePhotoModeEnum, "<set-?>");
        this.photoTakingMode = takePhotoModeEnum;
    }

    @NotNull
    public final StorageTypeEnum getStorageType() {
        return this.storageType;
    }

    public final void setStorageType(@NotNull StorageTypeEnum storageTypeEnum) {
        Intrinsics.checkNotNullParameter(storageTypeEnum, "<set-?>");
        this.storageType = storageTypeEnum;
    }

    public final float getFovH() {
        return this.fovH;
    }

    public final void setFovH(float f) {
        this.fovH = f;
    }

    public final float getFovV() {
        return this.fovV;
    }

    public final void setFovV(float f) {
        this.fovV = f;
    }

    public final double getPixelSize() {
        return this.pixelSize;
    }

    public final void setPixelSize(double d) {
        this.pixelSize = d;
    }

    public final double getFocalLength() {
        return this.focalLength;
    }

    public final void setFocalLength(double d) {
        this.focalLength = d;
    }

    public final int getPhotoIntervalMin() {
        return this.photoIntervalMin;
    }

    public final void setPhotoIntervalMin(int i) {
        this.photoIntervalMin = i;
    }

    @Nullable
    public final String component1() {
        return this.deviceType;
    }

    @NotNull
    public final SystemStatusEnum component2() {
        return this.systemStatus;
    }

    @NotNull
    public final CameraWorkModeEnum component3() {
        return this.currentMode;
    }

    @NotNull
    public final PatternModeEnum component4() {
        return this.pattern;
    }

    @NotNull
    public final DisplayModeEnum component5() {
        return this.displayMode;
    }

    @NotNull
    public final RecordModeEnum component6() {
        return this.recordMode;
    }

    @NotNull
    public final TakePhotoModeEnum component7() {
        return this.photoTakingMode;
    }

    @NotNull
    public final StorageTypeEnum component8() {
        return this.storageType;
    }

    public final float component9() {
        return this.fovH;
    }

    public final float component10() {
        return this.fovV;
    }

    public final double component11() {
        return this.pixelSize;
    }

    public final double component12() {
        return this.focalLength;
    }

    public final int component13() {
        return this.photoIntervalMin;
    }

    @NotNull
    public final CameraStatusBean copy(@Nullable String str, @NotNull SystemStatusEnum systemStatusEnum, @NotNull CameraWorkModeEnum cameraWorkModeEnum, @NotNull PatternModeEnum patternModeEnum, @NotNull DisplayModeEnum displayModeEnum, @NotNull RecordModeEnum recordModeEnum, @NotNull TakePhotoModeEnum takePhotoModeEnum, @NotNull StorageTypeEnum storageTypeEnum, float f, float f2, double d, double d2, int i) {
        Intrinsics.checkNotNullParameter(systemStatusEnum, "systemStatus");
        Intrinsics.checkNotNullParameter(cameraWorkModeEnum, "currentMode");
        Intrinsics.checkNotNullParameter(patternModeEnum, "pattern");
        Intrinsics.checkNotNullParameter(displayModeEnum, "displayMode");
        Intrinsics.checkNotNullParameter(recordModeEnum, "recordMode");
        Intrinsics.checkNotNullParameter(takePhotoModeEnum, "photoTakingMode");
        Intrinsics.checkNotNullParameter(storageTypeEnum, "storageType");
        return new CameraStatusBean(str, systemStatusEnum, cameraWorkModeEnum, patternModeEnum, displayModeEnum, recordModeEnum, takePhotoModeEnum, storageTypeEnum, f, f2, d, d2, i);
    }

    @NotNull
    public String toString() {
        String str = this.deviceType;
        SystemStatusEnum systemStatusEnum = this.systemStatus;
        CameraWorkModeEnum cameraWorkModeEnum = this.currentMode;
        PatternModeEnum patternModeEnum = this.pattern;
        DisplayModeEnum displayModeEnum = this.displayMode;
        RecordModeEnum recordModeEnum = this.recordMode;
        TakePhotoModeEnum takePhotoModeEnum = this.photoTakingMode;
        StorageTypeEnum storageTypeEnum = this.storageType;
        float f = this.fovH;
        float f2 = this.fovV;
        double d = this.pixelSize;
        double d2 = this.focalLength;
        int i = this.photoIntervalMin;
        return "CameraStatusBean(deviceType=" + str + ", systemStatus=" + systemStatusEnum + ", currentMode=" + cameraWorkModeEnum + ", pattern=" + patternModeEnum + ", displayMode=" + displayModeEnum + ", recordMode=" + recordModeEnum + ", photoTakingMode=" + takePhotoModeEnum + ", storageType=" + storageTypeEnum + ", fovH=" + f + ", fovV=" + f2 + ", pixelSize=" + d + ", focalLength=" + str + ", photoIntervalMin=" + d2 + ")";
    }

    public int hashCode() {
        String str = this.deviceType;
        int iHashCode = str == null ? 0 : str.hashCode();
        int iHashCode2 = this.systemStatus.hashCode();
        int iHashCode3 = this.currentMode.hashCode();
        int iHashCode4 = this.pattern.hashCode();
        int iHashCode5 = this.displayMode.hashCode();
        int iHashCode6 = this.recordMode.hashCode();
        int iHashCode7 = this.photoTakingMode.hashCode();
        return Integer.hashCode(this.photoIntervalMin) + t.a(this.focalLength, t.a(this.pixelSize, y.a(this.fovV, y.a(this.fovH, (this.storageType.hashCode() + ((iHashCode7 + ((iHashCode6 + ((iHashCode5 + ((iHashCode4 + ((iHashCode3 + ((iHashCode2 + (iHashCode * 31)) * 31)) * 31)) * 31)) * 31)) * 31)) * 31)) * 31, 31), 31), 31), 31);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof CameraStatusBean)) {
            return false;
        }
        CameraStatusBean cameraStatusBean = (CameraStatusBean) obj;
        return Intrinsics.areEqual(this.deviceType, cameraStatusBean.deviceType) && this.systemStatus == cameraStatusBean.systemStatus && this.currentMode == cameraStatusBean.currentMode && this.pattern == cameraStatusBean.pattern && this.displayMode == cameraStatusBean.displayMode && this.recordMode == cameraStatusBean.recordMode && this.photoTakingMode == cameraStatusBean.photoTakingMode && this.storageType == cameraStatusBean.storageType && Intrinsics.areEqual(Float.valueOf(this.fovH), Float.valueOf(cameraStatusBean.fovH)) && Intrinsics.areEqual(Float.valueOf(this.fovV), Float.valueOf(cameraStatusBean.fovV)) && Intrinsics.areEqual(Double.valueOf(this.pixelSize), Double.valueOf(cameraStatusBean.pixelSize)) && Intrinsics.areEqual(Double.valueOf(this.focalLength), Double.valueOf(cameraStatusBean.focalLength)) && this.photoIntervalMin == cameraStatusBean.photoIntervalMin;
    }
}
