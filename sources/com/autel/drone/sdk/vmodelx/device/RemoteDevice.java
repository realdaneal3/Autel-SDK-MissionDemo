package com.autel.drone.sdk.vmodelx.device;

import com.autel.base.proguard.h1;
import com.autel.drone.sdk.pbprotocol.ProtoProtocol;
import com.autel.drone.sdk.pbprotocol.interaction.config.Config;
import com.autel.drone.sdk.vmodelx.interfaces.IAutelRemoteDevice;
import com.autel.drone.sdk.vmodelx.interfaces.IKeyManager;
import com.autel.drone.sdk.vmodelx.interfaces.IStatesCacheManager;
import com.autel.drone.sdk.vmodelx.manager.KeyManager;
import com.autel.drone.sdk.vmodelx.manager.StatesCacheManager;
import com.autel.drone.sdk.vmodelx.module.fileservice.FileUtils;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.MainCoroutineDispatcher;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv = {1, 5, 1}, bv = {}, k = 1, d1 = {"��<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n��\n\u0002\u0018\u0002\n��\n\u0002\u0018\u0002\n��\n\u0002\u0010\b\n��\n\u0002\u0018\u0002\n��\n\u0002\u0018\u0002\n��\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010\u0002\n\u0002\b\u000f\u0018��2\u00020\u0001B\u000f\u0012\u0006\u0010\u0013\u001a\u00020\b¢\u0006\u0004\b\u001d\u0010\u001eJ\b\u0010\u0003\u001a\u00020\u0002H\u0016J\b\u0010\u0005\u001a\u00020\u0004H\u0016J\b\u0010\u0007\u001a\u00020\u0006H\u0016J\b\u0010\t\u001a\u00020\bH\u0016J\b\u0010\u000b\u001a\u00020\nH\u0016J\b\u0010\r\u001a\u00020\fH\u0016J\u001c\u0010\u0012\u001a\u00020\u00102\u0012\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u00100\u000eH\u0016R\u0017\u0010\u0013\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u0018\u0010\u0017\u001a\u0004\u0018\u00010\f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018R\u0018\u0010\u0019\u001a\u0004\u0018\u00010\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0019\u0010\u001aR\u0018\u0010\u001b\u001a\u0004\u0018\u00010\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001b\u0010\u001c¨\u0006\u001f"}, d2 = {"Lcom/autel/drone/sdk/vmodelx/device/RemoteDevice;", "Lcom/autel/drone/sdk/vmodelx/interfaces/IAutelRemoteDevice;", "Lcom/autel/base/proguard/h1;", "type", "Lcom/autel/drone/sdk/vmodelx/interfaces/IKeyManager;", "getKeyManager", "Lcom/autel/drone/sdk/vmodelx/interfaces/IStatesCacheManager;", "getStatesCacheManager", "", "deviceNumber", "Lcom/autel/drone/sdk/pbprotocol/interaction/config/Config;", "getConfig", "Lcom/autel/drone/sdk/pbprotocol/ProtoProtocol;", "getProtoProtocol", "Lkotlin/Function1;", "", "", "onSuccess", "getRemoteSn", "id", "I", "getId", "()I", "protoProtocol", "Lcom/autel/drone/sdk/pbprotocol/ProtoProtocol;", "keyManager", "Lcom/autel/drone/sdk/vmodelx/interfaces/IKeyManager;", "statesCacheManager", "Lcom/autel/drone/sdk/vmodelx/interfaces/IStatesCacheManager;", "<init>", "(I)V", "expose_release"})
/* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/vmodelx/device/RemoteDevice.class */
public final class RemoteDevice implements IAutelRemoteDevice {
    private final int id;

    @Nullable
    private ProtoProtocol protoProtocol;

    @Nullable
    private IKeyManager keyManager;

    @Nullable
    private IStatesCacheManager statesCacheManager;

    @Metadata(mv = {1, 5, 1}, bv = {}, k = 3, d1 = {"��\n\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n��\u0010\u0002\u001a\u00020\u0001*\u00020��H\u008a@"}, d2 = {"Lkotlinx/coroutines/CoroutineScope;", "", "<anonymous>"})
    @DebugMetadata(f = "RemoteDevice.kt", l = {75}, i = {}, s = {}, n = {}, m = "invokeSuspend", c = "com.autel.drone.sdk.vmodelx.device.RemoteDevice$getRemoteSn$1")
    /* renamed from: com.autel.drone.sdk.vmodelx.device.RemoteDevice$getRemoteSn$1, reason: invalid class name */
    /* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/vmodelx/device/RemoteDevice$getRemoteSn$1.class */
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public int label;
        public final /* synthetic */ Function1<String, Unit> $onSuccess;

