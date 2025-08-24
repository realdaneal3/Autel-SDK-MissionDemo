package com.autel.drone.sdk.vmodelx.manager.keyvalue.value.upgrade;

import autel.protocol.DroneBaseParamModel;
import autel.protocol.UpgradeMessage;
import com.autel.drone.sdk.vmodelx.extensions.AnyUtil;
import com.autel.drone.sdk.vmodelx.extensions.ProtoAnyExtensionKt;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.converter.IAutelConverter;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.upgrade.bean.UpgradeResultBean;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.upgrade.enums.ResponseResultEnum;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.upgrade.enums.UpgradeErrorTypeEnum;
import com.google.protobuf.Any;
import com.google.protobuf.UninitializedMessageException;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv = {1, 5, 1}, k = 1, xi = 48, d1 = {"��\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n��\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018��2\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0005¢\u0006\u0002\u0010\u0004J\b\u0010\u0005\u001a\u00020\u0006H\u0016J\u0012\u0010\u0007\u001a\u0004\u0018\u00010\b2\u0006\u0010\t\u001a\u00020\u0002H\u0016J\u0014\u0010\n\u001a\u0004\u0018\u00010\u00022\b\u0010\u000b\u001a\u0004\u0018\u00010\bH\u0016¨\u0006\f"}, d2 = {"Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/upgrade/UpgradeResultConvert;", "Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/converter/IAutelConverter;", "Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/upgrade/bean/UpgradeResultBean;", "Lautel/protocol/UpgradeMessage$UpgradeResult;", "()V", "getParameterMessageType", "Lautel/protocol/DroneBaseParamModel$DroneParameterType;", "pack", "Lcom/google/protobuf/Any;", "bean", "unpack", "message", "expose_release"})
/* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/vmodelx/manager/keyvalue/value/upgrade/UpgradeResultConvert.class */
public final class UpgradeResultConvert extends IAutelConverter<UpgradeResultBean, UpgradeMessage.UpgradeResult> {
    @Override // com.autel.drone.sdk.vmodelx.manager.keyvalue.converter.IAutelConverter
    @Nullable
    public Any pack(@NotNull UpgradeResultBean upgradeResultBean) throws UninitializedMessageException {
        Intrinsics.checkNotNullParameter(upgradeResultBean, "bean");
        UpgradeMessage.UpgradeResult.Builder builderNewBuilder = UpgradeMessage.UpgradeResult.newBuilder();
        builderNewBuilder.setResult(upgradeResultBean.getResult().getValue());
        builderNewBuilder.setErrCode(upgradeResultBean.getErrCode().getValue());
        builderNewBuilder.setErrDesc(upgradeResultBean.getErrDesc());
        UpgradeMessage.UpgradeResult upgradeResultM10614build = builderNewBuilder.m10614build();
        if (upgradeResultM10614build == null) {
            return null;
        }
        return AnyUtil.INSTANCE.packMessage(upgradeResultM10614build);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.autel.drone.sdk.vmodelx.manager.keyvalue.converter.IAutelConverter
    @Nullable
    /* renamed from: unpack */
    public UpgradeResultBean unpack2(@Nullable Any any) {
        UpgradeResultBean upgradeResultBean;
        UpgradeMessage.UpgradeResult upgradeResultUnpackMessage = any == null ? null : ProtoAnyExtensionKt.unpackMessage(any, UpgradeMessage.UpgradeResult.class);
        if (upgradeResultUnpackMessage == null) {
            upgradeResultBean = null;
        } else {
            UpgradeResultBean upgradeResultBean2 = new UpgradeResultBean(null, null, null, 7, null);
            upgradeResultBean2.setResult(ResponseResultEnum.Companion.findEnum(upgradeResultUnpackMessage.getResult()));
            upgradeResultBean2.setErrCode(UpgradeErrorTypeEnum.Companion.findEnum(upgradeResultUnpackMessage.getErrCode()));
            String errDesc = upgradeResultUnpackMessage.getErrDesc();
            Intrinsics.checkNotNullExpressionValue(errDesc, "it.errDesc");
            upgradeResultBean2.setErrDesc(errDesc);
            upgradeResultBean = upgradeResultBean2;
        }
        return upgradeResultBean;
    }

    @Override // com.autel.drone.sdk.vmodelx.manager.keyvalue.converter.IAutelConverter
    @NotNull
    public DroneBaseParamModel.DroneParameterType getParameterMessageType() {
        return DroneBaseParamModel.DroneParameterType.ANY_DATA;
    }
}
