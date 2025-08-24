package com.autel.drone.sdk.vmodelx.manager.keyvalue.value.accessories;

import autel.protocol.AccessoriesProxy;
import com.autel.base.proguard.n0;
import com.autel.drone.sdk.vmodelx.extensions.AnyUtil;
import com.autel.drone.sdk.vmodelx.extensions.ProtoAnyExtensionKt;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.converter.IAutelConverter;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.accessories.bean.JettisionGearStatusBean;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.accessories.enums.ThrowingGearStatusEnum;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.accessories.enums.ThrowingGearValidEnum;
import com.google.gson.Gson;
import com.google.protobuf.Any;
import com.google.protobuf.UninitializedMessageException;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv = {1, 5, 1}, k = 1, xi = 48, d1 = {"��$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018��2\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0005¢\u0006\u0002\u0010\u0004J\u0012\u0010\u0005\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0006\u001a\u00020\u0007H\u0016J\n\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0016J\u0012\u0010\t\u001a\u0004\u0018\u00010\n2\u0006\u0010\u000b\u001a\u00020\u0002H\u0016J\u0014\u0010\f\u001a\u0004\u0018\u00010\u00022\b\u0010\r\u001a\u0004\u0018\u00010\nH\u0016¨\u0006\u000e"}, d2 = {"Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/accessories/JettisionGearStatusConvert;", "Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/converter/IAutelConverter;", "Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/accessories/bean/JettisionGearStatusBean;", "Lautel/protocol/AccessoriesProxy$JettisionGearStatusNtfy;", "()V", "fromJsonStr", "str", "", "getJsonStr", "pack", "Lcom/google/protobuf/Any;", "bean", "unpack", "message", "expose_release"})
/* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/vmodelx/manager/keyvalue/value/accessories/JettisionGearStatusConvert.class */
public final class JettisionGearStatusConvert extends IAutelConverter<JettisionGearStatusBean, AccessoriesProxy.JettisionGearStatusNtfy> {
    @Override // com.autel.drone.sdk.vmodelx.manager.keyvalue.converter.IAutelConverter
    @Nullable
    public String getJsonStr() {
        return new Gson().toJson(new JettisionGearStatusBean(0, null, null, 7, null));
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.autel.drone.sdk.vmodelx.manager.keyvalue.converter.IAutelConverter
    @Nullable
    /* renamed from: fromJsonStr */
    public JettisionGearStatusBean fromJsonStr2(@NotNull String str) {
        return (JettisionGearStatusBean) n0.a(str, "str", str, JettisionGearStatusBean.class);
    }

    @Override // com.autel.drone.sdk.vmodelx.manager.keyvalue.converter.IAutelConverter
    @Nullable
    public Any pack(@NotNull JettisionGearStatusBean jettisionGearStatusBean) throws UninitializedMessageException {
        Intrinsics.checkNotNullParameter(jettisionGearStatusBean, "bean");
        AccessoriesProxy.JettisionGearStatusNtfy.Builder builderNewBuilder = AccessoriesProxy.JettisionGearStatusNtfy.newBuilder();
        builderNewBuilder.setModuleID(jettisionGearStatusBean.getModuleID());
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        List<ThrowingGearValidEnum> validFlag = jettisionGearStatusBean.getValidFlag();
        if (!(validFlag == null || validFlag.isEmpty())) {
            int i = 0;
            List<ThrowingGearValidEnum> validFlag2 = jettisionGearStatusBean.getValidFlag();
            Integer numValueOf = validFlag2 == null ? null : Integer.valueOf(validFlag2.size());
            Intrinsics.checkNotNull(numValueOf);
            int iIntValue = numValueOf.intValue();
            if (iIntValue > 0) {
                while (true) {
                    int i2 = i + 1;
                    List<ThrowingGearValidEnum> validFlag3 = jettisionGearStatusBean.getValidFlag();
                    Intrinsics.checkNotNull(validFlag3);
                    arrayList.add(Integer.valueOf(validFlag3.get(i).getValue()));
                    if (i2 >= iIntValue) {
                        break;
                    }
                    i = i2;
                }
            }
        }
        List<ThrowingGearStatusEnum> status = jettisionGearStatusBean.getStatus();
        if (!(status == null || status.isEmpty())) {
            int i3 = 0;
            List<ThrowingGearStatusEnum> status2 = jettisionGearStatusBean.getStatus();
            Integer numValueOf2 = status2 == null ? null : Integer.valueOf(status2.size());
            Intrinsics.checkNotNull(numValueOf2);
            int iIntValue2 = numValueOf2.intValue();
            if (iIntValue2 > 0) {
                while (true) {
                    int i4 = i3 + 1;
                    List<ThrowingGearStatusEnum> status3 = jettisionGearStatusBean.getStatus();
                    Intrinsics.checkNotNull(status3);
                    arrayList2.add(Integer.valueOf(status3.get(i3).getValue()));
                    if (i4 >= iIntValue2) {
                        break;
                    }
                    i3 = i4;
                }
            }
        }
        AccessoriesProxy.JettisionGearStatusNtfy jettisionGearStatusNtfyM424build = builderNewBuilder.m424build();
        if (jettisionGearStatusNtfyM424build == null) {
            return null;
        }
        return AnyUtil.INSTANCE.packMessage(jettisionGearStatusNtfyM424build);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.autel.drone.sdk.vmodelx.manager.keyvalue.converter.IAutelConverter
    @Nullable
    /* renamed from: unpack */
    public JettisionGearStatusBean unpack2(@Nullable Any any) {
        JettisionGearStatusBean jettisionGearStatusBean;
        AccessoriesProxy.JettisionGearStatusNtfy jettisionGearStatusNtfyUnpackMessage = any == null ? null : ProtoAnyExtensionKt.unpackMessage(any, AccessoriesProxy.JettisionGearStatusNtfy.class);
        if (jettisionGearStatusNtfyUnpackMessage == null) {
            jettisionGearStatusBean = null;
        } else {
            JettisionGearStatusBean jettisionGearStatusBean2 = new JettisionGearStatusBean(jettisionGearStatusNtfyUnpackMessage.getModuleID(), null, null, 6, null);
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            List<Integer> validFlagList = jettisionGearStatusNtfyUnpackMessage.getValidFlagList();
            Intrinsics.checkNotNullExpressionValue(validFlagList, "it.validFlagList");
            for (Integer num : validFlagList) {
                ThrowingGearValidEnum.Companion companion = ThrowingGearValidEnum.Companion;
                Intrinsics.checkNotNullExpressionValue(num, "it1");
                arrayList.add(companion.findEnum(num.intValue()));
            }
            List<Integer> statusList = jettisionGearStatusNtfyUnpackMessage.getStatusList();
            Intrinsics.checkNotNullExpressionValue(statusList, "it.statusList");
            for (Integer num2 : statusList) {
                ThrowingGearStatusEnum.Companion companion2 = ThrowingGearStatusEnum.Companion;
                Intrinsics.checkNotNullExpressionValue(num2, "it1");
                arrayList2.add(companion2.findEnum(num2.intValue()));
            }
            jettisionGearStatusBean2.setValidFlag(arrayList);
            jettisionGearStatusBean2.setStatus(arrayList2);
            jettisionGearStatusBean = jettisionGearStatusBean2;
        }
        return jettisionGearStatusBean;
    }
}
