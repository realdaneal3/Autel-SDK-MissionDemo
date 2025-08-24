package com.autel.drone.sdk.vmodelx.rtk.qianxun;

import android.content.Context;
import android.content.Intent;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Log;
import com.autel.drone.sdk.vmodelx.SDKManager;
import com.qxwz.sdk.configs.AccountInfo;
import com.qxwz.sdk.configs.OssConfig;
import com.qxwz.sdk.configs.SDKConfig;
import com.qxwz.sdk.core.ActivateResult;
import com.qxwz.sdk.core.CapInfo;
import com.qxwz.sdk.core.IRtcmSDKCallback;
import com.qxwz.sdk.core.RtcmSDKManager;
import com.qxwz.sdk.types.KeyType;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.DelayKt;
import kotlinx.coroutines.Dispatchers;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv = {1, 5, 1}, k = 1, xi = 48, d1 = {"��P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n��\n\u0002\u0018\u0002\n��\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\t\n��\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n��\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0012\n\u0002\b\u000b\b\u0016\u0018�� ,2\u00020\u0001:\u0003+,-B\u0005¢\u0006\u0002\u0010\u0002J\u0006\u0010\u0015\u001a\u00020\u0016J\u0006\u0010\u0017\u001a\u00020\u0016J\u0006\u0010\u0018\u001a\u00020\u000bJ\u0006\u0010\u0019\u001a\u00020\u0016J\u001e\u0010\u001a\u001a\u00020\u00162\u0006\u0010\u001b\u001a\u00020\u001c2\f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u001f0\u001eH\u0016J\u0018\u0010 \u001a\u00020\u00162\u0006\u0010!\u001a\u00020\u001c2\u0006\u0010\"\u001a\u00020#H\u0016J\u0018\u0010$\u001a\u00020\u00162\u0006\u0010\u001b\u001a\u00020\u001c2\u0006\u0010%\u001a\u00020\u001cH\u0016J\u0010\u0010&\u001a\u00020\u00162\u0006\u0010\u001b\u001a\u00020\u001cH\u0016J\u0018\u0010'\u001a\u00020\u00162\u0006\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rJ\u000e\u0010(\u001a\u00020\u00162\u0006\u0010)\u001a\u00020#J\b\u0010*\u001a\u00020\u0016H\u0002R\u0010\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u0082\u000e¢\u0006\u0002\n��R\u0014\u0010\u0005\u001a\u00020\u0004X\u0086D¢\u0006\b\n��\u001a\u0004\b\u0006\u0010\u0007R\u0010\u0010\b\u001a\u00020\u0004X\u0082D¢\u0006\u0004\n\u0002\b\tR\u000e\u0010\n\u001a\u00020\u000bX\u0082\u000e¢\u0006\u0002\n��R\u0010\u0010\f\u001a\u0004\u0018\u00010\rX\u0082\u000e¢\u0006\u0002\n��R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u000e¢\u0006\u0002\n��R\u000e\u0010\u0010\u001a\u00020\u000fX\u0082\u000e¢\u0006\u0002\n��R\u000e\u0010\u0011\u001a\u00020\u000fX\u0082\u000e¢\u0006\u0002\n��R\u000e\u0010\u0012\u001a\u00020\u000fX\u0082\u000e¢\u0006\u0002\n��R\u000e\u0010\u0013\u001a\u00020\u0014X\u0082\u000e¢\u0006\u0002\n��¨\u0006."}, d2 = {"Lcom/autel/drone/sdk/vmodelx/rtk/qianxun/QianxunRTKManager;", "Lcom/qxwz/sdk/core/IRtcmSDKCallback;", "()V", "GPGGA", "", "NEED_CAP_INACTIVE", "getNEED_CAP_INACTIVE", "()Ljava/lang/String;", "TAG", "TAG$1", "authInfo", "Lcom/autel/drone/sdk/vmodelx/rtk/qianxun/AuthInfo;", "callback", "Lcom/autel/drone/sdk/vmodelx/rtk/qianxun/QianxunRTKManager$Callback;", "isFlag", "", "isQianXunAuthed", "isQianXunAuthing", "isStart", "startTime", "", "activate", "", "destory", "getAuthInfo", "init", "onAuth", "code", "", "caps", "", "Lcom/qxwz/sdk/core/CapInfo;", "onData", "dataType", "data", "", "onStart", "capId", "onStatus", "setAuthInfo", "setGPGGA", "bytes", "startRequestRTKData", "Callback", "Companion", "Holder", "expose_release"})
/* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/vmodelx/rtk/qianxun/QianxunRTKManager.class */
public class QianxunRTKManager implements IRtcmSDKCallback {

