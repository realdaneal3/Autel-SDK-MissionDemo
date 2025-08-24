package com.autel.drone.sdk.vmodelx.manager;

import autel.protocol.AutelMessageOuterClass;
import autel.protocol.DroneBaseParamModel;
import com.autel.base.proguard.h1;
import com.autel.drone.sdk.libbase.error.AutelStatusCode;
import com.autel.drone.sdk.libbase.error.IAutelCode;
import com.autel.drone.sdk.log.SDKLog;
import com.autel.drone.sdk.pbprotocol.ProtoProtocol;
import com.autel.drone.sdk.pbprotocol.interaction.listener.OnProtoMsgReceiveListener;
import com.autel.drone.sdk.pbprotocol.interaction.msg.BaseProtoMsg;
import com.autel.drone.sdk.pbprotocol.interaction.msg.HeaderType;
import com.autel.drone.sdk.pbprotocol.interaction.msg.ProtoMsgSendMonitor;
import com.autel.drone.sdk.store.IStorage;
import com.autel.drone.sdk.store.SDKStorage;
import com.autel.drone.sdk.vmodelx.constants.MmkvConstants;
import com.autel.drone.sdk.vmodelx.extensions.ProtoAnyExtensionKt;
import com.autel.drone.sdk.vmodelx.interfaces.IKeyManager;
import com.autel.drone.sdk.vmodelx.interfaces.IStatesCacheManager;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.callback.CommonCallbacks;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.converter.AutelEmptyConvert;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.converter.IAutelConverter;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.key.base.AutelActionKeyInfo;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.key.base.AutelKey;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.key.base.AutelKeyInfo;
import com.autel.drone.sdk.vmodelx.utils.ChineseConstants;
import com.autel.drone.sdk.vmodelx.utils.DataMockUtils;
import com.google.protobuf.Any;
import com.google.protobuf.UninitializedMessageException;
import io.netty.handler.ssl.SslContext;
import java.util.HashMap;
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
import kotlin.jvm.internal.Ref;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.Dispatchers;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv = {1, 5, 1}, k = 1, xi = 48, d1 = {"��¢\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n��\n\u0002\u0018\u0002\n��\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n��\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n��\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n��\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010��\n\u0002\b\u0006\u0018�� X2\u00020\u0001:\u0001XB\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J,\u0010\u0012\u001a\u00020\u0013\"\u0004\b��\u0010\u00142\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u0002H\u00140\u00162\u000e\u0010\u0017\u001a\n\u0012\u0004\u0012\u0002H\u0014\u0018\u00010\u000bH\u0016J*\u0010\u0018\u001a\u0004\u0018\u00010\u0019\"\u0004\b��\u0010\u00142\b\u0010\u001a\u001a\u0004\u0018\u00010\u001b2\u000e\u0010\u0017\u001a\n\u0012\u0004\u0012\u0002H\u0014\u0018\u00010\u001cH\u0002J\u001a\u0010\u001d\u001a\n\u0012\u0004\u0012\u00020\u001f\u0018\u00010\u001e2\b\u0010\u001a\u001a\u0004\u0018\u00010\u001bH\u0002J\u001c\u0010 \u001a\u00020\u001b2\n\u0010\u0015\u001a\u0006\u0012\u0002\b\u00030\u00162\u0006\u0010!\u001a\u00020\"H\u0002J\b\u0010#\u001a\u00020\"H\u0002J\u0012\u0010$\u001a\u00020%2\b\u0010\u001a\u001a\u0004\u0018\u00010\u001bH\u0002J*\u0010&\u001a\u00020\u0013\"\u0004\b��\u0010\u00142\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u0002H\u00140\u00162\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u0002H\u00140\u001cH\u0016J,\u0010'\u001a\u00020\u00132\u0010\u0010(\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00160\u001e2\u0010\u0010\u0017\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u001e0\u001cH\u0016J\u0010\u0010)\u001a\u00020%2\u0006\u0010*\u001a\u00020\u001fH\u0002J\u001a\u0010+\u001a\u00020%2\b\u0010,\u001a\u0004\u0018\u00010-2\u0006\u0010.\u001a\u00020\u0019H\u0002J\u0010\u0010/\u001a\u00020%2\u0006\u0010*\u001a\u00020\u001fH\u0002J\u001a\u00100\u001a\u00020%2\b\u0010,\u001a\u0004\u0018\u00010-2\u0006\u0010.\u001a\u00020\u0019H\u0002J\u0010\u00101\u001a\u00020%2\u0006\u0010.\u001a\u00020\u0019H\u0002J\u0010\u00102\u001a\u00020%2\u0006\u0010.\u001a\u00020\u0019H\u0002J\u0012\u00103\u001a\u00020%2\b\u0010,\u001a\u0004\u0018\u00010-H\u0002J*\u00104\u001a\u00020\u0013\"\u0004\b��\u0010\u00142\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u0002H\u00140\u00162\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u0002H\u00140\u000bH\u0016J:\u00105\u001a\u00020\u0013\"\u0004\b��\u0010\u00142\u000e\u0010\u0017\u001a\n\u0012\u0004\u0012\u0002H\u0014\u0018\u00010\u001c2\u0006\u00106\u001a\u0002072\b\u00108\u001a\u0004\u0018\u00010%2\b\u00109\u001a\u0004\u0018\u00010\u001bH\u0002J0\u0010:\u001a\u00020\u00132\b\u0010\u0017\u001a\u0004\u0018\u00010;2\u0006\u00106\u001a\u00020<2\n\b\u0002\u00108\u001a\u0004\u0018\u00010%2\b\u00109\u001a\u0004\u0018\u00010\u001bH\u0002J5\u0010=\u001a\u00020\u0013\"\u0004\b��\u0010\u00142\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u0002H\u00140\u001c2\b\u0010>\u001a\u0004\u0018\u0001H\u00142\b\u00109\u001a\u0004\u0018\u00010\u001bH\u0002¢\u0006\u0002\u0010?J\u001a\u0010@\u001a\u00020\u00132\u0006\u0010\u0017\u001a\u00020;2\b\u00109\u001a\u0004\u0018\u00010\u001bH\u0002JG\u0010A\u001a\u00020\u0013\"\u0004\b��\u0010B\"\u0004\b\u0001\u0010\u00142\u0012\u0010\u0015\u001a\u000e\u0012\u0004\u0012\u0002HB\u0012\u0004\u0012\u0002H\u00140C2\b\u0010D\u001a\u0004\u0018\u0001HB2\u000e\u0010\u0017\u001a\n\u0012\u0004\u0012\u0002H\u0014\u0018\u00010\u001cH\u0016¢\u0006\u0002\u0010EJA\u0010F\u001a\u00020\u0013\"\u0004\b��\u0010B2\u0012\u0010\u0015\u001a\u000e\u0012\u0004\u0012\u0002HB\u0012\u0004\u0012\u00020\"0C2\b\u0010D\u001a\u0004\u0018\u0001HB2\u000e\u0010\u0017\u001a\n\u0012\u0004\u0012\u00020\"\u0018\u00010\u001cH\u0016¢\u0006\u0002\u0010EJ\b\u0010G\u001a\u00020\u0013H\u0016J\b\u0010H\u001a\u00020\u0013H\u0016J)\u0010I\u001a\u00020\u0013\"\b\b��\u0010J*\u00020\u001b2\u0006\u00109\u001a\u0002HJ2\b\u0010K\u001a\u0004\u0018\u00010LH\u0002¢\u0006\u0002\u0010MJ)\u0010N\u001a\u00020\u0013\"\u0004\b��\u0010B2\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u0002HB0\u00162\u0006\u0010D\u001a\u0002HBH\u0016¢\u0006\u0002\u0010OJ3\u0010P\u001a\u00020\u0013\"\u0004\b��\u0010B2\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u0002HB0\u00162\u0006\u0010D\u001a\u0002HB2\b\u0010\u0017\u001a\u0004\u0018\u00010;H\u0016¢\u0006\u0002\u0010QJ>\u0010R\u001a\u00020\u00132\u0012\u0010(\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020S0\u00160\u001e2\f\u0010T\u001a\b\u0012\u0004\u0012\u00020S0\u001e2\u0012\u0010\u0017\u001a\u000e\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u001e\u0018\u00010\u001cH\u0016J\"\u0010U\u001a\u00020\u00132\u0006\u0010V\u001a\u00020%2\u0006\u00109\u001a\u00020\u001b2\b\u0010W\u001a\u0004\u0018\u00010SH\u0002R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n��R2\u0010\t\u001a&\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u000b\u0012\u0004\u0012\u00020\f0\nj\u0012\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u000b\u0012\u0004\u0012\u00020\f`\rX\u0082\u0004¢\u0006\u0002\n��R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n��\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n��\u001a\u0004\b\u0010\u0010\u0011¨\u0006Y"}, d2 = {"Lcom/autel/drone/sdk/vmodelx/manager/KeyManager;", "Lcom/autel/drone/sdk/vmodelx/interfaces/IKeyManager;", "protocol", "Lcom/autel/drone/sdk/pbprotocol/ProtoProtocol;", "statesCacheManager", "Lcom/autel/drone/sdk/vmodelx/interfaces/IStatesCacheManager;", "(Lcom/autel/drone/sdk/pbprotocol/ProtoProtocol;Lcom/autel/drone/sdk/vmodelx/interfaces/IStatesCacheManager;)V", "coroutineScope", "Lkotlinx/coroutines/CoroutineScope;", "listenerMap", "Ljava/util/HashMap;", "Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/callback/CommonCallbacks$KeyListener;", "Lcom/autel/drone/sdk/pbprotocol/interaction/listener/OnProtoMsgReceiveListener;", "Lkotlin/collections/HashMap;", "getProtocol", "()Lcom/autel/drone/sdk/pbprotocol/ProtoProtocol;", "getStatesCacheManager", "()Lcom/autel/drone/sdk/vmodelx/interfaces/IStatesCacheManager;", "cancelListen", "", "Result", SslContext.ALIAS, "Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/key/base/AutelKey;", "callback", "convertProtoData", "Lautel/protocol/AutelMessageOuterClass$RspMessage;", "dst", "Lcom/autel/drone/sdk/pbprotocol/interaction/msg/BaseProtoMsg;", "Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/callback/CommonCallbacks$CompletionCallbackWithParam;", "convertProtoMsg", "", "Lautel/protocol/DroneBaseParamModel$DroneParamResponse;", "createProtoMsg", "type", "", "getDeviceId", "getResultString", "", "getValue", "getValueList", "keyList", "jointBeanParseFail", "response", "jointDroneParamMessageResponseParseFail", "autelMessage", "Lautel/protocol/AutelMessageOuterClass$AutelMessage;", "rspMessage", "jointResponseCodeError", "jointResponseListNull", "jointRspMessageCodeError", "jointRspMessageDataParseFail", "jointRspMessageParseFail", "listen", "onFailCallback", "error", "Lcom/autel/drone/sdk/libbase/error/AutelStatusCode;", "errorMsg", "msg", "onFailWithNoData", "Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/callback/CommonCallbacks$CompletionCallback;", "Lcom/autel/drone/sdk/libbase/error/IAutelCode;", "onSuccessCallback", "bean", "(Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/callback/CommonCallbacks$CompletionCallbackWithParam;Ljava/lang/Object;Lcom/autel/drone/sdk/pbprotocol/interaction/msg/BaseProtoMsg;)V", "onSuccessWithNoData", "performAction", "Param", "Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/key/base/AutelKey$ActionKey;", "param", "(Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/key/base/AutelKey$ActionKey;Ljava/lang/Object;Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/callback/CommonCallbacks$CompletionCallbackWithParam;)V", "performAction2", "removeAllListen", "resetAllKeyStatesMap", "send", "T", "monitor", "Lcom/autel/drone/sdk/pbprotocol/interaction/msg/ProtoMsgSendMonitor;", "(Lcom/autel/drone/sdk/pbprotocol/interaction/msg/BaseProtoMsg;Lcom/autel/drone/sdk/pbprotocol/interaction/msg/ProtoMsgSendMonitor;)V", "setFrequencyReport", "(Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/key/base/AutelKey;Ljava/lang/Object;)V", "setValue", "(Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/key/base/AutelKey;Ljava/lang/Object;Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/callback/CommonCallbacks$CompletionCallback;)V", "setValueList", "", "paramList", "showReportLog", "keyName", "result", "Companion", "expose_release"})
/* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/vmodelx/manager/KeyManager.class */
public final class KeyManager implements IKeyManager {

