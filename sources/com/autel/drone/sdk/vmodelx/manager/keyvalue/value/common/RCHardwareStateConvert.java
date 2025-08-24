package com.autel.drone.sdk.vmodelx.manager.keyvalue.value.common;

import autel.protocol.RemoteControlMessage;
import com.autel.drone.sdk.vmodelx.extensions.ProtoAnyExtensionKt;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.converter.IAutelConverter;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.AutelProguardKeepTag;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.remotecontrol.bean.RCHardwareStateNtfyBean;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.remotecontrol.enums.RCButtonTypeEnum;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.remotecontrol.enums.RcFlightModeEnum;
import com.google.protobuf.Any;
import kotlin.Metadata;
import org.jetbrains.annotations.Nullable;

@Metadata(mv = {1, 5, 1}, k = 1, xi = 48, d1 = {"��\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n��\u0018��2\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u00012\u00020\u0004B\u0005¢\u0006\u0002\u0010\u0005J\u0014\u0010\u0006\u001a\u0004\u0018\u00010\u00022\b\u0010\u0007\u001a\u0004\u0018\u00010\bH\u0016¨\u0006\t"}, d2 = {"Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/common/RCHardwareStateConvert;", "Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/converter/IAutelConverter;", "Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/remotecontrol/bean/RCHardwareStateNtfyBean;", "Lautel/protocol/RemoteControlMessage$RCHardwareStateNtfy;", "Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/AutelProguardKeepTag;", "()V", "unpack", "message", "Lcom/google/protobuf/Any;", "expose_release"})
/* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/vmodelx/manager/keyvalue/value/common/RCHardwareStateConvert.class */
public final class RCHardwareStateConvert extends IAutelConverter<RCHardwareStateNtfyBean, RemoteControlMessage.RCHardwareStateNtfy> implements AutelProguardKeepTag {
    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.autel.drone.sdk.vmodelx.manager.keyvalue.converter.IAutelConverter
    @Nullable
    /* renamed from: unpack */
    public RCHardwareStateNtfyBean unpack2(@Nullable Any any) {
        RCHardwareStateNtfyBean rCHardwareStateNtfyBean;
        RemoteControlMessage.RCHardwareStateNtfy rCHardwareStateNtfyUnpackMessage = any == null ? null : ProtoAnyExtensionKt.unpackMessage(any, RemoteControlMessage.RCHardwareStateNtfy.class);
        if (rCHardwareStateNtfyUnpackMessage == null) {
            rCHardwareStateNtfyBean = null;
        } else {
            RCHardwareStateNtfyBean rCHardwareStateNtfyBean2 = new RCHardwareStateNtfyBean(0, 0, 0, 0, 0, 0, null, null, 0, 511, null);
            rCHardwareStateNtfyBean2.setLeftHorizontalValue(rCHardwareStateNtfyUnpackMessage.getLeftHorizontalValue());
            rCHardwareStateNtfyBean2.setLeftVerticalValue(rCHardwareStateNtfyUnpackMessage.getLeftVerticalValue());
            rCHardwareStateNtfyBean2.setRightHorizontalValue(rCHardwareStateNtfyUnpackMessage.getRightHorizontalValue());
            rCHardwareStateNtfyBean2.setRightVerticalValue(rCHardwareStateNtfyUnpackMessage.getRightVerticalValue());
            rCHardwareStateNtfyBean2.setWheelValue1(rCHardwareStateNtfyUnpackMessage.getWheelValue1());
            rCHardwareStateNtfyBean2.setWheelValue2(rCHardwareStateNtfyUnpackMessage.getWheelValue2());
            rCHardwareStateNtfyBean2.setFlightMode(RcFlightModeEnum.Companion.findEnum(rCHardwareStateNtfyUnpackMessage.getFlightMode()));
            rCHardwareStateNtfyBean2.setButtonType(RCButtonTypeEnum.Companion.findEnum(rCHardwareStateNtfyUnpackMessage.getButtonType()));
            rCHardwareStateNtfyBean2.setCombinedButtonType(rCHardwareStateNtfyUnpackMessage.getCombinedButtonType());
            rCHardwareStateNtfyBean = rCHardwareStateNtfyBean2;
        }
        return rCHardwareStateNtfyBean;
    }
}
