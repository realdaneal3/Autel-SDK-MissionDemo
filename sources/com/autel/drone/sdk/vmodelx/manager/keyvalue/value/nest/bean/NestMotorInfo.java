package com.autel.drone.sdk.vmodelx.manager.keyvalue.value.nest.bean;

import autel.protocol.MessageTypeOuterClass;
import com.autel.base.proguard.r0;
import com.autel.drone.sdk.vmodelx.nest.entity.DoorStatusEnum;
import com.autel.drone.sdk.vmodelx.nest.entity.RodStatusEnum;
import io.netty.buffer.AbstractByteBufAllocator;
import io.netty.channel.internal.ChannelUtils;
import io.netty.handler.codec.compression.Lz4Constants;
import io.netty.util.internal.shaded.org.jctools.util.Pow2;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv = {1, 5, 1}, k = 1, xi = 48, d1 = {"��-\n\u0002\u0018\u0002\n\u0002\u0010��\n��\n\u0002\u0018\u0002\n��\n\u0002\u0010\b\n��\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0003\b\u009b\u0001\n\u0002\u0010\u000e\n��\b\u0086\b\u0018��2\u00020\u0001B÷\u0002\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007\u0012\b\b\u0002\u0010\b\u001a\u00020\u0003\u0012\b\b\u0002\u0010\t\u001a\u00020\u0005\u0012\b\b\u0002\u0010\n\u001a\u00020\u0007\u0012\b\b\u0002\u0010\u000b\u001a\u00020\f\u0012\b\b\u0002\u0010\r\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u000e\u001a\u00020\u0007\u0012\b\b\u0002\u0010\u000f\u001a\u00020\f\u0012\b\b\u0002\u0010\u0010\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0011\u001a\u00020\u0007\u0012\b\b\u0002\u0010\u0012\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0013\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0014\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0015\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0016\u001a\u00020\f\u0012\b\b\u0002\u0010\u0017\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0018\u001a\u00020\u0007\u0012\b\b\u0002\u0010\u0019\u001a\u00020\u0007\u0012\b\b\u0002\u0010\u001a\u001a\u00020\u0007\u0012\b\b\u0002\u0010\u001b\u001a\u00020\u0007\u0012\b\b\u0002\u0010\u001c\u001a\u00020\u0007\u0012\b\b\u0002\u0010\u001d\u001a\u00020\u0007\u0012\b\b\u0002\u0010\u001e\u001a\u00020\u0007\u0012\b\b\u0002\u0010\u001f\u001a\u00020\u0007\u0012\b\b\u0002\u0010 \u001a\u00020\u0007\u0012\b\b\u0002\u0010!\u001a\u00020\u0007\u0012\b\b\u0002\u0010\"\u001a\u00020\u0007\u0012\b\b\u0002\u0010#\u001a\u00020\u0007\u0012\b\b\u0002\u0010$\u001a\u00020\u0007\u0012\b\b\u0002\u0010%\u001a\u00020\u0007\u0012\b\b\u0002\u0010&\u001a\u00020\u0007\u0012\b\b\u0002\u0010'\u001a\u00020\u0007\u0012\b\b\u0002\u0010(\u001a\u00020\u0007\u0012\b\b\u0002\u0010)\u001a\u00020\u0007\u0012\b\b\u0002\u0010*\u001a\u00020\u0007¢\u0006\u0002\u0010+J\t\u0010~\u001a\u00020\u0003HÆ\u0003J\t\u0010\u007f\u001a\u00020\fHÆ\u0003J\n\u0010\u0080\u0001\u001a\u00020\u0005HÆ\u0003J\n\u0010\u0081\u0001\u001a\u00020\u0007HÆ\u0003J\n\u0010\u0082\u0001\u001a\u00020\u0005HÆ\u0003J\n\u0010\u0083\u0001\u001a\u00020\u0005HÆ\u0003J\n\u0010\u0084\u0001\u001a\u00020\u0005HÆ\u0003J\n\u0010\u0085\u0001\u001a\u00020\u0005HÆ\u0003J\n\u0010\u0086\u0001\u001a\u00020\fHÆ\u0003J\n\u0010\u0087\u0001\u001a\u00020\u0005HÆ\u0003J\n\u0010\u0088\u0001\u001a\u00020\u0007HÆ\u0003J\n\u0010\u0089\u0001\u001a\u00020\u0005HÆ\u0003J\n\u0010\u008a\u0001\u001a\u00020\u0007HÆ\u0003J\n\u0010\u008b\u0001\u001a\u00020\u0007HÆ\u0003J\n\u0010\u008c\u0001\u001a\u00020\u0007HÆ\u0003J\n\u0010\u008d\u0001\u001a\u00020\u0007HÆ\u0003J\n\u0010\u008e\u0001\u001a\u00020\u0007HÆ\u0003J\n\u0010\u008f\u0001\u001a\u00020\u0007HÆ\u0003J\n\u0010\u0090\u0001\u001a\u00020\u0007HÆ\u0003J\n\u0010\u0091\u0001\u001a\u00020\u0007HÆ\u0003J\n\u0010\u0092\u0001\u001a\u00020\u0007HÆ\u0003J\n\u0010\u0093\u0001\u001a\u00020\u0007HÆ\u0003J\n\u0010\u0094\u0001\u001a\u00020\u0007HÆ\u0003J\n\u0010\u0095\u0001\u001a\u00020\u0007HÆ\u0003J\n\u0010\u0096\u0001\u001a\u00020\u0007HÆ\u0003J\n\u0010\u0097\u0001\u001a\u00020\u0007HÆ\u0003J\n\u0010\u0098\u0001\u001a\u00020\u0007HÆ\u0003J\n\u0010\u0099\u0001\u001a\u00020\u0007HÆ\u0003J\n\u0010\u009a\u0001\u001a\u00020\u0007HÆ\u0003J\n\u0010\u009b\u0001\u001a\u00020\u0007HÆ\u0003J\n\u0010\u009c\u0001\u001a\u00020\u0007HÆ\u0003J\n\u0010\u009d\u0001\u001a\u00020\u0003HÆ\u0003J\n\u0010\u009e\u0001\u001a\u00020\u0005HÆ\u0003J\n\u0010\u009f\u0001\u001a\u00020\u0007HÆ\u0003J\n\u0010 \u0001\u001a\u00020\fHÆ\u0003J\n\u0010¡\u0001\u001a\u00020\u0005HÆ\u0003J\n\u0010¢\u0001\u001a\u00020\u0007HÆ\u0003Jü\u0002\u0010£\u0001\u001a\u00020��2\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\u00032\b\b\u0002\u0010\t\u001a\u00020\u00052\b\b\u0002\u0010\n\u001a\u00020\u00072\b\b\u0002\u0010\u000b\u001a\u00020\f2\b\b\u0002\u0010\r\u001a\u00020\u00052\b\b\u0002\u0010\u000e\u001a\u00020\u00072\b\b\u0002\u0010\u000f\u001a\u00020\f2\b\b\u0002\u0010\u0010\u001a\u00020\u00052\b\b\u0002\u0010\u0011\u001a\u00020\u00072\b\b\u0002\u0010\u0012\u001a\u00020\u00052\b\b\u0002\u0010\u0013\u001a\u00020\u00052\b\b\u0002\u0010\u0014\u001a\u00020\u00052\b\b\u0002\u0010\u0015\u001a\u00020\u00052\b\b\u0002\u0010\u0016\u001a\u00020\f2\b\b\u0002\u0010\u0017\u001a\u00020\u00052\b\b\u0002\u0010\u0018\u001a\u00020\u00072\b\b\u0002\u0010\u0019\u001a\u00020\u00072\b\b\u0002\u0010\u001a\u001a\u00020\u00072\b\b\u0002\u0010\u001b\u001a\u00020\u00072\b\b\u0002\u0010\u001c\u001a\u00020\u00072\b\b\u0002\u0010\u001d\u001a\u00020\u00072\b\b\u0002\u0010\u001e\u001a\u00020\u00072\b\b\u0002\u0010\u001f\u001a\u00020\u00072\b\b\u0002\u0010 \u001a\u00020\u00072\b\b\u0002\u0010!\u001a\u00020\u00072\b\b\u0002\u0010\"\u001a\u00020\u00072\b\b\u0002\u0010#\u001a\u00020\u00072\b\b\u0002\u0010$\u001a\u00020\u00072\b\b\u0002\u0010%\u001a\u00020\u00072\b\b\u0002\u0010&\u001a\u00020\u00072\b\b\u0002\u0010'\u001a\u00020\u00072\b\b\u0002\u0010(\u001a\u00020\u00072\b\b\u0002\u0010)\u001a\u00020\u00072\b\b\u0002\u0010*\u001a\u00020\u0007HÆ\u0001J\u0015\u0010¤\u0001\u001a\u00020\u00072\t\u0010¥\u0001\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\n\u0010¦\u0001\u001a\u00020\u0005HÖ\u0001J\n\u0010§\u0001\u001a\u00030¨\u0001H\u0016R\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\b,\u0010-\"\u0004\b.\u0010/R\u001a\u0010\u001e\u001a\u00020\u0007X\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\b0\u00101\"\u0004\b2\u00103R\u001a\u0010\u0006\u001a\u00020\u0007X\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\b4\u00101\"\u0004\b5\u00103R\u001a\u0010\u0015\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\b6\u0010-\"\u0004\b7\u0010/R\u001a\u0010\u001a\u001a\u00020\u0007X\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\b8\u00101\"\u0004\b9\u00103R\u001a\u0010\u001b\u001a\u00020\u0007X\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\b:\u00101\"\u0004\b;\u00103R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\b<\u0010=\"\u0004\b>\u0010?R\u001a\u0010\t\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\b@\u0010-\"\u0004\bA\u0010/R\u001a\u0010\n\u001a\u00020\u0007X\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\bB\u00101\"\u0004\bC\u00103R\u001a\u0010\u0019\u001a\u00020\u0007X\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\bD\u00101\"\u0004\bE\u00103R\u001a\u0010\u001c\u001a\u00020\u0007X\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\bF\u00101\"\u0004\bG\u00103R\u001a\u0010\u001d\u001a\u00020\u0007X\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\bH\u00101\"\u0004\bI\u00103R\u001a\u0010\b\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\bJ\u0010=\"\u0004\bK\u0010?R\u001a\u0010\r\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\bL\u0010-\"\u0004\bM\u0010/R\u001a\u0010\"\u001a\u00020\u0007X\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\bN\u00101\"\u0004\bO\u00103R\u001a\u0010\u000e\u001a\u00020\u0007X\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\bP\u00101\"\u0004\bQ\u00103R\u001a\u0010\u0013\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\bR\u0010-\"\u0004\bS\u0010/R\u001a\u0010\u001f\u001a\u00020\u0007X\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\bT\u00101\"\u0004\bU\u00103R\u001a\u0010 \u001a\u00020\u0007X\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\bV\u00101\"\u0004\bW\u00103R\u001a\u0010!\u001a\u00020\u0007X\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\bX\u00101\"\u0004\bY\u00103R\u001a\u0010\u000b\u001a\u00020\fX\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\bZ\u0010[\"\u0004\b\\\u0010]R\u001a\u0010\u0010\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\b^\u0010-\"\u0004\b_\u0010/R\u001a\u0010&\u001a\u00020\u0007X\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\b`\u00101\"\u0004\ba\u00103R\u001a\u0010\u0011\u001a\u00020\u0007X\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\bb\u00101\"\u0004\bc\u00103R\u001a\u0010\u0012\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\bd\u0010-\"\u0004\be\u0010/R\u001a\u0010#\u001a\u00020\u0007X\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\bf\u00101\"\u0004\bg\u00103R\u001a\u0010$\u001a\u00020\u0007X\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\bh\u00101\"\u0004\bi\u00103R\u001a\u0010%\u001a\u00020\u0007X\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\bj\u00101\"\u0004\bk\u00103R\u001a\u0010\u000f\u001a\u00020\fX\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\bl\u0010[\"\u0004\bm\u0010]R\u001a\u0010\u0017\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\bn\u0010-\"\u0004\bo\u0010/R\u001a\u0010*\u001a\u00020\u0007X\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\bp\u00101\"\u0004\bq\u00103R\u001a\u0010\u0018\u001a\u00020\u0007X\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\br\u00101\"\u0004\bs\u00103R\u001a\u0010\u0014\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\bt\u0010-\"\u0004\bu\u0010/R\u001a\u0010'\u001a\u00020\u0007X\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\bv\u00101\"\u0004\bw\u00103R\u001a\u0010(\u001a\u00020\u0007X\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\bx\u00101\"\u0004\by\u00103R\u001a\u0010)\u001a\u00020\u0007X\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\bz\u00101\"\u0004\b{\u00103R\u001a\u0010\u0016\u001a\u00020\fX\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\b|\u0010[\"\u0004\b}\u0010]¨\u0006©\u0001"}, d2 = {"Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/nest/bean/NestMotorInfo;", "", "cabinStatus", "Lcom/autel/drone/sdk/vmodelx/nest/entity/DoorStatusEnum;", "cabinAngle", "", "cabinLimit", "", "doorStatus", "doorAngle", "doorLimit", "xBarStatus", "Lcom/autel/drone/sdk/vmodelx/nest/entity/RodStatusEnum;", "xBarAngle", "xBarLimit", "yBarStatus", "yBarAngle", "yBarLimit", "yBarLimitCode", "xBarLimitCode", "zBarLimitCode", "cabinLimitCode", "zBarStatus", "zBarAngle", "zBarLimit", "doorPause", "cabinScram", "cabinStall", "doorScram", "doorStall", "cabinDefault", "xBarPause", "xBarScram", "xBarStall", "xBarDefault", "yBarPause", "yBarScram", "yBarStall", "yBarDefault", "zBarPause", "zBarScram", "zBarStall", "zBarDefault", "(Lcom/autel/drone/sdk/vmodelx/nest/entity/DoorStatusEnum;IZLcom/autel/drone/sdk/vmodelx/nest/entity/DoorStatusEnum;IZLcom/autel/drone/sdk/vmodelx/nest/entity/RodStatusEnum;IZLcom/autel/drone/sdk/vmodelx/nest/entity/RodStatusEnum;IZIIIILcom/autel/drone/sdk/vmodelx/nest/entity/RodStatusEnum;IZZZZZZZZZZZZZZZZZZZ)V", "getCabinAngle", "()I", "setCabinAngle", "(I)V", "getCabinDefault", "()Z", "setCabinDefault", "(Z)V", "getCabinLimit", "setCabinLimit", "getCabinLimitCode", "setCabinLimitCode", "getCabinScram", "setCabinScram", "getCabinStall", "setCabinStall", "getCabinStatus", "()Lcom/autel/drone/sdk/vmodelx/nest/entity/DoorStatusEnum;", "setCabinStatus", "(Lcom/autel/drone/sdk/vmodelx/nest/entity/DoorStatusEnum;)V", "getDoorAngle", "setDoorAngle", "getDoorLimit", "setDoorLimit", "getDoorPause", "setDoorPause", "getDoorScram", "setDoorScram", "getDoorStall", "setDoorStall", "getDoorStatus", "setDoorStatus", "getXBarAngle", "setXBarAngle", "getXBarDefault", "setXBarDefault", "getXBarLimit", "setXBarLimit", "getXBarLimitCode", "setXBarLimitCode", "getXBarPause", "setXBarPause", "getXBarScram", "setXBarScram", "getXBarStall", "setXBarStall", "getXBarStatus", "()Lcom/autel/drone/sdk/vmodelx/nest/entity/RodStatusEnum;", "setXBarStatus", "(Lcom/autel/drone/sdk/vmodelx/nest/entity/RodStatusEnum;)V", "getYBarAngle", "setYBarAngle", "getYBarDefault", "setYBarDefault", "getYBarLimit", "setYBarLimit", "getYBarLimitCode", "setYBarLimitCode", "getYBarPause", "setYBarPause", "getYBarScram", "setYBarScram", "getYBarStall", "setYBarStall", "getYBarStatus", "setYBarStatus", "getZBarAngle", "setZBarAngle", "getZBarDefault", "setZBarDefault", "getZBarLimit", "setZBarLimit", "getZBarLimitCode", "setZBarLimitCode", "getZBarPause", "setZBarPause", "getZBarScram", "setZBarScram", "getZBarStall", "setZBarStall", "getZBarStatus", "setZBarStatus", "component1", "component10", "component11", "component12", "component13", "component14", "component15", "component16", "component17", "component18", "component19", "component2", "component20", "component21", "component22", "component23", "component24", "component25", "component26", "component27", "component28", "component29", "component3", "component30", "component31", "component32", "component33", "component34", "component35", "component36", "component37", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "equals", "other", "hashCode", "toString", "", "expose_release"})
/* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/vmodelx/manager/keyvalue/value/nest/bean/NestMotorInfo.class */
public final class NestMotorInfo {

