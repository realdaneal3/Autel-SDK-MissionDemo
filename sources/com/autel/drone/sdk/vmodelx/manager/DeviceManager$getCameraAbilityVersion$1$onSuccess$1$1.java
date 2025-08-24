package com.autel.drone.sdk.vmodelx.manager;

import com.autel.drone.sdk.store.IStorage;
import com.autel.drone.sdk.store.SDKStorage;
import com.autel.drone.sdk.vmodelx.constants.MmkvConstants;
import com.autel.drone.sdk.vmodelx.module.camera.CameraJsonFileUtils;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineStart;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv = {1, 5, 1}, bv = {}, k = 3, d1 = {"��\n\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n��\u0010\u0002\u001a\u00020\u0001*\u00020��H\u008a@"}, d2 = {"Lkotlinx/coroutines/CoroutineScope;", "", "<anonymous>"})
@DebugMetadata(f = "DeviceManager.kt", l = {}, i = {}, s = {}, n = {}, m = "invokeSuspend", c = "com.autel.drone.sdk.vmodelx.manager.DeviceManager$getCameraAbilityVersion$1$onSuccess$1$1")
/* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/vmodelx/manager/DeviceManager$getCameraAbilityVersion$1$onSuccess$1$1.class */
public final class DeviceManager$getCameraAbilityVersion$1$onSuccess$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public int label;
    public final /* synthetic */ DeviceManager this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DeviceManager$getCameraAbilityVersion$1$onSuccess$1$1(DeviceManager deviceManager, Continuation<? super DeviceManager$getCameraAbilityVersion$1$onSuccess$1$1> continuation) {
        super(2, continuation);
        this.this$0 = deviceManager;
    }

    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        String stringValue$default = IStorage.DefaultImpls.getStringValue$default(SDKStorage.INSTANCE, MmkvConstants.GIMBAL_DEVICE_TYPE, null, 2, null);
        CameraJsonFileUtils cameraJsonFileUtils = new CameraJsonFileUtils();
        if (stringValue$default == null || stringValue$default.length() == 0) {
            this.this$0.initLocalAssetGson();
        } else if (stringValue$default != null) {
            DeviceManager deviceManager = this.this$0;
            cameraJsonFileUtils.parseCameraJsonFile(stringValue$default);
            BuildersKt.launch$default(deviceManager.coroutineScope, (CoroutineContext) null, (CoroutineStart) null, new DeviceManager$getCameraAbilityVersion$1$onSuccess$1$1$1$1(deviceManager, null), 3, (Object) null);
            deviceManager.setCameraDeviceTypeGet(true);
        }
        return Unit.INSTANCE;
    }

    @NotNull
    public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
        return new DeviceManager$getCameraAbilityVersion$1$onSuccess$1$1(this.this$0, continuation);
    }

    @Nullable
    public final Object invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
        return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
    }
}
