package com.autel.drone.sdk.vmodelx.manager;

import android.os.Handler;
import android.os.HandlerThread;
import android.text.TextUtils;
import android.util.ArrayMap;
import android.util.Log;
import androidx.lifecycle.MutableLiveData;
import com.autel.drone.sdk.libbase.error.AutelStatusCode;
import com.autel.drone.sdk.libbase.error.IAutelCode;
import com.autel.drone.sdk.vmodelx.interfaces.IAutelDroneDevice;
import com.autel.drone.sdk.vmodelx.interfaces.IKeyManager;
import com.autel.drone.sdk.vmodelx.interfaces.IRTKManager;
import com.autel.drone.sdk.vmodelx.manager.DeviceManager;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.callback.CommonCallbacks;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.key.RtkPropertKey;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.key.base.AutelActionKeyInfo;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.key.base.AutelKey;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.key.base.KeyTools;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.nest.bean.rtk.NestRtkStatusNotifyBean;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.nest.bean.rtk.NestRtkSwitch;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.rtk.bean.RtkGpggaInfoBean;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.rtk.bean.RtkReportBean;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.rtk.bean.RtkRtcmDataBean;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.rtk.enums.RTKSignalEnum;
import com.autel.drone.sdk.vmodelx.rtk.RtkStatusCode;
import com.autel.drone.sdk.vmodelx.rtk.ntrip.NtrRTKManager;
import com.autel.drone.sdk.vmodelx.rtk.qianxun.AuthInfo;
import com.autel.drone.sdk.vmodelx.rtk.qianxun.QianxunRTKManager;
import com.google.protobuf.ByteString;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.Deferred;
import kotlinx.coroutines.DelayKt;
import kotlinx.coroutines.Dispatchers;
import okhttp3.internal.Util;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv = {1, 5, 1}, k = 1, xi = 48, d1 = {"��\u0098\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n��\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\t\n��\n\u0002\u0018\u0002\n��\n\u0002\u0010\b\n��\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n��\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n��\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0002\b\u0005\n\u0002\u0010\u0006\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b��\u0018�� H2\u00020\u0001:\u0001HB\u0005¢\u0006\u0002\u0010\u0002J*\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u00192\b\u0010\u001b\u001a\u0004\u0018\u00010\u00192\u0006\u0010\u001c\u001a\u00020\u001dH\u0016J0\u0010\u001e\u001a\u00020\u00172\u0006\u0010\u001f\u001a\u00020\u00192\u0006\u0010 \u001a\u00020\u00192\u0006\u0010!\u001a\u00020\u00192\u0006\u0010\"\u001a\u00020\u00192\u0006\u0010\u001c\u001a\u00020\u001dH\u0016J\u0010\u0010#\u001a\u00020\u00172\u0006\u0010$\u001a\u00020%H\u0002J\u0018\u0010&\u001a\u00020\u00172\u0006\u0010'\u001a\u00020\u00062\u0006\u0010\u001c\u001a\u00020(H\u0016J\b\u0010)\u001a\u00020\u0017H\u0002J\r\u0010*\u001a\u00020\u0017H\u0010¢\u0006\u0002\b+J\b\u0010,\u001a\u00020\u0006H\u0016J\u0010\u0010-\u001a\u00020\u00172\u0006\u0010.\u001a\u00020\u0014H\u0016J\u0018\u0010/\u001a\u00020\u00172\u0006\u00100\u001a\u0002012\u0006\u0010\u001c\u001a\u00020\u001dH\u0002J*\u00102\u001a\u00020\u00172\b\u00103\u001a\u0004\u0018\u0001042\u0006\u00105\u001a\u00020\r2\u0006\u00106\u001a\u00020\r2\u0006\u00107\u001a\u00020\rH\u0002J \u00108\u001a\u00020\u00172\u0006\u00109\u001a\u00020:2\u0006\u0010;\u001a\u00020:2\u0006\u0010<\u001a\u00020:H\u0016J\u0018\u0010=\u001a\u00020\u00172\u0006\u0010$\u001a\u00020%2\u0006\u0010\u001c\u001a\u00020(H\u0016J\u0010\u0010>\u001a\u00020\u00172\u0006\u0010.\u001a\u00020\u0014H\u0016J\u0018\u0010?\u001a\u00020\u00172\u0006\u0010@\u001a\u00020\u00062\u0006\u0010\u001c\u001a\u00020(H\u0016J\u0010\u0010A\u001a\u00020\u00172\b\u00103\u001a\u0004\u0018\u000104J(\u0010B\u001a\b\u0012\u0004\u0012\u00020\u00170C*\u00020D2\u0006\u0010E\u001a\u00020\t2\f\u0010F\u001a\b\u0012\u0004\u0012\u00020\u00170GH\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u000e¢\u0006\u0002\n��R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n��R\u000e\u0010\u0007\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n��R\u000e\u0010\b\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n��R\u0010\u0010\n\u001a\u0004\u0018\u00010\u000bX\u0082\u000e¢\u0006\u0002\n��R\u000e\u0010\f\u001a\u00020\rX\u0082\u000e¢\u0006\u0002\n��R\u0014\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00100\u000fX\u0082\u0004¢\u0006\u0002\n��R\u001a\u0010\u0011\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00140\u00130\u0012X\u0082\u0004¢\u0006\u0002\n��R\u000e\u0010\u0015\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n��¨\u0006I"}, d2 = {"Lcom/autel/drone/sdk/vmodelx/manager/RTKManager;", "Lcom/autel/drone/sdk/vmodelx/interfaces/IRTKManager;", "()V", "handler", "Landroid/os/Handler;", "isConnected", "", "isEnable", "lastRtkTime", "", "ntripRtkManager", "Lcom/autel/drone/sdk/vmodelx/rtk/ntrip/NtrRTKManager;", "packagesId", "", "rtkReportBean", "Landroidx/lifecycle/MutableLiveData;", "Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/rtk/bean/RtkReportBean;", "rtkReportInfoCallback", "Ljava/util/ArrayList;", "Ljava/lang/ref/WeakReference;", "Lcom/autel/drone/sdk/vmodelx/interfaces/IRTKManager$RTKReportInfoCallback;", "unConnectedTime", "autherNetRtk", "", "userName", "", "password", "mountPoint", "callback", "Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/callback/CommonCallbacks$CompletionCallback;", "autherQianxunRtk", "mKey", "mSecret", "mDeviceType", "mDeviceId", "disConnect", "rtkSignalEnum", "Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/rtk/enums/RTKSignalEnum;", "enableRTKLocation", "isEnabled", "Lcom/autel/drone/sdk/vmodelx/interfaces/IRTKManager$ChangeRTKConfigCallback;", "iniNtripManager", "initRtk", "initRtk$expose_release", "isenableRTKLocation", "registerRtkInfoCallBack", "mRtkCallBackReportInfo", "rtkRtcmSent", "rtcmDataBean", "Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/rtk/bean/RtkRtcmDataBean;", "sendReceivedData", "data", "", "packageId", "sourceCnt", "sourceId", "switchNestRtkMode", "rtkLat", "", "rtkLng", "altitude", "switchRTKSignalEnum", "unRegisterRtkInfoCallBack", "updateNetRtkType", "isQianxun", "uploadDiffData", "launchPeriodicAsync", "Lkotlinx/coroutines/Deferred;", "Lkotlinx/coroutines/CoroutineScope;", "repeatMillis", "action", "Lkotlin/Function0;", "Companion", "expose_release"})
/* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/vmodelx/manager/RTKManager.class */
public final class RTKManager extends IRTKManager {

