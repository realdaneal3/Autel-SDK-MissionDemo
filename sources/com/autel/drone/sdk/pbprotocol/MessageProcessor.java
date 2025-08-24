package com.autel.drone.sdk.pbprotocol;

import autel.protocol.AutelMessageOuterClass;
import autel.protocol.MessageTypeOuterClass;
import com.autel.base.proguard.r0;
import com.autel.drone.sdk.libbase.error.AutelStatusCode;
import com.autel.drone.sdk.log.SDKLog;
import com.autel.drone.sdk.pbprotocol.interaction.listener.OnProtoMsgReceiveListener;
import com.autel.drone.sdk.pbprotocol.interaction.msg.BaseProtoMsg;
import com.autel.drone.sdk.pbprotocol.interaction.msg.HeaderType;
import com.autel.drone.sdk.pbprotocol.interaction.msg.ProtoMsgSendMonitor;
import com.google.protobuf.Any;
import com.google.protobuf.GeneratedMessageV3;
import com.google.protobuf.UninitializedMessageException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.ArrayDeque;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.Dispatchers;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv = {1, 5, 1}, k = 1, xi = 48, d1 = {"��R\n\u0002\u0018\u0002\n\u0002\u0010��\n��\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n��\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n��\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n��\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n��\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\t\n\u0002\b\u0004\u0018�� '2\u00020\u0001:\u0002'(B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u001e\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u000f2\u0006\u0010\u0016\u001a\u00020\u000f2\u0006\u0010\u0017\u001a\u00020\u0018J\b\u0010\u0019\u001a\u00020\u0014H\u0002J\u0006\u0010\u001a\u001a\u00020\u0014J\u0010\u0010\u001b\u001a\u00020\u00142\u0006\u0010\u001c\u001a\u00020\tH\u0002J\u0010\u0010\u001d\u001a\u0004\u0018\u00010\u00012\u0006\u0010\u001e\u001a\u00020\u0001J\u0010\u0010\u001f\u001a\u00020\u00142\u0006\u0010\u001c\u001a\u00020\tH\u0002J\b\u0010 \u001a\u00020\u0014H\u0002J\u0006\u0010!\u001a\u00020\u0014J\u001e\u0010\"\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u000f2\u0006\u0010\u0016\u001a\u00020\u000f2\u0006\u0010\u0017\u001a\u00020\u0018J\u000e\u0010#\u001a\u00020\u00142\u0006\u0010\u001c\u001a\u00020\tJ\u0006\u0010$\u001a\u00020%J\u0010\u0010&\u001a\u0004\u0018\u00010\t2\u0006\u0010\u001e\u001a\u00020\u0001R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n��R\u0014\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\bX\u0082\u0004¢\u0006\u0002\n��R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n��R\u0014\u0010\f\u001a\b\u0012\u0004\u0012\u00020\t0\bX\u0082\u0004¢\u0006\u0002\n��R\u0014\u0010\r\u001a\b\u0012\u0004\u0012\u00020\t0\bX\u0082\u0004¢\u0006\u0002\n��R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082D¢\u0006\u0002\n��R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n��R\u0014\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00120\u0011X\u0082\u0004¢\u0006\u0002\n��¨\u0006)"}, d2 = {"Lcom/autel/drone/sdk/pbprotocol/MessageProcessor;", "", "socketService", "Lcom/autel/drone/sdk/pbprotocol/ProtoSocketService;", "(Lcom/autel/drone/sdk/pbprotocol/ProtoSocketService;)V", "coroutineScope", "Lkotlinx/coroutines/CoroutineScope;", "mAckWaiting", "Lkotlin/collections/ArrayDeque;", "Lcom/autel/drone/sdk/pbprotocol/interaction/msg/BaseProtoMsg;", "mLock", "Ljava/lang/Object;", "mMsgQueue", "mRunningMsgQueue", "maxRequests", "", "uploadListeners", "Ljava/util/concurrent/CopyOnWriteArrayList;", "Lcom/autel/drone/sdk/pbprotocol/MessageProcessor$ListenerOp;", "addReceiveListener", "", "type", "deviceId", "listener", "Lcom/autel/drone/sdk/pbprotocol/interaction/listener/OnProtoMsgReceiveListener;", "clearAll", "doInactive", "finished", "msg", "handleRead", "data", "notifyListener", "promoteAndExecute", "removeAllReceiveListener", "removeReceiveListener", "send", "timeoutCheck", "", "transformResponseMsg", "Companion", "ListenerOp", "protocol_release"})
/* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/pbprotocol/MessageProcessor.class */
public final class MessageProcessor {

