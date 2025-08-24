package com.autel.drone.sdk.vmodelx.manager.keyvalue.value.common;

import autel.protocol.DroneEventNotify;
import com.autel.drone.sdk.vmodelx.extensions.ProtoAnyExtensionKt;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.converter.IAutelConverter;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.common.bean.EventInfoBean;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.common.enums.DroneComponentEnum;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.common.enums.DroneComponentIdEnum;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.common.enums.DroneEventEnum;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.common.enums.EventPriorityEnum;
import com.google.protobuf.Any;
import kotlin.Metadata;
import org.jetbrains.annotations.Nullable;

@Metadata(mv = {1, 5, 1}, k = 1, xi = 48, d1 = {"��\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n��\u0018��2\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0005¢\u0006\u0002\u0010\u0004J\u0014\u0010\u0005\u001a\u0004\u0018\u00010\u00022\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007H\u0016¨\u0006\b"}, d2 = {"Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/common/DroneEventConvert;", "Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/converter/IAutelConverter;", "Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/common/bean/EventInfoBean;", "Lautel/protocol/DroneEventNotify$EventInfo;", "()V", "unpack", "message", "Lcom/google/protobuf/Any;", "expose_release"})
/* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/vmodelx/manager/keyvalue/value/common/DroneEventConvert.class */
public final class DroneEventConvert extends IAutelConverter<EventInfoBean, DroneEventNotify.EventInfo> {
    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.autel.drone.sdk.vmodelx.manager.keyvalue.converter.IAutelConverter
    @Nullable
    /* renamed from: unpack */
    public EventInfoBean unpack2(@Nullable Any any) {
        EventInfoBean eventInfoBean;
        DroneEventNotify.EventInfo eventInfoUnpackMessage = any == null ? null : ProtoAnyExtensionKt.unpackMessage(any, DroneEventNotify.EventInfo.class);
        if (eventInfoUnpackMessage == null) {
            eventInfoBean = null;
        } else {
            EventInfoBean eventInfoBean2 = new EventInfoBean(null, null, null, null, 15, null);
            eventInfoBean2.setComponentType(DroneComponentEnum.Companion.findEnum(eventInfoUnpackMessage.getComponentType()));
            eventInfoBean2.setComponentId(DroneComponentIdEnum.Companion.findEnum(eventInfoUnpackMessage.getComponentId()));
            eventInfoBean2.setPriority(EventPriorityEnum.Companion.findEnum(eventInfoUnpackMessage.getPriority()));
            eventInfoBean2.setEventId(DroneEventEnum.Companion.findEnum(eventInfoUnpackMessage.getEventId()));
            eventInfoBean = eventInfoBean2;
        }
        return eventInfoBean;
    }
}
