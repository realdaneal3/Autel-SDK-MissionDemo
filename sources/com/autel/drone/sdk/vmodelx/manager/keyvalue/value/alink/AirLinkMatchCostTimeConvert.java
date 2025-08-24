package com.autel.drone.sdk.vmodelx.manager.keyvalue.value.alink;

import autel.protocol.AirLinkMessage;
import autel.protocol.DroneBaseParamModel;
import com.autel.drone.sdk.vmodelx.extensions.ProtoAnyExtensionKt;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.converter.IAutelConverter;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.alink.bean.AirlinkMatchCostTimeBean;
import com.google.protobuf.Any;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv = {1, 5, 1}, k = 1, xi = 48, d1 = {"��\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n��\u0018��2\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0005¢\u0006\u0002\u0010\u0004J\b\u0010\u0005\u001a\u00020\u0006H\u0016J\u0014\u0010\u0007\u001a\u0004\u0018\u00010\u00022\b\u0010\b\u001a\u0004\u0018\u00010\tH\u0016¨\u0006\n"}, d2 = {"Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/alink/AirLinkMatchCostTimeConvert;", "Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/converter/IAutelConverter;", "Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/alink/bean/AirlinkMatchCostTimeBean;", "Lautel/protocol/AirLinkMessage$AirLinkSignalStrengthNtfy;", "()V", "getParameterMessageType", "Lautel/protocol/DroneBaseParamModel$DroneParameterType;", "unpack", "message", "Lcom/google/protobuf/Any;", "expose_release"})
/* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/vmodelx/manager/keyvalue/value/alink/AirLinkMatchCostTimeConvert.class */
public final class AirLinkMatchCostTimeConvert extends IAutelConverter<AirlinkMatchCostTimeBean, AirLinkMessage.AirLinkSignalStrengthNtfy> {
    @Override // com.autel.drone.sdk.vmodelx.manager.keyvalue.converter.IAutelConverter
    @NotNull
    public DroneBaseParamModel.DroneParameterType getParameterMessageType() {
        return DroneBaseParamModel.DroneParameterType.ANY_DATA;
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.autel.drone.sdk.vmodelx.manager.keyvalue.converter.IAutelConverter
    @Nullable
    /* renamed from: unpack */
    public AirlinkMatchCostTimeBean unpack2(@Nullable Any any) {
        AirlinkMatchCostTimeBean airlinkMatchCostTimeBean;
        if ((any == null ? null : ProtoAnyExtensionKt.unpackMessage(any, AirLinkMessage.AirLinkSignalStrengthNtfy.class)) == null) {
            airlinkMatchCostTimeBean = null;
        } else {
            airlinkMatchCostTimeBean = airlinkMatchCostTimeBean;
            AirlinkMatchCostTimeBean airlinkMatchCostTimeBean2 = new AirlinkMatchCostTimeBean(null, 0, 3, null);
        }
        return airlinkMatchCostTimeBean;
    }
}
