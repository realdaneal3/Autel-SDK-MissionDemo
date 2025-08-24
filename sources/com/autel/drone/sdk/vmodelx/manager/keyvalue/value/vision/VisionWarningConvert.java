package com.autel.drone.sdk.vmodelx.manager.keyvalue.value.vision;

import autel.protocol.VisionMessage;
import com.autel.drone.sdk.vmodelx.extensions.ProtoAnyExtensionKt;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.converter.IAutelConverter;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.vision.bean.VisionRadarInfoBean;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.vision.enums.VisionSensorPositionEnum;
import com.google.protobuf.Any;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.Nullable;

@Metadata(mv = {1, 5, 1}, k = 1, xi = 48, d1 = {"��\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n��\u0018��2\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\u0004\u0012\u00020\u00040\u0001B\u0005¢\u0006\u0002\u0010\u0005J\u001a\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00022\b\u0010\u0007\u001a\u0004\u0018\u00010\bH\u0016¨\u0006\t"}, d2 = {"Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/vision/VisionWarningConvert;", "Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/converter/IAutelConverter;", "", "Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/vision/bean/VisionRadarInfoBean;", "Lautel/protocol/VisionMessage$VisionRadarNtfy;", "()V", "unpack", "message", "Lcom/google/protobuf/Any;", "expose_release"})
/* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/vmodelx/manager/keyvalue/value/vision/VisionWarningConvert.class */
public final class VisionWarningConvert extends IAutelConverter<List<? extends VisionRadarInfoBean>, VisionMessage.VisionRadarNtfy> {

    @Metadata(mv = {1, 5, 1}, k = 3, xi = 48)
    /* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/vmodelx/manager/keyvalue/value/vision/VisionWarningConvert$WhenMappings.class */
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[VisionSensorPositionEnum.values().length];
            iArr[VisionSensorPositionEnum.TOP.ordinal()] = 1;
            iArr[VisionSensorPositionEnum.BOTTOM.ordinal()] = 2;
            iArr[VisionSensorPositionEnum.LEFT.ordinal()] = 3;
            iArr[VisionSensorPositionEnum.RIGHT.ordinal()] = 4;
            $EnumSwitchMapping$0 = iArr;
        }
    }

    @Override // com.autel.drone.sdk.vmodelx.manager.keyvalue.converter.IAutelConverter
    @Nullable
    /* renamed from: unpack */
    public List<? extends VisionRadarInfoBean> unpack2(@Nullable Any any) {
        VisionMessage.VisionRadarNtfy visionRadarNtfyUnpackMessage = any == null ? null : ProtoAnyExtensionKt.unpackMessage(any, VisionMessage.VisionRadarNtfy.class);
        if (visionRadarNtfyUnpackMessage == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        List<VisionMessage.VisionRadarInfo> radarInfoList = visionRadarNtfyUnpackMessage.getRadarInfoList();
        if (radarInfoList != null) {
            for (VisionMessage.VisionRadarInfo visionRadarInfo : radarInfoList) {
                VisionSensorPositionEnum visionSensorPositionEnumFindEnum = VisionSensorPositionEnum.Companion.findEnum(visionRadarInfo.getPosition());
                switch (WhenMappings.$EnumSwitchMapping$0[visionSensorPositionEnumFindEnum.ordinal()]) {
                    case 1:
                    case 2:
                        if (visionRadarInfo.getDistancesList().size() > 4) {
                            Float f = visionRadarInfo.getDistancesList().get(4);
                            Intrinsics.checkNotNullExpressionValue(f, "info.distancesList[4]");
                            arrayList.add(new VisionRadarInfoBean(visionRadarInfo.getTimeStamp(), visionSensorPositionEnumFindEnum, CollectionsKt.mutableListOf(new Float[]{f})));
                            break;
                        } else {
                            break;
                        }
                    case 3:
                    case 4:
                        if (visionRadarInfo.getDistancesList().size() > 5) {
                            Float f2 = visionRadarInfo.getDistancesList().get(3);
                            Intrinsics.checkNotNullExpressionValue(f2, "info.distancesList[3]");
                            Float f3 = visionRadarInfo.getDistancesList().get(4);
                            Intrinsics.checkNotNullExpressionValue(f3, "info.distancesList[4]");
                            Float f4 = visionRadarInfo.getDistancesList().get(5);
                            Intrinsics.checkNotNullExpressionValue(f4, "info.distancesList[5]");
                            arrayList.add(new VisionRadarInfoBean(visionRadarInfo.getTimeStamp(), visionSensorPositionEnumFindEnum, CollectionsKt.mutableListOf(new Float[]{f2, f3, f4})));
                            break;
                        } else {
                            break;
                        }
                    default:
                        arrayList.add(new VisionRadarInfoBean(visionRadarInfo.getTimeStamp(), visionSensorPositionEnumFindEnum, visionRadarInfo.getDistancesList()));
                        break;
                }
            }
        }
        return arrayList;
    }
}
