package com.autel.drone.sdk.pbprotocol;

import autel.protocol.AutelMessageOuterClass;
import com.autel.drone.sdk.pbprotocol.interaction.msg.BaseProtoMsg;
import java.io.IOException;
import java.util.List;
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
@DebugMetadata(f = "MessageProcessor.kt", l = {}, i = {}, s = {}, n = {}, m = "invokeSuspend", c = "com.autel.drone.sdk.pbprotocol.MessageProcessor$promoteAndExecute$1$1")
/* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/pbprotocol/MessageProcessor$promoteAndExecute$1$1.class */
public final class MessageProcessor$promoteAndExecute$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public int label;
    public final /* synthetic */ List<BaseProtoMsg> $executableCalls;
    public final /* synthetic */ MessageProcessor this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MessageProcessor$promoteAndExecute$1$1(List<BaseProtoMsg> list, MessageProcessor messageProcessor, Continuation<? super MessageProcessor$promoteAndExecute$1$1> continuation) {
        super(2, continuation);
        this.$executableCalls = list;
        this.this$0 = messageProcessor;
    }

    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) throws IOException {
        AutelMessageOuterClass.AutelMessage autelMessage;
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        List<BaseProtoMsg> list = this.$executableCalls;
        MessageProcessor messageProcessor = this.this$0;
        for (BaseProtoMsg baseProtoMsg : list) {
            if (baseProtoMsg != null && (autelMessage = baseProtoMsg.getAutelMessage()) != null) {
                messageProcessor.socketService.sendMsg(autelMessage);
                messageProcessor.finished(baseProtoMsg);
            }
            if ((baseProtoMsg == null ? null : baseProtoMsg.getMsgMonitor()) != null) {
                messageProcessor.mAckWaiting.add(baseProtoMsg);
            }
        }
        return Unit.INSTANCE;
    }

    @NotNull
    public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
        return new MessageProcessor$promoteAndExecute$1$1(this.$executableCalls, this.this$0, continuation);
    }

    @Nullable
    public final Object invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
        return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
    }
}
