package com.autel.drone.sdk.vmodelx.manager.keyvalue.value.common.bean;

import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.common.enums.DroneComponentEnum;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.common.enums.DroneComponentIdEnum;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.common.enums.DroneEventEnum;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.common.enums.EventPriorityEnum;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv = {1, 5, 1}, k = 1, xi = 48, d1 = {"��8\n\u0002\u0018\u0002\n\u0002\u0010��\n��\n\u0002\u0018\u0002\n��\n\u0002\u0018\u0002\n��\n\u0002\u0018\u0002\n��\n\u0002\u0018\u0002\n\u0002\b\u0017\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n��\n\u0002\u0010\u000e\n��\b\u0086\b\u0018��2\u00020\u0001B-\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007\u0012\b\b\u0002\u0010\b\u001a\u00020\t¢\u0006\u0002\u0010\nJ\t\u0010\u001b\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001c\u001a\u00020\u0005HÆ\u0003J\t\u0010\u001d\u001a\u00020\u0007HÆ\u0003J\t\u0010\u001e\u001a\u00020\tHÆ\u0003J1\u0010\u001f\u001a\u00020��2\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\tHÆ\u0001J\u0013\u0010 \u001a\u00020!2\b\u0010\"\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010#\u001a\u00020$HÖ\u0001J\t\u0010%\u001a\u00020&HÖ\u0001R\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012R\u001a\u0010\b\u001a\u00020\tX\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016R\u001a\u0010\u0006\u001a\u00020\u0007X\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001a¨\u0006'"}, d2 = {"Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/common/bean/EventInfoBean;", "", "componentType", "Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/common/enums/DroneComponentEnum;", "componentId", "Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/common/enums/DroneComponentIdEnum;", "priority", "Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/common/enums/EventPriorityEnum;", "eventId", "Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/common/enums/DroneEventEnum;", "(Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/common/enums/DroneComponentEnum;Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/common/enums/DroneComponentIdEnum;Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/common/enums/EventPriorityEnum;Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/common/enums/DroneEventEnum;)V", "getComponentId", "()Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/common/enums/DroneComponentIdEnum;", "setComponentId", "(Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/common/enums/DroneComponentIdEnum;)V", "getComponentType", "()Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/common/enums/DroneComponentEnum;", "setComponentType", "(Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/common/enums/DroneComponentEnum;)V", "getEventId", "()Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/common/enums/DroneEventEnum;", "setEventId", "(Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/common/enums/DroneEventEnum;)V", "getPriority", "()Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/common/enums/EventPriorityEnum;", "setPriority", "(Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/common/enums/EventPriorityEnum;)V", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "", "toString", "", "expose_release"})
/* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/vmodelx/manager/keyvalue/value/common/bean/EventInfoBean.class */
public final class EventInfoBean {

    @NotNull
    private DroneComponentEnum componentType;

    @NotNull
    private DroneComponentIdEnum componentId;

    @NotNull
    private EventPriorityEnum priority;

    @NotNull
    private DroneEventEnum eventId;

    public EventInfoBean(@NotNull DroneComponentEnum droneComponentEnum, @NotNull DroneComponentIdEnum droneComponentIdEnum, @NotNull EventPriorityEnum eventPriorityEnum, @NotNull DroneEventEnum droneEventEnum) {
        Intrinsics.checkNotNullParameter(droneComponentEnum, "componentType");
        Intrinsics.checkNotNullParameter(droneComponentIdEnum, "componentId");
        Intrinsics.checkNotNullParameter(eventPriorityEnum, "priority");
        Intrinsics.checkNotNullParameter(droneEventEnum, "eventId");
        this.componentType = droneComponentEnum;
        this.componentId = droneComponentIdEnum;
        this.priority = eventPriorityEnum;
        this.eventId = droneEventEnum;
    }

