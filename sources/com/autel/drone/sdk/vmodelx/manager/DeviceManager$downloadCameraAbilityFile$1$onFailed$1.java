package com.autel.drone.sdk.vmodelx.manager;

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
@DebugMetadata(f = "DeviceManager.kt", l = {904}, i = {}, s = {}, n = {}, m = "invokeSuspend", c = "com.autel.drone.sdk.vmodelx.manager.DeviceManager$downloadCameraAbilityFile$1$onFailed$1")
/* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/vmodelx/manager/DeviceManager$downloadCameraAbilityFile$1$onFailed$1.class */
public final class DeviceManager$downloadCameraAbilityFile$1$onFailed$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public int label;
    public final /* synthetic */ DeviceManager this$0;
    public final /* synthetic */ String $model;
    public final /* synthetic */ String $version;
    public final /* synthetic */ String $oldVersion;
    public final /* synthetic */ String $sourcePath;
    public final /* synthetic */ int $retryCount;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DeviceManager$downloadCameraAbilityFile$1$onFailed$1(DeviceManager deviceManager, String str, String str2, String str3, String str4, int i, Continuation<? super DeviceManager$downloadCameraAbilityFile$1$onFailed$1> continuation) {
        super(2, continuation);
        this.this$0 = deviceManager;
        this.$model = str;
        this.$version = str2;
        this.$oldVersion = str3;
        this.$sourcePath = str4;
        this.$retryCount = i;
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
        this.this$0.downloadCameraAbilityFile(this.$model, this.$version, this.$oldVersion, this.$sourcePath, this.$retryCount - 1);
        return Unit.INSTANCE;
    }

    @NotNull
    public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
        return new DeviceManager$downloadCameraAbilityFile$1$onFailed$1(this.this$0, this.$model, this.$version, this.$oldVersion, this.$sourcePath, this.$retryCount, continuation);
    }

    @Nullable
    public final Object invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
        return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
    }
}
