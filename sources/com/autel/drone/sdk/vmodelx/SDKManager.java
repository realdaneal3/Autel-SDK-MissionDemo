package com.autel.drone.sdk.vmodelx;

import android.content.Context;
import com.autel.base.proguard.e1;
import com.autel.drone.sdk.libbase.callback.CallbackWithOneParam;
import com.autel.drone.sdk.libbase.error.AutelError;
import com.autel.drone.sdk.log.SDKLog;
import com.autel.drone.sdk.pbprotocol.constants.MessageTypeConstant;
import com.autel.drone.sdk.store.SDKStorage;
import com.autel.drone.sdk.vmodelx.constants.MmkvConstants;
import com.autel.drone.sdk.vmodelx.interfaces.IAutelLog;
import com.autel.drone.sdk.vmodelx.interfaces.IAutelStorage;
import com.autel.drone.sdk.vmodelx.interfaces.IDeviceManager;
import com.autel.drone.sdk.vmodelx.interfaces.ISDKManager;
import com.autel.drone.sdk.vmodelx.manager.DeviceManager;
import com.autel.drone.sdk.vmodelx.module.authority.AuthorityManager;
import com.autel.drone.sdk.vmodelx.module.authority.bean.AuthorityState;
import com.autel.drone.sdk.vmodelx.module.camera.CameraJsonFileUtils;
import com.autel.drone.sdk.vmodelx.module.camera.bean.GimbalTypeEnum;
import com.autel.drone.sdk.vmodelx.utils.AutelToastCenter;
import com.autel.module_player.player.AutelPlayerManager;
import com.autel.netty.AutelApplicationManager;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.Dispatchers;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv = {1, 5, 1}, k = 1, xi = 48, d1 = {"��N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n��\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0002\n��\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n��\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018�� )2\u00020\u0001:\u0002)*B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\b\u0010\u0015\u001a\u00020\u0016H\u0016J\b\u0010\u0017\u001a\u00020\u0018H\u0016J\b\u0010\u0019\u001a\u00020\u0006H\u0016J,\u0010\u001a\u001a\u00020\u00162\u0006\u0010\u001b\u001a\u00020\u000f2\u0006\u0010\u001c\u001a\u00020\f2\b\u0010\u001d\u001a\u0004\u0018\u00010\u001e2\b\u0010\u001f\u001a\u0004\u0018\u00010 H\u0016J\b\u0010!\u001a\u00020\u0016H\u0002J\b\u0010\"\u001a\u00020\fH\u0016J\u000e\u0010#\u001a\u00020\f2\u0006\u0010$\u001a\u00020%J\b\u0010&\u001a\u00020\u0016H\u0016J\u000e\u0010'\u001a\u00020\u00162\u0006\u0010(\u001a\u00020\u0006R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n��R\u001a\u0010\u0005\u001a\u00020\u0006X\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR\u000e\u0010\u000b\u001a\u00020\fX\u0082\u000e¢\u0006\u0002\n��R\u000e\u0010\r\u001a\u00020\fX\u0082\u000e¢\u0006\u0002\n��R\u001c\u0010\u000e\u001a\u0004\u0018\u00010\u000fX\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013R\u000e\u0010\u0014\u001a\u00020\fX\u0082\u000e¢\u0006\u0002\n��¨\u0006+"}, d2 = {"Lcom/autel/drone/sdk/vmodelx/SDKManager;", "Lcom/autel/drone/sdk/vmodelx/interfaces/ISDKManager;", "()V", "authorityManager", "Lcom/autel/drone/sdk/vmodelx/module/authority/AuthorityManager;", "gimbalDeviceType", "", "getGimbalDeviceType", "()Ljava/lang/String;", "setGimbalDeviceType", "(Ljava/lang/String;)V", "mInited", "", "mRegistered", "sContext", "Landroid/content/Context;", "getSContext", "()Landroid/content/Context;", "setSContext", "(Landroid/content/Context;)V", "supportH265Decoder", "destroy", "", "getDeviceManager", "Lcom/autel/drone/sdk/vmodelx/interfaces/IDeviceManager;", "getSDKVersion", "init", "ctx", "debug", "storage", "Lcom/autel/drone/sdk/vmodelx/interfaces/IAutelStorage;", "log", "Lcom/autel/drone/sdk/vmodelx/interfaces/IAutelLog;", "initH265DecoderSupport", "isRegistered", "isSdkValidate", "authorityState", "Lcom/autel/drone/sdk/vmodelx/module/authority/bean/AuthorityState;", "registerApp", "updateGimbalType", "gimbalType", "Companion", "Holder", "expose_release"})
/* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/vmodelx/SDKManager.class */
public final class SDKManager implements ISDKManager {

