package com.autel.drone.sdk.vmodelx.manager.keyvalue.value.common;

import autel.protocol.DroneCommandMessageOuterClass;
import com.autel.drone.sdk.vmodelx.extensions.ProtoAnyExtensionKt;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.converter.IAutelConverter;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.AutelProguardKeepTag;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.flight.bean.SystemInfoData;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.flight.enums.DroneFlightModeEnum;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.flight.enums.DroneWorkModeEnum;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.flight.enums.DroneWorkStateEnum;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.flight.enums.FlightControlMainModeEnum;
import com.google.protobuf.Any;
import kotlin.Metadata;
import org.jetbrains.annotations.Nullable;

@Metadata(mv = {1, 5, 1}, k = 1, xi = 48, d1 = {"��\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n��\u0018��2\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u00012\u00020\u0004B\u0005¢\u0006\u0002\u0010\u0005J\u0014\u0010\u0006\u001a\u0004\u0018\u00010\u00022\b\u0010\u0007\u001a\u0004\u0018\u00010\bH\u0016¨\u0006\t"}, d2 = {"Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/common/SystemInitDataConvert;", "Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/converter/IAutelConverter;", "Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/flight/bean/SystemInfoData;", "Lautel/protocol/DroneCommandMessageOuterClass$SystemInitData;", "Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/AutelProguardKeepTag;", "()V", "unpack", "message", "Lcom/google/protobuf/Any;", "expose_release"})
/* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/vmodelx/manager/keyvalue/value/common/SystemInitDataConvert.class */
public final class SystemInitDataConvert extends IAutelConverter<SystemInfoData, DroneCommandMessageOuterClass.SystemInitData> implements AutelProguardKeepTag {
    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.autel.drone.sdk.vmodelx.manager.keyvalue.converter.IAutelConverter
    @Nullable
    /* renamed from: unpack */
    public SystemInfoData unpack2(@Nullable Any any) {
        SystemInfoData systemInfoData;
        DroneCommandMessageOuterClass.SystemInitData systemInitDataUnpackMessage = any == null ? null : ProtoAnyExtensionKt.unpackMessage(any, DroneCommandMessageOuterClass.SystemInitData.class);
        if (systemInitDataUnpackMessage == null) {
            systemInfoData = null;
        } else {
            SystemInfoData systemInfoData2 = new SystemInfoData(null, null, 0, 0, null, null, null, null, 255, null);
            systemInfoData2.setMainControlVersion(systemInitDataUnpackMessage.getMainControlVersion());
            systemInfoData2.setDroneSN(systemInitDataUnpackMessage.getDroneSN());
            systemInfoData2.setDroneType(systemInitDataUnpackMessage.getDroneType());
            systemInfoData2.setActiveState(systemInitDataUnpackMessage.getActiveState());
            systemInfoData2.setFlightMode(DroneFlightModeEnum.Companion.findEnum(systemInitDataUnpackMessage.getFlightMode()));
            systemInfoData2.setDroneMainMode(FlightControlMainModeEnum.Companion.findEnum(systemInitDataUnpackMessage.getDroneMainMode()));
            systemInfoData2.setDroneWorkMode(DroneWorkModeEnum.Companion.findEnum(systemInitDataUnpackMessage.getDroneWorkMode()));
            systemInfoData2.setDroneWorkStatus(DroneWorkStateEnum.Companion.findEnum(systemInitDataUnpackMessage.getDroneWorkStatus()));
            systemInfoData = systemInfoData2;
        }
        return systemInfoData;
    }
}
