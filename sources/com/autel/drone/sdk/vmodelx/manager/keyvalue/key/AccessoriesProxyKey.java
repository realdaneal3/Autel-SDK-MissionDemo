package com.autel.drone.sdk.vmodelx.manager.keyvalue.key;

import com.autel.drone.sdk.pbprotocol.constants.MessageTypeConstant;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.converter.AutelEmptyConvert;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.key.base.AutelActionKeyInfo;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.key.base.AutelKeyInfo;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.key.base.ComponentType;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.accessories.JettisionGearControlConvert;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.accessories.JettisionGearStatusConvert;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.accessories.bean.JettisionGearControlBean;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.accessories.bean.JettisionGearStatusBean;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(mv = {1, 5, 1}, k = 1, xi = 48, d1 = {"��.\n\u0002\u0018\u0002\n\u0002\u0010��\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n��\bÆ\u0002\u0018��2\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u001d\u0010\u0003\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004¢\u0006\b\n��\u001a\u0004\b\u0007\u0010\bR\u0017\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\n¢\u0006\b\n��\u001a\u0004\b\f\u0010\rR\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u0004¢\u0006\u0002\n��¨\u0006\u0010"}, d2 = {"Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/key/AccessoriesProxyKey;", "", "()V", "KeyJettisionGearControl", "Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/key/base/AutelActionKeyInfo;", "Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/accessories/bean/JettisionGearControlBean;", "Ljava/lang/Void;", "getKeyJettisionGearControl", "()Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/key/base/AutelActionKeyInfo;", "KeyJettisionGearStatus", "Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/key/base/AutelKeyInfo;", "Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/accessories/bean/JettisionGearStatusBean;", "getKeyJettisionGearStatus", "()Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/key/base/AutelKeyInfo;", "component", "Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/key/base/ComponentType;", "expose_release"})
/* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/vmodelx/manager/keyvalue/key/AccessoriesProxyKey.class */
public final class AccessoriesProxyKey {

    @NotNull
    public static final AccessoriesProxyKey INSTANCE = new AccessoriesProxyKey();

    @NotNull
    private static final ComponentType component = ComponentType.AccessoriesProxy;

    @NotNull
    private static final AutelActionKeyInfo<JettisionGearControlBean, Void> KeyJettisionGearControl;

    @NotNull
    private static final AutelKeyInfo<JettisionGearStatusBean> KeyJettisionGearStatus;

    private AccessoriesProxyKey() {
    }

    static {
        FlightMissionKey flightMissionKey = FlightMissionKey.INSTANCE;
        AutelActionKeyInfo<JettisionGearControlBean, Void> autelActionKeyInfoCanPerformAction = new AutelActionKeyInfo(flightMissionKey.getComponent().getValue(), MessageTypeConstant.JETTISION_GEAR_CONTROL, new JettisionGearControlConvert(), new AutelEmptyConvert()).canPerformAction(true);
        Intrinsics.checkNotNullExpressionValue(autelActionKeyInfoCanPerformAction, "AutelActionKeyInfo(\n    … ).canPerformAction(true)");
        KeyJettisionGearControl = autelActionKeyInfoCanPerformAction;
        AutelKeyInfo<JettisionGearStatusBean> autelKeyInfoCanListen = new AutelKeyInfo(flightMissionKey.getComponent().getValue(), MessageTypeConstant.JETTISION_GEAR_STATUS_NTFY, new JettisionGearStatusConvert()).canListen(true);
        Intrinsics.checkNotNullExpressionValue(autelKeyInfoCanListen, "AutelKeyInfo(\n        Fl…t()\n    ).canListen(true)");
        KeyJettisionGearStatus = autelKeyInfoCanListen;
    }

    @NotNull
    public final AutelActionKeyInfo<JettisionGearControlBean, Void> getKeyJettisionGearControl() {
        return KeyJettisionGearControl;
    }

    @NotNull
    public final AutelKeyInfo<JettisionGearStatusBean> getKeyJettisionGearStatus() {
        return KeyJettisionGearStatus;
    }
}
