package com.autel.drone.sdk.vmodelx.manager.keyvalue.value.common;

import android.content.Context;
import autel.protocol.RemoteControlMessage;
import com.autel.base.proguard.b0;
import com.autel.base.proguard.n0;
import com.autel.drone.sdk.vmodelx.SDKManager;
import com.autel.drone.sdk.vmodelx.extensions.AnyUtil;
import com.autel.drone.sdk.vmodelx.extensions.ProtoAnyExtensionKt;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.converter.IAutelConverter;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.AutelProguardKeepTag;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.common.bean.RockerCalibrationStateNtfyBean;
import com.autel.drone.sdk.vmodelx.utils.ReflectUtil;
import com.google.gson.Gson;
import com.google.protobuf.Any;
import com.google.protobuf.UninitializedMessageException;
import java.lang.reflect.InvocationTargetException;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv = {1, 5, 1}, k = 1, xi = 48, d1 = {"��(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018��2\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u00012\u00020\u0004B\u0005¢\u0006\u0002\u0010\u0005J\n\u0010\u0006\u001a\u0004\u0018\u00010\u0002H\u0016J\u0012\u0010\u0007\u001a\u0004\u0018\u00010\u00022\u0006\u0010\b\u001a\u00020\tH\u0016J\n\u0010\n\u001a\u0004\u0018\u00010\tH\u0016J\u0012\u0010\u000b\u001a\u0004\u0018\u00010\f2\u0006\u0010\r\u001a\u00020\u0002H\u0016J\u0014\u0010\u000e\u001a\u0004\u0018\u00010\u00022\b\u0010\u000f\u001a\u0004\u0018\u00010\fH\u0016¨\u0006\u0010"}, d2 = {"Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/common/RockerCalibrationStateConvert;", "Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/converter/IAutelConverter;", "Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/common/bean/RockerCalibrationStateNtfyBean;", "Lautel/protocol/RemoteControlMessage$RockerCalibrationStateNtfy;", "Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/AutelProguardKeepTag;", "()V", "fromJsonFile", "fromJsonStr", "str", "", "getJsonStr", "pack", "Lcom/google/protobuf/Any;", "bean", "unpack", "message", "expose_release"})
/* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/vmodelx/manager/keyvalue/value/common/RockerCalibrationStateConvert.class */
public final class RockerCalibrationStateConvert extends IAutelConverter<RockerCalibrationStateNtfyBean, RemoteControlMessage.RockerCalibrationStateNtfy> implements AutelProguardKeepTag {
    @Override // com.autel.drone.sdk.vmodelx.manager.keyvalue.converter.IAutelConverter
    @Nullable
    public String getJsonStr() {
        return new Gson().toJson(new RockerCalibrationStateNtfyBean(2, 8, 8, 2, 10));
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.autel.drone.sdk.vmodelx.manager.keyvalue.converter.IAutelConverter
    @Nullable
    /* renamed from: fromJsonStr */
    public RockerCalibrationStateNtfyBean fromJsonStr2(@NotNull String str) {
        return (RockerCalibrationStateNtfyBean) n0.a(str, "str", str, RockerCalibrationStateNtfyBean.class);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.autel.drone.sdk.vmodelx.manager.keyvalue.converter.IAutelConverter
    @Nullable
    public RockerCalibrationStateNtfyBean fromJsonFile() throws Throwable {
        Context sContext = SDKManager.Companion.get().getSContext();
        String simpleName = Reflection.getOrCreateKotlinClass(RockerCalibrationStateNtfyBean.class).getSimpleName();
        Intrinsics.checkNotNull(simpleName);
        String strA = b0.a(sContext, simpleName);
        if (strA == null) {
            return null;
        }
        return fromJsonStr2(strA);
    }

    @Override // com.autel.drone.sdk.vmodelx.manager.keyvalue.converter.IAutelConverter
    @Nullable
    public Any pack(@NotNull RockerCalibrationStateNtfyBean rockerCalibrationStateNtfyBean) throws IllegalAccessException, UninitializedMessageException, NoSuchFieldException, SecurityException, IllegalArgumentException, InvocationTargetException {
        Intrinsics.checkNotNullParameter(rockerCalibrationStateNtfyBean, "bean");
        RemoteControlMessage.RockerCalibrationStateNtfy.Builder builderNewBuilder = RemoteControlMessage.RockerCalibrationStateNtfy.newBuilder();
        ReflectUtil.INSTANCE.evaluationToProto(rockerCalibrationStateNtfyBean, builderNewBuilder, rockerCalibrationStateNtfyBean.getClass(), builderNewBuilder.getClass());
        RemoteControlMessage.RockerCalibrationStateNtfy rockerCalibrationStateNtfyM9128build = builderNewBuilder.m9128build();
        if (rockerCalibrationStateNtfyM9128build == null) {
            return null;
        }
        return AnyUtil.INSTANCE.packMessage(rockerCalibrationStateNtfyM9128build);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.autel.drone.sdk.vmodelx.manager.keyvalue.converter.IAutelConverter
    @Nullable
    /* renamed from: unpack */
    public RockerCalibrationStateNtfyBean unpack2(@Nullable Any any) {
        RockerCalibrationStateNtfyBean rockerCalibrationStateNtfyBean;
        RemoteControlMessage.RockerCalibrationStateNtfy rockerCalibrationStateNtfyUnpackMessage = any == null ? null : ProtoAnyExtensionKt.unpackMessage(any, RemoteControlMessage.RockerCalibrationStateNtfy.class);
        if (rockerCalibrationStateNtfyUnpackMessage == null) {
            rockerCalibrationStateNtfyBean = null;
        } else {
            RockerCalibrationStateNtfyBean rockerCalibrationStateNtfyBean2 = new RockerCalibrationStateNtfyBean(0, 0, 0, 0, 0, 31, null);
            rockerCalibrationStateNtfyBean2.setRightStickStatus(rockerCalibrationStateNtfyUnpackMessage.getRightStickStatus());
            rockerCalibrationStateNtfyBean2.setLeftStickStatus(rockerCalibrationStateNtfyUnpackMessage.getLeftStickStatus());
            rockerCalibrationStateNtfyBean2.setRightThumbWheelStatus(rockerCalibrationStateNtfyUnpackMessage.getRightThumbWheelStatus());
            rockerCalibrationStateNtfyBean2.setLeftThumbWheelStatus(rockerCalibrationStateNtfyUnpackMessage.getLeftThumbWheelStatus());
            rockerCalibrationStateNtfyBean2.setMidValibFlag(rockerCalibrationStateNtfyUnpackMessage.getMidValibFlag());
            rockerCalibrationStateNtfyBean = rockerCalibrationStateNtfyBean2;
        }
        return rockerCalibrationStateNtfyBean;
    }
}
