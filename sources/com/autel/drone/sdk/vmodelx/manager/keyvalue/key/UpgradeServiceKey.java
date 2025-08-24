package com.autel.drone.sdk.vmodelx.manager.keyvalue.key;

import com.autel.drone.sdk.pbprotocol.constants.MessageTypeConstant;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.converter.AutelEmptyConvert;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.converter.AutelIntConvert;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.key.base.AutelActionKeyInfo;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.key.base.AutelKeyInfo;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.key.base.ComponentType;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.common.SystemProfileInfoConvert;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.common.bean.DroneVersionItemBean;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.upgrade.UpgradeCheckConvert;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.upgrade.UpgradeExecuteConvert;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.upgrade.UpgradeQueryConvert;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.upgrade.UpgradeResultConvert;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.upgrade.UpgradeStateConvert;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.upgrade.bean.UpgradeCheckBean;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.upgrade.bean.UpgradeExecuteReqBean;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.upgrade.bean.UpgradeQueryBean;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.upgrade.bean.UpgradeResultBean;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.upgrade.enums.UpgradeStateEnum;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(mv = {1, 5, 1}, k = 1, xi = 48, d1 = {"��X\n\u0002\u0018\u0002\n\u0002\u0010��\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018��2\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u001d\u0010\u0003\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004¢\u0006\b\n��\u001a\u0004\b\u0007\u0010\bR\u001d\u0010\t\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\f0\u000b0\n¢\u0006\b\n��\u001a\u0004\b\r\u0010\u000eR\u001d\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00060\u0004¢\u0006\b\n��\u001a\u0004\b\u0010\u0010\bR\u001d\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\u00060\u0004¢\u0006\b\n��\u001a\u0004\b\u0013\u0010\bR\u001d\u0010\u0014\u001a\u000e\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020\u00160\u0004¢\u0006\b\n��\u001a\u0004\b\u0017\u0010\bR\u0017\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00160\n¢\u0006\b\n��\u001a\u0004\b\u0019\u0010\u000eR\u001d\u0010\u001a\u001a\u000e\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\u00060\u0004¢\u0006\b\n��\u001a\u0004\b\u001b\u0010\bR\u0017\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u001d0\n¢\u0006\b\n��\u001a\u0004\b\u001e\u0010\u000eR\u001d\u0010\u001f\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020 0\u0004¢\u0006\b\n��\u001a\u0004\b!\u0010\bR\u001d\u0010\"\u001a\u000e\u0012\u0004\u0012\u00020\u0016\u0012\u0004\u0012\u00020\u00060\u0004¢\u0006\b\n��\u001a\u0004\b#\u0010\bR\u0011\u0010$\u001a\u00020%¢\u0006\b\n��\u001a\u0004\b&\u0010'¨\u0006("}, d2 = {"Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/key/UpgradeServiceKey;", "", "()V", "KeyUpgradeCheck", "Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/key/base/AutelActionKeyInfo;", "Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/upgrade/bean/UpgradeCheckBean;", "Ljava/lang/Void;", "getKeyUpgradeCheck", "()Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/key/base/AutelActionKeyInfo;", "KeyUpgradeComponentCheck", "Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/key/base/AutelKeyInfo;", "", "Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/common/bean/DroneVersionItemBean;", "getKeyUpgradeComponentCheck", "()Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/key/base/AutelKeyInfo;", "KeyUpgradeComponentRecover", "getKeyUpgradeComponentRecover", "KeyUpgradeEnter", "Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/upgrade/bean/UpgradeQueryBean;", "getKeyUpgradeEnter", "KeyUpgradeExecute", "Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/upgrade/bean/UpgradeExecuteReqBean;", "", "getKeyUpgradeExecute", "KeyUpgradeProgress", "getKeyUpgradeProgress", "KeyUpgradeQuery", "getKeyUpgradeQuery", "KeyUpgradeResult", "Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/upgrade/bean/UpgradeResultBean;", "getKeyUpgradeResult", "KeyUpgradeStateQuery", "Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/upgrade/enums/UpgradeStateEnum;", "getKeyUpgradeStateQuery", "KeyUpgradeTransfer", "getKeyUpgradeTransfer", "component", "Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/key/base/ComponentType;", "getComponent", "()Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/key/base/ComponentType;", "expose_release"})
/* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/vmodelx/manager/keyvalue/key/UpgradeServiceKey.class */
public final class UpgradeServiceKey {