    @NotNull
    public static final Companion Companion = new Companion(null);

    @NotNull
    private static final String CLASS_NAME = "[MessageProcessor]";

    @NotNull
    private static final String TAG = "MSDK_PROTO";

    @NotNull
    private static final String ERROR_TAG = "MSDK_PROTO_ERROR";
    private static final long TIME_OUT_ACK = 3500;
    private static final long TIME_OUT_CHECK_ACK = 60000;
    private static final long LONG_TIME_OUT_CHECK_ACK = 60000;
    private static final long REQUEST_INTERVAL = 400;

    @NotNull
    private final ProtoSocketService socketService;
    private final int maxRequests;

    @NotNull
    private final Object mLock;

    @NotNull
    private final ArrayDeque<BaseProtoMsg> mMsgQueue;

    @NotNull
    private final ArrayDeque<BaseProtoMsg> mRunningMsgQueue;

    @NotNull
    private final ArrayDeque<BaseProtoMsg> mAckWaiting;

    @NotNull
    private final CopyOnWriteArrayList<ListenerOp> uploadListeners;

    @NotNull
    private final CoroutineScope coroutineScope;

    @Metadata(mv = {1, 5, 1}, k = 1, xi = 48, d1 = {"��\u001c\n\u0002\u0018\u0002\n\u0002\u0010��\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0005\b\u0086\u0003\u0018��2\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n��R\u000e\u0010\u0005\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n��R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082T¢\u0006\u0002\n��R\u000e\u0010\b\u001a\u00020\u0007X\u0082T¢\u0006\u0002\n��R\u000e\u0010\t\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n��R\u000e\u0010\n\u001a\u00020\u0007X\u0082T¢\u0006\u0002\n��R\u000e\u0010\u000b\u001a\u00020\u0007X\u0082T¢\u0006\u0002\n��¨\u0006\f"}, d2 = {"Lcom/autel/drone/sdk/pbprotocol/MessageProcessor$Companion;", "", "()V", "CLASS_NAME", "", "ERROR_TAG", "LONG_TIME_OUT_CHECK_ACK", "", "REQUEST_INTERVAL", "TAG", "TIME_OUT_ACK", "TIME_OUT_CHECK_ACK", "protocol_release"})
    /* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/pbprotocol/MessageProcessor$Companion.class */
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    @Metadata(mv = {1, 5, 1}, k = 1, xi = 48, d1 = {"��(\n\u0002\u0018\u0002\n\u0002\u0010��\n��\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n��\b\u0086\b\u0018��2\u00020\u0001B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0002\u0010\u0007J\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0006HÆ\u0003J'\u0010\u0010\u001a\u00020��2\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0006HÆ\u0001J\u0013\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0014\u001a\u00020\u0003HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n��\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n��\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n��\u001a\u0004\b\f\u0010\t¨\u0006\u0017"}, d2 = {"Lcom/autel/drone/sdk/pbprotocol/MessageProcessor$ListenerOp;", "", "type", "", "deviceId", "listener", "Lcom/autel/drone/sdk/pbprotocol/interaction/listener/OnProtoMsgReceiveListener;", "(IILcom/autel/drone/sdk/pbprotocol/interaction/listener/OnProtoMsgReceiveListener;)V", "getDeviceId", "()I", "getListener", "()Lcom/autel/drone/sdk/pbprotocol/interaction/listener/OnProtoMsgReceiveListener;", "getType", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "toString", "", "protocol_release"})
    /* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/pbprotocol/MessageProcessor$ListenerOp.class */
    public static final class ListenerOp {
        private final int type;
        private final int deviceId;

        @NotNull
        private final OnProtoMsgReceiveListener listener;

        public ListenerOp(int i, int i2, @NotNull OnProtoMsgReceiveListener onProtoMsgReceiveListener) {
            Intrinsics.checkNotNullParameter(onProtoMsgReceiveListener, "listener");
            this.type = i;
            this.deviceId = i2;
            this.listener = onProtoMsgReceiveListener;
        }

