package com.autel.drone.sdk.vmodelx.manager.keyvalue.value.camera.bean;

import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.camera.enums.StorageTypeEnum;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv = {1, 5, 1}, k = 1, xi = 48, d1 = {"��&\n\u0002\u0018\u0002\n\u0002\u0010��\n��\n\u0002\u0018\u0002\n��\n\u0002\u0010\b\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n��\b\u0086\b\u0018��2\u00020\u0001B\u0019\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u0011\u001a\u00020��2\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0015\u001a\u00020\u0005HÖ\u0001J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000e¨\u0006\u0018"}, d2 = {"Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/camera/bean/RecordPacketBean;", "", "format", "Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/camera/enums/StorageTypeEnum;", "recordPacket", "", "(Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/camera/enums/StorageTypeEnum;I)V", "getFormat", "()Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/camera/enums/StorageTypeEnum;", "setFormat", "(Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/camera/enums/StorageTypeEnum;)V", "getRecordPacket", "()I", "setRecordPacket", "(I)V", "component1", "component2", "copy", "equals", "", "other", "hashCode", "toString", "", "expose_release"})
/* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/vmodelx/manager/keyvalue/value/camera/bean/RecordPacketBean.class */
public final class RecordPacketBean {

    @NotNull
    private StorageTypeEnum format;
    private int recordPacket;

    public RecordPacketBean(@NotNull StorageTypeEnum storageTypeEnum, int i) {
        Intrinsics.checkNotNullParameter(storageTypeEnum, "format");
        this.format = storageTypeEnum;
        this.recordPacket = i;
    }

    public /* synthetic */ RecordPacketBean(StorageTypeEnum storageTypeEnum, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? StorageTypeEnum.UNKNOWN : storageTypeEnum, (i2 & 2) != 0 ? 0 : i);
    }

    public static /* synthetic */ RecordPacketBean copy$default(RecordPacketBean recordPacketBean, StorageTypeEnum storageTypeEnum, int i, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            storageTypeEnum = recordPacketBean.format;
        }
        if ((i2 & 2) != 0) {
            i = recordPacketBean.recordPacket;
        }
        return recordPacketBean.copy(storageTypeEnum, i);
    }

    public RecordPacketBean() {
        this(null, 0, 3, null);
    }

    @NotNull
    public final StorageTypeEnum getFormat() {
        return this.format;
    }

    public final void setFormat(@NotNull StorageTypeEnum storageTypeEnum) {
        Intrinsics.checkNotNullParameter(storageTypeEnum, "<set-?>");
        this.format = storageTypeEnum;
    }

    public final int getRecordPacket() {
        return this.recordPacket;
    }

    public final void setRecordPacket(int i) {
        this.recordPacket = i;
    }

    @NotNull
    public final StorageTypeEnum component1() {
        return this.format;
    }

    public final int component2() {
        return this.recordPacket;
    }

    @NotNull
    public final RecordPacketBean copy(@NotNull StorageTypeEnum storageTypeEnum, int i) {
        Intrinsics.checkNotNullParameter(storageTypeEnum, "format");
        return new RecordPacketBean(storageTypeEnum, i);
    }

    @NotNull
    public String toString() {
        return "RecordPacketBean(format=" + this.format + ", recordPacket=" + this.recordPacket + ")";
    }

    public int hashCode() {
        return Integer.hashCode(this.recordPacket) + (this.format.hashCode() * 31);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof RecordPacketBean)) {
            return false;
        }
        RecordPacketBean recordPacketBean = (RecordPacketBean) obj;
        return this.format == recordPacketBean.format && this.recordPacket == recordPacketBean.recordPacket;
    }
}
