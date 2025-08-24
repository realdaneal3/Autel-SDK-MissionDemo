package com.autel.drone.sdk.vmodelx.manager;

import android.os.Handler;
import android.os.Looper;
import com.autel.drone.sdk.log.SDKLog;
import com.autel.drone.sdk.pbprotocol.HeartbeatProcessor;
import com.autel.drone.sdk.pbprotocol.constants.Constants;
import com.autel.drone.sdk.vmodelx.device.IAutelCameraListener;
import com.autel.drone.sdk.vmodelx.dronestate.CameraStateMachineBean;
import com.autel.drone.sdk.vmodelx.dronestate.GimbalStateMachineBean;
import com.autel.drone.sdk.vmodelx.interfaces.IAutelDroneDevice;
import com.autel.drone.sdk.vmodelx.interfaces.IDataService;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.callback.CommonCallbacks;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.key.CameraKey;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.key.CommonKey;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.key.GimbalKey;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.key.base.AutelKey;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.key.base.KeyTools;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.camera.bean.CameraAFAEStatusBean;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.camera.bean.CameraStatusBean;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.camera.bean.PhotoResolutionEnum;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.camera.bean.ProfessionalParamInfoBean;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.camera.bean.StorageStatusInfoBean;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.camera.bean.VideoResolutionBean;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.flight.bean.DroneSystemStateHFNtfyBean;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.flight.bean.DroneSystemStateLFNtfyBean;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.flight.bean.DroneWarningStateNtfyBean;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.flight.bean.FlightControlStatusInfo;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.gimbal.bean.DroneGimbalStateBean;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv = {1, 5, 1}, k = 1, xi = 48, d1 = {"��v\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\u0010!\n\u0002\u0018\u0002\n��\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\u0018\u0002\n��\n\u0002\u0010\t\n��\n\u0002\u0018\u0002\n��\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b!*\f\u0004\u0007\r\u0016\u0019\u001c\u001f\"+.14\u0018�� V2\u00020\u0001:\u0002VWB\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\b\u00106\u001a\u000207H\u0016J\b\u00108\u001a\u000207H\u0016J\u000e\u00109\u001a\u0002072\u0006\u0010:\u001a\u00020\u000bJ\b\u0010;\u001a\u000207H\u0016J\u000e\u0010<\u001a\u0002072\u0006\u0010\u000f\u001a\u00020\u0010J\b\u0010=\u001a\u000207H\u0016J\b\u0010>\u001a\u000207H\u0016J\b\u0010?\u001a\u000207H\u0016J\b\u0010@\u001a\u000207H\u0016J\b\u0010A\u001a\u000207H\u0016J\b\u0010B\u001a\u000207H\u0016J\b\u0010C\u001a\u000207H\u0016J\b\u0010D\u001a\u000207H\u0016J\b\u0010E\u001a\u000207H\u0016J\b\u0010F\u001a\u000207H\u0002J\b\u0010G\u001a\u000207H\u0016J\b\u0010H\u001a\u000207H\u0016J\u000e\u0010I\u001a\u0002072\u0006\u0010:\u001a\u00020\u000bJ\b\u0010J\u001a\u000207H\u0016J\u000e\u0010K\u001a\u0002072\u0006\u0010\u000f\u001a\u00020\u0010J\b\u0010L\u001a\u000207H\u0016J\b\u0010M\u001a\u000207H\u0016J\b\u0010N\u001a\u000207H\u0016J\b\u0010O\u001a\u000207H\u0016J\b\u0010P\u001a\u000207H\u0016J\b\u0010Q\u001a\u000207H\u0016J\b\u0010R\u001a\u000207H\u0016J\b\u0010S\u001a\u000207H\u0016J\b\u0010T\u001a\u000207H\u0016J\b\u0010U\u001a\u000207H\u0002R\u0010\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0005R\u0010\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\bR\u0014\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\nX\u0082\u000e¢\u0006\u0002\n��R\u0010\u0010\f\u001a\u00020\rX\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u000eR\u001a\u0010\u000f\u001a\u00020\u0010X\u0086.¢\u0006\u000e\n��\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014R\u0010\u0010\u0015\u001a\u00020\u0016X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0017R\u0010\u0010\u0018\u001a\u00020\u0019X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u001aR\u0010\u0010\u001b\u001a\u00020\u001cX\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u001dR\u0010\u0010\u001e\u001a\u00020\u001fX\u0082\u0004¢\u0006\u0004\n\u0002\u0010 R\u0010\u0010!\u001a\u00020\"X\u0082\u0004¢\u0006\u0004\n\u0002\u0010#R\u000e\u0010$\u001a\u00020%X\u0082\u0004¢\u0006\u0002\n��R\u000e\u0010&\u001a\u00020'X\u0082\u000e¢\u0006\u0002\n��R\u000e\u0010(\u001a\u00020)X\u0082\u0004¢\u0006\u0002\n��R\u0010\u0010*\u001a\u00020+X\u0082\u0004¢\u0006\u0004\n\u0002\u0010,R\u0010\u0010-\u001a\u00020.X\u0082\u0004¢\u0006\u0004\n\u0002\u0010/R\u0010\u00100\u001a\u000201X\u0082\u0004¢\u0006\u0004\n\u0002\u00102R\u0010\u00103\u001a\u000204X\u0082\u0004¢\u0006\u0004\n\u0002\u00105¨\u0006X"}, d2 = {"Lcom/autel/drone/sdk/vmodelx/manager/SDKDataService;", "Lcom/autel/drone/sdk/vmodelx/interfaces/IDataService;", "()V", "aeAfStatusCallback", "com/autel/drone/sdk/vmodelx/manager/SDKDataService$aeAfStatusCallback$1", "Lcom/autel/drone/sdk/vmodelx/manager/SDKDataService$aeAfStatusCallback$1;", "aeLockCallBack", "com/autel/drone/sdk/vmodelx/manager/SDKDataService$aeLockCallBack$1", "Lcom/autel/drone/sdk/vmodelx/manager/SDKDataService$aeLockCallBack$1;", "cameraListenerList", "", "Lcom/autel/drone/sdk/vmodelx/device/IAutelCameraListener;", "cameraStatusCallback", "com/autel/drone/sdk/vmodelx/manager/SDKDataService$cameraStatusCallback$1", "Lcom/autel/drone/sdk/vmodelx/manager/SDKDataService$cameraStatusCallback$1;", "device", "Lcom/autel/drone/sdk/vmodelx/interfaces/IAutelDroneDevice;", "getDevice", "()Lcom/autel/drone/sdk/vmodelx/interfaces/IAutelDroneDevice;", "setDevice", "(Lcom/autel/drone/sdk/vmodelx/interfaces/IAutelDroneDevice;)V", "droneSystemStateHFCallBack", "com/autel/drone/sdk/vmodelx/manager/SDKDataService$droneSystemStateHFCallBack$1", "Lcom/autel/drone/sdk/vmodelx/manager/SDKDataService$droneSystemStateHFCallBack$1;", "droneSystemStateLFCallBack", "com/autel/drone/sdk/vmodelx/manager/SDKDataService$droneSystemStateLFCallBack$1", "Lcom/autel/drone/sdk/vmodelx/manager/SDKDataService$droneSystemStateLFCallBack$1;", "droneWarningStateCallBack", "com/autel/drone/sdk/vmodelx/manager/SDKDataService$droneWarningStateCallBack$1", "Lcom/autel/drone/sdk/vmodelx/manager/SDKDataService$droneWarningStateCallBack$1;", "flightControlStatusCallBack", "com/autel/drone/sdk/vmodelx/manager/SDKDataService$flightControlStatusCallBack$1", "Lcom/autel/drone/sdk/vmodelx/manager/SDKDataService$flightControlStatusCallBack$1;", "gimbalStateCallBack", "com/autel/drone/sdk/vmodelx/manager/SDKDataService$gimbalStateCallBack$1", "Lcom/autel/drone/sdk/vmodelx/manager/SDKDataService$gimbalStateCallBack$1;", "mHandler", "Landroid/os/Handler;", "mLastReceiveCameraTime", "", "mRunnable", "Ljava/lang/Runnable;", "photoResolutionCallBack", "com/autel/drone/sdk/vmodelx/manager/SDKDataService$photoResolutionCallBack$1", "Lcom/autel/drone/sdk/vmodelx/manager/SDKDataService$photoResolutionCallBack$1;", "professionalParamCallback", "com/autel/drone/sdk/vmodelx/manager/SDKDataService$professionalParamCallback$1", "Lcom/autel/drone/sdk/vmodelx/manager/SDKDataService$professionalParamCallback$1;", "storageStatusCallback", "com/autel/drone/sdk/vmodelx/manager/SDKDataService$storageStatusCallback$1", "Lcom/autel/drone/sdk/vmodelx/manager/SDKDataService$storageStatusCallback$1;", "videoResolutionCallBack", "com/autel/drone/sdk/vmodelx/manager/SDKDataService$videoResolutionCallBack$1", "Lcom/autel/drone/sdk/vmodelx/manager/SDKDataService$videoResolutionCallBack$1;", "addAeAfStateListen", "", "addAeLockListen", "addCameraListener", "listener", "addCameraStatusListen", "addDroneStateListener", "addDroneSystemStatusHFNtfyListen", "addDroneSystemStatusLFNtfyListen", "addDroneWarningListen", "addDroneWorkStatusListen", "addGimbalStateListen", "addPhotoResolutionListen", "addProfessionalParamListen", "addStorageStatusListen", "addVideoResolutionListen", "cancelTimer", "removeAeAfStateListen", "removeAeLockListen", "removeCameraListener", "removeCameraStatusListen", "removeDroneStateListener", "removeDroneSystemStatusHFNtfyListen", "removeDroneSystemStatusLFNtfyListen", "removeDroneWarningListen", "removeDroneWorkStatusListen", "removeGimbalStateListen", "removePhotoResolutionListen", "removeProfessionalParamListen", "removeStorageStatusListen", "removeVideoResolutionListen", "startTimer", "Companion", "Holder", "expose_release"})
/* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/vmodelx/manager/SDKDataService.class */
public final class SDKDataService implements IDataService {

