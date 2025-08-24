package com.autel.drone.sdk.pbprotocol;

import android.os.Handler;
import android.os.Looper;
import autel.protocol.MessageTypeOuterClass;
import com.autel.base.proguard.h1;
import com.autel.drone.sdk.log.SDKLog;
import com.autel.drone.sdk.pbprotocol.constants.Constants;
import com.autel.drone.sdk.pbprotocol.interaction.listener.IProtoConnectListener;
import com.autel.drone.sdk.pbprotocol.interaction.msg.BaseProtoMsg;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv = {1, 5, 1}, bv = {}, k = 1, d1 = {"��P\n\u0002\u0018\u0002\n\u0002\u0010��\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\u0018�� +2\u00020\u0001:\u0001+B\u0017\u0012\u0006\u0010\u0010\u001a\u00020\u000f\u0012\u0006\u0010%\u001a\u00020$¢\u0006\u0004\b)\u0010*J\b\u0010\u0003\u001a\u00020\u0002H\u0002J\b\u0010\u0004\u001a\u00020\u0002H\u0002J\b\u0010\u0005\u001a\u00020\u0002H\u0002J\u000e\u0010\b\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u0006J\u0006\u0010\t\u001a\u00020\u0002J\u0006\u0010\n\u001a\u00020\u0002J\b\u0010\f\u001a\u0004\u0018\u00010\u000bJ\u0010\u0010\u000e\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\r\u001a\u00020\u000bR\u0017\u0010\u0010\u001a\u00020\u000f8\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013R\u0018\u0010\u0015\u001a\u0004\u0018\u00010\u00148\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016R\u0014\u0010\u0017\u001a\u00020\u000f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0011R\u0018\u0010\u0018\u001a\u0004\u0018\u00010\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R\u0016\u0010\u001b\u001a\u00020\u001a8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001b\u0010\u001cR\u0016\u0010\u001d\u001a\u00020\u001a8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001d\u0010\u001cR\u0014\u0010\u001f\u001a\u00020\u001e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010 R\u0014\u0010\"\u001a\u00020!8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\"\u0010#R\u0017\u0010%\u001a\u00020$8\u0006¢\u0006\f\n\u0004\b%\u0010&\u001a\u0004\b'\u0010(¨\u0006,"}, d2 = {"Lcom/autel/drone/sdk/pbprotocol/HeartbeatProcessor;", "", "", "startTimer", "cancelTimer", "allToOffline", "Lcom/autel/drone/sdk/pbprotocol/interaction/listener/IProtoConnectListener;", "listener", "setConnectStateListener", "doActive", "doInactive", "Lcom/autel/drone/sdk/pbprotocol/interaction/msg/BaseProtoMsg;", "getHeartMsg", "data", "handleRead", "", "deviceId", "I", "getDeviceId", "()I", "", "mActiveStatus", "Ljava/lang/Boolean;", "heartPhone", "mConnectListener", "Lcom/autel/drone/sdk/pbprotocol/interaction/listener/IProtoConnectListener;", "", "mLastReceiveHeartTime", "J", "mLastSendHearTime", "Landroid/os/Handler;", "mHandler", "Landroid/os/Handler;", "Ljava/lang/Runnable;", "mRunnable", "Ljava/lang/Runnable;", "Lcom/autel/base/proguard/h1;", "type", "Lcom/autel/base/proguard/h1;", "getType", "()Lcom/autel/base/proguard/h1;", "<init>", "(ILcom/autel/base/proguard/h1;)V", "Companion", "protocol_release"})
/* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/pbprotocol/HeartbeatProcessor.class */
public final class HeartbeatProcessor {

    @NotNull
    public static final Companion Companion = new Companion(null);

    @NotNull
    private static final String CLASS_NAME = "HeartbeatProcessor";

    @NotNull
    private static final String TAG = "MSDK_PROTO";
    public static final long TIMEOUT_DRONE = 5000;
    private final int deviceId;

    @NotNull
    private final h1 type;

    @Nullable
    private Boolean mActiveStatus;
    private final int heartPhone;

    @Nullable
    private IProtoConnectListener mConnectListener;
    private long mLastReceiveHeartTime;
    private long mLastSendHearTime;

    @NotNull
    private final Handler mHandler;

    @NotNull
    private final Runnable mRunnable;

