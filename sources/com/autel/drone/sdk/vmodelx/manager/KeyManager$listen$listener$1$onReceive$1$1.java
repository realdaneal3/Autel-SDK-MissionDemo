package com.autel.drone.sdk.vmodelx.manager;

import com.autel.drone.sdk.pbprotocol.interaction.msg.BaseProtoMsg;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.callback.CommonCallbacks;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.key.base.AutelKey;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv = {1, 5, 1}, bv = {}, k = 3, d1 = {"��\f\n��\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n��\u0010\u0003\u001a\u00020\u0002\"\u0004\b��\u0010��*\u00020\u0001H\u008a@"}, d2 = {"Result", "Lkotlinx/coroutines/CoroutineScope;", "", "<anonymous>"})
@DebugMetadata(f = "KeyManager.kt", l = {}, i = {}, s = {}, n = {}, m = "invokeSuspend", c = "com.autel.drone.sdk.vmodelx.manager.KeyManager$listen$listener$1$onReceive$1$1")
/* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/vmodelx/manager/KeyManager$listen$listener$1$onReceive$1$1.class */
public final class KeyManager$listen$listener$1$onReceive$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public int label;
    public final /* synthetic */ Result $result;
    public final /* synthetic */ KeyManager this$0;
    public final /* synthetic */ AutelKey<Result> $key;
    public final /* synthetic */ BaseProtoMsg $msg;
    public final /* synthetic */ CommonCallbacks.KeyListener<Result> $callback;
    public final /* synthetic */ Result $oldValue;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public KeyManager$listen$listener$1$onReceive$1$1(Result result, KeyManager keyManager, AutelKey<Result> autelKey, BaseProtoMsg baseProtoMsg, CommonCallbacks.KeyListener<Result> keyListener, Result result2, Continuation<? super KeyManager$listen$listener$1$onReceive$1$1> continuation) {
        super(2, continuation);
        this.$result = result;
        this.this$0 = keyManager;
        this.$key = autelKey;
        this.$msg = baseProtoMsg;
        this.$callback = keyListener;
        this.$oldValue = result2;
    }

    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        Result result = this.$result;
        if (result != 0) {
            this.$callback.onValueChange(this.$oldValue, result);
        }
        KeyManager keyManager = this.this$0;
        String str = this.$key.getKeyInfo().keyName;
        Intrinsics.checkNotNullExpressionValue(str, "key.keyInfo.keyName");
        keyManager.showReportLog(str, this.$msg, this.$result);
        return Unit.INSTANCE;
    }

    @NotNull
    public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
        return new KeyManager$listen$listener$1$onReceive$1$1(this.$result, this.this$0, this.$key, this.$msg, this.$callback, this.$oldValue, continuation);
    }

    @Nullable
    public final Object invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
        return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
    }
}