    @NotNull
    public static final Companion Companion = new Companion(null);

    @NotNull
    private static final String CLASS_NAME = "[SDKDataService]";

    @NotNull
    private static final String TAG = "MSDK_PROTO";
    private static final long TIMEOUT_CAMERA = 5000;

    @NotNull
    private List<IAutelCameraListener> cameraListenerList;
    private long mLastReceiveCameraTime;
    public IAutelDroneDevice device;

    @NotNull
    private final SDKDataService$professionalParamCallback$1 professionalParamCallback;

    @NotNull
    private final SDKDataService$cameraStatusCallback$1 cameraStatusCallback;

    @NotNull
    private final Handler mHandler;

    @NotNull
    private final Runnable mRunnable;

    @NotNull
    private final SDKDataService$aeAfStatusCallback$1 aeAfStatusCallback;

    @NotNull
    private final SDKDataService$storageStatusCallback$1 storageStatusCallback;

    @NotNull
    private final SDKDataService$aeLockCallBack$1 aeLockCallBack;

    @NotNull
    private final SDKDataService$photoResolutionCallBack$1 photoResolutionCallBack;

    @NotNull
    private final SDKDataService$videoResolutionCallBack$1 videoResolutionCallBack;

    @NotNull
    private final SDKDataService$droneSystemStateHFCallBack$1 droneSystemStateHFCallBack;

