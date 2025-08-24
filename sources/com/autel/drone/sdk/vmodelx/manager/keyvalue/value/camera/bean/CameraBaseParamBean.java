package com.autel.drone.sdk.vmodelx.manager.keyvalue.value.camera.bean;

import autel.protocol.MessageTypeOuterClass;
import com.autel.base.proguard.r0;
import com.autel.drone.sdk.pbprotocol.interaction.annotation.ConvertIgnore;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.camera.enums.PhotoFormatEnum;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.camera.enums.ResistanceBlinkEnum;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.camera.enums.StorageTypeEnum;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.camera.enums.ThermalColorEnum;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.camera.enums.ThermalGainEnum;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.camera.enums.VideoCompressStandardEnum;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.camera.enums.VideoFormatEnum;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.camera.enums.VideoStandardEnum;
import io.netty.buffer.AbstractByteBufAllocator;
import io.netty.channel.internal.ChannelUtils;
import io.netty.handler.codec.compression.Lz4Constants;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv = {1, 5, 1}, k = 1, xi = 48, d1 = {"��\u009b\u0001\n\u0002\u0018\u0002\n\u0002\u0010��\n��\n\u0002\u0018\u0002\n��\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n��\n\u0002\u0010\u000b\n��\n\u0002\u0018\u0002\n��\n\u0002\u0018\u0002\n��\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n��\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n��\n\u0002\u0018\u0002\n��\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n��\n\u0002\u0018\u0002\n��\n\u0002\u0018\u0002\n��\n\u0002\u0018\u0002\n��\n\u0002\u0018\u0002\n��\n\u0002\u0018\u0002\n��\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n��\n\u0002\u0018\u0002\n\u0003\b\u0085\u0001\n\u0002\u0010\u000e\n��\b\u0086\b\u0018��2\u00020\u0001B³\u0002\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\b\b\u0002\u0010\t\u001a\u00020\n\u0012\b\b\u0002\u0010\u000b\u001a\u00020\f\u0012\b\b\u0002\u0010\r\u001a\u00020\u000e\u0012\b\b\u0002\u0010\u000f\u001a\u00020\u0010\u0012\b\b\u0002\u0010\u0011\u001a\u00020\u0010\u0012\b\b\u0002\u0010\u0012\u001a\u00020\u0010\u0012\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u0014\u0012\b\b\u0002\u0010\u0015\u001a\u00020\u0016\u0012\b\b\u0002\u0010\u0017\u001a\u00020\n\u0012\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u0019\u0012\b\b\u0002\u0010\u001a\u001a\u00020\u001b\u0012\n\b\u0002\u0010\u001c\u001a\u0004\u0018\u00010\u001d\u0012\b\b\u0002\u0010\u001e\u001a\u00020\n\u0012\n\b\u0002\u0010\u001f\u001a\u0004\u0018\u00010 \u0012\b\b\u0002\u0010!\u001a\u00020\"\u0012\b\b\u0002\u0010#\u001a\u00020$\u0012\n\b\u0002\u0010%\u001a\u0004\u0018\u00010&\u0012\b\b\u0002\u0010'\u001a\u00020(\u0012\n\b\u0002\u0010)\u001a\u0004\u0018\u00010*\u0012\n\b\u0002\u0010+\u001a\u0004\u0018\u00010,\u0012\b\b\u0002\u0010-\u001a\u00020\n\u0012\b\b\u0002\u0010.\u001a\u00020/\u0012\n\b\u0002\u00100\u001a\u0004\u0018\u000101\u0012\b\b\u0002\u00102\u001a\u00020\u0010¢\u0006\u0002\u00103J\n\u0010\u0096\u0001\u001a\u00020\u0003HÆ\u0003J\n\u0010\u0097\u0001\u001a\u00020\u0010HÆ\u0003J\f\u0010\u0098\u0001\u001a\u0004\u0018\u00010\u0014HÆ\u0003J\n\u0010\u0099\u0001\u001a\u00020\u0016HÆ\u0003J\n\u0010\u009a\u0001\u001a\u00020\nHÆ\u0003J\f\u0010\u009b\u0001\u001a\u0004\u0018\u00010\u0019HÆ\u0003J\n\u0010\u009c\u0001\u001a\u00020\u001bHÆ\u0003J\f\u0010\u009d\u0001\u001a\u0004\u0018\u00010\u001dHÆ\u0003J\n\u0010\u009e\u0001\u001a\u00020\nHÆ\u0003J\f\u0010\u009f\u0001\u001a\u0004\u0018\u00010 HÆ\u0003J\n\u0010 \u0001\u001a\u00020\"HÆ\u0003J\f\u0010¡\u0001\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\n\u0010¢\u0001\u001a\u00020$HÆ\u0003J\f\u0010£\u0001\u001a\u0004\u0018\u00010&HÆ\u0003J\n\u0010¤\u0001\u001a\u00020(HÆ\u0003J\f\u0010¥\u0001\u001a\u0004\u0018\u00010*HÆ\u0003J\f\u0010¦\u0001\u001a\u0004\u0018\u00010,HÆ\u0003J\n\u0010§\u0001\u001a\u00020\nHÆ\u0003J\n\u0010¨\u0001\u001a\u00020/HÆ\u0003J\f\u0010©\u0001\u001a\u0004\u0018\u000101HÆ\u0003J\n\u0010ª\u0001\u001a\u00020\u0010HÆ\u0003J\f\u0010«\u0001\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\f\u0010¬\u0001\u001a\u0004\u0018\u00010\bHÆ\u0003J\n\u0010\u00ad\u0001\u001a\u00020\nHÆ\u0003J\n\u0010®\u0001\u001a\u00020\fHÆ\u0003J\n\u0010¯\u0001\u001a\u00020\u000eHÆ\u0003J\n\u0010°\u0001\u001a\u00020\u0010HÆ\u0003J\n\u0010±\u0001\u001a\u00020\u0010HÆ\u0003J¸\u0002\u0010²\u0001\u001a\u00020��2\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b2\b\b\u0002\u0010\t\u001a\u00020\n2\b\b\u0002\u0010\u000b\u001a\u00020\f2\b\b\u0002\u0010\r\u001a\u00020\u000e2\b\b\u0002\u0010\u000f\u001a\u00020\u00102\b\b\u0002\u0010\u0011\u001a\u00020\u00102\b\b\u0002\u0010\u0012\u001a\u00020\u00102\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u00142\b\b\u0002\u0010\u0015\u001a\u00020\u00162\b\b\u0002\u0010\u0017\u001a\u00020\n2\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u00192\b\b\u0002\u0010\u001a\u001a\u00020\u001b2\n\b\u0002\u0010\u001c\u001a\u0004\u0018\u00010\u001d2\b\b\u0002\u0010\u001e\u001a\u00020\n2\n\b\u0002\u0010\u001f\u001a\u0004\u0018\u00010 2\b\b\u0002\u0010!\u001a\u00020\"2\b\b\u0002\u0010#\u001a\u00020$2\n\b\u0002\u0010%\u001a\u0004\u0018\u00010&2\b\b\u0002\u0010'\u001a\u00020(2\n\b\u0002\u0010)\u001a\u0004\u0018\u00010*2\n\b\u0002\u0010+\u001a\u0004\u0018\u00010,2\b\b\u0002\u0010-\u001a\u00020\n2\b\b\u0002\u0010.\u001a\u00020/2\n\b\u0002\u00100\u001a\u0004\u0018\u0001012\b\b\u0002\u00102\u001a\u00020\u0010HÆ\u0001J\u0015\u0010³\u0001\u001a\u00020\n2\t\u0010´\u0001\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\n\u0010µ\u0001\u001a\u00020\u0010HÖ\u0001J\u000b\u0010¶\u0001\u001a\u00030·\u0001HÖ\u0001R\u001a\u0010\u001e\u001a\u00020\nX\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\b4\u00105\"\u0004\b6\u00107R\u001a\u0010\u0012\u001a\u00020\u0010X\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\b8\u00109\"\u0004\b:\u0010;R\u001a\u0010#\u001a\u00020$X\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\b<\u0010=\"\u0004\b>\u0010?R\u001a\u0010\u000f\u001a\u00020\u0010X\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\b@\u00109\"\u0004\bA\u0010;R\u001a\u0010'\u001a\u00020(X\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\bB\u0010C\"\u0004\bD\u0010ER\u001c\u0010\u001f\u001a\u0004\u0018\u00010 X\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\bF\u0010G\"\u0004\bH\u0010IR\u001a\u0010\u0017\u001a\u00020\nX\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\bJ\u00105\"\u0004\bK\u00107R\u001a\u0010\u001a\u001a\u00020\u001bX\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\bL\u0010M\"\u0004\bN\u0010OR\u001a\u0010\u0015\u001a\u00020\u0016X\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\bP\u0010Q\"\u0004\bR\u0010SR\u001c\u0010%\u001a\u0004\u0018\u00010&X\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\bT\u0010U\"\u0004\bV\u0010WR\u001a\u0010.\u001a\u00020/X\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\bX\u0010Y\"\u0004\bZ\u0010[R\u001a\u0010\t\u001a\u00020\nX\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\b\\\u00105\"\u0004\b]\u00107R\u001c\u0010\u001c\u001a\u0004\u0018\u00010\u001dX\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\b^\u0010_\"\u0004\b`\u0010aR\u001a\u0010\u0011\u001a\u00020\u0010X\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\bb\u00109\"\u0004\bc\u0010;R\u001c\u0010+\u001a\u0004\u0018\u00010,X\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\bd\u0010e\"\u0004\bf\u0010gR\u001c\u0010)\u001a\u0004\u0018\u00010*X\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\bh\u0010i\"\u0004\bj\u0010kR\u001c\u00100\u001a\u0004\u0018\u000101X\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\bl\u0010m\"\u0004\bn\u0010oR\u001a\u0010-\u001a\u00020\nX\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\bp\u00105\"\u0004\bq\u00107R\u001a\u00102\u001a\u00020\u0010X\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\br\u00109\"\u0004\bs\u0010;R\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\bt\u0010u\"\u0004\bv\u0010wR\u001a\u0010\u000b\u001a\u00020\fX\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\bx\u0010y\"\u0004\bz\u0010{R\u001c\u0010\u0013\u001a\u0004\u0018\u00010\u0014X\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\b|\u0010}\"\u0004\b~\u0010\u007fR\"\u0010\r\u001a\u00020\u000e8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n��\u001a\u0006\b\u0080\u0001\u0010\u0081\u0001\"\u0006\b\u0082\u0001\u0010\u0083\u0001R \u0010\u0018\u001a\u0004\u0018\u00010\u0019X\u0086\u000e¢\u0006\u0012\n��\u001a\u0006\b\u0084\u0001\u0010\u0085\u0001\"\u0006\b\u0086\u0001\u0010\u0087\u0001R\u001e\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u0010\n��\u001a\u0005\b\u0088\u0001\u0010u\"\u0005\b\u0089\u0001\u0010wR\u001e\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u0012\n��\u001a\u0006\b\u008a\u0001\u0010\u008b\u0001\"\u0006\b\u008c\u0001\u0010\u008d\u0001R\u001e\u0010!\u001a\u00020\"X\u0086\u000e¢\u0006\u0012\n��\u001a\u0006\b\u008e\u0001\u0010\u008f\u0001\"\u0006\b\u0090\u0001\u0010\u0091\u0001R \u0010\u0007\u001a\u0004\u0018\u00010\bX\u0086\u000e¢\u0006\u0012\n��\u001a\u0006\b\u0092\u0001\u0010\u0093\u0001\"\u0006\b\u0094\u0001\u0010\u0095\u0001¨\u0006¸\u0001"}, d2 = {"Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/camera/bean/CameraBaseParamBean;", "", "storageType", "Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/camera/enums/StorageTypeEnum;", "sdStatus", "Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/camera/bean/CardStatusBean;", "mmcStatus", "waterMark", "Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/camera/bean/WatermarkBean;", "hdrStatus", "", "picType", "Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/camera/enums/PhotoFormatEnum;", "resolution", "Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/camera/bean/PhotoResolutionEnum;", "burstCount", "", "interval", "aebCount", "pivStatus", "Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/camera/bean/CameraRecordPivInfoBean;", "fileFormat", "Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/camera/enums/VideoFormatEnum;", "enableSubtitle", "resolutionInfo", "Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/camera/bean/VideoResolutionBean;", "encoding", "Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/camera/enums/VideoCompressStandardEnum;", "imageStyleInfo", "Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/camera/bean/ImageStyleBean;", "aeLock", "dehazeInfo", "Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/camera/bean/DefogBean;", "videoStandard", "Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/camera/enums/VideoStandardEnum;", "antiFlicker", "Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/camera/enums/ResistanceBlinkEnum;", "focusInfo", "Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/camera/bean/FocusInfoBean;", "color", "Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/camera/enums/ThermalColorEnum;", "irImageModeInfo", "Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/camera/bean/ThermalImageBean;", "irEnhanceInfo", "Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/camera/bean/ThermalEnhanceBean;", "irNr", "gain", "Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/camera/enums/ThermalGainEnum;", "irIsoThermInfo", "Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/camera/bean/ThermalIsothermBean;", "irTempEmit", "(Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/camera/enums/StorageTypeEnum;Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/camera/bean/CardStatusBean;Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/camera/bean/CardStatusBean;Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/camera/bean/WatermarkBean;ZLcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/camera/enums/PhotoFormatEnum;Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/camera/bean/PhotoResolutionEnum;IIILcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/camera/bean/CameraRecordPivInfoBean;Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/camera/enums/VideoFormatEnum;ZLcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/camera/bean/VideoResolutionBean;Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/camera/enums/VideoCompressStandardEnum;Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/camera/bean/ImageStyleBean;ZLcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/camera/bean/DefogBean;Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/camera/enums/VideoStandardEnum;Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/camera/enums/ResistanceBlinkEnum;Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/camera/bean/FocusInfoBean;Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/camera/enums/ThermalColorEnum;Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/camera/bean/ThermalImageBean;Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/camera/bean/ThermalEnhanceBean;ZLcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/camera/enums/ThermalGainEnum;Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/camera/bean/ThermalIsothermBean;I)V", "getAeLock", "()Z", "setAeLock", "(Z)V", "getAebCount", "()I", "setAebCount", "(I)V", "getAntiFlicker", "()Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/camera/enums/ResistanceBlinkEnum;", "setAntiFlicker", "(Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/camera/enums/ResistanceBlinkEnum;)V", "getBurstCount", "setBurstCount", "getColor", "()Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/camera/enums/ThermalColorEnum;", "setColor", "(Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/camera/enums/ThermalColorEnum;)V", "getDehazeInfo", "()Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/camera/bean/DefogBean;", "setDehazeInfo", "(Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/camera/bean/DefogBean;)V", "getEnableSubtitle", "setEnableSubtitle", "getEncoding", "()Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/camera/enums/VideoCompressStandardEnum;", "setEncoding", "(Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/camera/enums/VideoCompressStandardEnum;)V", "getFileFormat", "()Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/camera/enums/VideoFormatEnum;", "setFileFormat", "(Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/camera/enums/VideoFormatEnum;)V", "getFocusInfo", "()Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/camera/bean/FocusInfoBean;", "setFocusInfo", "(Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/camera/bean/FocusInfoBean;)V", "getGain", "()Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/camera/enums/ThermalGainEnum;", "setGain", "(Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/camera/enums/ThermalGainEnum;)V", "getHdrStatus", "setHdrStatus", "getImageStyleInfo", "()Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/camera/bean/ImageStyleBean;", "setImageStyleInfo", "(Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/camera/bean/ImageStyleBean;)V", "getInterval", "setInterval", "getIrEnhanceInfo", "()Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/camera/bean/ThermalEnhanceBean;", "setIrEnhanceInfo", "(Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/camera/bean/ThermalEnhanceBean;)V", "getIrImageModeInfo", "()Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/camera/bean/ThermalImageBean;", "setIrImageModeInfo", "(Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/camera/bean/ThermalImageBean;)V", "getIrIsoThermInfo", "()Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/camera/bean/ThermalIsothermBean;", "setIrIsoThermInfo", "(Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/camera/bean/ThermalIsothermBean;)V", "getIrNr", "setIrNr", "getIrTempEmit", "setIrTempEmit", "getMmcStatus", "()Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/camera/bean/CardStatusBean;", "setMmcStatus", "(Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/camera/bean/CardStatusBean;)V", "getPicType", "()Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/camera/enums/PhotoFormatEnum;", "setPicType", "(Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/camera/enums/PhotoFormatEnum;)V", "getPivStatus", "()Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/camera/bean/CameraRecordPivInfoBean;", "setPivStatus", "(Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/camera/bean/CameraRecordPivInfoBean;)V", "getResolution", "()Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/camera/bean/PhotoResolutionEnum;", "setResolution", "(Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/camera/bean/PhotoResolutionEnum;)V", "getResolutionInfo", "()Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/camera/bean/VideoResolutionBean;", "setResolutionInfo", "(Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/camera/bean/VideoResolutionBean;)V", "getSdStatus", "setSdStatus", "getStorageType", "()Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/camera/enums/StorageTypeEnum;", "setStorageType", "(Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/camera/enums/StorageTypeEnum;)V", "getVideoStandard", "()Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/camera/enums/VideoStandardEnum;", "setVideoStandard", "(Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/camera/enums/VideoStandardEnum;)V", "getWaterMark", "()Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/camera/bean/WatermarkBean;", "setWaterMark", "(Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/camera/bean/WatermarkBean;)V", "component1", "component10", "component11", "component12", "component13", "component14", "component15", "component16", "component17", "component18", "component19", "component2", "component20", "component21", "component22", "component23", "component24", "component25", "component26", "component27", "component28", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "equals", "other", "hashCode", "toString", "", "expose_release"})
/* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/vmodelx/manager/keyvalue/value/camera/bean/CameraBaseParamBean.class */
public final class CameraBaseParamBean {

