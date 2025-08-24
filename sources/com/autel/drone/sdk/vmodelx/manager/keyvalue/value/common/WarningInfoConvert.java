package com.autel.drone.sdk.vmodelx.manager.keyvalue.value.common;

import autel.protocol.WarningNotify;
import com.autel.drone.sdk.vmodelx.extensions.ProtoAnyExtensionKt;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.converter.IAutelConverter;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.common.bean.WarningAtom;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.common.enums.DroneComponentEnum;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.common.enums.DroneComponentIdEnum;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.common.enums.WaringIdEnum;
import com.google.protobuf.Any;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.Nullable;

@Metadata(mv = {1, 5, 1}, k = 1, xi = 48, d1 = {"��\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n��\u0018��2\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\u0004\u0012\u00020\u00040\u0001B\u0005¢\u0006\u0002\u0010\u0005J\u001a\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00022\b\u0010\u0007\u001a\u0004\u0018\u00010\bH\u0016¨\u0006\t"}, d2 = {"Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/common/WarningInfoConvert;", "Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/converter/IAutelConverter;", "", "Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/common/bean/WarningAtom;", "Lautel/protocol/WarningNotify$WarningInfo;", "()V", "unpack", "message", "Lcom/google/protobuf/Any;", "expose_release"})
/* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/vmodelx/manager/keyvalue/value/common/WarningInfoConvert.class */
public final class WarningInfoConvert extends IAutelConverter<List<? extends WarningAtom>, WarningNotify.WarningInfo> {
    @Override // com.autel.drone.sdk.vmodelx.manager.keyvalue.converter.IAutelConverter
    @Nullable
    /* renamed from: unpack */
    public List<? extends WarningAtom> unpack2(@Nullable Any any) {
        ArrayList arrayList;
        WarningNotify.WarningInfo warningInfoUnpackMessage = any == null ? null : ProtoAnyExtensionKt.unpackMessage(any, WarningNotify.WarningInfo.class);
        if (warningInfoUnpackMessage == null) {
            arrayList = null;
        } else {
            WarningNotify.WarningInfo warningInfo = warningInfoUnpackMessage;
            arrayList = arrayList;
            ArrayList arrayList2 = new ArrayList();
            List<WarningNotify.WarningAtom> warningListList = warningInfo.getWarningListList();
            Intrinsics.checkNotNullExpressionValue(warningListList, "info.warningListList");
            for (WarningNotify.WarningAtom warningAtom : warningListList) {
                arrayList.add(new WarningAtom(DroneComponentEnum.Companion.findEnum(warningAtom.getComponentType()), DroneComponentIdEnum.Companion.findEnum(warningAtom.getComponentId()), WaringIdEnum.Companion.findEnum(warningAtom.getWarningId())));
            }
        }
        return arrayList;
    }
}
