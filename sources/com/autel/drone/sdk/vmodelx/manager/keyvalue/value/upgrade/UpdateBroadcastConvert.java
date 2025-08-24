package com.autel.drone.sdk.vmodelx.manager.keyvalue.value.upgrade;

import autel.protocol.DroneBaseParamModel;
import autel.protocol.UpgradeMessage;
import com.autel.drone.sdk.vmodelx.extensions.AnyUtil;
import com.autel.drone.sdk.vmodelx.extensions.ProtoAnyExtensionKt;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.converter.IAutelConverter;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.upgrade.bean.UpgradeBroadcastBean;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.upgrade.enums.ResponseResultEnum;
import com.google.protobuf.Any;
import com.google.protobuf.UninitializedMessageException;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv = {1, 5, 1}, k = 1, xi = 48, d1 = {"��\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n��\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018��2\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0005¢\u0006\u0002\u0010\u0004J\b\u0010\u0005\u001a\u00020\u0006H\u0016J\u0012\u0010\u0007\u001a\u0004\u0018\u00010\b2\u0006\u0010\t\u001a\u00020\u0002H\u0016J\u0014\u0010\n\u001a\u0004\u0018\u00010\u00022\b\u0010\u000b\u001a\u0004\u0018\u00010\bH\u0016¨\u0006\f"}, d2 = {"Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/upgrade/UpdateBroadcastConvert;", "Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/converter/IAutelConverter;", "Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/upgrade/bean/UpgradeBroadcastBean;", "Lautel/protocol/UpgradeMessage$UpgradeBroadcastMessage;", "()V", "getParameterMessageType", "Lautel/protocol/DroneBaseParamModel$DroneParameterType;", "pack", "Lcom/google/protobuf/Any;", "bean", "unpack", "message", "expose_release"})
/* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/vmodelx/manager/keyvalue/value/upgrade/UpdateBroadcastConvert.class */
public final class UpdateBroadcastConvert extends IAutelConverter<UpgradeBroadcastBean, UpgradeMessage.UpgradeBroadcastMessage> {
    @Override // com.autel.drone.sdk.vmodelx.manager.keyvalue.converter.IAutelConverter
    @Nullable
    public Any pack(@NotNull UpgradeBroadcastBean upgradeBroadcastBean) throws UninitializedMessageException {
        Intrinsics.checkNotNullParameter(upgradeBroadcastBean, "bean");
        UpgradeMessage.UpgradeBroadcastMessage.Builder builderNewBuilder = UpgradeMessage.UpgradeBroadcastMessage.newBuilder();
        builderNewBuilder.setComponentType(upgradeBroadcastBean.getComponentType());
        builderNewBuilder.setComponentID(upgradeBroadcastBean.getComponentID());
        builderNewBuilder.setType(upgradeBroadcastBean.getType());
        builderNewBuilder.setResult(upgradeBroadcastBean.getResult().getValue());
        UpgradeMessage.UpgradeBroadcastMessage upgradeBroadcastMessageM9956build = builderNewBuilder.m9956build();
        if (upgradeBroadcastMessageM9956build == null) {
            return null;
        }
        return AnyUtil.INSTANCE.packMessage(upgradeBroadcastMessageM9956build);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.autel.drone.sdk.vmodelx.manager.keyvalue.converter.IAutelConverter
    @Nullable
    /* renamed from: unpack */
    public UpgradeBroadcastBean unpack2(@Nullable Any any) {
        UpgradeBroadcastBean upgradeBroadcastBean;
        UpgradeMessage.UpgradeBroadcastMessage upgradeBroadcastMessageUnpackMessage = any == null ? null : ProtoAnyExtensionKt.unpackMessage(any, UpgradeMessage.UpgradeBroadcastMessage.class);
        if (upgradeBroadcastMessageUnpackMessage == null) {
            upgradeBroadcastBean = null;
        } else {
            UpgradeBroadcastBean upgradeBroadcastBean2 = new UpgradeBroadcastBean(0, 0, 0, null, 15, null);
            upgradeBroadcastBean2.setComponentType(upgradeBroadcastMessageUnpackMessage.getComponentType());
            upgradeBroadcastBean2.setComponentID(upgradeBroadcastMessageUnpackMessage.getComponentID());
            upgradeBroadcastBean2.setType(upgradeBroadcastMessageUnpackMessage.getType());
            upgradeBroadcastBean2.setResult(ResponseResultEnum.Companion.findEnum(upgradeBroadcastMessageUnpackMessage.getResult()));
            upgradeBroadcastBean = upgradeBroadcastBean2;
        }
        return upgradeBroadcastBean;
    }

    @Override // com.autel.drone.sdk.vmodelx.manager.keyvalue.converter.IAutelConverter
    @NotNull
    public DroneBaseParamModel.DroneParameterType getParameterMessageType() {
        return DroneBaseParamModel.DroneParameterType.ANY_DATA;
    }
}
