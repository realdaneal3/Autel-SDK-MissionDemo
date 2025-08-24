package com.autel.drone.sdk.pbprotocol.interaction.msg;

import autel.protocol.DroneBaseParamModel;
import com.autel.base.proguard.r0;
import com.google.protobuf.Any;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv = {1, 5, 1}, k = 1, xi = 48, d1 = {"��.\n\u0002\u0018\u0002\n\u0002\u0010��\n��\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n��\n\u0002\u0018\u0002\n\u0002\b\u0015\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n��\b\u0086\b\u0018��2\u00020\u0001B/\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0006\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\u0002\u0010\tJ\t\u0010\u0018\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0019\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001a\u001a\u00020\u0006HÆ\u0003J\u000b\u0010\u001b\u001a\u0004\u0018\u00010\bHÆ\u0003J3\u0010\u001c\u001a\u00020��2\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\bHÆ\u0001J\u0013\u0010\u001d\u001a\u00020\u001e2\b\u0010\u001f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010 \u001a\u00020\u0003HÖ\u0001J\t\u0010!\u001a\u00020\"HÖ\u0001R\u001a\u0010\u0005\u001a\u00020\u0006X\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\rR\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\bX\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015R\u001a\u0010\u0004\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\b\u0016\u0010\u000f\"\u0004\b\u0017\u0010\u0011¨\u0006#"}, d2 = {"Lcom/autel/drone/sdk/pbprotocol/interaction/msg/RequestMessage;", "", "componentId", "", "paramId", "DataType", "Lautel/protocol/DroneBaseParamModel$DroneParameterType;", "data", "Lcom/google/protobuf/Any;", "(IILautel/protocol/DroneBaseParamModel$DroneParameterType;Lcom/google/protobuf/Any;)V", "getDataType", "()Lautel/protocol/DroneBaseParamModel$DroneParameterType;", "setDataType", "(Lautel/protocol/DroneBaseParamModel$DroneParameterType;)V", "getComponentId", "()I", "setComponentId", "(I)V", "getData", "()Lcom/google/protobuf/Any;", "setData", "(Lcom/google/protobuf/Any;)V", "getParamId", "setParamId", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "toString", "", "protocol_release"})
/* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/pbprotocol/interaction/msg/RequestMessage.class */
public final class RequestMessage {
    private int componentId;
    private int paramId;

    @NotNull
    private DroneBaseParamModel.DroneParameterType DataType;

    @Nullable
    private Any data;

    public RequestMessage(int i, int i2, @NotNull DroneBaseParamModel.DroneParameterType droneParameterType, @Nullable Any any) {
        Intrinsics.checkNotNullParameter(droneParameterType, "DataType");
        this.componentId = i;
        this.paramId = i2;
        this.DataType = droneParameterType;
        this.data = any;
    }

    public /* synthetic */ RequestMessage(int i, int i2, DroneBaseParamModel.DroneParameterType droneParameterType, Any any, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this((i3 & 1) != 0 ? 0 : i, (i3 & 2) != 0 ? 0 : i2, (i3 & 4) != 0 ? DroneBaseParamModel.DroneParameterType.UNKOWN : droneParameterType, (i3 & 8) != 0 ? null : any);
    }

    public static /* synthetic */ RequestMessage copy$default(RequestMessage requestMessage, int i, int i2, DroneBaseParamModel.DroneParameterType droneParameterType, Any any, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            i = requestMessage.componentId;
        }
        if ((i3 & 2) != 0) {
            i2 = requestMessage.paramId;
        }
        if ((i3 & 4) != 0) {
            droneParameterType = requestMessage.DataType;
        }
        if ((i3 & 8) != 0) {
            any = requestMessage.data;
        }
        return requestMessage.copy(i, i2, droneParameterType, any);
    }

    public RequestMessage() {
        this(0, 0, null, null, 15, null);
    }

    public final int getComponentId() {
        return this.componentId;
    }

    public final void setComponentId(int i) {
        this.componentId = i;
    }

    public final int getParamId() {
        return this.paramId;
    }

    public final void setParamId(int i) {
        this.paramId = i;
    }

    @NotNull
    public final DroneBaseParamModel.DroneParameterType getDataType() {
        return this.DataType;
    }

    public final void setDataType(@NotNull DroneBaseParamModel.DroneParameterType droneParameterType) {
        Intrinsics.checkNotNullParameter(droneParameterType, "<set-?>");
        this.DataType = droneParameterType;
    }

    @Nullable
    public final Any getData() {
        return this.data;
    }

    public final void setData(@Nullable Any any) {
        this.data = any;
    }

    public final int component1() {
        return this.componentId;
    }

    public final int component2() {
        return this.paramId;
    }

    @NotNull
    public final DroneBaseParamModel.DroneParameterType component3() {
        return this.DataType;
    }

    @Nullable
    public final Any component4() {
        return this.data;
    }

    @NotNull
    public final RequestMessage copy(int i, int i2, @NotNull DroneBaseParamModel.DroneParameterType droneParameterType, @Nullable Any any) {
        Intrinsics.checkNotNullParameter(droneParameterType, "DataType");
        return new RequestMessage(i, i2, droneParameterType, any);
    }

    @NotNull
    public String toString() {
        return "RequestMessage(componentId=" + this.componentId + ", paramId=" + this.paramId + ", DataType=" + this.DataType + ", data=" + this.data + ")";
    }

    public int hashCode() {
        int iHashCode = (this.DataType.hashCode() + r0.a(this.paramId, Integer.hashCode(this.componentId) * 31, 31)) * 31;
        Any any = this.data;
        return iHashCode + (any == null ? 0 : any.hashCode());
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof RequestMessage)) {
            return false;
        }
        RequestMessage requestMessage = (RequestMessage) obj;
        return this.componentId == requestMessage.componentId && this.paramId == requestMessage.paramId && this.DataType == requestMessage.DataType && Intrinsics.areEqual(this.data, requestMessage.data);
    }
}
