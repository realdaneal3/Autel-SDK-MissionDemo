package com.autel.drone.sdk.vmodelx.manager;

import android.content.Context;
import android.text.TextUtils;
import com.autel.base.proguard.h1;
import com.autel.base.proguard.i0;
import com.autel.base.proguard.i1;
import com.autel.base.proguard.j0;
import com.autel.base.proguard.o0;
import com.autel.base.proguard.y0;
import com.autel.drone.sdk.libbase.error.AutelStatusCode;
import com.autel.drone.sdk.libbase.error.IAutelCode;
import com.autel.drone.sdk.log.SDKLog;
import com.autel.drone.sdk.pbprotocol.ProtoProtocol;
import com.autel.drone.sdk.pbprotocol.interaction.listener.IProtoConnectListener;
import com.autel.drone.sdk.pbprotocol.interaction.msg.BaseProtoMsg;
import com.autel.drone.sdk.store.IStorage;
import com.autel.drone.sdk.store.SDKStorage;
import com.autel.drone.sdk.vmodelx.SDKManager;
import com.autel.drone.sdk.vmodelx.constants.MmkvConstants;
import com.autel.drone.sdk.vmodelx.device.DroneUpgradeDevice;
import com.autel.drone.sdk.vmodelx.device.IAutelCameraListener;
import com.autel.drone.sdk.vmodelx.device.IAutelDroneListener;
import com.autel.drone.sdk.vmodelx.device.ModelXDevice;
import com.autel.drone.sdk.vmodelx.device.RemoteDevice;
import com.autel.drone.sdk.vmodelx.device.RemoteUpgradeDevice;
import com.autel.drone.sdk.vmodelx.device.SwitchModeDevice;
import com.autel.drone.sdk.vmodelx.dronestate.CameraStateMachineBean;
import com.autel.drone.sdk.vmodelx.dronestate.GimbalStateMachineBean;
import com.autel.drone.sdk.vmodelx.interfaces.IAutelDroneDevice;
import com.autel.drone.sdk.vmodelx.interfaces.IAutelNestDevice;
import com.autel.drone.sdk.vmodelx.interfaces.IAutelRemoteDevice;
import com.autel.drone.sdk.vmodelx.interfaces.IBaseDevice;
import com.autel.drone.sdk.vmodelx.interfaces.ICameraAbilitySetManager;
import com.autel.drone.sdk.vmodelx.interfaces.IDeviceManager;
import com.autel.drone.sdk.vmodelx.interfaces.IKeyManager;
import com.autel.drone.sdk.vmodelx.manager.OTAUpgradeManger;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.callback.CommonCallbacks;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.key.AirLinkKey;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.key.CameraKey;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.key.CommonKey;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.key.FlightPropertyKey;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.key.RemoteControllerKey;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.key.base.AutelActionKeyInfo;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.key.base.AutelKey;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.key.base.KeyTools;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.alink.bean.AirlinkMatchCostTimeBean;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.camera.bean.CameraStatusBean;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.camera.bean.DeviceInfoBean;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.common.bean.DroneVersionItemBean;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.common.bean.SystemTimeInfoBean;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.common.enums.DroneComponentIdEnum;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.flight.bean.SystemInfoData;
import com.autel.drone.sdk.vmodelx.module.camera.CameraJsonFileUtils;
import com.autel.drone.sdk.vmodelx.module.camera.ICameraSupport;
import com.autel.drone.sdk.vmodelx.module.fileservice.FileConstants;
import com.autel.drone.sdk.vmodelx.module.fileservice.FileTransmissionListener;
import com.autel.drone.sdk.vmodelx.utils.CalendarUtil;
import com.autel.drone.sdk.vmodelx.utils.MicroFtpUtil;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.TimeZone;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.DelayKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.MainCoroutineDispatcher;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv = {1, 5, 1}, bv = {}, k = 1, d1 = {"��\u009a\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n��\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010!\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n��\n\u0002\u0018\u0002\n��\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010\t\n\u0002\b\u000e\u0018�� v2\u00020\u00012\u00020\u00022\u00020\u0003:\u0001vB\t\b\u0002¢\u0006\u0004\bt\u0010uJ\b\u0010\u0005\u001a\u00020\u0004H\u0002J\b\u0010\u0006\u001a\u00020\u0004H\u0002J\b\u0010\u0007\u001a\u00020\u0004H\u0002J\b\u0010\b\u001a\u00020\u0004H\u0002J\b\u0010\n\u001a\u00020\tH\u0002J\b\u0010\u000b\u001a\u00020\u0004H\u0002J\u0010\u0010\u000e\u001a\u00020\u00042\u0006\u0010\r\u001a\u00020\fH\u0002J\u0010\u0010\u000f\u001a\u00020\u00042\u0006\u0010\r\u001a\u00020\fH\u0002J\u0010\u0010\u0011\u001a\u00020\u00042\u0006\u0010\u0010\u001a\u00020\fH\u0002J\u0010\u0010\u0014\u001a\u00020\u00042\u0006\u0010\u0013\u001a\u00020\u0012H\u0002J\u001a\u0010\u0016\u001a\u00020\u00042\u0006\u0010\u0013\u001a\u00020\u00122\b\b\u0002\u0010\u0015\u001a\u00020\tH\u0002J\u001a\u0010\u0017\u001a\u00020\u00042\u0006\u0010\u0013\u001a\u00020\u00122\b\b\u0002\u0010\u0015\u001a\u00020\tH\u0002J\u001a\u0010\u0018\u001a\u00020\u00042\u0006\u0010\u0013\u001a\u00020\u00122\b\b\u0002\u0010\u0015\u001a\u00020\tH\u0002J\u001a\u0010\u001b\u001a\u00020\u00042\u0006\u0010\u001a\u001a\u00020\u00192\b\b\u0002\u0010\u0015\u001a\u00020\tH\u0002J\b\u0010\u001c\u001a\u00020\u0004H\u0002J4\u0010 \u001a\u00020\u00042\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u001d\u001a\u00020\u00192\b\u0010\u001e\u001a\u0004\u0018\u00010\u00192\u0006\u0010\u001f\u001a\u00020\u00192\b\b\u0002\u0010\u0015\u001a\u00020\tH\u0002J \u0010#\u001a\u00020\u00042\u0006\u0010\"\u001a\u00020!2\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u001d\u001a\u00020\u0019H\u0002J\u001a\u0010$\u001a\u00020\u00042\u0006\u0010\u0013\u001a\u00020\u00122\b\b\u0002\u0010\u0015\u001a\u00020\tH\u0002J\u0010\u0010&\u001a\u00020\u00042\u0006\u0010%\u001a\u00020\fH\u0002J\u0010\u0010(\u001a\u00020\u00042\u0006\u0010'\u001a\u00020\u0012H\u0002J\u0018\u0010-\u001a\u00020\u00042\u0006\u0010*\u001a\u00020)2\u0006\u0010,\u001a\u00020+H\u0016J\b\u0010.\u001a\u00020\u0004H\u0016J\b\u0010/\u001a\u00020\u0004H\u0016J\u000e\u00101\u001a\b\u0012\u0004\u0012\u00020\f00H\u0016J\u000e\u00102\u001a\b\u0012\u0004\u0012\u00020\f00H\u0016J\u0010\u00105\u001a\u00020\u00042\u0006\u00104\u001a\u000203H\u0016J\u0010\u00106\u001a\u00020\u00042\u0006\u00104\u001a\u000203H\u0016J\b\u00107\u001a\u00020\u0004H\u0016J\u0010\u00109\u001a\u00020\u00042\u0006\u00104\u001a\u000208H\u0016J\u0010\u0010:\u001a\u00020\u00042\u0006\u00104\u001a\u000208H\u0016J\u000e\u0010<\u001a\b\u0012\u0004\u0012\u00020\u00120;H\u0016J\u000e\u0010>\u001a\b\u0012\u0004\u0012\u00020=0;H\u0016J\u000e\u0010@\u001a\b\u0012\u0004\u0012\u00020?0;H\u0016J\u0010\u0010A\u001a\u00020\u00042\u0006\u0010\u0013\u001a\u00020\u0012H\u0016J\u0010\u0010B\u001a\u00020\u00042\u0006\u0010\r\u001a\u00020=H\u0016J\u0010\u0010D\u001a\u00020\u00042\u0006\u0010C\u001a\u00020?H\u0016J\u0012\u0010F\u001a\u0004\u0018\u00010\u00122\u0006\u0010E\u001a\u00020\tH\u0016J\u0012\u0010G\u001a\u0004\u0018\u00010=2\u0006\u0010E\u001a\u00020\tH\u0016J\u0012\u0010H\u001a\u0004\u0018\u00010?2\u0006\u0010E\u001a\u00020\tH\u0016J\n\u0010I\u001a\u0004\u0018\u00010\u0012H\u0016J\n\u0010J\u001a\u0004\u0018\u00010=H\u0016J\n\u0010K\u001a\u0004\u0018\u00010\fH\u0016J\n\u0010L\u001a\u0004\u0018\u00010\fH\u0016J\n\u0010M\u001a\u0004\u0018\u00010\fH\u0016J\n\u0010N\u001a\u0004\u0018\u00010?H\u0016J\b\u0010O\u001a\u00020\u0004H\u0016J\b\u0010P\u001a\u00020\u0004H\u0016J\u000e\u0010Q\u001a\b\u0012\u0004\u0012\u00020\t0;H\u0016J\b\u0010R\u001a\u00020+H\u0016J\u0010\u0010T\u001a\u00020\u00042\u0006\u0010\u0013\u001a\u00020SH\u0016J\u0006\u0010U\u001a\u00020\u0004J\"\u0010Y\u001a\u00020\u00042\u0006\u0010V\u001a\u00020\t2\u0006\u0010E\u001a\u00020\t2\b\u0010X\u001a\u0004\u0018\u00010WH\u0016R\u0014\u0010[\u001a\u00020Z8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b[\u0010\\R\u001c\u0010]\u001a\b\u0012\u0004\u0012\u000208008\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b]\u0010^R\u001c\u0010_\u001a\b\u0012\u0004\u0012\u00020\u0012008\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b_\u0010^R\u001c\u0010`\u001a\b\u0012\u0004\u0012\u00020=008\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b`\u0010^R\u001c\u0010a\u001a\b\u0012\u0004\u0012\u00020\f008\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\ba\u0010^R\u001c\u0010b\u001a\b\u0012\u0004\u0012\u00020\f008\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bb\u0010^R\u001c\u0010c\u001a\b\u0012\u0004\u0012\u00020?008\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bc\u0010^R\u001c\u0010d\u001a\b\u0012\u0004\u0012\u00020\f008\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bd\u0010^R\u0016\u0010e\u001a\u00020+8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\be\u0010fR\u0014\u0010g\u001a\u00020\t8\u0002X\u0082D¢\u0006\u0006\n\u0004\bg\u0010hR\u0016\u0010j\u001a\u00020i8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bj\u0010kR\u0016\u0010\u0015\u001a\u00020\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0015\u0010hR\u0018\u0010l\u001a\u0004\u0018\u00010)8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bl\u0010mR\"\u0010n\u001a\u00020+8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bn\u0010f\u001a\u0004\bn\u0010o\"\u0004\bp\u0010qR\"\u0010r\u001a\u00020+8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\br\u0010f\u001a\u0004\br\u0010o\"\u0004\bs\u0010q¨\u0006w"}, d2 = {"Lcom/autel/drone/sdk/vmodelx/manager/DeviceManager;", "Lcom/autel/drone/sdk/vmodelx/interfaces/IDeviceManager;", "Lcom/autel/base/proguard/y0;", "Lcom/autel/drone/sdk/pbprotocol/interaction/listener/IProtoConnectListener;", "", "createRemoterDevice", "listenMatchCostTime", "startRemoteUploadAndTimeSync", "rcTimeSync", "", "getTimeZoneOffset", "createDroneDevice", "Lcom/autel/drone/sdk/vmodelx/interfaces/IBaseDevice;", "remote", "addRemoteUpgradeDevice", "addDroneUpgradeDevice", "switchMode", "addSwitchModeDevice", "Lcom/autel/drone/sdk/vmodelx/interfaces/IAutelDroneDevice;", "device", "removeDroneDevice", "retryCount", "getInitData", "iniCameraInfo", "getDroneDeviceInfo", "", "model", "getCameraAbilityVersion", "initLocalAssetGson", "version", "oldVersion", "sourcePath", "downloadCameraAbilityFile", "Ljava/io/File;", "file", "parseAndInformApp", "setTimeZone", "aircraftDevice", "listenCameraStatusMsg", "drone", "iniRTKInfo", "Landroid/content/Context;", "ctx", "", "isPad", "init", "createRemoterUpgradeDevice", "createSwitchModeDevice", "", "getRemoteUpgradeDevices", "getDroneUpgradeDevices", "Lcom/autel/drone/sdk/vmodelx/device/IAutelCameraListener;", "listener", "addCameraListener", "removeCameraListener", "createDroneUpgradeDevice", "Lcom/autel/drone/sdk/vmodelx/device/IAutelDroneListener;", "addDroneListener", "removeDroneListener", "", "getDroneDevices", "Lcom/autel/drone/sdk/vmodelx/interfaces/IAutelRemoteDevice;", "getRemoteDevices", "Lcom/autel/drone/sdk/vmodelx/interfaces/IAutelNestDevice;", "getNestDevices", "addDroneDevice", "addRemoteDevice", "nest", "addNestDevice", "deviceId", "getDroneDeviceById", "getRemoteDeviceById", "getNestDeviceById", "getFirstDroneDevice", "getFirstRemoteDevice", "getFirstRemoteUpgradeDevice", "getFirstDroneUpgradeDevice", "getSwitchModeDevice", "getFirstNestDevice", "mockOneTestDevice", "removeMockOneTestDevice", "getConnectedDeviceIds", "isConnected", "Lcom/autel/base/proguard/i0;", "onChanged", "test", "status", "Lcom/autel/drone/sdk/pbprotocol/interaction/msg/BaseProtoMsg;", "msg", "onConnectChanged", "Lkotlinx/coroutines/CoroutineScope;", "coroutineScope", "Lkotlinx/coroutines/CoroutineScope;", "droneListenerList", "Ljava/util/List;", "droneDeviceList", "remoteDeviceList", "remoteUpgradeDeviceList", "droneUpgradeDeviceList", "nestDeviceList", "switchModeDeviceList", "isInit", "Z", "RETRY_MAX_COUNTS", "I", "", "mDisconnectTime", "J", "mContext", "Landroid/content/Context;", "isCameraDeviceTypeGet", "()Z", "setCameraDeviceTypeGet", "(Z)V", "isRtkTypeGet", "setRtkTypeGet", "<init>", "()V", "Companion", "expose_release"})
/* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/vmodelx/manager/DeviceManager.class */
public final class DeviceManager implements IDeviceManager, y0, IProtoConnectListener {