    @NotNull
    public static final Companion Companion = new Companion(null);

    @NotNull
    public static final String TAG = "SDKManager";

    @NotNull
    private final AuthorityManager authorityManager;
    private boolean mInited;
    private boolean mRegistered;
    private boolean supportH265Decoder;

    @Nullable
    private Context sContext;

    @NotNull
    private String gimbalDeviceType;

    @Metadata(mv = {1, 5, 1}, k = 1, xi = 48, d1 = {"��\u0018\n\u0002\u0018\u0002\n\u0002\u0010��\n\u0002\b\u0002\n\u0002\u0010\u000e\n��\n\u0002\u0018\u0002\n��\b\u0086\u0003\u0018��2\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\b\u0010\u0005\u001a\u00020\u0006H\u0007R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n��¨\u0006\u0007"}, d2 = {"Lcom/autel/drone/sdk/vmodelx/SDKManager$Companion;", "", "()V", "TAG", "", MessageTypeConstant.GET, "Lcom/autel/drone/sdk/vmodelx/SDKManager;", "expose_release"})
    /* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/vmodelx/SDKManager$Companion.class */
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @JvmStatic
        @NotNull
        public final SDKManager get() {
            return Holder.INSTANCE.getInstance();
        }
    }

    @Metadata(mv = {1, 5, 1}, k = 1, xi = 48, d1 = {"��\u0014\n\u0002\u0018\u0002\n\u0002\u0010��\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÂ\u0002\u0018��2\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n��\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lcom/autel/drone/sdk/vmodelx/SDKManager$Holder;", "", "()V", "instance", "Lcom/autel/drone/sdk/vmodelx/SDKManager;", "getInstance", "()Lcom/autel/drone/sdk/vmodelx/SDKManager;", "expose_release"})
    /* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/vmodelx/SDKManager$Holder.class */
    public static final class Holder {

        @NotNull
        public static final Holder INSTANCE = new Holder();

        @NotNull
        private static final SDKManager instance = new SDKManager(null);

        private Holder() {
        }

        @NotNull
        public final SDKManager getInstance() {
            return instance;
        }
    }

    @Metadata(mv = {1, 5, 1}, bv = {}, k = 3, d1 = {"��\n\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n��\u0010\u0002\u001a\u00020\u0001*\u00020��H\u008a@"}, d2 = {"Lkotlinx/coroutines/CoroutineScope;", "", "<anonymous>"})
    @DebugMetadata(f = "SDKManager.kt", l = {}, i = {}, s = {}, n = {}, m = "invokeSuspend", c = "com.autel.drone.sdk.vmodelx.SDKManager$init$2")
    /* renamed from: com.autel.drone.sdk.vmodelx.SDKManager$init$2, reason: invalid class name */
    /* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/vmodelx/SDKManager$init$2.class */
    public static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public int label;

        public AnonymousClass2(Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            new CameraJsonFileUtils().parseGimbalJsonFile(GimbalTypeEnum.Companion.find(SDKManager.this.getGimbalDeviceType()));
            return Unit.INSTANCE;
        }

        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return SDKManager.this.new AnonymousClass2(continuation);
        }

        @Nullable
        public final Object invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
            return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    private SDKManager() {
        AuthorityManager authorityManager = AuthorityManager.getInstance();
        Intrinsics.checkNotNullExpressionValue(authorityManager, "getInstance()");
        this.authorityManager = authorityManager;
        this.gimbalDeviceType = GimbalTypeEnum.XL801.getValue();
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x0056  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private final void initH265DecoderSupport() {
        /*
            r6 = this;
            int r0 = android.media.MediaCodecList.getCodecCount()
            r1 = r0
            r7 = r1
            r1 = r6
            r2 = 0
            r1.supportH265Decoder = r2
            r1 = 0
            r8 = r1
            if (r0 <= 0) goto L5b
        Lf:
            r0 = r8
            r1 = r0
            r2 = 1
            int r1 = r1 + r2
            r8 = r1
            android.media.MediaCodecInfo r0 = android.media.MediaCodecList.getCodecInfoAt(r0)
            r1 = r0
            r9 = r1
            boolean r0 = r0.isEncoder()
            if (r0 != 0) goto L56
            r0 = r9
            java.lang.String r0 = r0.getName()
            r1 = r0
            java.lang.String r2 = "codeInfo.name"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r2)
            java.lang.String r1 = "hevc"
            r2 = 0
            r3 = 2
            r4 = 0
            boolean r0 = kotlin.text.StringsKt.contains$default(r0, r1, r2, r3, r4)
            if (r0 == 0) goto L56
            r0 = r6
            r1 = r9
            java.lang.String r1 = r1.getName()
            r2 = r9
            boolean r2 = r2.isEncoder()
            r3 = r9
            java.lang.String[] r3 = r3.getSupportedTypes()
            java.lang.String r3 = java.util.Arrays.toString(r3)
            java.lang.String r1 = "found phone h265 support code:" + r1 + "-" + r2 + "-" + r3
            java.lang.String r2 = "SDKManager"
            r3 = r1; r1 = r2; r2 = r3; 
            com.autel.drone.sdk.log.SDKLog.i(r1, r2)
            r1 = 1
            r0.supportH265Decoder = r1
            goto L5b
        L56:
            r0 = r8
            r1 = r7
            if (r0 < r1) goto Lf
        L5b:
            int r0 = android.media.MediaCodecList.getCodecCount()
            java.lang.String r0 = "support code size " + r0 + ",all size:1"
            java.lang.String r1 = "SDKManager"
            r2 = r0; r0 = r1; r1 = r2; 
            com.autel.drone.sdk.log.SDKLog.d(r0, r1)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.autel.drone.sdk.vmodelx.SDKManager.initH265DecoderSupport():void");
    }

    @JvmStatic
    @NotNull
    public static final SDKManager get() {
        return Companion.get();
    }

    public /* synthetic */ SDKManager(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    @Nullable
    public final Context getSContext() {
        return this.sContext;
    }

    public final void setSContext(@Nullable Context context) {
        this.sContext = context;
    }

    @NotNull
    public final String getGimbalDeviceType() {
        return this.gimbalDeviceType;
    }

    public final void setGimbalDeviceType(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.gimbalDeviceType = str;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v16, types: [java.lang.Class<com.autel.base.proguard.e1>] */
    /* JADX WARN: Type inference failed for: r0v17, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r0v19, types: [com.autel.base.proguard.e1] */
    @Override // com.autel.drone.sdk.vmodelx.interfaces.ISDKManager
    public void init(@NotNull Context context, boolean z, @Nullable IAutelStorage iAutelStorage, @Nullable IAutelLog iAutelLog) {
        Intrinsics.checkNotNullParameter(context, "ctx");
        if (this.mInited) {
            return;
        }
        this.mInited = true;
        SDKStorage sDKStorage = SDKStorage.INSTANCE;
        sDKStorage.init(context, iAutelStorage);
        SDKLog.INSTANCE.init(z, iAutelLog);
        initH265DecoderSupport();
        this.sContext = context;
        IDeviceManager.DefaultImpls.init$default(DeviceManager.Companion.getDeviceManager(), context, false, 2, null);
        AutelApplicationManager.setAppContext(context);
        AutelToastCenter.init$default(AutelToastCenter.Companion.getInstance(), context, null, 2, null);
        AutelPlayerManager.getInstance().init(context, false);
        if (z) {
            ?? r0 = e1.class;
            synchronized (r0) {
                if (e1.l == null) {
                    e1.l = new e1();
                }
                r0 = e1.l;
            }
            r0.c();
        }
        String stringValue = sDKStorage.getStringValue(MmkvConstants.GIMBAL_DEVICE_TYPE, this.gimbalDeviceType);
        if (stringValue != null) {
            if ((stringValue.length() > 0) && !Intrinsics.areEqual(stringValue, getGimbalDeviceType())) {
                setGimbalDeviceType(stringValue);
            }
        }
        BuildersKt.launch$default(CoroutineScopeKt.CoroutineScope(Dispatchers.getIO()), (CoroutineContext) null, (CoroutineStart) null, new AnonymousClass2(null), 3, (Object) null);
    }

    @Override // com.autel.drone.sdk.vmodelx.interfaces.ISDKManager
    public void registerApp() {
        if (this.sContext == null) {
            return;
        }
        AuthorityManager authorityManager = this.authorityManager;
        Context sContext = getSContext();
        Context sContext2 = getSContext();
        authorityManager.startCheckKeyValidateState(sContext, sContext2 == null ? null : sContext2.getPackageName(), new CallbackWithOneParam<AuthorityState>() { // from class: com.autel.drone.sdk.vmodelx.SDKManager$registerApp$1$1
            @Override // com.autel.drone.sdk.libbase.callback.CallbackWithOneParam
            public void onSuccess(@NotNull AuthorityState authorityState) {
                Intrinsics.checkNotNullParameter(authorityState, "data");
                if (this.this$0.isSdkValidate(authorityState)) {
                    this.this$0.mRegistered = true;
                    IDeviceManager deviceManager = DeviceManager.Companion.getDeviceManager();
                    Context sContext3 = this.this$0.getSContext();
                    Intrinsics.checkNotNull(sContext3);
                    IDeviceManager.DefaultImpls.init$default(deviceManager, sContext3, false, 2, null);
                }
            }

            @Override // com.autel.drone.sdk.libbase.callback.CallbackWithOneParam
            public void onFailure(@Nullable AutelError autelError) {
                this.this$0.mRegistered = false;
            }
        });
    }

    @Override // com.autel.drone.sdk.vmodelx.interfaces.ISDKManager
    public boolean isRegistered() {
        return this.mRegistered;
    }

    public final boolean isSdkValidate(@NotNull AuthorityState authorityState) {
        Intrinsics.checkNotNullParameter(authorityState, "authorityState");
        return !authorityState.levelLessThan(AuthorityState.RESTRICTED);
    }

    @Override // com.autel.drone.sdk.vmodelx.interfaces.ISDKManager
    @NotNull
    public String getSDKVersion() {
        return "2.0.14";
    }

    @Override // com.autel.drone.sdk.vmodelx.interfaces.ISDKManager
    public void destroy() {
    }

    @Override // com.autel.drone.sdk.vmodelx.interfaces.ISDKManager
    @NotNull
    public IDeviceManager getDeviceManager() {
        return DeviceManager.Companion.getDeviceManager();
    }

    public final void updateGimbalType(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "gimbalType");
        SDKStorage.INSTANCE.setStringValue(MmkvConstants.GIMBAL_DEVICE_TYPE, str);
        this.gimbalDeviceType = str;
        new CameraJsonFileUtils().parseCameraJsonFile(str);
    }
}
