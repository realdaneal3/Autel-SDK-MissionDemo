package com.autel.drone.sdk.vmodelx.manager.keyvalue.key;

import com.autel.base.proguard.d;
import com.autel.drone.sdk.pbprotocol.constants.MessageTypeConstant;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.converter.AutelEmptyConvert;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.converter.AutelIntToBoolConverter;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.converter.AutelStringConvert;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.key.base.AutelActionKeyInfo;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.key.base.AutelKeyInfo;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.key.base.ComponentType;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.systemmanager.SystemDebugConvert;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.systemmanager.SystemManagerWorkStatusConvert;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.systemmanager.SystemStatusDataConvert;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.systemmanager.bean.SystemDebugBean;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.systemmanager.bean.SystemStatusDataAtomBean;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.systemmanager.bean.SystemWorkStatusBean;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(mv = {1, 5, 1}, k = 1, xi = 48, d1 = {"��L\n\u0002\u0018\u0002\n\u0002\u0010��\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018��2\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u001d\u0010\u0003\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004¢\u0006\b\n��\u001a\u0004\b\u0007\u0010\bR\u0017\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\n¢\u0006\b\n��\u001a\u0004\b\f\u0010\rR\u0017\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u000f0\n¢\u0006\b\n��\u001a\u0004\b\u0010\u0010\rR\u001d\u0010\u0011\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00130\u00120\n¢\u0006\b\n��\u001a\u0004\b\u0014\u0010\rR\u0017\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00160\n¢\u0006\b\n��\u001a\u0004\b\u0017\u0010\rR\u0011\u0010\u0018\u001a\u00020\u0019¢\u0006\b\n��\u001a\u0004\b\u001a\u0010\u001b¨\u0006\u001c"}, d2 = {"Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/key/SystemManagerKey;", "", "()V", "KeySystemManagerDebug", "Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/key/base/AutelActionKeyInfo;", "Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/systemmanager/bean/SystemDebugBean;", "Ljava/lang/Void;", "getKeySystemManagerDebug", "()Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/key/base/AutelActionKeyInfo;", "KeySystemManagerDroneCustomName", "Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/key/base/AutelKeyInfo;", "", "getKeySystemManagerDroneCustomName", "()Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/key/base/AutelKeyInfo;", "KeySystemManagerStatusReportControl", "", "getKeySystemManagerStatusReportControl", "KeySystemStatusData", "", "Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/systemmanager/bean/SystemStatusDataAtomBean;", "getKeySystemStatusData", "KeySystemWorkStatusData", "Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/systemmanager/bean/SystemWorkStatusBean;", "getKeySystemWorkStatusData", "component", "Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/key/base/ComponentType;", "getComponent", "()Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/key/base/ComponentType;", "expose_release"})
/* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/vmodelx/manager/keyvalue/key/SystemManagerKey.class */
public final class SystemManagerKey {

    @NotNull
    public static final SystemManagerKey INSTANCE = new SystemManagerKey();

    @NotNull
    private static final ComponentType component;

    @NotNull
    private static final AutelActionKeyInfo<SystemDebugBean, Void> KeySystemManagerDebug;

    @NotNull
    private static final AutelKeyInfo<List<SystemStatusDataAtomBean>> KeySystemStatusData;

    @NotNull
    private static final AutelKeyInfo<SystemWorkStatusBean> KeySystemWorkStatusData;

    @NotNull
    private static final AutelKeyInfo<String> KeySystemManagerDroneCustomName;

    @NotNull
    private static final AutelKeyInfo<Boolean> KeySystemManagerStatusReportControl;

    private SystemManagerKey() {
    }

    static {
        ComponentType componentType = ComponentType.SYSTEM_MANAGER;
        component = componentType;
        AutelActionKeyInfo<SystemDebugBean, Void> autelActionKeyInfoCanPerformAction = new AutelActionKeyInfo(componentType.getValue(), MessageTypeConstant.SYSTEM_MANAGER_DEBUG_MSG, new SystemDebugConvert(), new AutelEmptyConvert()).canPerformAction(true);
        Intrinsics.checkNotNullExpressionValue(autelActionKeyInfoCanPerformAction, "AutelActionKeyInfo(\n    … ).canPerformAction(true)");
        KeySystemManagerDebug = autelActionKeyInfoCanPerformAction;
        AutelKeyInfo<List<SystemStatusDataAtomBean>> autelKeyInfoCanListen = new AutelKeyInfo(componentType.getValue(), MessageTypeConstant.SYSTEM_STATUS_DATA_NTFY, new SystemStatusDataConvert()).canListen(true);
        Intrinsics.checkNotNullExpressionValue(autelKeyInfoCanListen, "AutelKeyInfo(\n          …        ).canListen(true)");
        KeySystemStatusData = autelKeyInfoCanListen;
        AutelKeyInfo<SystemWorkStatusBean> autelKeyInfoCanListen2 = new AutelKeyInfo(componentType.getValue(), MessageTypeConstant.SYSTEM_MANAGER_WORK_STATUS_NTFY, new SystemManagerWorkStatusConvert()).canListen(true);
        Intrinsics.checkNotNullExpressionValue(autelKeyInfoCanListen2, "AutelKeyInfo(\n          …        ).canListen(true)");
        KeySystemWorkStatusData = autelKeyInfoCanListen2;
        KeySystemManagerDroneCustomName = d.a(new AutelKeyInfo(componentType.getValue(), MessageTypeConstant.SYSTEM_MANAGER_DRONE_CUSTOM_NAME, new AutelStringConvert()), true, true, "AutelKeyInfo(\n          …canGet(true).canSet(true)");
        KeySystemManagerStatusReportControl = d.a(new AutelKeyInfo(componentType.getValue(), MessageTypeConstant.SYSTEM_MANAGER_STATUS_REPORT_CONTROL_SW, new AutelIntToBoolConverter()), true, true, "AutelKeyInfo(\n          …canGet(true).canSet(true)");
    }

    @NotNull
    public final ComponentType getComponent() {
        return component;
    }

    @NotNull
    public final AutelActionKeyInfo<SystemDebugBean, Void> getKeySystemManagerDebug() {
        return KeySystemManagerDebug;
    }

    @NotNull
    public final AutelKeyInfo<List<SystemStatusDataAtomBean>> getKeySystemStatusData() {
        return KeySystemStatusData;
    }

    @NotNull
    public final AutelKeyInfo<SystemWorkStatusBean> getKeySystemWorkStatusData() {
        return KeySystemWorkStatusData;
    }

    @NotNull
    public final AutelKeyInfo<String> getKeySystemManagerDroneCustomName() {
        return KeySystemManagerDroneCustomName;
    }

    @NotNull
    public final AutelKeyInfo<Boolean> getKeySystemManagerStatusReportControl() {
        return KeySystemManagerStatusReportControl;
    }
}