    @Metadata(mv = {1, 5, 1}, k = 1, xi = 48, d1 = {"��\u001a\n\u0002\u0018\u0002\n\u0002\u0010��\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\t\n��\b\u0086\u0003\u0018��2\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n��R\u000e\u0010\u0005\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n��R\u000e\u0010\u0006\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n��¨\u0006\b"}, d2 = {"Lcom/autel/drone/sdk/pbprotocol/HeartbeatProcessor$Companion;", "", "()V", "CLASS_NAME", "", "TAG", "TIMEOUT_DRONE", "", "protocol_release"})
    /* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/pbprotocol/HeartbeatProcessor$Companion.class */
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public HeartbeatProcessor(int i, @NotNull h1 h1Var) {
        Intrinsics.checkNotNullParameter(h1Var, "type");
        this.deviceId = i;
        this.type = h1Var;
        this.heartPhone = MessageTypeOuterClass.MessageType.HEARTBEAT_PHONE.getNumber();
        this.mHandler = new Handler(Looper.getMainLooper());
        this.mRunnable = () -> {
            m11144mRunnable$lambda0(r1);
        };
    }

    private final void startTimer() {
        this.mHandler.postDelayed(this.mRunnable, TIMEOUT_DRONE - (System.currentTimeMillis() - this.mLastReceiveHeartTime));
    }

    private final void cancelTimer() {
        this.mHandler.removeCallbacks(this.mRunnable);
    }

    private final void allToOffline() {
        IProtoConnectListener iProtoConnectListener = this.mConnectListener;
        if (iProtoConnectListener == null) {
            return;
        }
        iProtoConnectListener.onConnectChanged(4, this.deviceId, null);
    }

    /* renamed from: mRunnable$lambda-0, reason: not valid java name */
    private static final void m11144mRunnable$lambda0(HeartbeatProcessor heartbeatProcessor) {
        Intrinsics.checkNotNullParameter(heartbeatProcessor, "this$0");
        long jCurrentTimeMillis = System.currentTimeMillis();
        long j = heartbeatProcessor.mLastReceiveHeartTime;
        if (jCurrentTimeMillis - j <= TIMEOUT_DRONE) {
            heartbeatProcessor.startTimer();
            return;
        }
        long j2 = jCurrentTimeMillis - j;
        SDKLog.i("MSDK_PROTO", "HeartbeatProcessor[DISCONNECT] mLastReceiveHeartTime=" + j + "，" + heartbeatProcessor);
        IProtoConnectListener iProtoConnectListener = heartbeatProcessor.mConnectListener;
        if (iProtoConnectListener != null) {
            iProtoConnectListener.onConnectChanged(3, heartbeatProcessor.getDeviceId(), null);
        }
        heartbeatProcessor.cancelTimer();
    }

    public final int getDeviceId() {
        return this.deviceId;
    }

    @NotNull
    public final h1 getType() {
        return this.type;
    }

    public final void setConnectStateListener(@NotNull IProtoConnectListener iProtoConnectListener) {
        Intrinsics.checkNotNullParameter(iProtoConnectListener, "listener");
        this.mConnectListener = iProtoConnectListener;
    }

    public final void doActive() {
        this.mActiveStatus = Boolean.TRUE;
    }

    public final void doInactive() {
        allToOffline();
        cancelTimer();
        this.mActiveStatus = Boolean.FALSE;
    }

    @Nullable
    public final BaseProtoMsg getHeartMsg() {
        if (this.type == h1.DEV_REMOTER) {
            return null;
        }
        int sequence = Constants.INSTANCE.getSequence();
        BaseProtoMsg baseProtoMsgObtainHeartMsg = BaseProtoMsg.Companion.obtainHeartMsg();
        baseProtoMsgObtainHeartMsg.setMessageSequence(sequence);
        this.mLastSendHearTime = System.currentTimeMillis();
        return baseProtoMsgObtainHeartMsg;
    }

    @Nullable
    public final BaseProtoMsg handleRead(@NotNull BaseProtoMsg baseProtoMsg) {
        Intrinsics.checkNotNullParameter(baseProtoMsg, "data");
        if (!Intrinsics.areEqual(this.mActiveStatus, Boolean.TRUE) || baseProtoMsg.getMsgType() != this.heartPhone) {
            return baseProtoMsg;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        long j = this.mLastReceiveHeartTime;
        if (jCurrentTimeMillis - j > TIMEOUT_DRONE) {
            long j2 = jCurrentTimeMillis - j;
            SDKLog.i("MSDK_PROTO", "HeartbeatProcessor[CONNECTED] mLastReceiveHeartTime=" + j + "," + this);
            this.mLastReceiveHeartTime = jCurrentTimeMillis;
            IProtoConnectListener iProtoConnectListener = this.mConnectListener;
            if (iProtoConnectListener != null) {
                iProtoConnectListener.onConnectChanged(2, this.deviceId, baseProtoMsg);
            }
            startTimer();
        }
        this.mLastReceiveHeartTime = jCurrentTimeMillis;
        return null;
    }
}
