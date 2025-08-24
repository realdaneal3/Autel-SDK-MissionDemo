package com.autel.drone.sdk.vmodelx.manager.keyvalue.value.common;

import autel.protocol.DroneCommandMessageOuterClass;
import com.autel.drone.sdk.vmodelx.extensions.ProtoAnyExtensionKt;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.converter.IAutelConverter;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.common.bean.DeviceTempConnectBean;
import com.google.protobuf.Any;
import kotlin.Metadata;
import org.jetbrains.annotations.Nullable;

@Metadata(mv = {1, 5, 1}, k = 1, xi = 48, d1 = {"��\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n��\u0018��2\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0005¢\u0006\u0002\u0010\u0004J\u0014\u0010\u0005\u001a\u0004\u0018\u00010\u00022\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007H\u0016¨\u0006\b"}, d2 = {"Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/common/DeviceTempConnectConvert;", "Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/converter/IAutelConverter;", "Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/common/bean/DeviceTempConnectBean;", "Lautel/protocol/DroneCommandMessageOuterClass$DeviceTempConnectInfo;", "()V", "unpack", "message", "Lcom/google/protobuf/Any;", "expose_release"})
/* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/vmodelx/manager/keyvalue/value/common/DeviceTempConnectConvert.class */
public final class DeviceTempConnectConvert extends IAutelConverter<DeviceTempConnectBean, DroneCommandMessageOuterClass.DeviceTempConnectInfo> {
    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.autel.drone.sdk.vmodelx.manager.keyvalue.converter.IAutelConverter
    @Nullable
    /* renamed from: unpack */
    public DeviceTempConnectBean unpack2(@Nullable Any any) {
        DeviceTempConnectBean deviceTempConnectBean;
        DroneCommandMessageOuterClass.DeviceTempConnectInfo deviceTempConnectInfoUnpackMessage = any == null ? null : ProtoAnyExtensionKt.unpackMessage(any, DroneCommandMessageOuterClass.DeviceTempConnectInfo.class);
        if (deviceTempConnectInfoUnpackMessage == null) {
            deviceTempConnectBean = null;
        } else {
            DeviceTempConnectBean deviceTempConnectBean2 = new DeviceTempConnectBean(null, 0.0f, false, null, 15, null);
            deviceTempConnectBean2.setDroneSn(deviceTempConnectInfoUnpackMessage.getDroneSn());
            deviceTempConnectBean2.setDroneBatteryPercentage(deviceTempConnectInfoUnpackMessage.getDroneBatteryPercentage());
            deviceTempConnectBean2.setMatched(deviceTempConnectInfoUnpackMessage.getIsMatched() == 1);
            deviceTempConnectBean2.setDroneName(deviceTempConnectInfoUnpackMessage.getDroneName());
            deviceTempConnectBean = deviceTempConnectBean2;
        }
        return deviceTempConnectBean;
    }
}