    @NotNull
    public static final UpgradeServiceKey INSTANCE = new UpgradeServiceKey();

    @NotNull
    private static final ComponentType component;

    @NotNull
    private static final AutelActionKeyInfo<UpgradeQueryBean, Void> KeyUpgradeQuery;

    @NotNull
    private static final AutelActionKeyInfo<UpgradeQueryBean, Void> KeyUpgradeEnter;

    @NotNull
    private static final AutelActionKeyInfo<Integer, Void> KeyUpgradeTransfer;

    @NotNull
    private static final AutelActionKeyInfo<UpgradeCheckBean, Void> KeyUpgradeCheck;

    @NotNull
    private static final AutelActionKeyInfo<UpgradeExecuteReqBean, Integer> KeyUpgradeExecute;

    @NotNull
    private static final AutelKeyInfo<Integer> KeyUpgradeProgress;

    @NotNull
    private static final AutelKeyInfo<UpgradeResultBean> KeyUpgradeResult;

    @NotNull
    private static final AutelKeyInfo<List<DroneVersionItemBean>> KeyUpgradeComponentCheck;

    @NotNull
    private static final AutelActionKeyInfo<Void, Void> KeyUpgradeComponentRecover;

    @NotNull
    private static final AutelActionKeyInfo<Void, UpgradeStateEnum> KeyUpgradeStateQuery;

    private UpgradeServiceKey() {
    }

    static {
        ComponentType componentType = ComponentType.UPGRADE_SERVICE;
        component = componentType;
        AutelActionKeyInfo<UpgradeQueryBean, Void> autelActionKeyInfoCanPerformAction = new AutelActionKeyInfo(componentType.getValue(), MessageTypeConstant.UpgradeQuery, new UpgradeQueryConvert(), new AutelEmptyConvert()).canPerformAction(true);
        Intrinsics.checkNotNullExpressionValue(autelActionKeyInfoCanPerformAction, "AutelActionKeyInfo(\n    … ).canPerformAction(true)");
        KeyUpgradeQuery = autelActionKeyInfoCanPerformAction;
        AutelActionKeyInfo<UpgradeQueryBean, Void> autelActionKeyInfoCanPerformAction2 = new AutelActionKeyInfo(componentType.getValue(), MessageTypeConstant.UpgradeEnter, new UpgradeQueryConvert(), new AutelEmptyConvert()).canPerformAction(true);
        Intrinsics.checkNotNullExpressionValue(autelActionKeyInfoCanPerformAction2, "AutelActionKeyInfo(\n    … ).canPerformAction(true)");
        KeyUpgradeEnter = autelActionKeyInfoCanPerformAction2;
        AutelActionKeyInfo<Integer, Void> autelActionKeyInfoCanPerformAction3 = new AutelActionKeyInfo(componentType.getValue(), MessageTypeConstant.UpgradeTransfer, new AutelIntConvert(), new AutelEmptyConvert()).canPerformAction(true);
        Intrinsics.checkNotNullExpressionValue(autelActionKeyInfoCanPerformAction3, "AutelActionKeyInfo(\n    … ).canPerformAction(true)");
        KeyUpgradeTransfer = autelActionKeyInfoCanPerformAction3;
        AutelActionKeyInfo<UpgradeCheckBean, Void> autelActionKeyInfoCanPerformAction4 = new AutelActionKeyInfo(componentType.getValue(), MessageTypeConstant.UpgradeCheck, new UpgradeCheckConvert(), new AutelEmptyConvert()).canPerformAction(true);
        Intrinsics.checkNotNullExpressionValue(autelActionKeyInfoCanPerformAction4, "AutelActionKeyInfo(\n    … ).canPerformAction(true)");
        KeyUpgradeCheck = autelActionKeyInfoCanPerformAction4;
        AutelActionKeyInfo<UpgradeExecuteReqBean, Integer> autelActionKeyInfoCanPerformAction5 = new AutelActionKeyInfo(componentType.getValue(), MessageTypeConstant.UpgradeExecute, new UpgradeExecuteConvert(), new AutelIntConvert()).canPerformAction(true);
        Intrinsics.checkNotNullExpressionValue(autelActionKeyInfoCanPerformAction5, "AutelActionKeyInfo(\n    … ).canPerformAction(true)");
        KeyUpgradeExecute = autelActionKeyInfoCanPerformAction5;
        AutelKeyInfo<Integer> autelKeyInfoCanListen = new AutelKeyInfo(componentType.getValue(), MessageTypeConstant.UpgradeProgress, new AutelIntConvert()).canListen(true);
        Intrinsics.checkNotNullExpressionValue(autelKeyInfoCanListen, "AutelKeyInfo(\n          …        ).canListen(true)");
        KeyUpgradeProgress = autelKeyInfoCanListen;
        AutelKeyInfo<UpgradeResultBean> autelKeyInfoCanListen2 = new AutelKeyInfo(componentType.getValue(), MessageTypeConstant.UpgradeResult, new UpgradeResultConvert()).canListen(true);
        Intrinsics.checkNotNullExpressionValue(autelKeyInfoCanListen2, "AutelKeyInfo(\n          …        ).canListen(true)");
        KeyUpgradeResult = autelKeyInfoCanListen2;
        AutelKeyInfo<List<DroneVersionItemBean>> autelKeyInfoCanListen3 = new AutelKeyInfo(componentType.getValue(), MessageTypeConstant.UPGRADE_COMPONENT_CHECK_MSG, new SystemProfileInfoConvert()).canListen(true);
        Intrinsics.checkNotNullExpressionValue(autelKeyInfoCanListen3, "AutelKeyInfo(\n          …        ).canListen(true)");
        KeyUpgradeComponentCheck = autelKeyInfoCanListen3;
        AutelActionKeyInfo<Void, Void> autelActionKeyInfoCanPerformAction6 = new AutelActionKeyInfo(componentType.getValue(), MessageTypeConstant.UPGRADE_COMPONENT_RECOVER_MSG, new AutelEmptyConvert(), new AutelEmptyConvert()).canPerformAction(true);
        Intrinsics.checkNotNullExpressionValue(autelActionKeyInfoCanPerformAction6, "AutelActionKeyInfo(\n    … ).canPerformAction(true)");
        KeyUpgradeComponentRecover = autelActionKeyInfoCanPerformAction6;
        AutelActionKeyInfo<Void, UpgradeStateEnum> autelActionKeyInfoCanPerformAction7 = new AutelActionKeyInfo(componentType.getValue(), MessageTypeConstant.UPGRADE_STATE_QUERY_MSG, new AutelEmptyConvert(), new UpgradeStateConvert()).canPerformAction(true);
        Intrinsics.checkNotNullExpressionValue(autelActionKeyInfoCanPerformAction7, "AutelActionKeyInfo(\n    … ).canPerformAction(true)");
        KeyUpgradeStateQuery = autelActionKeyInfoCanPerformAction7;
    }

