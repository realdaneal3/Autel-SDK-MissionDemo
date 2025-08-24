package com.autel.drone.sdk.pbprotocol;

import autel.protocol.AutelMessageOuterClass;
import com.autel.base.proguard.h1;
import com.autel.drone.sdk.http.Headers;
import com.autel.drone.sdk.log.SDKLog;
import com.autel.drone.sdk.pbprotocol.interaction.config.Config;
import com.autel.drone.sdk.pbprotocol.interaction.listener.IProtoConnectListener;
import com.autel.drone.sdk.pbprotocol.interaction.listener.OnProtoMsgReceiveListener;
import com.autel.drone.sdk.pbprotocol.interaction.msg.BaseProtoMsg;
import com.autel.drone.sdk.pbprotocol.interaction.msg.HeaderType;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;
import org.jetbrains.annotations.NotNull;

@Metadata(mv = {1, 5, 1}, bv = {}, k = 1, d1 = {"��z\n\u0002\u0018\u0002\n\u0002\u0010��\n\u0002\u0018\u0002\n��\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\u0018�� 22\u00020\u0001:\u000223B\u001f\u0012\u0006\u0010\u0010\u001a\u00020\u000e\u0012\u0006\u0010,\u001a\u00020+\u0012\u0006\u0010\u0016\u001a\u00020\u0015¢\u0006\u0004\b0\u00101J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0002J\u0006\u0010\u0006\u001a\u00020\u0004J\u0006\u0010\u0007\u001a\u00020\u0004J\u000e\u0010\n\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\bJ\u000e\u0010\r\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\u000bJ\u001e\u0010\u0012\u001a\u00020\u00042\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u0011J\u001e\u0010\u0013\u001a\u00020\u00042\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u0011J\u0006\u0010\u0014\u001a\u00020\u0004R\u0014\u0010\u0016\u001a\u00020\u00158\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017R\u0014\u0010\u0019\u001a\u00020\u00188\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u001aR\u001e\u0010\u001d\u001a\f\u0012\b\u0012\u00060\u001cR\u00020��0\u001b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\u001eR\u0016\u0010 \u001a\u00020\u001f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b \u0010!R\u0014\u0010#\u001a\u00020\"8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b#\u0010$R\u0014\u0010&\u001a\u00020%8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b&\u0010'R\u0014\u0010)\u001a\u00020(8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b)\u0010*R\u0017\u0010,\u001a\u00020+8\u0006¢\u0006\f\n\u0004\b,\u0010-\u001a\u0004\b.\u0010/¨\u00064"}, d2 = {"Lcom/autel/drone/sdk/pbprotocol/ProtoDispatcher;", "", "Ljava/lang/Thread;", "thread", "", "stopThread", "open", Headers.HEAD_VALUE_CONNECTION_CLOSE, "Lcom/autel/drone/sdk/pbprotocol/interaction/msg/BaseProtoMsg;", "msg", "sendMsg", "Lcom/autel/drone/sdk/pbprotocol/interaction/listener/IProtoConnectListener;", "listener", "setConnectionListener", "", "msgType", "deviceId", "Lcom/autel/drone/sdk/pbprotocol/interaction/listener/OnProtoMsgReceiveListener;", "addProtoMsgReceiveListener", "removeProtoMsgReceiveListener", "removeAllReceiveListener", "Lcom/autel/drone/sdk/pbprotocol/interaction/config/Config;", "mConfig", "Lcom/autel/drone/sdk/pbprotocol/interaction/config/Config;", "Lcom/autel/drone/sdk/pbprotocol/ProtoSocketService;", "mAutelTranslate", "Lcom/autel/drone/sdk/pbprotocol/ProtoSocketService;", "", "Lcom/autel/drone/sdk/pbprotocol/ProtoDispatcher$IOThread;", "mThreads", "Ljava/util/List;", "", "isRunning", "Z", "Lkotlinx/coroutines/CoroutineScope;", "coroutineScope", "Lkotlinx/coroutines/CoroutineScope;", "Lcom/autel/drone/sdk/pbprotocol/MessageProcessor;", "messageProcessor", "Lcom/autel/drone/sdk/pbprotocol/MessageProcessor;", "Lcom/autel/drone/sdk/pbprotocol/HeartbeatProcessor;", "heartbeatProcessor", "Lcom/autel/drone/sdk/pbprotocol/HeartbeatProcessor;", "Lcom/autel/base/proguard/h1;", "type", "Lcom/autel/base/proguard/h1;", "getType", "()Lcom/autel/base/proguard/h1;", "<init>", "(ILcom/autel/base/proguard/h1;Lcom/autel/drone/sdk/pbprotocol/interaction/config/Config;)V", "Companion", "IOThread", "protocol_release"})
/* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/pbprotocol/ProtoDispatcher.class */
public final class ProtoDispatcher {