    @NotNull
    private final SDKDataService$droneSystemStateLFCallBack$1 droneSystemStateLFCallBack;

    @NotNull
    private final SDKDataService$flightControlStatusCallBack$1 flightControlStatusCallBack;

    @NotNull
    private final SDKDataService$droneWarningStateCallBack$1 droneWarningStateCallBack;

    @NotNull
    private final SDKDataService$gimbalStateCallBack$1 gimbalStateCallBack;

    @Metadata(mv = {1, 5, 1}, k = 1, xi = 48, d1 = {"�� \n\u0002\u0018\u0002\n\u0002\u0010��\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\t\n��\n\u0002\u0018\u0002\n��\b\u0086\u0003\u0018��2\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0006\u0010\b\u001a\u00020\tR\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n��R\u000e\u0010\u0005\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n��R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082T¢\u0006\u0002\n��¨\u0006\n"}, d2 = {"Lcom/autel/drone/sdk/vmodelx/manager/SDKDataService$Companion;", "", "()V", "CLASS_NAME", "", "TAG", "TIMEOUT_CAMERA", "", "getInstance", "Lcom/autel/drone/sdk/vmodelx/manager/SDKDataService;", "expose_release"})
    /* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/vmodelx/manager/SDKDataService$Companion.class */
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final SDKDataService getInstance() {
            return Holder.INSTANCE.getInstance();
        }
    }

    @Metadata(mv = {1, 5, 1}, k = 1, xi = 48, d1 = {"��\u0014\n\u0002\u0018\u0002\n\u0002\u0010��\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÂ\u0002\u0018��2\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n��\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lcom/autel/drone/sdk/vmodelx/manager/SDKDataService$Holder;", "", "()V", "instance", "Lcom/autel/drone/sdk/vmodelx/manager/SDKDataService;", "getInstance", "()Lcom/autel/drone/sdk/vmodelx/manager/SDKDataService;", "expose_release"})
    /* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/vmodelx/manager/SDKDataService$Holder.class */
    public static final class Holder {

        @NotNull
        public static final Holder INSTANCE = new Holder();

        @NotNull
        private static final SDKDataService instance = new SDKDataService(null);

        private Holder() {
        }

        @NotNull
        public final SDKDataService getInstance() {
            return instance;
        }
    }

    /* JADX WARN: Type inference failed for: r10v1, types: [com.autel.drone.sdk.vmodelx.manager.SDKDataService$aeAfStatusCallback$1] */
    /* JADX WARN: Type inference failed for: r14v1, types: [com.autel.drone.sdk.vmodelx.manager.SDKDataService$cameraStatusCallback$1] */
    /* JADX WARN: Type inference failed for: r15v1, types: [com.autel.drone.sdk.vmodelx.manager.SDKDataService$professionalParamCallback$1] */
    /* JADX WARN: Type inference failed for: r1v1, types: [com.autel.drone.sdk.vmodelx.manager.SDKDataService$gimbalStateCallBack$1] */
    /* JADX WARN: Type inference failed for: r2v1, types: [com.autel.drone.sdk.vmodelx.manager.SDKDataService$droneWarningStateCallBack$1] */
    /* JADX WARN: Type inference failed for: r3v1, types: [com.autel.drone.sdk.vmodelx.manager.SDKDataService$flightControlStatusCallBack$1] */
    /* JADX WARN: Type inference failed for: r4v1, types: [com.autel.drone.sdk.vmodelx.manager.SDKDataService$droneSystemStateLFCallBack$1] */
    /* JADX WARN: Type inference failed for: r5v1, types: [com.autel.drone.sdk.vmodelx.manager.SDKDataService$droneSystemStateHFCallBack$1] */
    /* JADX WARN: Type inference failed for: r6v1, types: [com.autel.drone.sdk.vmodelx.manager.SDKDataService$videoResolutionCallBack$1] */
    /* JADX WARN: Type inference failed for: r7v1, types: [com.autel.drone.sdk.vmodelx.manager.SDKDataService$photoResolutionCallBack$1] */
    /* JADX WARN: Type inference failed for: r8v1, types: [com.autel.drone.sdk.vmodelx.manager.SDKDataService$aeLockCallBack$1] */
    /* JADX WARN: Type inference failed for: r9v1, types: [com.autel.drone.sdk.vmodelx.manager.SDKDataService$storageStatusCallback$1] */
    private SDKDataService() {
        this.cameraListenerList = new ArrayList();
        this.professionalParamCallback = new CommonCallbacks.KeyListener<ProfessionalParamInfoBean>() { // from class: com.autel.drone.sdk.vmodelx.manager.SDKDataService$professionalParamCallback$1
            @Override // com.autel.drone.sdk.vmodelx.manager.keyvalue.callback.CommonCallbacks.KeyListener
            public void onValueChange(@Nullable ProfessionalParamInfoBean professionalParamInfoBean, @NotNull ProfessionalParamInfoBean professionalParamInfoBean2) {
                Intrinsics.checkNotNullParameter(professionalParamInfoBean2, "newValue");
                CameraStateMachineBean cameraStateMachineBean = this.this$0.getDevice().getStateMachine().getCameraStateMachineList().get(0);
                if (cameraStateMachineBean == null) {
                    return;
                }
                cameraStateMachineBean.setProfessionalParamInfoBean(professionalParamInfoBean2);
            }
        };
        this.cameraStatusCallback = new CommonCallbacks.KeyListener<CameraStatusBean>() { // from class: com.autel.drone.sdk.vmodelx.manager.SDKDataService$cameraStatusCallback$1
            @Override // com.autel.drone.sdk.vmodelx.manager.keyvalue.callback.CommonCallbacks.KeyListener
            public void onValueChange(@Nullable CameraStatusBean cameraStatusBean, @NotNull CameraStatusBean cameraStatusBean2) {
                Intrinsics.checkNotNullParameter(cameraStatusBean2, "newValue");
                CameraStateMachineBean cameraStateMachineBean = this.this$0.getDevice().getStateMachine().getCameraStateMachineList().get(0);
                if (cameraStateMachineBean != null) {
                    cameraStateMachineBean.setStateBean(cameraStatusBean2);
                }
                long jCurrentTimeMillis = System.currentTimeMillis();
                if (jCurrentTimeMillis - this.this$0.mLastReceiveCameraTime > HeartbeatProcessor.TIMEOUT_DRONE) {
                    long j = this.this$0.mLastReceiveCameraTime;
                    long j2 = jCurrentTimeMillis - this.this$0.mLastReceiveCameraTime;
                    SDKLog.i(Constants.MSDK_PROTO_TAG, "[SDKDataService][CONNECTED] mLastReceiveCameraTime=" + j + "," + this);
                    this.this$0.mLastReceiveCameraTime = jCurrentTimeMillis;
                    List list = this.this$0.cameraListenerList;
                    SDKDataService sDKDataService = this.this$0;
                    Iterator it = list.iterator();
                    while (it.hasNext()) {
                        ((IAutelCameraListener) it.next()).onCameraChangedListener(true, 0, sDKDataService.getDevice());
                    }
                    this.this$0.startTimer();
                }
                this.this$0.mLastReceiveCameraTime = jCurrentTimeMillis;
            }
        };
        this.mHandler = new Handler(Looper.getMainLooper());
        this.mRunnable = () -> {
            m11190mRunnable$lambda1(r11);
        };
        this.aeAfStatusCallback = new CommonCallbacks.KeyListener<CameraAFAEStatusBean>() { // from class: com.autel.drone.sdk.vmodelx.manager.SDKDataService$aeAfStatusCallback$1
            @Override // com.autel.drone.sdk.vmodelx.manager.keyvalue.callback.CommonCallbacks.KeyListener
            public void onValueChange(@Nullable CameraAFAEStatusBean cameraAFAEStatusBean, @NotNull CameraAFAEStatusBean cameraAFAEStatusBean2) {
                Intrinsics.checkNotNullParameter(cameraAFAEStatusBean2, "newValue");
                CameraStateMachineBean cameraStateMachineBean = this.this$0.getDevice().getStateMachine().getCameraStateMachineList().get(0);
                if (cameraStateMachineBean != null) {
                    cameraStateMachineBean.setAEAfState(cameraAFAEStatusBean2);
                }
                SDKLog.d(Constants.MSDK_PROTO_TAG, "[SDKDataService][AE/AF状态]");
            }
        };
        this.storageStatusCallback = new CommonCallbacks.KeyListener<StorageStatusInfoBean>() { // from class: com.autel.drone.sdk.vmodelx.manager.SDKDataService$storageStatusCallback$1
            @Override // com.autel.drone.sdk.vmodelx.manager.keyvalue.callback.CommonCallbacks.KeyListener
            public void onValueChange(@Nullable StorageStatusInfoBean storageStatusInfoBean, @NotNull StorageStatusInfoBean storageStatusInfoBean2) {
                Intrinsics.checkNotNullParameter(storageStatusInfoBean2, "newValue");
                CameraStateMachineBean cameraStateMachineBean = this.this$0.getDevice().getStateMachine().getCameraStateMachineList().get(0);
                if (cameraStateMachineBean != null) {
                    cameraStateMachineBean.setStorageStatusInfo(storageStatusInfoBean2);
                }
                SDKLog.d(Constants.MSDK_PROTO_TAG, "[SDKDataService][存储状态信息]");
            }
        };
        this.aeLockCallBack = new CommonCallbacks.KeyListener<Boolean>() { // from class: com.autel.drone.sdk.vmodelx.manager.SDKDataService$aeLockCallBack$1
            public void onValueChange(@Nullable Boolean bool, boolean z) {
                CameraStateMachineBean cameraStateMachineBean = this.this$0.getDevice().getStateMachine().getCameraStateMachineList().get(0);
                if (cameraStateMachineBean != null) {
                    cameraStateMachineBean.setAeLock(z);
                }
                SDKLog.d(Constants.MSDK_PROTO_TAG, "[SDKDataService][AELock信息]");
            }

            @Override // com.autel.drone.sdk.vmodelx.manager.keyvalue.callback.CommonCallbacks.KeyListener
            public /* bridge */ /* synthetic */ void onValueChange(Boolean bool, Boolean bool2) {
                onValueChange(bool, bool2.booleanValue());
            }
        };
        this.photoResolutionCallBack = new CommonCallbacks.KeyListener<PhotoResolutionEnum>() { // from class: com.autel.drone.sdk.vmodelx.manager.SDKDataService$photoResolutionCallBack$1
            @Override // com.autel.drone.sdk.vmodelx.manager.keyvalue.callback.CommonCallbacks.KeyListener
            public void onValueChange(@Nullable PhotoResolutionEnum photoResolutionEnum, @NotNull PhotoResolutionEnum photoResolutionEnum2) {
                Intrinsics.checkNotNullParameter(photoResolutionEnum2, "newValue");
                CameraStateMachineBean cameraStateMachineBean = this.this$0.getDevice().getStateMachine().getCameraStateMachineList().get(0);
                if (cameraStateMachineBean != null) {
                    cameraStateMachineBean.setPhotoResolutionBean(photoResolutionEnum2);
                }
                SDKLog.d(Constants.MSDK_PROTO_TAG, "[SDKDataService][相机拍照分辨率信息]");
            }
        };
        this.videoResolutionCallBack = new CommonCallbacks.KeyListener<VideoResolutionBean>() { // from class: com.autel.drone.sdk.vmodelx.manager.SDKDataService$videoResolutionCallBack$1
            @Override // com.autel.drone.sdk.vmodelx.manager.keyvalue.callback.CommonCallbacks.KeyListener
            public void onValueChange(@Nullable VideoResolutionBean videoResolutionBean, @NotNull VideoResolutionBean videoResolutionBean2) {
                Intrinsics.checkNotNullParameter(videoResolutionBean2, "newValue");
                CameraStateMachineBean cameraStateMachineBean = this.this$0.getDevice().getStateMachine().getCameraStateMachineList().get(0);
                if (cameraStateMachineBean != null) {
                    cameraStateMachineBean.setVideoResolutionBean(videoResolutionBean2);
                }
                SDKLog.d(Constants.MSDK_PROTO_TAG, "[SDKDataService][相机录像分辨率信息]");
            }
        };
        this.droneSystemStateHFCallBack = new CommonCallbacks.KeyListener<DroneSystemStateHFNtfyBean>() { // from class: com.autel.drone.sdk.vmodelx.manager.SDKDataService$droneSystemStateHFCallBack$1
            @Override // com.autel.drone.sdk.vmodelx.manager.keyvalue.callback.CommonCallbacks.KeyListener
            public void onValueChange(@Nullable DroneSystemStateHFNtfyBean droneSystemStateHFNtfyBean, @NotNull DroneSystemStateHFNtfyBean droneSystemStateHFNtfyBean2) {
                Intrinsics.checkNotNullParameter(droneSystemStateHFNtfyBean2, "newValue");
                this.this$0.getDevice().getStateMachine().setDroneSystemStateHFNtfyBean(droneSystemStateHFNtfyBean2);
            }
        };
        this.droneSystemStateLFCallBack = new CommonCallbacks.KeyListener<DroneSystemStateLFNtfyBean>() { // from class: com.autel.drone.sdk.vmodelx.manager.SDKDataService$droneSystemStateLFCallBack$1
            @Override // com.autel.drone.sdk.vmodelx.manager.keyvalue.callback.CommonCallbacks.KeyListener
            public void onValueChange(@Nullable DroneSystemStateLFNtfyBean droneSystemStateLFNtfyBean, @NotNull DroneSystemStateLFNtfyBean droneSystemStateLFNtfyBean2) {
                Intrinsics.checkNotNullParameter(droneSystemStateLFNtfyBean2, "newValue");
                this.this$0.getDevice().getStateMachine().setDroneSystemStateLFNtfyBean(droneSystemStateLFNtfyBean2);
            }
        };
        this.flightControlStatusCallBack = new CommonCallbacks.KeyListener<FlightControlStatusInfo>() { // from class: com.autel.drone.sdk.vmodelx.manager.SDKDataService$flightControlStatusCallBack$1
            @Override // com.autel.drone.sdk.vmodelx.manager.keyvalue.callback.CommonCallbacks.KeyListener
            public void onValueChange(@Nullable FlightControlStatusInfo flightControlStatusInfo, @NotNull FlightControlStatusInfo flightControlStatusInfo2) {
                Intrinsics.checkNotNullParameter(flightControlStatusInfo2, "newValue");
                this.this$0.getDevice().getStateMachine().setFlightControlStatusInfo(flightControlStatusInfo2);
            }
        };
        this.droneWarningStateCallBack = new CommonCallbacks.KeyListener<DroneWarningStateNtfyBean>() { // from class: com.autel.drone.sdk.vmodelx.manager.SDKDataService$droneWarningStateCallBack$1
            @Override // com.autel.drone.sdk.vmodelx.manager.keyvalue.callback.CommonCallbacks.KeyListener
            public void onValueChange(@Nullable DroneWarningStateNtfyBean droneWarningStateNtfyBean, @NotNull DroneWarningStateNtfyBean droneWarningStateNtfyBean2) {
                Intrinsics.checkNotNullParameter(droneWarningStateNtfyBean2, "newValue");
                this.this$0.getDevice().getStateMachine().setDroneWarningStateNtfyBean(droneWarningStateNtfyBean2);
            }
        };
        this.gimbalStateCallBack = new CommonCallbacks.KeyListener<DroneGimbalStateBean>() { // from class: com.autel.drone.sdk.vmodelx.manager.SDKDataService$gimbalStateCallBack$1
            @Override // com.autel.drone.sdk.vmodelx.manager.keyvalue.callback.CommonCallbacks.KeyListener
            public void onValueChange(@Nullable DroneGimbalStateBean droneGimbalStateBean, @NotNull DroneGimbalStateBean droneGimbalStateBean2) {
                Intrinsics.checkNotNullParameter(droneGimbalStateBean2, "newValue");
                GimbalStateMachineBean gimbalStateMachineBean = this.this$0.getDevice().getStateMachine().getGimbalStateMachineList().get(0);
                if (gimbalStateMachineBean == null) {
                    return;
                }
                gimbalStateMachineBean.setDroneGimbalStateBean(droneGimbalStateBean2);
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void startTimer() {
        this.mHandler.postDelayed(this.mRunnable, 5000 - (System.currentTimeMillis() - this.mLastReceiveCameraTime));
    }

    private final void cancelTimer() {
        this.mHandler.removeCallbacks(this.mRunnable);
    }

    /* renamed from: mRunnable$lambda-1, reason: not valid java name */
    private static final void m11190mRunnable$lambda1(SDKDataService sDKDataService) {
        Intrinsics.checkNotNullParameter(sDKDataService, "this$0");
        long jCurrentTimeMillis = System.currentTimeMillis();
        long j = sDKDataService.mLastReceiveCameraTime;
        if (jCurrentTimeMillis - j <= 5000) {
            sDKDataService.startTimer();
            return;
        }
        long j2 = jCurrentTimeMillis - j;
        SDKLog.i("MSDK_PROTO", "[SDKDataService][DISCONNECT] mLastReceiveCameraTime=" + j + "，" + sDKDataService);
        Iterator<T> it = sDKDataService.cameraListenerList.iterator();
        while (it.hasNext()) {
            ((IAutelCameraListener) it.next()).onCameraChangedListener(false, 0, sDKDataService.getDevice());
        }
        sDKDataService.cancelTimer();
    }

    public /* synthetic */ SDKDataService(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    public final void addCameraListener(@NotNull IAutelCameraListener iAutelCameraListener) {
        Intrinsics.checkNotNullParameter(iAutelCameraListener, "listener");
        this.cameraListenerList.add(iAutelCameraListener);
    }

    public final void removeCameraListener(@NotNull IAutelCameraListener iAutelCameraListener) {
        Intrinsics.checkNotNullParameter(iAutelCameraListener, "listener");
        this.cameraListenerList.remove(iAutelCameraListener);
    }

    @NotNull
    public final IAutelDroneDevice getDevice() {
        IAutelDroneDevice iAutelDroneDevice = this.device;
        if (iAutelDroneDevice != null) {
            return iAutelDroneDevice;
        }
        Intrinsics.throwUninitializedPropertyAccessException("device");
        return null;
    }

    public final void setDevice(@NotNull IAutelDroneDevice iAutelDroneDevice) {
        Intrinsics.checkNotNullParameter(iAutelDroneDevice, "<set-?>");
        this.device = iAutelDroneDevice;
    }

    public final void addDroneStateListener(@NotNull IAutelDroneDevice iAutelDroneDevice) {
        Intrinsics.checkNotNullParameter(iAutelDroneDevice, "device");
        setDevice(iAutelDroneDevice);
        addProfessionalParamListen();
        addCameraStatusListen();
        addAeAfStateListen();
        addStorageStatusListen();
        addAeLockListen();
        addPhotoResolutionListen();
        addVideoResolutionListen();
        addDroneSystemStatusHFNtfyListen();
        addDroneSystemStatusLFNtfyListen();
        addDroneWorkStatusListen();
        addDroneWarningListen();
        addGimbalStateListen();
    }

    public final void removeDroneStateListener(@NotNull IAutelDroneDevice iAutelDroneDevice) {
        Intrinsics.checkNotNullParameter(iAutelDroneDevice, "device");
        setDevice(iAutelDroneDevice);
        removeProfessionalParamListen();
        removeCameraStatusListen();
        removeAeAfStateListen();
        removeStorageStatusListen();
        removeAeLockListen();
        removePhotoResolutionListen();
        removeVideoResolutionListen();
        removeDroneSystemStatusHFNtfyListen();
        removeDroneSystemStatusLFNtfyListen();
        removeDroneWorkStatusListen();
        removeDroneWarningListen();
        removeGimbalStateListen();
    }

    @Override // com.autel.drone.sdk.vmodelx.interfaces.IDataService
    public void addProfessionalParamListen() {
        AutelKey autelKeyCreateKey = KeyTools.createKey(CameraKey.INSTANCE.getKeyProfessionalParamInfo());
        Intrinsics.checkNotNullExpressionValue(autelKeyCreateKey, "createKey(CameraKey.KeyProfessionalParamInfo)");
        getDevice().getKeyManager().listen(autelKeyCreateKey, this.professionalParamCallback);
    }

    @Override // com.autel.drone.sdk.vmodelx.interfaces.IDataService
    public void removeProfessionalParamListen() {
        AutelKey autelKeyCreateKey = KeyTools.createKey(CameraKey.INSTANCE.getKeyProfessionalParamInfo());
        Intrinsics.checkNotNullExpressionValue(autelKeyCreateKey, "createKey(CameraKey.KeyProfessionalParamInfo)");
        getDevice().getKeyManager().cancelListen(autelKeyCreateKey, this.professionalParamCallback);
    }

    @Override // com.autel.drone.sdk.vmodelx.interfaces.IDataService
    public void addCameraStatusListen() {
        AutelKey autelKeyCreateKey = KeyTools.createKey(CameraKey.INSTANCE.getKeyCameraStatus());
        Intrinsics.checkNotNullExpressionValue(autelKeyCreateKey, "createKey(CameraKey.KeyCameraStatus)");
        getDevice().getKeyManager().listen(autelKeyCreateKey, this.cameraStatusCallback);
    }

    @Override // com.autel.drone.sdk.vmodelx.interfaces.IDataService
    public void removeCameraStatusListen() {
        AutelKey autelKeyCreateKey = KeyTools.createKey(CameraKey.INSTANCE.getKeyCameraStatus());
        Intrinsics.checkNotNullExpressionValue(autelKeyCreateKey, "createKey(CameraKey.KeyCameraStatus)");
        getDevice().getKeyManager().cancelListen(autelKeyCreateKey, this.cameraStatusCallback);
    }

    @Override // com.autel.drone.sdk.vmodelx.interfaces.IDataService
    public void addAeAfStateListen() {
        AutelKey autelKeyCreateKey = KeyTools.createKey(CameraKey.INSTANCE.getKeyAeAfStatusChange());
        Intrinsics.checkNotNullExpressionValue(autelKeyCreateKey, "createKey(CameraKey.KeyAeAfStatusChange)");
        getDevice().getKeyManager().listen(autelKeyCreateKey, this.aeAfStatusCallback);
    }

    @Override // com.autel.drone.sdk.vmodelx.interfaces.IDataService
    public void removeAeAfStateListen() {
        AutelKey autelKeyCreateKey = KeyTools.createKey(CameraKey.INSTANCE.getKeyAeAfStatusChange());
        Intrinsics.checkNotNullExpressionValue(autelKeyCreateKey, "createKey(CameraKey.KeyAeAfStatusChange)");
        getDevice().getKeyManager().cancelListen(autelKeyCreateKey, this.aeAfStatusCallback);
    }

    @Override // com.autel.drone.sdk.vmodelx.interfaces.IDataService
    public void addStorageStatusListen() {
        AutelKey autelKeyCreateKey = KeyTools.createKey(CameraKey.INSTANCE.getKeyStorageStatusInfo());
        Intrinsics.checkNotNullExpressionValue(autelKeyCreateKey, "createKey(CameraKey.KeyStorageStatusInfo)");
        getDevice().getKeyManager().listen(autelKeyCreateKey, this.storageStatusCallback);
    }

    @Override // com.autel.drone.sdk.vmodelx.interfaces.IDataService
    public void removeStorageStatusListen() {
        AutelKey autelKeyCreateKey = KeyTools.createKey(CameraKey.INSTANCE.getKeyStorageStatusInfo());
        Intrinsics.checkNotNullExpressionValue(autelKeyCreateKey, "createKey(CameraKey.KeyStorageStatusInfo)");
        getDevice().getKeyManager().cancelListen(autelKeyCreateKey, this.storageStatusCallback);
    }

    @Override // com.autel.drone.sdk.vmodelx.interfaces.IDataService
    public void addAeLockListen() {
        AutelKey autelKeyCreateKey = KeyTools.createKey(CameraKey.INSTANCE.getKeyAeLockNtfy());
        Intrinsics.checkNotNullExpressionValue(autelKeyCreateKey, "createKey(CameraKey.KeyAeLockNtfy)");
        getDevice().getKeyManager().listen(autelKeyCreateKey, this.aeLockCallBack);
    }

    @Override // com.autel.drone.sdk.vmodelx.interfaces.IDataService
    public void removeAeLockListen() {
        AutelKey autelKeyCreateKey = KeyTools.createKey(CameraKey.INSTANCE.getKeyAeLockNtfy());
        Intrinsics.checkNotNullExpressionValue(autelKeyCreateKey, "createKey(CameraKey.KeyAeLockNtfy)");
        getDevice().getKeyManager().cancelListen(autelKeyCreateKey, this.aeLockCallBack);
    }

    @Override // com.autel.drone.sdk.vmodelx.interfaces.IDataService
    public void addPhotoResolutionListen() {
        AutelKey autelKeyCreateKey = KeyTools.createKey(CameraKey.INSTANCE.getKeyPhotoResolutionNtfy());
        Intrinsics.checkNotNullExpressionValue(autelKeyCreateKey, "createKey(CameraKey.KeyPhotoResolutionNtfy)");
        getDevice().getKeyManager().listen(autelKeyCreateKey, this.photoResolutionCallBack);
    }

    @Override // com.autel.drone.sdk.vmodelx.interfaces.IDataService
    public void removePhotoResolutionListen() {
        AutelKey autelKeyCreateKey = KeyTools.createKey(CameraKey.INSTANCE.getKeyPhotoResolutionNtfy());
        Intrinsics.checkNotNullExpressionValue(autelKeyCreateKey, "createKey(CameraKey.KeyPhotoResolutionNtfy)");
        getDevice().getKeyManager().cancelListen(autelKeyCreateKey, this.photoResolutionCallBack);
    }

    @Override // com.autel.drone.sdk.vmodelx.interfaces.IDataService
    public void addVideoResolutionListen() {
        AutelKey autelKeyCreateKey = KeyTools.createKey(CameraKey.INSTANCE.getKeyVideoResolutionNtfy());
        Intrinsics.checkNotNullExpressionValue(autelKeyCreateKey, "createKey(CameraKey.KeyVideoResolutionNtfy)");
        getDevice().getKeyManager().listen(autelKeyCreateKey, this.videoResolutionCallBack);
    }

    @Override // com.autel.drone.sdk.vmodelx.interfaces.IDataService
    public void removeVideoResolutionListen() {
        AutelKey autelKeyCreateKey = KeyTools.createKey(CameraKey.INSTANCE.getKeyVideoResolutionNtfy());
        Intrinsics.checkNotNullExpressionValue(autelKeyCreateKey, "createKey(CameraKey.KeyVideoResolutionNtfy)");
        getDevice().getKeyManager().listen(autelKeyCreateKey, this.videoResolutionCallBack);
    }

    @Override // com.autel.drone.sdk.vmodelx.interfaces.IDataService
    public void addDroneSystemStatusHFNtfyListen() {
        AutelKey autelKeyCreateKey = KeyTools.createKey(CommonKey.INSTANCE.getKeyDroneSystemStatusHFNtfy());
        Intrinsics.checkNotNullExpressionValue(autelKeyCreateKey, "createKey(CommonKey.keyDroneSystemStatusHFNtfy)");
        getDevice().getKeyManager().listen(autelKeyCreateKey, this.droneSystemStateHFCallBack);
    }

    @Override // com.autel.drone.sdk.vmodelx.interfaces.IDataService
    public void removeDroneSystemStatusHFNtfyListen() {
        AutelKey autelKeyCreateKey = KeyTools.createKey(CommonKey.INSTANCE.getKeyDroneSystemStatusHFNtfy());
        Intrinsics.checkNotNullExpressionValue(autelKeyCreateKey, "createKey(CommonKey.keyDroneSystemStatusHFNtfy)");
        getDevice().getKeyManager().cancelListen(autelKeyCreateKey, this.droneSystemStateHFCallBack);
    }

    @Override // com.autel.drone.sdk.vmodelx.interfaces.IDataService
    public void addDroneSystemStatusLFNtfyListen() {
        AutelKey autelKeyCreateKey = KeyTools.createKey(CommonKey.INSTANCE.getKeyDroneSystemStatusLFNtfy());
        Intrinsics.checkNotNullExpressionValue(autelKeyCreateKey, "createKey(CommonKey.KeyDroneSystemStatusLFNtfy)");
        getDevice().getKeyManager().listen(autelKeyCreateKey, this.droneSystemStateLFCallBack);
    }

    @Override // com.autel.drone.sdk.vmodelx.interfaces.IDataService
    public void removeDroneSystemStatusLFNtfyListen() {
        AutelKey autelKeyCreateKey = KeyTools.createKey(CommonKey.INSTANCE.getKeyDroneSystemStatusLFNtfy());
        Intrinsics.checkNotNullExpressionValue(autelKeyCreateKey, "createKey(CommonKey.KeyDroneSystemStatusLFNtfy)");
        getDevice().getKeyManager().cancelListen(autelKeyCreateKey, this.droneSystemStateLFCallBack);
    }

    @Override // com.autel.drone.sdk.vmodelx.interfaces.IDataService
    public void addDroneWorkStatusListen() {
        AutelKey autelKeyCreateKey = KeyTools.createKey(CommonKey.INSTANCE.getKeyDroneWorkStatusInfoReport());
        Intrinsics.checkNotNullExpressionValue(autelKeyCreateKey, "createKey(CommonKey.KeyDroneWorkStatusInfoReport)");
        getDevice().getKeyManager().listen(autelKeyCreateKey, this.flightControlStatusCallBack);
    }

    @Override // com.autel.drone.sdk.vmodelx.interfaces.IDataService
    public void removeDroneWorkStatusListen() {
        AutelKey autelKeyCreateKey = KeyTools.createKey(CommonKey.INSTANCE.getKeyDroneWorkStatusInfoReport());
        Intrinsics.checkNotNullExpressionValue(autelKeyCreateKey, "createKey(CommonKey.KeyDroneWorkStatusInfoReport)");
        getDevice().getKeyManager().cancelListen(autelKeyCreateKey, this.flightControlStatusCallBack);
    }

    @Override // com.autel.drone.sdk.vmodelx.interfaces.IDataService
    public void addDroneWarningListen() {
        AutelKey autelKeyCreateKey = KeyTools.createKey(CommonKey.INSTANCE.getKeyDroneWarningMFNtfy());
        Intrinsics.checkNotNullExpressionValue(autelKeyCreateKey, "createKey(CommonKey.KeyDroneWarningMFNtfy)");
        getDevice().getKeyManager().listen(autelKeyCreateKey, this.droneWarningStateCallBack);
    }

    @Override // com.autel.drone.sdk.vmodelx.interfaces.IDataService
    public void removeDroneWarningListen() {
        AutelKey autelKeyCreateKey = KeyTools.createKey(CommonKey.INSTANCE.getKeyDroneWarningMFNtfy());
        Intrinsics.checkNotNullExpressionValue(autelKeyCreateKey, "createKey(CommonKey.KeyDroneWarningMFNtfy)");
        getDevice().getKeyManager().cancelListen(autelKeyCreateKey, this.droneWarningStateCallBack);
    }

    @Override // com.autel.drone.sdk.vmodelx.interfaces.IDataService
    public void addGimbalStateListen() {
        AutelKey autelKeyCreateKey = KeyTools.createKey(GimbalKey.INSTANCE.getKeyHeatBeat());
        Intrinsics.checkNotNullExpressionValue(autelKeyCreateKey, "createKey(GimbalKey.KeyHeatBeat)");
        getDevice().getKeyManager().listen(autelKeyCreateKey, this.gimbalStateCallBack);
    }

    @Override // com.autel.drone.sdk.vmodelx.interfaces.IDataService
    public void removeGimbalStateListen() {
        AutelKey autelKeyCreateKey = KeyTools.createKey(GimbalKey.INSTANCE.getKeyHeatBeat());
        Intrinsics.checkNotNullExpressionValue(autelKeyCreateKey, "createKey(GimbalKey.KeyHeatBeat)");
        getDevice().getKeyManager().cancelListen(autelKeyCreateKey, this.gimbalStateCallBack);
    }
}