        public static /* synthetic */ ListenerOp copy$default(ListenerOp listenerOp, int i, int i2, OnProtoMsgReceiveListener onProtoMsgReceiveListener, int i3, Object obj) {
            if ((i3 & 1) != 0) {
                i = listenerOp.type;
            }
            if ((i3 & 2) != 0) {
                i2 = listenerOp.deviceId;
            }
            if ((i3 & 4) != 0) {
                onProtoMsgReceiveListener = listenerOp.listener;
            }
            return listenerOp.copy(i, i2, onProtoMsgReceiveListener);
        }

        public final int getType() {
            return this.type;
        }

        public final int getDeviceId() {
            return this.deviceId;
        }

        @NotNull
        public final OnProtoMsgReceiveListener getListener() {
            return this.listener;
        }

        public final int component1() {
            return this.type;
        }

        public final int component2() {
            return this.deviceId;
        }

        @NotNull
        public final OnProtoMsgReceiveListener component3() {
            return this.listener;
        }

        @NotNull
        public final ListenerOp copy(int i, int i2, @NotNull OnProtoMsgReceiveListener onProtoMsgReceiveListener) {
            Intrinsics.checkNotNullParameter(onProtoMsgReceiveListener, "listener");
            return new ListenerOp(i, i2, onProtoMsgReceiveListener);
        }

        @NotNull
        public String toString() {
            return "ListenerOp(type=" + this.type + ", deviceId=" + this.deviceId + ", listener=" + this.listener + ")";
        }

        public int hashCode() {
            return this.listener.hashCode() + r0.a(this.deviceId, Integer.hashCode(this.type) * 31, 31);
        }