    @NotNull
    private StorageTypeEnum storageType;

    @Nullable
    private CardStatusBean sdStatus;

    @Nullable
    private CardStatusBean mmcStatus;

    @Nullable
    private WatermarkBean waterMark;
    private boolean hdrStatus;

    @NotNull
    private PhotoFormatEnum picType;

    @ConvertIgnore
    @NotNull
    private PhotoResolutionEnum resolution;
    private int burstCount;
    private int interval;
    private int aebCount;

    @Nullable
    private CameraRecordPivInfoBean pivStatus;

    @NotNull
    private VideoFormatEnum fileFormat;
    private boolean enableSubtitle;

    @Nullable
    private VideoResolutionBean resolutionInfo;

    @NotNull
    private VideoCompressStandardEnum encoding;

    @Nullable
    private ImageStyleBean imageStyleInfo;
    private boolean aeLock;

    @Nullable
    private DefogBean dehazeInfo;

    @NotNull
    private VideoStandardEnum videoStandard;

    @NotNull
    private ResistanceBlinkEnum antiFlicker;

    @Nullable
    private FocusInfoBean focusInfo;

    @NotNull
    private ThermalColorEnum color;

    @Nullable
    private ThermalImageBean irImageModeInfo;

    @Nullable
    private ThermalEnhanceBean irEnhanceInfo;
    private boolean irNr;

