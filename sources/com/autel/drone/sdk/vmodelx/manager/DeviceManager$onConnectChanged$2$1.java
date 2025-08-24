package com.autel.drone.sdk.vmodelx.manager;

import com.autel.drone.sdk.vmodelx.device.IAutelDroneListener;
import com.autel.drone.sdk.vmodelx.interfaces.IAutelDroneDevice;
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
@DebugMetadata(f = "DeviceManager.kt", l = {}, i = {}, s = {}, n = {}, m = "invokeSuspend", c = "com.autel.drone.sdk.vmodelx.manager.DeviceManager$onConnectChanged$2$1")
/* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/vmodelx/manager/DeviceManager$onConnectChanged$2$1.class */
public final class DeviceManager$onConnectChanged$2$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public int label;
    public final /* synthetic */ DeviceManager this$0;
    public final /* synthetic */ IAutelDroneDevice $drone;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DeviceManager$onConnectChanged$2$1(DeviceManager deviceManager, IAutelDroneDevice iAutelDroneDevice, Continuation<? super DeviceManager$onConnectChanged$2$1> continuation) {
        super(2, continuation);
        this.this$0 = deviceManager;
        this.$drone = iAutelDroneDevice;
    }

    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        List<IAutelDroneListener> list = this.this$0.droneListenerList;
        IAutelDroneDevice iAutelDroneDevice = this.$drone;
        for (IAutelDroneListener iAutelDroneListener : list) {
            iAutelDroneListener.onDroneChangedListener(false, iAutelDroneDevice);
            iAutelDroneListener.onCameraAbilityFetchListener(false);
        }
        return Unit.INSTANCE;
    }

    @NotNull
    public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
        return new DeviceManager$onConnectChanged$2$1(this.this$0, this.$drone, continuation);
    }

    @Nullable
    public final Object invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
        return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
    }
}
