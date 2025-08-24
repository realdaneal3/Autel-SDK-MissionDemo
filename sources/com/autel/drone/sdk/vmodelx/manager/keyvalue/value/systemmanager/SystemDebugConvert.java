package com.autel.drone.sdk.vmodelx.manager.keyvalue.value.systemmanager;

import autel.protocol.DroneBaseParamModel;
import autel.protocol.SystemManagerMessage;
import com.autel.drone.sdk.vmodelx.extensions.AnyUtil;
import com.autel.drone.sdk.vmodelx.extensions.ProtoAnyExtensionKt;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.converter.IAutelConverter;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.systemmanager.bean.SystemDebugBean;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.systemmanager.enums.SystemDebugCmdEnum;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.systemmanager.enums.SystemDebugPlatformEnum;
import com.google.protobuf.Any;
import com.google.protobuf.UninitializedMessageException;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv = {1, 5, 1}, k = 1, xi = 48, d1 = {"��\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n��\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018��2\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0005¢\u0006\u0002\u0010\u0004J\b\u0010\u0005\u001a\u00020\u0006H\u0016J\u0012\u0010\u0007\u001a\u0004\u0018\u00010\b2\u0006\u0010\t\u001a\u00020\u0002H\u0016J\u0014\u0010\n\u001a\u0004\u0018\u00010\u00022\b\u0010\u000b\u001a\u0004\u0018\u00010\bH\u0016¨\u0006\f"}, d2 = {"Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/systemmanager/SystemDebugConvert;", "Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/converter/IAutelConverter;", "Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/systemmanager/bean/SystemDebugBean;", "Lautel/protocol/SystemManagerMessage$SystemDebug;", "()V", "getParameterMessageType", "Lautel/protocol/DroneBaseParamModel$DroneParameterType;", "pack", "Lcom/google/protobuf/Any;", "bean", "unpack", "message", "expose_release"})
/* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/vmodelx/manager/keyvalue/value/systemmanager/SystemDebugConvert.class */
public final class SystemDebugConvert extends IAutelConverter<SystemDebugBean, SystemManagerMessage.SystemDebug> {
    @Override // com.autel.drone.sdk.vmodelx.manager.keyvalue.converter.IAutelConverter
    @Nullable
    public Any pack(@NotNull SystemDebugBean systemDebugBean) throws UninitializedMessageException {
        Intrinsics.checkNotNullParameter(systemDebugBean, "bean");
        SystemManagerMessage.SystemDebug.Builder builderNewBuilder = SystemManagerMessage.SystemDebug.newBuilder();
        builderNewBuilder.setCommand(systemDebugBean.getCommand().getValue());
        builderNewBuilder.setPlatform(systemDebugBean.getPlatform().getValue());
        String parameter = systemDebugBean.getParameter();
        String str = parameter;
        if (parameter == null) {
            str = "";
        }
        builderNewBuilder.setParameter(str);
        String fullPath = systemDebugBean.getFullPath();
        String str2 = fullPath;
        if (fullPath == null) {
            str2 = "";
        }
        builderNewBuilder.setFullpath(str2);
        builderNewBuilder.setResponse(systemDebugBean.getResponse());
        SystemManagerMessage.SystemDebug systemDebugM9564build = builderNewBuilder.m9564build();
        if (systemDebugM9564build == null) {
            return null;
        }
        return AnyUtil.INSTANCE.packMessage(systemDebugM9564build);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.autel.drone.sdk.vmodelx.manager.keyvalue.converter.IAutelConverter
    @Nullable
    /* renamed from: unpack */
    public SystemDebugBean unpack2(@Nullable Any any) {
        SystemDebugBean systemDebugBean;
        SystemManagerMessage.SystemDebug systemDebugUnpackMessage = any == null ? null : ProtoAnyExtensionKt.unpackMessage(any, SystemManagerMessage.SystemDebug.class);
        if (systemDebugUnpackMessage == null) {
            systemDebugBean = null;
        } else {
            SystemDebugBean systemDebugBean2 = new SystemDebugBean(null, null, null, null, 0, 31, null);
            systemDebugBean2.setCommand(SystemDebugCmdEnum.Companion.findEnum(systemDebugUnpackMessage.getCommand()));
            systemDebugBean2.setPlatform(SystemDebugPlatformEnum.Companion.findEnum(systemDebugUnpackMessage.getPlatform()));
            systemDebugBean2.setParameter(systemDebugUnpackMessage.getParameter());
            systemDebugBean2.setFullPath(systemDebugUnpackMessage.getFullpath());
            systemDebugBean2.setResponse(systemDebugUnpackMessage.getResponse());
            systemDebugBean = systemDebugBean2;
        }
        return systemDebugBean;
    }

    @Override // com.autel.drone.sdk.vmodelx.manager.keyvalue.converter.IAutelConverter
    @NotNull
    public DroneBaseParamModel.DroneParameterType getParameterMessageType() {
        return DroneBaseParamModel.DroneParameterType.ANY_DATA;
    }
}