    @NotNull
    private ThermalGainEnum gain;

    @Nullable
    private ThermalIsothermBean irIsoThermInfo;
    private int irTempEmit;

    public CameraBaseParamBean(@NotNull StorageTypeEnum storageTypeEnum, @Nullable CardStatusBean cardStatusBean, @Nullable CardStatusBean cardStatusBean2, @Nullable WatermarkBean watermarkBean, boolean z, @NotNull PhotoFormatEnum photoFormatEnum, @NotNull PhotoResolutionEnum photoResolutionEnum, int i, int i2, int i3, @Nullable CameraRecordPivInfoBean cameraRecordPivInfoBean, @NotNull VideoFormatEnum videoFormatEnum, boolean z2, @Nullable VideoResolutionBean videoResolutionBean, @NotNull VideoCompressStandardEnum videoCompressStandardEnum, @Nullable ImageStyleBean imageStyleBean, boolean z3, @Nullable DefogBean defogBean, @NotNull VideoStandardEnum videoStandardEnum, @NotNull ResistanceBlinkEnum resistanceBlinkEnum, @Nullable FocusInfoBean focusInfoBean, @NotNull ThermalColorEnum thermalColorEnum, @Nullable ThermalImageBean thermalImageBean, @Nullable ThermalEnhanceBean thermalEnhanceBean, boolean z4, @NotNull ThermalGainEnum thermalGainEnum, @Nullable ThermalIsothermBean thermalIsothermBean, int i4) {
        Intrinsics.checkNotNullParameter(storageTypeEnum, "storageType");
        Intrinsics.checkNotNullParameter(photoFormatEnum, "picType");
        Intrinsics.checkNotNullParameter(photoResolutionEnum, "resolution");
        Intrinsics.checkNotNullParameter(videoFormatEnum, "fileFormat");
        Intrinsics.checkNotNullParameter(videoCompressStandardEnum, "encoding");
        Intrinsics.checkNotNullParameter(videoStandardEnum, "videoStandard");
        Intrinsics.checkNotNullParameter(resistanceBlinkEnum, "antiFlicker");
        Intrinsics.checkNotNullParameter(thermalColorEnum, "color");
        Intrinsics.checkNotNullParameter(thermalGainEnum, "gain");
        this.storageType = storageTypeEnum;
        this.sdStatus = cardStatusBean;
        this.mmcStatus = cardStatusBean2;
        this.waterMark = watermarkBean;
        this.hdrStatus = z;
        this.picType = photoFormatEnum;
        this.resolution = photoResolutionEnum;
        this.burstCount = i;
        this.interval = i2;
        this.aebCount = i3;
        this.pivStatus = cameraRecordPivInfoBean;
        this.fileFormat = videoFormatEnum;
        this.enableSubtitle = z2;
        this.resolutionInfo = videoResolutionBean;
        this.encoding = videoCompressStandardEnum;
        this.imageStyleInfo = imageStyleBean;
        this.aeLock = z3;
        this.dehazeInfo = defogBean;
        this.videoStandard = videoStandardEnum;
        this.antiFlicker = resistanceBlinkEnum;
        this.focusInfo = focusInfoBean;
        this.color = thermalColorEnum;
        this.irImageModeInfo = thermalImageBean;
        this.irEnhanceInfo = thermalEnhanceBean;
        this.irNr = z4;
        this.gain = thermalGainEnum;
        this.irIsoThermInfo = thermalIsothermBean;
        this.irTempEmit = i4;
    }