    public /* synthetic */ EventInfoBean(DroneComponentEnum droneComponentEnum, DroneComponentIdEnum droneComponentIdEnum, EventPriorityEnum eventPriorityEnum, DroneEventEnum droneEventEnum, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? DroneComponentEnum.UNKNOWN : droneComponentEnum, (i & 2) != 0 ? DroneComponentIdEnum.NONE : droneComponentIdEnum, (i & 4) != 0 ? EventPriorityEnum.UNKNOWN : eventPriorityEnum, (i & 8) != 0 ? DroneEventEnum.UNKNOWN : droneEventEnum);
    }

    public static /* synthetic */ EventInfoBean copy$default(EventInfoBean eventInfoBean, DroneComponentEnum droneComponentEnum, DroneComponentIdEnum droneComponentIdEnum, EventPriorityEnum eventPriorityEnum, DroneEventEnum droneEventEnum, int i, Object obj) {
        if ((i & 1) != 0) {
            droneComponentEnum = eventInfoBean.componentType;
        }
        if ((i & 2) != 0) {
            droneComponentIdEnum = eventInfoBean.componentId;
        }
        if ((i & 4) != 0) {
            eventPriorityEnum = eventInfoBean.priority;
        }
        if ((i & 8) != 0) {
            droneEventEnum = eventInfoBean.eventId;
        }
        return eventInfoBean.copy(droneComponentEnum, droneComponentIdEnum, eventPriorityEnum, droneEventEnum);
    }

    public EventInfoBean() {
        this(null, null, null, null, 15, null);
    }

    @NotNull
    public final DroneComponentEnum getComponentType() {
        return this.componentType;
    }

    public final void setComponentType(@NotNull DroneComponentEnum droneComponentEnum) {
        Intrinsics.checkNotNullParameter(droneComponentEnum, "<set-?>");
        this.componentType = droneComponentEnum;
    }

    @NotNull
    public final DroneComponentIdEnum getComponentId() {
        return this.componentId;
    }

    public final void setComponentId(@NotNull DroneComponentIdEnum droneComponentIdEnum) {
        Intrinsics.checkNotNullParameter(droneComponentIdEnum, "<set-?>");
        this.componentId = droneComponentIdEnum;
    }

    @NotNull
    public final EventPriorityEnum getPriority() {
        return this.priority;
    }

    public final void setPriority(@NotNull EventPriorityEnum eventPriorityEnum) {
        Intrinsics.checkNotNullParameter(eventPriorityEnum, "<set-?>");
        this.priority = eventPriorityEnum;
    }

    @NotNull
    public final DroneEventEnum getEventId() {
        return this.eventId;
    }

    public final void setEventId(@NotNull DroneEventEnum droneEventEnum) {
        Intrinsics.checkNotNullParameter(droneEventEnum, "<set-?>");
        this.eventId = droneEventEnum;
    }

    @NotNull
    public final DroneComponentEnum component1() {
        return this.componentType;
    }

    @NotNull
    public final DroneComponentIdEnum component2() {
        return this.componentId;
    }

    @NotNull
    public final EventPriorityEnum component3() {
        return this.priority;
    }

    @NotNull
    public final DroneEventEnum component4() {
        return this.eventId;
    }

    @NotNull
    public final EventInfoBean copy(@NotNull DroneComponentEnum droneComponentEnum, @NotNull DroneComponentIdEnum droneComponentIdEnum, @NotNull EventPriorityEnum eventPriorityEnum, @NotNull DroneEventEnum droneEventEnum) {
        Intrinsics.checkNotNullParameter(droneComponentEnum, "componentType");
        Intrinsics.checkNotNullParameter(droneComponentIdEnum, "componentId");
        Intrinsics.checkNotNullParameter(eventPriorityEnum, "priority");
        Intrinsics.checkNotNullParameter(droneEventEnum, "eventId");
        return new EventInfoBean(droneComponentEnum, droneComponentIdEnum, eventPriorityEnum, droneEventEnum);
    }

    @NotNull
    public String toString() {
        return "EventInfoBean(componentType=" + this.componentType + ", componentId=" + this.componentId + ", priority=" + this.priority + ", eventId=" + this.eventId + ")";
    }

    public int hashCode() {
        return this.eventId.hashCode() + ((this.priority.hashCode() + ((this.componentId.hashCode() + (this.componentType.hashCode() * 31)) * 31)) * 31);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof EventInfoBean)) {
            return false;
        }
        EventInfoBean eventInfoBean = (EventInfoBean) obj;
        return this.componentType == eventInfoBean.componentType && this.componentId == eventInfoBean.componentId && this.priority == eventInfoBean.priority && this.eventId == eventInfoBean.eventId;
    }
}