    @NotNull
    private DoorStatusEnum cabinStatus;
    private int cabinAngle;
    private boolean cabinLimit;

    @NotNull
    private DoorStatusEnum doorStatus;
    private int doorAngle;
    private boolean doorLimit;

    @NotNull
    private RodStatusEnum xBarStatus;
    private int xBarAngle;
    private boolean xBarLimit;

    @NotNull
    private RodStatusEnum yBarStatus;
    private int yBarAngle;
    private boolean yBarLimit;
    private int yBarLimitCode;
    private int xBarLimitCode;
    private int zBarLimitCode;
    private int cabinLimitCode;

    @NotNull
    private RodStatusEnum zBarStatus;
    private int zBarAngle;
    private boolean zBarLimit;
    private boolean doorPause;
    private boolean cabinScram;
    private boolean cabinStall;
    private boolean doorScram;
    private boolean doorStall;
    private boolean cabinDefault;
    private boolean xBarPause;
    private boolean xBarScram;
    private boolean xBarStall;
    private boolean xBarDefault;
    private boolean yBarPause;
    private boolean yBarScram;
    private boolean yBarStall;
    private boolean yBarDefault;
    private boolean zBarPause;
    private boolean zBarScram;
    private boolean zBarStall;
    private boolean zBarDefault;

