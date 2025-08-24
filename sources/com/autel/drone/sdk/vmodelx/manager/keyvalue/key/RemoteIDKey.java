package com.autel.drone.sdk.vmodelx.manager.keyvalue.key;

import com.autel.drone.sdk.pbprotocol.constants.MessageTypeConstant;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.converter.AutelEmptyConvert;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.converter.AutelIntToBoolConverter;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.converter.AutelStringConvert;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.key.base.AutelActionKeyInfo;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.key.base.ComponentType;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.remoteid.DroneIdConvert;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.remoteid.OperatorIdConvert;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.remoteid.RidSetSelfIdConvert;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.remoteid.bean.DroneIdBean;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.remoteid.bean.OperatorIdBean;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.remoteid.bean.RIDSetSelfIDBean;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(mv = {1, 5, 1}, k = 1, xi = 48, d1 = {"��D\n\u0002\u0018\u0002\n\u0002\u0010��\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0003\bÆ\u0002\u0018��2\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u001d\u0010\u0003\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004¢\u0006\b\n��\u001a\u0004\b\u0007\u0010\bR\u001d\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\b\n��\u001a\u0004\b\u000b\u0010\bR\u001d\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\b\n��\u001a\u0004\b\u000e\u0010\bR\u001d\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\b\n��\u001a\u0004\b\u0011\u0010\bR\u001d\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\b\n��\u001a\u0004\b\u0014\u0010\bR\u001d\u0010\u0015\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\b\n��\u001a\u0004\b\u0016\u0010\bR\u0011\u0010\u0017\u001a\u00020\u0018¢\u0006\b\n��\u001a\u0004\b\u0019\u0010\u001a¨\u0006\u001b"}, d2 = {"Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/key/RemoteIDKey;", "", "()V", "KeyRidQueryImportStatus", "Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/key/base/AutelActionKeyInfo;", "Ljava/lang/Void;", "", "getKeyRidQueryImportStatus", "()Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/key/base/AutelActionKeyInfo;", "KeyRidSetDelete", "", "getKeyRidSetDelete", "KeyRidSetDroneId", "Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/remoteid/bean/DroneIdBean;", "getKeyRidSetDroneId", "KeyRidSetOperatorId", "Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/remoteid/bean/OperatorIdBean;", "getKeyRidSetOperatorId", "KeyRidSetSelfId", "Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/remoteid/bean/RIDSetSelfIDBean;", "getKeyRidSetSelfId", "KeyRidSetSwitch", "getKeyRidSetSwitch", "component", "", "getComponent", "()I", "expose_release"})
/* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/vmodelx/manager/keyvalue/key/RemoteIDKey.class */
public final class RemoteIDKey {

    @NotNull
    public static final RemoteIDKey INSTANCE = new RemoteIDKey();
    private static final int component;

    @NotNull
    private static final AutelActionKeyInfo<Void, Boolean> KeyRidQueryImportStatus;

    @NotNull
    private static final AutelActionKeyInfo<String, Void> KeyRidSetDelete;

    @NotNull
    private static final AutelActionKeyInfo<DroneIdBean, Void> KeyRidSetDroneId;

    @NotNull
    private static final AutelActionKeyInfo<OperatorIdBean, Void> KeyRidSetOperatorId;

    @NotNull
    private static final AutelActionKeyInfo<RIDSetSelfIDBean, Void> KeyRidSetSelfId;

    @NotNull
    private static final AutelActionKeyInfo<Boolean, Void> KeyRidSetSwitch;

    private RemoteIDKey() {
    }

