package com.autel.drone.sdk.vmodelx.dronestate;

import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.common.bean.DroneVersionItemBean;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.flight.bean.DroneSystemStateHFNtfyBean;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.flight.bean.DroneSystemStateLFNtfyBean;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.flight.bean.DroneWarningStateNtfyBean;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.flight.bean.FlightControlStatusInfo;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.flight.bean.SystemInfoData;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv = {1, 5, 1}, k = 1, xi = 48, d1 = {"��X\n\u0002\u0018\u0002\n\u0002\u0010��\n��\n\u0002\u0010\b\n��\n\u0002\u0018\u0002\n��\n\u0002\u0010 \n\u0002\u0018\u0002\n��\n\u0002\u0010%\n\u0002\u0018\u0002\n��\n\u0002\u0018\u0002\n��\n\u0002\u0018\u0002\n��\n\u0002\u0018\u0002\n��\n\u0002\u0018\u0002\n��\n\u0002\u0018\u0002\n\u0002\b)\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n��\b\u0086\b\u0018��2\u00020\u0001B\u0085\u0001\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007\u0012\u0014\b\u0002\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u000b0\n\u0012\u0014\b\u0002\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\r0\n\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u000f\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0011\u0012\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0013\u0012\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u0015¢\u0006\u0002\u0010\u0016J\t\u00104\u001a\u00020\u0003HÆ\u0003J\u000b\u00105\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000f\u00106\u001a\b\u0012\u0004\u0012\u00020\b0\u0007HÆ\u0003J\u0015\u00107\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u000b0\nHÆ\u0003J\u0015\u00108\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\r0\nHÆ\u0003J\u000b\u00109\u001a\u0004\u0018\u00010\u000fHÆ\u0003J\u000b\u0010:\u001a\u0004\u0018\u00010\u0011HÆ\u0003J\u000b\u0010;\u001a\u0004\u0018\u00010\u0013HÆ\u0003J\u000b\u0010<\u001a\u0004\u0018\u00010\u0015HÆ\u0003J\u008b\u0001\u0010=\u001a\u00020��2\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\u0014\b\u0002\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u000b0\n2\u0014\b\u0002\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\r0\n2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u000f2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u00112\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u00132\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u0015HÆ\u0001J\u0013\u0010>\u001a\u00020?2\b\u0010@\u001a\u0004\u0018\u00010\u0001H\u0096\u0002J\b\u0010A\u001a\u00020\u0003H\u0016J\t\u0010B\u001a\u00020CHÖ\u0001R\u001d\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u000b0\n¢\u0006\b\n��\u001a\u0004\b\u0017\u0010\u0018R \u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007X\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001cR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n��\u001a\u0004\b\u001d\u0010\u001eR\u001c\u0010\u000e\u001a\u0004\u0018\u00010\u000fX\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\b\u001f\u0010 \"\u0004\b!\u0010\"R\u001c\u0010\u0010\u001a\u0004\u0018\u00010\u0011X\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\b#\u0010$\"\u0004\b%\u0010&R\u001c\u0010\u0014\u001a\u0004\u0018\u00010\u0015X\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\b'\u0010(\"\u0004\b)\u0010*R\u001c\u0010\u0012\u001a\u0004\u0018\u00010\u0013X\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\b+\u0010,\"\u0004\b-\u0010.R\u001d\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\r0\n¢\u0006\b\n��\u001a\u0004\b/\u0010\u0018R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\b0\u00101\"\u0004\b2\u00103¨\u0006D"}, d2 = {"Lcom/autel/drone/sdk/vmodelx/dronestate/DroneStateMachineBean;", "", "deviceId", "", "systemInitData", "Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/flight/bean/SystemInfoData;", "componentList", "", "Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/common/bean/DroneVersionItemBean;", "cameraStateMachineList", "", "Lcom/autel/drone/sdk/vmodelx/dronestate/CameraStateMachineBean;", "gimbalStateMachineList", "Lcom/autel/drone/sdk/vmodelx/dronestate/GimbalStateMachineBean;", "droneSystemStateHFNtfyBean", "Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/flight/bean/DroneSystemStateHFNtfyBean;", "droneSystemStateLFNtfyBean", "Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/flight/bean/DroneSystemStateLFNtfyBean;", "flightControlStatusInfo", "Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/flight/bean/FlightControlStatusInfo;", "droneWarningStateNtfyBean", "Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/flight/bean/DroneWarningStateNtfyBean;", "(ILcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/flight/bean/SystemInfoData;Ljava/util/List;Ljava/util/Map;Ljava/util/Map;Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/flight/bean/DroneSystemStateHFNtfyBean;Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/flight/bean/DroneSystemStateLFNtfyBean;Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/flight/bean/FlightControlStatusInfo;Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/flight/bean/DroneWarningStateNtfyBean;)V", "getCameraStateMachineList", "()Ljava/util/Map;", "getComponentList", "()Ljava/util/List;", "setComponentList", "(Ljava/util/List;)V", "getDeviceId", "()I", "getDroneSystemStateHFNtfyBean", "()Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/flight/bean/DroneSystemStateHFNtfyBean;", "setDroneSystemStateHFNtfyBean", "(Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/flight/bean/DroneSystemStateHFNtfyBean;)V", "getDroneSystemStateLFNtfyBean", "()Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/flight/bean/DroneSystemStateLFNtfyBean;", "setDroneSystemStateLFNtfyBean", "(Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/flight/bean/DroneSystemStateLFNtfyBean;)V", "getDroneWarningStateNtfyBean", "()Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/flight/bean/DroneWarningStateNtfyBean;", "setDroneWarningStateNtfyBean", "(Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/flight/bean/DroneWarningStateNtfyBean;)V", "getFlightControlStatusInfo", "()Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/flight/bean/FlightControlStatusInfo;", "setFlightControlStatusInfo", "(Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/flight/bean/FlightControlStatusInfo;)V", "getGimbalStateMachineList", "getSystemInitData", "()Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/flight/bean/SystemInfoData;", "setSystemInitData", "(Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/flight/bean/SystemInfoData;)V", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "equals", "", "other", "hashCode", "toString", "", "expose_release"})
/* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/vmodelx/dronestate/DroneStateMachineBean.class */
public final class DroneStateMachineBean {
    private final int deviceId;