    public NestMotorInfo(@NotNull DoorStatusEnum doorStatusEnum, int i, boolean z, @NotNull DoorStatusEnum doorStatusEnum2, int i2, boolean z2, @NotNull RodStatusEnum rodStatusEnum, int i3, boolean z3, @NotNull RodStatusEnum rodStatusEnum2, int i4, boolean z4, int i5, int i6, int i7, int i8, @NotNull RodStatusEnum rodStatusEnum3, int i9, boolean z5, boolean z6, boolean z7, boolean z8, boolean z9, boolean z10, boolean z11, boolean z12, boolean z13, boolean z14, boolean z15, boolean z16, boolean z17, boolean z18, boolean z19, boolean z20, boolean z21, boolean z22, boolean z23) {
        Intrinsics.checkNotNullParameter(doorStatusEnum, "cabinStatus");
        Intrinsics.checkNotNullParameter(doorStatusEnum2, "doorStatus");
        Intrinsics.checkNotNullParameter(rodStatusEnum, "xBarStatus");
        Intrinsics.checkNotNullParameter(rodStatusEnum2, "yBarStatus");
        Intrinsics.checkNotNullParameter(rodStatusEnum3, "zBarStatus");
        this.cabinStatus = doorStatusEnum;
        this.cabinAngle = i;
        this.cabinLimit = z;
        this.doorStatus = doorStatusEnum2;
        this.doorAngle = i2;
        this.doorLimit = z2;
        this.xBarStatus = rodStatusEnum;
        this.xBarAngle = i3;
        this.xBarLimit = z3;
        this.yBarStatus = rodStatusEnum2;
        this.yBarAngle = i4;
        this.yBarLimit = z4;
        this.yBarLimitCode = i5;
        this.xBarLimitCode = i6;
        this.zBarLimitCode = i7;
        this.cabinLimitCode = i8;
        this.zBarStatus = rodStatusEnum3;
        this.zBarAngle = i9;
        this.zBarLimit = z5;
        this.doorPause = z6;
        this.cabinScram = z7;
        this.cabinStall = z8;
        this.doorScram = z9;
        this.doorStall = z10;
        this.cabinDefault = z11;
        this.xBarPause = z12;
        this.xBarScram = z13;
        this.xBarStall = z14;
        this.xBarDefault = z15;
        this.yBarPause = z16;
        this.yBarScram = z17;
        this.yBarStall = z18;
        this.yBarDefault = z19;
        this.zBarPause = z20;
        this.zBarScram = z21;
        this.zBarStall = z22;
        this.zBarDefault = z23;
    }