    @NotNull
    public static final Companion Companion = new Companion(null);

    @NotNull
    private static final String CLASS_NAME = "[KeyManager]";

    @NotNull
    private static final String TAG = "MSDK_PROTO";

    @NotNull
    private static final String ERROR_TAG = "MSDK_PROTO_ERROR";
    private static final int GET = 0;
    private static final int SET = 1;
    private static final int OTHER = 2;

    @NotNull
    private final ProtoProtocol protocol;

    @NotNull
    private final IStatesCacheManager statesCacheManager;

    @NotNull
    private final CoroutineScope coroutineScope;

    @NotNull
    private final HashMap<CommonCallbacks.KeyListener<?>, OnProtoMsgReceiveListener> listenerMap;

    @Metadata(mv = {1, 5, 1}, k = 1, xi = 48, d1 = {"��\u001c\n\u0002\u0018\u0002\n\u0002\u0010��\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\b\u0086\u0003\u0018��2\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n��R\u000e\u0010\u0005\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n��R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082T¢\u0006\u0002\n��R\u000e\u0010\b\u001a\u00020\u0007X\u0082T¢\u0006\u0002\n��R\u000e\u0010\t\u001a\u00020\u0007X\u0082T¢\u0006\u0002\n��R\u000e\u0010\n\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n��¨\u0006\u000b"}, d2 = {"Lcom/autel/drone/sdk/vmodelx/manager/KeyManager$Companion;", "", "()V", "CLASS_NAME", "", "ERROR_TAG", "GET", "", "OTHER", "SET", "TAG", "expose_release"})
    /* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/vmodelx/manager/KeyManager$Companion.class */
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    @Metadata(mv = {1, 5, 1}, bv = {}, k = 3, d1 = {"��\f\n��\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n��\u0010\u0003\u001a\u00020\u0002\"\u0004\b��\u0010��*\u00020\u0001H\u008a@"}, d2 = {"Result", "Lkotlinx/coroutines/CoroutineScope;", "", "<anonymous>"})
    @DebugMetadata(f = "KeyManager.kt", l = {}, i = {}, s = {}, n = {}, m = "invokeSuspend", c = "com.autel.drone.sdk.vmodelx.manager.KeyManager$onSuccessCallback$1")
    /* renamed from: com.autel.drone.sdk.vmodelx.manager.KeyManager$onSuccessCallback$1, reason: invalid class name and case insensitive filesystem */
    /* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/vmodelx/manager/KeyManager$onSuccessCallback$1.class */
    public static final class C00251 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public int label;
        public final /* synthetic */ CommonCallbacks.CompletionCallbackWithParam<Result> $callback;
        public final /* synthetic */ Result $bean;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C00251(CommonCallbacks.CompletionCallbackWithParam<Result> completionCallbackWithParam, Result result, Continuation<? super C00251> continuation) {
            super(2, continuation);
            this.$callback = completionCallbackWithParam;
            this.$bean = result;
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            this.$callback.onSuccess(this.$bean);
            return Unit.INSTANCE;
        }

        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return new C00251(this.$callback, this.$bean, continuation);
        }

        @Nullable
        public final Object invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
            return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Metadata(mv = {1, 5, 1}, bv = {}, k = 3, d1 = {"��\n\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n��\u0010\u0002\u001a\u00020\u0001*\u00020��H\u008a@"}, d2 = {"Lkotlinx/coroutines/CoroutineScope;", "", "<anonymous>"})
    @DebugMetadata(f = "KeyManager.kt", l = {}, i = {}, s = {}, n = {}, m = "invokeSuspend", c = "com.autel.drone.sdk.vmodelx.manager.KeyManager$onSuccessWithNoData$1")
    /* renamed from: com.autel.drone.sdk.vmodelx.manager.KeyManager$onSuccessWithNoData$1, reason: invalid class name and case insensitive filesystem */
    /* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/vmodelx/manager/KeyManager$onSuccessWithNoData$1.class */
    public static final class C00261 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public int label;
        public final /* synthetic */ CommonCallbacks.CompletionCallback $callback;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C00261(CommonCallbacks.CompletionCallback completionCallback, Continuation<? super C00261> continuation) {
            super(2, continuation);
            this.$callback = completionCallback;
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            this.$callback.onSuccess();
            return Unit.INSTANCE;
        }

        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return new C00261(this.$callback, continuation);
        }

        @Nullable
        public final Object invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
            return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    public KeyManager(@NotNull ProtoProtocol protoProtocol, @NotNull IStatesCacheManager iStatesCacheManager) {
        Intrinsics.checkNotNullParameter(protoProtocol, "protocol");
        Intrinsics.checkNotNullParameter(iStatesCacheManager, "statesCacheManager");
        this.protocol = protoProtocol;
        this.statesCacheManager = iStatesCacheManager;
        this.coroutineScope = CoroutineScopeKt.CoroutineScope(Dispatchers.getMain());
        this.listenerMap = new HashMap<>();
    }

    private final int getDeviceId() {
        return this.protocol.getDeviceId();
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0041  */
    /* JADX WARN: Removed duplicated region for block: B:4:0x000e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private final com.autel.drone.sdk.pbprotocol.interaction.msg.BaseProtoMsg createProtoMsg(com.autel.drone.sdk.vmodelx.manager.keyvalue.key.base.AutelKey<?> r14, int r15) {
        /*
            r13 = this;
            r0 = r14
            com.autel.drone.sdk.pbprotocol.convert.ParameterTypeConvert r1 = com.autel.drone.sdk.pbprotocol.convert.ParameterTypeConvert.INSTANCE
            r16 = r1
            com.autel.drone.sdk.vmodelx.manager.keyvalue.key.base.AutelKeyInfo r0 = r0.getKeyInfo()
            r1 = r0
            r17 = r1
            if (r0 != 0) goto L15
        Le:
            java.lang.String r0 = ""
            r17 = r0
            goto L23
        L15:
            r0 = r17
            java.lang.String r0 = r0.keyName
            r1 = r0
            r17 = r1
            if (r0 != 0) goto L23
            goto Le
        L23:
            r0 = r15
            r1 = r16
            r2 = r17
            int r1 = r1.getConvertType(r2)
            r16 = r1
            if (r0 == 0) goto L65
            r0 = r15
            r1 = 1
            if (r0 == r1) goto L60
            r0 = r14
            com.autel.drone.sdk.pbprotocol.convert.MessageTypeConvert r1 = com.autel.drone.sdk.pbprotocol.convert.MessageTypeConvert.INSTANCE
            r15 = r1
            com.autel.drone.sdk.vmodelx.manager.keyvalue.key.base.AutelKeyInfo r0 = r0.getKeyInfo()
            r1 = r0
            r17 = r1
            if (r0 != 0) goto L48
        L41:
            java.lang.String r0 = ""
            r17 = r0
            goto L56
        L48:
            r0 = r17
            java.lang.String r0 = r0.keyName
            r1 = r0
            r17 = r1
            if (r0 != 0) goto L56
            goto L41
        L56:
            r0 = r15
            r1 = r17
            int r0 = r0.getConvertType(r1)
            r15 = r0
            goto L67
        L60:
            r0 = 2
            r15 = r0
            goto L67
        L65:
            r0 = 1
            r15 = r0
        L67:
            com.autel.drone.sdk.pbprotocol.interaction.msg.BaseProtoMsg r0 = new com.autel.drone.sdk.pbprotocol.interaction.msg.BaseProtoMsg
            r1 = r0
            r2 = r15
            r3 = r14
            r4 = r3
            r5 = r13
            r6 = r5
            com.autel.drone.sdk.pbprotocol.constants.Constants r7 = com.autel.drone.sdk.pbprotocol.constants.Constants.INSTANCE
            int r7 = r7.getSequence()
            r13 = r7
            int r6 = r6.getDeviceId()
            r14 = r6
            int r5 = r5.getDeviceId()
            r15 = r5
            int r4 = r4.mComponentIndex
            r17 = r4
            int r3 = r3.mSubComponentIndex
            r18 = r3
            r3 = r13
            r4 = 0
            r5 = r14
            r6 = r15
            r7 = r16
            r8 = r17
            r9 = r18
            r10 = 4
            r11 = 0
            r1.<init>(r2, r3, r4, r5, r6, r7, r8, r9, r10, r11)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.autel.drone.sdk.vmodelx.manager.KeyManager.createProtoMsg(com.autel.drone.sdk.vmodelx.manager.keyvalue.key.base.AutelKey, int):com.autel.drone.sdk.pbprotocol.interaction.msg.BaseProtoMsg");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final <Result> void onSuccessCallback(CommonCallbacks.CompletionCallbackWithParam<Result> completionCallbackWithParam, Result result, BaseProtoMsg baseProtoMsg) {
        BuildersKt.launch$default(this.coroutineScope, (CoroutineContext) null, (CoroutineStart) null, new C00251(completionCallbackWithParam, result, null), 3, (Object) null);
        SDKLog.i("MSDK_PROTO", "[KeyManager][onSuccessCallback]response data:" + baseProtoMsg + " response bean:" + (result == null ? null : result.toString()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void onSuccessWithNoData(CommonCallbacks.CompletionCallback completionCallback, BaseProtoMsg baseProtoMsg) {
        BuildersKt.launch$default(this.coroutineScope, (CoroutineContext) null, (CoroutineStart) null, new C00261(completionCallback, null), 3, (Object) null);
        SDKLog.i("MSDK_PROTO", "[KeyManager][onSuccessWithNoData]response data:" + baseProtoMsg);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final <Result> void onFailCallback(CommonCallbacks.CompletionCallbackWithParam<Result> completionCallbackWithParam, AutelStatusCode autelStatusCode, String str, BaseProtoMsg baseProtoMsg) {
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        objectRef.element = str;
        if (str == null) {
            objectRef.element = autelStatusCode.getMsg();
        }
        if (completionCallbackWithParam != null) {
            BuildersKt.launch$default(this.coroutineScope, (CoroutineContext) null, (CoroutineStart) null, new KeyManager$onFailCallback$1$1(completionCallbackWithParam, autelStatusCode, objectRef, null), 3, (Object) null);
        }
        SDKLog.i("MSDK_PROTO", "[KeyManager][onFailCallback]response data:" + baseProtoMsg + " AutelCode:" + autelStatusCode + ",errorMsg:" + objectRef.element);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void onFailWithNoData(CommonCallbacks.CompletionCallback completionCallback, IAutelCode iAutelCode, String str, BaseProtoMsg baseProtoMsg) {
        if (completionCallback != null) {
            BuildersKt.launch$default(this.coroutineScope, (CoroutineContext) null, (CoroutineStart) null, new KeyManager$onFailWithNoData$1$1(completionCallback, iAutelCode, str, null), 3, (Object) null);
        }
        SDKLog.e("MSDK_PROTO_ERROR", "[KeyManager][onFailWithNoData]response data:" + baseProtoMsg + " AutelCode:" + iAutelCode + ",errorMsg:" + str);
    }

    public static /* synthetic */ void onFailWithNoData$default(KeyManager keyManager, CommonCallbacks.CompletionCallback completionCallback, IAutelCode iAutelCode, String str, BaseProtoMsg baseProtoMsg, int i, Object obj) {
        if ((i & 4) != 0) {
            str = null;
        }
        keyManager.onFailWithNoData(completionCallback, iAutelCode, str, baseProtoMsg);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void showReportLog(String str, BaseProtoMsg baseProtoMsg, Object obj) {
        String stringValue$default = IStorage.DefaultImpls.getStringValue$default(SDKStorage.INSTANCE, MmkvConstants.REPORT_CONTROL, null, 2, null);
        if (stringValue$default != null && StringsKt.contains$default(stringValue$default, ChineseConstants.INSTANCE.getChineseKey(str), false, 2, (Object) null)) {
            SDKLog.d("MSDK_PROTO", "[KeyManager][listen][headData] " + baseProtoMsg + ",[result]" + obj);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final List<DroneBaseParamModel.DroneParamResponse> convertProtoMsg(BaseProtoMsg baseProtoMsg) {
        AutelMessageOuterClass.AutelMessage autelMessage;
        Any data;
        Any data2;
        DroneBaseParamModel.DroneParamMessageResponse droneParamMessageResponseUnpackMessage;
        AutelMessageOuterClass.RspMessage rspMessageUnpackMessage = (baseProtoMsg == null || (autelMessage = baseProtoMsg.getAutelMessage()) == null || (data = autelMessage.getData()) == null) ? null : ProtoAnyExtensionKt.unpackMessage(data, AutelMessageOuterClass.RspMessage.class);
        if (rspMessageUnpackMessage == null || (data2 = rspMessageUnpackMessage.getData()) == null || (droneParamMessageResponseUnpackMessage = ProtoAnyExtensionKt.unpackMessage(data2, DroneBaseParamModel.DroneParamMessageResponse.class)) == null) {
            return null;
        }
        return droneParamMessageResponseUnpackMessage.getParamsListList();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final String getResultString(BaseProtoMsg baseProtoMsg) {
        AutelMessageOuterClass.AutelMessage autelMessage;
        AutelMessageOuterClass.AutelMessage autelMessage2;
        Any data;
        AutelMessageOuterClass.RspMessage rspMessageUnpackMessage;
        DroneBaseParamModel.DroneParamMessageResponse droneParamMessageResponseUnpackMessage;
        Unit unit;
        Unit unit2;
        AutelMessageOuterClass.AutelMessage autelMessage3;
        Any data2;
        String strValueOf = String.valueOf((baseProtoMsg == null || (autelMessage = baseProtoMsg.getAutelMessage()) == null) ? null : autelMessage.getHeadData());
        if (baseProtoMsg == null || (autelMessage2 = baseProtoMsg.getAutelMessage()) == null || (data = autelMessage2.getData()) == null || (rspMessageUnpackMessage = ProtoAnyExtensionKt.unpackMessage(data, AutelMessageOuterClass.RspMessage.class)) == null) {
            unit2 = null;
        } else {
            Any data3 = rspMessageUnpackMessage.getData();
            if (data3 == null || (droneParamMessageResponseUnpackMessage = ProtoAnyExtensionKt.unpackMessage(data3, DroneBaseParamModel.DroneParamMessageResponse.class)) == null) {
                unit = null;
            } else {
                List<DroneBaseParamModel.DroneParamResponse> paramsListList = droneParamMessageResponseUnpackMessage.getParamsListList();
                Intrinsics.checkNotNullExpressionValue(paramsListList, "responseList.paramsListList");
                strValueOf = strValueOf + paramsListList;
                unit = Unit.INSTANCE;
            }
            if (unit == null) {
                Any data4 = rspMessageUnpackMessage.getData();
                strValueOf = strValueOf + (data4 == null ? null : data4.toString()) + "解析成【DroneParamMessageResponse】失败";
            }
            unit2 = Unit.INSTANCE;
        }
        if (unit2 == null) {
            strValueOf = strValueOf + ((baseProtoMsg == null || (autelMessage3 = baseProtoMsg.getAutelMessage()) == null || (data2 = autelMessage3.getData()) == null) ? null : data2.toString()) + "解析成【RspMessage】失败";
        }
        return strValueOf;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final <Result> AutelMessageOuterClass.RspMessage convertProtoData(BaseProtoMsg baseProtoMsg, CommonCallbacks.CompletionCallbackWithParam<Result> completionCallbackWithParam) {
        AutelMessageOuterClass.AutelMessage autelMessage = baseProtoMsg == null ? null : baseProtoMsg.getAutelMessage();
        if (autelMessage == null) {
            onFailCallback(completionCallbackWithParam, AutelStatusCode.PROTO_RESPONSE_EMPTY_DATA, "AutelMessage is null", baseProtoMsg);
            return null;
        }
        Any data = autelMessage.getData();
        Intrinsics.checkNotNullExpressionValue(data, "autelMessage.data");
        AutelMessageOuterClass.RspMessage rspMessageUnpackMessage = ProtoAnyExtensionKt.unpackMessage(data, AutelMessageOuterClass.RspMessage.class);
        if (rspMessageUnpackMessage != null) {
            return rspMessageUnpackMessage;
        }
        onFailCallback(completionCallbackWithParam, AutelStatusCode.PROTO_RESPONSE_PARSE_ERROR, jointRspMessageParseFail(autelMessage), baseProtoMsg);
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final String jointRspMessageParseFail(AutelMessageOuterClass.AutelMessage autelMessage) {
        return "AutelMessage:parse RspMessage fail;\nAutelMessage:" + autelMessage;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final String jointDroneParamMessageResponseParseFail(AutelMessageOuterClass.AutelMessage autelMessage, AutelMessageOuterClass.RspMessage rspMessage) {
        return "RspMessage:parse DroneParamMessageResponse fail;\nAutelMessage:" + autelMessage + " RspMessage:\n" + rspMessage;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final String jointResponseListNull(AutelMessageOuterClass.AutelMessage autelMessage, AutelMessageOuterClass.RspMessage rspMessage) {
        return "DroneParamMessageResponse：responseList is null or size is 0;\nAutelMessage:" + autelMessage + " RspMessage:\n" + rspMessage;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final String jointResponseCodeError(DroneBaseParamModel.DroneParamResponse droneParamResponse) {
        AutelStatusCode autelStatusCodeFind = AutelStatusCode.Companion.find(droneParamResponse.getResponseCode());
        return "DroneParamResponse： responseCode is " + autelStatusCodeFind + "：" + autelStatusCodeFind.getCode() + ";\nResponse:" + droneParamResponse;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final String jointBeanParseFail(DroneBaseParamModel.DroneParamResponse droneParamResponse) {
        return "DroneParamResponse： parse response data fail;\nResponse:" + droneParamResponse;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final String jointRspMessageDataParseFail(AutelMessageOuterClass.RspMessage rspMessage) {
        return "RspMessage:TypeConverter unpack RspMessage's data fail;\nRspMessage:" + rspMessage;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final String jointRspMessageCodeError(AutelMessageOuterClass.RspMessage rspMessage) {
        AutelStatusCode autelStatusCodeFind = AutelStatusCode.Companion.find(rspMessage.getStatusCode().getNumber());
        return "RspMessage:responseCode is " + autelStatusCodeFind + ":" + autelStatusCodeFind.getCode() + ";\nRspMessage:" + rspMessage;
    }

    private final <T extends BaseProtoMsg> void send(T t, ProtoMsgSendMonitor protoMsgSendMonitor) {
        t.setDebug(true);
        t.setMsgMonitor(protoMsgSendMonitor);
        if (this.protocol.getType() == h1.DEV_REMOTER || this.protocol.getType() == h1.SWITCH_MODE || DeviceManager.Companion.getDeviceManager().isConnected()) {
            this.protocol.sendMsg(t);
        } else if (protoMsgSendMonitor != null) {
            protoMsgSendMonitor.onFailed(t, AutelStatusCode.DEVICE_DISCONNECTED.getCode());
        }
        if (t.getHeadType() == HeaderType.REQUEST) {
            AutelMessageOuterClass.AutelMessage autelMessage = t.getAutelMessage();
            SDKLog.i("MSDK_PROTO", "[KeyManager][send] msg:" + t + " ,proto data :" + String.valueOf(autelMessage == null ? null : autelMessage.getData()));
        }
    }

    @NotNull
    public final ProtoProtocol getProtocol() {
        return this.protocol;
    }

    @NotNull
    public final IStatesCacheManager getStatesCacheManager() {
        return this.statesCacheManager;
    }

    @Override // com.autel.drone.sdk.vmodelx.interfaces.IKeyManager
    public <Result> void getValue(@NotNull final AutelKey<Result> autelKey, @NotNull final CommonCallbacks.CompletionCallbackWithParam<Result> completionCallbackWithParam) throws UninitializedMessageException {
        IAutelConverter<Result, ?> typeConverter;
        Intrinsics.checkNotNullParameter(autelKey, SslContext.ALIAS);
        Intrinsics.checkNotNullParameter(completionCallbackWithParam, "callback");
        if (IStorage.DefaultImpls.getBooleanValue$default(SDKStorage.INSTANCE, MmkvConstants.IS_USE_DEBUG_DATA_FOR_APP, null, 2, null)) {
            DataMockUtils.Companion.getInstance().mockGetValue(autelKey, completionCallbackWithParam);
            return;
        }
        BaseProtoMsg baseProtoMsgCreateProtoMsg = createProtoMsg(autelKey, 0);
        AutelKeyInfo<Result> keyInfo = autelKey.getKeyInfo();
        baseProtoMsgCreateProtoMsg.createGetAutelMessage((keyInfo == null || (typeConverter = keyInfo.getTypeConverter()) == null) ? null : typeConverter.getParameterMessageType());
        send(baseProtoMsgCreateProtoMsg, new ProtoMsgSendMonitor() { // from class: com.autel.drone.sdk.vmodelx.manager.KeyManager.getValue.1
            @Override // com.autel.drone.sdk.pbprotocol.interaction.msg.ProtoMsgSendMonitor
            public void onSuccess(@NotNull BaseProtoMsg baseProtoMsg, @Nullable BaseProtoMsg baseProtoMsg2) {
                Intrinsics.checkNotNullParameter(baseProtoMsg, "src");
                AutelMessageOuterClass.AutelMessage autelMessage = baseProtoMsg2 == null ? null : baseProtoMsg2.getAutelMessage();
                if (baseProtoMsg2 != null) {
                    baseProtoMsg2.setParameterType(baseProtoMsg.getParameterType());
                }
                AutelMessageOuterClass.RspMessage pieceData = baseProtoMsg2 == null ? null : baseProtoMsg2.parsePieceData();
                if (pieceData == null) {
                    pieceData = KeyManager.this.convertProtoData(baseProtoMsg2, completionCallbackWithParam);
                }
                if (pieceData == null) {
                    return;
                }
                KeyManager keyManager = KeyManager.this;
                CommonCallbacks.CompletionCallbackWithParam<Result> completionCallbackWithParam2 = completionCallbackWithParam;
                AutelKey<Result> autelKey2 = autelKey;
                Any data = pieceData.getData();
                Intrinsics.checkNotNullExpressionValue(data, "it.data");
                DroneBaseParamModel.DroneParamMessageResponse droneParamMessageResponseUnpackMessage = ProtoAnyExtensionKt.unpackMessage(data, DroneBaseParamModel.DroneParamMessageResponse.class);
                if (droneParamMessageResponseUnpackMessage == null) {
                    keyManager.onFailCallback(completionCallbackWithParam2, AutelStatusCode.PROTO_RESPONSE_PARSE_ERROR, keyManager.jointDroneParamMessageResponseParseFail(autelMessage, pieceData), baseProtoMsg2);
                    return;
                }
                List<DroneBaseParamModel.DroneParamResponse> paramsListList = droneParamMessageResponseUnpackMessage.getParamsListList();
                if (paramsListList == null || paramsListList.isEmpty()) {
                    keyManager.onFailCallback(completionCallbackWithParam2, AutelStatusCode.PROTO_RESPONSE_EMPTY_DATA, keyManager.jointResponseListNull(autelMessage, pieceData), baseProtoMsg2);
                    return;
                }
                DroneBaseParamModel.DroneParamResponse droneParamResponse = paramsListList.get(0);
                if (droneParamResponse.getResponseCode() != AutelMessageOuterClass.StatusCode.SUCCESS.getNumber()) {
                    Intrinsics.checkNotNullExpressionValue(droneParamResponse, "response");
                    keyManager.onFailCallback(completionCallbackWithParam2, AutelStatusCode.Companion.find(droneParamResponse.getResponseCode()), keyManager.jointResponseCodeError(droneParamResponse), baseProtoMsg2);
                    return;
                }
                Object objUnpack2 = autelKey2.getKeyInfo().getTypeConverter().unpack2(droneParamResponse.getData());
                if (objUnpack2 != null) {
                    keyManager.onSuccessCallback(completionCallbackWithParam2, objUnpack2, baseProtoMsg2);
                } else {
                    Intrinsics.checkNotNullExpressionValue(droneParamResponse, "response");
                    keyManager.onFailCallback(completionCallbackWithParam2, AutelStatusCode.PROTO_RESPONSE_PARSE_ERROR, keyManager.jointBeanParseFail(droneParamResponse), baseProtoMsg2);
                }
            }

            @Override // com.autel.drone.sdk.pbprotocol.interaction.msg.ProtoMsgSendMonitor
            public void onFailed(@NotNull BaseProtoMsg baseProtoMsg, int i) {
                Intrinsics.checkNotNullParameter(baseProtoMsg, "msg");
                KeyManager.this.onFailCallback(completionCallbackWithParam, AutelStatusCode.Companion.find(i), null, baseProtoMsg);
            }
        });
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x006f  */
    @Override // com.autel.drone.sdk.vmodelx.interfaces.IKeyManager
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void getValueList(@org.jetbrains.annotations.NotNull final java.util.List<? extends com.autel.drone.sdk.vmodelx.manager.keyvalue.key.base.AutelKey<?>> r11, @org.jetbrains.annotations.NotNull final com.autel.drone.sdk.vmodelx.manager.keyvalue.callback.CommonCallbacks.CompletionCallbackWithParam<java.util.List<?>> r12) throws com.google.protobuf.UninitializedMessageException {
        /*
            r10 = this;
            r0 = r12
            r1 = r11
            java.lang.String r2 = "keyList"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r1, r2)
            java.lang.String r1 = "callback"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r0, r1)
            com.autel.drone.sdk.store.SDKStorage r0 = com.autel.drone.sdk.store.SDKStorage.INSTANCE
            java.lang.String r1 = "isUseDebugDataForApp"
            r2 = 0
            r3 = 2
            r4 = 0
            boolean r0 = com.autel.drone.sdk.store.IStorage.DefaultImpls.getBooleanValue$default(r0, r1, r2, r3, r4)
            if (r0 == 0) goto L29
            com.autel.drone.sdk.vmodelx.utils.DataMockUtils$Companion r0 = com.autel.drone.sdk.vmodelx.utils.DataMockUtils.Companion
            com.autel.drone.sdk.vmodelx.utils.DataMockUtils r0 = r0.getInstance()
            r1 = r11
            r2 = r12
            r0.mockGetListValue(r1, r2)
            return
        L29:
            r0 = r11
            r1 = r10
            r2 = r11
            r3 = 0
            java.lang.Object r2 = r2.get(r3)
            com.autel.drone.sdk.vmodelx.manager.keyvalue.key.base.AutelKey r2 = (com.autel.drone.sdk.vmodelx.manager.keyvalue.key.base.AutelKey) r2
            r3 = 0
            com.autel.drone.sdk.pbprotocol.interaction.msg.BaseProtoMsg r1 = r1.createProtoMsg(r2, r3)
            r13 = r1
            java.util.ArrayList r1 = new java.util.ArrayList
            r2 = r1
            r14 = r2
            r1.<init>()
            java.util.Iterator r0 = r0.iterator()
            r15 = r0
        L4a:
            r0 = r15
            boolean r0 = r0.hasNext()
            if (r0 == 0) goto Lae
            r0 = r15
            java.lang.Object r0 = r0.next()
            com.autel.drone.sdk.vmodelx.manager.keyvalue.key.base.AutelKey r0 = (com.autel.drone.sdk.vmodelx.manager.keyvalue.key.base.AutelKey) r0
            r1 = r0
            r16 = r1
            com.autel.drone.sdk.pbprotocol.convert.ParameterTypeConvert r1 = com.autel.drone.sdk.pbprotocol.convert.ParameterTypeConvert.INSTANCE
            r17 = r1
            com.autel.drone.sdk.vmodelx.manager.keyvalue.key.base.AutelKeyInfo r0 = r0.getKeyInfo()
            r1 = r0
            r18 = r1
            if (r0 != 0) goto L76
        L6f:
            java.lang.String r0 = ""
            r18 = r0
            goto L84
        L76:
            r0 = r18
            java.lang.String r0 = r0.keyName
            r1 = r0
            r18 = r1
            if (r0 != 0) goto L84
            goto L6f
        L84:
            r0 = r14
            r1 = r17
            r2 = r18
            int r1 = r1.getConvertType(r2)
            r17 = r1
            com.autel.drone.sdk.pbprotocol.interaction.msg.RequestMessage r1 = new com.autel.drone.sdk.pbprotocol.interaction.msg.RequestMessage
            r2 = r1
            r3 = r16
            com.autel.drone.sdk.vmodelx.manager.keyvalue.key.base.AutelKeyInfo r3 = r3.getKeyInfo()
            int r3 = r3.componentType
            r4 = r17
            r5 = 0
            r6 = 0
            r7 = 12
            r8 = 0
            r2.<init>(r3, r4, r5, r6, r7, r8)
            boolean r0 = r0.add(r1)
            goto L4a
        Lae:
            r0 = r10
            r1 = r13
            r2 = r14
            r1.createListAutelMessage(r2)
            com.autel.drone.sdk.vmodelx.manager.KeyManager$getValueList$2 r1 = new com.autel.drone.sdk.vmodelx.manager.KeyManager$getValueList$2
            r2 = r1
            r14 = r2
            r2 = r10
            r3 = r11
            r4 = r12
            r1.<init>()
            r1 = r13
            r2 = r14
            r0.send(r1, r2)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.autel.drone.sdk.vmodelx.manager.KeyManager.getValueList(java.util.List, com.autel.drone.sdk.vmodelx.manager.keyvalue.callback.CommonCallbacks$CompletionCallbackWithParam):void");
    }

    @Override // com.autel.drone.sdk.vmodelx.interfaces.IKeyManager
    public <Param> void setValue(@NotNull AutelKey<Param> autelKey, Param param, @Nullable final CommonCallbacks.CompletionCallback completionCallback) throws UninitializedMessageException {
        IAutelConverter<Param, ?> typeConverter;
        Any anyPack;
        IAutelConverter<Param, ?> typeConverter2;
        Intrinsics.checkNotNullParameter(autelKey, SslContext.ALIAS);
        AutelStatusCode autelStatusCodeValidData = autelKey.getKeyInfo().getTypeConverter().validData(param);
        if (autelStatusCodeValidData != AutelStatusCode.CHECK_SUCCESS) {
            if (completionCallback == null) {
                return;
            }
            completionCallback.onFailure(autelStatusCodeValidData, autelStatusCodeValidData.getMsg());
        } else {
            if (IStorage.DefaultImpls.getBooleanValue$default(SDKStorage.INSTANCE, MmkvConstants.IS_USE_DEBUG_DATA_FOR_APP, null, 2, null)) {
                DataMockUtils.Companion.getInstance().mockSetValue(autelKey, param, completionCallback);
                return;
            }
            BaseProtoMsg baseProtoMsgCreateProtoMsg = createProtoMsg(autelKey, 1);
            AutelKeyInfo<Param> keyInfo = autelKey.getKeyInfo();
            if (keyInfo != null && (typeConverter = keyInfo.getTypeConverter()) != null && (anyPack = typeConverter.pack(param)) != null) {
                AutelKeyInfo<Param> keyInfo2 = autelKey.getKeyInfo();
                baseProtoMsgCreateProtoMsg.createSetAutelMessage((keyInfo2 == null || (typeConverter2 = keyInfo2.getTypeConverter()) == null) ? null : typeConverter2.getParameterMessageType(), anyPack);
            }
            send(baseProtoMsgCreateProtoMsg, new ProtoMsgSendMonitor() { // from class: com.autel.drone.sdk.vmodelx.manager.KeyManager.setValue.2
                @Override // com.autel.drone.sdk.pbprotocol.interaction.msg.ProtoMsgSendMonitor
                public void onSuccess(@NotNull BaseProtoMsg baseProtoMsg, @Nullable BaseProtoMsg baseProtoMsg2) {
                    Intrinsics.checkNotNullParameter(baseProtoMsg, "src");
                    AutelMessageOuterClass.AutelMessage autelMessage = baseProtoMsg2 == null ? null : baseProtoMsg2.getAutelMessage();
                    if (baseProtoMsg2 != null) {
                        baseProtoMsg2.setParameterType(baseProtoMsg.getParameterType());
                    }
                    if (autelMessage == null) {
                        KeyManager.this.onFailWithNoData(completionCallback, AutelStatusCode.UNKNOWN, "AutelMessage is null", baseProtoMsg2);
                        return;
                    }
                    Any data = autelMessage.getData();
                    Intrinsics.checkNotNullExpressionValue(data, "autelMessage.data");
                    AutelMessageOuterClass.RspMessage rspMessageUnpackMessage = ProtoAnyExtensionKt.unpackMessage(data, AutelMessageOuterClass.RspMessage.class);
                    if (rspMessageUnpackMessage == null) {
                        KeyManager.this.onFailWithNoData(completionCallback, AutelStatusCode.PROTO_RESPONSE_PARSE_ERROR, KeyManager.this.jointRspMessageParseFail(autelMessage), baseProtoMsg2);
                        return;
                    }
                    Any data2 = rspMessageUnpackMessage.getData();
                    Intrinsics.checkNotNullExpressionValue(data2, "rspMessage.data");
                    DroneBaseParamModel.DroneParamMessageResponse droneParamMessageResponseUnpackMessage = ProtoAnyExtensionKt.unpackMessage(data2, DroneBaseParamModel.DroneParamMessageResponse.class);
                    if (droneParamMessageResponseUnpackMessage == null) {
                        KeyManager.this.onFailWithNoData(completionCallback, AutelStatusCode.PROTO_RESPONSE_PARSE_ERROR, KeyManager.this.jointDroneParamMessageResponseParseFail(autelMessage, rspMessageUnpackMessage), baseProtoMsg2);
                        return;
                    }
                    List<DroneBaseParamModel.DroneParamResponse> paramsListList = droneParamMessageResponseUnpackMessage.getParamsListList();
                    if (paramsListList == null || paramsListList.isEmpty()) {
                        KeyManager.this.onFailWithNoData(completionCallback, AutelStatusCode.PROTO_RESPONSE_EMPTY_DATA, KeyManager.this.jointResponseListNull(autelMessage, rspMessageUnpackMessage), baseProtoMsg2);
                        return;
                    }
                    DroneBaseParamModel.DroneParamResponse droneParamResponse = paramsListList.get(0);
                    AutelStatusCode autelStatusCodeFind = AutelStatusCode.Companion.find(droneParamResponse.getResponseCode());
                    if (droneParamResponse.getResponseCode() != AutelMessageOuterClass.StatusCode.SUCCESS.getNumber()) {
                        KeyManager keyManager = KeyManager.this;
                        Intrinsics.checkNotNullExpressionValue(droneParamResponse, "response");
                        KeyManager.this.onFailWithNoData(completionCallback, autelStatusCodeFind, keyManager.jointResponseCodeError(droneParamResponse), baseProtoMsg2);
                    } else {
                        CommonCallbacks.CompletionCallback completionCallback2 = completionCallback;
                        if (completionCallback2 == null) {
                            return;
                        }
                        KeyManager.this.onSuccessWithNoData(completionCallback2, baseProtoMsg2);
                    }
                }

                @Override // com.autel.drone.sdk.pbprotocol.interaction.msg.ProtoMsgSendMonitor
                public void onFailed(@NotNull BaseProtoMsg baseProtoMsg, int i) {
                    Intrinsics.checkNotNullParameter(baseProtoMsg, "msg");
                    CommonCallbacks.CompletionCallback completionCallback2 = completionCallback;
                    if (completionCallback2 == null) {
                        return;
                    }
                    KeyManager keyManager = KeyManager.this;
                    AutelStatusCode autelStatusCodeFind = AutelStatusCode.Companion.find(i);
                    keyManager.onFailWithNoData(completionCallback2, autelStatusCodeFind, autelStatusCodeFind.getMsg(), baseProtoMsg);
                }
            });
        }
    }

    @Override // com.autel.drone.sdk.vmodelx.interfaces.IKeyManager
    public <Param> void setFrequencyReport(@NotNull AutelKey<Param> autelKey, Param param) throws UninitializedMessageException {
        IAutelConverter<Param, ?> typeConverter;
        Intrinsics.checkNotNullParameter(autelKey, SslContext.ALIAS);
        BaseProtoMsg baseProtoMsgCreateProtoMsg = createProtoMsg(autelKey, 2);
        AutelKeyInfo<Param> keyInfo = autelKey.getKeyInfo();
        baseProtoMsgCreateProtoMsg.createAutelMessage((keyInfo == null || (typeConverter = keyInfo.getTypeConverter()) == null) ? null : typeConverter.pack(param));
        send(baseProtoMsgCreateProtoMsg, null);
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x00e2  */
    @Override // com.autel.drone.sdk.vmodelx.interfaces.IKeyManager
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void setValueList(@org.jetbrains.annotations.NotNull final java.util.List<? extends com.autel.drone.sdk.vmodelx.manager.keyvalue.key.base.AutelKey<java.lang.Object>> r9, @org.jetbrains.annotations.NotNull java.util.List<? extends java.lang.Object> r10, @org.jetbrains.annotations.Nullable final com.autel.drone.sdk.vmodelx.manager.keyvalue.callback.CommonCallbacks.CompletionCallbackWithParam<java.util.List<?>> r11) throws com.google.protobuf.UninitializedMessageException {
        /*
            Method dump skipped, instructions count: 429
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.autel.drone.sdk.vmodelx.manager.KeyManager.setValueList(java.util.List, java.util.List, com.autel.drone.sdk.vmodelx.manager.keyvalue.callback.CommonCallbacks$CompletionCallbackWithParam):void");
    }

    @Override // com.autel.drone.sdk.vmodelx.interfaces.IKeyManager
    public <Param, Result> void performAction(@NotNull final AutelKey.ActionKey<Param, Result> actionKey, @Nullable Param param, @Nullable final CommonCallbacks.CompletionCallbackWithParam<Result> completionCallbackWithParam) throws UninitializedMessageException {
        IAutelConverter<Param, ?> typeConverter;
        Intrinsics.checkNotNullParameter(actionKey, SslContext.ALIAS);
        AutelStatusCode autelStatusCodeValidData = actionKey.getKeyInfo().getTypeConverter().validData(param);
        if (autelStatusCodeValidData != AutelStatusCode.CHECK_SUCCESS) {
            if (completionCallbackWithParam == null) {
                return;
            }
            completionCallbackWithParam.onFailure(autelStatusCodeValidData, autelStatusCodeValidData.getMsg());
        } else {
            if (IStorage.DefaultImpls.getBooleanValue$default(SDKStorage.INSTANCE, MmkvConstants.IS_USE_DEBUG_DATA_FOR_APP, null, 2, null)) {
                DataMockUtils.Companion.getInstance().mockActionValue(actionKey, completionCallbackWithParam);
                return;
            }
            BaseProtoMsg baseProtoMsgCreateProtoMsg = createProtoMsg(actionKey, 2);
            AutelActionKeyInfo<Param, Result> keyInfo = actionKey.getKeyInfo();
            baseProtoMsgCreateProtoMsg.createAutelMessage((keyInfo == null || (typeConverter = keyInfo.getTypeConverter()) == null) ? null : typeConverter.pack(param));
            send(baseProtoMsgCreateProtoMsg, new ProtoMsgSendMonitor() { // from class: com.autel.drone.sdk.vmodelx.manager.KeyManager.performAction.1
                @Override // com.autel.drone.sdk.pbprotocol.interaction.msg.ProtoMsgSendMonitor
                public void onSuccess(@NotNull BaseProtoMsg baseProtoMsg, @Nullable BaseProtoMsg baseProtoMsg2) {
                    Unit unit;
                    Intrinsics.checkNotNullParameter(baseProtoMsg, "src");
                    AutelMessageOuterClass.RspMessage pieceData = baseProtoMsg2 == null ? null : baseProtoMsg2.parsePieceData();
                    if (pieceData == null) {
                        pieceData = KeyManager.this.convertProtoData(baseProtoMsg2, completionCallbackWithParam);
                    }
                    if (pieceData == null) {
                        return;
                    }
                    AutelKey autelKey = actionKey;
                    CommonCallbacks.CompletionCallbackWithParam<Result> completionCallbackWithParam2 = completionCallbackWithParam;
                    KeyManager keyManager = KeyManager.this;
                    AutelStatusCode.Companion companion = AutelStatusCode.Companion;
                    if (companion.find(pieceData.getStatusCode().getNumber()).getCode() != AutelStatusCode.PROTO_RESPONSE_SUCCESS.getCode()) {
                        String strJointRspMessageCodeError = keyManager.jointRspMessageCodeError(pieceData);
                        Object objUnpack2 = autelKey.getKeyInfo().getResultTypeConverter().unpack2(pieceData.getData());
                        if (objUnpack2 != null) {
                            strJointRspMessageCodeError = strJointRspMessageCodeError + "Bean=" + objUnpack2;
                        }
                        SDKLog.e("MSDK_PROTO_ERROR", "[KeyManager][performAction] errorMsg : " + strJointRspMessageCodeError + "}");
                        keyManager.onFailCallback(completionCallbackWithParam2, companion.find(pieceData.getResultCode()), strJointRspMessageCodeError, baseProtoMsg2);
                        return;
                    }
                    IAutelConverter resultTypeConverter = autelKey.getKeyInfo().getResultTypeConverter();
                    if (resultTypeConverter instanceof AutelEmptyConvert) {
                        if (completionCallbackWithParam2 == 0) {
                            return;
                        }
                        keyManager.onSuccessCallback(completionCallbackWithParam2, null, baseProtoMsg2);
                        return;
                    }
                    Object objUnpack22 = resultTypeConverter.unpack2(pieceData.getData());
                    if (objUnpack22 == null || completionCallbackWithParam2 == 0) {
                        unit = null;
                    } else {
                        keyManager.onSuccessCallback(completionCallbackWithParam2, objUnpack22, baseProtoMsg2);
                        unit = Unit.INSTANCE;
                    }
                    if (unit == null) {
                        keyManager.onFailCallback(completionCallbackWithParam2, AutelStatusCode.PROTO_RESPONSE_PARSE_ERROR, keyManager.jointRspMessageDataParseFail(pieceData), baseProtoMsg2);
                    }
                }

                @Override // com.autel.drone.sdk.pbprotocol.interaction.msg.ProtoMsgSendMonitor
                public void onFailed(@NotNull BaseProtoMsg baseProtoMsg, int i) {
                    Intrinsics.checkNotNullParameter(baseProtoMsg, "msg");
                    KeyManager.this.onFailCallback(completionCallbackWithParam, AutelStatusCode.Companion.find(i), null, baseProtoMsg);
                }
            });
        }
    }

    @Override // com.autel.drone.sdk.vmodelx.interfaces.IKeyManager
    public <Param> void performAction2(@NotNull AutelKey.ActionKey<Param, Integer> actionKey, @Nullable Param param, @Nullable final CommonCallbacks.CompletionCallbackWithParam<Integer> completionCallbackWithParam) throws UninitializedMessageException {
        IAutelConverter<Param, ?> typeConverter;
        Intrinsics.checkNotNullParameter(actionKey, SslContext.ALIAS);
        AutelStatusCode autelStatusCodeValidData = actionKey.getKeyInfo().getTypeConverter().validData(param);
        if (autelStatusCodeValidData != AutelStatusCode.CHECK_SUCCESS) {
            if (completionCallbackWithParam == null) {
                return;
            }
            completionCallbackWithParam.onFailure(autelStatusCodeValidData, autelStatusCodeValidData.getMsg());
        } else {
            if (IStorage.DefaultImpls.getBooleanValue$default(SDKStorage.INSTANCE, MmkvConstants.IS_USE_DEBUG_DATA_FOR_APP, null, 2, null)) {
                DataMockUtils.Companion.getInstance().mockActionValue(actionKey, completionCallbackWithParam);
                return;
            }
            BaseProtoMsg baseProtoMsgCreateProtoMsg = createProtoMsg(actionKey, 2);
            AutelActionKeyInfo<Param, Integer> keyInfo = actionKey.getKeyInfo();
            baseProtoMsgCreateProtoMsg.createAutelMessage((keyInfo == null || (typeConverter = keyInfo.getTypeConverter()) == null) ? null : typeConverter.pack(param));
            send(baseProtoMsgCreateProtoMsg, new ProtoMsgSendMonitor() { // from class: com.autel.drone.sdk.vmodelx.manager.KeyManager.performAction2.1
                @Override // com.autel.drone.sdk.pbprotocol.interaction.msg.ProtoMsgSendMonitor
                public void onSuccess(@NotNull BaseProtoMsg baseProtoMsg, @Nullable BaseProtoMsg baseProtoMsg2) {
                    Intrinsics.checkNotNullParameter(baseProtoMsg, "src");
                    AutelMessageOuterClass.RspMessage rspMessageConvertProtoData = KeyManager.this.convertProtoData(baseProtoMsg2, completionCallbackWithParam);
                    if (rspMessageConvertProtoData == null) {
                        return;
                    }
                    CommonCallbacks.CompletionCallbackWithParam<Integer> completionCallbackWithParam2 = completionCallbackWithParam;
                    KeyManager keyManager = KeyManager.this;
                    if (completionCallbackWithParam2 == null) {
                        return;
                    }
                    keyManager.onSuccessCallback(completionCallbackWithParam2, Integer.valueOf(rspMessageConvertProtoData.getResultCode()), baseProtoMsg2);
                }

                @Override // com.autel.drone.sdk.pbprotocol.interaction.msg.ProtoMsgSendMonitor
                public void onFailed(@NotNull BaseProtoMsg baseProtoMsg, int i) {
                    Intrinsics.checkNotNullParameter(baseProtoMsg, "msg");
                    KeyManager.this.onFailCallback(completionCallbackWithParam, AutelStatusCode.Companion.find(i), null, baseProtoMsg);
                }
            });
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0037  */
    @Override // com.autel.drone.sdk.vmodelx.interfaces.IKeyManager
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public <Result> void listen(@org.jetbrains.annotations.NotNull final com.autel.drone.sdk.vmodelx.manager.keyvalue.key.base.AutelKey<Result> r9, @org.jetbrains.annotations.NotNull final com.autel.drone.sdk.vmodelx.manager.keyvalue.callback.CommonCallbacks.KeyListener<Result> r10) {
        /*
            r8 = this;
            r0 = r10
            r1 = r9
            java.lang.String r2 = "key"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r1, r2)
            java.lang.String r1 = "callback"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r0, r1)
            com.autel.drone.sdk.store.SDKStorage r0 = com.autel.drone.sdk.store.SDKStorage.INSTANCE
            java.lang.String r1 = "isUseDebugDataForApp"
            r2 = 0
            r3 = 2
            r4 = 0
            boolean r0 = com.autel.drone.sdk.store.IStorage.DefaultImpls.getBooleanValue$default(r0, r1, r2, r3, r4)
            if (r0 == 0) goto L29
            com.autel.drone.sdk.vmodelx.utils.DataMockUtils$Companion r0 = com.autel.drone.sdk.vmodelx.utils.DataMockUtils.Companion
            com.autel.drone.sdk.vmodelx.utils.DataMockUtils r0 = r0.getInstance()
            r1 = r9
            r2 = r10
            r0.addListen(r1, r2)
            return
        L29:
            r0 = r9
            com.autel.drone.sdk.pbprotocol.convert.MessageTypeConvert r1 = com.autel.drone.sdk.pbprotocol.convert.MessageTypeConvert.INSTANCE
            r11 = r1
            com.autel.drone.sdk.vmodelx.manager.keyvalue.key.base.AutelKeyInfo r0 = r0.getKeyInfo()
            r1 = r0
            r12 = r1
            if (r0 != 0) goto L3e
        L37:
            java.lang.String r0 = ""
            r12 = r0
            goto L4c
        L3e:
            r0 = r12
            java.lang.String r0 = r0.keyName
            r1 = r0
            r12 = r1
            if (r0 != 0) goto L4c
            goto L37
        L4c:
            r0 = r8
            r1 = r0
            r2 = r9
            r3 = r11
            r4 = r12
            int r3 = r3.getConvertType(r4)
            r11 = r3
            com.autel.drone.sdk.vmodelx.manager.KeyManager$listen$listener$1 r3 = new com.autel.drone.sdk.vmodelx.manager.KeyManager$listen$listener$1
            r4 = r3
            r12 = r4
            r4 = r8
            r5 = r9
            r6 = r10
            r3.<init>()
            com.autel.drone.sdk.vmodelx.manager.keyvalue.key.base.AutelKeyInfo r2 = r2.getKeyInfo()
            java.lang.String r2 = r2.keyName
            java.lang.String r2 = "[KeyManager][listen] keyName:" + r2
            java.lang.String r3 = "MSDK_PROTO"
            r4 = r2; r2 = r3; r3 = r4; 
            com.autel.drone.sdk.log.SDKLog.d(r2, r3)
            com.autel.drone.sdk.pbprotocol.ProtoProtocol r1 = r1.protocol
            r2 = r1
            r3 = r11
            r4 = r2; r2 = r3; r3 = r4; 
            int r3 = r3.getDeviceId()
            r4 = r12
            r1.addMsgReceiveListener(r2, r3, r4)
            java.util.HashMap<com.autel.drone.sdk.vmodelx.manager.keyvalue.callback.CommonCallbacks$KeyListener<?>, com.autel.drone.sdk.pbprotocol.interaction.listener.OnProtoMsgReceiveListener> r0 = r0.listenerMap
            r1 = r10
            r2 = r12
            java.lang.Object r0 = r0.put(r1, r2)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.autel.drone.sdk.vmodelx.manager.KeyManager.listen(com.autel.drone.sdk.vmodelx.manager.keyvalue.key.base.AutelKey, com.autel.drone.sdk.vmodelx.manager.keyvalue.callback.CommonCallbacks$KeyListener):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0047  */
    @Override // com.autel.drone.sdk.vmodelx.interfaces.IKeyManager
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public <Result> void cancelListen(@org.jetbrains.annotations.NotNull com.autel.drone.sdk.vmodelx.manager.keyvalue.key.base.AutelKey<Result> r7, @org.jetbrains.annotations.Nullable com.autel.drone.sdk.vmodelx.manager.keyvalue.callback.CommonCallbacks.KeyListener<Result> r8) {
        /*
            r6 = this;
            r0 = r7
            java.lang.String r1 = "key"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r0, r1)
            com.autel.drone.sdk.store.SDKStorage r0 = com.autel.drone.sdk.store.SDKStorage.INSTANCE
            java.lang.String r1 = "isUseDebugDataForApp"
            r2 = 0
            r3 = 2
            r4 = 0
            boolean r0 = com.autel.drone.sdk.store.IStorage.DefaultImpls.getBooleanValue$default(r0, r1, r2, r3, r4)
            if (r0 == 0) goto L21
            com.autel.drone.sdk.vmodelx.utils.DataMockUtils$Companion r0 = com.autel.drone.sdk.vmodelx.utils.DataMockUtils.Companion
            com.autel.drone.sdk.vmodelx.utils.DataMockUtils r0 = r0.getInstance()
            r1 = r7
            r0.removeListen(r1)
            return
        L21:
            r0 = r8
            r1 = r7
            com.autel.drone.sdk.vmodelx.manager.keyvalue.key.base.AutelKeyInfo r1 = r1.getKeyInfo()
            java.lang.String r1 = r1.keyName
            java.lang.String r1 = "[KeyManager][cancelListen] keyName:" + r1
            java.lang.String r2 = "MSDK_PROTO"
            r3 = r1; r1 = r2; r2 = r3; 
            com.autel.drone.sdk.log.SDKLog.d(r1, r2)
            if (r0 != 0) goto L3a
            goto L82
        L3a:
            r0 = r7
            com.autel.drone.sdk.pbprotocol.convert.MessageTypeConvert r1 = com.autel.drone.sdk.pbprotocol.convert.MessageTypeConvert.INSTANCE
            r7 = r1
            com.autel.drone.sdk.vmodelx.manager.keyvalue.key.base.AutelKeyInfo r0 = r0.getKeyInfo()
            r1 = r0
            r9 = r1
            if (r0 != 0) goto L4d
        L47:
            java.lang.String r0 = ""
            r9 = r0
            goto L59
        L4d:
            r0 = r9
            java.lang.String r0 = r0.keyName
            r1 = r0
            r9 = r1
            if (r0 != 0) goto L59
            goto L47
        L59:
            r0 = r6
            r1 = r7
            r2 = r9
            int r1 = r1.getConvertType(r2)
            r7 = r1
            java.util.HashMap<com.autel.drone.sdk.vmodelx.manager.keyvalue.callback.CommonCallbacks$KeyListener<?>, com.autel.drone.sdk.pbprotocol.interaction.listener.OnProtoMsgReceiveListener> r0 = r0.listenerMap
            r1 = r8
            java.lang.Object r0 = r0.get(r1)
            com.autel.drone.sdk.pbprotocol.interaction.listener.OnProtoMsgReceiveListener r0 = (com.autel.drone.sdk.pbprotocol.interaction.listener.OnProtoMsgReceiveListener) r0
            r1 = r0
            r8 = r1
            if (r0 != 0) goto L72
            goto L82
        L72:
            r0 = r6
            com.autel.drone.sdk.pbprotocol.ProtoProtocol r0 = r0.getProtocol()
            r1 = r7
            r2 = r6
            com.autel.drone.sdk.pbprotocol.ProtoProtocol r2 = r2.getProtocol()
            int r2 = r2.getDeviceId()
            r3 = r8
            r0.removeMsgReceiveListener(r1, r2, r3)
        L82:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.autel.drone.sdk.vmodelx.manager.KeyManager.cancelListen(com.autel.drone.sdk.vmodelx.manager.keyvalue.key.base.AutelKey, com.autel.drone.sdk.vmodelx.manager.keyvalue.callback.CommonCallbacks$KeyListener):void");
    }

    @Override // com.autel.drone.sdk.vmodelx.interfaces.IKeyManager
    public void removeAllListen() {
        if (IStorage.DefaultImpls.getBooleanValue$default(SDKStorage.INSTANCE, MmkvConstants.IS_USE_DEBUG_DATA_FOR_APP, null, 2, null)) {
            DataMockUtils.Companion.getInstance().removeAllListen();
        } else {
            this.protocol.removeAllReceiveListener();
        }
    }

    @Override // com.autel.drone.sdk.vmodelx.interfaces.IKeyManager
    public void resetAllKeyStatesMap() {
        this.statesCacheManager.resetAllKeyStates();
    }
}
