package com.autel.drone.sdk.vmodelx.manager.keyvalue.value.systemmanager;

import autel.protocol.DroneBaseParamModel;
import autel.protocol.SystemManagerMessage;
import com.autel.drone.sdk.vmodelx.extensions.ProtoAnyExtensionKt;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.converter.IAutelConverter;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.systemmanager.bean.SystemStatusDataAtomBean;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.systemmanager.enums.SystemCoreIndexEnum;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.systemmanager.enums.SystemCoreTypeEnum;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.systemmanager.enums.SystemDebugPlatformEnum;
import com.google.protobuf.Any;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv = {1, 5, 1}, k = 1, xi = 48, d1 = {"��&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n��\u0018��2\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\u0004\u0012\u00020\u00040\u0001B\u0005¢\u0006\u0002\u0010\u0005J\b\u0010\u0006\u001a\u00020\u0007H\u0016J\u001a\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00022\b\u0010\t\u001a\u0004\u0018\u00010\nH\u0016¨\u0006\u000b"}, d2 = {"Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/systemmanager/SystemStatusDataConvert;", "Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/converter/IAutelConverter;", "", "Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/systemmanager/bean/SystemStatusDataAtomBean;", "Lautel/protocol/SystemManagerMessage$SystemStatusDataReport;", "()V", "getParameterMessageType", "Lautel/protocol/DroneBaseParamModel$DroneParameterType;", "unpack", "message", "Lcom/google/protobuf/Any;", "expose_release"})
/* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/vmodelx/manager/keyvalue/value/systemmanager/SystemStatusDataConvert.class */
public final class SystemStatusDataConvert extends IAutelConverter<List<? extends SystemStatusDataAtomBean>, SystemManagerMessage.SystemStatusDataReport> {
    @Override // com.autel.drone.sdk.vmodelx.manager.keyvalue.converter.IAutelConverter
    @Nullable
    /* renamed from: unpack */
    public List<? extends SystemStatusDataAtomBean> unpack2(@Nullable Any any) {
        List<SystemManagerMessage.SystemStatusDataAtom> systemStatusDataAtomList;
        ArrayList arrayList;
        SystemManagerMessage.SystemStatusDataReport systemStatusDataReportUnpackMessage = any == null ? null : ProtoAnyExtensionKt.unpackMessage(any, SystemManagerMessage.SystemStatusDataReport.class);
        if (systemStatusDataReportUnpackMessage == null || (systemStatusDataAtomList = systemStatusDataReportUnpackMessage.getSystemStatusDataAtomList()) == null) {
            arrayList = null;
        } else {
            arrayList = arrayList;
            ArrayList arrayList2 = new ArrayList();
            for (SystemManagerMessage.SystemStatusDataAtom systemStatusDataAtom : systemStatusDataAtomList) {
                SystemStatusDataAtomBean systemStatusDataAtomBean = new SystemStatusDataAtomBean(null, null, null, null, 15, null);
                systemStatusDataAtomBean.setPlatform(SystemDebugPlatformEnum.Companion.findEnum(systemStatusDataAtom.getPlatform()));
                systemStatusDataAtomBean.setCoreType(SystemCoreTypeEnum.Companion.findEnum(systemStatusDataAtom.getCoreType()));
                systemStatusDataAtomBean.setCoreIndex(SystemCoreIndexEnum.Companion.findEnum(systemStatusDataAtom.getCoreIndex()));
                List<Float> dataList = systemStatusDataAtom.getDataList();
                Intrinsics.checkNotNullExpressionValue(dataList, "it.dataList");
                systemStatusDataAtomBean.setDataList(dataList);
                arrayList.add(systemStatusDataAtomBean);
            }
        }
        return arrayList;
    }

    @Override // com.autel.drone.sdk.vmodelx.manager.keyvalue.converter.IAutelConverter
    @NotNull
    public DroneBaseParamModel.DroneParameterType getParameterMessageType() {
        return DroneBaseParamModel.DroneParameterType.ANY_DATA;
    }
}