    @NotNull
    public static final Companion Companion = new Companion(null);

    @NotNull
    private static final String CLASS_NAME = "[ProtoDispatcher]";

    @NotNull
    private static final String TAG = "MSDK_PROTO";

    @NotNull
    private static final String ERROR_TAG = "MSDK_PROTO_ERROR";

    @NotNull
    private static final String RECEIVE_THREAD = "RECEIVE_THREAD";

    @NotNull
    private static final String APP_HEART_THREAD = "APP_HEART_THREAD";

    @NotNull
    private static final String TIME_OUT = "TIME_OUT";

    @NotNull
    private final h1 type;

    @NotNull
    private final Config mConfig;

    @NotNull
    private final ProtoSocketService mAutelTranslate;

    @NotNull
    private final List<IOThread> mThreads;
    private boolean isRunning;

    @NotNull
    private final CoroutineScope coroutineScope;

    @NotNull
    private final MessageProcessor messageProcessor;

    @NotNull
    private final HeartbeatProcessor heartbeatProcessor;

    @Metadata(mv = {1, 5, 1}, k = 1, xi = 48, d1 = {"��\u0014\n\u0002\u0018\u0002\n\u0002\u0010��\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\b\u0086\u0003\u0018��2\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n��R\u000e\u0010\u0005\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n��R\u000e\u0010\u0006\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n��R\u000e\u0010\u0007\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n��R\u000e\u0010\b\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n��R\u000e\u0010\t\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n��¨\u0006\n"}, d2 = {"Lcom/autel/drone/sdk/pbprotocol/ProtoDispatcher$Companion;", "", "()V", ProtoDispatcher.APP_HEART_THREAD, "", "CLASS_NAME", "ERROR_TAG", ProtoDispatcher.RECEIVE_THREAD, "TAG", ProtoDispatcher.TIME_OUT, "protocol_release"})
    /* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/pbprotocol/ProtoDispatcher$Companion.class */
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    @Metadata(mv = {1, 5, 1}, k = 1, xi = 48, d1 = {"�� \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n��\n\u0002\u0010\u000e\n��\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\b\u0086\u0004\u0018��2\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\u0006\u0010\t\u001a\u00020\nJ\b\u0010\u000b\u001a\u00020\nH\u0016R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n��R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n��\u001a\u0004\b\u0007\u0010\b¨\u0006\f"}, d2 = {"Lcom/autel/drone/sdk/pbprotocol/ProtoDispatcher$IOThread;", "Ljava/lang/Thread;", "tag", "", "mRunning", "", "(Lcom/autel/drone/sdk/pbprotocol/ProtoDispatcher;Ljava/lang/String;Z)V", "getTag", "()Ljava/lang/String;", "cancel", "", "run", "protocol_release"})
    /* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/pbprotocol/ProtoDispatcher$IOThread.class */
    public final class IOThread extends Thread {

        @NotNull
        private final String tag;
        private boolean mRunning;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public IOThread(@NotNull ProtoDispatcher protoDispatcher, String str, boolean z) {
            super(str);
            Intrinsics.checkNotNullParameter(protoDispatcher, "this$0");
            Intrinsics.checkNotNullParameter(str, "tag");
            ProtoDispatcher.this = protoDispatcher;
            this.tag = str;
            this.mRunning = z;
        }