    public /* synthetic */ CameraBaseParamBean(StorageTypeEnum storageTypeEnum, CardStatusBean cardStatusBean, CardStatusBean cardStatusBean2, WatermarkBean watermarkBean, boolean z, PhotoFormatEnum photoFormatEnum, PhotoResolutionEnum photoResolutionEnum, int i, int i2, int i3, CameraRecordPivInfoBean cameraRecordPivInfoBean, VideoFormatEnum videoFormatEnum, boolean z2, VideoResolutionBean videoResolutionBean, VideoCompressStandardEnum videoCompressStandardEnum, ImageStyleBean imageStyleBean, boolean z3, DefogBean defogBean, VideoStandardEnum videoStandardEnum, ResistanceBlinkEnum resistanceBlinkEnum, FocusInfoBean focusInfoBean, ThermalColorEnum thermalColorEnum, ThermalImageBean thermalImageBean, ThermalEnhanceBean thermalEnhanceBean, boolean z4, ThermalGainEnum thermalGainEnum, ThermalIsothermBean thermalIsothermBean, int i4, int i5, DefaultConstructorMarker defaultConstructorMarker) {
        this((i5 & 1) != 0 ? StorageTypeEnum.UNKNOWN : storageTypeEnum, (i5 & 2) != 0 ? null : cardStatusBean, (i5 & 4) != 0 ? null : cardStatusBean2, (i5 & 8) != 0 ? null : watermarkBean, (i5 & 16) != 0 ? false : z, (i5 & 32) != 0 ? PhotoFormatEnum.UNKNOWN : photoFormatEnum, (i5 & 64) != 0 ? PhotoResolutionEnum.PR_UNKNOWN : photoResolutionEnum, (i5 & 128) != 0 ? 0 : i, (i5 & 256) != 0 ? 0 : i2, (i5 & 512) != 0 ? 0 : i3, (i5 & 1024) != 0 ? null : cameraRecordPivInfoBean, (i5 & 2048) != 0 ? VideoFormatEnum.UNKNOWN : videoFormatEnum, (i5 & ChannelUtils.MAX_BYTES_PER_GATHERING_WRITE_ATTEMPTED_LOW_THRESHOLD) != 0 ? false : z2, (i5 & 8192) != 0 ? null : videoResolutionBean, (i5 & 16384) != 0 ? VideoCompressStandardEnum.UNKNOWN : videoCompressStandardEnum, (i5 & 32768) != 0 ? null : imageStyleBean, (i5 & 65536) != 0 ? false : z3, (i5 & MessageTypeOuterClass.MessageType.CAMERA_REBOOT_MSG_VALUE) != 0 ? null : defogBean, (i5 & 262144) != 0 ? VideoStandardEnum.UNKNOWN : videoStandardEnum, (i5 & MessageTypeOuterClass.MessageType.GIMBAL_HEART_BEAT_MSG_VALUE) != 0 ? ResistanceBlinkEnum.UNKNOWN : resistanceBlinkEnum, (i5 & 1048576) != 0 ? null : focusInfoBean, (i5 & 2097152) != 0 ? ThermalColorEnum.UNKNOWN : thermalColorEnum, (i5 & AbstractByteBufAllocator.CALCULATE_THRESHOLD) != 0 ? null : thermalImageBean, (i5 & 8388608) != 0 ? null : thermalEnhanceBean, (i5 & 16777216) != 0 ? false : z4, (i5 & Lz4Constants.MAX_BLOCK_SIZE) != 0 ? ThermalGainEnum.UNKNOWN : thermalGainEnum, (i5 & 67108864) != 0 ? null : thermalIsothermBean, (i5 & 134217728) != 0 ? 0 : i4);
    }

