package com.autel.drone.sdk.vmodelx.manager.keyvalue.value.flight;

import autel.protocol.DroneBaseParamModel;
import autel.protocol.FlightControlMessage;
import com.autel.base.proguard.n0;
import com.autel.drone.sdk.vmodelx.extensions.AnyUtil;
import com.autel.drone.sdk.vmodelx.extensions.ProtoAnyExtensionKt;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.converter.IAutelConverter;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.AutelProguardKeepTag;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.flight.bean.NoFlyQzoneBean;
import com.autel.drone.sdk.vmodelx.utils.ReflectUtil;
import com.google.gson.Gson;
import com.google.protobuf.Any;
import com.google.protobuf.UninitializedMessageException;
import java.lang.reflect.InvocationTargetException;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv = {1, 5, 1}, k = 1, xi = 48, d1 = {"��.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n��\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018��2\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u00012\u00020\u0004B\u0005¢\u0006\u0002\u0010\u0005J\u0012\u0010\u0006\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0007\u001a\u00020\bH\u0016J\n\u0010\t\u001a\u0004\u0018\u00010\bH\u0016J\b\u0010\n\u001a\u00020\u000bH\u0016J\u0012\u0010\f\u001a\u0004\u0018\u00010\r2\u0006\u0010\u000e\u001a\u00020\u0002H\u0016J\u0014\u0010\u000f\u001a\u0004\u0018\u00010\u00022\b\u0010\u0010\u001a\u0004\u0018\u00010\rH\u0016¨\u0006\u0011"}, d2 = {"Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/flight/CheckNFZUploadConvert;", "Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/converter/IAutelConverter;", "Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/flight/bean/NoFlyQzoneBean;", "Lautel/protocol/FlightControlMessage$NoFlyZoneFileInfo;", "Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/AutelProguardKeepTag;", "()V", "fromJsonStr", "str", "", "getJsonStr", "getParameterMessageType", "Lautel/protocol/DroneBaseParamModel$DroneParameterType;", "pack", "Lcom/google/protobuf/Any;", "bean", "unpack", "message", "expose_release"})
/* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/vmodelx/manager/keyvalue/value/flight/CheckNFZUploadConvert.class */
public final class CheckNFZUploadConvert extends IAutelConverter<NoFlyQzoneBean, FlightControlMessage.NoFlyZoneFileInfo> implements AutelProguardKeepTag {
    @Override // com.autel.drone.sdk.vmodelx.manager.keyvalue.converter.IAutelConverter
    @Nullable
    public String getJsonStr() {
        return new Gson().toJson(new NoFlyQzoneBean("86", "123"));
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.autel.drone.sdk.vmodelx.manager.keyvalue.converter.IAutelConverter
    @Nullable
    /* renamed from: fromJsonStr */
    public NoFlyQzoneBean fromJsonStr2(@NotNull String str) {
        return (NoFlyQzoneBean) n0.a(str, "str", str, NoFlyQzoneBean.class);
    }

    @Override // com.autel.drone.sdk.vmodelx.manager.keyvalue.converter.IAutelConverter
    @Nullable
    public Any pack(@NotNull NoFlyQzoneBean noFlyQzoneBean) throws IllegalAccessException, UninitializedMessageException, NoSuchFieldException, SecurityException, IllegalArgumentException, InvocationTargetException {
        Intrinsics.checkNotNullParameter(noFlyQzoneBean, "bean");
        FlightControlMessage.NoFlyZoneFileInfo.Builder builderNewBuilder = FlightControlMessage.NoFlyZoneFileInfo.newBuilder();
        ReflectUtil.INSTANCE.evaluationToProto(noFlyQzoneBean, builderNewBuilder, noFlyQzoneBean.getClass(), builderNewBuilder.getClass());
        FlightControlMessage.NoFlyZoneFileInfo noFlyZoneFileInfoM6012build = builderNewBuilder.m6012build();
        if (noFlyZoneFileInfoM6012build == null) {
            return null;
        }
        return AnyUtil.INSTANCE.packMessage(noFlyZoneFileInfoM6012build);
    }

    @Override // com.autel.drone.sdk.vmodelx.manager.keyvalue.converter.IAutelConverter
    @NotNull
    public DroneBaseParamModel.DroneParameterType getParameterMessageType() {
        return DroneBaseParamModel.DroneParameterType.ANY_DATA;
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.autel.drone.sdk.vmodelx.manager.keyvalue.converter.IAutelConverter
    @Nullable
    /* renamed from: unpack */
    public NoFlyQzoneBean unpack2(@Nullable Any any) throws IllegalAccessException, NoSuchFieldException, NoSuchMethodException, SecurityException, IllegalArgumentException {
        NoFlyQzoneBean noFlyQzoneBean;
        FlightControlMessage.NoFlyZoneFileInfo noFlyZoneFileInfoUnpackMessage = any == null ? null : ProtoAnyExtensionKt.unpackMessage(any, FlightControlMessage.NoFlyZoneFileInfo.class);
        if (noFlyZoneFileInfoUnpackMessage == null) {
            noFlyQzoneBean = null;
        } else {
            NoFlyQzoneBean noFlyQzoneBean2 = new NoFlyQzoneBean(null, null, 3, null);
            ReflectUtil.INSTANCE.evaluationFromProto(noFlyQzoneBean2, noFlyZoneFileInfoUnpackMessage, NoFlyQzoneBean.class, FlightControlMessage.NoFlyZoneFileInfo.class);
            noFlyQzoneBean = noFlyQzoneBean2;
        }
        return noFlyQzoneBean;
    }
}