    static {
        int value = ComponentType.REMOTEID.getValue();
        component = value;
        AutelActionKeyInfo<Void, Boolean> autelActionKeyInfoCanPerformAction = new AutelActionKeyInfo(value, MessageTypeConstant.RID_QUERY_IMPORT_STATUS_MSG, new AutelEmptyConvert(), new AutelIntToBoolConverter()).canPerformAction(true);
        Intrinsics.checkNotNullExpressionValue(autelActionKeyInfoCanPerformAction, "AutelActionKeyInfo(\n    … ).canPerformAction(true)");
        KeyRidQueryImportStatus = autelActionKeyInfoCanPerformAction;
        AutelActionKeyInfo<String, Void> autelActionKeyInfoCanPerformAction2 = new AutelActionKeyInfo(value, MessageTypeConstant.RID_SET_DELETE_MSG, new AutelStringConvert(), new AutelEmptyConvert()).canPerformAction(true);
        Intrinsics.checkNotNullExpressionValue(autelActionKeyInfoCanPerformAction2, "AutelActionKeyInfo(\n    … ).canPerformAction(true)");
        KeyRidSetDelete = autelActionKeyInfoCanPerformAction2;
        AutelActionKeyInfo<DroneIdBean, Void> autelActionKeyInfoCanPerformAction3 = new AutelActionKeyInfo(value, MessageTypeConstant.RID_SET_DRONEID_MSG, new DroneIdConvert(), new AutelEmptyConvert()).canPerformAction(true);
        Intrinsics.checkNotNullExpressionValue(autelActionKeyInfoCanPerformAction3, "AutelActionKeyInfo(\n    … ).canPerformAction(true)");
        KeyRidSetDroneId = autelActionKeyInfoCanPerformAction3;
        AutelActionKeyInfo<OperatorIdBean, Void> autelActionKeyInfoCanPerformAction4 = new AutelActionKeyInfo(value, MessageTypeConstant.RID_SET_OPERATORID_MSG, new OperatorIdConvert(), new AutelEmptyConvert()).canPerformAction(true);
        Intrinsics.checkNotNullExpressionValue(autelActionKeyInfoCanPerformAction4, "AutelActionKeyInfo(\n    … ).canPerformAction(true)");
        KeyRidSetOperatorId = autelActionKeyInfoCanPerformAction4;
        AutelActionKeyInfo<RIDSetSelfIDBean, Void> autelActionKeyInfoCanPerformAction5 = new AutelActionKeyInfo(value, MessageTypeConstant.RID_SET_SELFID_MSG, new RidSetSelfIdConvert(), new AutelEmptyConvert()).canPerformAction(true);
        Intrinsics.checkNotNullExpressionValue(autelActionKeyInfoCanPerformAction5, "AutelActionKeyInfo(\n    … ).canPerformAction(true)");
        KeyRidSetSelfId = autelActionKeyInfoCanPerformAction5;
        AutelActionKeyInfo<Boolean, Void> autelActionKeyInfoCanPerformAction6 = new AutelActionKeyInfo(value, MessageTypeConstant.RID_SET_SWITCH_MSG, new AutelIntToBoolConverter(), new AutelEmptyConvert()).canPerformAction(true);
        Intrinsics.checkNotNullExpressionValue(autelActionKeyInfoCanPerformAction6, "AutelActionKeyInfo(\n    … ).canPerformAction(true)");
        KeyRidSetSwitch = autelActionKeyInfoCanPerformAction6;
    }

    public final int getComponent() {
        return component;
    }

    @NotNull
    public final AutelActionKeyInfo<Void, Boolean> getKeyRidQueryImportStatus() {
        return KeyRidQueryImportStatus;
    }

    @NotNull
    public final AutelActionKeyInfo<String, Void> getKeyRidSetDelete() {
        return KeyRidSetDelete;
    }

    @NotNull
    public final AutelActionKeyInfo<DroneIdBean, Void> getKeyRidSetDroneId() {
        return KeyRidSetDroneId;
    }

    @NotNull
    public final AutelActionKeyInfo<OperatorIdBean, Void> getKeyRidSetOperatorId() {
        return KeyRidSetOperatorId;
    }

    @NotNull
    public final AutelActionKeyInfo<RIDSetSelfIDBean, Void> getKeyRidSetSelfId() {
        return KeyRidSetSelfId;
    }

    @NotNull
    public final AutelActionKeyInfo<Boolean, Void> getKeyRidSetSwitch() {
        return KeyRidSetSwitch;
    }
}