    public static /* synthetic */ CameraBaseParamBean copy$default(CameraBaseParamBean cameraBaseParamBean, StorageTypeEnum storageTypeEnum, CardStatusBean cardStatusBean, CardStatusBean cardStatusBean2, WatermarkBean watermarkBean, boolean z, PhotoFormatEnum photoFormatEnum, PhotoResolutionEnum photoResolutionEnum, int i, int i2, int i3, CameraRecordPivInfoBean cameraRecordPivInfoBean, VideoFormatEnum videoFormatEnum, boolean z2, VideoResolutionBean videoResolutionBean, VideoCompressStandardEnum videoCompressStandardEnum, ImageStyleBean imageStyleBean, boolean z3, DefogBean defogBean, VideoStandardEnum videoStandardEnum, ResistanceBlinkEnum resistanceBlinkEnum, FocusInfoBean focusInfoBean, ThermalColorEnum thermalColorEnum, ThermalImageBean thermalImageBean, ThermalEnhanceBean thermalEnhanceBean, boolean z4, ThermalGainEnum thermalGainEnum, ThermalIsothermBean thermalIsothermBean, int i4, int i5, Object obj) {
        if ((i5 & 1) != 0) {
            storageTypeEnum = cameraBaseParamBean.storageType;
        }
        if ((i5 & 2) != 0) {
            cardStatusBean = cameraBaseParamBean.sdStatus;
        }
        if ((i5 & 4) != 0) {
            cardStatusBean2 = cameraBaseParamBean.mmcStatus;
        }
        if ((i5 & 8) != 0) {
            watermarkBean = cameraBaseParamBean.waterMark;
        }
        if ((i5 & 16) != 0) {
            z = cameraBaseParamBean.hdrStatus;
        }
        if ((i5 & 32) != 0) {
            photoFormatEnum = cameraBaseParamBean.picType;
        }
        if ((i5 & 64) != 0) {
            photoResolutionEnum = cameraBaseParamBean.resolution;
        }
        if ((i5 & 128) != 0) {
            i = cameraBaseParamBean.burstCount;
        }
        if ((i5 & 256) != 0) {
            i2 = cameraBaseParamBean.interval;
        }
        if ((i5 & 512) != 0) {
            i3 = cameraBaseParamBean.aebCount;
        }
        if ((i5 & 1024) != 0) {
            cameraRecordPivInfoBean = cameraBaseParamBean.pivStatus;
        }
        if ((i5 & 2048) != 0) {
            videoFormatEnum = cameraBaseParamBean.fileFormat;
        }
        if ((i5 & ChannelUtils.MAX_BYTES_PER_GATHERING_WRITE_ATTEMPTED_LOW_THRESHOLD) != 0) {
            z2 = cameraBaseParamBean.enableSubtitle;
        }
        if ((i5 & 8192) != 0) {
            videoResolutionBean = cameraBaseParamBean.resolutionInfo;
        }
        if ((i5 & 16384) != 0) {
            videoCompressStandardEnum = cameraBaseParamBean.encoding;
        }
        if ((i5 & 32768) != 0) {
            imageStyleBean = cameraBaseParamBean.imageStyleInfo;
        }
        if ((i5 & 65536) != 0) {
            z3 = cameraBaseParamBean.aeLock;
        }
        if ((i5 & MessageTypeOuterClass.MessageType.CAMERA_REBOOT_MSG_VALUE) != 0) {
            defogBean = cameraBaseParamBean.dehazeInfo;
        }
        if ((i5 & 262144) != 0) {
            videoStandardEnum = cameraBaseParamBean.videoStandard;
        }
        if ((i5 & MessageTypeOuterClass.MessageType.GIMBAL_HEART_BEAT_MSG_VALUE) != 0) {
            resistanceBlinkEnum = cameraBaseParamBean.antiFlicker;
        }
        if ((i5 & 1048576) != 0) {
            focusInfoBean = cameraBaseParamBean.focusInfo;
        }
        if ((i5 & 2097152) != 0) {
            thermalColorEnum = cameraBaseParamBean.color;
        }
        if ((i5 & AbstractByteBufAllocator.CALCULATE_THRESHOLD) != 0) {
            thermalImageBean = cameraBaseParamBean.irImageModeInfo;
        }
        if ((i5 & 8388608) != 0) {
            thermalEnhanceBean = cameraBaseParamBean.irEnhanceInfo;
        }
        if ((i5 & 16777216) != 0) {
            z4 = cameraBaseParamBean.irNr;
        }
        if ((i5 & Lz4Constants.MAX_BLOCK_SIZE) != 0) {
            thermalGainEnum = cameraBaseParamBean.gain;
        }
        if ((i5 & 67108864) != 0) {
            thermalIsothermBean = cameraBaseParamBean.irIsoThermInfo;
        }
        if ((i5 & 134217728) != 0) {
            i4 = cameraBaseParamBean.irTempEmit;
        }
        return cameraBaseParamBean.copy(storageTypeEnum, cardStatusBean, cardStatusBean2, watermarkBean, z, photoFormatEnum, photoResolutionEnum, i, i2, i3, cameraRecordPivInfoBean, videoFormatEnum, z2, videoResolutionBean, videoCompressStandardEnum, imageStyleBean, z3, defogBean, videoStandardEnum, resistanceBlinkEnum, focusInfoBean, thermalColorEnum, thermalImageBean, thermalEnhanceBean, z4, thermalGainEnum, thermalIsothermBean, i4);
    }

    public CameraBaseParamBean() {
        this(null, null, null, null, false, null, null, 0, 0, 0, null, null, false, null, null, null, false, null, null, null, null, null, null, null, false, null, null, 0, 268435455, null);
    }

    @NotNull
    public final StorageTypeEnum getStorageType() {
        return this.storageType;
    }