    @NotNull
    private static final String CLASS_NAME = "[DeviceManager]";

    @NotNull
    private static final String TAG = "MSDK_PROTO";
    private static final int MAX_RETRY_COUNT = 3;
    private static long mDisconnectTimeInterval;
    private static int costTime;
    private boolean isInit;
    private long mDisconnectTime;

    @Nullable
    private Context mContext;
    private boolean isCameraDeviceTypeGet;
    private boolean isRtkTypeGet;

    @NotNull
    public static final Companion Companion = new Companion(null);

    @NotNull
    private static IDeviceManager deviceManager = new DeviceManager();

    @NotNull
    private final CoroutineScope coroutineScope = CoroutineScopeKt.CoroutineScope(Dispatchers.getMain());

    @NotNull
    private List<IAutelDroneListener> droneListenerList = new ArrayList();

    @NotNull
    private List<IAutelDroneDevice> droneDeviceList = new ArrayList();

    @NotNull
    private List<IAutelRemoteDevice> remoteDeviceList = new ArrayList();

    @NotNull
    private List<IBaseDevice> remoteUpgradeDeviceList = new ArrayList();

    @NotNull
    private List<IBaseDevice> droneUpgradeDeviceList = new ArrayList();

    @NotNull
    private List<IAutelNestDevice> nestDeviceList = new ArrayList();

    @NotNull
    private List<IBaseDevice> switchModeDeviceList = new ArrayList();
    private final int RETRY_MAX_COUNTS = 10;
    private int retryCount = 3;

    @Metadata(mv = {1, 5, 1}, k = 1, xi = 48, d1 = {"��:\n\u0002\u0018\u0002\n\u0002\u0010��\n\u0002\b\u0002\n\u0002\u0010\u000e\n��\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0018\u0002\n��\n\u0002\u0010\t\n\u0002\b\u0006\n\u0002\u0018\u0002\n��\n\u0002\u0010\u0002\n��\n\u0002\u0018\u0002\n��\b\u0086\u0003\u0018��2\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0006\u0010\u0015\u001a\u00020\u000eJ\b\u0010\u0016\u001a\u0004\u0018\u00010\u0017J\u000e\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u001bR\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n��R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082T¢\u0006\u0002\n��R\u000e\u0010\u0007\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n��R\u001a\u0010\b\u001a\u00020\u0006X\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\fR\u000e\u0010\r\u001a\u00020\u000eX\u0082\u000e¢\u0006\u0002\n��R\u001a\u0010\u000f\u001a\u00020\u0010X\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014¨\u0006\u001c"}, d2 = {"Lcom/autel/drone/sdk/vmodelx/manager/DeviceManager$Companion;", "", "()V", "CLASS_NAME", "", "MAX_RETRY_COUNT", "", "TAG", "costTime", "getCostTime", "()I", "setCostTime", "(I)V", "deviceManager", "Lcom/autel/drone/sdk/vmodelx/interfaces/IDeviceManager;", "mDisconnectTimeInterval", "", "getMDisconnectTimeInterval", "()J", "setMDisconnectTimeInterval", "(J)V", "getDeviceManager", "getFirstDroneDevice", "Lcom/autel/drone/sdk/vmodelx/interfaces/IAutelDroneDevice;", "init", "", "context", "Landroid/content/Context;", "expose_release"})
    /* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/vmodelx/manager/DeviceManager$Companion.class */
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final long getMDisconnectTimeInterval() {
            return DeviceManager.mDisconnectTimeInterval;
        }

        public final void setMDisconnectTimeInterval(long j) {
            DeviceManager.mDisconnectTimeInterval = j;
        }

        public final int getCostTime() {
            return DeviceManager.costTime;
        }

        public final void setCostTime(int i) {
            DeviceManager.costTime = i;
        }

        public final void init(@NotNull Context context) {
            Intrinsics.checkNotNullParameter(context, "context");
            IDeviceManager.DefaultImpls.init$default(DeviceManager.deviceManager, context, false, 2, null);
        }

        @NotNull
        public final IDeviceManager getDeviceManager() {
            return DeviceManager.deviceManager;
        }

