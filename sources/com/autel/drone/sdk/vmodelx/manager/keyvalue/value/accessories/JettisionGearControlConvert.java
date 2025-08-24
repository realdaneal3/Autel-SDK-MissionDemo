package com.autel.drone.sdk.vmodelx.manager.keyvalue.value.accessories;

import autel.protocol.AccessoriesProxy;
import autel.protocol.DroneBaseParamModel;
import com.autel.base.proguard.n0;
import com.autel.drone.sdk.vmodelx.extensions.AnyUtil;
import com.autel.drone.sdk.vmodelx.extensions.ProtoAnyExtensionKt;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.converter.IAutelConverter;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.accessories.bean.JettisionGearControlBean;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.accessories.enums.ThrowingGearActionEnum;
import com.google.gson.Gson;
import com.google.protobuf.Any;
import com.google.protobuf.UninitializedMessageException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv = {1, 5, 1}, k = 1, xi = 48, d1 = {"��*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n��\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018��2\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0005¢\u0006\u0002\u0010\u0004J\u0012\u0010\u0005\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0006\u001a\u00020\u0007H\u0016J\n\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0016J\b\u0010\t\u001a\u00020\nH\u0016J\u0012\u0010\u000b\u001a\u0004\u0018\u00010\f2\u0006\u0010\r\u001a\u00020\u0002H\u0016J\u0014\u0010\u000e\u001a\u0004\u0018\u00010\u00022\b\u0010\u000f\u001a\u0004\u0018\u00010\fH\u0016¨\u0006\u0010"}, d2 = {"Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/accessories/JettisionGearControlConvert;", "Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/converter/IAutelConverter;", "Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/accessories/bean/JettisionGearControlBean;", "Lautel/protocol/AccessoriesProxy$JettisionGearControl;", "()V", "fromJsonStr", "str", "", "getJsonStr", "getParameterMessageType", "Lautel/protocol/DroneBaseParamModel$DroneParameterType;", "pack", "Lcom/google/protobuf/Any;", "bean", "unpack", "message", "expose_release"})
/* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/vmodelx/manager/keyvalue/value/accessories/JettisionGearControlConvert.class */
public final class JettisionGearControlConvert extends IAutelConverter<JettisionGearControlBean, AccessoriesProxy.JettisionGearControl> {
    @Override // com.autel.drone.sdk.vmodelx.manager.keyvalue.converter.IAutelConverter
    @Nullable
    public String getJsonStr() {
        return new Gson().toJson(new JettisionGearControlBean(0, CollectionsKt.mutableListOf(new ThrowingGearActionEnum[]{ThrowingGearActionEnum.NO_THROW, ThrowingGearActionEnum.ACTION_THROW})));
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.autel.drone.sdk.vmodelx.manager.keyvalue.converter.IAutelConverter
    @Nullable
    /* renamed from: fromJsonStr */
    public JettisionGearControlBean fromJsonStr2(@NotNull String str) {
        return (JettisionGearControlBean) n0.a(str, "str", str, JettisionGearControlBean.class);
    }

    @Override // com.autel.drone.sdk.vmodelx.manager.keyvalue.converter.IAutelConverter
    @Nullable
    public Any pack(@NotNull JettisionGearControlBean jettisionGearControlBean) throws UninitializedMessageException {
        Intrinsics.checkNotNullParameter(jettisionGearControlBean, "bean");
        AccessoriesProxy.JettisionGearControl.Builder builderNewBuilder = AccessoriesProxy.JettisionGearControl.newBuilder();
        List<ThrowingGearActionEnum> action = jettisionGearControlBean.getAction();
        if (action != null) {
            Iterator<T> it = action.iterator();
            while (it.hasNext()) {
                builderNewBuilder.addAction(((ThrowingGearActionEnum) it.next()).getValue());
            }
        }
        builderNewBuilder.setModuleID(jettisionGearControlBean.getModuleID());
        AccessoriesProxy.JettisionGearControl jettisionGearControlM377build = builderNewBuilder.m377build();
        if (jettisionGearControlM377build == null) {
            return null;
        }
        return AnyUtil.INSTANCE.packMessage(jettisionGearControlM377build);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.autel.drone.sdk.vmodelx.manager.keyvalue.converter.IAutelConverter
    @Nullable
    /* renamed from: unpack */
    public JettisionGearControlBean unpack2(@Nullable Any any) {
        JettisionGearControlBean jettisionGearControlBean;
        AccessoriesProxy.JettisionGearControl jettisionGearControlUnpackMessage = any == null ? null : ProtoAnyExtensionKt.unpackMessage(any, AccessoriesProxy.JettisionGearControl.class);
        if (jettisionGearControlUnpackMessage == null) {
            jettisionGearControlBean = null;
        } else {
            JettisionGearControlBean jettisionGearControlBean2 = new JettisionGearControlBean(jettisionGearControlUnpackMessage.getModuleID(), null, 2, null);
            ArrayList arrayList = new ArrayList();
            List<Integer> actionList = jettisionGearControlUnpackMessage.getActionList();
            Intrinsics.checkNotNullExpressionValue(actionList, "it.actionList");
            for (Integer num : actionList) {
                ThrowingGearActionEnum.Companion companion = ThrowingGearActionEnum.Companion;
                Intrinsics.checkNotNullExpressionValue(num, "it1");
                arrayList.add(companion.findEnum(num.intValue()));
            }
            jettisionGearControlBean2.getAction().clear();
            jettisionGearControlBean2.getAction().addAll(arrayList);
            jettisionGearControlBean = jettisionGearControlBean2;
        }
        return jettisionGearControlBean;
    }

    @Override // com.autel.drone.sdk.vmodelx.manager.keyvalue.converter.IAutelConverter
    @NotNull
    public DroneBaseParamModel.DroneParameterType getParameterMessageType() {
        return DroneBaseParamModel.DroneParameterType.ANY_DATA;
    }
}