        @Metadata(mv = {1, 5, 1}, bv = {}, k = 3, d1 = {"��\n\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n��\u0010\u0002\u001a\u00020\u0001*\u00020��H\u008a@"}, d2 = {"Lkotlinx/coroutines/CoroutineScope;", "", "<anonymous>"})
        @DebugMetadata(f = "RemoteDevice.kt", l = {}, i = {}, s = {}, n = {}, m = "invokeSuspend", c = "com.autel.drone.sdk.vmodelx.device.RemoteDevice$getRemoteSn$1$1")
        /* renamed from: com.autel.drone.sdk.vmodelx.device.RemoteDevice$getRemoteSn$1$1, reason: invalid class name and collision with other inner class name */
        /* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/vmodelx/device/RemoteDevice$getRemoteSn$1$1.class */
        public static final class C00001 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
            public int label;
            public final /* synthetic */ Function1<String, Unit> $onSuccess;
            public final /* synthetic */ String $deviceSequence;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public C00001(Function1<? super String, Unit> function1, String str, Continuation<? super C00001> continuation) {
                super(2, continuation);
                this.$onSuccess = function1;
                this.$deviceSequence = str;
            }

            @Nullable
            public final Object invokeSuspend(@NotNull Object obj) {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                this.$onSuccess.invoke(this.$deviceSequence);
                return Unit.INSTANCE;
            }

            @NotNull
            public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
                return new C00001(this.$onSuccess, this.$deviceSequence, continuation);
            }

            @Nullable
            public final Object invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
                return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public AnonymousClass1(Function1<? super String, Unit> function1, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$onSuccess = function1;
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) throws Throwable {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                String fileToString = FileUtils.readFileToString("/mnt/vendor/persist/data/.SnFile");
                Intrinsics.checkNotNullExpressionValue(fileToString, "readFileToString(\"/mnt/v…or/persist/data/.SnFile\")");
                MainCoroutineDispatcher main = Dispatchers.getMain();
                C00001 c00001 = new C00001(this.$onSuccess, fileToString, null);
                this.label = 1;
                if (BuildersKt.withContext(main, c00001, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }

        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return new AnonymousClass1(this.$onSuccess, continuation);
        }

        @Nullable
        public final Object invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
            return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    public RemoteDevice(int i) {
        this.id = i;
    }

    public final int getId() {
        return this.id;
    }

    @Override // com.autel.drone.sdk.vmodelx.interfaces.IBaseDevice
    @NotNull
    public h1 type() {
        return h1.DEV_REMOTER;
    }

    @Override // com.autel.drone.sdk.vmodelx.interfaces.IBaseDevice
    @NotNull
    public IKeyManager getKeyManager() {
        if (this.keyManager == null) {
            this.keyManager = new KeyManager(getProtoProtocol(), getStatesCacheManager());
        }
        IKeyManager iKeyManager = this.keyManager;
        Intrinsics.checkNotNull(iKeyManager);
        return iKeyManager;
    }

    @Override // com.autel.drone.sdk.vmodelx.interfaces.IBaseDevice
    @NotNull
    public IStatesCacheManager getStatesCacheManager() {
        if (this.statesCacheManager == null) {
            this.statesCacheManager = new StatesCacheManager();
        }
        IStatesCacheManager iStatesCacheManager = this.statesCacheManager;
        if (iStatesCacheManager != null) {
            return iStatesCacheManager;
        }
        throw new NullPointerException("null cannot be cast to non-null type com.autel.drone.sdk.vmodelx.interfaces.IStatesCacheManager");
    }

    @Override // com.autel.drone.sdk.vmodelx.interfaces.IBaseDevice
    public int deviceNumber() {
        return this.id;
    }

    @Override // com.autel.drone.sdk.vmodelx.interfaces.IBaseDevice
    @NotNull
    public Config getConfig() {
        return new Config(Config.PROTOCOL_UDP, "127.0.0.1", Config.REMOTE_PORT, Config.REMOTE_SEND_PORT, 8192);
    }

    @Override // com.autel.drone.sdk.vmodelx.interfaces.IBaseDevice
    @NotNull
    public ProtoProtocol getProtoProtocol() {
        if (this.protoProtocol == null) {
            this.protoProtocol = new ProtoProtocol(type(), deviceNumber(), getConfig());
        }
        ProtoProtocol protoProtocol = this.protoProtocol;
        Intrinsics.checkNotNull(protoProtocol);
        return protoProtocol;
    }

    @Override // com.autel.drone.sdk.vmodelx.interfaces.IAutelRemoteDevice
    public void getRemoteSn(@NotNull Function1<? super String, Unit> function1) {
        Intrinsics.checkNotNullParameter(function1, "onSuccess");
        BuildersKt.launch$default(CoroutineScopeKt.CoroutineScope(Dispatchers.getIO()), (CoroutineContext) null, (CoroutineStart) null, new AnonymousClass1(function1, null), 3, (Object) null);
    }
}
