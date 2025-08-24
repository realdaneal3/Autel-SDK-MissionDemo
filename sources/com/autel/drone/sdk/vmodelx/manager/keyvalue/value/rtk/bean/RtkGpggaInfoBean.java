package com.autel.drone.sdk.vmodelx.manager.keyvalue.value.rtk.bean;

import com.autel.base.proguard.r0;
import com.google.protobuf.ByteString;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv = {1, 5, 1}, k = 1, xi = 48, d1 = {"��(\n\u0002\u0018\u0002\n\u0002\u0010��\n��\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n��\b\u0086\b\u0018��2\u00020\u0001B#\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0006¢\u0006\u0002\u0010\u0007J\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0006HÆ\u0003J'\u0010\u0015\u001a\u00020��2\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0006HÆ\u0001J\u0013\u0010\u0016\u001a\u00020\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0019\u001a\u00020\u0003HÖ\u0001J\b\u0010\u001a\u001a\u00020\u001bH\u0016R\u001a\u0010\u0005\u001a\u00020\u0006X\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bR\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR\u001a\u0010\u0004\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\b\u0010\u0010\r\"\u0004\b\u0011\u0010\u000f¨\u0006\u001c"}, d2 = {"Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/rtk/bean/RtkGpggaInfoBean;", "", "gpggaPackageCnt", "", "gpggaPackageIdxval", "gpggaData", "Lcom/google/protobuf/ByteString;", "(IILcom/google/protobuf/ByteString;)V", "getGpggaData", "()Lcom/google/protobuf/ByteString;", "setGpggaData", "(Lcom/google/protobuf/ByteString;)V", "getGpggaPackageCnt", "()I", "setGpggaPackageCnt", "(I)V", "getGpggaPackageIdxval", "setGpggaPackageIdxval", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "toString", "", "expose_release"})
/* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/vmodelx/manager/keyvalue/value/rtk/bean/RtkGpggaInfoBean.class */
public final class RtkGpggaInfoBean {
    private int gpggaPackageCnt;
    private int gpggaPackageIdxval;

    @NotNull
    private ByteString gpggaData;

    public RtkGpggaInfoBean(int i, int i2, @NotNull ByteString byteString) {
        Intrinsics.checkNotNullParameter(byteString, "gpggaData");
        this.gpggaPackageCnt = i;
        this.gpggaPackageIdxval = i2;
        this.gpggaData = byteString;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ RtkGpggaInfoBean(int i, int i2, ByteString byteString, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        i = (i3 & 1) != 0 ? 0 : i;
        i2 = (i3 & 2) != 0 ? 0 : i2;
        if ((i3 & 4) != 0) {
            ByteString byteString2 = ByteString.EMPTY;
            byteString = byteString2;
            Intrinsics.checkNotNullExpressionValue(byteString2, "EMPTY");
        }
        this(i, i2, byteString);
    }

    public static /* synthetic */ RtkGpggaInfoBean copy$default(RtkGpggaInfoBean rtkGpggaInfoBean, int i, int i2, ByteString byteString, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            i = rtkGpggaInfoBean.gpggaPackageCnt;
        }
        if ((i3 & 2) != 0) {
            i2 = rtkGpggaInfoBean.gpggaPackageIdxval;
        }
        if ((i3 & 4) != 0) {
            byteString = rtkGpggaInfoBean.gpggaData;
        }
        return rtkGpggaInfoBean.copy(i, i2, byteString);
    }

    public RtkGpggaInfoBean() {
        this(0, 0, null, 7, null);
    }

    public final int getGpggaPackageCnt() {
        return this.gpggaPackageCnt;
    }

    public final void setGpggaPackageCnt(int i) {
        this.gpggaPackageCnt = i;
    }

    public final int getGpggaPackageIdxval() {
        return this.gpggaPackageIdxval;
    }

    public final void setGpggaPackageIdxval(int i) {
        this.gpggaPackageIdxval = i;
    }

    @NotNull
    public final ByteString getGpggaData() {
        return this.gpggaData;
    }

    public final void setGpggaData(@NotNull ByteString byteString) {
        Intrinsics.checkNotNullParameter(byteString, "<set-?>");
        this.gpggaData = byteString;
    }

    @NotNull
    public String toString() {
        return "RtkGpggaInfoBean(gpggaPackageCnt=" + this.gpggaPackageCnt + ", gpggaPackageIdxval=" + this.gpggaPackageIdxval + ", gpggaData=" + this.gpggaData + ")";
    }

    public final int component1() {
        return this.gpggaPackageCnt;
    }

    public final int component2() {
        return this.gpggaPackageIdxval;
    }

    @NotNull
    public final ByteString component3() {
        return this.gpggaData;
    }

    @NotNull
    public final RtkGpggaInfoBean copy(int i, int i2, @NotNull ByteString byteString) {
        Intrinsics.checkNotNullParameter(byteString, "gpggaData");
        return new RtkGpggaInfoBean(i, i2, byteString);
    }

    public int hashCode() {
        return this.gpggaData.hashCode() + r0.a(this.gpggaPackageIdxval, Integer.hashCode(this.gpggaPackageCnt) * 31, 31);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof RtkGpggaInfoBean)) {
            return false;
        }
        RtkGpggaInfoBean rtkGpggaInfoBean = (RtkGpggaInfoBean) obj;
        return this.gpggaPackageCnt == rtkGpggaInfoBean.gpggaPackageCnt && this.gpggaPackageIdxval == rtkGpggaInfoBean.gpggaPackageIdxval && Intrinsics.areEqual(this.gpggaData, rtkGpggaInfoBean.gpggaData);
    }
}
