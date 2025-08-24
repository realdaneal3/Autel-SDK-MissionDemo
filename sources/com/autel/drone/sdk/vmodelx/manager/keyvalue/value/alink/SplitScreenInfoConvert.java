package com.autel.drone.sdk.vmodelx.manager.keyvalue.value.alink;

import autel.protocol.AirLinkMessage;
import autel.protocol.DroneBaseParamModel;
import com.autel.drone.sdk.vmodelx.extensions.AnyUtil;
import com.autel.drone.sdk.vmodelx.extensions.ProtoAnyExtensionKt;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.converter.IAutelConverter;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.alink.bean.GimbalTransmissionBean;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import com.google.protobuf.Any;
import com.google.protobuf.UninitializedMessageException;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv = {1, 5, 1}, k = 1, xi = 48, d1 = {"��.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n��\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018��2\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\u0004\u0012\u00020\u00040\u0001B\u0005¢\u0006\u0002\u0010\u0005J\u0018\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00022\u0006\u0010\u0007\u001a\u00020\bH\u0016J\n\u0010\t\u001a\u0004\u0018\u00010\bH\u0016J\b\u0010\n\u001a\u00020\u000bH\u0016J\u0018\u0010\f\u001a\u0004\u0018\u00010\r2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H\u0016J\u001a\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00022\b\u0010\u0010\u001a\u0004\u0018\u00010\rH\u0016¨\u0006\u0011"}, d2 = {"Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/alink/SplitScreenInfoConvert;", "Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/converter/IAutelConverter;", "", "Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/alink/bean/GimbalTransmissionBean;", "Lautel/protocol/AirLinkMessage$DisplayCameraInfoList;", "()V", "fromJsonStr", "str", "", "getJsonStr", "getParameterMessageType", "Lautel/protocol/DroneBaseParamModel$DroneParameterType;", "pack", "Lcom/google/protobuf/Any;", "bean", "unpack", "message", "expose_release"})
/* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/vmodelx/manager/keyvalue/value/alink/SplitScreenInfoConvert.class */
public final class SplitScreenInfoConvert extends IAutelConverter<List<? extends GimbalTransmissionBean>, AirLinkMessage.DisplayCameraInfoList> {
    @Override // com.autel.drone.sdk.vmodelx.manager.keyvalue.converter.IAutelConverter
    @Nullable
    public String getJsonStr() {
        return new Gson().toJson(CollectionsKt.mutableListOf(new GimbalTransmissionBean[]{new GimbalTransmissionBean("0", 0)}));
    }

    @Override // com.autel.drone.sdk.vmodelx.manager.keyvalue.converter.IAutelConverter
    @Nullable
    /* renamed from: fromJsonStr */
    public List<? extends GimbalTransmissionBean> fromJsonStr2(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "str");
        return (List) new Gson().fromJson(str, new TypeToken<List<? extends GimbalTransmissionBean>>() { // from class: com.autel.drone.sdk.vmodelx.manager.keyvalue.value.alink.SplitScreenInfoConvert.fromJsonStr.1
        }.getType());
    }

    @Nullable
    /* renamed from: pack, reason: avoid collision after fix types in other method */
    public Any pack2(@NotNull List<GimbalTransmissionBean> list) throws UninitializedMessageException {
        Intrinsics.checkNotNullParameter(list, "bean");
        AirLinkMessage.DisplayCameraInfoList.Builder builderNewBuilder = AirLinkMessage.DisplayCameraInfoList.newBuilder();
        for (GimbalTransmissionBean gimbalTransmissionBean : list) {
            AirLinkMessage.DisplayCameraInfoItem.Builder builderNewBuilder2 = AirLinkMessage.DisplayCameraInfoItem.newBuilder();
            builderNewBuilder2.setLabel(gimbalTransmissionBean.getLabel());
            builderNewBuilder2.setCaremaID(gimbalTransmissionBean.getCameraId());
            builderNewBuilder.addDisplayCameraInfoList(builderNewBuilder2.m573build());
        }
        AirLinkMessage.DisplayCameraInfoList displayCameraInfoListM620build = builderNewBuilder.m620build();
        if (displayCameraInfoListM620build == null) {
            return null;
        }
        return AnyUtil.INSTANCE.packMessage(displayCameraInfoListM620build);
    }

    @Override // com.autel.drone.sdk.vmodelx.manager.keyvalue.converter.IAutelConverter
    @NotNull
    public DroneBaseParamModel.DroneParameterType getParameterMessageType() {
        return DroneBaseParamModel.DroneParameterType.ANY_DATA;
    }

    @Override // com.autel.drone.sdk.vmodelx.manager.keyvalue.converter.IAutelConverter
    @Nullable
    /* renamed from: unpack */
    public List<? extends GimbalTransmissionBean> unpack2(@Nullable Any any) {
        ArrayList arrayList;
        AirLinkMessage.DisplayCameraInfoList displayCameraInfoListUnpackMessage = any == null ? null : ProtoAnyExtensionKt.unpackMessage(any, AirLinkMessage.DisplayCameraInfoList.class);
        if (displayCameraInfoListUnpackMessage == null) {
            arrayList = null;
        } else {
            AirLinkMessage.DisplayCameraInfoList displayCameraInfoList = displayCameraInfoListUnpackMessage;
            arrayList = arrayList;
            ArrayList arrayList2 = new ArrayList();
            List<AirLinkMessage.DisplayCameraInfoItem> displayCameraInfoListList = displayCameraInfoList.getDisplayCameraInfoListList();
            Intrinsics.checkNotNullExpressionValue(displayCameraInfoListList, "it1.displayCameraInfoListList");
            for (AirLinkMessage.DisplayCameraInfoItem displayCameraInfoItem : displayCameraInfoListList) {
                arrayList.add(new GimbalTransmissionBean(displayCameraInfoItem.getLabel(), displayCameraInfoItem.getCaremaID()));
            }
        }
        return arrayList;
    }

    @Override // com.autel.drone.sdk.vmodelx.manager.keyvalue.converter.IAutelConverter
    public /* bridge */ /* synthetic */ Any pack(List<? extends GimbalTransmissionBean> list) {
        return pack2((List<GimbalTransmissionBean>) list);
    }
}
