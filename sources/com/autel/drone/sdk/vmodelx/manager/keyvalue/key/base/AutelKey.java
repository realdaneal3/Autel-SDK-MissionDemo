package com.autel.drone.sdk.vmodelx.manager.keyvalue.key.base;

import androidx.annotation.NonNull;
import com.autel.base.proguard.p0;
import com.autel.drone.sdk.vmodelx.SDKManager;
import com.autel.drone.sdk.vmodelx.manager.DeviceManager;
import com.autel.drone.sdk.vmodelx.module.camera.bean.LensTypeEnum;
import java.util.Objects;

/* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/vmodelx/manager/keyvalue/key/base/AutelKey.class */
public class AutelKey<T> {
    public final int mProductId = 0;
    public final int mComponentIndex;
    public final int mSubComponentIndex;
    public final AutelKeyInfo<T> mKeyInfo;

    /* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/vmodelx/manager/keyvalue/key/base/AutelKey$ActionKey.class */
    public static class ActionKey<T, ResultType> extends AutelKey<T> {
        public AutelActionKeyInfo<T, ResultType> mActionKeyInfo;

        public ActionKey(int i, int i2, int i3, AutelActionKeyInfo<T, ResultType> autelActionKeyInfo) {
            super(i, i2, i3, autelActionKeyInfo);
            this.mActionKeyInfo = autelActionKeyInfo;
        }

        @Override // com.autel.drone.sdk.vmodelx.manager.keyvalue.key.base.AutelKey
        public AutelActionKeyInfo<T, ResultType> getKeyInfo() {
            return this.mActionKeyInfo;
        }
    }

    private AutelKey(int i, int i2, int i3, AutelKeyInfo autelKeyInfo) {
        this.mSubComponentIndex = i2;
        this.mKeyInfo = autelKeyInfo;
        this.mComponentIndex = i;
    }

    public static <T> AutelKey<T> create(AutelKeyInfo<T> autelKeyInfo) {
        return new AutelKey<>(autelKeyInfo.componentType, autelKeyInfo.mSubComponentIndex, 0, autelKeyInfo);
    }

    public static <T> AutelKey<T> create(AutelKeyInfo<T> autelKeyInfo, int i, int i2) {
        return new AutelKey<>(i, i2, 0, autelKeyInfo);
    }

    public static <T> AutelKey<T> create(AutelKeyInfo<T> autelKeyInfo, int i) {
        return new AutelKey<>(autelKeyInfo.componentType, i, 0, autelKeyInfo);
    }

    public static <T> AutelKey<T> create(AutelKeyInfo<T> autelKeyInfo, LensTypeEnum lensTypeEnum) {
        int iIntValue = DeviceManager.Companion.getDeviceManager().getFirstDroneDevice().getCameraAbilitySetManger().getLenId(lensTypeEnum, SDKManager.get().getGimbalDeviceType()).intValue();
        return new AutelKey<>(autelKeyInfo.componentType, iIntValue, iIntValue, autelKeyInfo);
    }

    public static <T, ResultType> ActionKey<T, ResultType> create(AutelActionKeyInfo<T, ResultType> autelActionKeyInfo) {
        return new ActionKey<>(autelActionKeyInfo.componentType, autelActionKeyInfo.mSubComponentIndex, 0, autelActionKeyInfo);
    }

    public static <T, ResultType> ActionKey<T, ResultType> create(AutelActionKeyInfo<T, ResultType> autelActionKeyInfo, int i, int i2) {
        return new ActionKey<>(i, i2, 0, autelActionKeyInfo);
    }

    public static <T, ResultType> ActionKey<T, ResultType> create(AutelActionKeyInfo<T, ResultType> autelActionKeyInfo, int i) {
        return new ActionKey<>(autelActionKeyInfo.componentType, autelActionKeyInfo.mSubComponentIndex, i, autelActionKeyInfo);
    }

    public static <T, ResultType> ActionKey<T, ResultType> create(AutelActionKeyInfo<T, ResultType> autelActionKeyInfo, LensTypeEnum lensTypeEnum) {
        int iIntValue = DeviceManager.Companion.getDeviceManager().getFirstDroneDevice().getCameraAbilitySetManger().getLenId(lensTypeEnum, SDKManager.get().getGimbalDeviceType()).intValue();
        return new ActionKey<>(autelActionKeyInfo.componentType, iIntValue, iIntValue, autelActionKeyInfo);
    }

    public AutelKeyInfo<T> getKeyInfo() {
        return this.mKeyInfo;
    }

    public boolean canGet() {
        AutelKeyInfo<T> autelKeyInfo = this.mKeyInfo;
        if (autelKeyInfo != null) {
            return autelKeyInfo.canGet;
        }
        return false;
    }

    public boolean canSet() {
        AutelKeyInfo<T> autelKeyInfo = this.mKeyInfo;
        if (autelKeyInfo != null) {
            return autelKeyInfo.canSet;
        }
        return false;
    }

    public boolean canListen() {
        AutelKeyInfo<T> autelKeyInfo = this.mKeyInfo;
        if (autelKeyInfo != null) {
            return autelKeyInfo.canListen;
        }
        return false;
    }

    public boolean canPerformAction() {
        AutelKeyInfo<T> autelKeyInfo = this.mKeyInfo;
        if (autelKeyInfo != null) {
            return autelKeyInfo.canPerformAction;
        }
        return false;
    }

    public boolean canReport() {
        AutelKeyInfo<T> autelKeyInfo = this.mKeyInfo;
        if (autelKeyInfo != null) {
            return autelKeyInfo.canReport;
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(this.mKeyInfo.keyName);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        AutelKey autelKey = (AutelKey) obj;
        return this.mComponentIndex == autelKey.mComponentIndex && this.mKeyInfo.keyName.equals(autelKey.mKeyInfo.keyName);
    }

    @NonNull
    public String toString() {
        return super.toString();
    }

    public String getAutelKeyString() {
        return this.mKeyInfo != null ? p0.a("_").append(this.mComponentIndex).append("_").append(this.mSubComponentIndex).append("_").append(this.mKeyInfo.keyName).toString() : "UNKNOWN";
    }
}
