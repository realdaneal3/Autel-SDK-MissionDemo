package com.autel.drone.sdk.pbprotocol.interaction.msg;

import autel.protocol.AutelMessageOuterClass;
import autel.protocol.CommonHeadOuterClass;
import autel.protocol.DroneBaseParamModel;
import autel.protocol.MessageTypeOuterClass;
import com.autel.drone.sdk.pbprotocol.utils.AnyUtil;
import com.google.protobuf.Any;
import com.google.protobuf.UninitializedMessageException;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv = {1, 5, 1}, k = 1, xi = 48, d1 = {"��\u0084\u0001\n\u0002\u0018\u0002\n\u0002\u0010��\n��\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0010\t\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010%\n\u0002\u0010\u0012\n\u0002\b\u000e\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0010\u0002\n��\n\u0002\u0018\u0002\n��\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n��\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0016\u0018�� m2\u00020\u0001:\u0001mBU\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0006\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0003\u0012\b\b\u0002\u0010\b\u001a\u00020\u0003\u0012\b\b\u0002\u0010\t\u001a\u00020\u0003\u0012\b\b\u0002\u0010\n\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u000b\u001a\u00020\u0003¢\u0006\u0002\u0010\fJ\u0006\u0010R\u001a\u00020\u0003J\u0012\u0010S\u001a\u00020T2\n\b\u0002\u0010U\u001a\u0004\u0018\u00010VJ\b\u0010W\u001a\u00020XH\u0002J\u0012\u0010Y\u001a\u00020T2\n\b\u0002\u0010Z\u001a\u0004\u0018\u00010[J\u0014\u0010\\\u001a\u00020T2\f\u0010]\u001a\b\u0012\u0004\u0012\u00020_0^J\u0010\u0010`\u001a\u00020a2\u0006\u0010b\u001a\u00020_H\u0002J\u001e\u0010c\u001a\u00020T2\n\b\u0002\u0010Z\u001a\u0004\u0018\u00010[2\n\b\u0002\u0010d\u001a\u0004\u0018\u00010VJ\u0013\u0010e\u001a\u00020\u001b2\b\u0010f\u001a\u0004\u0018\u00010\u0001H\u0096\u0002J\b\u0010g\u001a\u00020\u0003H\u0016J\u0006\u0010h\u001a\u00020\u001bJ\u0006\u0010i\u001a\u00020\u001bJ\b\u0010j\u001a\u0004\u0018\u00010kJ\b\u0010l\u001a\u00020GH\u0016R\u001c\u0010\r\u001a\u0004\u0018\u00010\u000eX\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012R\u001a\u0010\n\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016R\u001a\u0010\u0017\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\b\u0018\u0010\u0014\"\u0004\b\u0019\u0010\u0016R\u001a\u0010\u001a\u001a\u00020\u001bX\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\b\u001c\u0010\u001d\"\u0004\b\u001e\u0010\u001fR\u001a\u0010\u0005\u001a\u00020\u0006X\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\b \u0010!\"\u0004\b\"\u0010#R\u001a\u0010$\u001a\u00020%X\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\b&\u0010'\"\u0004\b(\u0010)R\u001a\u0010\u0004\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\b*\u0010\u0014\"\u0004\b+\u0010\u0016R\u001c\u0010,\u001a\u0004\u0018\u00010-X\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\b.\u0010/\"\u0004\b0\u00101R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\b2\u0010\u0014\"\u0004\b3\u0010\u0016R\u001a\u0010\t\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\b4\u0010\u0014\"\u0004\b5\u0010\u0016R(\u00106\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u000208\u0018\u000107X\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\b9\u0010:\"\u0004\b;\u0010<R\u001a\u0010\b\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\b=\u0010\u0014\"\u0004\b>\u0010\u0016R\u001a\u0010\u000b\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\b?\u0010\u0014\"\u0004\b@\u0010\u0016R\u001a\u0010\u0007\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\bA\u0010\u0014\"\u0004\bB\u0010\u0016R\u001a\u0010C\u001a\u00020%X\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\bD\u0010'\"\u0004\bE\u0010)R\u001a\u0010F\u001a\u00020GX\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\bH\u0010I\"\u0004\bJ\u0010KR\u001a\u0010L\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\bM\u0010\u0014\"\u0004\bN\u0010\u0016R\u001a\u0010O\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\bP\u0010\u0014\"\u0004\bQ\u0010\u0016¨\u0006n"}, d2 = {"Lcom/autel/drone/sdk/pbprotocol/interaction/msg/BaseProtoMsg;", "", "msgType", "", "messageSequence", "headType", "Lcom/autel/drone/sdk/pbprotocol/interaction/msg/HeaderType;", "targetDeviceId", "sourceDeviceId", "parameterType", "componentId", "subComponentId", "(IILcom/autel/drone/sdk/pbprotocol/interaction/msg/HeaderType;IIIII)V", "autelMessage", "Lautel/protocol/AutelMessageOuterClass$AutelMessage;", "getAutelMessage", "()Lautel/protocol/AutelMessageOuterClass$AutelMessage;", "setAutelMessage", "(Lautel/protocol/AutelMessageOuterClass$AutelMessage;)V", "getComponentId", "()I", "setComponentId", "(I)V", "curPiece", "getCurPiece", "setCurPiece", "debug", "", "getDebug", "()Z", "setDebug", "(Z)V", "getHeadType", "()Lcom/autel/drone/sdk/pbprotocol/interaction/msg/HeaderType;", "setHeadType", "(Lcom/autel/drone/sdk/pbprotocol/interaction/msg/HeaderType;)V", "mGenerateTime", "", "getMGenerateTime", "()J", "setMGenerateTime", "(J)V", "getMessageSequence", "setMessageSequence", "msgMonitor", "Lcom/autel/drone/sdk/pbprotocol/interaction/msg/ProtoMsgSendMonitor;", "getMsgMonitor", "()Lcom/autel/drone/sdk/pbprotocol/interaction/msg/ProtoMsgSendMonitor;", "setMsgMonitor", "(Lcom/autel/drone/sdk/pbprotocol/interaction/msg/ProtoMsgSendMonitor;)V", "getMsgType", "setMsgType", "getParameterType", "setParameterType", "pieceMap", "", "", "getPieceMap", "()Ljava/util/Map;", "setPieceMap", "(Ljava/util/Map;)V", "getSourceDeviceId", "setSourceDeviceId", "getSubComponentId", "setSubComponentId", "getTargetDeviceId", "setTargetDeviceId", "timeStamp", "getTimeStamp", "setTimeStamp", "token", "", "getToken", "()Ljava/lang/String;", "setToken", "(Ljava/lang/String;)V", "totalPiece", "getTotalPiece", "setTotalPiece", "version", "getVersion", "setVersion", "ackType", "createAutelMessage", "", "data", "Lcom/google/protobuf/Any;", "createCommonHead", "Lautel/protocol/CommonHeadOuterClass$CommonHead;", "createGetAutelMessage", "dataType", "Lautel/protocol/DroneBaseParamModel$DroneParameterType;", "createListAutelMessage", "list", "", "Lcom/autel/drone/sdk/pbprotocol/interaction/msg/RequestMessage;", "createRequestMessage", "Lautel/protocol/DroneBaseParamModel$DroneParamsRequest;", "requestMessage", "createSetAutelMessage", "param", "equals", "other", "hashCode", "isReceiveAllPiece", "isRepeatLimit", "parsePieceData", "Lautel/protocol/AutelMessageOuterClass$RspMessage;", "toString", "Companion", "protocol_release"})
/* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/pbprotocol/interaction/msg/BaseProtoMsg.class */
public class BaseProtoMsg {

