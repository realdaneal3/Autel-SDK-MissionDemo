package com.autel.drone.sdk.vmodelx.manager.keyvalue.converter;

import autel.protocol.DroneBaseParamModel;
import com.autel.drone.sdk.libbase.error.AutelStatusCode;
import com.google.protobuf.Any;
import com.google.protobuf.GeneratedMessageV3;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv = {1, 5, 1}, k = 1, xi = 48, d1 = {"��2\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010��\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n��\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\b&\u0018��*\u0004\b��\u0010\u0001*\b\b\u0001\u0010\u0002*\u00020\u00032\u00020\u0004B\u0005¢\u0006\u0002\u0010\u0005J\u000f\u0010\u0006\u001a\u0004\u0018\u00018��H\u0016¢\u0006\u0002\u0010\u0007J\u0017\u0010\b\u001a\u0004\u0018\u00018��2\u0006\u0010\t\u001a\u00020\nH\u0016¢\u0006\u0002\u0010\u000bJ\n\u0010\f\u001a\u0004\u0018\u00010\nH\u0016J\b\u0010\r\u001a\u00020\u000eH\u0016J\u0017\u0010\u000f\u001a\u0004\u0018\u00010\u00102\u0006\u0010\u0011\u001a\u00028��H\u0016¢\u0006\u0002\u0010\u0012J\u0019\u0010\u0013\u001a\u0004\u0018\u00018��2\b\u0010\u0014\u001a\u0004\u0018\u00010\u0010H&¢\u0006\u0002\u0010\u0015J\u0015\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0011\u001a\u00028��H\u0016¢\u0006\u0002\u0010\u0018¨\u0006\u0019"}, d2 = {"Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/converter/IAutelConverter;", "T", "D", "Lcom/google/protobuf/GeneratedMessageV3;", "", "()V", "fromJsonFile", "()Ljava/lang/Object;", "fromJsonStr", "str", "", "(Ljava/lang/String;)Ljava/lang/Object;", "getJsonStr", "getParameterMessageType", "Lautel/protocol/DroneBaseParamModel$DroneParameterType;", "pack", "Lcom/google/protobuf/Any;", "bean", "(Ljava/lang/Object;)Lcom/google/protobuf/Any;", "unpack", "message", "(Lcom/google/protobuf/Any;)Ljava/lang/Object;", "validData", "Lcom/autel/drone/sdk/libbase/error/AutelStatusCode;", "(Ljava/lang/Object;)Lcom/autel/drone/sdk/libbase/error/AutelStatusCode;", "expose_release"})
/* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/vmodelx/manager/keyvalue/converter/IAutelConverter.class */
public abstract class IAutelConverter<T, D extends GeneratedMessageV3> {
    @NotNull
    public DroneBaseParamModel.DroneParameterType getParameterMessageType() {
        return DroneBaseParamModel.DroneParameterType.UNKOWN;
    }

    @Nullable
    public String getJsonStr() {
        return null;
    }

    @Nullable
    public T fromJsonStr(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "str");
        return null;
    }

    @Nullable
    public T fromJsonFile() {
        return null;
    }

    @Nullable
    public Any pack(T t) {
        return null;
    }

    @Nullable
    public abstract T unpack(@Nullable Any any);

    @NotNull
    public AutelStatusCode validData(T t) {
        return AutelStatusCode.CHECK_SUCCESS;
    }
}
