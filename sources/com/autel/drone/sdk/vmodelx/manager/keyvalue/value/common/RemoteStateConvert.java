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
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.remotecontrol.bean.RCStateNtfyBean;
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

@Metadata(mv = {1, 5, 1}, k = 1, xi = 48, d1 = {"��(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018��2\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u00012\u00020\u0004B\u0005¢\u0006\u0002\u0010\u0005J\n\u0010\u0006\u001a\u0004\u0018\u00010\u0002H\u0016J\u0012\u0010\u0007\u001a\u0004\u0018\u00010\u00022\u0006\u0010\b\u001a\u00020\tH\u0016J\n\u0010\n\u001a\u0004\u0018\u00010\tH\u0016J\u0012\u0010\u000b\u001a\u0004\u0018\u00010\f2\u0006\u0010\r\u001a\u00020\u0002H\u0016J\u0014\u0010\u000e\u001a\u0004\u0018\u00010\u00022\b\u0010\u000f\u001a\u0004\u0018\u00010\fH\u0016¨\u0006\u0010"}, d2 = {"Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/common/RemoteStateConvert;", "Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/converter/IAutelConverter;", "Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/remotecontrol/bean/RCStateNtfyBean;", "Lautel/protocol/RemoteControlMessage$RCStateNtfy;", "Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/AutelProguardKeepTag;", "()V", "fromJsonFile", "fromJsonStr", "str", "", "getJsonStr", "pack", "Lcom/google/protobuf/Any;", "bean", "unpack", "message", "expose_release"})
/* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/vmodelx/manager/keyvalue/value/common/RemoteStateConvert.class */
public final class RemoteStateConvert extends IAutelConverter<RCStateNtfyBean, RemoteControlMessage.RCStateNtfy> implements AutelProguardKeepTag {
    @Override // com.autel.drone.sdk.vmodelx.manager.keyvalue.converter.IAutelConverter
    @Nullable
    public String getJsonStr() {
        return new Gson().toJson(new RCStateNtfyBean(10, 10, 10, 10, 10, 10, 10));
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.autel.drone.sdk.vmodelx.manager.keyvalue.converter.IAutelConverter
    @Nullable
    /* renamed from: fromJsonStr */
    public RCStateNtfyBean fromJsonStr2(@NotNull String str) {
        return (RCStateNtfyBean) n0.a(str, "str", str, RCStateNtfyBean.class);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.autel.drone.sdk.vmodelx.manager.keyvalue.converter.IAutelConverter
    @Nullable
    public RCStateNtfyBean fromJsonFile() throws Throwable {
        Context sContext = SDKManager.Companion.get().getSContext();
        String simpleName = Reflection.getOrCreateKotlinClass(RCStateNtfyBean.class).getSimpleName();
        Intrinsics.checkNotNull(simpleName);
        String strA = b0.a(sContext, simpleName);
        if (strA == null) {
            return null;
        }
        return fromJsonStr2(strA);
    }

    @Override // com.autel.drone.sdk.vmodelx.manager.keyvalue.converter.IAutelConverter
    @Nullable
    public Any pack(@NotNull RCStateNtfyBean rCStateNtfyBean) throws IllegalAccessException, UninitializedMessageException, NoSuchFieldException, SecurityException, IllegalArgumentException, InvocationTargetException {
        Intrinsics.checkNotNullParameter(rCStateNtfyBean, "bean");
        RemoteControlMessage.RCStateNtfy.Builder builderNewBuilder = RemoteControlMessage.RCStateNtfy.newBuilder();
        ReflectUtil.INSTANCE.evaluationToProto(rCStateNtfyBean, builderNewBuilder, rCStateNtfyBean.getClass(), builderNewBuilder.getClass());
        RemoteControlMessage.RCStateNtfy rCStateNtfyM9081build = builderNewBuilder.m9081build();
        if (rCStateNtfyM9081build == null) {
            return null;
        }
        return AnyUtil.INSTANCE.packMessage(rCStateNtfyM9081build);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.autel.drone.sdk.vmodelx.manager.keyvalue.converter.IAutelConverter
    @Nullable
    /* renamed from: unpack */
    public RCStateNtfyBean unpack2(@Nullable Any any) {
        RCStateNtfyBean rCStateNtfyBean;
        RemoteControlMessage.RCStateNtfy rCStateNtfyUnpackMessage = any == null ? null : ProtoAnyExtensionKt.unpackMessage(any, RemoteControlMessage.RCStateNtfy.class);
        if (rCStateNtfyUnpackMessage == null) {
            rCStateNtfyBean = null;
        } else {
            RCStateNtfyBean rCStateNtfyBean2 = new RCStateNtfyBean(0, 0, 0, 0, 0, 0, 0, 127, null);
            rCStateNtfyBean2.setRcSignalQuality(rCStateNtfyUnpackMessage.getRcSignalQuality());
            rCStateNtfyBean2.setDspSignalQuality(rCStateNtfyUnpackMessage.getDspSignalQuality());
            rCStateNtfyBean2.setRemainPowerPercent(rCStateNtfyUnpackMessage.getRemainPowerPercent());
            rCStateNtfyBean2.setCalibrationState(rCStateNtfyUnpackMessage.getCalibrationState());
            rCStateNtfyBean2.setBatteryTemperature(rCStateNtfyUnpackMessage.getBatteryTemperature());
            rCStateNtfyBean2.setChargingVoltage(rCStateNtfyUnpackMessage.getChargingVoltage());
            rCStateNtfyBean2.setDroneNestMode(rCStateNtfyUnpackMessage.getIsDroneNestMode());
            rCStateNtfyBean = rCStateNtfyBean2;
        }
        return rCStateNtfyBean;
    }
}
