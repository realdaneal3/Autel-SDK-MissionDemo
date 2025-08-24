package com.autel.drone.sdk.vmodelx.manager.keyvalue.value.common;

import autel.protocol.VersionMessage;
import com.autel.drone.sdk.vmodelx.extensions.ProtoAnyExtensionKt;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.converter.IAutelConverter;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.AutelProguardKeepTag;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.common.bean.DroneVersionItemBean;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.common.enums.DroneComponentEnum;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.common.enums.DroneComponentIdEnum;
import com.google.protobuf.Any;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.Nullable;

@Metadata(mv = {1, 5, 1}, k = 1, xi = 48, d1 = {"��\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n��\u0018��2\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\u0004\u0012\u00020\u00040\u00012\u00020\u0005B\u0005¢\u0006\u0002\u0010\u0006J\u001a\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00022\b\u0010\b\u001a\u0004\u0018\u00010\tH\u0016¨\u0006\n"}, d2 = {"Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/common/SystemProfileInfoConvert;", "Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/converter/IAutelConverter;", "", "Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/common/bean/DroneVersionItemBean;", "Lautel/protocol/VersionMessage$DroneVersionInfo;", "Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/AutelProguardKeepTag;", "()V", "unpack", "message", "Lcom/google/protobuf/Any;", "expose_release"})
/* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/vmodelx/manager/keyvalue/value/common/SystemProfileInfoConvert.class */
public final class SystemProfileInfoConvert extends IAutelConverter<List<? extends DroneVersionItemBean>, VersionMessage.DroneVersionInfo> implements AutelProguardKeepTag {
    @Override // com.autel.drone.sdk.vmodelx.manager.keyvalue.converter.IAutelConverter
    @Nullable
    /* renamed from: unpack */
    public List<? extends DroneVersionItemBean> unpack2(@Nullable Any any) {
        ArrayList arrayList;
        VersionMessage.DroneVersionInfo droneVersionInfoUnpackMessage = any == null ? null : ProtoAnyExtensionKt.unpackMessage(any, VersionMessage.DroneVersionInfo.class);
        if (droneVersionInfoUnpackMessage == null) {
            arrayList = null;
        } else {
            VersionMessage.DroneVersionInfo droneVersionInfo = droneVersionInfoUnpackMessage;
            arrayList = arrayList;
            ArrayList arrayList2 = new ArrayList();
            List<VersionMessage.DroneVersionItem> versionInfoListList = droneVersionInfo.getVersionInfoListList();
            Intrinsics.checkNotNullExpressionValue(versionInfoListList, "it.versionInfoListList");
            for (VersionMessage.DroneVersionItem droneVersionItem : versionInfoListList) {
                DroneVersionItemBean droneVersionItemBean = new DroneVersionItemBean(null, null, null, null, 0, null, null, null, null, 511, null);
                droneVersionItemBean.setComponentID(DroneComponentIdEnum.Companion.findEnum(droneVersionItem.getComponentID()));
                droneVersionItemBean.setComponentSN(droneVersionItem.getComponentSN());
                droneVersionItemBean.setHardwareVersion(droneVersionItem.getHardwareVersion());
                droneVersionItemBean.setSoftwareVersion(droneVersionItem.getSoftwareVersion());
                droneVersionItemBean.setComponentModel(droneVersionItem.getComponentModel());
                droneVersionItemBean.setStrComponentModel(droneVersionItem.getStrComponentModel());
                droneVersionItemBean.setLabel(droneVersionItem.getLabel());
                droneVersionItemBean.setComponentType(DroneComponentEnum.Companion.findEnum(droneVersionItem.getComponentType()));
                droneVersionItemBean.setBootloaderVersion(droneVersionItem.getBootloaderVersion());
                arrayList.add(droneVersionItemBean);
            }
        }
        return arrayList;
    }
}
