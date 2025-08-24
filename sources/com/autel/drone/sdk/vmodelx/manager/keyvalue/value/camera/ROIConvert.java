package com.autel.drone.sdk.vmodelx.manager.keyvalue.value.camera;

import autel.protocol.CameraMessage;
import autel.protocol.DroneBaseParamModel;
import com.autel.base.proguard.n0;
import com.autel.drone.sdk.vmodelx.extensions.AnyUtil;
import com.autel.drone.sdk.vmodelx.extensions.ProtoAnyExtensionKt;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.converter.IAutelConverter;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.AutelProguardKeepTag;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.camera.bean.ROIBean;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.camera.bean.RoiRegionBean;
import com.autel.drone.sdk.vmodelx.utils.ReflectUtil;
import com.google.gson.Gson;
import com.google.protobuf.Any;
import com.google.protobuf.UninitializedMessageException;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv = {1, 5, 1}, k = 1, xi = 48, d1 = {"��.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n��\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018��2\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u00012\u00020\u0004B\u0005¢\u0006\u0002\u0010\u0005J\u0012\u0010\u0006\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0007\u001a\u00020\bH\u0016J\n\u0010\t\u001a\u0004\u0018\u00010\bH\u0016J\b\u0010\n\u001a\u00020\u000bH\u0016J\u0012\u0010\f\u001a\u0004\u0018\u00010\r2\u0006\u0010\u000e\u001a\u00020\u0002H\u0016J\u0014\u0010\u000f\u001a\u0004\u0018\u00010\u00022\b\u0010\u0010\u001a\u0004\u0018\u00010\rH\u0016¨\u0006\u0011"}, d2 = {"Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/camera/ROIConvert;", "Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/converter/IAutelConverter;", "Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/camera/bean/ROIBean;", "Lautel/protocol/CameraMessage$CameraRoiInfo;", "Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/AutelProguardKeepTag;", "()V", "fromJsonStr", "str", "", "getJsonStr", "getParameterMessageType", "Lautel/protocol/DroneBaseParamModel$DroneParameterType;", "pack", "Lcom/google/protobuf/Any;", "bean", "unpack", "message", "expose_release"})
/* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/vmodelx/manager/keyvalue/value/camera/ROIConvert.class */
public final class ROIConvert extends IAutelConverter<ROIBean, CameraMessage.CameraRoiInfo> implements AutelProguardKeepTag {
    @Override // com.autel.drone.sdk.vmodelx.manager.keyvalue.converter.IAutelConverter
    @Nullable
    public String getJsonStr() {
        return new Gson().toJson(new ROIBean(true, CollectionsKt.mutableListOf(new RoiRegionBean[]{new RoiRegionBean(true, 1, 5, 2.0d, 2.0d, 2.0d, 0.0d, 64, null)})));
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.autel.drone.sdk.vmodelx.manager.keyvalue.converter.IAutelConverter
    @Nullable
    /* renamed from: fromJsonStr */
    public ROIBean fromJsonStr2(@NotNull String str) {
        return (ROIBean) n0.a(str, "str", str, ROIBean.class);
    }

    @Override // com.autel.drone.sdk.vmodelx.manager.keyvalue.converter.IAutelConverter
    @Nullable
    public Any pack(@NotNull ROIBean rOIBean) throws IllegalAccessException, UninitializedMessageException, NoSuchFieldException, SecurityException, IllegalArgumentException, InvocationTargetException {
        Intrinsics.checkNotNullParameter(rOIBean, "bean");
        CameraMessage.CameraRoiInfo.Builder builderNewBuilder = CameraMessage.CameraRoiInfo.newBuilder();
        ReflectUtil.INSTANCE.evaluationToProto(rOIBean, builderNewBuilder, rOIBean.getClass(), builderNewBuilder.getClass());
        List<RoiRegionBean> roiRegionList = rOIBean.getRoiRegionList();
        if (roiRegionList != null && (roiRegionList.isEmpty() ^ true)) {
            List<RoiRegionBean> roiRegionList2 = rOIBean.getRoiRegionList();
            Intrinsics.checkNotNull(roiRegionList2);
            for (RoiRegionBean roiRegionBean : roiRegionList2) {
                CameraMessage.CameraRoiRegionInfo.Builder builderNewBuilder2 = CameraMessage.CameraRoiRegionInfo.newBuilder();
                ReflectUtil.INSTANCE.evaluationToProto(roiRegionBean, builderNewBuilder2, roiRegionBean.getClass(), builderNewBuilder2.getClass());
                builderNewBuilder.addRoiRegion(builderNewBuilder2.m2553build());
            }
        }
        CameraMessage.CameraRoiInfo cameraRoiInfoM2506build = builderNewBuilder.m2506build();
        if (cameraRoiInfoM2506build == null) {
            return null;
        }
        return AnyUtil.INSTANCE.packMessage(cameraRoiInfoM2506build);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.autel.drone.sdk.vmodelx.manager.keyvalue.converter.IAutelConverter
    @Nullable
    /* renamed from: unpack */
    public ROIBean unpack2(@Nullable Any any) throws IllegalAccessException, NoSuchFieldException, NoSuchMethodException, SecurityException, IllegalArgumentException {
        CameraMessage.CameraRoiInfo cameraRoiInfoUnpackMessage = any == null ? null : ProtoAnyExtensionKt.unpackMessage(any, CameraMessage.CameraRoiInfo.class);
        if (cameraRoiInfoUnpackMessage == null) {
            return null;
        }
        ROIBean rOIBean = new ROIBean(false, null, 3, null);
        ReflectUtil.INSTANCE.evaluationFromProto(rOIBean, cameraRoiInfoUnpackMessage, ROIBean.class, CameraMessage.CameraRoiInfo.class);
        List<CameraMessage.CameraRoiRegionInfo> roiRegionList = cameraRoiInfoUnpackMessage.getRoiRegionList();
        if (roiRegionList != null) {
            rOIBean.setRoiRegionList(new ArrayList());
            for (CameraMessage.CameraRoiRegionInfo cameraRoiRegionInfo : roiRegionList) {
                RoiRegionBean roiRegionBean = new RoiRegionBean(false, 0, 0, 0.0d, 0.0d, 0.0d, 0.0d, 127, null);
                ReflectUtil.INSTANCE.evaluationFromProto(roiRegionBean, cameraRoiRegionInfo, RoiRegionBean.class, cameraRoiRegionInfo.getClass());
                List<RoiRegionBean> roiRegionList2 = rOIBean.getRoiRegionList();
                Intrinsics.checkNotNull(roiRegionList2);
                roiRegionList2.add(roiRegionBean);
            }
        }
        return rOIBean;
    }

    @Override // com.autel.drone.sdk.vmodelx.manager.keyvalue.converter.IAutelConverter
    @NotNull
    public DroneBaseParamModel.DroneParameterType getParameterMessageType() {
        return DroneBaseParamModel.DroneParameterType.ANY_DATA;
    }
}
