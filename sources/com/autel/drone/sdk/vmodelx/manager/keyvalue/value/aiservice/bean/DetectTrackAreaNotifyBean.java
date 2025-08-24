package com.autel.drone.sdk.vmodelx.manager.keyvalue.value.aiservice.bean;

import com.autel.base.proguard.r0;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv = {1, 5, 1}, k = 1, xi = 48, d1 = {"��,\n\u0002\u0018\u0002\n\u0002\u0010��\n��\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n��\b\u0086\b\u0018��2\u00020\u0001B5\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\u0010\b\u0002\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007¢\u0006\u0002\u0010\tJ\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0003HÆ\u0003J\u0011\u0010\u0019\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007HÆ\u0003J9\u0010\u001a\u001a\u00020��2\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\u0010\b\u0002\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007HÆ\u0001J\u0013\u0010\u001b\u001a\u00020\u001c2\b\u0010\u001d\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001e\u001a\u00020\u0003HÖ\u0001J\t\u0010\u001f\u001a\u00020 HÖ\u0001R\"\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007X\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\rR\u001a\u0010\u0005\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R\u001a\u0010\u0004\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\b\u0012\u0010\u000f\"\u0004\b\u0013\u0010\u0011R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\b\u0014\u0010\u000f\"\u0004\b\u0015\u0010\u0011¨\u0006!"}, d2 = {"Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/aiservice/bean/DetectTrackAreaNotifyBean;", "", "resolutionWidth", "", "resolutionHeight", "objNum", "infoList", "", "Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/aiservice/bean/DetectObjectInfoBean;", "(IIILjava/util/List;)V", "getInfoList", "()Ljava/util/List;", "setInfoList", "(Ljava/util/List;)V", "getObjNum", "()I", "setObjNum", "(I)V", "getResolutionHeight", "setResolutionHeight", "getResolutionWidth", "setResolutionWidth", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "toString", "", "expose_release"})
/* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/vmodelx/manager/keyvalue/value/aiservice/bean/DetectTrackAreaNotifyBean.class */
public final class DetectTrackAreaNotifyBean {
    private int resolutionWidth;
    private int resolutionHeight;
    private int objNum;

    @Nullable
    private List<DetectObjectInfoBean> infoList;

    public DetectTrackAreaNotifyBean(int i, int i2, int i3, @Nullable List<DetectObjectInfoBean> list) {
        this.resolutionWidth = i;
        this.resolutionHeight = i2;
        this.objNum = i3;
        this.infoList = list;
    }

    public /* synthetic */ DetectTrackAreaNotifyBean(int i, int i2, int i3, List list, int i4, DefaultConstructorMarker defaultConstructorMarker) {
        this((i4 & 1) != 0 ? 0 : i, (i4 & 2) != 0 ? 0 : i2, (i4 & 4) != 0 ? 0 : i3, (i4 & 8) != 0 ? null : list);
    }

    public static /* synthetic */ DetectTrackAreaNotifyBean copy$default(DetectTrackAreaNotifyBean detectTrackAreaNotifyBean, int i, int i2, int i3, List list, int i4, Object obj) {
        if ((i4 & 1) != 0) {
            i = detectTrackAreaNotifyBean.resolutionWidth;
        }
        if ((i4 & 2) != 0) {
            i2 = detectTrackAreaNotifyBean.resolutionHeight;
        }
        if ((i4 & 4) != 0) {
            i3 = detectTrackAreaNotifyBean.objNum;
        }
        if ((i4 & 8) != 0) {
            list = detectTrackAreaNotifyBean.infoList;
        }
        return detectTrackAreaNotifyBean.copy(i, i2, i3, list);
    }

    public DetectTrackAreaNotifyBean() {
        this(0, 0, 0, null, 15, null);
    }

    public final int getResolutionWidth() {
        return this.resolutionWidth;
    }

    public final void setResolutionWidth(int i) {
        this.resolutionWidth = i;
    }

    public final int getResolutionHeight() {
        return this.resolutionHeight;
    }

    public final void setResolutionHeight(int i) {
        this.resolutionHeight = i;
    }

    public final int getObjNum() {
        return this.objNum;
    }

    public final void setObjNum(int i) {
        this.objNum = i;
    }

    @Nullable
    public final List<DetectObjectInfoBean> getInfoList() {
        return this.infoList;
    }

    public final void setInfoList(@Nullable List<DetectObjectInfoBean> list) {
        this.infoList = list;
    }

    public final int component1() {
        return this.resolutionWidth;
    }

    public final int component2() {
        return this.resolutionHeight;
    }

    public final int component3() {
        return this.objNum;
    }

    @Nullable
    public final List<DetectObjectInfoBean> component4() {
        return this.infoList;
    }

    @NotNull
    public final DetectTrackAreaNotifyBean copy(int i, int i2, int i3, @Nullable List<DetectObjectInfoBean> list) {
        return new DetectTrackAreaNotifyBean(i, i2, i3, list);
    }

    @NotNull
    public String toString() {
        return "DetectTrackAreaNotifyBean(resolutionWidth=" + this.resolutionWidth + ", resolutionHeight=" + this.resolutionHeight + ", objNum=" + this.objNum + ", infoList=" + this.infoList + ")";
    }

    public int hashCode() {
        int iA = r0.a(this.objNum, r0.a(this.resolutionHeight, Integer.hashCode(this.resolutionWidth) * 31, 31), 31);
        List<DetectObjectInfoBean> list = this.infoList;
        return iA + (list == null ? 0 : list.hashCode());
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof DetectTrackAreaNotifyBean)) {
            return false;
        }
        DetectTrackAreaNotifyBean detectTrackAreaNotifyBean = (DetectTrackAreaNotifyBean) obj;
        return this.resolutionWidth == detectTrackAreaNotifyBean.resolutionWidth && this.resolutionHeight == detectTrackAreaNotifyBean.resolutionHeight && this.objNum == detectTrackAreaNotifyBean.objNum && Intrinsics.areEqual(this.infoList, detectTrackAreaNotifyBean.infoList);
    }
}
