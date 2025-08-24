package com.autel.drone.sdk.vmodelx.utils;

import com.autel.drone.sdk.vmodelx.manager.keyvalue.callback.CommonCallbacks;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.key.base.AutelKey;
import java.util.Map;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.CoroutineScope;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv = {1, 5, 1}, bv = {}, k = 3, d1 = {"��\n\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n��\u0010\u0002\u001a\u00020\u0001*\u00020��H\u008a@"}, d2 = {"Lkotlinx/coroutines/CoroutineScope;", "", "<anonymous>"})
@DebugMetadata(f = "DataMockUtils.kt", l = {}, i = {}, s = {}, n = {}, m = "invokeSuspend", c = "com.autel.drone.sdk.vmodelx.utils.DataMockUtils$createTimerTask$1$run$1$job$1")
/* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/vmodelx/utils/DataMockUtils$createTimerTask$1$run$1$job$1.class */
public final class DataMockUtils$createTimerTask$1$run$1$job$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public int label;
    public final /* synthetic */ Ref.ObjectRef<Object> $result;
    public final /* synthetic */ Map.Entry<AutelKey<Object>, CommonCallbacks.KeyListener<Object>> $map;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public DataMockUtils$createTimerTask$1$run$1$job$1(Ref.ObjectRef<Object> objectRef, Map.Entry<? extends AutelKey<Object>, ? extends CommonCallbacks.KeyListener<Object>> entry, Continuation<? super DataMockUtils$createTimerTask$1$run$1$job$1> continuation) {
        super(2, continuation);
        this.$result = objectRef;
        this.$map = entry;
    }

    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        Ref.ObjectRef<Object> objectRef = this.$result;
        Object obj2 = objectRef.element;
        if (obj2 != null) {
            this.$map.getValue().onValueChange(objectRef.element, obj2);
        }
        return Unit.INSTANCE;
    }

    @NotNull
    public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
        return new DataMockUtils$createTimerTask$1$run$1$job$1(this.$result, this.$map, continuation);
    }

    @Nullable
    public final Object invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
        return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
    }
}
