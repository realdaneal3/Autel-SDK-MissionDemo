package com.autel.drone.sdk.vmodelx.manager.keyvalue.value.rtk.bean;

import com.autel.base.proguard.r0;
import com.google.protobuf.ByteString;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv = {1, 5, 1}, k = 1, xi = 48, d1 = {"��(\n\u0002\u0018\u0002\n\u0002\u0010��\n��\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0016\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n��\b\u0086\b\u0018��2\u00020\u0001B7\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0007\u001a\u00020\b¢\u0006\u0002\u0010\tJ\t\u0010\u0018\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0019\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001a\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001b\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001c\u001a\u00020\bHÆ\u0003J;\u0010\u001d\u001a\u00020��2\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\bHÆ\u0001J\u0013\u0010\u001e\u001a\u00020\u001f2\b\u0010 \u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010!\u001a\u00020\u0003HÖ\u0001J\b\u0010\"\u001a\u00020#H\u0016R\u001a\u0010\u0007\u001a\u00020\bX\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\rR\u001a\u0010\u0005\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R\u001a\u0010\u0006\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\b\u0012\u0010\u000f\"\u0004\b\u0013\u0010\u0011R\u001a\u0010\u0004\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\b\u0014\u0010\u000f\"\u0004\b\u0015\u0010\u0011R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\b\u0016\u0010\u000f\"\u0004\b\u0017\u0010\u0011¨\u0006$"}, d2 = {"Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/rtk/bean/RtkRtcmDataBean;", "", "rtcmSource", "", "rtcmPackageSerial", "rtcmPackageCnt", "rtcmPackageIdx", "rtcmData", "Lcom/google/protobuf/ByteString;", "(IIIILcom/google/protobuf/ByteString;)V", "getRtcmData", "()Lcom/google/protobuf/ByteString;", "setRtcmData", "(Lcom/google/protobuf/ByteString;)V", "getRtcmPackageCnt", "()I", "setRtcmPackageCnt", "(I)V", "getRtcmPackageIdx", "setRtcmPackageIdx", "getRtcmPackageSerial", "setRtcmPackageSerial", "getRtcmSource", "setRtcmSource", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "hashCode", "toString", "", "expose_release"})
/* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/vmodelx/manager/keyvalue/value/rtk/bean/RtkRtcmDataBean.class */
public final class RtkRtcmDataBean {
    private int rtcmSource;
    private int rtcmPackageSerial;
    private int rtcmPackageCnt;
    private int rtcmPackageIdx;

    @NotNull
    private ByteString rtcmData;

    public RtkRtcmDataBean(int i, int i2, int i3, int i4, @NotNull ByteString byteString) {
        Intrinsics.checkNotNullParameter(byteString, "rtcmData");
        this.rtcmSource = i;
        this.rtcmPackageSerial = i2;
        this.rtcmPackageCnt = i3;
        this.rtcmPackageIdx = i4;
        this.rtcmData = byteString;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ RtkRtcmDataBean(int i, int i2, int i3, int i4, ByteString byteString, int i5, DefaultConstructorMarker defaultConstructorMarker) {
        i = (i5 & 1) != 0 ? 0 : i;
        i2 = (i5 & 2) != 0 ? 0 : i2;
        i3 = (i5 & 4) != 0 ? 0 : i3;
        i4 = (i5 & 8) != 0 ? 0 : i4;
        if ((i5 & 16) != 0) {
            ByteString byteString2 = ByteString.EMPTY;
            byteString = byteString2;
            Intrinsics.checkNotNullExpressionValue(byteString2, "EMPTY");
        }
        this(i, i2, i3, i4, byteString);
    }

    public static /* synthetic */ RtkRtcmDataBean copy$default(RtkRtcmDataBean rtkRtcmDataBean, int i, int i2, int i3, int i4, ByteString byteString, int i5, Object obj) {
        if ((i5 & 1) != 0) {
            i = rtkRtcmDataBean.rtcmSource;
        }
        if ((i5 & 2) != 0) {
            i2 = rtkRtcmDataBean.rtcmPackageSerial;
        }
        if ((i5 & 4) != 0) {
            i3 = rtkRtcmDataBean.rtcmPackageCnt;
        }
        if ((i5 & 8) != 0) {
            i4 = rtkRtcmDataBean.rtcmPackageIdx;
        }
        if ((i5 & 16) != 0) {
            byteString = rtkRtcmDataBean.rtcmData;
        }
        return rtkRtcmDataBean.copy(i, i2, i3, i4, byteString);
    }

    public RtkRtcmDataBean() {
        this(0, 0, 0, 0, null, 31, null);
    }

    public final int getRtcmSource() {
        return this.rtcmSource;
    }

    public final void setRtcmSource(int i) {
        this.rtcmSource = i;
    }

    public final int getRtcmPackageSerial() {
        return this.rtcmPackageSerial;
    }

    public final void setRtcmPackageSerial(int i) {
        this.rtcmPackageSerial = i;
    }

    public final int getRtcmPackageCnt() {
        return this.rtcmPackageCnt;
    }

    public final void setRtcmPackageCnt(int i) {
        this.rtcmPackageCnt = i;
    }

    public final int getRtcmPackageIdx() {
        return this.rtcmPackageIdx;
    }

    public final void setRtcmPackageIdx(int i) {
        this.rtcmPackageIdx = i;
    }

    @NotNull
    public final ByteString getRtcmData() {
        return this.rtcmData;
    }

    public final void setRtcmData(@NotNull ByteString byteString) {
        Intrinsics.checkNotNullParameter(byteString, "<set-?>");
        this.rtcmData = byteString;
    }

    @NotNull
    public String toString() {
        return "RtkRtcmDataBean(rtcmSource=" + this.rtcmSource + ", rtcmPackageSerial=" + this.rtcmPackageSerial + ", rtcmPackageCnt=" + this.rtcmPackageCnt + ", rtcmPackageIdx=" + this.rtcmPackageIdx + ", rtcmData=" + this.rtcmData + " )";
    }

    public final int component1() {
        return this.rtcmSource;
    }

    public final int component2() {
        return this.rtcmPackageSerial;
    }

    public final int component3() {
        return this.rtcmPackageCnt;
    }

    public final int component4() {
        return this.rtcmPackageIdx;
    }

    @NotNull
    public final ByteString component5() {
        return this.rtcmData;
    }

    @NotNull
    public final RtkRtcmDataBean copy(int i, int i2, int i3, int i4, @NotNull ByteString byteString) {
        Intrinsics.checkNotNullParameter(byteString, "rtcmData");
        return new RtkRtcmDataBean(i, i2, i3, i4, byteString);
    }

    public int hashCode() {
        return this.rtcmData.hashCode() + r0.a(this.rtcmPackageIdx, r0.a(this.rtcmPackageCnt, r0.a(this.rtcmPackageSerial, Integer.hashCode(this.rtcmSource) * 31, 31), 31), 31);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof RtkRtcmDataBean)) {
            return false;
        }
        RtkRtcmDataBean rtkRtcmDataBean = (RtkRtcmDataBean) obj;
        return this.rtcmSource == rtkRtcmDataBean.rtcmSource && this.rtcmPackageSerial == rtkRtcmDataBean.rtcmPackageSerial && this.rtcmPackageCnt == rtkRtcmDataBean.rtcmPackageCnt && this.rtcmPackageIdx == rtkRtcmDataBean.rtcmPackageIdx && Intrinsics.areEqual(this.rtcmData, rtkRtcmDataBean.rtcmData);
    }
}
