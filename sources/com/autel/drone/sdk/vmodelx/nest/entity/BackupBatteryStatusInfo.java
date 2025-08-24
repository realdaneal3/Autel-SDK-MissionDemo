package com.autel.drone.sdk.vmodelx.nest.entity;

import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv = {1, 5, 1}, k = 1, xi = 48, d1 = {"�� \n\u0002\u0018\u0002\n\u0002\u0010��\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n��\n\u0002\u0010\u000e\n��\u0018��2\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004J\u0010\u0010\u0006\u001a\u00020\u00072\b\u0010\u0003\u001a\u0004\u0018\u00010\u0004J\b\u0010\b\u001a\u00020\tH\u0016R\u0010\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u0082\u000e¢\u0006\u0002\n��¨\u0006\n"}, d2 = {"Lcom/autel/drone/sdk/vmodelx/nest/entity/BackupBatteryStatusInfo;", "", "()V", "backupBatteryState", "Lcom/autel/drone/sdk/vmodelx/nest/entity/BackupBatteryEnum;", "getBackupBatteryState", "setBackupBatteryState", "", "toString", "", "expose_release"})
/* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/vmodelx/nest/entity/BackupBatteryStatusInfo.class */
public final class BackupBatteryStatusInfo {

    @Nullable
    private BackupBatteryEnum backupBatteryState;

    @Nullable
    public final BackupBatteryEnum getBackupBatteryState() {
        return this.backupBatteryState;
    }

    public final void setBackupBatteryState(@Nullable BackupBatteryEnum backupBatteryEnum) {
        this.backupBatteryState = backupBatteryEnum;
    }

    @NotNull
    public String toString() {
        return "BackupBatteryStatusInfo{err_code=" + this.backupBatteryState + "}";
    }
}
