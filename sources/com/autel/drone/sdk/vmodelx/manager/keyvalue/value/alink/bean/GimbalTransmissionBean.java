package com.autel.drone.sdk.vmodelx.manager.keyvalue.value.alink.bean;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv = {1, 5, 1}, k = 1, xi = 48, d1 = {"�� \n\u0002\u0018\u0002\n\u0002\u0010��\n��\n\u0002\u0010\u000e\n��\n\u0002\u0010\b\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018��2\u00020\u0001B\u001b\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\u000b\u0010\u000f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0005HÆ\u0003J\u001f\u0010\u0011\u001a\u00020��2\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0015\u001a\u00020\u0005HÖ\u0001J\t\u0010\u0016\u001a\u00020\u0003HÖ\u0001R\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR\u001c\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000e¨\u0006\u0017"}, d2 = {"Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/alink/bean/GimbalTransmissionBean;", "", "label", "", "cameraId", "", "(Ljava/lang/String;I)V", "getCameraId", "()I", "setCameraId", "(I)V", "getLabel", "()Ljava/lang/String;", "setLabel", "(Ljava/lang/String;)V", "component1", "component2", "copy", "equals", "", "other", "hashCode", "toString", "expose_release"})
/* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/vmodelx/manager/keyvalue/value/alink/bean/GimbalTransmissionBean.class */
public final class GimbalTransmissionBean {

    @Nullable
    private String label;
    private int cameraId;

    public GimbalTransmissionBean(@Nullable String str, int i) {
        this.label = str;
        this.cameraId = i;
    }

    public /* synthetic */ GimbalTransmissionBean(String str, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? null : str, (i2 & 2) != 0 ? 0 : i);
    }

    public static /* synthetic */ GimbalTransmissionBean copy$default(GimbalTransmissionBean gimbalTransmissionBean, String str, int i, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = gimbalTransmissionBean.label;
        }
        if ((i2 & 2) != 0) {
            i = gimbalTransmissionBean.cameraId;
        }
        return gimbalTransmissionBean.copy(str, i);
    }

    public GimbalTransmissionBean() {
        this(null, 0, 3, null);
    }

    @Nullable
    public final String getLabel() {
        return this.label;
    }

    public final void setLabel(@Nullable String str) {
        this.label = str;
    }

    public final int getCameraId() {
        return this.cameraId;
    }

    public final void setCameraId(int i) {
        this.cameraId = i;
    }

    @Nullable
    public final String component1() {
        return this.label;
    }

    public final int component2() {
        return this.cameraId;
    }

    @NotNull
    public final GimbalTransmissionBean copy(@Nullable String str, int i) {
        return new GimbalTransmissionBean(str, i);
    }

    @NotNull
    public String toString() {
        return "GimbalTransmissionBean(label=" + this.label + ", cameraId=" + this.cameraId + ")";
    }

    public int hashCode() {
        String str = this.label;
        return Integer.hashCode(this.cameraId) + ((str == null ? 0 : str.hashCode()) * 31);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof GimbalTransmissionBean)) {
            return false;
        }
        GimbalTransmissionBean gimbalTransmissionBean = (GimbalTransmissionBean) obj;
        return Intrinsics.areEqual(this.label, gimbalTransmissionBean.label) && this.cameraId == gimbalTransmissionBean.cameraId;
    }
}