        @Nullable
        public final IAutelDroneDevice getFirstDroneDevice() {
            return DeviceManager.deviceManager.getFirstDroneDevice();
        }
    }

    @Metadata(mv = {1, 5, 1}, bv = {}, k = 3, d1 = {"��\n\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n��\u0010\u0002\u001a\u00020\u0001*\u00020��H\u008a@"}, d2 = {"Lkotlinx/coroutines/CoroutineScope;", "", "<anonymous>"})
    @DebugMetadata(f = "DeviceManager.kt", l = {}, i = {}, s = {}, n = {}, m = "invokeSuspend", c = "com.autel.drone.sdk.vmodelx.manager.DeviceManager$iniCameraInfo$2")
    /* renamed from: com.autel.drone.sdk.vmodelx.manager.DeviceManager$iniCameraInfo$2, reason: invalid class name */
    /* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/vmodelx/manager/DeviceManager$iniCameraInfo$2.class */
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
            Iterator it = DeviceManager.this.droneListenerList.iterator();
            while (it.hasNext()) {
                ((IAutelDroneListener) it.next()).onCameraAbilityFetchListener(true);
            }
            return Unit.INSTANCE;
        }

        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return DeviceManager.this.new AnonymousClass2(continuation);
        }

        @Nullable
        public final Object invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
            return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Metadata(mv = {1, 5, 1}, bv = {}, k = 3, d1 = {"��\n\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n��\u0010\u0002\u001a\u00020\u0001*\u00020��H\u008a@"}, d2 = {"Lkotlinx/coroutines/CoroutineScope;", "", "<anonymous>"})
    @DebugMetadata(f = "DeviceManager.kt", l = {}, i = {}, s = {}, n = {}, m = "invokeSuspend", c = "com.autel.drone.sdk.vmodelx.manager.DeviceManager$initLocalAssetGson$1")
    /* renamed from: com.autel.drone.sdk.vmodelx.manager.DeviceManager$initLocalAssetGson$1, reason: invalid class name and case insensitive filesystem */
    /* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/vmodelx/manager/DeviceManager$initLocalAssetGson$1.class */
    public static final class C00151 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public int label;

        public C00151(Continuation<? super C00151> continuation) {
            super(2, continuation);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            new CameraJsonFileUtils().parseCameraJsonFile(SDKManager.Companion.get().getGimbalDeviceType());
            return Unit.INSTANCE;
        }

        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return new C00151(continuation);
        }

        @Nullable
        public final Object invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
            return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Metadata(mv = {1, 5, 1}, bv = {}, k = 3, d1 = {"��\n\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n��\u0010\u0002\u001a\u00020\u0001*\u00020��H\u008a@"}, d2 = {"Lkotlinx/coroutines/CoroutineScope;", "", "<anonymous>"})
    @DebugMetadata(f = "DeviceManager.kt", l = {}, i = {}, s = {}, n = {}, m = "invokeSuspend", c = "com.autel.drone.sdk.vmodelx.manager.DeviceManager$initLocalAssetGson$2")
    /* renamed from: com.autel.drone.sdk.vmodelx.manager.DeviceManager$initLocalAssetGson$2, reason: invalid class name and case insensitive filesystem */
    /* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/vmodelx/manager/DeviceManager$initLocalAssetGson$2.class */
    public static final class C00162 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public int label;

        public C00162(Continuation<? super C00162> continuation) {
            super(2, continuation);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            Iterator it = DeviceManager.this.droneListenerList.iterator();
            while (it.hasNext()) {
                ((IAutelDroneListener) it.next()).onCameraAbilityFetchListener(true);
            }
            return Unit.INSTANCE;
        }

        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return DeviceManager.this.new C00162(continuation);
        }

        @Nullable
        public final Object invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
            return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Metadata(mv = {1, 5, 1}, bv = {}, k = 3, d1 = {"��\n\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n��\u0010\u0002\u001a\u00020\u0001*\u00020��H\u008a@"}, d2 = {"Lkotlinx/coroutines/CoroutineScope;", "", "<anonymous>"})
    @DebugMetadata(f = "DeviceManager.kt", l = {939}, i = {}, s = {}, n = {}, m = "invokeSuspend", c = "com.autel.drone.sdk.vmodelx.manager.DeviceManager$parseAndInformApp$1")
    /* renamed from: com.autel.drone.sdk.vmodelx.manager.DeviceManager$parseAndInformApp$1, reason: invalid class name and case insensitive filesystem */
    /* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/vmodelx/manager/DeviceManager$parseAndInformApp$1.class */
    public static final class C00191 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public int label;
        public final /* synthetic */ File $file;
        public final /* synthetic */ String $model;
        public final /* synthetic */ String $version;
        public final /* synthetic */ DeviceManager this$0;

        @Metadata(mv = {1, 5, 1}, bv = {}, k = 3, d1 = {"��\n\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n��\u0010\u0002\u001a\u00020\u0001*\u00020��H\u008a@"}, d2 = {"Lkotlinx/coroutines/CoroutineScope;", "", "<anonymous>"})
        @DebugMetadata(f = "DeviceManager.kt", l = {}, i = {}, s = {}, n = {}, m = "invokeSuspend", c = "com.autel.drone.sdk.vmodelx.manager.DeviceManager$parseAndInformApp$1$1")
        /* renamed from: com.autel.drone.sdk.vmodelx.manager.DeviceManager$parseAndInformApp$1$1, reason: invalid class name and collision with other inner class name */
        /* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/vmodelx/manager/DeviceManager$parseAndInformApp$1$1.class */
        public static final class C00011 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
            public int label;
            public final /* synthetic */ DeviceManager this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C00011(DeviceManager deviceManager, Continuation<? super C00011> continuation) {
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
                Iterator it = this.this$0.droneListenerList.iterator();
                while (it.hasNext()) {
                    ((IAutelDroneListener) it.next()).onCameraAbilityFetchListener(true);
                }
                this.this$0.setCameraDeviceTypeGet(true);
                return Unit.INSTANCE;
            }

            @NotNull
            public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
                return new C00011(this.this$0, continuation);
            }

            @Nullable
            public final Object invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
                return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C00191(File file, String str, String str2, DeviceManager deviceManager, Continuation<? super C00191> continuation) {
            super(2, continuation);
            this.$file = file;
            this.$model = str;
            this.$version = str2;
            this.this$0 = deviceManager;
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                new CameraJsonFileUtils().parseCameraJsonFile(this.$file);
                SDKStorage.INSTANCE.setStringValue(this.$model, this.$version);
                MainCoroutineDispatcher main = Dispatchers.getMain();
                C00011 c00011 = new C00011(this.this$0, null);
                this.label = 1;
                if (BuildersKt.withContext(main, c00011, this) == coroutine_suspended) {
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
            return new C00191(this.$file, this.$model, this.$version, this.this$0, continuation);
        }

        @Nullable
        public final Object invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
            return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Metadata(mv = {1, 5, 1}, bv = {}, k = 3, d1 = {"��\n\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n��\u0010\u0002\u001a\u00020\u0001*\u00020��H\u008a@"}, d2 = {"Lkotlinx/coroutines/CoroutineScope;", "", "<anonymous>"})
    @DebugMetadata(f = "DeviceManager.kt", l = {}, i = {}, s = {}, n = {}, m = "invokeSuspend", c = "com.autel.drone.sdk.vmodelx.manager.DeviceManager$removeDroneDevice$1")
    /* renamed from: com.autel.drone.sdk.vmodelx.manager.DeviceManager$removeDroneDevice$1, reason: invalid class name and case insensitive filesystem */
    /* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/vmodelx/manager/DeviceManager$removeDroneDevice$1.class */
    public static final class C00211 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public int label;
        public final /* synthetic */ IAutelDroneDevice $device;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C00211(IAutelDroneDevice iAutelDroneDevice, Continuation<? super C00211> continuation) {
            super(2, continuation);
            this.$device = iAutelDroneDevice;
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            List<IAutelDroneListener> list = DeviceManager.this.droneListenerList;
            IAutelDroneDevice iAutelDroneDevice = this.$device;
            for (IAutelDroneListener iAutelDroneListener : list) {
                iAutelDroneListener.onDroneChangedListener(false, iAutelDroneDevice);
                iAutelDroneListener.onCameraAbilityFetchListener(false);
            }
            return Unit.INSTANCE;
        }

        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return DeviceManager.this.new C00211(this.$device, continuation);
        }

        @Nullable
        public final Object invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
            return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Metadata(mv = {1, 5, 1}, bv = {}, k = 3, d1 = {"��\n\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n��\u0010\u0002\u001a\u00020\u0001*\u00020��H\u008a@"}, d2 = {"Lkotlinx/coroutines/CoroutineScope;", "", "<anonymous>"})
    @DebugMetadata(f = "DeviceManager.kt", l = {270}, i = {}, s = {}, n = {}, m = "invokeSuspend", c = "com.autel.drone.sdk.vmodelx.manager.DeviceManager$startRemoteUploadAndTimeSync$1")
    /* renamed from: com.autel.drone.sdk.vmodelx.manager.DeviceManager$startRemoteUploadAndTimeSync$1, reason: invalid class name and case insensitive filesystem */
    /* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/vmodelx/manager/DeviceManager$startRemoteUploadAndTimeSync$1.class */
    public static final class C00231 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public int label;

        public C00231(Continuation<? super C00231> continuation) {
            super(2, continuation);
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
            AutelKey.ActionKey actionKeyCreateKey = KeyTools.createKey((AutelActionKeyInfo) RemoteControllerKey.INSTANCE.getKeyEnableRemoteUpload());
            Intrinsics.checkNotNullExpressionValue(actionKeyCreateKey, "createKey(RemoteControll…ey.KeyEnableRemoteUpload)");
            ((IAutelRemoteDevice) DeviceManager.this.remoteDeviceList.get(0)).getKeyManager().performAction(actionKeyCreateKey, Boxing.boxBoolean(true), new CommonCallbacks.CompletionCallbackWithParam<Void>() { // from class: com.autel.drone.sdk.vmodelx.manager.DeviceManager.startRemoteUploadAndTimeSync.1.1
                @Override // com.autel.drone.sdk.vmodelx.manager.keyvalue.callback.CommonCallbacks.CompletionCallbackWithParam
                public void onSuccess(@Nullable Void r4) {
                    SDKLog.i("MSDK_PROTO", "[DeviceManager][openRemoteUpload] success");
                }

                @Override // com.autel.drone.sdk.vmodelx.manager.keyvalue.callback.CommonCallbacks.CompletionCallbackWithParam
                public void onFailure(@NotNull IAutelCode iAutelCode, @Nullable String str) {
                    Intrinsics.checkNotNullParameter(iAutelCode, "error");
                    SDKLog.e("MSDK_PROTO", "[DeviceManager][openRemoteUpload] fail ,error:" + iAutelCode + " errorMsg:" + str);
                }
            });
            DeviceManager.this.rcTimeSync();
            return Unit.INSTANCE;
        }

        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return DeviceManager.this.new C00231(continuation);
        }

        @Nullable
        public final Object invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
            return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Metadata(mv = {1, 5, 1}, bv = {}, k = 3, d1 = {"��\n\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n��\u0010\u0002\u001a\u00020\u0001*\u00020��H\u008a@"}, d2 = {"Lkotlinx/coroutines/CoroutineScope;", "", "<anonymous>"})
    @DebugMetadata(f = "DeviceManager.kt", l = {631, 633}, i = {}, s = {}, n = {}, m = "invokeSuspend", c = "com.autel.drone.sdk.vmodelx.manager.DeviceManager$test$1")
    /* renamed from: com.autel.drone.sdk.vmodelx.manager.DeviceManager$test$1, reason: invalid class name and case insensitive filesystem */
    /* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/vmodelx/manager/DeviceManager$test$1.class */
    public static final class C00241 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public int I$0;
        public int I$1;
        public Object L$0;
        public Object L$1;
        public int label;
        public final /* synthetic */ AutelKey<Float> $key;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C00241(AutelKey<Float> autelKey, Continuation<? super C00241> continuation) {
            super(2, continuation);
            this.$key = autelKey;
        }

        /* JADX WARN: Removed duplicated region for block: B:19:0x007f  */
        /* JADX WARN: Removed duplicated region for block: B:31:0x00df  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:20:0x00a2 -> B:23:0x00a7). Please report as a decompilation issue!!! */
        @org.jetbrains.annotations.Nullable
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final java.lang.Object invokeSuspend(@org.jetbrains.annotations.NotNull java.lang.Object r11) {
            /*
                Method dump skipped, instructions count: 227
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: com.autel.drone.sdk.vmodelx.manager.DeviceManager.C00241.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return DeviceManager.this.new C00241(this.$key, continuation);
        }

        @Nullable
        public final Object invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
            return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    private DeviceManager() {
    }

    private final void createRemoterDevice() {
        RemoteDevice remoteDevice = new RemoteDevice(2);
        remoteDevice.getProtoProtocol().open();
        addRemoteDevice(remoteDevice);
        startRemoteUploadAndTimeSync();
    }

    private final void listenMatchCostTime() {
        IKeyManager keyManager;
        AutelKey autelKeyCreateKey = KeyTools.createKey(AirLinkKey.INSTANCE.getKeyALinkMatchCostTime());
        Intrinsics.checkNotNullExpressionValue(autelKeyCreateKey, "createKey(AirLinkKey.KeyALinkMatchCostTime)");
        IAutelDroneDevice firstDroneDevice = getFirstDroneDevice();
        if (firstDroneDevice == null || (keyManager = firstDroneDevice.getKeyManager()) == null) {
            return;
        }
        keyManager.listen(autelKeyCreateKey, new CommonCallbacks.KeyListener<AirlinkMatchCostTimeBean>() { // from class: com.autel.drone.sdk.vmodelx.manager.DeviceManager.listenMatchCostTime.1
            @Override // com.autel.drone.sdk.vmodelx.manager.keyvalue.callback.CommonCallbacks.KeyListener
            public void onValueChange(@Nullable AirlinkMatchCostTimeBean airlinkMatchCostTimeBean, @NotNull AirlinkMatchCostTimeBean airlinkMatchCostTimeBean2) {
                Intrinsics.checkNotNullParameter(airlinkMatchCostTimeBean2, "newValue");
                Companion companion = DeviceManager.Companion;
                if (companion.getCostTime() == 0 || companion.getCostTime() > airlinkMatchCostTimeBean2.getCostTime()) {
                    companion.setCostTime(airlinkMatchCostTimeBean2.getCostTime());
                }
                SDKLog.i("MSDK_PROTO", "[DeviceManager][listenMatchCostTime] " + airlinkMatchCostTimeBean2.getCostTime());
            }
        });
    }

    private final void startRemoteUploadAndTimeSync() {
        BuildersKt.launch$default(CoroutineScopeKt.CoroutineScope(Dispatchers.getDefault()), (CoroutineContext) null, (CoroutineStart) null, new C00231(null), 3, (Object) null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void rcTimeSync() {
        AutelKey.ActionKey actionKeyCreateKey = KeyTools.createKey((AutelActionKeyInfo) RemoteControllerKey.INSTANCE.getKeyRcSystemTime());
        Intrinsics.checkNotNullExpressionValue(actionKeyCreateKey, "createKey(RemoteControllerKey.KeyRcSystemTime)");
        this.remoteDeviceList.get(0).getKeyManager().performAction(actionKeyCreateKey, new SystemTimeInfoBean(System.currentTimeMillis(), getTimeZoneOffset()), new CommonCallbacks.CompletionCallbackWithParam<Void>() { // from class: com.autel.drone.sdk.vmodelx.manager.DeviceManager.rcTimeSync.1
            @Override // com.autel.drone.sdk.vmodelx.manager.keyvalue.callback.CommonCallbacks.CompletionCallbackWithParam
            public void onSuccess(@Nullable Void r4) {
                SDKLog.i("MSDK_PROTO", "[DeviceManager][KeyRcSystemTime] success");
            }

            @Override // com.autel.drone.sdk.vmodelx.manager.keyvalue.callback.CommonCallbacks.CompletionCallbackWithParam
            public void onFailure(@NotNull IAutelCode iAutelCode, @Nullable String str) {
                Intrinsics.checkNotNullParameter(iAutelCode, "error");
                SDKLog.e("MSDK_PROTO", "[DeviceManager][KeyRcSystemTime] fail ,error:" + iAutelCode + " errorMsg:" + str);
            }
        });
    }

    private final int getTimeZoneOffset() {
        return TimeZone.getDefault().getRawOffset() / 3600000;
    }

    private final void createDroneDevice() {
        ModelXDevice modelXDevice = new ModelXDevice(7);
        ProtoProtocol protoProtocol = modelXDevice.getProtoProtocol();
        protoProtocol.setConnectListener(this);
        protoProtocol.open();
        addDroneDevice(modelXDevice);
    }

    private final void addRemoteUpgradeDevice(IBaseDevice iBaseDevice) {
        this.remoteUpgradeDeviceList.add(iBaseDevice);
    }

    private final void addDroneUpgradeDevice(IBaseDevice iBaseDevice) {
        this.droneUpgradeDeviceList.add(iBaseDevice);
    }

    private final void addSwitchModeDevice(IBaseDevice iBaseDevice) {
        this.switchModeDeviceList.add(iBaseDevice);
    }

    private final void removeDroneDevice(IAutelDroneDevice iAutelDroneDevice) {
        iAutelDroneDevice.getProtoProtocol().release();
        BuildersKt.launch$default(this.coroutineScope, (CoroutineContext) null, (CoroutineStart) null, new C00211(iAutelDroneDevice, null), 3, (Object) null);
        this.droneDeviceList.remove(iAutelDroneDevice);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void getInitData(final IAutelDroneDevice iAutelDroneDevice, final int i) {
        AutelKey.ActionKey actionKeyCreateKey = KeyTools.createKey((AutelActionKeyInfo) CommonKey.INSTANCE.getKeyGetSystemInitData());
        Intrinsics.checkNotNullExpressionValue(actionKeyCreateKey, "createKey(CommonKey.keyGetSystemInitData)");
        iAutelDroneDevice.getKeyManager().performAction(actionKeyCreateKey, null, new CommonCallbacks.CompletionCallbackWithParam<SystemInfoData>() { // from class: com.autel.drone.sdk.vmodelx.manager.DeviceManager.getInitData.1
            @Override // com.autel.drone.sdk.vmodelx.manager.keyvalue.callback.CommonCallbacks.CompletionCallbackWithParam
            public void onSuccess(@Nullable SystemInfoData systemInfoData) {
                SDKLog.d("MSDK_PROTO", "[DeviceManager][getInitData][success] device[" + iAutelDroneDevice + "]  SystemInfoData " + systemInfoData + " retryCount " + i);
                iAutelDroneDevice.getStateMachine().setSystemInitData(systemInfoData);
                SDKLog.d("MSDK_PROTO", "[DeviceManager][getInitData][success] systemInitData  activeState " + (systemInfoData == null ? null : Integer.valueOf(systemInfoData.getActiveState())) + "  retryCount " + i);
                BuildersKt.launch$default(this.coroutineScope, (CoroutineContext) null, (CoroutineStart) null, new DeviceManager$getInitData$1$onSuccess$1(this, iAutelDroneDevice, null), 3, (Object) null);
            }

            @Override // com.autel.drone.sdk.vmodelx.manager.keyvalue.callback.CommonCallbacks.CompletionCallbackWithParam
            public void onFailure(@NotNull IAutelCode iAutelCode, @Nullable String str) {
                Intrinsics.checkNotNullParameter(iAutelCode, "error");
                SDKLog.d("MSDK_PROTO", "[DeviceManager][getInitData][error]" + iAutelCode + "," + str + ", device[" + iAutelDroneDevice + "] retryCount " + i);
                if (i > 0) {
                    BuildersKt.launch$default(CoroutineScopeKt.CoroutineScope(Dispatchers.getDefault()), (CoroutineContext) null, (CoroutineStart) null, new DeviceManager$getInitData$1$onFailure$1(this, iAutelDroneDevice, i, null), 3, (Object) null);
                } else {
                    BuildersKt.launch$default(this.coroutineScope, (CoroutineContext) null, (CoroutineStart) null, new DeviceManager$getInitData$1$onFailure$2(this, iAutelDroneDevice, null), 3, (Object) null);
                }
            }
        });
    }

    public static /* synthetic */ void getInitData$default(DeviceManager deviceManager2, IAutelDroneDevice iAutelDroneDevice, int i, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            i = deviceManager2.RETRY_MAX_COUNTS;
        }
        deviceManager2.getInitData(iAutelDroneDevice, i);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void iniCameraInfo(final IAutelDroneDevice iAutelDroneDevice, final int i) {
        if (this.isCameraDeviceTypeGet) {
            BuildersKt.launch$default(this.coroutineScope, (CoroutineContext) null, (CoroutineStart) null, new AnonymousClass2(null), 3, (Object) null);
            return;
        }
        AutelKey autelKeyCreateKey = KeyTools.createKey(CameraKey.INSTANCE.getKeyCameraDeviceInfo());
        Intrinsics.checkNotNullExpressionValue(autelKeyCreateKey, "createKey(CameraKey.KeyCameraDeviceInfo)");
        iAutelDroneDevice.getKeyManager().getValue(autelKeyCreateKey, new CommonCallbacks.CompletionCallbackWithParam<DeviceInfoBean>() { // from class: com.autel.drone.sdk.vmodelx.manager.DeviceManager.iniCameraInfo.1
            @Override // com.autel.drone.sdk.vmodelx.manager.keyvalue.callback.CommonCallbacks.CompletionCallbackWithParam
            public void onSuccess(@Nullable DeviceInfoBean deviceInfoBean) {
                String deviceType;
                SDKLog.d("MSDK_PROTO", "[DeviceManager] iniCameraInfo onSuccess DeviceInfoBean:" + deviceInfoBean + "  retryCount " + i);
                SDKStorage sDKStorage = SDKStorage.INSTANCE;
                sDKStorage.setStringValue(MmkvConstants.GIMBAL_DEVICE_TYPE, deviceInfoBean == null ? null : deviceInfoBean.getDeviceType());
                if (deviceInfoBean == null || (deviceType = deviceInfoBean.getDeviceType()) == null) {
                    return;
                }
                DeviceManager deviceManager2 = this;
                sDKStorage.setStringValue(MmkvConstants.GIMBAL_DEVICE_TYPE, deviceType);
                SDKManager.Companion.get().setGimbalDeviceType(deviceType);
                DeviceManager.getCameraAbilityVersion$default(deviceManager2, deviceType, 0, 2, null);
            }

            @Override // com.autel.drone.sdk.vmodelx.manager.keyvalue.callback.CommonCallbacks.CompletionCallbackWithParam
            public void onFailure(@NotNull IAutelCode iAutelCode, @Nullable String str) {
                Intrinsics.checkNotNullParameter(iAutelCode, "error");
                SDKLog.d("MSDK_PROTO", "[DeviceManager] iniCameraInfo onFailure msg:" + str + " retryCount " + i);
                if (i > 0) {
                    BuildersKt.launch$default(this.coroutineScope, Dispatchers.getMain(), (CoroutineStart) null, new DeviceManager$iniCameraInfo$1$onFailure$1(this, iAutelDroneDevice, i, null), 2, (Object) null);
                    return;
                }
                String stringValue$default = IStorage.DefaultImpls.getStringValue$default(SDKStorage.INSTANCE, MmkvConstants.GIMBAL_DEVICE_TYPE, null, 2, null);
                if (stringValue$default == null || stringValue$default.length() == 0) {
                    this.initLocalAssetGson();
                } else {
                    DeviceManager.getCameraAbilityVersion$default(this, stringValue$default, 0, 2, null);
                }
            }
        });
    }

    public static /* synthetic */ void iniCameraInfo$default(DeviceManager deviceManager2, IAutelDroneDevice iAutelDroneDevice, int i, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            i = deviceManager2.RETRY_MAX_COUNTS;
        }
        deviceManager2.iniCameraInfo(iAutelDroneDevice, i);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void getDroneDeviceInfo(final IAutelDroneDevice iAutelDroneDevice, final int i) {
        AutelKey.ActionKey actionKeyCreateKey = KeyTools.createKey((AutelActionKeyInfo) CommonKey.INSTANCE.getKeyGetDroneDevicesInfo());
        Intrinsics.checkNotNullExpressionValue(actionKeyCreateKey, "createKey(CommonKey.KeyGetDroneDevicesInfo)");
        iAutelDroneDevice.getKeyManager().performAction(actionKeyCreateKey, null, new CommonCallbacks.CompletionCallbackWithParam<List<? extends DroneVersionItemBean>>() { // from class: com.autel.drone.sdk.vmodelx.manager.DeviceManager.getDroneDeviceInfo.1

            @Metadata(mv = {1, 5, 1}, k = 3, xi = 48)
            /* renamed from: com.autel.drone.sdk.vmodelx.manager.DeviceManager$getDroneDeviceInfo$1$WhenMappings */
            /* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/vmodelx/manager/DeviceManager$getDroneDeviceInfo$1$WhenMappings.class */
            public /* synthetic */ class WhenMappings {
                public static final /* synthetic */ int[] $EnumSwitchMapping$0;

                static {
                    int[] iArr = new int[DroneComponentIdEnum.values().length];
                    iArr[DroneComponentIdEnum.CAMERA.ordinal()] = 1;
                    iArr[DroneComponentIdEnum.GIMBAL.ordinal()] = 2;
                    iArr[DroneComponentIdEnum.SYSTEM_PACK.ordinal()] = 3;
                    $EnumSwitchMapping$0 = iArr;
                }
            }

            /* renamed from: onSuccess, reason: avoid collision after fix types in other method */
            public void onSuccess2(@Nullable List<DroneVersionItemBean> list) {
                Unit unit;
                SDKLog.d("MSDK_PROTO", "[DeviceManager][getDroneDeviceInfo] device[" + iAutelDroneDevice + "]");
                if (list == null) {
                    return;
                }
                IAutelDroneDevice iAutelDroneDevice2 = iAutelDroneDevice;
                int i2 = i;
                DeviceManager deviceManager2 = this;
                iAutelDroneDevice2.getStateMachine().setComponentList(list);
                for (DroneVersionItemBean droneVersionItemBean : list) {
                    int i3 = WhenMappings.$EnumSwitchMapping$0[droneVersionItemBean.getComponentID().ordinal()];
                    if (i3 == 1) {
                        iAutelDroneDevice2.getStateMachine().getCameraStateMachineList().put(0, new CameraStateMachineBean(0, null, null, null, null, false, null, null, 254, null));
                        if (droneVersionItemBean.getStrComponentModel() == null) {
                            unit = null;
                        } else {
                            SDKLog.d("MSDK_PROTO", "[DeviceManager][getDroneDeviceInfo] device[" + iAutelDroneDevice2 + "]");
                            unit = Unit.INSTANCE;
                        }
                        if (unit == null) {
                            SDKLog.e("MSDK_PROTO", "[DeviceManager][camera model is null]");
                        }
                    } else if (i3 == 2) {
                        iAutelDroneDevice2.getStateMachine().getGimbalStateMachineList().put(0, new GimbalStateMachineBean(0, null, 2, null));
                    } else if (i3 == 3) {
                        String componentSN = droneVersionItemBean.getComponentSN();
                        String softwareVersion = droneVersionItemBean.getSoftwareVersion();
                        String strComponentModel = droneVersionItemBean.getStrComponentModel();
                        if (softwareVersion != null) {
                            OTAUpgradeManger.Companion.getInstance().updateDroneVersion(softwareVersion);
                        }
                        SDKLog.i("SystemUpgrade", "softwareVersion retryCount " + i2 + " softwareVersion " + softwareVersion);
                        if (TextUtils.isEmpty(componentSN)) {
                            SDKLog.i("SystemUpgrade", "componentSn is null  retryCount " + i2);
                            BuildersKt.launch$default(deviceManager2.coroutineScope, Dispatchers.getMain(), (CoroutineStart) null, new DeviceManager$getDroneDeviceInfo$1$onSuccess$1$1$4(i2, deviceManager2, iAutelDroneDevice2, null), 2, (Object) null);
                        } else {
                            OTAUpgradeManger.Companion companion = OTAUpgradeManger.Companion;
                            companion.getInstance().getMDroneSN().set(componentSN);
                            SDKLog.i("SystemUpgrade", "[DeviceManager][getDroneDeviceInfo SYSTEM_PACK]  componentModel " + strComponentModel);
                            if (strComponentModel != null) {
                                companion.getInstance().setMDroneType(strComponentModel);
                            }
                            SDKLog.i("SystemUpgrade", "[DeviceManager][getDroneDeviceInfo SYSTEM_PACK]  softwareVersion[" + softwareVersion + "]");
                            SDKLog.i("SystemUpgrade", "[DeviceManager][getDroneDeviceInfo SYSTEM_PACK] componentSn[" + componentSN + "]");
                            SDKLog.d("SystemUpgrade", "[DeviceManager][getDroneDeviceInfo SYSTEM_PACK] isInUpgrade [" + companion.getInstance().isInUpgrade() + "]");
                            if (!(softwareVersion == null || softwareVersion.length() == 0)) {
                                if (!(componentSN == null || componentSN.length() == 0)) {
                                    SDKStorage sDKStorage = SDKStorage.INSTANCE;
                                    String stringValue = sDKStorage.getStringValue(MmkvConstants.DRONE_SN_REGISTERED, "");
                                    if ((stringValue == null || stringValue.length() == 0) || !Intrinsics.areEqual(sDKStorage.getStringValue(MmkvConstants.DRONE_SN_REGISTERED, ""), componentSN)) {
                                        if (!companion.getInstance().isInUpgrade()) {
                                            companion.getInstance().registerProduct(softwareVersion, companion.getInstance().getMDroneType(), componentSN, false);
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }

            @Override // com.autel.drone.sdk.vmodelx.manager.keyvalue.callback.CommonCallbacks.CompletionCallbackWithParam
            public void onFailure(@NotNull IAutelCode iAutelCode, @Nullable String str) {
                Intrinsics.checkNotNullParameter(iAutelCode, "error");
                SDKLog.d("MSDK_PROTO", "[DeviceManager][getDroneDeviceInfo][error]" + iAutelCode + "," + str + ", device[" + iAutelDroneDevice + "] retryCount " + i);
                if (i > 0) {
                    BuildersKt.launch$default(this.coroutineScope, Dispatchers.getMain(), (CoroutineStart) null, new DeviceManager$getDroneDeviceInfo$1$onFailure$1(this, iAutelDroneDevice, i, null), 2, (Object) null);
                }
            }

            @Override // com.autel.drone.sdk.vmodelx.manager.keyvalue.callback.CommonCallbacks.CompletionCallbackWithParam
            public /* bridge */ /* synthetic */ void onSuccess(List<? extends DroneVersionItemBean> list) {
                onSuccess2((List<DroneVersionItemBean>) list);
            }
        });
    }

    public static /* synthetic */ void getDroneDeviceInfo$default(DeviceManager deviceManager2, IAutelDroneDevice iAutelDroneDevice, int i, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            i = deviceManager2.RETRY_MAX_COUNTS;
        }
        deviceManager2.getDroneDeviceInfo(iAutelDroneDevice, i);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void getCameraAbilityVersion(final String str, final int i) {
        IKeyManager keyManager;
        if (this.isCameraDeviceTypeGet) {
            return;
        }
        SDKManager.Companion.get().setGimbalDeviceType(str);
        AutelKey autelKeyCreateKey = KeyTools.createKey(CameraKey.INSTANCE.getKeyCameraCapabilityVersion());
        Intrinsics.checkNotNullExpressionValue(autelKeyCreateKey, "createKey(CameraKey.KeyCameraCapabilityVersion)");
        IAutelDroneDevice firstDroneDevice = getFirstDroneDevice();
        if (firstDroneDevice == null || (keyManager = firstDroneDevice.getKeyManager()) == null) {
            return;
        }
        keyManager.getValue(autelKeyCreateKey, new CommonCallbacks.CompletionCallbackWithParam<String>() { // from class: com.autel.drone.sdk.vmodelx.manager.DeviceManager.getCameraAbilityVersion.1
            @Override // com.autel.drone.sdk.vmodelx.manager.keyvalue.callback.CommonCallbacks.CompletionCallbackWithParam
            public void onSuccess(@Nullable String str2) {
                Unit unitLaunch$default;
                ICameraAbilitySetManager cameraAbilitySetManger;
                ICameraSupport cameraSupport;
                SDKLog.i("MSDK_PROTO", "[DeviceManager][getCameraAbilityVersion] " + str2);
                if (str2 == null) {
                    unitLaunch$default = null;
                } else {
                    String str3 = str;
                    DeviceManager deviceManager2 = this;
                    String stringValue$default = IStorage.DefaultImpls.getStringValue$default(SDKStorage.INSTANCE, str3, null, 2, null);
                    String version = stringValue$default;
                    if (stringValue$default == null) {
                        IAutelDroneDevice firstDroneDevice2 = deviceManager2.getFirstDroneDevice();
                        version = (firstDroneDevice2 == null || (cameraAbilitySetManger = firstDroneDevice2.getCameraAbilitySetManger()) == null || (cameraSupport = cameraAbilitySetManger.getCameraSupport()) == null) ? null : cameraSupport.getVersion();
                    }
                    File file = new File(MicroFtpUtil.getCameraAbilityFilePath(deviceManager2.mContext, str3 + ".json"));
                    List listSplit$default = StringsKt.split$default(str2, new String[]{","}, false, 0, 6, (Object) null);
                    String str4 = (String) StringsKt.split$default(str2, new String[]{","}, false, 0, 6, (Object) null).get(0);
                    String str5 = FileConstants.CAMERA_CAPABILITY_PATH;
                    if (listSplit$default.size() > 1) {
                        str5 = (String) listSplit$default.get(1);
                    }
                    if (!file.exists() || file.length() <= 0) {
                        unitLaunch$default = BuildersKt.launch$default(CoroutineScopeKt.CoroutineScope(Dispatchers.getIO()), (CoroutineContext) null, (CoroutineStart) null, new DeviceManager$getCameraAbilityVersion$1$onSuccess$1$1(deviceManager2, null), 3, (Object) null);
                    } else {
                        DeviceManager.downloadCameraAbilityFile$default(deviceManager2, str3, str4, version, str5, 0, 16, null);
                        unitLaunch$default = Unit.INSTANCE;
                    }
                }
                if (unitLaunch$default == null) {
                    SDKLog.e("MSDK_PROTO", "[DeviceManager][getCameraAbilityVersion] version is empty");
                }
            }

            @Override // com.autel.drone.sdk.vmodelx.manager.keyvalue.callback.CommonCallbacks.CompletionCallbackWithParam
            public void onFailure(@NotNull IAutelCode iAutelCode, @Nullable String str2) {
                Intrinsics.checkNotNullParameter(iAutelCode, "error");
                SDKLog.e("MSDK_PROTO", "[DeviceManager][getCameraAbilityVersion] [error]" + iAutelCode + "," + str2);
                if (i > 0) {
                    BuildersKt.launch$default(this.coroutineScope, Dispatchers.getMain(), (CoroutineStart) null, new DeviceManager$getCameraAbilityVersion$1$onFailure$1(this, str, i, null), 2, (Object) null);
                } else {
                    this.initLocalAssetGson();
                }
            }
        });
    }

    public static /* synthetic */ void getCameraAbilityVersion$default(DeviceManager deviceManager2, String str, int i, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            i = deviceManager2.RETRY_MAX_COUNTS;
        }
        deviceManager2.getCameraAbilityVersion(str, i);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void initLocalAssetGson() {
        BuildersKt.launch$default(CoroutineScopeKt.CoroutineScope(Dispatchers.getIO()), (CoroutineContext) null, (CoroutineStart) null, new C00151(null), 3, (Object) null);
        BuildersKt.launch$default(this.coroutineScope, (CoroutineContext) null, (CoroutineStart) null, new C00162(null), 3, (Object) null);
        this.isCameraDeviceTypeGet = true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void downloadCameraAbilityFile(final String str, final String str2, final String str3, final String str4, final int i) {
        if (Intrinsics.areEqual(str3, str2)) {
            parseAndInformApp(new File(MicroFtpUtil.getCameraAbilityFilePath(this.mContext, str + ".json")), str, str3);
        } else {
            MicroFtpUtil.downloadAbsoluteAutFile(str4 + str + ".json", MicroFtpUtil.getCameraAbilityFilePath(this.mContext, str + ".json"), new FileTransmissionListener<File>() { // from class: com.autel.drone.sdk.vmodelx.manager.DeviceManager.downloadCameraAbilityFile.1
                @Override // com.autel.drone.sdk.vmodelx.module.fileservice.FileTransmissionListener
                public void onSuccess(@Nullable File file) {
                    if (file == null) {
                        return;
                    }
                    DeviceManager deviceManager2 = DeviceManager.this;
                    String str5 = str;
                    String str6 = str2;
                    SDKLog.i("MSDK_PROTO", "[DeviceManager][downloadCameraAbilityFile] [success]");
                    deviceManager2.parseAndInformApp(file, str5, str6);
                }

                @Override // com.autel.drone.sdk.vmodelx.module.fileservice.FileTransmissionListener
                public void onProgress(long j, long j2) {
                    SDKLog.d("MSDK_PROTO", "[DeviceManager][downloadCameraAbilityFile] [onProgress]" + j + "[totalLength]" + j);
                }

                @Override // com.autel.drone.sdk.vmodelx.module.fileservice.FileTransmissionListener
                public void onFailed(@Nullable AutelStatusCode autelStatusCode) {
                    SDKLog.e("MSDK_PROTO", "[DeviceManager][downloadCameraAbilityFile] [error]" + autelStatusCode);
                    String str5 = str3;
                    if (str5 != null) {
                        if (str5 == null || str5.length() == 0) {
                            DeviceManager.this.parseAndInformApp(new File(MicroFtpUtil.getCameraAbilityFilePath(DeviceManager.this.mContext, str + ".json")), str, str3);
                            return;
                        }
                    }
                    if (i > 0) {
                        BuildersKt.launch$default(DeviceManager.this.coroutineScope, Dispatchers.getMain(), (CoroutineStart) null, new DeviceManager$downloadCameraAbilityFile$1$onFailed$1(DeviceManager.this, str, str2, str3, str4, i, null), 2, (Object) null);
                    } else {
                        DeviceManager.this.initLocalAssetGson();
                    }
                }
            });
        }
    }

    public static /* synthetic */ void downloadCameraAbilityFile$default(DeviceManager deviceManager2, String str, String str2, String str3, String str4, int i, int i2, Object obj) {
        if ((i2 & 16) != 0) {
            i = deviceManager2.RETRY_MAX_COUNTS;
        }
        deviceManager2.downloadCameraAbilityFile(str, str2, str3, str4, i);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void parseAndInformApp(File file, String str, String str2) {
        BuildersKt.launch$default(CoroutineScopeKt.CoroutineScope(Dispatchers.getIO()), (CoroutineContext) null, (CoroutineStart) null, new C00191(file, str, str2, this, null), 3, (Object) null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setTimeZone(final IAutelDroneDevice iAutelDroneDevice, final int i) {
        AutelKey.ActionKey actionKeyCreateKey = KeyTools.createKey((AutelActionKeyInfo) CommonKey.INSTANCE.getKeySetSystemDataTime());
        Intrinsics.checkNotNullExpressionValue(actionKeyCreateKey, "createKey(CommonKey.KeySetSystemDataTime)");
        final SystemTimeInfoBean systemTimeInfoBean = new SystemTimeInfoBean(System.currentTimeMillis(), CalendarUtil.INSTANCE.getTimeZone());
        iAutelDroneDevice.getKeyManager().performAction(actionKeyCreateKey, systemTimeInfoBean, new CommonCallbacks.CompletionCallbackWithParam<Void>() { // from class: com.autel.drone.sdk.vmodelx.manager.DeviceManager.setTimeZone.1
            @Override // com.autel.drone.sdk.vmodelx.manager.keyvalue.callback.CommonCallbacks.CompletionCallbackWithParam
            public void onSuccess(@Nullable Void r5) {
                SDKLog.i("MSDK_PROTO", "[DeviceManager][setTimeZone][success]deviceId[" + iAutelDroneDevice.deviceNumber() + "]" + systemTimeInfoBean + " " + i);
            }

            @Override // com.autel.drone.sdk.vmodelx.manager.keyvalue.callback.CommonCallbacks.CompletionCallbackWithParam
            public void onFailure(@NotNull IAutelCode iAutelCode, @Nullable String str) {
                Intrinsics.checkNotNullParameter(iAutelCode, "error");
                SDKLog.i("MSDK_PROTO", "[DeviceManager][setTimeZone]code[" + iAutelCode + "]errorMsg[" + str + "]deviceId[" + iAutelDroneDevice.deviceNumber() + "]" + systemTimeInfoBean + " " + i);
                BuildersKt.launch$default(CoroutineScopeKt.CoroutineScope(Dispatchers.getDefault()), (CoroutineContext) null, (CoroutineStart) null, new DeviceManager$setTimeZone$1$onFailure$1(i, this, iAutelDroneDevice, null), 3, (Object) null);
            }
        });
    }

    public static /* synthetic */ void setTimeZone$default(DeviceManager deviceManager2, IAutelDroneDevice iAutelDroneDevice, int i, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            i = deviceManager2.RETRY_MAX_COUNTS;
        }
        deviceManager2.setTimeZone(iAutelDroneDevice, i);
    }

    private final void listenCameraStatusMsg(IBaseDevice iBaseDevice) {
        IKeyManager keyManager = iBaseDevice.getKeyManager();
        AutelKey autelKeyCreateKey = KeyTools.createKey(CameraKey.INSTANCE.getKeyCameraStatus());
        Intrinsics.checkNotNullExpressionValue(autelKeyCreateKey, "createKey(CameraKey.KeyCameraStatus)");
        keyManager.listen(autelKeyCreateKey, new CommonCallbacks.KeyListener<CameraStatusBean>() { // from class: com.autel.drone.sdk.vmodelx.manager.DeviceManager.listenCameraStatusMsg.1
            @Override // com.autel.drone.sdk.vmodelx.manager.keyvalue.callback.CommonCallbacks.KeyListener
            public void onValueChange(@Nullable CameraStatusBean cameraStatusBean, @NotNull CameraStatusBean cameraStatusBean2) {
                Intrinsics.checkNotNullParameter(cameraStatusBean2, "newValue");
                if ((cameraStatusBean == null || !(cameraStatusBean2.getDeviceType() == null || StringsKt.equals$default(cameraStatusBean2.getDeviceType(), cameraStatusBean.getDeviceType(), false, 2, (Object) null))) && cameraStatusBean2.getDeviceType() != null) {
                    SDKLog.d("listenCameraStatusMsg", "listenMsg KeyCameraStatus is " + cameraStatusBean2.getDeviceType());
                }
            }
        });
    }

    private final void iniRTKInfo(IAutelDroneDevice iAutelDroneDevice) {
        if (this.isRtkTypeGet) {
            return;
        }
        iAutelDroneDevice.getRtkManager().initRtk$expose_release();
        this.isRtkTypeGet = true;
    }

    @Override // com.autel.drone.sdk.vmodelx.interfaces.IDeviceManager
    public void init(@NotNull Context context, boolean z) {
        Intrinsics.checkNotNullParameter(context, "ctx");
        if (this.isInit) {
            return;
        }
        o0.a aVar = o0.f;
        if (o0.h == null) {
            o0.h = new o0();
        }
        o0 o0Var = o0.h;
        Intrinsics.checkNotNull(o0Var);
        o0Var.getClass();
        Intrinsics.checkNotNullParameter(context, "ctx");
        Intrinsics.checkNotNullParameter(this, "listener");
        o0Var.a = context.getApplicationContext();
        o0Var.c = this;
        String str = o0.g;
        Intrinsics.checkNotNullExpressionValue(str, "TAG");
        SDKLog.i(str, "LinkageManger init");
        ArrayList<j0> arrayList = o0Var.b;
        Context context2 = o0Var.a;
        Intrinsics.checkNotNull(context2);
        arrayList.add(new i1(context2, o0Var));
        o0Var.a();
        this.mContext = context;
        if (z) {
            createRemoterDevice();
            createDroneDevice();
            listenMatchCostTime();
        }
        this.isInit = true;
    }

    @Override // com.autel.drone.sdk.vmodelx.interfaces.IDeviceManager
    public void createRemoterUpgradeDevice() {
        if (this.remoteUpgradeDeviceList.isEmpty()) {
            RemoteUpgradeDevice remoteUpgradeDevice = new RemoteUpgradeDevice(1);
            remoteUpgradeDevice.getProtoProtocol().open();
            addRemoteUpgradeDevice(remoteUpgradeDevice);
        }
    }

    @Override // com.autel.drone.sdk.vmodelx.interfaces.IDeviceManager
    public void createSwitchModeDevice() {
        if (this.switchModeDeviceList.isEmpty()) {
            SwitchModeDevice switchModeDevice = new SwitchModeDevice(10);
            switchModeDevice.getProtoProtocol().open();
            addSwitchModeDevice(switchModeDevice);
        }
    }

    @Override // com.autel.drone.sdk.vmodelx.interfaces.IDeviceManager
    @NotNull
    public List<IBaseDevice> getRemoteUpgradeDevices() {
        return this.remoteUpgradeDeviceList;
    }

    @Override // com.autel.drone.sdk.vmodelx.interfaces.IDeviceManager
    @NotNull
    public List<IBaseDevice> getDroneUpgradeDevices() {
        return this.droneUpgradeDeviceList;
    }

    @Override // com.autel.drone.sdk.vmodelx.interfaces.IDeviceManager
    public void addCameraListener(@NotNull IAutelCameraListener iAutelCameraListener) {
        Intrinsics.checkNotNullParameter(iAutelCameraListener, "listener");
        SDKDataService.Companion.getInstance().addCameraListener(iAutelCameraListener);
    }

    @Override // com.autel.drone.sdk.vmodelx.interfaces.IDeviceManager
    public void removeCameraListener(@NotNull IAutelCameraListener iAutelCameraListener) {
        Intrinsics.checkNotNullParameter(iAutelCameraListener, "listener");
        SDKDataService.Companion.getInstance().removeCameraListener(iAutelCameraListener);
    }

    @Override // com.autel.drone.sdk.vmodelx.interfaces.IDeviceManager
    public void createDroneUpgradeDevice() {
        if (this.droneUpgradeDeviceList.isEmpty()) {
            DroneUpgradeDevice droneUpgradeDevice = new DroneUpgradeDevice(0);
            droneUpgradeDevice.getProtoProtocol().open();
            addDroneUpgradeDevice(droneUpgradeDevice);
        }
    }

    @Override // com.autel.drone.sdk.vmodelx.interfaces.IDeviceManager
    public void addDroneListener(@NotNull IAutelDroneListener iAutelDroneListener) {
        Intrinsics.checkNotNullParameter(iAutelDroneListener, "listener");
        this.droneListenerList.add(iAutelDroneListener);
    }

    @Override // com.autel.drone.sdk.vmodelx.interfaces.IDeviceManager
    public void removeDroneListener(@NotNull IAutelDroneListener iAutelDroneListener) {
        Intrinsics.checkNotNullParameter(iAutelDroneListener, "listener");
        this.droneListenerList.remove(iAutelDroneListener);
    }

    @Override // com.autel.drone.sdk.vmodelx.interfaces.IDeviceManager
    @NotNull
    public List<IAutelDroneDevice> getDroneDevices() {
        return this.droneDeviceList;
    }

    @Override // com.autel.drone.sdk.vmodelx.interfaces.IDeviceManager
    @NotNull
    public List<IAutelRemoteDevice> getRemoteDevices() {
        return this.remoteDeviceList;
    }

    @Override // com.autel.drone.sdk.vmodelx.interfaces.IDeviceManager
    @NotNull
    public List<IAutelNestDevice> getNestDevices() {
        return this.nestDeviceList;
    }

    @Override // com.autel.drone.sdk.vmodelx.interfaces.IDeviceManager
    public void addDroneDevice(@NotNull IAutelDroneDevice iAutelDroneDevice) {
        Intrinsics.checkNotNullParameter(iAutelDroneDevice, "device");
        this.droneDeviceList.add(iAutelDroneDevice);
    }

    @Override // com.autel.drone.sdk.vmodelx.interfaces.IDeviceManager
    public void addRemoteDevice(@NotNull IAutelRemoteDevice iAutelRemoteDevice) {
        Intrinsics.checkNotNullParameter(iAutelRemoteDevice, "remote");
        this.remoteDeviceList.add(iAutelRemoteDevice);
    }

    @Override // com.autel.drone.sdk.vmodelx.interfaces.IDeviceManager
    public void addNestDevice(@NotNull IAutelNestDevice iAutelNestDevice) {
        Intrinsics.checkNotNullParameter(iAutelNestDevice, "nest");
        this.nestDeviceList.add(iAutelNestDevice);
    }

    @Override // com.autel.drone.sdk.vmodelx.interfaces.IDeviceManager
    @Nullable
    public IAutelDroneDevice getDroneDeviceById(int i) {
        IAutelDroneDevice iAutelDroneDevice = null;
        Iterator<IAutelDroneDevice> it = this.droneDeviceList.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            IAutelDroneDevice next = it.next();
            if (next.deviceNumber() == i) {
                iAutelDroneDevice = next;
                break;
            }
        }
        return iAutelDroneDevice;
    }

    @Override // com.autel.drone.sdk.vmodelx.interfaces.IDeviceManager
    @Nullable
    public IAutelRemoteDevice getRemoteDeviceById(int i) {
        IAutelRemoteDevice iAutelRemoteDevice = null;
        Iterator<IAutelRemoteDevice> it = this.remoteDeviceList.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            IAutelRemoteDevice next = it.next();
            if (next.deviceNumber() == i) {
                iAutelRemoteDevice = next;
                break;
            }
        }
        return iAutelRemoteDevice;
    }

    @Override // com.autel.drone.sdk.vmodelx.interfaces.IDeviceManager
    @Nullable
    public IAutelNestDevice getNestDeviceById(int i) {
        IAutelNestDevice iAutelNestDevice = null;
        Iterator<IAutelNestDevice> it = this.nestDeviceList.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            IAutelNestDevice next = it.next();
            if (next.deviceNumber() == i) {
                iAutelNestDevice = next;
                break;
            }
        }
        return iAutelNestDevice;
    }

    @Override // com.autel.drone.sdk.vmodelx.interfaces.IDeviceManager
    @Nullable
    public IAutelDroneDevice getFirstDroneDevice() {
        if (this.droneDeviceList.isEmpty()) {
            return null;
        }
        return this.droneDeviceList.get(0);
    }

    @Override // com.autel.drone.sdk.vmodelx.interfaces.IDeviceManager
    @Nullable
    public IAutelRemoteDevice getFirstRemoteDevice() {
        if (this.remoteDeviceList.isEmpty()) {
            return null;
        }
        return this.remoteDeviceList.get(0);
    }

    @Override // com.autel.drone.sdk.vmodelx.interfaces.IDeviceManager
    @Nullable
    public IBaseDevice getFirstRemoteUpgradeDevice() {
        if (this.remoteUpgradeDeviceList.isEmpty()) {
            return null;
        }
        return this.remoteUpgradeDeviceList.get(0);
    }

    @Override // com.autel.drone.sdk.vmodelx.interfaces.IDeviceManager
    @Nullable
    public IBaseDevice getFirstDroneUpgradeDevice() {
        if (this.droneUpgradeDeviceList.isEmpty()) {
            return null;
        }
        return this.droneUpgradeDeviceList.get(0);
    }

    @Override // com.autel.drone.sdk.vmodelx.interfaces.IDeviceManager
    @Nullable
    public IBaseDevice getSwitchModeDevice() {
        if (this.switchModeDeviceList.isEmpty()) {
            return null;
        }
        return this.switchModeDeviceList.get(0);
    }

    @Override // com.autel.drone.sdk.vmodelx.interfaces.IDeviceManager
    @Nullable
    public IAutelNestDevice getFirstNestDevice() {
        if (this.nestDeviceList.isEmpty()) {
            return null;
        }
        return this.nestDeviceList.get(0);
    }

    @Override // com.autel.drone.sdk.vmodelx.interfaces.IDeviceManager
    public void mockOneTestDevice() {
        createDroneDevice();
    }

    @Override // com.autel.drone.sdk.vmodelx.interfaces.IDeviceManager
    public void removeMockOneTestDevice() {
    }

    @Override // com.autel.drone.sdk.vmodelx.interfaces.IDeviceManager
    @NotNull
    public List<Integer> getConnectedDeviceIds() {
        ArrayList arrayList = new ArrayList();
        for (IAutelDroneDevice iAutelDroneDevice : this.droneDeviceList) {
            if (iAutelDroneDevice.isConnected()) {
                arrayList.add(Integer.valueOf(iAutelDroneDevice.deviceNumber()));
            }
        }
        return arrayList;
    }

    @Override // com.autel.drone.sdk.vmodelx.interfaces.IDeviceManager
    public boolean isConnected() {
        Iterator<T> it = this.droneDeviceList.iterator();
        while (it.hasNext()) {
            if (((IAutelDroneDevice) it.next()).isConnected()) {
                return true;
            }
        }
        return false;
    }

    @Override // com.autel.base.proguard.y0
    public void onChanged(@NotNull i0 i0Var) {
        Intrinsics.checkNotNullParameter(i0Var, "device");
        boolean zA = i0Var.a();
        i0Var.getDeviceId();
        i0Var.type();
        SDKLog.i("MSDK_PROTO", "[DeviceManager][onChanged][connected]:" + zA + ",DeviceId:" + 0 + ",DeviceType:" + h1.DEV_USB_ACCESSORY);
        if (i0Var.a()) {
            createRemoterDevice();
            createDroneDevice();
            createRemoterUpgradeDevice();
            createDroneUpgradeDevice();
            return;
        }
        this.remoteDeviceList.remove(0);
        removeDroneDevice(this.droneDeviceList.get(0));
        this.remoteUpgradeDeviceList.remove(0);
        this.droneUpgradeDeviceList.remove(0);
    }

    public final void test() {
        AutelKey autelKeyCreateKey = KeyTools.createKey(FlightPropertyKey.INSTANCE.getKeyMaxRadius());
        Intrinsics.checkNotNullExpressionValue(autelKeyCreateKey, "createKey(FlightPropertyKey.KeyMaxRadius)");
        BuildersKt.launch$default(CoroutineScopeKt.CoroutineScope(Dispatchers.getDefault()), (CoroutineContext) null, (CoroutineStart) null, new C00241(autelKeyCreateKey, null), 3, (Object) null);
    }

    public final boolean isCameraDeviceTypeGet() {
        return this.isCameraDeviceTypeGet;
    }

    public final void setCameraDeviceTypeGet(boolean z) {
        this.isCameraDeviceTypeGet = z;
    }

    public final boolean isRtkTypeGet() {
        return this.isRtkTypeGet;
    }

    public final void setRtkTypeGet(boolean z) {
        this.isRtkTypeGet = z;
    }

    @Override // com.autel.drone.sdk.pbprotocol.interaction.listener.IProtoConnectListener
    public void onConnectChanged(int i, int i2, @Nullable BaseProtoMsg baseProtoMsg) {
        IKeyManager keyManager;
        IKeyManager keyManager2;
        SDKLog.i("MSDK_PROTO", "[DeviceManager][onConnectChanged]status[" + i + "] deviceId[" + i2 + "]");
        if (i == 2) {
            IAutelDroneDevice droneDeviceById = getDroneDeviceById(i2);
            if (droneDeviceById == null) {
                return;
            }
            if (this.mDisconnectTime > 0) {
                mDisconnectTimeInterval = (System.currentTimeMillis() - this.mDisconnectTime) + 5000;
            }
            droneDeviceById.setConnectState(true);
            BuildersKt.launch$default(this.coroutineScope, (CoroutineContext) null, (CoroutineStart) null, new DeviceManager$onConnectChanged$1$1(this, droneDeviceById, null), 3, (Object) null);
            SDKDataService.Companion.getInstance().addDroneStateListener(droneDeviceById);
            setTimeZone$default(this, droneDeviceById, 0, 2, null);
            getInitData$default(this, droneDeviceById, 0, 2, null);
            iniCameraInfo$default(this, droneDeviceById, 0, 2, null);
            iniRTKInfo(droneDeviceById);
            listenCameraStatusMsg(droneDeviceById);
            getDroneDeviceInfo$default(this, droneDeviceById, 0, 2, null);
            return;
        }
        if (i != 3) {
            return;
        }
        IAutelDroneDevice droneDeviceById2 = getDroneDeviceById(i2);
        if (droneDeviceById2 != null) {
            this.mDisconnectTime = System.currentTimeMillis();
            droneDeviceById2.setConnectState(false);
            droneDeviceById2.getKeyManager().resetAllKeyStatesMap();
            SDKDataService.Companion.getInstance().removeDroneStateListener(droneDeviceById2);
            BuildersKt.launch$default(this.coroutineScope, (CoroutineContext) null, (CoroutineStart) null, new DeviceManager$onConnectChanged$2$1(this, droneDeviceById2, null), 3, (Object) null);
        }
        IAutelRemoteDevice remoteDeviceById = getRemoteDeviceById(i2);
        if (remoteDeviceById != null && (keyManager2 = remoteDeviceById.getKeyManager()) != null) {
            keyManager2.resetAllKeyStatesMap();
        }
        IAutelNestDevice nestDeviceById = getNestDeviceById(i2);
        if (nestDeviceById == null || (keyManager = nestDeviceById.getKeyManager()) == null) {
            return;
        }
        keyManager.resetAllKeyStatesMap();
    }
}