    public /* synthetic */ NestMotorInfo(DoorStatusEnum doorStatusEnum, int i, boolean z, DoorStatusEnum doorStatusEnum2, int i2, boolean z2, RodStatusEnum rodStatusEnum, int i3, boolean z3, RodStatusEnum rodStatusEnum2, int i4, boolean z4, int i5, int i6, int i7, int i8, RodStatusEnum rodStatusEnum3, int i9, boolean z5, boolean z6, boolean z7, boolean z8, boolean z9, boolean z10, boolean z11, boolean z12, boolean z13, boolean z14, boolean z15, boolean z16, boolean z17, boolean z18, boolean z19, boolean z20, boolean z21, boolean z22, boolean z23, int i10, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? DoorStatusEnum.UNKNOWN : doorStatusEnum, (i10 & 2) != 0 ? 0 : i, (i10 & 4) != 0 ? false : z, (i10 & 8) != 0 ? DoorStatusEnum.UNKNOWN : doorStatusEnum2, (i10 & 16) != 0 ? 0 : i2, (i10 & 32) != 0 ? false : z2, (i10 & 64) != 0 ? RodStatusEnum.UNKNOWN : rodStatusEnum, (i10 & 128) != 0 ? 0 : i3, (i10 & 256) != 0 ? false : z3, (i10 & 512) != 0 ? RodStatusEnum.UNKNOWN : rodStatusEnum2, (i10 & 1024) != 0 ? 0 : i4, (i10 & 2048) != 0 ? false : z4, (i10 & ChannelUtils.MAX_BYTES_PER_GATHERING_WRITE_ATTEMPTED_LOW_THRESHOLD) != 0 ? 0 : i5, (i10 & 8192) != 0 ? 0 : i6, (i10 & 16384) != 0 ? 0 : i7, (i10 & 32768) != 0 ? 0 : i8, (i10 & 65536) != 0 ? RodStatusEnum.UNKNOWN : rodStatusEnum3, (i10 & MessageTypeOuterClass.MessageType.CAMERA_REBOOT_MSG_VALUE) != 0 ? 0 : i9, (i10 & 262144) != 0 ? false : z5, (i10 & MessageTypeOuterClass.MessageType.GIMBAL_HEART_BEAT_MSG_VALUE) != 0 ? false : z6, (i10 & 1048576) != 0 ? false : z7, (i10 & 2097152) != 0 ? false : z8, (i10 & AbstractByteBufAllocator.CALCULATE_THRESHOLD) != 0 ? false : z9, (i10 & 8388608) != 0 ? false : z10, (i10 & 16777216) != 0 ? false : z11, (i10 & Lz4Constants.MAX_BLOCK_SIZE) != 0 ? false : z12, (i10 & 67108864) != 0 ? false : z13, (i10 & 134217728) != 0 ? false : z14, (i10 & 268435456) != 0 ? false : z15, (i10 & 536870912) != 0 ? false : z16, (i10 & Pow2.MAX_POW2) != 0 ? false : z17, (i10 & Integer.MIN_VALUE) != 0 ? false : z18, (i11 & 1) != 0 ? false : z19, (i11 & 2) != 0 ? false : z20, (i11 & 4) != 0 ? false : z21, (i11 & 8) != 0 ? false : z22, (i11 & 16) != 0 ? false : z23);
    }

    public static /* synthetic */ NestMotorInfo copy$default(NestMotorInfo nestMotorInfo, DoorStatusEnum doorStatusEnum, int i, boolean z, DoorStatusEnum doorStatusEnum2, int i2, boolean z2, RodStatusEnum rodStatusEnum, int i3, boolean z3, RodStatusEnum rodStatusEnum2, int i4, boolean z4, int i5, int i6, int i7, int i8, RodStatusEnum rodStatusEnum3, int i9, boolean z5, boolean z6, boolean z7, boolean z8, boolean z9, boolean z10, boolean z11, boolean z12, boolean z13, boolean z14, boolean z15, boolean z16, boolean z17, boolean z18, boolean z19, boolean z20, boolean z21, boolean z22, boolean z23, int i10, int i11, Object obj) {
        if ((i10 & 1) != 0) {
            doorStatusEnum = nestMotorInfo.cabinStatus;
        }
        if ((i10 & 2) != 0) {
            i = nestMotorInfo.cabinAngle;
        }
        if ((i10 & 4) != 0) {
            z = nestMotorInfo.cabinLimit;
        }
        if ((i10 & 8) != 0) {
            doorStatusEnum2 = nestMotorInfo.doorStatus;
        }
        if ((i10 & 16) != 0) {
            i2 = nestMotorInfo.doorAngle;
        }
        if ((i10 & 32) != 0) {
            z2 = nestMotorInfo.doorLimit;
        }
        if ((i10 & 64) != 0) {
            rodStatusEnum = nestMotorInfo.xBarStatus;
        }
        if ((i10 & 128) != 0) {
            i3 = nestMotorInfo.xBarAngle;
        }
        if ((i10 & 256) != 0) {
            z3 = nestMotorInfo.xBarLimit;
        }
        if ((i10 & 512) != 0) {
            rodStatusEnum2 = nestMotorInfo.yBarStatus;
        }
        if ((i10 & 1024) != 0) {
            i4 = nestMotorInfo.yBarAngle;
        }
        if ((i10 & 2048) != 0) {
            z4 = nestMotorInfo.yBarLimit;
        }
        if ((i10 & ChannelUtils.MAX_BYTES_PER_GATHERING_WRITE_ATTEMPTED_LOW_THRESHOLD) != 0) {
            i5 = nestMotorInfo.yBarLimitCode;
        }
        if ((i10 & 8192) != 0) {
            i6 = nestMotorInfo.xBarLimitCode;
        }
        if ((i10 & 16384) != 0) {
            i7 = nestMotorInfo.zBarLimitCode;
        }
        if ((i10 & 32768) != 0) {
            i8 = nestMotorInfo.cabinLimitCode;
        }
        if ((i10 & 65536) != 0) {
            rodStatusEnum3 = nestMotorInfo.zBarStatus;
        }
        if ((i10 & MessageTypeOuterClass.MessageType.CAMERA_REBOOT_MSG_VALUE) != 0) {
            i9 = nestMotorInfo.zBarAngle;
        }
        if ((i10 & 262144) != 0) {
            z5 = nestMotorInfo.zBarLimit;
        }
        if ((i10 & MessageTypeOuterClass.MessageType.GIMBAL_HEART_BEAT_MSG_VALUE) != 0) {
            z6 = nestMotorInfo.doorPause;
        }
        if ((i10 & 1048576) != 0) {
            z7 = nestMotorInfo.cabinScram;
        }
        if ((i10 & 2097152) != 0) {
            z8 = nestMotorInfo.cabinStall;
        }
        if ((i10 & AbstractByteBufAllocator.CALCULATE_THRESHOLD) != 0) {
            z9 = nestMotorInfo.doorScram;
        }
        if ((i10 & 8388608) != 0) {
            z10 = nestMotorInfo.doorStall;
        }
        if ((i10 & 16777216) != 0) {
            z11 = nestMotorInfo.cabinDefault;
        }
        if ((i10 & Lz4Constants.MAX_BLOCK_SIZE) != 0) {
            z12 = nestMotorInfo.xBarPause;
        }
        if ((i10 & 67108864) != 0) {
            z13 = nestMotorInfo.xBarScram;
        }
        if ((i10 & 134217728) != 0) {
            z14 = nestMotorInfo.xBarStall;
        }
        if ((i10 & 268435456) != 0) {
            z15 = nestMotorInfo.xBarDefault;
        }
        if ((i10 & 536870912) != 0) {
            z16 = nestMotorInfo.yBarPause;
        }
        if ((i10 & Pow2.MAX_POW2) != 0) {
            z17 = nestMotorInfo.yBarScram;
        }
        if ((i10 & Integer.MIN_VALUE) != 0) {
            z18 = nestMotorInfo.yBarStall;
        }
        if ((i11 & 1) != 0) {
            z19 = nestMotorInfo.yBarDefault;
        }
        if ((i11 & 2) != 0) {
            z20 = nestMotorInfo.zBarPause;
        }
        if ((i11 & 4) != 0) {
            z21 = nestMotorInfo.zBarScram;
        }
        if ((i11 & 8) != 0) {
            z22 = nestMotorInfo.zBarStall;
        }
        if ((i11 & 16) != 0) {
            z23 = nestMotorInfo.zBarDefault;
        }
        return nestMotorInfo.copy(doorStatusEnum, i, z, doorStatusEnum2, i2, z2, rodStatusEnum, i3, z3, rodStatusEnum2, i4, z4, i5, i6, i7, i8, rodStatusEnum3, i9, z5, z6, z7, z8, z9, z10, z11, z12, z13, z14, z15, z16, z17, z18, z19, z20, z21, z22, z23);
    }

    public NestMotorInfo() {
        this(null, 0, false, null, 0, false, null, 0, false, null, 0, false, 0, 0, 0, 0, null, 0, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, -1, 31, null);
    }

    @NotNull
    public final DoorStatusEnum getCabinStatus() {
        return this.cabinStatus;
    }

    public final void setCabinStatus(@NotNull DoorStatusEnum doorStatusEnum) {
        Intrinsics.checkNotNullParameter(doorStatusEnum, "<set-?>");
        this.cabinStatus = doorStatusEnum;
    }

    public final int getCabinAngle() {
        return this.cabinAngle;
    }

    public final void setCabinAngle(int i) {
        this.cabinAngle = i;
    }

    public final boolean getCabinLimit() {
        return this.cabinLimit;
    }

    public final void setCabinLimit(boolean z) {
        this.cabinLimit = z;
    }

    @NotNull
    public final DoorStatusEnum getDoorStatus() {
        return this.doorStatus;
    }

    public final void setDoorStatus(@NotNull DoorStatusEnum doorStatusEnum) {
        Intrinsics.checkNotNullParameter(doorStatusEnum, "<set-?>");
        this.doorStatus = doorStatusEnum;
    }

    public final int getDoorAngle() {
        return this.doorAngle;
    }

    public final void setDoorAngle(int i) {
        this.doorAngle = i;
    }

    public final boolean getDoorLimit() {
        return this.doorLimit;
    }

    public final void setDoorLimit(boolean z) {
        this.doorLimit = z;
    }

    @NotNull
    public final RodStatusEnum getXBarStatus() {
        return this.xBarStatus;
    }

    public final void setXBarStatus(@NotNull RodStatusEnum rodStatusEnum) {
        Intrinsics.checkNotNullParameter(rodStatusEnum, "<set-?>");
        this.xBarStatus = rodStatusEnum;
    }

    public final int getXBarAngle() {
        return this.xBarAngle;
    }

    public final void setXBarAngle(int i) {
        this.xBarAngle = i;
    }

    public final boolean getXBarLimit() {
        return this.xBarLimit;
    }

    public final void setXBarLimit(boolean z) {
        this.xBarLimit = z;
    }

    @NotNull
    public final RodStatusEnum getYBarStatus() {
        return this.yBarStatus;
    }

    public final void setYBarStatus(@NotNull RodStatusEnum rodStatusEnum) {
        Intrinsics.checkNotNullParameter(rodStatusEnum, "<set-?>");
        this.yBarStatus = rodStatusEnum;
    }

    public final int getYBarAngle() {
        return this.yBarAngle;
    }

    public final void setYBarAngle(int i) {
        this.yBarAngle = i;
    }

    public final boolean getYBarLimit() {
        return this.yBarLimit;
    }

    public final void setYBarLimit(boolean z) {
        this.yBarLimit = z;
    }

    public final int getYBarLimitCode() {
        return this.yBarLimitCode;
    }

    public final void setYBarLimitCode(int i) {
        this.yBarLimitCode = i;
    }

    public final int getXBarLimitCode() {
        return this.xBarLimitCode;
    }

    public final void setXBarLimitCode(int i) {
        this.xBarLimitCode = i;
    }

    public final int getZBarLimitCode() {
        return this.zBarLimitCode;
    }

    public final void setZBarLimitCode(int i) {
        this.zBarLimitCode = i;
    }

    public final int getCabinLimitCode() {
        return this.cabinLimitCode;
    }

    public final void setCabinLimitCode(int i) {
        this.cabinLimitCode = i;
    }

    @NotNull
    public final RodStatusEnum getZBarStatus() {
        return this.zBarStatus;
    }

    public final void setZBarStatus(@NotNull RodStatusEnum rodStatusEnum) {
        Intrinsics.checkNotNullParameter(rodStatusEnum, "<set-?>");
        this.zBarStatus = rodStatusEnum;
    }

    public final int getZBarAngle() {
        return this.zBarAngle;
    }

    public final void setZBarAngle(int i) {
        this.zBarAngle = i;
    }

    public final boolean getZBarLimit() {
        return this.zBarLimit;
    }

    public final void setZBarLimit(boolean z) {
        this.zBarLimit = z;
    }

    public final boolean getDoorPause() {
        return this.doorPause;
    }

    public final void setDoorPause(boolean z) {
        this.doorPause = z;
    }

    public final boolean getCabinScram() {
        return this.cabinScram;
    }

    public final void setCabinScram(boolean z) {
        this.cabinScram = z;
    }

    public final boolean getCabinStall() {
        return this.cabinStall;
    }

    public final void setCabinStall(boolean z) {
        this.cabinStall = z;
    }

    public final boolean getDoorScram() {
        return this.doorScram;
    }

    public final void setDoorScram(boolean z) {
        this.doorScram = z;
    }

    public final boolean getDoorStall() {
        return this.doorStall;
    }

    public final void setDoorStall(boolean z) {
        this.doorStall = z;
    }

    public final boolean getCabinDefault() {
        return this.cabinDefault;
    }

    public final void setCabinDefault(boolean z) {
        this.cabinDefault = z;
    }

    public final boolean getXBarPause() {
        return this.xBarPause;
    }

    public final void setXBarPause(boolean z) {
        this.xBarPause = z;
    }

    public final boolean getXBarScram() {
        return this.xBarScram;
    }

    public final void setXBarScram(boolean z) {
        this.xBarScram = z;
    }

    public final boolean getXBarStall() {
        return this.xBarStall;
    }

    public final void setXBarStall(boolean z) {
        this.xBarStall = z;
    }

    public final boolean getXBarDefault() {
        return this.xBarDefault;
    }

    public final void setXBarDefault(boolean z) {
        this.xBarDefault = z;
    }

    public final boolean getYBarPause() {
        return this.yBarPause;
    }

    public final void setYBarPause(boolean z) {
        this.yBarPause = z;
    }

    public final boolean getYBarScram() {
        return this.yBarScram;
    }

    public final void setYBarScram(boolean z) {
        this.yBarScram = z;
    }

    public final boolean getYBarStall() {
        return this.yBarStall;
    }

    public final void setYBarStall(boolean z) {
        this.yBarStall = z;
    }

    public final boolean getYBarDefault() {
        return this.yBarDefault;
    }

    public final void setYBarDefault(boolean z) {
        this.yBarDefault = z;
    }

    public final boolean getZBarPause() {
        return this.zBarPause;
    }

    public final void setZBarPause(boolean z) {
        this.zBarPause = z;
    }

    public final boolean getZBarScram() {
        return this.zBarScram;
    }

    public final void setZBarScram(boolean z) {
        this.zBarScram = z;
    }

    public final boolean getZBarStall() {
        return this.zBarStall;
    }

    public final void setZBarStall(boolean z) {
        this.zBarStall = z;
    }

    public final boolean getZBarDefault() {
        return this.zBarDefault;
    }

    public final void setZBarDefault(boolean z) {
        this.zBarDefault = z;
    }

    @NotNull
    public String toString() {
        return "NestMotorDriverStatusBean(doorStatus=" + this.doorStatus + ", doorAngle=" + this.doorAngle + ", doorLimit=" + this.doorLimit + ", xBarStatus=" + this.xBarStatus + ", xBarAngle=" + this.xBarAngle + ", xBarLimit=" + this.xBarLimit + ", yBarStatus=" + this.yBarStatus + ", yBarAngle=" + this.yBarAngle + ", yBarLimit=" + this.yBarLimit + ", zBarStatus=" + this.zBarStatus + ", zBarAngle=" + this.zBarAngle + ", zBarLimit=" + this.zBarLimit + ", doorPause=" + this.doorPause + ", doorScram=" + this.doorScram + ", doorStall=" + this.doorStall + ", cabinDefault=" + this.cabinDefault + ", xBarPause=" + this.xBarPause + ", xBarScram=" + this.xBarScram + ", xBarStall=" + this.xBarStall + ", xBarDefault=" + this.xBarDefault + ", yBarPause=" + this.yBarPause + ", yBarScram=" + this.yBarScram + ", yBarStall=" + this.yBarStall + ", yBarDefault=" + this.yBarDefault + ", zBarPause=" + this.zBarPause + ", zBarScram=" + this.zBarScram + ", zBarStall=" + this.zBarStall + ", zBarDefault=" + this.zBarDefault + ")";
    }

    @NotNull
    public final DoorStatusEnum component1() {
        return this.cabinStatus;
    }

    public final int component2() {
        return this.cabinAngle;
    }

    public final boolean component3() {
        return this.cabinLimit;
    }

    @NotNull
    public final DoorStatusEnum component4() {
        return this.doorStatus;
    }

    public final int component5() {
        return this.doorAngle;
    }

    public final boolean component6() {
        return this.doorLimit;
    }

    @NotNull
    public final RodStatusEnum component7() {
        return this.xBarStatus;
    }

    public final int component8() {
        return this.xBarAngle;
    }

    public final boolean component9() {
        return this.xBarLimit;
    }

    @NotNull
    public final RodStatusEnum component10() {
        return this.yBarStatus;
    }

    public final int component11() {
        return this.yBarAngle;
    }

    public final boolean component12() {
        return this.yBarLimit;
    }

    public final int component13() {
        return this.yBarLimitCode;
    }

    public final int component14() {
        return this.xBarLimitCode;
    }

    public final int component15() {
        return this.zBarLimitCode;
    }

    public final int component16() {
        return this.cabinLimitCode;
    }

    @NotNull
    public final RodStatusEnum component17() {
        return this.zBarStatus;
    }

    public final int component18() {
        return this.zBarAngle;
    }

    public final boolean component19() {
        return this.zBarLimit;
    }

    public final boolean component20() {
        return this.doorPause;
    }

    public final boolean component21() {
        return this.cabinScram;
    }

    public final boolean component22() {
        return this.cabinStall;
    }

    public final boolean component23() {
        return this.doorScram;
    }

    public final boolean component24() {
        return this.doorStall;
    }

    public final boolean component25() {
        return this.cabinDefault;
    }

    public final boolean component26() {
        return this.xBarPause;
    }

    public final boolean component27() {
        return this.xBarScram;
    }

    public final boolean component28() {
        return this.xBarStall;
    }

    public final boolean component29() {
        return this.xBarDefault;
    }

    public final boolean component30() {
        return this.yBarPause;
    }

    public final boolean component31() {
        return this.yBarScram;
    }

    public final boolean component32() {
        return this.yBarStall;
    }

    public final boolean component33() {
        return this.yBarDefault;
    }

    public final boolean component34() {
        return this.zBarPause;
    }

    public final boolean component35() {
        return this.zBarScram;
    }

    public final boolean component36() {
        return this.zBarStall;
    }

    public final boolean component37() {
        return this.zBarDefault;
    }

    @NotNull
    public final NestMotorInfo copy(@NotNull DoorStatusEnum doorStatusEnum, int i, boolean z, @NotNull DoorStatusEnum doorStatusEnum2, int i2, boolean z2, @NotNull RodStatusEnum rodStatusEnum, int i3, boolean z3, @NotNull RodStatusEnum rodStatusEnum2, int i4, boolean z4, int i5, int i6, int i7, int i8, @NotNull RodStatusEnum rodStatusEnum3, int i9, boolean z5, boolean z6, boolean z7, boolean z8, boolean z9, boolean z10, boolean z11, boolean z12, boolean z13, boolean z14, boolean z15, boolean z16, boolean z17, boolean z18, boolean z19, boolean z20, boolean z21, boolean z22, boolean z23) {
        Intrinsics.checkNotNullParameter(doorStatusEnum, "cabinStatus");
        Intrinsics.checkNotNullParameter(doorStatusEnum2, "doorStatus");
        Intrinsics.checkNotNullParameter(rodStatusEnum, "xBarStatus");
        Intrinsics.checkNotNullParameter(rodStatusEnum2, "yBarStatus");
        Intrinsics.checkNotNullParameter(rodStatusEnum3, "zBarStatus");
        return new NestMotorInfo(doorStatusEnum, i, z, doorStatusEnum2, i2, z2, rodStatusEnum, i3, z3, rodStatusEnum2, i4, z4, i5, i6, i7, i8, rodStatusEnum3, i9, z5, z6, z7, z8, z9, z10, z11, z12, z13, z14, z15, z16, z17, z18, z19, z20, z21, z22, z23);
    }

    public int hashCode() {
        int iA = r0.a(this.cabinAngle, this.cabinStatus.hashCode() * 31, 31);
        boolean z = this.cabinLimit;
        int i = z ? 1 : 0;
        if (z) {
            i = 1;
        }
        int iA2 = r0.a(this.doorAngle, (this.doorStatus.hashCode() + ((iA + i) * 31)) * 31, 31);
        boolean z2 = this.doorLimit;
        int i2 = z2 ? 1 : 0;
        if (z2) {
            i2 = 1;
        }
        int iA3 = r0.a(this.xBarAngle, (this.xBarStatus.hashCode() + ((iA2 + i2) * 31)) * 31, 31);
        boolean z3 = this.xBarLimit;
        int i3 = z3 ? 1 : 0;
        if (z3) {
            i3 = 1;
        }
        int iA4 = r0.a(this.yBarAngle, (this.yBarStatus.hashCode() + ((iA3 + i3) * 31)) * 31, 31);
        boolean z4 = this.yBarLimit;
        int i4 = z4 ? 1 : 0;
        if (z4) {
            i4 = 1;
        }
        int iA5 = r0.a(this.zBarAngle, (this.zBarStatus.hashCode() + r0.a(this.cabinLimitCode, r0.a(this.zBarLimitCode, r0.a(this.xBarLimitCode, r0.a(this.yBarLimitCode, (iA4 + i4) * 31, 31), 31), 31), 31)) * 31, 31);
        boolean z5 = this.zBarLimit;
        int i5 = z5 ? 1 : 0;
        if (z5) {
            i5 = 1;
        }
        int i6 = (iA5 + i5) * 31;
        boolean z6 = this.doorPause;
        int i7 = z6 ? 1 : 0;
        if (z6) {
            i7 = 1;
        }
        int i8 = (i6 + i7) * 31;
        boolean z7 = this.cabinScram;
        int i9 = z7 ? 1 : 0;
        if (z7) {
            i9 = 1;
        }
        int i10 = (i8 + i9) * 31;
        boolean z8 = this.cabinStall;
        int i11 = z8 ? 1 : 0;
        if (z8) {
            i11 = 1;
        }
        int i12 = (i10 + i11) * 31;
        boolean z9 = this.doorScram;
        int i13 = z9 ? 1 : 0;
        if (z9) {
            i13 = 1;
        }
        int i14 = (i12 + i13) * 31;
        boolean z10 = this.doorStall;
        int i15 = z10 ? 1 : 0;
        if (z10) {
            i15 = 1;
        }
        int i16 = (i14 + i15) * 31;
        boolean z11 = this.cabinDefault;
        int i17 = z11 ? 1 : 0;
        if (z11) {
            i17 = 1;
        }
        int i18 = (i16 + i17) * 31;
        boolean z12 = this.xBarPause;
        int i19 = z12 ? 1 : 0;
        if (z12) {
            i19 = 1;
        }
        int i20 = (i18 + i19) * 31;
        boolean z13 = this.xBarScram;
        int i21 = z13 ? 1 : 0;
        if (z13) {
            i21 = 1;
        }
        int i22 = (i20 + i21) * 31;
        boolean z14 = this.xBarStall;
        int i23 = z14 ? 1 : 0;
        if (z14) {
            i23 = 1;
        }
        int i24 = (i22 + i23) * 31;
        boolean z15 = this.xBarDefault;
        int i25 = z15 ? 1 : 0;
        if (z15) {
            i25 = 1;
        }
        int i26 = (i24 + i25) * 31;
        boolean z16 = this.yBarPause;
        int i27 = z16 ? 1 : 0;
        if (z16) {
            i27 = 1;
        }
        int i28 = (i26 + i27) * 31;
        boolean z17 = this.yBarScram;
        int i29 = z17 ? 1 : 0;
        if (z17) {
            i29 = 1;
        }
        int i30 = (i28 + i29) * 31;
        boolean z18 = this.yBarStall;
        int i31 = z18 ? 1 : 0;
        if (z18) {
            i31 = 1;
        }
        int i32 = (i30 + i31) * 31;
        boolean z19 = this.yBarDefault;
        int i33 = z19 ? 1 : 0;
        if (z19) {
            i33 = 1;
        }
        int i34 = (i32 + i33) * 31;
        boolean z20 = this.zBarPause;
        int i35 = z20 ? 1 : 0;
        if (z20) {
            i35 = 1;
        }
        int i36 = (i34 + i35) * 31;
        boolean z21 = this.zBarScram;
        int i37 = z21 ? 1 : 0;
        if (z21) {
            i37 = 1;
        }
        int i38 = (i36 + i37) * 31;
        boolean z22 = this.zBarStall;
        int i39 = z22 ? 1 : 0;
        if (z22) {
            i39 = 1;
        }
        int i40 = (i38 + i39) * 31;
        boolean z23 = this.zBarDefault;
        int i41 = z23 ? 1 : 0;
        if (z23) {
            i41 = 1;
        }
        return i40 + i41;
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof NestMotorInfo)) {
            return false;
        }
        NestMotorInfo nestMotorInfo = (NestMotorInfo) obj;
        return this.cabinStatus == nestMotorInfo.cabinStatus && this.cabinAngle == nestMotorInfo.cabinAngle && this.cabinLimit == nestMotorInfo.cabinLimit && this.doorStatus == nestMotorInfo.doorStatus && this.doorAngle == nestMotorInfo.doorAngle && this.doorLimit == nestMotorInfo.doorLimit && this.xBarStatus == nestMotorInfo.xBarStatus && this.xBarAngle == nestMotorInfo.xBarAngle && this.xBarLimit == nestMotorInfo.xBarLimit && this.yBarStatus == nestMotorInfo.yBarStatus && this.yBarAngle == nestMotorInfo.yBarAngle && this.yBarLimit == nestMotorInfo.yBarLimit && this.yBarLimitCode == nestMotorInfo.yBarLimitCode && this.xBarLimitCode == nestMotorInfo.xBarLimitCode && this.zBarLimitCode == nestMotorInfo.zBarLimitCode && this.cabinLimitCode == nestMotorInfo.cabinLimitCode && this.zBarStatus == nestMotorInfo.zBarStatus && this.zBarAngle == nestMotorInfo.zBarAngle && this.zBarLimit == nestMotorInfo.zBarLimit && this.doorPause == nestMotorInfo.doorPause && this.cabinScram == nestMotorInfo.cabinScram && this.cabinStall == nestMotorInfo.cabinStall && this.doorScram == nestMotorInfo.doorScram && this.doorStall == nestMotorInfo.doorStall && this.cabinDefault == nestMotorInfo.cabinDefault && this.xBarPause == nestMotorInfo.xBarPause && this.xBarScram == nestMotorInfo.xBarScram && this.xBarStall == nestMotorInfo.xBarStall && this.xBarDefault == nestMotorInfo.xBarDefault && this.yBarPause == nestMotorInfo.yBarPause && this.yBarScram == nestMotorInfo.yBarScram && this.yBarStall == nestMotorInfo.yBarStall && this.yBarDefault == nestMotorInfo.yBarDefault && this.zBarPause == nestMotorInfo.zBarPause && this.zBarScram == nestMotorInfo.zBarScram && this.zBarStall == nestMotorInfo.zBarStall && this.zBarDefault == nestMotorInfo.zBarDefault;
    }
}
