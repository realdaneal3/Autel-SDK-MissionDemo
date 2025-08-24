package com.autel.drone.sdk.pbprotocol;

import autel.protocol.AutelMessageOuterClass;
import com.autel.drone.sdk.log.SDKLog;
import com.autel.drone.sdk.pbprotocol.constants.Constants;
import com.autel.drone.sdk.pbprotocol.interaction.msg.BaseProtoMsg;
import com.autel.drone.sdk.pbprotocol.interaction.msg.HeaderType;
import com.google.protobuf.UninitializedMessageException;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv = {1, 5, 1}, bv = {}, k = 3, d1 = {"��\n\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n��\u0010\u0002\u001a\u00020\u0001*\u00020��H\u008a@"}, d2 = {"Lkotlinx/coroutines/CoroutineScope;", "", "<anonymous>"})
@DebugMetadata(f = "ProtoDispatcher.kt", l = {}, i = {}, s = {}, n = {}, m = "invokeSuspend", c = "com.autel.drone.sdk.pbprotocol.ProtoDispatcher$IOThread$run$1$1")
/* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/pbprotocol/ProtoDispatcher$IOThread$run$1$1.class */
public final class ProtoDispatcher$IOThread$run$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public int label;
    public final /* synthetic */ ProtoDispatcher this$0;
    public final /* synthetic */ AutelMessageOuterClass.AutelMessage $it;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ProtoDispatcher$IOThread$run$1$1(ProtoDispatcher protoDispatcher, AutelMessageOuterClass.AutelMessage autelMessage, Continuation<? super ProtoDispatcher$IOThread$run$1$1> continuation) {
        super(2, continuation);
        this.this$0 = protoDispatcher;
        this.$it = autelMessage;
    }

    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) throws UninitializedMessageException {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        BaseProtoMsg baseProtoMsgTransformResponseMsg = this.this$0.messageProcessor.transformResponseMsg(this.$it);
        if (baseProtoMsgTransformResponseMsg != null) {
            ProtoDispatcher protoDispatcher = this.this$0;
            if (baseProtoMsgTransformResponseMsg.getHeadType() == HeaderType.RESPONSE) {
                SDKLog.i(Constants.MSDK_PROTO_TAG, "[ProtoDispatcher][receiveMsg] " + protoDispatcher.mConfig + " [msg]: " + baseProtoMsgTransformResponseMsg);
            }
            BaseProtoMsg baseProtoMsgHandleRead = protoDispatcher.heartbeatProcessor.handleRead(baseProtoMsgTransformResponseMsg);
            if (baseProtoMsgHandleRead != null) {
                protoDispatcher.messageProcessor.handleRead(baseProtoMsgHandleRead);
            }
        }
        return Unit.INSTANCE;
    }

    @NotNull
    public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
        return new ProtoDispatcher$IOThread$run$1$1(this.this$0, this.$it, continuation);
    }

    @Nullable
    public final Object invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
        return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
    }
}
