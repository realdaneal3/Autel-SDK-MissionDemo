package com.autel.drone.sdk.vmodelx.manager;

import com.autel.drone.sdk.vmodelx.interfaces.IAutelDroneDevice;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.DelayKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv = {1, 5, 1}, bv = {}, k = 3, d1 = {"��\n\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n��\u0010\u0002\u001a\u00020\u0001*\u00020��H\u008a@"}, d2 = {"Lkotlinx/coroutines/CoroutineScope;", "", "<anonymous>"})
@DebugMetadata(f = "DeviceManager.kt", l = {702}, i = {}, s = {}, n = {}, m = "invokeSuspend", c = "com.autel.drone.sdk.vmodelx.manager.DeviceManager$getDroneDeviceInfo$1$onSuccess$1$1$4")
/* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/vmodelx/manager/DeviceManager$getDroneDeviceInfo$1$onSuccess$1$1$4.class */
public final class DeviceManager$getDroneDeviceInfo$1$onSuccess$1$1$4 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public int label;
    public final /* synthetic */ int $retryCount;
    public final /* synthetic */ DeviceManager this$0;
    public final /* synthetic */ IAutelDroneDevice $device;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DeviceManager$getDroneDeviceInfo$1$onSuccess$1$1$4(int i, DeviceManager deviceManager, IAutelDroneDevice iAutelDroneDevice, Continuation<? super DeviceManager$getDroneDeviceInfo$1$onSuccess$1$1$4> continuation) {
        super(2, continuation);
        this.$retryCount = i;
        this.this$0 = deviceManager;
        this.$device = iAutelDroneDevice;
    }

    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            this.label = 1;
            if (DelayKt.delay(1000L, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        int i2 = this.$retryCount;
        if (i2 > 0) {
            this.this$0.getDroneDeviceInfo(this.$device, i2 - 1);
        }
        return Unit.INSTANCE;
    }

    @NotNull
    public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
        return new DeviceManager$getDroneDeviceInfo$1$onSuccess$1$1$4(this.$retryCount, this.this$0, this.$device, continuation);
    }

    @Nullable
    public final Object invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
        return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
    }
}