    public final void setStorageType(@NotNull StorageTypeEnum storageTypeEnum) {
        Intrinsics.checkNotNullParameter(storageTypeEnum, "<set-?>");
        this.storageType = storageTypeEnum;
    }

    @Nullable
    public final CardStatusBean getSdStatus() {
        return this.sdStatus;
    }

    public final void setSdStatus(@Nullable CardStatusBean cardStatusBean) {
        this.sdStatus = cardStatusBean;
    }

    @Nullable
    public final CardStatusBean getMmcStatus() {
        return this.mmcStatus;
    }

    public final void setMmcStatus(@Nullable CardStatusBean cardStatusBean) {
        this.mmcStatus = cardStatusBean;
    }

    @Nullable
    public final WatermarkBean getWaterMark() {
        return this.waterMark;
    }

    public final void setWaterMark(@Nullable WatermarkBean watermarkBean) {
        this.waterMark = watermarkBean;
    }

    public final boolean getHdrStatus() {
        return this.hdrStatus;
    }

    public final void setHdrStatus(boolean z) {
        this.hdrStatus = z;
    }

    @NotNull
    public final PhotoFormatEnum getPicType() {
        return this.picType;
    }

    public final void setPicType(@NotNull PhotoFormatEnum photoFormatEnum) {
        Intrinsics.checkNotNullParameter(photoFormatEnum, "<set-?>");
        this.picType = photoFormatEnum;
    }

    @NotNull
    public final PhotoResolutionEnum getResolution() {
        return this.resolution;
    }

    public final void setResolution(@NotNull PhotoResolutionEnum photoResolutionEnum) {
        Intrinsics.checkNotNullParameter(photoResolutionEnum, "<set-?>");
        this.resolution = photoResolutionEnum;
    }

    public final int getBurstCount() {
        return this.burstCount;
    }

    public final void setBurstCount(int i) {
        this.burstCount = i;
    }

    public final int getInterval() {
        return this.interval;
    }

    public final void setInterval(int i) {
        this.interval = i;
    }

    public final int getAebCount() {
        return this.aebCount;
    }

    public final void setAebCount(int i) {
        this.aebCount = i;
    }

    @Nullable
    public final CameraRecordPivInfoBean getPivStatus() {
        return this.pivStatus;
    }

    public final void setPivStatus(@Nullable CameraRecordPivInfoBean cameraRecordPivInfoBean) {
        this.pivStatus = cameraRecordPivInfoBean;
    }

    @NotNull
    public final VideoFormatEnum getFileFormat() {
        return this.fileFormat;
    }

    public final void setFileFormat(@NotNull VideoFormatEnum videoFormatEnum) {
        Intrinsics.checkNotNullParameter(videoFormatEnum, "<set-?>");
        this.fileFormat = videoFormatEnum;
    }

    public final boolean getEnableSubtitle() {
        return this.enableSubtitle;
    }

    public final void setEnableSubtitle(boolean z) {
        this.enableSubtitle = z;
    }

    @Nullable
    public final VideoResolutionBean getResolutionInfo() {
        return this.resolutionInfo;
    }

    public final void setResolutionInfo(@Nullable VideoResolutionBean videoResolutionBean) {
        this.resolutionInfo = videoResolutionBean;
    }

    @NotNull
    public final VideoCompressStandardEnum getEncoding() {
        return this.encoding;
    }

    public final void setEncoding(@NotNull VideoCompressStandardEnum videoCompressStandardEnum) {
        Intrinsics.checkNotNullParameter(videoCompressStandardEnum, "<set-?>");
        this.encoding = videoCompressStandardEnum;
    }

    @Nullable
    public final ImageStyleBean getImageStyleInfo() {
        return this.imageStyleInfo;
    }

    public final void setImageStyleInfo(@Nullable ImageStyleBean imageStyleBean) {
        this.imageStyleInfo = imageStyleBean;
    }

    public final boolean getAeLock() {
        return this.aeLock;
    }

    public final void setAeLock(boolean z) {
        this.aeLock = z;
    }

    @Nullable
    public final DefogBean getDehazeInfo() {
        return this.dehazeInfo;
    }

    public final void setDehazeInfo(@Nullable DefogBean defogBean) {
        this.dehazeInfo = defogBean;
    }

    @NotNull
    public final VideoStandardEnum getVideoStandard() {
        return this.videoStandard;
    }

    public final void setVideoStandard(@NotNull VideoStandardEnum videoStandardEnum) {
        Intrinsics.checkNotNullParameter(videoStandardEnum, "<set-?>");
        this.videoStandard = videoStandardEnum;
    }

    @NotNull
    public final ResistanceBlinkEnum getAntiFlicker() {
        return this.antiFlicker;
    }

    public final void setAntiFlicker(@NotNull ResistanceBlinkEnum resistanceBlinkEnum) {
        Intrinsics.checkNotNullParameter(resistanceBlinkEnum, "<set-?>");
        this.antiFlicker = resistanceBlinkEnum;
    }

    @Nullable
    public final FocusInfoBean getFocusInfo() {
        return this.focusInfo;
    }

    public final void setFocusInfo(@Nullable FocusInfoBean focusInfoBean) {
        this.focusInfo = focusInfoBean;
    }

    @NotNull
    public final ThermalColorEnum getColor() {
        return this.color;
    }

    public final void setColor(@NotNull ThermalColorEnum thermalColorEnum) {
        Intrinsics.checkNotNullParameter(thermalColorEnum, "<set-?>");
        this.color = thermalColorEnum;
    }

    @Nullable
    public final ThermalImageBean getIrImageModeInfo() {
        return this.irImageModeInfo;
    }

    public final void setIrImageModeInfo(@Nullable ThermalImageBean thermalImageBean) {
        this.irImageModeInfo = thermalImageBean;
    }

    @Nullable
    public final ThermalEnhanceBean getIrEnhanceInfo() {
        return this.irEnhanceInfo;
    }

    public final void setIrEnhanceInfo(@Nullable ThermalEnhanceBean thermalEnhanceBean) {
        this.irEnhanceInfo = thermalEnhanceBean;
    }

    public final boolean getIrNr() {
        return this.irNr;
    }

    public final void setIrNr(boolean z) {
        this.irNr = z;
    }

    @NotNull
    public final ThermalGainEnum getGain() {
        return this.gain;
    }

