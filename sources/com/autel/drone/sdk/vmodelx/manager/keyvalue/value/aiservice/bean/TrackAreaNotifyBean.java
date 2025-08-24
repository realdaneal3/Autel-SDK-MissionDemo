package com.autel.drone.sdk.vmodelx.manager.keyvalue.value.aiservice.bean;

import com.autel.base.proguard.r0;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv = {1, 5, 1}, k = 1, xi = 48, d1 = {"��2\n\u0002\u0018\u0002\n\u0002\u0010��\n��\n\u0002\u0010\t\n��\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u001b\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n��\b\u0086\b\u0018��2\u00020\u0001BI\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0005\u0012\u0010\b\u0002\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\n¢\u0006\u0002\u0010\fJ\t\u0010\u001f\u001a\u00020\u0003HÆ\u0003J\t\u0010 \u001a\u00020\u0005HÆ\u0003J\t\u0010!\u001a\u00020\u0005HÆ\u0003J\t\u0010\"\u001a\u00020\u0005HÆ\u0003J\t\u0010#\u001a\u00020\u0005HÆ\u0003J\u0011\u0010$\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\nHÆ\u0003JM\u0010%\u001a\u00020��2\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u00052\b\b\u0002\u0010\b\u001a\u00020\u00052\u0010\b\u0002\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\nHÆ\u0001J\u0013\u0010&\u001a\u00020'2\b\u0010(\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010)\u001a\u00020\u0005HÖ\u0001J\t\u0010*\u001a\u00020+HÖ\u0001R\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R\"\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\nX\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014R\u001a\u0010\b\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\b\u0015\u0010\u000e\"\u0004\b\u0016\u0010\u0010R\u001a\u0010\u0007\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\b\u0017\u0010\u000e\"\u0004\b\u0018\u0010\u0010R\u001a\u0010\u0006\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\b\u0019\u0010\u000e\"\u0004\b\u001a\u0010\u0010R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\b\u001b\u0010\u001c\"\u0004\b\u001d\u0010\u001e¨\u0006,"}, d2 = {"Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/aiservice/bean/TrackAreaNotifyBean;", "", "timestamp", "", "frameId", "", "resolutionWidth", "resolutionHeight", "objNum", "infoList", "", "Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/aiservice/bean/ObjectInfoBean;", "(JIIIILjava/util/List;)V", "getFrameId", "()I", "setFrameId", "(I)V", "getInfoList", "()Ljava/util/List;", "setInfoList", "(Ljava/util/List;)V", "getObjNum", "setObjNum", "getResolutionHeight", "setResolutionHeight", "getResolutionWidth", "setResolutionWidth", "getTimestamp", "()J", "setTimestamp", "(J)V", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "", "other", "hashCode", "toString", "", "expose_release"})
/* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/vmodelx/manager/keyvalue/value/aiservice/bean/TrackAreaNotifyBean.class */
public final class TrackAreaNotifyBean {
    private long timestamp;
    private int frameId;
    private int resolutionWidth;
    private int resolutionHeight;
    private int objNum;

    @Nullable
    private List<ObjectInfoBean> infoList;

    public TrackAreaNotifyBean(long j, int i, int i2, int i3, int i4, @Nullable List<ObjectInfoBean> list) {
        this.timestamp = j;
        this.frameId = i;
        this.resolutionWidth = i2;
        this.resolutionHeight = i3;
        this.objNum = i4;
        this.infoList = list;
    }

    public /* synthetic */ TrackAreaNotifyBean(long j, int i, int i2, int i3, int i4, List list, int i5, DefaultConstructorMarker defaultConstructorMarker) {
        this((i5 & 1) != 0 ? 0L : j, (i5 & 2) != 0 ? 0 : i, (i5 & 4) != 0 ? 0 : i2, (i5 & 8) != 0 ? 0 : i3, (i5 & 16) != 0 ? 0 : i4, (i5 & 32) != 0 ? null : list);
    }

    public static /* synthetic */ TrackAreaNotifyBean copy$default(TrackAreaNotifyBean trackAreaNotifyBean, long j, int i, int i2, int i3, int i4, List list, int i5, Object obj) {
        if ((i5 & 1) != 0) {
            j = trackAreaNotifyBean.timestamp;
        }
        if ((i5 & 2) != 0) {
            i = trackAreaNotifyBean.frameId;
        }
        if ((i5 & 4) != 0) {
            i2 = trackAreaNotifyBean.resolutionWidth;
        }
        if ((i5 & 8) != 0) {
            i3 = trackAreaNotifyBean.resolutionHeight;
        }
        if ((i5 & 16) != 0) {
            i4 = trackAreaNotifyBean.objNum;
        }
        if ((i5 & 32) != 0) {
            list = trackAreaNotifyBean.infoList;
        }
        return trackAreaNotifyBean.copy(j, i, i2, i3, i4, list);
    }

    public TrackAreaNotifyBean() {
        this(0L, 0, 0, 0, 0, null, 63, null);
    }

    public final long getTimestamp() {
        return this.timestamp;
    }

    public final void setTimestamp(long j) {
        this.timestamp = j;
    }

    public final int getFrameId() {
        return this.frameId;
    }

    public final void setFrameId(int i) {
        this.frameId = i;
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
    public final List<ObjectInfoBean> getInfoList() {
        return this.infoList;
    }

    public final void setInfoList(@Nullable List<ObjectInfoBean> list) {
        this.infoList = list;
    }

    public final long component1() {
        return this.timestamp;
    }

    public final int component2() {
        return this.frameId;
    }

    public final int component3() {
        return this.resolutionWidth;
    }

    public final int component4() {
        return this.resolutionHeight;
    }

    public final int component5() {
        return this.objNum;
    }

    @Nullable
    public final List<ObjectInfoBean> component6() {
        return this.infoList;
    }

    @NotNull
    public final TrackAreaNotifyBean copy(long j, int i, int i2, int i3, int i4, @Nullable List<ObjectInfoBean> list) {
        return new TrackAreaNotifyBean(j, i, i2, i3, i4, list);
    }

    @NotNull
    public String toString() {
        long j = this.timestamp;
        int i = this.frameId;
        int i2 = this.resolutionWidth;
        int i3 = this.resolutionHeight;
        int i4 = this.objNum;
        List<ObjectInfoBean> list = this.infoList;
        return "TrackAreaNotifyBean(timestamp=" + j + ", frameId=" + j + ", resolutionWidth=" + i + ", resolutionHeight=" + i2 + ", objNum=" + i3 + ", infoList=" + i4 + ")";
    }

    public int hashCode() {
        int iA = r0.a(this.objNum, r0.a(this.resolutionHeight, r0.a(this.resolutionWidth, r0.a(this.frameId, Long.hashCode(this.timestamp) * 31, 31), 31), 31), 31);
        List<ObjectInfoBean> list = this.infoList;
        return iA + (list == null ? 0 : list.hashCode());
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof TrackAreaNotifyBean)) {
            return false;
        }
        TrackAreaNotifyBean trackAreaNotifyBean = (TrackAreaNotifyBean) obj;
        return this.timestamp == trackAreaNotifyBean.timestamp && this.frameId == trackAreaNotifyBean.frameId && this.resolutionWidth == trackAreaNotifyBean.resolutionWidth && this.resolutionHeight == trackAreaNotifyBean.resolutionHeight && this.objNum == trackAreaNotifyBean.objNum && Intrinsics.areEqual(this.infoList, trackAreaNotifyBean.infoList);
    }
}
