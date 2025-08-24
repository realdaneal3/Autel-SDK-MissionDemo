package com.autel.drone.sdk.vmodelx.nest.entity;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv = {1, 5, 1}, k = 1, xi = 48, d1 = {"��\u0018\n\u0002\u0018\u0002\n\u0002\u0010��\n��\n\u0002\u0010\u000b\n\u0002\b\n\n\u0002\u0010\u000e\n��\u0018��2\u00020\u0001B\u001d\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u0005J\b\u0010\r\u001a\u00020\u000eH\u0016R\u001e\u0010\u0004\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u0010\n\u0002\u0010\n\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u001e\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u0010\n\u0002\u0010\n\u001a\u0004\b\u000b\u0010\u0007\"\u0004\b\f\u0010\t¨\u0006\u000f"}, d2 = {"Lcom/autel/drone/sdk/vmodelx/nest/entity/SensorStatus;", "", "communicationFail", "", "alarmFlag", "(Ljava/lang/Boolean;Ljava/lang/Boolean;)V", "getAlarmFlag", "()Ljava/lang/Boolean;", "setAlarmFlag", "(Ljava/lang/Boolean;)V", "Ljava/lang/Boolean;", "getCommunicationFail", "setCommunicationFail", "toString", "", "expose_release"})
/* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/vmodelx/nest/entity/SensorStatus.class */
public final class SensorStatus {

    @Nullable
    private Boolean communicationFail;

    @Nullable
    private Boolean alarmFlag;

    public SensorStatus(@Nullable Boolean bool, @Nullable Boolean bool2) {
        this.communicationFail = bool;
        this.alarmFlag = bool2;
    }

    public /* synthetic */ SensorStatus(Boolean bool, Boolean bool2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? Boolean.FALSE : bool, (i & 2) != 0 ? Boolean.FALSE : bool2);
    }

    public SensorStatus() {
        this(null, null, 3, null);
    }

    @Nullable
    public final Boolean getCommunicationFail() {
        return this.communicationFail;
    }

    public final void setCommunicationFail(@Nullable Boolean bool) {
        this.communicationFail = bool;
    }

    @Nullable
    public final Boolean getAlarmFlag() {
        return this.alarmFlag;
    }

    public final void setAlarmFlag(@Nullable Boolean bool) {
        this.alarmFlag = bool;
    }

    @NotNull
    public String toString() {
        return "SensorStatus(communicationFail=" + this.communicationFail + ", alarmFlag=" + this.alarmFlag + ")";
    }
}