        public boolean equals(@Nullable Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof ListenerOp)) {
                return false;
            }
            ListenerOp listenerOp = (ListenerOp) obj;
            return this.type == listenerOp.type && this.deviceId == listenerOp.deviceId && Intrinsics.areEqual(this.listener, listenerOp.listener);
        }
    }

    @Metadata(mv = {1, 5, 1}, k = 3, xi = 48)
    /* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/pbprotocol/MessageProcessor$WhenMappings.class */
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[HeaderType.values().length];
            iArr[HeaderType.REQUEST.ordinal()] = 1;
            iArr[HeaderType.RESPONSE.ordinal()] = 2;
            iArr[HeaderType.HEAD_TYPE_NEED_REPORT.ordinal()] = 3;
            iArr[HeaderType.FIXED_FREQUENCY_REPORT.ordinal()] = 4;
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public MessageProcessor(@NotNull ProtoSocketService protoSocketService) {
        Intrinsics.checkNotNullParameter(protoSocketService, "socketService");
        this.socketService = protoSocketService;
        this.maxRequests = 64;
        this.mLock = new Object();
        this.mMsgQueue = new ArrayDeque<>();
        this.mRunningMsgQueue = new ArrayDeque<>();
        this.mAckWaiting = new ArrayDeque<>();
        this.uploadListeners = new CopyOnWriteArrayList<>();
        this.coroutineScope = CoroutineScopeKt.CoroutineScope(Dispatchers.getIO());
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0, types: [com.autel.drone.sdk.pbprotocol.MessageProcessor] */
    /* JADX WARN: Type inference failed for: r0v1, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r0v6 */
    private final void promoteAndExecute() {
        ?? r0 = this;
        ArrayList arrayList = new ArrayList();
        Object obj = r0.mLock;
        synchronized (obj) {
            Iterator it = r0.mMsgQueue.iterator();
            while (it.hasNext()) {
                BaseProtoMsg baseProtoMsg = (BaseProtoMsg) it.next();
                if (this.mRunningMsgQueue.size() >= this.maxRequests) {
                    break;
                }
                it.remove();
                arrayList.add(baseProtoMsg);
                this.mRunningMsgQueue.add(baseProtoMsg);
            }
            r0 = obj;
            BuildersKt.launch$default(this.coroutineScope, (CoroutineContext) null, (CoroutineStart) null, new MessageProcessor$promoteAndExecute$1$1(arrayList, this, null), 3, (Object) null);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public final void finished(BaseProtoMsg baseProtoMsg) {
        synchronized (this.mLock) {
            this.mRunningMsgQueue.remove(baseProtoMsg);
        }
        promoteAndExecute();
    }

    private final void notifyListener(BaseProtoMsg baseProtoMsg) {
        for (ListenerOp listenerOp : this.uploadListeners) {
            if (listenerOp.getType() == baseProtoMsg.getMsgType()) {
                listenerOp.getListener().onReceive(baseProtoMsg);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0, types: [com.autel.drone.sdk.pbprotocol.MessageProcessor] */
    /* JADX WARN: Type inference failed for: r0v1, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r0v11 */
    private final void clearAll() {
        ?? r0 = this;
        SDKLog.i("MSDK_PROTO", "[MessageProcessor][clearAll]");
        Object obj = r0.mLock;
        synchronized (obj) {
            Iterator it = r0.mMsgQueue.iterator();
            while (it.hasNext()) {
                BaseProtoMsg baseProtoMsg = (BaseProtoMsg) it.next();
                ProtoMsgSendMonitor msgMonitor = baseProtoMsg.getMsgMonitor();
                if (msgMonitor != null) {
                    msgMonitor.onFailed(baseProtoMsg, AutelStatusCode.DEVICE_DISCONNECTED.getCode());
                }
                it.remove();
            }
            Iterator it2 = this.mRunningMsgQueue.iterator();
            while (it2.hasNext()) {
                BaseProtoMsg baseProtoMsg2 = (BaseProtoMsg) it2.next();
                ProtoMsgSendMonitor msgMonitor2 = baseProtoMsg2.getMsgMonitor();
                if (msgMonitor2 != null) {
                    msgMonitor2.onFailed(baseProtoMsg2, AutelStatusCode.DEVICE_DISCONNECTED.getCode());
                }
                it2.remove();
            }
            r0 = obj;
            Unit unit = Unit.INSTANCE;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0, types: [com.autel.drone.sdk.pbprotocol.interaction.msg.BaseProtoMsg] */
    /* JADX WARN: Type inference failed for: r0v1, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r0v4, types: [com.autel.drone.sdk.pbprotocol.MessageProcessor] */
    public final void send(@NotNull BaseProtoMsg baseProtoMsg) {
        ?? r0 = baseProtoMsg;
        Intrinsics.checkNotNullParameter(baseProtoMsg, "msg");
        synchronized (this.mLock) {
            boolean z = false;
            if (r0.isRepeatLimit()) {
                Iterator it = this.mAckWaiting.iterator();
                long jCurrentTimeMillis = System.currentTimeMillis();
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    BaseProtoMsg baseProtoMsg2 = (BaseProtoMsg) it.next();
                    if (baseProtoMsg2 != null && baseProtoMsg2.getMsgType() == baseProtoMsg.getMsgType() && baseProtoMsg2.getParameterType() == baseProtoMsg.getParameterType() && jCurrentTimeMillis - baseProtoMsg2.getMGenerateTime() < REQUEST_INTERVAL) {
                        z = true;
                        ProtoMsgSendMonitor msgMonitor = baseProtoMsg.getMsgMonitor();
                        if (msgMonitor != null) {
                            msgMonitor.onFailed(baseProtoMsg, AutelStatusCode.REPEAT_REQUEST.getCode());
                        }
                    }
                }
            }
            if (!z) {
                this.mMsgQueue.add(baseProtoMsg);
            }
            r0 = this;
            Unit unit = Unit.INSTANCE;
        }
        r0.promoteAndExecute();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0, types: [com.autel.drone.sdk.pbprotocol.MessageProcessor] */
    /* JADX WARN: Type inference failed for: r0v1, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r0v10, types: [com.autel.drone.sdk.pbprotocol.interaction.msg.BaseProtoMsg] */
    /* JADX WARN: Type inference failed for: r0v21, types: [com.autel.drone.sdk.pbprotocol.interaction.msg.ProtoMsgSendMonitor] */
    /* JADX WARN: Type inference failed for: r0v6 */
    public final long timeoutCheck() {
        long j;
        ?? r0 = this;
        Object obj = r0.mLock;
        synchronized (obj) {
            Iterator it = r0.mAckWaiting.iterator();
            while (it.hasNext()) {
                r0 = (BaseProtoMsg) it.next();
                try {
                    long jCurrentTimeMillis = System.currentTimeMillis() - r0.getMGenerateTime();
                    int msgType = r0.getMsgType();
                    long j2 = ((msgType == MessageTypeOuterClass.MessageType.UPGRADE_ENTER_MSG.getNumber() || msgType == MessageTypeOuterClass.MessageType.UPGRADE_CHECK_MSG.getNumber()) || msgType == MessageTypeOuterClass.MessageType.AIRLINK_CONTROL_HIGH_SPEED_MSG.getNumber()) ? 60000L : 3500L;
                    if (jCurrentTimeMillis > j2) {
                        it.remove();
                        ?? msgMonitor = r0.getMsgMonitor();
                        if (msgMonitor != 0) {
                            msgMonitor.onFailed(r0, AutelStatusCode.PROTO_RESPONSE_TIMEOUT.getCode());
                        }
                        SDKLog.i("MSDK_PROTO", "[MessageProcessor][timeoutCheck] msg:" + r0);
                    } else {
                        j = j2 - jCurrentTimeMillis;
                        if (j < TIME_OUT_ACK) {
                        }
                    }
                } catch (Exception e) {
                    SDKLog.e("MSDK_PROTO_ERROR", "[MessageProcessor][timeoutCheck] Exception:" + e.getMessage());
                }
            }
            r0 = obj;
            Unit unit = Unit.INSTANCE;
            return TIME_OUT_ACK;
        }
        return j;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Nullable
    public final Object handleRead(@NotNull Object obj) throws UninitializedMessageException {
        Intrinsics.checkNotNullParameter(obj, "data");
        if (obj instanceof BaseProtoMsg) {
            BaseProtoMsg baseProtoMsg = (BaseProtoMsg) obj;
            switch (WhenMappings.$EnumSwitchMapping$0[baseProtoMsg.getHeadType().ordinal()]) {
                case 1:
                    BaseProtoMsg baseProtoMsg2 = new BaseProtoMsg(baseProtoMsg.getMsgType(), baseProtoMsg.getMessageSequence(), HeaderType.RESPONSE, baseProtoMsg.getTargetDeviceId(), baseProtoMsg.getSourceDeviceId(), 0, baseProtoMsg.getComponentId(), baseProtoMsg.getComponentId(), 32, null);
                    BaseProtoMsg.createAutelMessage$default(baseProtoMsg2, null, 1, null);
                    send(baseProtoMsg2);
                    notifyListener(baseProtoMsg);
                    break;
                case 2:
                    synchronized (this.mLock) {
                        Iterator it = this.mAckWaiting.iterator();
                        while (it.hasNext()) {
                            BaseProtoMsg baseProtoMsg3 = (BaseProtoMsg) it.next();
                            if (Intrinsics.areEqual(baseProtoMsg3, obj)) {
                                if (((BaseProtoMsg) obj).getTotalPiece() <= 1 || ((BaseProtoMsg) obj).getCurPiece() <= 0) {
                                    it.remove();
                                    ProtoMsgSendMonitor msgMonitor = baseProtoMsg3.getMsgMonitor();
                                    if (msgMonitor != null) {
                                        msgMonitor.onSuccess(baseProtoMsg3, (BaseProtoMsg) obj);
                                    }
                                    return null;
                                }
                                AutelMessageOuterClass.AutelMessage autelMessage = ((BaseProtoMsg) obj).getAutelMessage();
                                if (autelMessage != null) {
                                    Any data = autelMessage.getData();
                                    if (data != null) {
                                        if (baseProtoMsg3.getPieceMap() == null) {
                                            baseProtoMsg3.setPieceMap(new LinkedHashMap());
                                        }
                                        Map<Integer, byte[]> pieceMap = baseProtoMsg3.getPieceMap();
                                        if (pieceMap != null) {
                                            Integer numValueOf = Integer.valueOf(((BaseProtoMsg) obj).getCurPiece());
                                            byte[] byteArray = data.getValue().toByteArray();
                                            Intrinsics.checkNotNullExpressionValue(byteArray, "it.value.toByteArray()");
                                            pieceMap.put(numValueOf, byteArray);
                                        }
                                        ((BaseProtoMsg) obj).setPieceMap(baseProtoMsg3.getPieceMap());
                                    }
                                }
                                if (((BaseProtoMsg) obj).isReceiveAllPiece()) {
                                    it.remove();
                                    ProtoMsgSendMonitor msgMonitor2 = baseProtoMsg3.getMsgMonitor();
                                    if (msgMonitor2 != null) {
                                        msgMonitor2.onSuccess(baseProtoMsg3, (BaseProtoMsg) obj);
                                    }
                                    return null;
                                }
                            }
                        }
                        Unit unit = Unit.INSTANCE;
                        break;
                    }
                    break;
                case 3:
                    BaseProtoMsg baseProtoMsg4 = new BaseProtoMsg(baseProtoMsg.getMsgType(), baseProtoMsg.getMessageSequence(), HeaderType.RESPONSE, baseProtoMsg.getTargetDeviceId(), baseProtoMsg.getSourceDeviceId(), 0, baseProtoMsg.getComponentId(), baseProtoMsg.getComponentId(), 32, null);
                    BaseProtoMsg.createAutelMessage$default(baseProtoMsg4, null, 1, null);
                    send(baseProtoMsg4);
                    SDKLog.i("MSDK_PROTO", "[MessageProcessor][HEAD_TYPE_NEED_REPORT] msg:" + obj);
                    notifyListener(baseProtoMsg);
                    break;
                case 4:
                    notifyListener(baseProtoMsg);
                    return null;
            }
        }
        return obj;
    }

    @Nullable
    public final BaseProtoMsg transformResponseMsg(@NotNull Object obj) {
        Intrinsics.checkNotNullParameter(obj, "data");
        if (!(obj instanceof AutelMessageOuterClass.AutelMessage)) {
            return null;
        }
        AutelMessageOuterClass.AutelMessage autelMessage = (AutelMessageOuterClass.AutelMessage) obj;
        if (!autelMessage.hasHeadData()) {
            return null;
        }
        GeneratedMessageV3 headData = autelMessage.getHeadData();
        Intrinsics.checkNotNullExpressionValue(headData, "data.headData");
        try {
            headData = new BaseProtoMsg(headData.getMessageId().getNumber(), 0, null, 0, 0, 0, 0, 0, 254, null);
            headData.setTargetDeviceId(headData.getSourceId());
            headData.setSourceDeviceId(headData.getDeviceId());
            headData.setHeadType(HeaderType.Companion.findEnum(headData.getHeadType()));
            headData.setVersion(headData.getVersion());
            headData.setComponentId(headData.getComponentId());
            headData.setSubComponentId(headData.getSubComponentId());
            String token = headData.getToken();
            Intrinsics.checkNotNullExpressionValue(token, "head.token");
            headData.setToken(token);
            headData.setMessageSequence(headData.getMessageSequence());
            headData.setTimeStamp(headData.getTimeStamp());
            headData.setAutelMessage((AutelMessageOuterClass.AutelMessage) obj);
            headData.setTotalPiece(headData.getTotalPiece());
            headData.setCurPiece(headData.getCurPiece());
            return headData;
        } catch (Exception unused) {
            headData.printStackTrace();
            SDKLog.e("MSDK_PROTO_ERROR", "[MessageProcessor] error:" + Unit.INSTANCE);
            return null;
        }
    }

    public final void addReceiveListener(int i, int i2, @NotNull OnProtoMsgReceiveListener onProtoMsgReceiveListener) {
        Intrinsics.checkNotNullParameter(onProtoMsgReceiveListener, "listener");
        this.uploadListeners.add(new ListenerOp(i, i2, onProtoMsgReceiveListener));
    }

    public final void removeReceiveListener(int i, int i2, @NotNull OnProtoMsgReceiveListener onProtoMsgReceiveListener) {
        Intrinsics.checkNotNullParameter(onProtoMsgReceiveListener, "listener");
        this.uploadListeners.remove(new ListenerOp(i, i2, onProtoMsgReceiveListener));
    }

    public final void removeAllReceiveListener() {
        this.uploadListeners.clear();
    }

    public final void doInactive() {
        clearAll();
    }
}