    @NotNull
    public final ComponentType getComponent() {
        return component;
    }

    @NotNull
    public final AutelActionKeyInfo<UpgradeQueryBean, Void> getKeyUpgradeQuery() {
        return KeyUpgradeQuery;
    }

    @NotNull
    public final AutelActionKeyInfo<UpgradeQueryBean, Void> getKeyUpgradeEnter() {
        return KeyUpgradeEnter;
    }

    @NotNull
    public final AutelActionKeyInfo<Integer, Void> getKeyUpgradeTransfer() {
        return KeyUpgradeTransfer;
    }

    @NotNull
    public final AutelActionKeyInfo<UpgradeCheckBean, Void> getKeyUpgradeCheck() {
        return KeyUpgradeCheck;
    }

    @NotNull
    public final AutelActionKeyInfo<UpgradeExecuteReqBean, Integer> getKeyUpgradeExecute() {
        return KeyUpgradeExecute;
    }

    @NotNull
    public final AutelKeyInfo<Integer> getKeyUpgradeProgress() {
        return KeyUpgradeProgress;
    }

    @NotNull
    public final AutelKeyInfo<UpgradeResultBean> getKeyUpgradeResult() {
        return KeyUpgradeResult;
    }

    @NotNull
    public final AutelKeyInfo<List<DroneVersionItemBean>> getKeyUpgradeComponentCheck() {
        return KeyUpgradeComponentCheck;
    }

    @NotNull
    public final AutelActionKeyInfo<Void, Void> getKeyUpgradeComponentRecover() {
        return KeyUpgradeComponentRecover;
    }

    @NotNull
    public final AutelActionKeyInfo<Void, UpgradeStateEnum> getKeyUpgradeStateQuery() {
        return KeyUpgradeStateQuery;
    }
}
