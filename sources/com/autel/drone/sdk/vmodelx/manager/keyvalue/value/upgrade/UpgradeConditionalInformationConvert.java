package com.autel.drone.sdk.vmodelx.manager.keyvalue.value.upgrade;

import autel.protocol.DroneBaseParamModel;
import autel.protocol.UpgradeMessage;
import com.autel.drone.sdk.vmodelx.extensions.ProtoAnyExtensionKt;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.converter.IAutelConverter;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.flight.enums.DroneFlightModeEnum;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.upgrade.bean.ConditionalInformationBean;
import com.google.protobuf.Any;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv = {1, 5, 1}, k = 1, xi = 48, d1 = {"��\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n��\u0018��2\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0005¢\u0006\u0002\u0010\u0004J\b\u0010\u0005\u001a\u00020\u0006H\u0016J\u0014\u0010\u0007\u001a\u0004\u0018\u00010\u00022\b\u0010\b\u001a\u0004\u0018\u00010\tH\u0016¨\u0006\n"}, d2 = {"Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/upgrade/UpgradeConditionalInformationConvert;", "Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/converter/IAutelConverter;", "Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/upgrade/bean/ConditionalInformationBean;", "Lautel/protocol/UpgradeMessage$UpgradeConditionalInformation;", "()V", "getParameterMessageType", "Lautel/protocol/DroneBaseParamModel$DroneParameterType;", "unpack", "message", "Lcom/google/protobuf/Any;", "expose_release"})
/* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/vmodelx/manager/keyvalue/value/upgrade/UpgradeConditionalInformationConvert.class */
public final class UpgradeConditionalInformationConvert extends IAutelConverter<ConditionalInformationBean, UpgradeMessage.UpgradeConditionalInformation> {
    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.autel.drone.sdk.vmodelx.manager.keyvalue.converter.IAutelConverter
    @Nullable
    /* renamed from: unpack */
    public ConditionalInformationBean unpack2(@Nullable Any any) {
        ConditionalInformationBean conditionalInformationBean;
        UpgradeMessage.UpgradeConditionalInformation upgradeConditionalInformationUnpackMessage = any == null ? null : ProtoAnyExtensionKt.unpackMessage(any, UpgradeMessage.UpgradeConditionalInformation.class);
        if (upgradeConditionalInformationUnpackMessage == null) {
            conditionalInformationBean = null;
        } else {
            ConditionalInformationBean conditionalInformationBean2 = new ConditionalInformationBean(0, null, 3, null);
            conditionalInformationBean2.setBatteryRemainingPower(upgradeConditionalInformationUnpackMessage.getBatteryRemainingPower());
            conditionalInformationBean2.setFlightMode(DroneFlightModeEnum.Companion.findEnum(upgradeConditionalInformationUnpackMessage.getFlightMode()));
            conditionalInformationBean = conditionalInformationBean2;
        }
        return conditionalInformationBean;
    }

    @Override // com.autel.drone.sdk.vmodelx.manager.keyvalue.converter.IAutelConverter
    @NotNull
    public DroneBaseParamModel.DroneParameterType getParameterMessageType() {
        return DroneBaseParamModel.DroneParameterType.ANY_DATA;
    }
}