    public final void setGain(@NotNull ThermalGainEnum thermalGainEnum) {
        Intrinsics.checkNotNullParameter(thermalGainEnum, "<set-?>");
        this.gain = thermalGainEnum;
    }

    @Nullable
    public final ThermalIsothermBean getIrIsoThermInfo() {
        return this.irIsoThermInfo;
    }

    public final void setIrIsoThermInfo(@Nullable ThermalIsothermBean thermalIsothermBean) {
        this.irIsoThermInfo = thermalIsothermBean;
    }

    public final int getIrTempEmit() {
        return this.irTempEmit;
    }

    public final void setIrTempEmit(int i) {
        this.irTempEmit = i;
    }

    @NotNull
    public final StorageTypeEnum component1() {
        return this.storageType;
    }

    @Nullable
    public final CardStatusBean component2() {
        return this.sdStatus;
    }

    @Nullable
    public final CardStatusBean component3() {
        return this.mmcStatus;
    }

    @Nullable
    public final WatermarkBean component4() {
        return this.waterMark;
    }

    public final boolean component5() {
        return this.hdrStatus;
    }

    @NotNull
    public final PhotoFormatEnum component6() {
        return this.picType;
    }

    @NotNull
    public final PhotoResolutionEnum component7() {
        return this.resolution;
    }

    public final int component8() {
        return this.burstCount;
    }

    public final int component9() {
        return this.interval;
    }

    public final int component10() {
        return this.aebCount;
    }

    @Nullable
    public final CameraRecordPivInfoBean component11() {
        return this.pivStatus;
    }

    @NotNull
    public final VideoFormatEnum component12() {
        return this.fileFormat;
    }

    public final boolean component13() {
        return this.enableSubtitle;
    }

    @Nullable
    public final VideoResolutionBean component14() {
        return this.resolutionInfo;
    }

    @NotNull
    public final VideoCompressStandardEnum component15() {
        return this.encoding;
    }

    @Nullable
    public final ImageStyleBean component16() {
        return this.imageStyleInfo;
    }

    public final boolean component17() {
        return this.aeLock;
    }

    @Nullable
    public final DefogBean component18() {
        return this.dehazeInfo;
    }

    @NotNull
    public final VideoStandardEnum component19() {
        return this.videoStandard;
    }

    @NotNull
    public final ResistanceBlinkEnum component20() {
        return this.antiFlicker;
    }

    @Nullable
    public final FocusInfoBean component21() {
        return this.focusInfo;
    }

    @NotNull
    public final ThermalColorEnum component22() {
        return this.color;
    }

    @Nullable
    public final ThermalImageBean component23() {
        return this.irImageModeInfo;
    }

    @Nullable
    public final ThermalEnhanceBean component24() {
        return this.irEnhanceInfo;
    }

    public final boolean component25() {
        return this.irNr;
    }

    @NotNull
    public final ThermalGainEnum component26() {
        return this.gain;
    }

    @Nullable
    public final ThermalIsothermBean component27() {
        return this.irIsoThermInfo;
    }

    public final int component28() {
        return this.irTempEmit;
    }

    @NotNull
    public final CameraBaseParamBean copy(@NotNull StorageTypeEnum storageTypeEnum, @Nullable CardStatusBean cardStatusBean, @Nullable CardStatusBean cardStatusBean2, @Nullable WatermarkBean watermarkBean, boolean z, @NotNull PhotoFormatEnum photoFormatEnum, @NotNull PhotoResolutionEnum photoResolutionEnum, int i, int i2, int i3, @Nullable CameraRecordPivInfoBean cameraRecordPivInfoBean, @NotNull VideoFormatEnum videoFormatEnum, boolean z2, @Nullable VideoResolutionBean videoResolutionBean, @NotNull VideoCompressStandardEnum videoCompressStandardEnum, @Nullable ImageStyleBean imageStyleBean, boolean z3, @Nullable DefogBean defogBean, @NotNull VideoStandardEnum videoStandardEnum, @NotNull ResistanceBlinkEnum resistanceBlinkEnum, @Nullable FocusInfoBean focusInfoBean, @NotNull ThermalColorEnum thermalColorEnum, @Nullable ThermalImageBean thermalImageBean, @Nullable ThermalEnhanceBean thermalEnhanceBean, boolean z4, @NotNull ThermalGainEnum thermalGainEnum, @Nullable ThermalIsothermBean thermalIsothermBean, int i4) {
        Intrinsics.checkNotNullParameter(storageTypeEnum, "storageType");
        Intrinsics.checkNotNullParameter(photoFormatEnum, "picType");
        Intrinsics.checkNotNullParameter(photoResolutionEnum, "resolution");
        Intrinsics.checkNotNullParameter(videoFormatEnum, "fileFormat");
        Intrinsics.checkNotNullParameter(videoCompressStandardEnum, "encoding");
        Intrinsics.checkNotNullParameter(videoStandardEnum, "videoStandard");
        Intrinsics.checkNotNullParameter(resistanceBlinkEnum, "antiFlicker");
        Intrinsics.checkNotNullParameter(thermalColorEnum, "color");
        Intrinsics.checkNotNullParameter(thermalGainEnum, "gain");
        return new CameraBaseParamBean(storageTypeEnum, cardStatusBean, cardStatusBean2, watermarkBean, z, photoFormatEnum, photoResolutionEnum, i, i2, i3, cameraRecordPivInfoBean, videoFormatEnum, z2, videoResolutionBean, videoCompressStandardEnum, imageStyleBean, z3, defogBean, videoStandardEnum, resistanceBlinkEnum, focusInfoBean, thermalColorEnum, thermalImageBean, thermalEnhanceBean, z4, thermalGainEnum, thermalIsothermBean, i4);
    }

    @NotNull
    public String toString() {
        return "CameraBaseParamBean(storageType=" + this.storageType + ", sdStatus=" + this.sdStatus + ", mmcStatus=" + this.mmcStatus + ", waterMark=" + this.waterMark + ", hdrStatus=" + this.hdrStatus + ", picType=" + this.picType + ", resolution=" + this.resolution + ", burstCount=" + this.burstCount + ", interval=" + this.interval + ", aebCount=" + this.aebCount + ", pivStatus=" + this.pivStatus + ", fileFormat=" + this.fileFormat + ", enableSubtitle=" + this.enableSubtitle + ", resolutionInfo=" + this.resolutionInfo + ", encoding=" + this.encoding + ", imageStyleInfo=" + this.imageStyleInfo + ", aeLock=" + this.aeLock + ", dehazeInfo=" + this.dehazeInfo + ", videoStandard=" + this.videoStandard + ", antiFlicker=" + this.antiFlicker + ", focusInfo=" + this.focusInfo + ", color=" + this.color + ", irImageModeInfo=" + this.irImageModeInfo + ", irEnhanceInfo=" + this.irEnhanceInfo + ", irNr=" + this.irNr + ", gain=" + this.gain + ", irIsoThermInfo=" + this.irIsoThermInfo + ", irTempEmit=" + this.irTempEmit + ")";
    }