    @Nullable
    private SystemInfoData systemInitData;

    @NotNull
    private List<DroneVersionItemBean> componentList;

    @NotNull
    private final Map<Integer, CameraStateMachineBean> cameraStateMachineList;

    @NotNull
    private final Map<Integer, GimbalStateMachineBean> gimbalStateMachineList;

    @Nullable
    private DroneSystemStateHFNtfyBean droneSystemStateHFNtfyBean;

    @Nullable
    private DroneSystemStateLFNtfyBean droneSystemStateLFNtfyBean;

    @Nullable
    private FlightControlStatusInfo flightControlStatusInfo;

    @Nullable
    private DroneWarningStateNtfyBean droneWarningStateNtfyBean;

    public DroneStateMachineBean(int i, @Nullable SystemInfoData systemInfoData, @NotNull List<DroneVersionItemBean> list, @NotNull Map<Integer, CameraStateMachineBean> map, @NotNull Map<Integer, GimbalStateMachineBean> map2, @Nullable DroneSystemStateHFNtfyBean droneSystemStateHFNtfyBean, @Nullable DroneSystemStateLFNtfyBean droneSystemStateLFNtfyBean, @Nullable FlightControlStatusInfo flightControlStatusInfo, @Nullable DroneWarningStateNtfyBean droneWarningStateNtfyBean) {
        Intrinsics.checkNotNullParameter(list, "componentList");
        Intrinsics.checkNotNullParameter(map, "cameraStateMachineList");
        Intrinsics.checkNotNullParameter(map2, "gimbalStateMachineList");
        this.deviceId = i;
        this.systemInitData = systemInfoData;
        this.componentList = list;
        this.cameraStateMachineList = map;
        this.gimbalStateMachineList = map2;
        this.droneSystemStateHFNtfyBean = droneSystemStateHFNtfyBean;
        this.droneSystemStateLFNtfyBean = droneSystemStateLFNtfyBean;
        this.flightControlStatusInfo = flightControlStatusInfo;
        this.droneWarningStateNtfyBean = droneWarningStateNtfyBean;
    }

