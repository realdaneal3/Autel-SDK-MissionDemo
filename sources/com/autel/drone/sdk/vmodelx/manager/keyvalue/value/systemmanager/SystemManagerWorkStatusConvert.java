package com.autel.drone.sdk.vmodelx.manager.keyvalue.value.systemmanager;

import autel.protocol.DroneBaseParamModel;
import autel.protocol.SystemManagerMessage;
import com.autel.drone.sdk.vmodelx.extensions.ProtoAnyExtensionKt;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.converter.IAutelConverter;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.systemmanager.bean.SystemWorkStatusBean;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.systemmanager.enums.SystemDebugPlatformEnum;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.systemmanager.enums.SystemWorkStatusEnum;
import com.google.protobuf.Any;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv = {1, 5, 1}, k = 1, xi = 48, d1 = {"��\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n��\u0018��2\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0005¢\u0006\u0002\u0010\u0004J\b\u0010\u0005\u001a\u00020\u0006H\u0016J\u0014\u0010\u0007\u001a\u0004\u0018\u00010\u00022\b\u0010\b\u001a\u0004\u0018\u00010\tH\u0016¨\u0006\n"}, d2 = {"Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/systemmanager/SystemManagerWorkStatusConvert;", "Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/converter/IAutelConverter;", "Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/systemmanager/bean/SystemWorkStatusBean;", "Lautel/protocol/SystemManagerMessage$SystemManageWorkStatus;", "()V", "getParameterMessageType", "Lautel/protocol/DroneBaseParamModel$DroneParameterType;", "unpack", "message", "Lcom/google/protobuf/Any;", "expose_release"})
/* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/vmodelx/manager/keyvalue/value/systemmanager/SystemManagerWorkStatusConvert.class */
public final class SystemManagerWorkStatusConvert extends IAutelConverter<SystemWorkStatusBean, SystemManagerMessage.SystemManageWorkStatus> {
    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.autel.drone.sdk.vmodelx.manager.keyvalue.converter.IAutelConverter
    @Nullable
    /* renamed from: unpack */
    public SystemWorkStatusBean unpack2(@Nullable Any any) {
        SystemWorkStatusBean systemWorkStatusBean;
        SystemManagerMessage.SystemManageWorkStatus systemManageWorkStatusUnpackMessage = any == null ? null : ProtoAnyExtensionKt.unpackMessage(any, SystemManagerMessage.SystemManageWorkStatus.class);
        if (systemManageWorkStatusUnpackMessage == null) {
            systemWorkStatusBean = null;
        } else {
            SystemWorkStatusBean systemWorkStatusBean2 = new SystemWorkStatusBean(null, null, 3, null);
            systemWorkStatusBean2.setPlatform(SystemDebugPlatformEnum.Companion.findEnum(systemManageWorkStatusUnpackMessage.getPlatform()));
            systemWorkStatusBean2.setSystemWorkMode(SystemWorkStatusEnum.Companion.findEnum(systemManageWorkStatusUnpackMessage.getSystemWorkMode()));
            systemWorkStatusBean = systemWorkStatusBean2;
        }
        return systemWorkStatusBean;
    }

    @Override // com.autel.drone.sdk.vmodelx.manager.keyvalue.converter.IAutelConverter
    @NotNull
    public DroneBaseParamModel.DroneParameterType getParameterMessageType() {
        return DroneBaseParamModel.DroneParameterType.ANY_DATA;
    }
}