    @NotNull
    public static final Companion Companion = new Companion(null);

    @NotNull
    private static final String CLASS_NAME = "[RTKManager]";

    @NotNull
    public static final String TAG = "RTKManager";

    @NotNull
    private static final String DSK = "D2k4942jg6br6c";

    @NotNull
    private static final String DSS = "2498fac96aff70b6";

    @NotNull
    private static final String DEVICE_ID = "AU1660705691";

    @NotNull
    private static final String DEVICE_TYPE = "Evo2_RTK";

    @NotNull
    private static final String DSK_1 = "D48k18hc5s8g";

    @NotNull
    private static final String DSS_1 = "ec59b45e0428d7bda3e2a36cc8b65b75a7804a40c31ad99721a4348783099304";

    @NotNull
    private static final String DEVICE_ID_1 = "Autel1234";

    @NotNull
    private static final String DEVICE_TYPE_1 = "Evo2_RTK";

    @NotNull
    private static final String DSK_2 = "D48k190r0bde";

    @NotNull
    private static final String DSS_2 = "d7c8297208fe068be39d376e1e22947298a0bb3b72cdb82d78209f1df57197c2";

    @NotNull
    private static final String DEVICE_ID_2 = "SN1234567890";

    @NotNull
    private static final String DEVICE_TYPE_2 = "Evo2_RTK";
    private boolean isStart;
    private boolean isFlag;

    @Nullable
    private String GPGGA;

    @NotNull
    private AuthInfo authInfo;
    private boolean isQianXunAuthing;
    private boolean isQianXunAuthed;

    @Nullable
    private Callback callback;

    @NotNull
    private final String TAG$1 = "RTK_Net";

    @NotNull
    private final String NEED_CAP_INACTIVE = "CAP_INACTIVE";
    private long startTime = System.currentTimeMillis();

    @Metadata(mv = {1, 5, 1}, k = 1, xi = 48, d1 = {"�� \n\u0002\u0018\u0002\n\u0002\u0010��\n��\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0012\n��\bf\u0018��2\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&J\u0010\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u0006H&J\u0012\u0010\u0007\u001a\u00020\u00032\b\u0010\b\u001a\u0004\u0018\u00010\tH&¨\u0006\n"}, d2 = {"Lcom/autel/drone/sdk/vmodelx/rtk/qianxun/QianxunRTKManager$Callback;", "", "onAuthedSuccess", "", "onErrorCodeCallback", "code", "", "onQianxunDiffData", "data", "", "expose_release"})
    /* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/vmodelx/rtk/qianxun/QianxunRTKManager$Callback.class */
    public interface Callback {
        void onQianxunDiffData(@Nullable byte[] bArr);

        void onErrorCodeCallback(int i);

        void onAuthedSuccess();
    }