    @NotNull
    public static final Companion Companion = new Companion(null);

    @NotNull
    public static final String TAG = "RTKManager";
    private boolean isEnable;
    private long lastRtkTime;
    private long unConnectedTime;
    private boolean isConnected;

    @NotNull
    private Handler handler;

    @Nullable
    private NtrRTKManager ntripRtkManager;

    @NotNull
    private final MutableLiveData<RtkReportBean> rtkReportBean = new MutableLiveData<>();
    private int packagesId = 1;

    @NotNull
    private final ArrayList<WeakReference<IRTKManager.RTKReportInfoCallback>> rtkReportInfoCallback = new ArrayList<>();

    @Metadata(mv = {1, 5, 1}, k = 1, xi = 48, d1 = {"��\u0012\n\u0002\u0018\u0002\n\u0002\u0010��\n\u0002\b\u0002\n\u0002\u0010\u000e\n��\b\u0086\u0003\u0018��2\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n��¨\u0006\u0005"}, d2 = {"Lcom/autel/drone/sdk/vmodelx/manager/RTKManager$Companion;", "", "()V", "TAG", "", "expose_release"})
    /* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/vmodelx/manager/RTKManager$Companion.class */
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    @Metadata(mv = {1, 5, 1}, k = 3, xi = 48)
    /* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/vmodelx/manager/RTKManager$WhenMappings.class */
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[RTKSignalEnum.values().length];
            iArr[RTKSignalEnum.NETWORK.ordinal()] = 1;
            iArr[RTKSignalEnum.SELF_NETWORK.ordinal()] = 2;
            $EnumSwitchMapping$0 = iArr;
        }
    }

    @Metadata(mv = {1, 5, 1}, bv = {}, k = 3, d1 = {"��\n\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n��\u0010\u0002\u001a\u00020\u0001*\u00020��H\u008a@"}, d2 = {"Lkotlinx/coroutines/CoroutineScope;", "", "<anonymous>"})
    @DebugMetadata(f = "RTKManager.kt", l = {717}, i = {0}, s = {"L$0"}, n = {"$this$async"}, m = "invokeSuspend", c = "com.autel.drone.sdk.vmodelx.manager.RTKManager$launchPeriodicAsync$1")
    /* renamed from: com.autel.drone.sdk.vmodelx.manager.RTKManager$launchPeriodicAsync$1, reason: invalid class name and case insensitive filesystem */
    /* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/vmodelx/manager/RTKManager$launchPeriodicAsync$1.class */
    public static final class C00451 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public int label;
        private /* synthetic */ Object L$0;
        public final /* synthetic */ long $repeatMillis;
        public final /* synthetic */ Function0<Unit> $action;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C00451(long j, Function0<Unit> function0, Continuation<? super C00451> continuation) {
            super(2, continuation);
            this.$repeatMillis = j;
            this.$action = function0;
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            CoroutineScope coroutineScope;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                coroutineScope = (CoroutineScope) this.L$0;
                if (this.$repeatMillis <= 0) {
                    this.$action.invoke();
                }
                return Unit.INSTANCE;
            }
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            coroutineScope = (CoroutineScope) this.L$0;
            ResultKt.throwOnFailure(obj);
            while (CoroutineScopeKt.isActive(coroutineScope)) {
                this.$action.invoke();
                long j = this.$repeatMillis;
                this.L$0 = coroutineScope;
                this.label = 1;
                if (DelayKt.delay(j, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            return Unit.INSTANCE;
        }

        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            C00451 c00451 = new C00451(this.$repeatMillis, this.$action, continuation);
            c00451.L$0 = obj;
            return c00451;
        }

        @Nullable
        public final Object invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
            return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    public RTKManager() {
        HandlerThread handlerThread = new HandlerThread("RTKManager");
        handlerThread.start();
        this.handler = new Handler(handlerThread.getLooper());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void iniNtripManager() {
        NtrRTKManager ntrRTKManager = new NtrRTKManager();
        this.ntripRtkManager = ntrRTKManager;
        ntrRTKManager.initRtkManager("rtk.ntrip.qxwz.com", 8002, new NtrRTKManager.Callback() { // from class: com.autel.drone.sdk.vmodelx.manager.RTKManager.iniNtripManager.1
            @Override // com.autel.drone.sdk.vmodelx.rtk.ntrip.NtrRTKManager.Callback
            public void getMountPointListSuccess(@Nullable ArrayList<String> arrayList) {
                ArrayList arrayList2 = RTKManager.this.rtkReportInfoCallback;
                if (arrayList2 == null) {
                    return;
                }
                Iterator it = arrayList2.iterator();
                while (it.hasNext()) {
                    IRTKManager.RTKReportInfoCallback rTKReportInfoCallback = (IRTKManager.RTKReportInfoCallback) ((WeakReference) it.next()).get();
                    if (rTKReportInfoCallback != null) {
                        rTKReportInfoCallback.onRtkMountPointList(arrayList);
                    }
                }
            }

            @Override // com.autel.drone.sdk.vmodelx.rtk.ntrip.NtrRTKManager.Callback
            public void getMountPointListFail() {
                ArrayList<String> arrayList = new ArrayList<>();
                arrayList.add("AUTO");
                ArrayList arrayList2 = RTKManager.this.rtkReportInfoCallback;
                if (arrayList2 == null) {
                    return;
                }
                Iterator it = arrayList2.iterator();
                while (it.hasNext()) {
                    IRTKManager.RTKReportInfoCallback rTKReportInfoCallback = (IRTKManager.RTKReportInfoCallback) ((WeakReference) it.next()).get();
                    if (rTKReportInfoCallback != null) {
                        rTKReportInfoCallback.onRtkMountPointList(arrayList);
                    }
                }
            }

            @Override // com.autel.drone.sdk.vmodelx.rtk.ntrip.NtrRTKManager.Callback
            public void connectMountPointSuccess() {
                Log.d("RTKManager", "connectMountPointSuccess()");
                RTKManager.this.isConnected = true;
            }

            @Override // com.autel.drone.sdk.vmodelx.rtk.ntrip.NtrRTKManager.Callback
            public void connectMountPointFail(int i) {
                ArrayList arrayList = RTKManager.this.rtkReportInfoCallback;
                if (arrayList == null) {
                    return;
                }
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    IRTKManager.RTKReportInfoCallback rTKReportInfoCallback = (IRTKManager.RTKReportInfoCallback) ((WeakReference) it.next()).get();
                    if (rTKReportInfoCallback != null) {
                        rTKReportInfoCallback.onRtkMountPointList(new ArrayList<>());
                    }
                }
            }

            @Override // com.autel.drone.sdk.vmodelx.rtk.ntrip.NtrRTKManager.Callback
            public void encapsulateDiffData(@Nullable byte[] bArr) {
                Log.d("RTKManager", "Nrtip readLength:" + (bArr == null ? null : Integer.valueOf(bArr.length)));
                if (RTKManager.this.getRtkSignalEnum() != RTKSignalEnum.NETWORK || RTKManager.this.isQianxun()) {
                    return;
                }
                RTKManager.this.uploadDiffData(bArr);
            }
        });
        NtrRTKManager ntrRTKManager2 = this.ntripRtkManager;
        if (ntrRTKManager2 == null) {
            return;
        }
        ntrRTKManager2.queryMountPointList();
    }

    private final void rtkRtcmSent(RtkRtcmDataBean rtkRtcmDataBean, final CommonCallbacks.CompletionCallback completionCallback) {
        IAutelDroneDevice firstDroneDevice = DeviceManager.Companion.getFirstDroneDevice();
        IKeyManager keyManager = firstDroneDevice == null ? null : firstDroneDevice.getKeyManager();
        if (keyManager == null) {
            return;
        }
        AutelKey.ActionKey actionKeyCreateKey = KeyTools.createKey((AutelActionKeyInfo) RtkPropertKey.INSTANCE.getKeyRTKRtcmSent());
        Intrinsics.checkNotNullExpressionValue(actionKeyCreateKey, "createKey(RtkPropertKey.KeyRTKRtcmSent)");
        keyManager.performAction(actionKeyCreateKey, rtkRtcmDataBean, new CommonCallbacks.CompletionCallbackWithParam<Void>() { // from class: com.autel.drone.sdk.vmodelx.manager.RTKManager.rtkRtcmSent.1
            @Override // com.autel.drone.sdk.vmodelx.manager.keyvalue.callback.CommonCallbacks.CompletionCallbackWithParam
            public void onSuccess(@Nullable Void r3) {
                completionCallback.onSuccess();
            }

            @Override // com.autel.drone.sdk.vmodelx.manager.keyvalue.callback.CommonCallbacks.CompletionCallbackWithParam
            public void onFailure(@NotNull IAutelCode iAutelCode, @Nullable String str) {
                Intrinsics.checkNotNullParameter(iAutelCode, "error");
                completionCallback.onFailure(iAutelCode, str);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void disConnect(RTKSignalEnum rTKSignalEnum) {
        int i = WhenMappings.$EnumSwitchMapping$0[rTKSignalEnum.ordinal()];
        if (i == 1) {
            if (isQianxun()) {
                QianxunRTKManager.Companion.getInstance().destory();
            } else {
                NtrRTKManager ntrRTKManager = this.ntripRtkManager;
                if (ntrRTKManager != null) {
                    ntrRTKManager.disConnect();
                }
                this.ntripRtkManager = null;
            }
            Iterator<T> it = this.rtkReportInfoCallback.iterator();
            while (it.hasNext()) {
                IRTKManager.RTKReportInfoCallback rTKReportInfoCallback = (IRTKManager.RTKReportInfoCallback) ((WeakReference) it.next()).get();
                if (rTKReportInfoCallback != null) {
                    rTKReportInfoCallback.onRtkUnConnected();
                }
            }
            return;
        }
        if (i != 2) {
            Iterator<T> it2 = this.rtkReportInfoCallback.iterator();
            while (it2.hasNext()) {
                IRTKManager.RTKReportInfoCallback rTKReportInfoCallback2 = (IRTKManager.RTKReportInfoCallback) ((WeakReference) it2.next()).get();
                if (rTKReportInfoCallback2 != null) {
                    rTKReportInfoCallback2.onRtkUnConnected();
                }
            }
            return;
        }
        NestModelManager companion = NestModelManager.Companion.getInstance();
        NestRtkSwitch nestRtkSwitch = new NestRtkSwitch();
        nestRtkSwitch.setRtkSwitch(false);
        Unit unit = Unit.INSTANCE;
        companion.switchNestSystemRtk(nestRtkSwitch, new CommonCallbacks.CompletionCallbackWithParam<Void>() { // from class: com.autel.drone.sdk.vmodelx.manager.RTKManager.disConnect.3
            @Override // com.autel.drone.sdk.vmodelx.manager.keyvalue.callback.CommonCallbacks.CompletionCallbackWithParam
            public void onSuccess(@Nullable Void r4) {
                Iterator it3 = RTKManager.this.rtkReportInfoCallback.iterator();
                while (it3.hasNext()) {
                    IRTKManager.RTKReportInfoCallback rTKReportInfoCallback3 = (IRTKManager.RTKReportInfoCallback) ((WeakReference) it3.next()).get();
                    if (rTKReportInfoCallback3 != null) {
                        rTKReportInfoCallback3.onRtkUnConnected();
                    }
                }
            }

            @Override // com.autel.drone.sdk.vmodelx.manager.keyvalue.callback.CommonCallbacks.CompletionCallbackWithParam
            public void onFailure(@NotNull IAutelCode iAutelCode, @Nullable String str) {
                Intrinsics.checkNotNullParameter(iAutelCode, "error");
            }
        });
    }

    private final void sendReceivedData(byte[] bArr, int i, int i2, int i3) {
        if (bArr != null) {
            RtkRtcmDataBean rtkRtcmDataBean = new RtkRtcmDataBean(0, 0, 0, 0, null, 31, null);
            ByteString byteStringCopyFrom = ByteString.copyFrom(bArr, 0, bArr.length);
            Intrinsics.checkNotNullExpressionValue(byteStringCopyFrom, "copyFrom(data, 0, data.size)");
            rtkRtcmDataBean.setRtcmData(byteStringCopyFrom);
            rtkRtcmDataBean.setRtcmPackageIdx(i3);
            rtkRtcmDataBean.setRtcmPackageCnt(i2);
            rtkRtcmDataBean.setRtcmPackageSerial(i);
            rtkRtcmDataBean.setRtcmSource(2);
            Log.d("RTKManager", "size:" + bArr.length + "rtkRtcmSent:" + rtkRtcmDataBean);
            this.handler.post(() -> {
                m11185sendReceivedData$lambda6(r1, r2);
            });
        }
    }

    private final Deferred<Unit> launchPeriodicAsync(CoroutineScope coroutineScope, long j, Function0<Unit> function0) {
        return BuildersKt.async$default(coroutineScope, (CoroutineContext) null, (CoroutineStart) null, new C00451(j, function0, null), 3, (Object) null);
    }

    /* renamed from: sendReceivedData$lambda-6, reason: not valid java name */
    private static final void m11185sendReceivedData$lambda6(RTKManager rTKManager, RtkRtcmDataBean rtkRtcmDataBean) {
        Intrinsics.checkNotNullParameter(rTKManager, "this$0");
        Intrinsics.checkNotNullParameter(rtkRtcmDataBean, "$bean");
        rTKManager.rtkRtcmSent(rtkRtcmDataBean, new CommonCallbacks.CompletionCallback() { // from class: com.autel.drone.sdk.vmodelx.manager.RTKManager$sendReceivedData$1$1
            @Override // com.autel.drone.sdk.vmodelx.manager.keyvalue.callback.CommonCallbacks.CompletionCallback
            public void onFailure(@NotNull IAutelCode iAutelCode, @Nullable String str) {
                Intrinsics.checkNotNullParameter(iAutelCode, "code");
            }

            @Override // com.autel.drone.sdk.vmodelx.manager.keyvalue.callback.CommonCallbacks.CompletionCallback
            public void onSuccess() {
            }
        });
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0, types: [com.autel.drone.sdk.vmodelx.manager.RTKManager] */
    /* JADX WARN: Type inference failed for: r0v1, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r0v7 */
    @Override // com.autel.drone.sdk.vmodelx.interfaces.IRTKManager
    public void registerRtkInfoCallBack(@NotNull IRTKManager.RTKReportInfoCallback rTKReportInfoCallback) {
        ?? r0 = this;
        Intrinsics.checkNotNullParameter(rTKReportInfoCallback, "mRtkCallBackReportInfo");
        ArrayList<WeakReference<IRTKManager.RTKReportInfoCallback>> arrayList = r0.rtkReportInfoCallback;
        synchronized (arrayList) {
            boolean z = true;
            Iterator<WeakReference<IRTKManager.RTKReportInfoCallback>> it = r0.rtkReportInfoCallback.iterator();
            Intrinsics.checkNotNullExpressionValue(it, "this.rtkReportInfoCallback.iterator()");
            while (it.hasNext()) {
                IRTKManager.RTKReportInfoCallback rTKReportInfoCallback2 = it.next().get();
                if (rTKReportInfoCallback2 == null) {
                    it.remove();
                } else if (rTKReportInfoCallback2 == rTKReportInfoCallback) {
                    z = false;
                }
            }
            if (z) {
                this.rtkReportInfoCallback.add(new WeakReference<>(rTKReportInfoCallback));
            }
            r0 = arrayList;
            Unit unit = Unit.INSTANCE;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0, types: [com.autel.drone.sdk.vmodelx.manager.RTKManager] */
    /* JADX WARN: Type inference failed for: r0v1, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r0v6 */
    @Override // com.autel.drone.sdk.vmodelx.interfaces.IRTKManager
    public void unRegisterRtkInfoCallBack(@NotNull IRTKManager.RTKReportInfoCallback rTKReportInfoCallback) {
        ?? r0 = this;
        Intrinsics.checkNotNullParameter(rTKReportInfoCallback, "mRtkCallBackReportInfo");
        ArrayList<WeakReference<IRTKManager.RTKReportInfoCallback>> arrayList = r0.rtkReportInfoCallback;
        synchronized (arrayList) {
            Iterator<WeakReference<IRTKManager.RTKReportInfoCallback>> it = r0.rtkReportInfoCallback.iterator();
            Intrinsics.checkNotNullExpressionValue(it, "rtkReportInfoCallback.iterator()");
            while (it.hasNext()) {
                IRTKManager.RTKReportInfoCallback rTKReportInfoCallback2 = it.next().get();
                if (rTKReportInfoCallback2 == null || rTKReportInfoCallback2 == rTKReportInfoCallback) {
                    it.remove();
                }
            }
            r0 = arrayList;
            Unit unit = Unit.INSTANCE;
        }
    }

    @Override // com.autel.drone.sdk.vmodelx.interfaces.IRTKManager
    public void updateNetRtkType(boolean z, @NotNull IRTKManager.ChangeRTKConfigCallback changeRTKConfigCallback) {
        Intrinsics.checkNotNullParameter(changeRTKConfigCallback, "callback");
        RTKSignalEnum rtkSignalEnum = getRtkSignalEnum();
        RTKSignalEnum rTKSignalEnum = RTKSignalEnum.NETWORK;
        if (rtkSignalEnum != rTKSignalEnum || isQianxun() == z) {
            setQianxun(z);
            return;
        }
        disConnect(rTKSignalEnum);
        setQianxun(z);
        switchRTKSignalEnum(rTKSignalEnum, changeRTKConfigCallback);
    }

    @Override // com.autel.drone.sdk.vmodelx.interfaces.IRTKManager
    public void initRtk$expose_release() {
        IKeyManager keyManager;
        IKeyManager keyManager2;
        IKeyManager keyManager3;
        DeviceManager.Companion companion = DeviceManager.Companion;
        IAutelDroneDevice firstDroneDevice = companion.getFirstDroneDevice();
        if (firstDroneDevice != null && (keyManager3 = firstDroneDevice.getKeyManager()) != null) {
            AutelKey autelKeyCreateKey = KeyTools.createKey(RtkPropertKey.INSTANCE.getKeyRtkReportInfo());
            Intrinsics.checkNotNullExpressionValue(autelKeyCreateKey, "createKey(RtkPropertKey.KeyRtkReportInfo)");
            keyManager3.listen(autelKeyCreateKey, new CommonCallbacks.KeyListener<RtkReportBean>() { // from class: com.autel.drone.sdk.vmodelx.manager.RTKManager$initRtk$1
                @Override // com.autel.drone.sdk.vmodelx.manager.keyvalue.callback.CommonCallbacks.KeyListener
                public void onValueChange(@Nullable RtkReportBean rtkReportBean, @NotNull RtkReportBean rtkReportBean2) {
                    Intrinsics.checkNotNullParameter(rtkReportBean2, "newValue");
                    this.this$0.rtkReportBean.setValue(rtkReportBean2);
                    Log.d("RTKManager", "RtkReportBean:" + rtkReportBean2);
                    this.this$0.isConnected = true;
                    this.this$0.unConnectedTime = System.currentTimeMillis();
                    ArrayList arrayList = this.this$0.rtkReportInfoCallback;
                    if (arrayList == null) {
                        return;
                    }
                    Iterator it = arrayList.iterator();
                    while (it.hasNext()) {
                        IRTKManager.RTKReportInfoCallback rTKReportInfoCallback = (IRTKManager.RTKReportInfoCallback) ((WeakReference) it.next()).get();
                        if (rTKReportInfoCallback != null) {
                            rTKReportInfoCallback.onRtkReportInfo(rtkReportBean2);
                        }
                    }
                }
            });
        }
        NestModelManager.Companion.getInstance().setNestSystemRtkInfoListener(new CommonCallbacks.KeyListener<NestRtkStatusNotifyBean>() { // from class: com.autel.drone.sdk.vmodelx.manager.RTKManager$initRtk$2
            @Override // com.autel.drone.sdk.vmodelx.manager.keyvalue.callback.CommonCallbacks.KeyListener
            public void onValueChange(@Nullable NestRtkStatusNotifyBean nestRtkStatusNotifyBean, @NotNull NestRtkStatusNotifyBean nestRtkStatusNotifyBean2) {
                Intrinsics.checkNotNullParameter(nestRtkStatusNotifyBean2, "newValue");
                ArrayList arrayList = this.this$0.rtkReportInfoCallback;
                if (arrayList == null) {
                    return;
                }
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    IRTKManager.RTKReportInfoCallback rTKReportInfoCallback = (IRTKManager.RTKReportInfoCallback) ((WeakReference) it.next()).get();
                    if (rTKReportInfoCallback != null) {
                        rTKReportInfoCallback.onNestRtkReportInfo(nestRtkStatusNotifyBean2);
                    }
                }
            }
        });
        launchPeriodicAsync(CoroutineScopeKt.CoroutineScope(Dispatchers.getIO()), 1000L, new Function0<Unit>() { // from class: com.autel.drone.sdk.vmodelx.manager.RTKManager$initRtk$3
            {
                super(0);
            }

            public final void invoke() {
                if (Math.abs(this.this$0.lastRtkTime - System.currentTimeMillis()) > 3000) {
                    this.this$0.rtkReportBean.setValue((Object) null);
                    this.this$0.lastRtkTime = System.currentTimeMillis();
                }
                if (!this.this$0.isConnected || this.this$0.unConnectedTime - System.currentTimeMillis() <= 6000) {
                    return;
                }
                ArrayList arrayList = this.this$0.rtkReportInfoCallback;
                if (arrayList != null) {
                    Iterator it = arrayList.iterator();
                    while (it.hasNext()) {
                        IRTKManager.RTKReportInfoCallback rTKReportInfoCallback = (IRTKManager.RTKReportInfoCallback) ((WeakReference) it.next()).get();
                        if (rTKReportInfoCallback != null) {
                            rTKReportInfoCallback.onRtkUnConnected();
                        }
                    }
                }
                this.this$0.isConnected = false;
            }

            /* renamed from: invoke, reason: collision with other method in class */
            public /* bridge */ /* synthetic */ Object m11188invoke() {
                invoke();
                return Unit.INSTANCE;
            }
        });
        IAutelDroneDevice firstDroneDevice2 = companion.getFirstDroneDevice();
        if (firstDroneDevice2 != null && (keyManager2 = firstDroneDevice2.getKeyManager()) != null) {
            AutelKey autelKeyCreateKey2 = KeyTools.createKey(RtkPropertKey.INSTANCE.getKeyRTKGppgaInfo());
            Intrinsics.checkNotNullExpressionValue(autelKeyCreateKey2, "createKey(RtkPropertKey.KeyRTKGppgaInfo)");
            keyManager2.listen(autelKeyCreateKey2, new CommonCallbacks.KeyListener<RtkGpggaInfoBean>() { // from class: com.autel.drone.sdk.vmodelx.manager.RTKManager$initRtk$4
                @Override // com.autel.drone.sdk.vmodelx.manager.keyvalue.callback.CommonCallbacks.KeyListener
                public void onValueChange(@Nullable RtkGpggaInfoBean rtkGpggaInfoBean, @NotNull RtkGpggaInfoBean rtkGpggaInfoBean2) {
                    Intrinsics.checkNotNullParameter(rtkGpggaInfoBean2, "newValue");
                    if (this.this$0.getRtkSignalEnum() == RTKSignalEnum.NETWORK) {
                        if (this.this$0.isQianxun()) {
                            QianxunRTKManager companion2 = QianxunRTKManager.Companion.getInstance();
                            byte[] byteArray = rtkGpggaInfoBean2.getGpggaData().toByteArray();
                            Intrinsics.checkNotNullExpressionValue(byteArray, "newValue.gpggaData.toByteArray()");
                            companion2.setGPGGA(byteArray);
                            return;
                        }
                        if (this.this$0.ntripRtkManager == null) {
                            this.this$0.ntripRtkManager = new NtrRTKManager();
                        }
                        NtrRTKManager ntrRTKManager = this.this$0.ntripRtkManager;
                        if (ntrRTKManager == null) {
                            return;
                        }
                        ntrRTKManager.upLoadGPGGA(rtkGpggaInfoBean2.getGpggaData().toByteArray());
                    }
                }
            });
        }
        IAutelDroneDevice firstDroneDevice3 = companion.getFirstDroneDevice();
        if (firstDroneDevice3 != null && (keyManager = firstDroneDevice3.getKeyManager()) != null) {
            AutelKey autelKeyCreateKey3 = KeyTools.createKey(RtkPropertKey.INSTANCE.getKeyRTKLocationEnable());
            Intrinsics.checkNotNullExpressionValue(autelKeyCreateKey3, "createKey(RtkPropertKey.KeyRTKLocationEnable)");
            keyManager.getValue(autelKeyCreateKey3, new CommonCallbacks.CompletionCallbackWithParam<Boolean>() { // from class: com.autel.drone.sdk.vmodelx.manager.RTKManager$initRtk$5
                @Override // com.autel.drone.sdk.vmodelx.manager.keyvalue.callback.CommonCallbacks.CompletionCallbackWithParam
                public void onSuccess(@Nullable Boolean bool) {
                    IAutelDroneDevice firstDroneDevice4;
                    IKeyManager keyManager4;
                    this.this$0.isEnable = bool == null ? false : bool.booleanValue();
                    if (!this.this$0.isEnable || (firstDroneDevice4 = DeviceManager.Companion.getFirstDroneDevice()) == null || (keyManager4 = firstDroneDevice4.getKeyManager()) == null) {
                        return;
                    }
                    AutelKey autelKeyCreateKey4 = KeyTools.createKey(RtkPropertKey.INSTANCE.getKeyRTKSignalType());
                    Intrinsics.checkNotNullExpressionValue(autelKeyCreateKey4, "createKey(RtkPropertKey.KeyRTKSignalType)");
                    final RTKManager rTKManager = this.this$0;
                    keyManager4.getValue(autelKeyCreateKey4, new CommonCallbacks.CompletionCallbackWithParam<RTKSignalEnum>() { // from class: com.autel.drone.sdk.vmodelx.manager.RTKManager$initRtk$5$onSuccess$1
                        @Override // com.autel.drone.sdk.vmodelx.manager.keyvalue.callback.CommonCallbacks.CompletionCallbackWithParam
                        public void onSuccess(@Nullable RTKSignalEnum rTKSignalEnum) {
                            RTKManager rTKManager2 = rTKManager;
                            if (rTKSignalEnum == null) {
                                rTKSignalEnum = RTKSignalEnum.UNKNOWN;
                            }
                            rTKManager2.setRtkSignalEnum(rTKSignalEnum);
                        }

                        @Override // com.autel.drone.sdk.vmodelx.manager.keyvalue.callback.CommonCallbacks.CompletionCallbackWithParam
                        public void onFailure(@NotNull IAutelCode iAutelCode, @Nullable String str) {
                            Intrinsics.checkNotNullParameter(iAutelCode, "error");
                        }
                    });
                }

                @Override // com.autel.drone.sdk.vmodelx.manager.keyvalue.callback.CommonCallbacks.CompletionCallbackWithParam
                public void onFailure(@NotNull IAutelCode iAutelCode, @Nullable String str) {
                    Intrinsics.checkNotNullParameter(iAutelCode, "error");
                }
            });
        }
        if (this.ntripRtkManager == null) {
            iniNtripManager();
        }
    }

    @Override // com.autel.drone.sdk.vmodelx.interfaces.IRTKManager
    public void enableRTKLocation(final boolean z, @NotNull final IRTKManager.ChangeRTKConfigCallback changeRTKConfigCallback) {
        Intrinsics.checkNotNullParameter(changeRTKConfigCallback, "callback");
        IAutelDroneDevice firstDroneDevice = DeviceManager.Companion.getFirstDroneDevice();
        IKeyManager keyManager = firstDroneDevice == null ? null : firstDroneDevice.getKeyManager();
        if (keyManager == null) {
            return;
        }
        AutelKey autelKeyCreateKey = KeyTools.createKey(RtkPropertKey.INSTANCE.getKeyRTKLocationEnable());
        Intrinsics.checkNotNullExpressionValue(autelKeyCreateKey, "createKey(RtkPropertKey.KeyRTKLocationEnable)");
        final IKeyManager iKeyManager = keyManager;
        keyManager.setValue(autelKeyCreateKey, Boolean.valueOf(z), new CommonCallbacks.CompletionCallback() { // from class: com.autel.drone.sdk.vmodelx.manager.RTKManager.enableRTKLocation.1
            @Override // com.autel.drone.sdk.vmodelx.manager.keyvalue.callback.CommonCallbacks.CompletionCallback
            public void onSuccess() {
                RTKManager.this.isEnable = z;
                IKeyManager iKeyManager2 = iKeyManager;
                if (iKeyManager2 == null) {
                    return;
                }
                AutelKey autelKeyCreateKey2 = KeyTools.createKey(RtkPropertKey.INSTANCE.getKeyRTKSignalType());
                Intrinsics.checkNotNullExpressionValue(autelKeyCreateKey2, "createKey(RtkPropertKey.KeyRTKSignalType)");
                final RTKManager rTKManager = RTKManager.this;
                final boolean z2 = z;
                final IRTKManager.ChangeRTKConfigCallback changeRTKConfigCallback2 = changeRTKConfigCallback;
                iKeyManager2.getValue(autelKeyCreateKey2, new CommonCallbacks.CompletionCallbackWithParam<RTKSignalEnum>() { // from class: com.autel.drone.sdk.vmodelx.manager.RTKManager$enableRTKLocation$1$onSuccess$1
                    @Override // com.autel.drone.sdk.vmodelx.manager.keyvalue.callback.CommonCallbacks.CompletionCallbackWithParam
                    public void onSuccess(@Nullable RTKSignalEnum rTKSignalEnum) {
                        rTKManager.setRtkSignalEnum(rTKSignalEnum);
                        if (z2) {
                            RTKManager rTKManager2 = rTKManager;
                            RTKSignalEnum rtkSignalEnum = rTKManager2.getRtkSignalEnum();
                            RTKSignalEnum rTKSignalEnum2 = rtkSignalEnum;
                            if (rtkSignalEnum == null) {
                                rTKSignalEnum2 = RTKSignalEnum.UNKNOWN;
                            }
                            rTKManager2.switchRTKSignalEnum(rTKSignalEnum2, changeRTKConfigCallback2);
                            return;
                        }
                        RTKManager rTKManager3 = rTKManager;
                        RTKSignalEnum rtkSignalEnum2 = rTKManager3.getRtkSignalEnum();
                        RTKSignalEnum rTKSignalEnum3 = rtkSignalEnum2;
                        if (rtkSignalEnum2 == null) {
                            rTKSignalEnum3 = RTKSignalEnum.UNKNOWN;
                        }
                        rTKManager3.disConnect(rTKSignalEnum3);
                        changeRTKConfigCallback2.onUpdateConfigSuccess();
                    }

                    @Override // com.autel.drone.sdk.vmodelx.manager.keyvalue.callback.CommonCallbacks.CompletionCallbackWithParam
                    public void onFailure(@NotNull IAutelCode iAutelCode, @Nullable String str) {
                        Intrinsics.checkNotNullParameter(iAutelCode, "code");
                        IRTKManager.ChangeRTKConfigCallback changeRTKConfigCallback3 = changeRTKConfigCallback2;
                        if (changeRTKConfigCallback3 == null) {
                            return;
                        }
                        changeRTKConfigCallback3.onUpdateConfigFailure(iAutelCode, str);
                    }
                });
            }

            @Override // com.autel.drone.sdk.vmodelx.manager.keyvalue.callback.CommonCallbacks.CompletionCallback
            public void onFailure(@NotNull IAutelCode iAutelCode, @Nullable String str) {
                Intrinsics.checkNotNullParameter(iAutelCode, "code");
                RTKManager.this.isEnable = !z;
                IRTKManager.ChangeRTKConfigCallback changeRTKConfigCallback2 = changeRTKConfigCallback;
                if (changeRTKConfigCallback2 == null) {
                    return;
                }
                changeRTKConfigCallback2.onUpdateConfigFailure(iAutelCode, str);
            }
        });
    }

    @Override // com.autel.drone.sdk.vmodelx.interfaces.IRTKManager
    public boolean isenableRTKLocation() {
        return this.isEnable;
    }

    @Override // com.autel.drone.sdk.vmodelx.interfaces.IRTKManager
    public void switchRTKSignalEnum(@NotNull final RTKSignalEnum rTKSignalEnum, @NotNull final IRTKManager.ChangeRTKConfigCallback changeRTKConfigCallback) {
        Intrinsics.checkNotNullParameter(rTKSignalEnum, "rtkSignalEnum");
        Intrinsics.checkNotNullParameter(changeRTKConfigCallback, "callback");
        IAutelDroneDevice firstDroneDevice = DeviceManager.Companion.getFirstDroneDevice();
        IKeyManager keyManager = firstDroneDevice == null ? null : firstDroneDevice.getKeyManager();
        if (keyManager == null) {
            return;
        }
        AutelKey autelKeyCreateKey = KeyTools.createKey(RtkPropertKey.INSTANCE.getKeyRTKSignalType());
        Intrinsics.checkNotNullExpressionValue(autelKeyCreateKey, "createKey(RtkPropertKey.KeyRTKSignalType)");
        keyManager.setValue(autelKeyCreateKey, rTKSignalEnum, new CommonCallbacks.CompletionCallback() { // from class: com.autel.drone.sdk.vmodelx.manager.RTKManager.switchRTKSignalEnum.1

            @Metadata(mv = {1, 5, 1}, k = 3, xi = 48)
            /* renamed from: com.autel.drone.sdk.vmodelx.manager.RTKManager$switchRTKSignalEnum$1$WhenMappings */
            /* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/vmodelx/manager/RTKManager$switchRTKSignalEnum$1$WhenMappings.class */
            public /* synthetic */ class WhenMappings {
                public static final /* synthetic */ int[] $EnumSwitchMapping$0;

                static {
                    int[] iArr = new int[RTKSignalEnum.values().length];
                    iArr[RTKSignalEnum.NETWORK.ordinal()] = 1;
                    iArr[RTKSignalEnum.SELF_NETWORK.ordinal()] = 2;
                    $EnumSwitchMapping$0 = iArr;
                }
            }

            @Override // com.autel.drone.sdk.vmodelx.manager.keyvalue.callback.CommonCallbacks.CompletionCallback
            public void onSuccess() {
                RTKManager.this.setRtkSignalEnum(rTKSignalEnum);
                int i = WhenMappings.$EnumSwitchMapping$0[rTKSignalEnum.ordinal()];
                if (i != 1) {
                    if (i != 2) {
                        changeRTKConfigCallback.onUpdateConfigSuccess();
                        return;
                    }
                    if (rTKSignalEnum != RTKSignalEnum.SELF_NETWORK) {
                        RTKManager.this.disConnect(RTKSignalEnum.NETWORK);
                    }
                    NestModelManager companion = NestModelManager.Companion.getInstance();
                    NestRtkSwitch nestRtkSwitch = new NestRtkSwitch();
                    nestRtkSwitch.setRtkSwitch(true);
                    Unit unit = Unit.INSTANCE;
                    final IRTKManager.ChangeRTKConfigCallback changeRTKConfigCallback2 = changeRTKConfigCallback;
                    companion.switchNestSystemRtk(nestRtkSwitch, new CommonCallbacks.CompletionCallbackWithParam<Void>() { // from class: com.autel.drone.sdk.vmodelx.manager.RTKManager$switchRTKSignalEnum$1$onSuccess$4
                        @Override // com.autel.drone.sdk.vmodelx.manager.keyvalue.callback.CommonCallbacks.CompletionCallbackWithParam
                        public void onSuccess(@Nullable Void r3) {
                            changeRTKConfigCallback2.onUpdateConfigSuccess();
                        }

                        @Override // com.autel.drone.sdk.vmodelx.manager.keyvalue.callback.CommonCallbacks.CompletionCallbackWithParam
                        public void onFailure(@NotNull IAutelCode iAutelCode, @Nullable String str) {
                            Intrinsics.checkNotNullParameter(iAutelCode, "error");
                            changeRTKConfigCallback2.onUpdateConfigFailure(iAutelCode, str);
                        }
                    });
                    return;
                }
                if (rTKSignalEnum != RTKSignalEnum.SELF_NETWORK) {
                    if (!RTKManager.this.isQianxun() && RTKManager.this.ntripRtkManager == null) {
                        RTKManager.this.iniNtripManager();
                    }
                    changeRTKConfigCallback.onNeedAuterInfo(RTKSignalEnum.NETWORK, RTKManager.this.isQianxun());
                    return;
                }
                NestModelManager companion2 = NestModelManager.Companion.getInstance();
                NestRtkSwitch nestRtkSwitch2 = new NestRtkSwitch();
                nestRtkSwitch2.setRtkSwitch(false);
                Unit unit2 = Unit.INSTANCE;
                final RTKManager rTKManager = RTKManager.this;
                final IRTKManager.ChangeRTKConfigCallback changeRTKConfigCallback3 = changeRTKConfigCallback;
                companion2.switchNestSystemRtk(nestRtkSwitch2, new CommonCallbacks.CompletionCallbackWithParam<Void>() { // from class: com.autel.drone.sdk.vmodelx.manager.RTKManager$switchRTKSignalEnum$1$onSuccess$2
                    @Override // com.autel.drone.sdk.vmodelx.manager.keyvalue.callback.CommonCallbacks.CompletionCallbackWithParam
                    public void onSuccess(@Nullable Void r5) {
                        if (!rTKManager.isQianxun() && rTKManager.ntripRtkManager == null) {
                            rTKManager.iniNtripManager();
                        }
                        changeRTKConfigCallback3.onNeedAuterInfo(RTKSignalEnum.NETWORK, rTKManager.isQianxun());
                    }

                    @Override // com.autel.drone.sdk.vmodelx.manager.keyvalue.callback.CommonCallbacks.CompletionCallbackWithParam
                    public void onFailure(@NotNull IAutelCode iAutelCode, @Nullable String str) {
                        Intrinsics.checkNotNullParameter(iAutelCode, "error");
                        changeRTKConfigCallback3.onUpdateConfigFailure(iAutelCode, str);
                    }
                });
            }

            @Override // com.autel.drone.sdk.vmodelx.manager.keyvalue.callback.CommonCallbacks.CompletionCallback
            public void onFailure(@NotNull IAutelCode iAutelCode, @Nullable String str) {
                Intrinsics.checkNotNullParameter(iAutelCode, "code");
                changeRTKConfigCallback.onUpdateConfigFailure(iAutelCode, str);
            }
        });
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x003b  */
    @Override // com.autel.drone.sdk.vmodelx.interfaces.IRTKManager
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void switchNestRtkMode(double r8, double r10, double r12) {
        /*
            r7 = this;
            r0 = r8
            com.autel.drone.sdk.vmodelx.manager.keyvalue.value.nest.bean.rtk.NestRtkModeCommand r1 = new com.autel.drone.sdk.vmodelx.manager.keyvalue.value.nest.bean.rtk.NestRtkModeCommand
            r2 = r1
            r7 = r2
            r1.<init>()
            r1 = 0
            int r0 = (r0 > r1 ? 1 : (r0 == r1 ? 0 : -1))
            if (r0 != 0) goto L12
            r0 = 1
            goto L13
        L12:
            r0 = 0
        L13:
            if (r0 != 0) goto L3b
            r0 = r10
            r1 = 0
            int r0 = (r0 > r1 ? 1 : (r0 == r1 ? 0 : -1))
            if (r0 != 0) goto L20
            r0 = 1
            goto L21
        L20:
            r0 = 0
        L21:
            if (r0 != 0) goto L3b
            r0 = r7
            r1 = r0
            r2 = r0; r3 = r1; 
            r4 = 1
            r3.setWorkMode(r4)
            r3 = r8
            r2.setLatitude(r3)
            r2 = r10
            r1.setLongitude(r2)
            r1 = r12
            r0.setAltitude(r1)
            goto L4f
        L3b:
            r0 = r7
            r1 = r0
            r2 = r0; r3 = r1; 
            r4 = 0
            r3.setLatitude(r4)
            r3 = 0
            r2.setLongitude(r3)
            r2 = r12
            r1.setAltitude(r2)
            r1 = 0
            r0.setWorkMode(r1)
        L4f:
            com.autel.drone.sdk.vmodelx.manager.NestModelManager$Companion r0 = com.autel.drone.sdk.vmodelx.manager.NestModelManager.Companion
            com.autel.drone.sdk.vmodelx.manager.NestModelManager r0 = r0.getInstance()
            r1 = r7
            com.autel.drone.sdk.vmodelx.manager.RTKManager$switchNestRtkMode$1 r2 = new com.autel.drone.sdk.vmodelx.manager.RTKManager$switchNestRtkMode$1
            r3 = r2
            r8 = r3
            r3 = r7
            r2.<init>()
            r2 = r8
            r0.setNestSystemRtkMode(r1, r2)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.autel.drone.sdk.vmodelx.manager.RTKManager.switchNestRtkMode(double, double, double):void");
    }

    @Override // com.autel.drone.sdk.vmodelx.interfaces.IRTKManager
    public void autherNetRtk(@NotNull String str, @NotNull String str2, @Nullable String str3, @NotNull CommonCallbacks.CompletionCallback completionCallback) {
        Intrinsics.checkNotNullParameter(str, "userName");
        Intrinsics.checkNotNullParameter(str2, "password");
        Intrinsics.checkNotNullParameter(completionCallback, "callback");
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2)) {
            Log.d("RTKManager", "userName or password  isEmpty");
            completionCallback.onFailure(AutelStatusCode.ROS_ERROR, "userName or password  isEmpty");
            return;
        }
        if (this.ntripRtkManager == null) {
            iniNtripManager();
        }
        NtrRTKManager ntrRTKManager = this.ntripRtkManager;
        if (ntrRTKManager != null) {
            if (str3 == null) {
                str3 = "AUTO";
            }
            ntrRTKManager.connectMountPoint(str, str2, str3);
        }
        completionCallback.onSuccess();
    }

    @Override // com.autel.drone.sdk.vmodelx.interfaces.IRTKManager
    public void autherQianxunRtk(@NotNull String str, @NotNull String str2, @NotNull String str3, @NotNull String str4, @NotNull final CommonCallbacks.CompletionCallback completionCallback) {
        Intrinsics.checkNotNullParameter(str, "mKey");
        Intrinsics.checkNotNullParameter(str2, "mSecret");
        Intrinsics.checkNotNullParameter(str3, "mDeviceType");
        Intrinsics.checkNotNullParameter(str4, "mDeviceId");
        Intrinsics.checkNotNullParameter(completionCallback, "callback");
        QianxunRTKManager companion = QianxunRTKManager.Companion.getInstance();
        AuthInfo authInfo = new AuthInfo();
        authInfo.key = str;
        authInfo.secret = str2;
        authInfo.deviceType = str3;
        authInfo.deviceId = str4;
        Unit unit = Unit.INSTANCE;
        companion.setAuthInfo(authInfo, new QianxunRTKManager.Callback() { // from class: com.autel.drone.sdk.vmodelx.manager.RTKManager.autherQianxunRtk.2
            @Override // com.autel.drone.sdk.vmodelx.rtk.qianxun.QianxunRTKManager.Callback
            public void onQianxunDiffData(@Nullable byte[] bArr) {
                RTKManager.this.uploadDiffData(bArr);
            }

            @Override // com.autel.drone.sdk.vmodelx.rtk.qianxun.QianxunRTKManager.Callback
            public void onErrorCodeCallback(int i) {
                if (i == -5000) {
                    completionCallback.onFailure(RtkStatusCode.ACCOUNT_NOT_EXIST, "Account is not exist");
                } else {
                    completionCallback.onFailure(RtkStatusCode.ACCOUNT_AUTOR_FAILED, "Authentication failed");
                }
            }

            @Override // com.autel.drone.sdk.vmodelx.rtk.qianxun.QianxunRTKManager.Callback
            public void onAuthedSuccess() {
                completionCallback.onSuccess();
            }
        });
    }

    public final void uploadDiffData(@Nullable byte[] bArr) {
        if ((bArr == null ? 0 : bArr.length) < 48) {
            return;
        }
        if (Util.and(bArr == null ? (byte) 0 : bArr[0], 255) != 211) {
            return;
        }
        int iAnd = Util.and(bArr == null ? (byte) 0 : bArr[1], 255) % 4;
        Util.and(bArr == null ? (byte) 0 : bArr[2], 255);
        if (400 > (bArr == null ? 0 : bArr.length)) {
            return;
        }
        int i = 1;
        ArrayMap arrayMap = new ArrayMap();
        while (true) {
            if ((bArr == null ? 0 : Integer.valueOf(bArr.length).intValue()) > 0) {
                if ((bArr == null ? 0 : Integer.valueOf(bArr.length).intValue()) <= 400) {
                    arrayMap.put(Integer.valueOf(i), bArr);
                    break;
                }
                byte[] bArr2 = bArr;
                byte[] bArr3 = bArr;
                int i2 = i;
                byte[] bArr4 = new byte[400];
                System.arraycopy(bArr, 0, bArr4, 0, 400);
                i++;
                arrayMap.put(Integer.valueOf(i2), bArr4);
                Intrinsics.checkNotNull(bArr3);
                bArr = new byte[bArr3.length - 400];
                System.arraycopy(bArr2, 400, bArr, 0, bArr3.length - 400);
            } else {
                break;
            }
        }
        this.packagesId++;
        Iterator it = arrayMap.keySet().iterator();
        while (it.hasNext()) {
            int iIntValue = ((Number) it.next()).intValue();
            sendReceivedData((byte[]) arrayMap.get(Integer.valueOf(iIntValue)), this.packagesId, arrayMap.size(), iIntValue);
        }
    }
}
