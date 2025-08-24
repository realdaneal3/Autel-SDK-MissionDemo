package com.autel.drone.sdk.vmodelx.manager.keyvalue.value.upgrade;

import autel.protocol.DroneBaseParamModel;
import autel.protocol.UpgradeMessage;
import com.autel.drone.sdk.vmodelx.extensions.AnyUtil;
import com.autel.drone.sdk.vmodelx.extensions.ProtoAnyExtensionKt;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.converter.IAutelConverter;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.upgrade.bean.UpgradeCheckBean;
import com.google.protobuf.Any;
import com.google.protobuf.UninitializedMessageException;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv = {1, 5, 1}, k = 1, xi = 48, d1 = {"��\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n��\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018��2\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0005¢\u0006\u0002\u0010\u0004J\b\u0010\u0005\u001a\u00020\u0006H\u0016J\u0012\u0010\u0007\u001a\u0004\u0018\u00010\b2\u0006\u0010\t\u001a\u00020\u0002H\u0016J\u0014\u0010\n\u001a\u0004\u0018\u00010\u00022\b\u0010\u000b\u001a\u0004\u0018\u00010\bH\u0016¨\u0006\f"}, d2 = {"Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/upgrade/UpgradeCheckConvert;", "Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/converter/IAutelConverter;", "Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/upgrade/bean/UpgradeCheckBean;", "Lautel/protocol/UpgradeMessage$UpgradeCheck;", "()V", "getParameterMessageType", "Lautel/protocol/DroneBaseParamModel$DroneParameterType;", "pack", "Lcom/google/protobuf/Any;", "bean", "unpack", "message", "expose_release"})
/* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/vmodelx/manager/keyvalue/value/upgrade/UpgradeCheckConvert.class */
public final class UpgradeCheckConvert extends IAutelConverter<UpgradeCheckBean, UpgradeMessage.UpgradeCheck> {
    @Override // com.autel.drone.sdk.vmodelx.manager.keyvalue.converter.IAutelConverter
    @Nullable
    public Any pack(@NotNull UpgradeCheckBean upgradeCheckBean) throws UninitializedMessageException {
        Intrinsics.checkNotNullParameter(upgradeCheckBean, "bean");
        UpgradeMessage.UpgradeCheck.Builder builderNewBuilder = UpgradeMessage.UpgradeCheck.newBuilder();
        builderNewBuilder.setMD5(upgradeCheckBean.getMD5());
        builderNewBuilder.setFilename(upgradeCheckBean.getFilename());
        UpgradeMessage.UpgradeCheck upgradeCheckM10003build = builderNewBuilder.m10003build();
        if (upgradeCheckM10003build == null) {
            return null;
        }
        return AnyUtil.INSTANCE.packMessage(upgradeCheckM10003build);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.autel.drone.sdk.vmodelx.manager.keyvalue.converter.IAutelConverter
    @Nullable
    /* renamed from: unpack */
    public UpgradeCheckBean unpack2(@Nullable Any any) {
        UpgradeCheckBean upgradeCheckBean;
        UpgradeMessage.UpgradeCheck upgradeCheckUnpackMessage = any == null ? null : ProtoAnyExtensionKt.unpackMessage(any, UpgradeMessage.UpgradeCheck.class);
        if (upgradeCheckUnpackMessage == null) {
            upgradeCheckBean = null;
        } else {
            UpgradeCheckBean upgradeCheckBean2 = new UpgradeCheckBean(null, null, 3, null);
            String md5 = upgradeCheckUnpackMessage.getMD5();
            Intrinsics.checkNotNullExpressionValue(md5, "it.mD5");
            upgradeCheckBean2.setMD5(md5);
            String filename = upgradeCheckUnpackMessage.getFilename();
            Intrinsics.checkNotNullExpressionValue(filename, "it.filename");
            upgradeCheckBean2.setFilename(filename);
            upgradeCheckBean = upgradeCheckBean2;
        }
        return upgradeCheckBean;
    }

    @Override // com.autel.drone.sdk.vmodelx.manager.keyvalue.converter.IAutelConverter
    @NotNull
    public DroneBaseParamModel.DroneParameterType getParameterMessageType() {
        return DroneBaseParamModel.DroneParameterType.ANY_DATA;
    }
}