    @Metadata(mv = {1, 5, 1}, k = 1, xi = 48, d1 = {"��\u001a\n\u0002\u0018\u0002\n\u0002\u0010��\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u000e\n\u0002\u0018\u0002\n��\b\u0086\u0003\u0018��2\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0006\u0010\u0012\u001a\u00020\u0013R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n��R\u000e\u0010\u0005\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n��R\u000e\u0010\u0006\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n��R\u000e\u0010\u0007\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n��R\u000e\u0010\b\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n��R\u000e\u0010\t\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n��R\u000e\u0010\n\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n��R\u000e\u0010\u000b\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n��R\u000e\u0010\f\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n��R\u000e\u0010\r\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n��R\u000e\u0010\u000e\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n��R\u000e\u0010\u000f\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n��R\u000e\u0010\u0010\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n��R\u000e\u0010\u0011\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n��¨\u0006\u0014"}, d2 = {"Lcom/autel/drone/sdk/vmodelx/rtk/qianxun/QianxunRTKManager$Companion;", "", "()V", "CLASS_NAME", "", "DEVICE_ID", "DEVICE_ID_1", "DEVICE_ID_2", "DEVICE_TYPE", "DEVICE_TYPE_1", "DEVICE_TYPE_2", "DSK", "DSK_1", "DSK_2", "DSS", "DSS_1", "DSS_2", "TAG", "getInstance", "Lcom/autel/drone/sdk/vmodelx/rtk/qianxun/QianxunRTKManager;", "expose_release"})
    /* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/vmodelx/rtk/qianxun/QianxunRTKManager$Companion.class */
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final QianxunRTKManager getInstance() {
            return Holder.INSTANCE.getInstance();
        }
    }

    @Metadata(mv = {1, 5, 1}, k = 1, xi = 48, d1 = {"��\u0014\n\u0002\u0018\u0002\n\u0002\u0010��\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÂ\u0002\u0018��2\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n��\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lcom/autel/drone/sdk/vmodelx/rtk/qianxun/QianxunRTKManager$Holder;", "", "()V", "instance", "Lcom/autel/drone/sdk/vmodelx/rtk/qianxun/QianxunRTKManager;", "getInstance", "()Lcom/autel/drone/sdk/vmodelx/rtk/qianxun/QianxunRTKManager;", "expose_release"})
    /* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/vmodelx/rtk/qianxun/QianxunRTKManager$Holder.class */
    public static final class Holder {

        @NotNull
        public static final Holder INSTANCE = new Holder();

        @NotNull
        private static final QianxunRTKManager instance = new QianxunRTKManager();

        private Holder() {
        }

        @NotNull
        public final QianxunRTKManager getInstance() {
            return instance;
        }
    }

    @Metadata(mv = {1, 5, 1}, bv = {}, k = 3, d1 = {"��\n\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n��\u0010\u0002\u001a\u00020\u0001*\u00020��H\u008a@"}, d2 = {"Lkotlinx/coroutines/CoroutineScope;", "", "<anonymous>"})
    @DebugMetadata(f = "QianxunRTKManager.kt", l = {140}, i = {}, s = {}, n = {}, m = "invokeSuspend", c = "com.autel.drone.sdk.vmodelx.rtk.qianxun.QianxunRTKManager$init$1")
    /* renamed from: com.autel.drone.sdk.vmodelx.rtk.qianxun.QianxunRTKManager$init$1, reason: invalid class name */
    /* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/vmodelx/rtk/qianxun/QianxunRTKManager$init$1.class */
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public int label;

        public AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                this.label = 1;
                if (DelayKt.delay(2000L, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            QianxunRTKManager.this.isQianXunAuthed = false;
            RtcmSDKManager.getInstance().cleanup();
            QianxunRTKManager qianxunRTKManager = QianxunRTKManager.this;
            qianxunRTKManager.setAuthInfo(qianxunRTKManager.authInfo, QianxunRTKManager.this.callback);
            return Unit.INSTANCE;
        }

        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return QianxunRTKManager.this.new AnonymousClass1(continuation);
        }

        @Nullable
        public final Object invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
            return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Metadata(mv = {1, 5, 1}, bv = {}, k = 3, d1 = {"��\n\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n��\u0010\u0002\u001a\u00020\u0001*\u00020��H\u008a@"}, d2 = {"Lkotlinx/coroutines/CoroutineScope;", "", "<anonymous>"})
    @DebugMetadata(f = "QianxunRTKManager.kt", l = {}, i = {}, s = {}, n = {}, m = "invokeSuspend", c = "com.autel.drone.sdk.vmodelx.rtk.qianxun.QianxunRTKManager$init$2")
    /* renamed from: com.autel.drone.sdk.vmodelx.rtk.qianxun.QianxunRTKManager$init$2, reason: invalid class name */
    /* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/vmodelx/rtk/qianxun/QianxunRTKManager$init$2.class */
    public static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public int label;

        public AnonymousClass2(Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) throws IllegalStateException, NoSuchAlgorithmException, InvalidKeyException {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            QianXunDSKSetting.setQianXunDSK(QianxunRTKManager.this.authInfo.key, QianxunRTKManager.this.authInfo.secret);
            return Unit.INSTANCE;
        }

        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return QianxunRTKManager.this.new AnonymousClass2(continuation);
        }

        @Nullable
        public final Object invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
            return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Metadata(mv = {1, 5, 1}, bv = {}, k = 3, d1 = {"��\n\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n��\u0010\u0002\u001a\u00020\u0001*\u00020��H\u008a@"}, d2 = {"Lkotlinx/coroutines/CoroutineScope;", "", "<anonymous>"})
    @DebugMetadata(f = "QianxunRTKManager.kt", l = {}, i = {}, s = {}, n = {}, m = "invokeSuspend", c = "com.autel.drone.sdk.vmodelx.rtk.qianxun.QianxunRTKManager$onAuth$1")
    /* renamed from: com.autel.drone.sdk.vmodelx.rtk.qianxun.QianxunRTKManager$onAuth$1, reason: invalid class name and case insensitive filesystem */
    /* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/vmodelx/rtk/qianxun/QianxunRTKManager$onAuth$1.class */
    public static final class C00631 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public int label;
        public final /* synthetic */ int $code;

        @Metadata(mv = {1, 5, 1}, bv = {}, k = 3, d1 = {"��\n\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n��\u0010\u0002\u001a\u00020\u0001*\u00020��H\u008a@"}, d2 = {"Lkotlinx/coroutines/CoroutineScope;", "", "<anonymous>"})
        @DebugMetadata(f = "QianxunRTKManager.kt", l = {234}, i = {}, s = {}, n = {}, m = "invokeSuspend", c = "com.autel.drone.sdk.vmodelx.rtk.qianxun.QianxunRTKManager$onAuth$1$1")
        /* renamed from: com.autel.drone.sdk.vmodelx.rtk.qianxun.QianxunRTKManager$onAuth$1$1, reason: invalid class name and collision with other inner class name */
        /* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/vmodelx/rtk/qianxun/QianxunRTKManager$onAuth$1$1.class */
        public static final class C00051 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
            public int label;
            public final /* synthetic */ QianxunRTKManager this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C00051(QianxunRTKManager qianxunRTKManager, Continuation<? super C00051> continuation) {
                super(2, continuation);
                this.this$0 = qianxunRTKManager;
            }

            @Nullable
            public final Object invokeSuspend(@NotNull Object obj) {
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.label;
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    this.label = 1;
                    if (DelayKt.delay(3000L, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                if (this.this$0.isFlag) {
                    this.this$0.isQianXunAuthed = false;
                    Log.i(this.this$0.TAG$1, "RTK 重新鉴权 ");
                    RtcmSDKManager.getInstance().cleanup();
                    this.this$0.init();
                }
                return Unit.INSTANCE;
            }

            @NotNull
            public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
                return new C00051(this.this$0, continuation);
            }

            @Nullable
            public final Object invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
                return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C00631(int i, Continuation<? super C00631> continuation) {
            super(2, continuation);
            this.$code = i;
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            Context applicationContext;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            Log.i(QianxunRTKManager.this.TAG$1, "start --- QXWZ_SDK_STAT_AUTH_SUCC ");
            int iStart = RtcmSDKManager.getInstance().start(1);
            Log.i(QianxunRTKManager.this.TAG$1, "start result " + iStart + " isFlag:" + QianxunRTKManager.this.isFlag);
            if (iStart == -208) {
                Intent intent = new Intent(QianxunRTKManager.this.getNEED_CAP_INACTIVE());
                Context sContext = SDKManager.Companion.get().getSContext();
                if (sContext != null && (applicationContext = sContext.getApplicationContext()) != null) {
                    applicationContext.sendBroadcast(intent);
                }
            }
            if (iStart < 0) {
                BuildersKt.launch$default(CoroutineScopeKt.CoroutineScope(Dispatchers.getIO()), (CoroutineContext) null, (CoroutineStart) null, new C00051(QianxunRTKManager.this, null), 3, (Object) null);
                Callback callback = QianxunRTKManager.this.callback;
                if (callback != null) {
                    callback.onErrorCodeCallback(this.$code);
                }
            } else {
                Callback callback2 = QianxunRTKManager.this.callback;
                if (callback2 != null) {
                    callback2.onAuthedSuccess();
                }
            }
            return Unit.INSTANCE;
        }

        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return QianxunRTKManager.this.new C00631(this.$code, continuation);
        }

        @Nullable
        public final Object invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
            return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Metadata(mv = {1, 5, 1}, bv = {}, k = 3, d1 = {"��\n\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n��\u0010\u0002\u001a\u00020\u0001*\u00020��H\u008a@"}, d2 = {"Lkotlinx/coroutines/CoroutineScope;", "", "<anonymous>"})
    @DebugMetadata(f = "QianxunRTKManager.kt", l = {250}, i = {}, s = {}, n = {}, m = "invokeSuspend", c = "com.autel.drone.sdk.vmodelx.rtk.qianxun.QianxunRTKManager$onAuth$2")
    /* renamed from: com.autel.drone.sdk.vmodelx.rtk.qianxun.QianxunRTKManager$onAuth$2, reason: invalid class name and case insensitive filesystem */
    /* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/vmodelx/rtk/qianxun/QianxunRTKManager$onAuth$2.class */
    public static final class C00642 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public int label;
        public final /* synthetic */ int $code;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C00642(int i, Continuation<? super C00642> continuation) {
            super(2, continuation);
            this.$code = i;
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                this.label = 1;
                if (DelayKt.delay(2000L, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            Log.i(QianxunRTKManager.this.TAG$1, "auto error  code : " + this.$code + "  init rtk again!!");
            RtcmSDKManager.getInstance().cleanup();
            QianxunRTKManager.this.init();
            return Unit.INSTANCE;
        }

        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return QianxunRTKManager.this.new C00642(this.$code, continuation);
        }

        @Nullable
        public final Object invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
            return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    public QianxunRTKManager() {
        AuthInfo authInfo = new AuthInfo();
        this.authInfo = authInfo;
        authInfo.key = DSK;
        authInfo.secret = DSS;
        authInfo.deviceType = "Evo2_RTK";
        authInfo.deviceId = DEVICE_ID;
    }

    private final void startRequestRTKData() {
        new Thread() { // from class: com.autel.drone.sdk.vmodelx.rtk.qianxun.QianxunRTKManager.startRequestRTKData.1
            @Override // java.lang.Thread, java.lang.Runnable
            public void run() {
                while (QianxunRTKManager.this.isStart) {
                    if (QianxunRTKManager.this.isFlag && QianxunRTKManager.this.GPGGA != null) {
                        RtcmSDKManager.getInstance().sendGga(QianxunRTKManager.this.GPGGA);
                    }
                    SystemClock.sleep(1000L);
                }
            }
        }.start();
    }

    /* renamed from: activate$lambda-0, reason: not valid java name */
    private static final void m11447activate$lambda0(QianxunRTKManager qianxunRTKManager, int i, List list) {
        Intrinsics.checkNotNullParameter(qianxunRTKManager, "this$0");
        Intrinsics.checkNotNullParameter(list, "list");
        if (list.size() > 0) {
            ActivateResult activateResult = (ActivateResult) list.get(0);
            Log.i(qianxunRTKManager.TAG$1, "activate:" + activateResult.getResult() + " capID " + activateResult.getCapId());
            if (1 == activateResult.getCapId() && 102 == activateResult.getResult()) {
                Log.i(qianxunRTKManager.TAG$1, "activate start result " + RtcmSDKManager.getInstance().start(1));
            }
        }
    }

    @NotNull
    public final String getNEED_CAP_INACTIVE() {
        return this.NEED_CAP_INACTIVE;
    }

    @NotNull
    public final AuthInfo getAuthInfo() {
        return this.authInfo;
    }

    public final void setAuthInfo(@NotNull AuthInfo authInfo, @Nullable Callback callback) {
        Intrinsics.checkNotNullParameter(authInfo, "authInfo");
        this.authInfo = authInfo;
        authInfo.key = authInfo.key;
        authInfo.secret = authInfo.secret;
        authInfo.deviceType = authInfo.deviceType;
        authInfo.deviceId = authInfo.deviceId;
        this.startTime = System.currentTimeMillis();
        this.callback = callback;
        init();
    }

    public final void init() {
        AuthInfo authInfo = this.authInfo;
        if (authInfo == null || TextUtils.isEmpty(authInfo.deviceId) || TextUtils.isEmpty(this.authInfo.secret) || TextUtils.isEmpty(this.authInfo.deviceType) || TextUtils.isEmpty(this.authInfo.key)) {
            Log.i(this.TAG$1, "查询到的千寻账号为空");
            Callback callback = this.callback;
            if (callback == null) {
                return;
            }
            callback.onErrorCodeCallback(-5000);
            return;
        }
        if (this.isQianXunAuthing) {
            Log.i(this.TAG$1, "qianxun authing .........");
            return;
        }
        if (this.isQianXunAuthed) {
            Log.i(this.TAG$1, "qianxun is already authed !!");
            return;
        }
        AccountInfo accountInfoBuild = AccountInfo.builder().setKeyType(KeyType.QXWZ_SDK_KEY_TYPE_DSK).setKey(this.authInfo.key).setSecret(this.authInfo.secret).setDeviceId(this.authInfo.deviceId).setDeviceType(this.authInfo.deviceType).build();
        int iInit = RtcmSDKManager.getInstance().init(SDKConfig.builder().setAccountInfo(accountInfoBuild).setRtcmSDKCallback(this).setOssConfig(OssConfig.builder().setHeartbeatInterval(30).setRetryInterval(20).build()).build());
        this.isQianXunAuthing = true;
        int iAuth = RtcmSDKManager.getInstance().auth();
        Log.i(this.TAG$1, "-----init:" + iInit + " auth result -> " + iAuth);
        if (iAuth == 0 || iInit == 0) {
            if (TextUtils.isEmpty(this.authInfo.key) || TextUtils.isEmpty(this.authInfo.secret)) {
                return;
            }
            BuildersKt.launch$default(CoroutineScopeKt.CoroutineScope(Dispatchers.getIO()), (CoroutineContext) null, (CoroutineStart) null, new AnonymousClass2(null), 3, (Object) null);
            return;
        }
        Callback callback2 = this.callback;
        if (callback2 != null) {
            callback2.onErrorCodeCallback(iAuth);
        }
        BuildersKt.launch$default(CoroutineScopeKt.CoroutineScope(Dispatchers.getIO()), (CoroutineContext) null, (CoroutineStart) null, new AnonymousClass1(null), 3, (Object) null);
    }

    public final void activate() {
        RtcmSDKManager.getInstance().activate(new int[]{1}, (v1, v2) -> {
            m11447activate$lambda0(r1, v1, v2);
        });
    }

    public final void destory() {
        Log.i(this.TAG$1, "-----destory----");
        this.isStart = false;
        this.isFlag = false;
        this.isQianXunAuthing = false;
        this.isQianXunAuthed = false;
        RtcmSDKManager.getInstance().cleanup();
    }

    public final void setGPGGA(@NotNull byte[] bArr) {
        Intrinsics.checkNotNullParameter(bArr, "bytes");
        String str = new String(bArr, Charsets.UTF_8);
        this.GPGGA = str;
        Log.i(this.TAG$1, "receiver rtk data: " + str + " len:" + bArr.length);
        this.isFlag = true;
    }

    public void onData(int i, @NotNull byte[] bArr) {
        Intrinsics.checkNotNullParameter(bArr, "data");
        Log.i(this.TAG$1, "data.length:" + bArr.length);
        Callback callback = this.callback;
        if (callback == null) {
            return;
        }
        callback.onQianxunDiffData(bArr);
    }

    public void onStatus(int i) {
        Log.i(this.TAG$1, "onStatus: code " + i);
    }

    public void onAuth(int i, @NotNull List<CapInfo> list) {
        Intrinsics.checkNotNullParameter(list, "caps");
        this.isQianXunAuthing = false;
        Log.i(this.TAG$1, "onAuth: code " + i);
        if (i == 201) {
            this.isQianXunAuthed = true;
            BuildersKt.launch$default(CoroutineScopeKt.CoroutineScope(Dispatchers.getIO()), (CoroutineContext) null, (CoroutineStart) null, new C00631(i, null), 3, (Object) null);
            return;
        }
        this.isQianXunAuthed = false;
        BuildersKt.launch$default(CoroutineScopeKt.CoroutineScope(Dispatchers.getIO()), (CoroutineContext) null, (CoroutineStart) null, new C00642(i, null), 3, (Object) null);
        Callback callback = this.callback;
        if (callback == null) {
            return;
        }
        callback.onErrorCodeCallback(i);
    }

    public void onStart(int i, int i2) {
        Log.i(this.TAG$1, "onStart: code " + i);
        if (i == 101) {
            Log.i(this.TAG$1, "onStart, start successfully.");
            this.isStart = true;
            startRequestRTKData();
        } else {
            this.isStart = false;
            Callback callback = this.callback;
            if (callback == null) {
                return;
            }
            callback.onErrorCodeCallback(i);
        }
    }
}
