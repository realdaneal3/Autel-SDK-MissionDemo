package com.autel.drone.sdk.vmodelx.manager.keyvalue.value.common;

import autel.protocol.RemoteControlMessage;
import com.autel.drone.sdk.vmodelx.extensions.ProtoAnyExtensionKt;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.converter.IAutelConverter;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.AutelProguardKeepTag;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.remotecontrol.bean.HardwareButtonInfoBean;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.remotecontrol.enums.RCButtonTypeEnum;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.remotecontrol.enums.RcButtonStateEnum;
import com.google.protobuf.Any;
import kotlin.Metadata;
import org.jetbrains.annotations.Nullable;

@Metadata(mv = {1, 5, 1}, k = 1, xi = 48, d1 = {"��\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n��\u0018��2\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u00012\u00020\u0004B\u0005¢\u0006\u0002\u0010\u0005J\u0014\u0010\u0006\u001a\u0004\u0018\u00010\u00022\b\u0010\u0007\u001a\u0004\u0018\u00010\bH\u0016¨\u0006\t"}, d2 = {"Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/common/RCHardwareButtonInfoConvert;", "Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/converter/IAutelConverter;", "Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/remotecontrol/bean/HardwareButtonInfoBean;", "Lautel/protocol/RemoteControlMessage$RCHardwareButtonInfoNtfy;", "Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/AutelProguardKeepTag;", "()V", "unpack", "message", "Lcom/google/protobuf/Any;", "expose_release"})
/* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/vmodelx/manager/keyvalue/value/common/RCHardwareButtonInfoConvert.class */
public final class RCHardwareButtonInfoConvert extends IAutelConverter<HardwareButtonInfoBean, RemoteControlMessage.RCHardwareButtonInfoNtfy> implements AutelProguardKeepTag {
    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.autel.drone.sdk.vmodelx.manager.keyvalue.converter.IAutelConverter
    @Nullable
    /* renamed from: unpack */
    public HardwareButtonInfoBean unpack2(@Nullable Any any) {
        HardwareButtonInfoBean hardwareButtonInfoBean;
        RemoteControlMessage.RCHardwareButtonInfoNtfy rCHardwareButtonInfoNtfyUnpackMessage = any == null ? null : ProtoAnyExtensionKt.unpackMessage(any, RemoteControlMessage.RCHardwareButtonInfoNtfy.class);
        if (rCHardwareButtonInfoNtfyUnpackMessage == null) {
            hardwareButtonInfoBean = null;
        } else {
            HardwareButtonInfoBean hardwareButtonInfoBean2 = new HardwareButtonInfoBean(null, null, 0, 7, null);
            hardwareButtonInfoBean2.setButtonType(RCButtonTypeEnum.Companion.findEnum(rCHardwareButtonInfoNtfyUnpackMessage.getButtonType()));
            hardwareButtonInfoBean2.setClickType(RcButtonStateEnum.Companion.findEnum(rCHardwareButtonInfoNtfyUnpackMessage.getClickType()));
            hardwareButtonInfoBean2.setThumbWheelValue(rCHardwareButtonInfoNtfyUnpackMessage.getThumbWheelValue());
            hardwareButtonInfoBean = hardwareButtonInfoBean2;
        }
        return hardwareButtonInfoBean;
    }
}
