package com.autel.drone.sdk.vmodelx.manager.keyvalue.value.common;

import autel.protocol.FlightControlMessage;
import com.autel.drone.sdk.vmodelx.extensions.ProtoAnyExtensionKt;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.converter.IAutelConverter;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.AutelProguardKeepTag;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.common.bean.DroneAllLedStatusBean;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.common.bean.DroneLedStatusBean;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.common.enums.DroneLedStatusEnum;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.common.enums.DroneLedTypeEnum;
import com.google.protobuf.Any;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import org.jetbrains.annotations.Nullable;

@Metadata(mv = {1, 5, 1}, k = 1, xi = 48, d1 = {"��\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n��\u0018��2\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u00012\u00020\u0004B\u0005¢\u0006\u0002\u0010\u0005J\u0014\u0010\u0006\u001a\u0004\u0018\u00010\u00022\b\u0010\u0007\u001a\u0004\u0018\u00010\bH\u0016¨\u0006\t"}, d2 = {"Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/common/DroneAllLedStatusConverter;", "Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/converter/IAutelConverter;", "Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/common/bean/DroneAllLedStatusBean;", "Lautel/protocol/FlightControlMessage$DroneAllLedStatus;", "Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/AutelProguardKeepTag;", "()V", "unpack", "message", "Lcom/google/protobuf/Any;", "expose_release"})
/* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/vmodelx/manager/keyvalue/value/common/DroneAllLedStatusConverter.class */
public final class DroneAllLedStatusConverter extends IAutelConverter<DroneAllLedStatusBean, FlightControlMessage.DroneAllLedStatus> implements AutelProguardKeepTag {
    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.autel.drone.sdk.vmodelx.manager.keyvalue.converter.IAutelConverter
    @Nullable
    /* renamed from: unpack */
    public DroneAllLedStatusBean unpack2(@Nullable Any any) {
        DroneAllLedStatusBean droneAllLedStatusBean;
        FlightControlMessage.DroneAllLedStatus droneAllLedStatusUnpackMessage = any == null ? null : ProtoAnyExtensionKt.unpackMessage(any, FlightControlMessage.DroneAllLedStatus.class);
        if (droneAllLedStatusUnpackMessage == null) {
            droneAllLedStatusBean = null;
        } else {
            DroneAllLedStatusBean droneAllLedStatusBean2 = new DroneAllLedStatusBean(null, false, 3, null);
            droneAllLedStatusBean2.setNightLedStatus(droneAllLedStatusUnpackMessage.getNightLedStatus() != 0);
            List<FlightControlMessage.DroneLedStatus> ledsStatusList = droneAllLedStatusUnpackMessage.getLedsStatusList();
            if (ledsStatusList != null) {
                ArrayList arrayList = new ArrayList();
                droneAllLedStatusBean2.setLedsStatus(arrayList);
                for (FlightControlMessage.DroneLedStatus droneLedStatus : ledsStatusList) {
                    arrayList.add(new DroneLedStatusBean(DroneLedTypeEnum.Companion.findEnum(droneLedStatus.getLedType()), DroneLedStatusEnum.Companion.findEnum(droneLedStatus.getLedstatus())));
                }
            }
            droneAllLedStatusBean = droneAllLedStatusBean2;
        }
        return droneAllLedStatusBean;
    }
}