        public /* synthetic */ IOThread(String str, boolean z, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this(ProtoDispatcher.this, str, (i & 2) != 0 ? true : z);
        }

        @NotNull
        public final String getTag() {
            return this.tag;
        }

        public final void cancel() {
            this.mRunning = false;
        }

        /*  JADX ERROR: JadxRuntimeException in pass: SimplifyVisitor
            jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v27 long, still in use, count: 1, list:
              (r0v27 long) from 0x0099: MOVE (r0v34 ?? I:??[long, double]) = (r0v27 long) A[TRY_ENTER]
            	at jadx.core.utils.InsnRemover.removeSsaVar(InsnRemover.java:162)
            	at jadx.core.utils.InsnRemover.unbindResult(InsnRemover.java:127)
            	at jadx.core.utils.InsnRemover.unbindInsn(InsnRemover.java:91)
            	at jadx.core.utils.InsnRemover.unbindArgUsage(InsnRemover.java:174)
            	at jadx.core.utils.InsnRemover.unbindAllArgs(InsnRemover.java:106)
            	at jadx.core.utils.InsnRemover.unbindInsn(InsnRemover.java:90)
            	at jadx.core.dex.visitors.SimplifyVisitor.simplifyIf(SimplifyVisitor.java:280)
            	at jadx.core.dex.visitors.SimplifyVisitor.simplifyInsn(SimplifyVisitor.java:138)
            	at jadx.core.dex.visitors.SimplifyVisitor.simplifyBlock(SimplifyVisitor.java:86)
            	at jadx.core.dex.visitors.SimplifyVisitor.visit(SimplifyVisitor.java:71)
            */
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r0v29, types: [int] */
        /* JADX WARN: Type inference failed for: r0v30 */
        /* JADX WARN: Type inference failed for: r0v34, types: [long] */
        /* JADX WARN: Type inference failed for: r0v41 */
        /* JADX WARN: Type inference failed for: r0v42 */
        /* JADX WARN: Type inference failed for: r0v46 */
        /* JADX WARN: Type inference failed for: r0v52 */
        /* JADX WARN: Type inference failed for: r0v53 */
        /* JADX WARN: Type inference failed for: r0v54 */
        /* JADX WARN: Type inference failed for: r1v16, types: [com.autel.drone.sdk.pbprotocol.ProtoDispatcher$IOThread, java.lang.Exception] */
        /* JADX WARN: Type inference failed for: r1v25, types: [com.autel.drone.sdk.pbprotocol.ProtoDispatcher$IOThread, java.lang.Exception] */
        @Override // java.lang.Thread, java.lang.Runnable
        public void run() throws java.lang.InterruptedException, java.io.IOException {
            /*
                Method dump skipped, instructions count: 273
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: com.autel.drone.sdk.pbprotocol.ProtoDispatcher.IOThread.run():void");
        }
    }

    public ProtoDispatcher(int i, @NotNull h1 h1Var, @NotNull Config config) {
        Intrinsics.checkNotNullParameter(h1Var, "type");
        Intrinsics.checkNotNullParameter(config, "mConfig");
        this.type = h1Var;
        this.mConfig = config;
        ProtoSocketService protoSocketService = new ProtoSocketService(config.getIp(), config.getPort(), config.getSendPort(), config.getPacketSize());
        this.mAutelTranslate = protoSocketService;
        this.mThreads = new ArrayList();
        this.isRunning = true;
        this.coroutineScope = CoroutineScopeKt.CoroutineScope(Dispatchers.getIO());
        this.messageProcessor = new MessageProcessor(protoSocketService);
        this.heartbeatProcessor = new HeartbeatProcessor(i, h1Var);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v10, types: [java.lang.Thread, java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r0v11 */
    /* JADX WARN: Type inference failed for: r0v12 */
    /* JADX WARN: Type inference failed for: r0v4 */
    /* JADX WARN: Type inference failed for: r0v5, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r0v9, types: [java.lang.Thread] */
    private final void stopThread(Thread thread) throws InterruptedException {
        ?? r0;
        ?? r02;
        try {
            r02 = thread;
            r02.interrupt();
            r0 = r02;
        } catch (Exception unused) {
            String str = "[ProtoDispatcher][stopThread]interrupt exception: " + r02.getMessage();
            String str2 = "MSDK_PROTO_ERROR";
            SDKLog.e(str2, str);
            r0 = str2;
        }
        try {
            r0 = thread;
            r0.join();
        } catch (Exception unused2) {
            SDKLog.e("MSDK_PROTO_ERROR", "[ProtoDispatcher][stopThread]join exception: " + r0.getMessage());
        }
    }

    @NotNull
    public final h1 getType() {
        return this.type;
    }

    public final void open() {
        SDKLog.i("MSDK_PROTO", "[ProtoDispatcher][open] " + this.mConfig);
        this.mAutelTranslate.open();
        this.heartbeatProcessor.doActive();
        this.isRunning = true;
        this.mThreads.add(new IOThread(RECEIVE_THREAD, false, 2, null));
        this.mThreads.add(new IOThread(TIME_OUT, false, 2, null));
        if (this.type == h1.DEV_DRONE) {
            this.mThreads.add(new IOThread(APP_HEART_THREAD, false, 2, null));
        }
        for (IOThread iOThread : this.mThreads) {
            SDKLog.i("MSDK_PROTO", "[ProtoDispatcher][open] thread start name " + iOThread.getName());
            iOThread.start();
        }
    }

    public final void close() {
        SDKLog.i("MSDK_PROTO", "[ProtoDispatcher][close]");
        this.messageProcessor.doInactive();
        this.heartbeatProcessor.doInactive();
        this.isRunning = false;
        try {
            Thread.sleep(100L);
        } catch (Exception unused) {
        }
        this.mAutelTranslate.close();
        CoroutineScopeKt.cancel$default(this.coroutineScope, (CancellationException) null, 1, (Object) null);
        for (IOThread iOThread : this.mThreads) {
            iOThread.cancel();
            stopThread(iOThread);
        }
    }

    public final void sendMsg(@NotNull BaseProtoMsg baseProtoMsg) {
        Intrinsics.checkNotNullParameter(baseProtoMsg, "msg");
        this.messageProcessor.send(baseProtoMsg);
        if (baseProtoMsg.getHeadType() == HeaderType.REQUEST) {
            Config config = this.mConfig;
            AutelMessageOuterClass.AutelMessage autelMessage = baseProtoMsg.getAutelMessage();
            SDKLog.i("MSDK_PROTO", "[ProtoDispatcher][sendMsg] " + config + " [msg]: " + baseProtoMsg + ",data:" + (autelMessage == null ? null : autelMessage.getData()));
        }
    }

    public final void setConnectionListener(@NotNull IProtoConnectListener iProtoConnectListener) {
        Intrinsics.checkNotNullParameter(iProtoConnectListener, "listener");
        this.heartbeatProcessor.setConnectStateListener(iProtoConnectListener);
    }

    public final void addProtoMsgReceiveListener(int i, int i2, @NotNull OnProtoMsgReceiveListener onProtoMsgReceiveListener) {
        Intrinsics.checkNotNullParameter(onProtoMsgReceiveListener, "listener");
        this.messageProcessor.addReceiveListener(i, i2, onProtoMsgReceiveListener);
    }

    public final void removeProtoMsgReceiveListener(int i, int i2, @NotNull OnProtoMsgReceiveListener onProtoMsgReceiveListener) {
        Intrinsics.checkNotNullParameter(onProtoMsgReceiveListener, "listener");
        this.messageProcessor.removeReceiveListener(i, i2, onProtoMsgReceiveListener);
    }

    public final void removeAllReceiveListener() {
        this.messageProcessor.removeAllReceiveListener();
    }
}