    @NotNull
    public static final Companion Companion = new Companion(null);

    @NotNull
    private static final BaseProtoMsg defaultHeartMsg;

    @NotNull
    private static final CommonHeadOuterClass.CommonHead defaultHeartHead;

    @NotNull
    private static final AutelMessageOuterClass.AutelMessage msg;
    private int msgType;
    private int messageSequence;

    @NotNull
    private HeaderType headType;
    private int targetDeviceId;
    private int sourceDeviceId;
    private int parameterType;
    private int componentId;
    private int subComponentId;
    private int version;
    private long timeStamp;

    @NotNull
    private String token;
    private int totalPiece;
    private int curPiece;

    @Nullable
    private Map<Integer, byte[]> pieceMap;

    @Nullable
    private transient ProtoMsgSendMonitor msgMonitor;
    private transient boolean debug;
    private transient long mGenerateTime;

    @Nullable
    private transient AutelMessageOuterClass.AutelMessage autelMessage;

    @Metadata(mv = {1, 5, 1}, k = 1, xi = 48, d1 = {"�� \n\u0002\u0018\u0002\n\u0002\u0010��\n\u0002\b\u0002\n\u0002\u0018\u0002\n��\n\u0002\u0018\u0002\n��\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018��2\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0006\u0010\t\u001a\u00020\u0006R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n��R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n��R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n��¨\u0006\n"}, d2 = {"Lcom/autel/drone/sdk/pbprotocol/interaction/msg/BaseProtoMsg$Companion;", "", "()V", "defaultHeartHead", "Lautel/protocol/CommonHeadOuterClass$CommonHead;", "defaultHeartMsg", "Lcom/autel/drone/sdk/pbprotocol/interaction/msg/BaseProtoMsg;", "msg", "Lautel/protocol/AutelMessageOuterClass$AutelMessage;", "obtainHeartMsg", "protocol_release"})
    /* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/pbprotocol/interaction/msg/BaseProtoMsg$Companion.class */
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final BaseProtoMsg obtainHeartMsg() {
            BaseProtoMsg.defaultHeartMsg.setAutelMessage(BaseProtoMsg.msg);
            return BaseProtoMsg.defaultHeartMsg;
        }
    }

    public BaseProtoMsg(int i, int i2, @NotNull HeaderType headerType, int i3, int i4, int i5, int i6, int i7) {
        Intrinsics.checkNotNullParameter(headerType, "headType");
        this.msgType = i;
        this.messageSequence = i2;
        this.headType = headerType;
        this.targetDeviceId = i3;
        this.sourceDeviceId = i4;
        this.parameterType = i5;
        this.componentId = i6;
        this.subComponentId = i7;
        this.version = 1;
        this.timeStamp = System.currentTimeMillis();
        this.token = "8";
        this.mGenerateTime = System.currentTimeMillis();
    }

    public /* synthetic */ BaseProtoMsg(int i, int i2, HeaderType headerType, int i3, int i4, int i5, int i6, int i7, int i8, DefaultConstructorMarker defaultConstructorMarker) {
        this((i8 & 1) != 0 ? 0 : i, (i8 & 2) != 0 ? 0 : i2, (i8 & 4) != 0 ? HeaderType.REQUEST : headerType, (i8 & 8) != 0 ? 0 : i3, (i8 & 16) != 0 ? 0 : i4, (i8 & 32) != 0 ? -1 : i5, (i8 & 64) != 0 ? 0 : i6, (i8 & 128) != 0 ? 0 : i7);
    }

    private final CommonHeadOuterClass.CommonHead createCommonHead() throws UninitializedMessageException {
        CommonHeadOuterClass.CommonHead commonHeadM3636build = CommonHeadOuterClass.CommonHead.newBuilder().setHeadType(this.headType.getValue()).setDeviceId(this.targetDeviceId).setSourceId(this.sourceDeviceId).setMessageSequence(this.messageSequence).setVersion(this.version).setTimeStamp(this.timeStamp).setMessageIdValue(this.msgType).setComponentId(this.componentId).setSubComponentId(this.subComponentId).setSrcComponentId(CommonHeadOuterClass.DRONE_COMPONENT_ID.COMPONENT_ID_APP_VALUE).m3636build();
        Intrinsics.checkNotNullExpressionValue(commonHeadM3636build, "newBuilder()\n           …300)\n            .build()");
        return commonHeadM3636build;
    }

    public static /* synthetic */ void createGetAutelMessage$default(BaseProtoMsg baseProtoMsg, DroneBaseParamModel.DroneParameterType droneParameterType, int i, Object obj) throws UninitializedMessageException {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: createGetAutelMessage");
        }
        if ((i & 1) != 0) {
            droneParameterType = null;
        }
        baseProtoMsg.createGetAutelMessage(droneParameterType);
    }

    public static /* synthetic */ void createSetAutelMessage$default(BaseProtoMsg baseProtoMsg, DroneBaseParamModel.DroneParameterType droneParameterType, Any any, int i, Object obj) throws UninitializedMessageException {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: createSetAutelMessage");
        }
        if ((i & 1) != 0) {
            droneParameterType = null;
        }
        if ((i & 2) != 0) {
            any = null;
        }
        baseProtoMsg.createSetAutelMessage(droneParameterType, any);
    }

    private final DroneBaseParamModel.DroneParamsRequest createRequestMessage(RequestMessage requestMessage) throws UninitializedMessageException {
        DroneBaseParamModel.DroneParamsRequest.Builder paramType = DroneBaseParamModel.DroneParamsRequest.newBuilder().setParamId(requestMessage.getParamId()).setComponentId(requestMessage.getComponentId()).setParamType(requestMessage.getDataType());
        Any data = requestMessage.getData();
        if (data != null) {
            paramType.setData(data);
        }
        DroneBaseParamModel.DroneParamsRequest droneParamsRequestM4875build = paramType.m4875build();
        Intrinsics.checkNotNullExpressionValue(droneParamsRequestM4875build, "build.build()");
        return droneParamsRequestM4875build;
    }

    public static /* synthetic */ void createAutelMessage$default(BaseProtoMsg baseProtoMsg, Any any, int i, Object obj) throws UninitializedMessageException {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: createAutelMessage");
        }
        if ((i & 1) != 0) {
            any = null;
        }
        baseProtoMsg.createAutelMessage(any);
    }

    public BaseProtoMsg() {
        this(0, 0, null, 0, 0, 0, 0, 0, 255, null);
    }

    static {
        BaseProtoMsg baseProtoMsg = new BaseProtoMsg(MessageTypeOuterClass.MessageType.HEARTBEAT_APP.getNumber(), 0, HeaderType.FIXED_FREQUENCY_REPORT, 0, 0, 0, 0, 0, 248, null);
        defaultHeartMsg = baseProtoMsg;
        CommonHeadOuterClass.CommonHead commonHeadCreateCommonHead = baseProtoMsg.createCommonHead();
        defaultHeartHead = commonHeadCreateCommonHead;
        AutelMessageOuterClass.AutelMessage autelMessageM810build = AutelMessageOuterClass.AutelMessage.newBuilder().setHeadData(commonHeadCreateCommonHead).m810build();
        Intrinsics.checkNotNullExpressionValue(autelMessageM810build, "newBuilder()\n           …ead)\n            .build()");
        msg = autelMessageM810build;
    }

    public final int getMsgType() {
        return this.msgType;
    }

    public final void setMsgType(int i) {
        this.msgType = i;
    }

    public final int getMessageSequence() {
        return this.messageSequence;
    }

    public final void setMessageSequence(int i) {
        this.messageSequence = i;
    }

    @NotNull
    public final HeaderType getHeadType() {
        return this.headType;
    }

    public final void setHeadType(@NotNull HeaderType headerType) {
        Intrinsics.checkNotNullParameter(headerType, "<set-?>");
        this.headType = headerType;
    }

    public final int getTargetDeviceId() {
        return this.targetDeviceId;
    }

    public final void setTargetDeviceId(int i) {
        this.targetDeviceId = i;
    }

    public final int getSourceDeviceId() {
        return this.sourceDeviceId;
    }

    public final void setSourceDeviceId(int i) {
        this.sourceDeviceId = i;
    }

    public final int getParameterType() {
        return this.parameterType;
    }

    public final void setParameterType(int i) {
        this.parameterType = i;
    }

    public final int getComponentId() {
        return this.componentId;
    }

    public final void setComponentId(int i) {
        this.componentId = i;
    }

    public final int getSubComponentId() {
        return this.subComponentId;
    }

    public final void setSubComponentId(int i) {
        this.subComponentId = i;
    }

    public final int getVersion() {
        return this.version;
    }

    public final void setVersion(int i) {
        this.version = i;
    }

    public final long getTimeStamp() {
        return this.timeStamp;
    }

    public final void setTimeStamp(long j) {
        this.timeStamp = j;
    }

    @NotNull
    public final String getToken() {
        return this.token;
    }

    public final void setToken(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.token = str;
    }

    public final int getTotalPiece() {
        return this.totalPiece;
    }

    public final void setTotalPiece(int i) {
        this.totalPiece = i;
    }

    public final int getCurPiece() {
        return this.curPiece;
    }

    public final void setCurPiece(int i) {
        this.curPiece = i;
    }

    @Nullable
    public final Map<Integer, byte[]> getPieceMap() {
        return this.pieceMap;
    }

    public final void setPieceMap(@Nullable Map<Integer, byte[]> map) {
        this.pieceMap = map;
    }

    public final boolean isReceiveAllPiece() {
        Map<Integer, byte[]> map = this.pieceMap;
        return map != null && map.size() == this.totalPiece;
    }

    @Nullable
    public final AutelMessageOuterClass.RspMessage parsePieceData() {
        Map<Integer, byte[]> map = this.pieceMap;
        if (map == null) {
            return null;
        }
        int length = 0;
        Iterator<Map.Entry<Integer, byte[]>> it = map.entrySet().iterator();
        while (it.hasNext()) {
            length += it.next().getValue().length;
        }
        byte[] bArr = new byte[length];
        int length2 = 0;
        int i = 1;
        int size = map.size();
        if (1 <= size) {
            while (true) {
                int i2 = i;
                int i3 = i2 + 1;
                byte[] bArr2 = map.get(Integer.valueOf(i2));
                if (bArr2 != null) {
                    System.arraycopy(bArr2, 0, bArr, length2, bArr2.length);
                    length2 += bArr2.length;
                }
                if (i != size) {
                    i = i3;
                }
            }
        }
        try {
            return AutelMessageOuterClass.RspMessage.parseFrom(bArr);
        } catch (Exception unused) {
            return null;
        }
    }

    public final void createGetAutelMessage(@Nullable DroneBaseParamModel.DroneParameterType droneParameterType) throws UninitializedMessageException {
        createSetAutelMessage$default(this, droneParameterType, null, 2, null);
    }

    public final void createSetAutelMessage(@Nullable DroneBaseParamModel.DroneParameterType droneParameterType, @Nullable Any any) throws UninitializedMessageException {
        int i = this.componentId;
        int i2 = this.parameterType;
        if (droneParameterType == null) {
            droneParameterType = DroneBaseParamModel.DroneParameterType.UNKOWN;
        }
        createAutelMessage(AnyUtil.INSTANCE.packMessage(DroneBaseParamModel.DroneParamMessageRequest.newBuilder().addParamsList(createRequestMessage(new RequestMessage(i, i2, droneParameterType, any))).m4732build()));
    }

    public final void createListAutelMessage(@NotNull List<RequestMessage> list) throws UninitializedMessageException {
        Intrinsics.checkNotNullParameter(list, "list");
        DroneBaseParamModel.DroneParamMessageRequest.Builder builderNewBuilder = DroneBaseParamModel.DroneParamMessageRequest.newBuilder();
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            builderNewBuilder.addParamsList(createRequestMessage((RequestMessage) it.next()));
        }
        createAutelMessage(AnyUtil.INSTANCE.packMessage(builderNewBuilder.m4732build()));
    }

    public final void createAutelMessage(@Nullable Any any) throws UninitializedMessageException {
        AutelMessageOuterClass.AutelMessage.Builder headData = AutelMessageOuterClass.AutelMessage.newBuilder().setHeadData(createCommonHead());
        if (any != null) {
            headData.setData(any);
        }
        this.autelMessage = headData.m810build();
    }

    @Nullable
    public final ProtoMsgSendMonitor getMsgMonitor() {
        return this.msgMonitor;
    }

    public final void setMsgMonitor(@Nullable ProtoMsgSendMonitor protoMsgSendMonitor) {
        this.msgMonitor = protoMsgSendMonitor;
    }

    public final boolean getDebug() {
        return this.debug;
    }

    public final void setDebug(boolean z) {
        this.debug = z;
    }

    public final long getMGenerateTime() {
        return this.mGenerateTime;
    }

    public final void setMGenerateTime(long j) {
        this.mGenerateTime = j;
    }

    public final int ackType() {
        return this.msgType;
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof BaseProtoMsg)) {
            return false;
        }
        BaseProtoMsg baseProtoMsg = (BaseProtoMsg) obj;
        return this.messageSequence == baseProtoMsg.messageSequence && this.targetDeviceId == baseProtoMsg.targetDeviceId;
    }

    public int hashCode() {
        return (this.messageSequence * 31) + this.targetDeviceId;
    }

    @NotNull
    public String toString() {
        int i = this.msgType;
        int i2 = this.messageSequence;
        HeaderType headerType = this.headType;
        int i3 = this.targetDeviceId;
        int i4 = this.sourceDeviceId;
        int i5 = this.parameterType;
        int i6 = this.version;
        long j = this.timeStamp;
        String str = this.token;
        int i7 = this.componentId;
        int i8 = this.subComponentId;
        long j2 = this.mGenerateTime;
        int i9 = this.totalPiece;
        return "BaseProtoMsg(msgType=" + i + ", messageSequence=" + i2 + ", headType=" + headerType + ", targetDeviceId=" + i3 + ", sourceDeviceId=" + i4 + ", parameterType=" + i5 + ", version=" + i6 + ", timeStamp=" + j + ", token='" + i + "', componentId=" + str + ", subComponentId=" + i7 + ", mGenerateTime=" + i8 + "),totalPiece=" + j2;
    }

    public final boolean isRepeatLimit() {
        boolean z = false;
        if (this.msgType == MessageTypeOuterClass.MessageType.CAMERA_FACTORY_RESET_MSG.getNumber()) {
            z = true;
        }
        int i = this.parameterType;
        if (i == DroneBaseParamModel.ParameterType.CAMERA_HDR_MSG.getNumber() || i == DroneBaseParamModel.ParameterType.CAMERA_WORK_MODE_NEW_MSG.getNumber() || i == DroneBaseParamModel.ParameterType.CAMERA_WORK_MODE_TAKE_PHOTO_MSG.getNumber() || i == DroneBaseParamModel.ParameterType.CAMERA_WORK_MODE_VIDEO_MSG.getNumber() || i == DroneBaseParamModel.ParameterType.CAMERA_PHOTO_RES_MSG.getNumber() || i == DroneBaseParamModel.ParameterType.CAMERA_VIDEO_RES_MSG.getNumber() || i == DroneBaseParamModel.ParameterType.CAMERA_PHOTO_FILE_FORMAT.getNumber()) {
            z = true;
        }
        return z;
    }

    @Nullable
    public final AutelMessageOuterClass.AutelMessage getAutelMessage() {
        return this.autelMessage;
    }

    public final void setAutelMessage(@Nullable AutelMessageOuterClass.AutelMessage autelMessage) {
        this.autelMessage = autelMessage;
    }
}