    public /* synthetic */ DroneStateMachineBean(int i, SystemInfoData systemInfoData, List list, Map map, Map map2, DroneSystemStateHFNtfyBean droneSystemStateHFNtfyBean, DroneSystemStateLFNtfyBean droneSystemStateLFNtfyBean, FlightControlStatusInfo flightControlStatusInfo, DroneWarningStateNtfyBean droneWarningStateNtfyBean, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        systemInfoData = (i2 & 2) != 0 ? null : systemInfoData;
        if ((i2 & 4) != 0) {
            list = arrayList;
            ArrayList arrayList = new ArrayList();
        }
        if ((i2 & 8) != 0) {
            map = linkedHashMap;
            LinkedHashMap linkedHashMap = new LinkedHashMap();
        }
        if ((i2 & 16) != 0) {
            map2 = linkedHashMap;
            LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        }
        this(i, systemInfoData, list, map, map2, (i2 & 32) != 0 ? null : droneSystemStateHFNtfyBean, (i2 & 64) != 0 ? null : droneSystemStateLFNtfyBean, (i2 & 128) != 0 ? null : flightControlStatusInfo, (i2 & 256) != 0 ? null : droneWarningStateNtfyBean);
    }

    public static /* synthetic */ DroneStateMachineBean copy$default(DroneStateMachineBean droneStateMachineBean, int i, SystemInfoData systemInfoData, List list, Map map, Map map2, DroneSystemStateHFNtfyBean droneSystemStateHFNtfyBean, DroneSystemStateLFNtfyBean droneSystemStateLFNtfyBean, FlightControlStatusInfo flightControlStatusInfo, DroneWarningStateNtfyBean droneWarningStateNtfyBean, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = droneStateMachineBean.deviceId;
        }
        if ((i2 & 2) != 0) {
            systemInfoData = droneStateMachineBean.systemInitData;
        }
        if ((i2 & 4) != 0) {
            list = droneStateMachineBean.componentList;
        }
        if ((i2 & 8) != 0) {
            map = droneStateMachineBean.cameraStateMachineList;
        }
        if ((i2 & 16) != 0) {
            map2 = droneStateMachineBean.gimbalStateMachineList;
        }
        if ((i2 & 32) != 0) {
            droneSystemStateHFNtfyBean = droneStateMachineBean.droneSystemStateHFNtfyBean;
        }
        if ((i2 & 64) != 0) {
            droneSystemStateLFNtfyBean = droneStateMachineBean.droneSystemStateLFNtfyBean;
        }
        if ((i2 & 128) != 0) {
            flightControlStatusInfo = droneStateMachineBean.flightControlStatusInfo;
        }
        if ((i2 & 256) != 0) {
            droneWarningStateNtfyBean = droneStateMachineBean.droneWarningStateNtfyBean;
        }
        return droneStateMachineBean.copy(i, systemInfoData, list, map, map2, droneSystemStateHFNtfyBean, droneSystemStateLFNtfyBean, flightControlStatusInfo, droneWarningStateNtfyBean);
    }

    public final int getDeviceId() {
        return this.deviceId;
    }

    @Nullable
    public final SystemInfoData getSystemInitData() {
        return this.systemInitData;
    }

    public final void setSystemInitData(@Nullable SystemInfoData systemInfoData) {
        this.systemInitData = systemInfoData;
    }

    @NotNull
    public final List<DroneVersionItemBean> getComponentList() {
        return this.componentList;
    }

    public final void setComponentList(@NotNull List<DroneVersionItemBean> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.componentList = list;
    }

    @NotNull
    public final Map<Integer, CameraStateMachineBean> getCameraStateMachineList() {
        return this.cameraStateMachineList;
    }

    @NotNull
    public final Map<Integer, GimbalStateMachineBean> getGimbalStateMachineList() {
        return this.gimbalStateMachineList;
    }

    @Nullable
    public final DroneSystemStateHFNtfyBean getDroneSystemStateHFNtfyBean() {
        return this.droneSystemStateHFNtfyBean;
    }

    public final void setDroneSystemStateHFNtfyBean(@Nullable DroneSystemStateHFNtfyBean droneSystemStateHFNtfyBean) {
        this.droneSystemStateHFNtfyBean = droneSystemStateHFNtfyBean;
    }

    @Nullable
    public final DroneSystemStateLFNtfyBean getDroneSystemStateLFNtfyBean() {
        return this.droneSystemStateLFNtfyBean;
    }

    public final void setDroneSystemStateLFNtfyBean(@Nullable DroneSystemStateLFNtfyBean droneSystemStateLFNtfyBean) {
        this.droneSystemStateLFNtfyBean = droneSystemStateLFNtfyBean;
    }

    @Nullable
    public final FlightControlStatusInfo getFlightControlStatusInfo() {
        return this.flightControlStatusInfo;
    }

    public final void setFlightControlStatusInfo(@Nullable FlightControlStatusInfo flightControlStatusInfo) {
        this.flightControlStatusInfo = flightControlStatusInfo;
    }

    @Nullable
    public final DroneWarningStateNtfyBean getDroneWarningStateNtfyBean() {
        return this.droneWarningStateNtfyBean;
    }

    public final void setDroneWarningStateNtfyBean(@Nullable DroneWarningStateNtfyBean droneWarningStateNtfyBean) {
        this.droneWarningStateNtfyBean = droneWarningStateNtfyBean;
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof DroneStateMachineBean) && this.deviceId == ((DroneStateMachineBean) obj).deviceId;
    }

    public int hashCode() {
        return this.deviceId;
    }

    public final int component1() {
        return this.deviceId;
    }

    @Nullable
    public final SystemInfoData component2() {
        return this.systemInitData;
    }

    @NotNull
    public final List<DroneVersionItemBean> component3() {
        return this.componentList;
    }

    @NotNull
    public final Map<Integer, CameraStateMachineBean> component4() {
        return this.cameraStateMachineList;
    }

    @NotNull
    public final Map<Integer, GimbalStateMachineBean> component5() {
        return this.gimbalStateMachineList;
    }

    @Nullable
    public final DroneSystemStateHFNtfyBean component6() {
        return this.droneSystemStateHFNtfyBean;
    }

    @Nullable
    public final DroneSystemStateLFNtfyBean component7() {
        return this.droneSystemStateLFNtfyBean;
    }

    @Nullable
    public final FlightControlStatusInfo component8() {
        return this.flightControlStatusInfo;
    }

    @Nullable
    public final DroneWarningStateNtfyBean component9() {
        return this.droneWarningStateNtfyBean;
    }

    @NotNull
    public final DroneStateMachineBean copy(int i, @Nullable SystemInfoData systemInfoData, @NotNull List<DroneVersionItemBean> list, @NotNull Map<Integer, CameraStateMachineBean> map, @NotNull Map<Integer, GimbalStateMachineBean> map2, @Nullable DroneSystemStateHFNtfyBean droneSystemStateHFNtfyBean, @Nullable DroneSystemStateLFNtfyBean droneSystemStateLFNtfyBean, @Nullable FlightControlStatusInfo flightControlStatusInfo, @Nullable DroneWarningStateNtfyBean droneWarningStateNtfyBean) {
        Intrinsics.checkNotNullParameter(list, "componentList");
        Intrinsics.checkNotNullParameter(map, "cameraStateMachineList");
        Intrinsics.checkNotNullParameter(map2, "gimbalStateMachineList");
        return new DroneStateMachineBean(i, systemInfoData, list, map, map2, droneSystemStateHFNtfyBean, droneSystemStateLFNtfyBean, flightControlStatusInfo, droneWarningStateNtfyBean);
    }

    @NotNull
    public String toString() {
        return "DroneStateMachineBean(deviceId=" + this.deviceId + ", systemInitData=" + this.systemInitData + ", componentList=" + this.componentList + ", cameraStateMachineList=" + this.cameraStateMachineList + ", gimbalStateMachineList=" + this.gimbalStateMachineList + ", droneSystemStateHFNtfyBean=" + this.droneSystemStateHFNtfyBean + ", droneSystemStateLFNtfyBean=" + this.droneSystemStateLFNtfyBean + ", flightControlStatusInfo=" + this.flightControlStatusInfo + ", droneWarningStateNtfyBean=" + this.droneWarningStateNtfyBean + ")";
    }
}