    public int hashCode() {
        int iHashCode = this.storageType.hashCode() * 31;
        CardStatusBean cardStatusBean = this.sdStatus;
        int iHashCode2 = (iHashCode + (cardStatusBean == null ? 0 : cardStatusBean.hashCode())) * 31;
        CardStatusBean cardStatusBean2 = this.mmcStatus;
        int iHashCode3 = (iHashCode2 + (cardStatusBean2 == null ? 0 : cardStatusBean2.hashCode())) * 31;
        WatermarkBean watermarkBean = this.waterMark;
        int iHashCode4 = (iHashCode3 + (watermarkBean == null ? 0 : watermarkBean.hashCode())) * 31;
        boolean z = this.hdrStatus;
        int i = z ? 1 : 0;
        if (z) {
            i = 1;
        }
        int iA = r0.a(this.aebCount, r0.a(this.interval, r0.a(this.burstCount, (this.resolution.hashCode() + ((this.picType.hashCode() + ((iHashCode4 + i) * 31)) * 31)) * 31, 31), 31), 31);
        CameraRecordPivInfoBean cameraRecordPivInfoBean = this.pivStatus;
        int iHashCode5 = (this.fileFormat.hashCode() + ((iA + (cameraRecordPivInfoBean == null ? 0 : cameraRecordPivInfoBean.hashCode())) * 31)) * 31;
        boolean z2 = this.enableSubtitle;
        int i2 = z2 ? 1 : 0;
        if (z2) {
            i2 = 1;
        }
        int i3 = (iHashCode5 + i2) * 31;
        VideoResolutionBean videoResolutionBean = this.resolutionInfo;
        int iHashCode6 = (this.encoding.hashCode() + ((i3 + (videoResolutionBean == null ? 0 : videoResolutionBean.hashCode())) * 31)) * 31;
        ImageStyleBean imageStyleBean = this.imageStyleInfo;
        int iHashCode7 = (iHashCode6 + (imageStyleBean == null ? 0 : imageStyleBean.hashCode())) * 31;
        boolean z3 = this.aeLock;
        int i4 = z3 ? 1 : 0;
        if (z3) {
            i4 = 1;
        }
        int i5 = (iHashCode7 + i4) * 31;
        DefogBean defogBean = this.dehazeInfo;
        int iHashCode8 = (this.antiFlicker.hashCode() + ((this.videoStandard.hashCode() + ((i5 + (defogBean == null ? 0 : defogBean.hashCode())) * 31)) * 31)) * 31;
        FocusInfoBean focusInfoBean = this.focusInfo;
        int iHashCode9 = (this.color.hashCode() + ((iHashCode8 + (focusInfoBean == null ? 0 : focusInfoBean.hashCode())) * 31)) * 31;
        ThermalImageBean thermalImageBean = this.irImageModeInfo;
        int iHashCode10 = (iHashCode9 + (thermalImageBean == null ? 0 : thermalImageBean.hashCode())) * 31;
        ThermalEnhanceBean thermalEnhanceBean = this.irEnhanceInfo;
        int iHashCode11 = (iHashCode10 + (thermalEnhanceBean == null ? 0 : thermalEnhanceBean.hashCode())) * 31;
        boolean z4 = this.irNr;
        int i6 = z4 ? 1 : 0;
        if (z4) {
            i6 = 1;
        }
        int iHashCode12 = (this.gain.hashCode() + ((iHashCode11 + i6) * 31)) * 31;
        ThermalIsothermBean thermalIsothermBean = this.irIsoThermInfo;
        return Integer.hashCode(this.irTempEmit) + ((iHashCode12 + (thermalIsothermBean == null ? 0 : thermalIsothermBean.hashCode())) * 31);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof CameraBaseParamBean)) {
            return false;
        }
        CameraBaseParamBean cameraBaseParamBean = (CameraBaseParamBean) obj;
        return this.storageType == cameraBaseParamBean.storageType && Intrinsics.areEqual(this.sdStatus, cameraBaseParamBean.sdStatus) && Intrinsics.areEqual(this.mmcStatus, cameraBaseParamBean.mmcStatus) && Intrinsics.areEqual(this.waterMark, cameraBaseParamBean.waterMark) && this.hdrStatus == cameraBaseParamBean.hdrStatus && this.picType == cameraBaseParamBean.picType && this.resolution == cameraBaseParamBean.resolution && this.burstCount == cameraBaseParamBean.burstCount && this.interval == cameraBaseParamBean.interval && this.aebCount == cameraBaseParamBean.aebCount && Intrinsics.areEqual(this.pivStatus, cameraBaseParamBean.pivStatus) && this.fileFormat == cameraBaseParamBean.fileFormat && this.enableSubtitle == cameraBaseParamBean.enableSubtitle && Intrinsics.areEqual(this.resolutionInfo, cameraBaseParamBean.resolutionInfo) && this.encoding == cameraBaseParamBean.encoding && Intrinsics.areEqual(this.imageStyleInfo, cameraBaseParamBean.imageStyleInfo) && this.aeLock == cameraBaseParamBean.aeLock && Intrinsics.areEqual(this.dehazeInfo, cameraBaseParamBean.dehazeInfo) && this.videoStandard == cameraBaseParamBean.videoStandard && this.antiFlicker == cameraBaseParamBean.antiFlicker && Intrinsics.areEqual(this.focusInfo, cameraBaseParamBean.focusInfo) && this.color == cameraBaseParamBean.color && Intrinsics.areEqual(this.irImageModeInfo, cameraBaseParamBean.irImageModeInfo) && Intrinsics.areEqual(this.irEnhanceInfo, cameraBaseParamBean.irEnhanceInfo) && this.irNr == cameraBaseParamBean.irNr && this.gain == cameraBaseParamBean.gain && Intrinsics.areEqual(this.irIsoThermInfo, cameraBaseParamBean.irIsoThermInfo) && this.irTempEmit == cameraBaseParamBean.irTempEmit;
    }
}
