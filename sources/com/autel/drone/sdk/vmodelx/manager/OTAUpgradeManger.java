package com.autel.drone.sdk.vmodelx.manager;

import android.content.Context;
import android.text.TextUtils;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Observer;
import com.autel.drone.sdk.libbase.error.IAutelCode;
import com.autel.drone.sdk.log.SDKLog;
import com.autel.drone.sdk.store.IStorage;
import com.autel.drone.sdk.store.SDKStorage;
import com.autel.drone.sdk.vmodelx.SDKManager;
import com.autel.drone.sdk.vmodelx.constants.MmkvConstants;
import com.autel.drone.sdk.vmodelx.interfaces.IAutelRemoteDevice;
import com.autel.drone.sdk.vmodelx.interfaces.IKeyManager;
import com.autel.drone.sdk.vmodelx.interfaces.IOTAUpgradeManager;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.callback.CommonCallbacks;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.key.RemoteControllerKey;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.key.base.AutelActionKeyInfo;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.key.base.AutelKey;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.key.base.KeyTools;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.common.bean.DroneVersionItemBean;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.common.enums.DroneComponentEnum;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.upgrade.enums.UpgradeClientTypeEnum;
import com.autel.drone.sdk.vmodelx.module.fileservice.FileTransmitListener;
import com.autel.drone.sdk.vmodelx.module.upgrade.bean.ResultBean;
import com.autel.drone.sdk.vmodelx.module.upgrade.bean.ota.CheckAppRequestBean;
import com.autel.drone.sdk.vmodelx.module.upgrade.bean.ota.CheckProResponsesBean;
import com.autel.drone.sdk.vmodelx.module.upgrade.bean.ota.CheckProductRequestBean;
import com.autel.drone.sdk.vmodelx.module.upgrade.bean.ota.CheckProsRequestBean;
import com.autel.drone.sdk.vmodelx.module.upgrade.bean.ota.CheckResponseBean;
import com.autel.drone.sdk.vmodelx.module.upgrade.bean.ota.ObservableMap;
import com.autel.drone.sdk.vmodelx.module.upgrade.bean.ota.RegisterProductBean;
import com.autel.drone.sdk.vmodelx.utils.MicroFtpUtil;
import com.autel.drone.sdk.vmodelx.utils.OtaNetApiUtil;
import com.autel.drone.sdk.vmodelx.utils.S3DownloadInterceptor;
import java.io.File;
import java.net.URLDecoder;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.GlobalScope;
import kotlinx.coroutines.MainCoroutineDispatcher;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv = {1, 5, 1}, k = 1, xi = 48, d1 = {"��\u0090\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n��\n\u0002\u0010\u000b\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010%\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n��\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\f\u0018�� \u0080\u00012\u00020\u0001:\u0006\u0080\u0001\u0081\u0001\u0082\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0016\u0010U\u001a\u00020V2\f\u0010W\u001a\b\u0012\u0004\u0012\u00020Y0XH\u0016J \u0010Z\u001a\u00020V2\u0006\u0010[\u001a\u00020\u001b2\u0006\u0010\\\u001a\u00020\u001b2\u0006\u0010]\u001a\u00020\u001bH\u0016J\u000e\u0010^\u001a\u00020V2\u0006\u0010_\u001a\u00020`J \u0010^\u001a\u00020V2\u0006\u0010[\u001a\u00020\u001b2\u0006\u0010\\\u001a\u00020\u001b2\u0006\u0010]\u001a\u00020\u001bH\u0002J\u0006\u0010a\u001a\u00020VJ\u0006\u0010b\u001a\u00020VJ\u0006\u0010c\u001a\u00020VJ$\u0010d\u001a\u00020e2\u0006\u0010f\u001a\u00020\u001b2\u0006\u0010g\u001a\u00020\u001b2\f\u0010h\u001a\b\u0012\u0004\u0012\u00020j0iJ$\u0010k\u001a\u00020e2\u0006\u0010f\u001a\u00020\u001b2\u0006\u0010g\u001a\u00020\u001b2\f\u0010h\u001a\b\u0012\u0004\u0012\u00020j0iJ\u000e\u0010l\u001a\u00020.2\u0006\u0010m\u001a\u00020nJ\u001e\u0010o\u001a\u00020V2\u0006\u0010p\u001a\u00020\u001b2\u0006\u0010q\u001a\u00020\u001b2\u0006\u0010r\u001a\u00020\u001bJ\u0006\u0010s\u001a\u00020VJ\u0006\u0010t\u001a\u00020VJ\u0016\u0010u\u001a\u00020V2\f\u0010v\u001a\b\u0012\u0004\u0012\u00020\u001b0wH\u0002J(\u0010x\u001a\u00020V2\u0006\u0010[\u001a\u00020\u001b2\u0006\u0010\\\u001a\u00020\u001b2\u0006\u0010]\u001a\u00020\u001b2\u0006\u0010y\u001a\u00020\u0006H\u0016J \u0010z\u001a\u00020V2\u0006\u0010[\u001a\u00020\u001b2\u0006\u0010\\\u001a\u00020\u001b2\u0006\u0010]\u001a\u00020\u001bH\u0016J\u0016\u0010{\u001a\u00020V2\f\u0010v\u001a\b\u0012\u0004\u0012\u00020\u001b0wH\u0002J\u000e\u0010|\u001a\u00020V2\u0006\u0010}\u001a\u00020\u001bJ\u0013\u0010~\u001a\u0004\u0018\u00010\u001bH\u0086@ø\u0001��¢\u0006\u0002\u0010\u007fR\u000e\u0010\u0003\u001a\u00020\u0004X\u0082D¢\u0006\u0002\n��R\u001a\u0010\u0005\u001a\u00020\u0006X\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR\u001a\u0010\u000b\u001a\u00020\u0006X\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\b\f\u0010\b\"\u0004\b\r\u0010\nR\u001a\u0010\u000e\u001a\u00020\u0006X\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\b\u000f\u0010\b\"\u0004\b\u0010\u0010\nR \u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00060\u0012X\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\b\u0011\u0010\u0013\"\u0004\b\u0014\u0010\u0015R \u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00060\u0012X\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\b\u0016\u0010\u0013\"\u0004\b\u0017\u0010\u0015R\u001a\u0010\u0018\u001a\u00020\u0006X\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\b\u0018\u0010\b\"\u0004\b\u0019\u0010\nR\u001a\u0010\u001a\u001a\u00020\u001bX\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\b\u001c\u0010\u001d\"\u0004\b\u001e\u0010\u001fR\"\u0010 \u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u001b0!X\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\b\"\u0010#\"\u0004\b$\u0010%R\u001a\u0010&\u001a\u00020\u001bX\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\b'\u0010\u001d\"\u0004\b(\u0010\u001fR\"\u0010)\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u001b0!X\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\b*\u0010#\"\u0004\b+\u0010%R\u0014\u0010,\u001a\b\u0012\u0004\u0012\u00020\u001b0\u0012X\u0082\u0004¢\u0006\u0002\n��R\u001a\u0010-\u001a\u00020.X\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\b/\u00100\"\u0004\b1\u00102R\"\u00103\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u001b0!X\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\b4\u0010#\"\u0004\b5\u0010%R\u001a\u00106\u001a\u00020\u001bX\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\b7\u0010\u001d\"\u0004\b8\u0010\u001fR\"\u00109\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u001b0!X\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\b:\u0010#\"\u0004\b;\u0010%R\u001a\u0010<\u001a\u00020.X\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\b=\u00100\"\u0004\b>\u00102R&\u0010?\u001a\u000e\u0012\u0004\u0012\u00020\u001b\u0012\u0004\u0012\u00020A0@X\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\bB\u0010C\"\u0004\bD\u0010ER\u001d\u0010F\u001a\u000e\u0012\u0004\u0012\u00020\u001b\u0012\u0004\u0012\u00020A0@¢\u0006\b\n��\u001a\u0004\bG\u0010CR\u001d\u0010H\u001a\u000e\u0012\u0004\u0012\u00020\u001b\u0012\u0004\u0012\u00020A0@¢\u0006\b\n��\u001a\u0004\bI\u0010CR\u0017\u0010J\u001a\b\u0012\u0004\u0012\u00020\u00060\u0012¢\u0006\b\n��\u001a\u0004\bK\u0010\u0013R\u0017\u0010L\u001a\b\u0012\u0004\u0012\u00020\u00060\u0012¢\u0006\b\n��\u001a\u0004\bM\u0010\u0013R&\u0010N\u001a\u000e\u0012\u0004\u0012\u00020\u001b\u0012\u0004\u0012\u00020P0OX\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\bQ\u0010R\"\u0004\bS\u0010T\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u0083\u0001"}, d2 = {"Lcom/autel/drone/sdk/vmodelx/manager/OTAUpgradeManger;", "Lcom/autel/drone/sdk/vmodelx/interfaces/IOTAUpgradeManager;", "()V", "RETRY_MAX_COUNTS", "", "hasShowAppUpdate", "", "getHasShowAppUpdate", "()Z", "setHasShowAppUpdate", "(Z)V", "hasShowOTAUpdate", "getHasShowOTAUpdate", "setHasShowOTAUpdate", "hasShowResetUpdate", "getHasShowResetUpdate", "setHasShowResetUpdate", "isAppDialogShowing", "Landroidx/lifecycle/MutableLiveData;", "()Landroidx/lifecycle/MutableLiveData;", "setAppDialogShowing", "(Landroidx/lifecycle/MutableLiveData;)V", "isFirmwareDialogShowing", "setFirmwareDialogShowing", "isInUpgrade", "setInUpgrade", "mAppType", "", "getMAppType", "()Ljava/lang/String;", "setMAppType", "(Ljava/lang/String;)V", "mDroneSN", "Ljava/util/concurrent/atomic/AtomicReference;", "getMDroneSN", "()Ljava/util/concurrent/atomic/AtomicReference;", "setMDroneSN", "(Ljava/util/concurrent/atomic/AtomicReference;)V", "mDroneType", "getMDroneType", "setMDroneType", "mDroneVersion", "getMDroneVersion", "setMDroneVersion", "mDroneVersionLiveData", "mGndUpgradeManger", "Lcom/autel/drone/sdk/vmodelx/manager/UpgradeManger;", "getMGndUpgradeManger", "()Lcom/autel/drone/sdk/vmodelx/manager/UpgradeManger;", "setMGndUpgradeManger", "(Lcom/autel/drone/sdk/vmodelx/manager/UpgradeManger;)V", "mRemoteSN", "getMRemoteSN", "setMRemoteSN", "mRemoteType", "getMRemoteType", "setMRemoteType", "mRemoteVersion", "getMRemoteVersion", "setMRemoteVersion", "mSkyUpgradeManger", "getMSkyUpgradeManger", "setMSkyUpgradeManger", "mTFCardMutableMap", "Lcom/autel/drone/sdk/vmodelx/module/upgrade/bean/ota/ObservableMap;", "Lcom/autel/drone/sdk/vmodelx/module/upgrade/bean/ota/CheckResponseBean$Data;", "getMTFCardMutableMap", "()Lcom/autel/drone/sdk/vmodelx/module/upgrade/bean/ota/ObservableMap;", "setMTFCardMutableMap", "(Lcom/autel/drone/sdk/vmodelx/module/upgrade/bean/ota/ObservableMap;)V", "mutableAppMap", "getMutableAppMap", "mutableMap", "getMutableMap", "mutableNewAppVersion", "getMutableNewAppVersion", "mutableNewOTAVersion", "getMutableNewOTAVersion", "productInfoMap", "", "Lcom/autel/drone/sdk/vmodelx/module/upgrade/bean/ota/RegisterProductBean;", "getProductInfoMap", "()Ljava/util/Map;", "setProductInfoMap", "(Ljava/util/Map;)V", "checkApp", "", "callback", "Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/callback/CommonCallbacks$CompletionCallbackWithParam;", "Lcom/autel/drone/sdk/vmodelx/module/upgrade/bean/ota/CheckResponseBean;", "checkProduct", "pkg_ver", "product_model", "product_sn", "checkProducts", "checkProsRequestBean", "Lcom/autel/drone/sdk/vmodelx/module/upgrade/bean/ota/CheckProsRequestBean;", "detectAppUpdateInfo", "detectRemoteUpdateInfo", "detectRemoteVersionInfo", "downloadAppFile", "Lcom/autel/drone/sdk/vmodelx/utils/S3DownloadInterceptor;", "url", "fileName", "downloadCallback", "Lcom/autel/drone/sdk/vmodelx/module/fileservice/FileTransmitListener;", "Ljava/io/File;", "downloadFile", "getUpgradeManger", "clientType", "Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/upgrade/enums/UpgradeClientTypeEnum;", "initProductType", "appType", "droneType", "remoteType", "notifyUpdateAvailable", "notifyUpdateNotAvailable", "observeDroneVersion", "observer", "Landroidx/lifecycle/Observer;", "registerProduct", "needCheck", "registerProducts", "removeObserver", "updateDroneVersion", "version", "waitDroneVersion", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Companion", "Holder", "OTASoftwareDetect", "expose_release"})
/* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/vmodelx/manager/OTAUpgradeManger.class */
public final class OTAUpgradeManger implements IOTAUpgradeManager {

    @NotNull
    public static final Companion Companion = new Companion(null);

    @NotNull
    private static final String CLASS_NAME = "[OTAUpgradeManger]";

    @NotNull
    public static final String TAG = "SystemUpgrade";

    @NotNull
    private final ObservableMap<String, CheckResponseBean.Data> mutableMap;

    @NotNull
    private final ObservableMap<String, CheckResponseBean.Data> mutableAppMap;

    @NotNull
    private ObservableMap<String, CheckResponseBean.Data> mTFCardMutableMap;

    @NotNull
    private final MutableLiveData<Boolean> mutableNewOTAVersion;

    @NotNull
    private final MutableLiveData<Boolean> mutableNewAppVersion;

    @NotNull
    private Map<String, RegisterProductBean> productInfoMap;

    @NotNull
    private MutableLiveData<Boolean> isFirmwareDialogShowing;

    @NotNull
    private MutableLiveData<Boolean> isAppDialogShowing;
    private boolean isInUpgrade;

    @NotNull
    private AtomicReference<String> mDroneVersion;

    @NotNull
    private AtomicReference<String> mDroneSN;

    @NotNull
    private AtomicReference<String> mRemoteVersion;

    @NotNull
    private AtomicReference<String> mRemoteSN;

    @NotNull
    private UpgradeManger mSkyUpgradeManger;

    @NotNull
    private UpgradeManger mGndUpgradeManger;

    @NotNull
    private final MutableLiveData<String> mDroneVersionLiveData;

    @NotNull
    private String mAppType;

    @NotNull
    private String mDroneType;

    @NotNull
    private String mRemoteType;
    private boolean hasShowOTAUpdate;
    private boolean hasShowAppUpdate;
    private boolean hasShowResetUpdate;
    private final int RETRY_MAX_COUNTS;

    @Metadata(mv = {1, 5, 1}, k = 1, xi = 48, d1 = {"��\u001a\n\u0002\u0018\u0002\n\u0002\u0010��\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n��\b\u0086\u0003\u0018��2\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0006\u0010\u0006\u001a\u00020\u0007R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n��R\u000e\u0010\u0005\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n��¨\u0006\b"}, d2 = {"Lcom/autel/drone/sdk/vmodelx/manager/OTAUpgradeManger$Companion;", "", "()V", "CLASS_NAME", "", "TAG", "getInstance", "Lcom/autel/drone/sdk/vmodelx/manager/OTAUpgradeManger;", "expose_release"})
    /* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/vmodelx/manager/OTAUpgradeManger$Companion.class */
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final OTAUpgradeManger getInstance() {
            return Holder.INSTANCE.getInstance();
        }
    }

    @Metadata(mv = {1, 5, 1}, k = 1, xi = 48, d1 = {"��\u0014\n\u0002\u0018\u0002\n\u0002\u0010��\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÂ\u0002\u0018��2\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n��\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lcom/autel/drone/sdk/vmodelx/manager/OTAUpgradeManger$Holder;", "", "()V", "instance", "Lcom/autel/drone/sdk/vmodelx/manager/OTAUpgradeManger;", "getInstance", "()Lcom/autel/drone/sdk/vmodelx/manager/OTAUpgradeManger;", "expose_release"})
    /* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/vmodelx/manager/OTAUpgradeManger$Holder.class */
    public static final class Holder {

        @NotNull
        public static final Holder INSTANCE = new Holder();

        @NotNull
        private static final OTAUpgradeManger instance = new OTAUpgradeManger(null);

        private Holder() {
        }

        @NotNull
        public final OTAUpgradeManger getInstance() {
            return instance;
        }
    }

    @Metadata(mv = {1, 5, 1}, k = 1, xi = 48, d1 = {"��\u0016\n\u0002\u0018\u0002\n\u0002\u0010��\n��\n\u0002\u0010\u0002\n��\n\u0002\u0010\u000b\n��\bf\u0018��2\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&¨\u0006\u0006"}, d2 = {"Lcom/autel/drone/sdk/vmodelx/manager/OTAUpgradeManger$OTASoftwareDetect;", "", "onNewSoftwareDetected", "", "displayNewSoftware", "", "expose_release"})
    /* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/vmodelx/manager/OTAUpgradeManger$OTASoftwareDetect.class */
    public interface OTASoftwareDetect {
        void onNewSoftwareDetected(boolean z);
    }

    @Metadata(mv = {1, 5, 1}, k = 3, xi = 48)
    /* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/vmodelx/manager/OTAUpgradeManger$WhenMappings.class */
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[UpgradeClientTypeEnum.values().length];
            iArr[UpgradeClientTypeEnum.CLIENT_TYPE_SKY.ordinal()] = 1;
            $EnumSwitchMapping$0 = iArr;
        }
    }

    @Metadata(mv = {1, 5, 1}, bv = {}, k = 3, d1 = {"��\n\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n��\u0010\u0002\u001a\u00020\u0001*\u00020��H\u008a@"}, d2 = {"Lkotlinx/coroutines/CoroutineScope;", "", "<anonymous>"})
    @DebugMetadata(f = "OTAUpgradeManger.kt", l = {450, 452}, i = {}, s = {}, n = {}, m = "invokeSuspend", c = "com.autel.drone.sdk.vmodelx.manager.OTAUpgradeManger$checkProducts$1")
    /* renamed from: com.autel.drone.sdk.vmodelx.manager.OTAUpgradeManger$checkProducts$1, reason: invalid class name and case insensitive filesystem */
    /* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/vmodelx/manager/OTAUpgradeManger$checkProducts$1.class */
    public static final class C00341 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public int label;
        public final /* synthetic */ String $pkg_ver;
        public final /* synthetic */ String $product_model;
        public final /* synthetic */ String $product_sn;

        @Metadata(mv = {1, 5, 1}, bv = {}, k = 3, d1 = {"��\n\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n��\u0010\u0002\u001a\u00020\u0001*\u00020��H\u008a@"}, d2 = {"Lkotlinx/coroutines/CoroutineScope;", "", "<anonymous>"})
        @DebugMetadata(f = "OTAUpgradeManger.kt", l = {}, i = {}, s = {}, n = {}, m = "invokeSuspend", c = "com.autel.drone.sdk.vmodelx.manager.OTAUpgradeManger$checkProducts$1$1")
        /* renamed from: com.autel.drone.sdk.vmodelx.manager.OTAUpgradeManger$checkProducts$1$1, reason: invalid class name and collision with other inner class name */
        /* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/vmodelx/manager/OTAUpgradeManger$checkProducts$1$1.class */
        public static final class C00031 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
            public int label;
            public final /* synthetic */ String $droneVersion;
            public final /* synthetic */ String $pkg_ver;
            public final /* synthetic */ String $product_model;
            public final /* synthetic */ String $product_sn;
            public final /* synthetic */ OTAUpgradeManger this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C00031(String str, String str2, String str3, String str4, OTAUpgradeManger oTAUpgradeManger, Continuation<? super C00031> continuation) {
                super(2, continuation);
                this.$droneVersion = str;
                this.$pkg_ver = str2;
                this.$product_model = str3;
                this.$product_sn = str4;
                this.this$0 = oTAUpgradeManger;
            }

            @Nullable
            public final Object invokeSuspend(@NotNull Object obj) {
                List<CheckProductRequestBean> listListOf;
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                CheckProsRequestBean checkProsRequestBean = new CheckProsRequestBean();
                String str = this.$droneVersion;
                if (str == null || str.length() == 0) {
                    listListOf = CollectionsKt.listOf(new CheckProductRequestBean(this.$pkg_ver, this.$product_model, this.$product_sn));
                } else {
                    CheckProductRequestBean checkProductRequestBean = new CheckProductRequestBean(this.$pkg_ver, this.$product_model, this.$product_sn);
                    AtomicReference<String> mDroneSN = this.this$0.getMDroneSN();
                    if (TextUtils.isEmpty(this.this$0.getMDroneSN().get())) {
                        mDroneSN.set(IStorage.DefaultImpls.getStringValue$default(SDKStorage.INSTANCE, MmkvConstants.DRONE_SN_REGISTERED, null, 2, null));
                    }
                    listListOf = CollectionsKt.listOf(new CheckProductRequestBean[]{checkProductRequestBean, new CheckProductRequestBean(this.this$0.getMDroneVersion().get(), this.this$0.getMDroneType(), mDroneSN.get())});
                }
                checkProsRequestBean.setProds(listListOf);
                this.this$0.checkProducts(checkProsRequestBean);
                return Unit.INSTANCE;
            }

            @NotNull
            public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
                return new C00031(this.$droneVersion, this.$pkg_ver, this.$product_model, this.$product_sn, this.this$0, continuation);
            }

            @Nullable
            public final Object invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
                return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C00341(String str, String str2, String str3, Continuation<? super C00341> continuation) {
            super(2, continuation);
            this.$pkg_ver = str;
            this.$product_model = str2;
            this.$product_sn = str3;
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                OTAUpgradeManger oTAUpgradeManger = OTAUpgradeManger.this;
                this.label = 1;
                Object objWaitDroneVersion = oTAUpgradeManger.waitDroneVersion(this);
                obj = objWaitDroneVersion;
                if (objWaitDroneVersion == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    if (i != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                    return Unit.INSTANCE;
                }
                ResultKt.throwOnFailure(obj);
            }
            String str = (String) obj;
            MainCoroutineDispatcher main = Dispatchers.getMain();
            C00031 c00031 = new C00031(str, this.$pkg_ver, this.$product_model, this.$product_sn, OTAUpgradeManger.this, null);
            this.label = 2;
            if (BuildersKt.withContext(main, c00031, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
            return Unit.INSTANCE;
        }

        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return OTAUpgradeManger.this.new C00341(this.$pkg_ver, this.$product_model, this.$product_sn, continuation);
        }

        @Nullable
        public final Object invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
            return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Metadata(mv = {1, 5, 1}, bv = {}, k = 3, d1 = {"��\n\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n��\u0010\u0002\u001a\u00020\u0001*\u00020��H\u008a@"}, d2 = {"Lkotlinx/coroutines/CoroutineScope;", "", "<anonymous>"})
    @DebugMetadata(f = "OTAUpgradeManger.kt", l = {}, i = {}, s = {}, n = {}, m = "invokeSuspend", c = "com.autel.drone.sdk.vmodelx.manager.OTAUpgradeManger$notifyUpdateAvailable$1")
    /* renamed from: com.autel.drone.sdk.vmodelx.manager.OTAUpgradeManger$notifyUpdateAvailable$1, reason: invalid class name and case insensitive filesystem */
    /* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/vmodelx/manager/OTAUpgradeManger$notifyUpdateAvailable$1.class */
    public static final class C00381 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public int label;

        public C00381(Continuation<? super C00381> continuation) {
            super(2, continuation);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            OTAUpgradeManger.this.getMutableNewOTAVersion().setValue(Boxing.boxBoolean(true));
            return Unit.INSTANCE;
        }

        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return OTAUpgradeManger.this.new C00381(continuation);
        }

        @Nullable
        public final Object invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
            return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Metadata(mv = {1, 5, 1}, bv = {}, k = 3, d1 = {"��\n\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n��\u0010\u0002\u001a\u00020\u0001*\u00020��H\u008a@"}, d2 = {"Lkotlinx/coroutines/CoroutineScope;", "", "<anonymous>"})
    @DebugMetadata(f = "OTAUpgradeManger.kt", l = {}, i = {}, s = {}, n = {}, m = "invokeSuspend", c = "com.autel.drone.sdk.vmodelx.manager.OTAUpgradeManger$notifyUpdateNotAvailable$1")
    /* renamed from: com.autel.drone.sdk.vmodelx.manager.OTAUpgradeManger$notifyUpdateNotAvailable$1, reason: invalid class name and case insensitive filesystem */
    /* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/vmodelx/manager/OTAUpgradeManger$notifyUpdateNotAvailable$1.class */
    public static final class C00391 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public int label;

        public C00391(Continuation<? super C00391> continuation) {
            super(2, continuation);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            OTAUpgradeManger.this.getMutableNewOTAVersion().setValue(Boxing.boxBoolean(false));
            return Unit.INSTANCE;
        }

        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return OTAUpgradeManger.this.new C00391(continuation);
        }

        @Nullable
        public final Object invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
            return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Metadata(mv = {1, 5, 1}, bv = {}, k = 3, d1 = {"��\n\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n��\u0010\u0002\u001a\u00020\u0001*\u00020��H\u008a@"}, d2 = {"Lkotlinx/coroutines/CoroutineScope;", "", "<anonymous>"})
    @DebugMetadata(f = "OTAUpgradeManger.kt", l = {}, i = {}, s = {}, n = {}, m = "invokeSuspend", c = "com.autel.drone.sdk.vmodelx.manager.OTAUpgradeManger$observeDroneVersion$1")
    /* renamed from: com.autel.drone.sdk.vmodelx.manager.OTAUpgradeManger$observeDroneVersion$1, reason: invalid class name and case insensitive filesystem */
    /* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/vmodelx/manager/OTAUpgradeManger$observeDroneVersion$1.class */
    public static final class C00401 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public int label;
        public final /* synthetic */ Observer<String> $observer;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C00401(Observer<String> observer, Continuation<? super C00401> continuation) {
            super(2, continuation);
            this.$observer = observer;
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            OTAUpgradeManger.this.mDroneVersionLiveData.observeForever(this.$observer);
            return Unit.INSTANCE;
        }

        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return OTAUpgradeManger.this.new C00401(this.$observer, continuation);
        }

        @Nullable
        public final Object invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
            return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Metadata(mv = {1, 5, 1}, bv = {}, k = 3, d1 = {"��\n\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n��\u0010\u0002\u001a\u00020\u0001*\u00020��H\u008a@"}, d2 = {"Lkotlinx/coroutines/CoroutineScope;", "", "<anonymous>"})
    @DebugMetadata(f = "OTAUpgradeManger.kt", l = {}, i = {}, s = {}, n = {}, m = "invokeSuspend", c = "com.autel.drone.sdk.vmodelx.manager.OTAUpgradeManger$removeObserver$1")
    /* renamed from: com.autel.drone.sdk.vmodelx.manager.OTAUpgradeManger$removeObserver$1, reason: invalid class name and case insensitive filesystem */
    /* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/vmodelx/manager/OTAUpgradeManger$removeObserver$1.class */
    public static final class C00431 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public int label;
        public final /* synthetic */ Observer<String> $observer;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C00431(Observer<String> observer, Continuation<? super C00431> continuation) {
            super(2, continuation);
            this.$observer = observer;
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            OTAUpgradeManger.this.mDroneVersionLiveData.removeObserver(this.$observer);
            return Unit.INSTANCE;
        }

        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return OTAUpgradeManger.this.new C00431(this.$observer, continuation);
        }

        @Nullable
        public final Object invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
            return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    private OTAUpgradeManger() {
        this.mutableMap = new ObservableMap<>(null, 1, null);
        this.mutableAppMap = new ObservableMap<>(null, 1, null);
        this.mTFCardMutableMap = new ObservableMap<>(null, 1, null);
        this.mutableNewOTAVersion = new MutableLiveData<>();
        this.mutableNewAppVersion = new MutableLiveData<>();
        this.productInfoMap = new LinkedHashMap();
        this.isFirmwareDialogShowing = new MutableLiveData<>();
        this.isAppDialogShowing = new MutableLiveData<>();
        this.mDroneVersion = new AtomicReference<>(null);
        this.mDroneSN = new AtomicReference<>(null);
        this.mRemoteVersion = new AtomicReference<>(null);
        this.mRemoteSN = new AtomicReference<>(null);
        this.mSkyUpgradeManger = new UpgradeManger().init(UpgradeClientTypeEnum.CLIENT_TYPE_SKY);
        this.mGndUpgradeManger = new UpgradeManger().init(UpgradeClientTypeEnum.CLIENT_TYPE_GND);
        this.mDroneVersionLiveData = new MutableLiveData<>();
        this.mAppType = "Enterprise";
        this.mDroneType = "ModelX";
        this.mRemoteType = "RC79";
        this.RETRY_MAX_COUNTS = 5;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void observeDroneVersion(Observer<String> observer) {
        BuildersKt.launch$default(GlobalScope.INSTANCE, Dispatchers.getMain(), (CoroutineStart) null, new C00401(observer, null), 2, (Object) null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void removeObserver(Observer<String> observer) {
        BuildersKt.launch$default(GlobalScope.INSTANCE, Dispatchers.getMain(), (CoroutineStart) null, new C00431(observer, null), 2, (Object) null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void checkProducts(String str, String str2, String str3) {
        if (DeviceManager.Companion.getDeviceManager().isConnected()) {
            BuildersKt.launch$default(GlobalScope.INSTANCE, (CoroutineContext) null, (CoroutineStart) null, new C00341(str, str2, str3, null), 3, (Object) null);
        } else {
            checkProduct(str, str2, str3);
        }
    }

    public /* synthetic */ OTAUpgradeManger(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    @NotNull
    public final ObservableMap<String, CheckResponseBean.Data> getMutableMap() {
        return this.mutableMap;
    }

    @NotNull
    public final ObservableMap<String, CheckResponseBean.Data> getMutableAppMap() {
        return this.mutableAppMap;
    }

    @NotNull
    public final ObservableMap<String, CheckResponseBean.Data> getMTFCardMutableMap() {
        return this.mTFCardMutableMap;
    }

    public final void setMTFCardMutableMap(@NotNull ObservableMap<String, CheckResponseBean.Data> observableMap) {
        Intrinsics.checkNotNullParameter(observableMap, "<set-?>");
        this.mTFCardMutableMap = observableMap;
    }

    @NotNull
    public final MutableLiveData<Boolean> getMutableNewOTAVersion() {
        return this.mutableNewOTAVersion;
    }

    @NotNull
    public final MutableLiveData<Boolean> getMutableNewAppVersion() {
        return this.mutableNewAppVersion;
    }

    @NotNull
    public final Map<String, RegisterProductBean> getProductInfoMap() {
        return this.productInfoMap;
    }

    public final void setProductInfoMap(@NotNull Map<String, RegisterProductBean> map) {
        Intrinsics.checkNotNullParameter(map, "<set-?>");
        this.productInfoMap = map;
    }

    @NotNull
    public final MutableLiveData<Boolean> isFirmwareDialogShowing() {
        return this.isFirmwareDialogShowing;
    }

    public final void setFirmwareDialogShowing(@NotNull MutableLiveData<Boolean> mutableLiveData) {
        Intrinsics.checkNotNullParameter(mutableLiveData, "<set-?>");
        this.isFirmwareDialogShowing = mutableLiveData;
    }

    @NotNull
    public final MutableLiveData<Boolean> isAppDialogShowing() {
        return this.isAppDialogShowing;
    }

    public final void setAppDialogShowing(@NotNull MutableLiveData<Boolean> mutableLiveData) {
        Intrinsics.checkNotNullParameter(mutableLiveData, "<set-?>");
        this.isAppDialogShowing = mutableLiveData;
    }

    public final boolean isInUpgrade() {
        return this.isInUpgrade;
    }

    public final void setInUpgrade(boolean z) {
        this.isInUpgrade = z;
    }

    @NotNull
    public final AtomicReference<String> getMDroneVersion() {
        return this.mDroneVersion;
    }

    public final void setMDroneVersion(@NotNull AtomicReference<String> atomicReference) {
        Intrinsics.checkNotNullParameter(atomicReference, "<set-?>");
        this.mDroneVersion = atomicReference;
    }

    @NotNull
    public final AtomicReference<String> getMDroneSN() {
        return this.mDroneSN;
    }

    public final void setMDroneSN(@NotNull AtomicReference<String> atomicReference) {
        Intrinsics.checkNotNullParameter(atomicReference, "<set-?>");
        this.mDroneSN = atomicReference;
    }

    @NotNull
    public final AtomicReference<String> getMRemoteVersion() {
        return this.mRemoteVersion;
    }

    public final void setMRemoteVersion(@NotNull AtomicReference<String> atomicReference) {
        Intrinsics.checkNotNullParameter(atomicReference, "<set-?>");
        this.mRemoteVersion = atomicReference;
    }

    @NotNull
    public final AtomicReference<String> getMRemoteSN() {
        return this.mRemoteSN;
    }

    public final void setMRemoteSN(@NotNull AtomicReference<String> atomicReference) {
        Intrinsics.checkNotNullParameter(atomicReference, "<set-?>");
        this.mRemoteSN = atomicReference;
    }

    @NotNull
    public final UpgradeManger getMSkyUpgradeManger() {
        return this.mSkyUpgradeManger;
    }

    public final void setMSkyUpgradeManger(@NotNull UpgradeManger upgradeManger) {
        Intrinsics.checkNotNullParameter(upgradeManger, "<set-?>");
        this.mSkyUpgradeManger = upgradeManger;
    }

    @NotNull
    public final UpgradeManger getMGndUpgradeManger() {
        return this.mGndUpgradeManger;
    }

    public final void setMGndUpgradeManger(@NotNull UpgradeManger upgradeManger) {
        Intrinsics.checkNotNullParameter(upgradeManger, "<set-?>");
        this.mGndUpgradeManger = upgradeManger;
    }

    @NotNull
    public final String getMAppType() {
        return this.mAppType;
    }

    public final void setMAppType(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.mAppType = str;
    }

    @NotNull
    public final String getMDroneType() {
        return this.mDroneType;
    }

    public final void setMDroneType(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.mDroneType = str;
    }

    @NotNull
    public final String getMRemoteType() {
        return this.mRemoteType;
    }

    public final void setMRemoteType(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.mRemoteType = str;
    }

    public final boolean getHasShowOTAUpdate() {
        return this.hasShowOTAUpdate;
    }

    public final void setHasShowOTAUpdate(boolean z) {
        this.hasShowOTAUpdate = z;
    }

    public final boolean getHasShowAppUpdate() {
        return this.hasShowAppUpdate;
    }

    public final void setHasShowAppUpdate(boolean z) {
        this.hasShowAppUpdate = z;
    }

    public final boolean getHasShowResetUpdate() {
        return this.hasShowResetUpdate;
    }

    public final void setHasShowResetUpdate(boolean z) {
        this.hasShowResetUpdate = z;
    }

    public final void initProductType(@NotNull String str, @NotNull String str2, @NotNull String str3) {
        Intrinsics.checkNotNullParameter(str, "appType");
        Intrinsics.checkNotNullParameter(str2, "droneType");
        Intrinsics.checkNotNullParameter(str3, "remoteType");
        this.mAppType = str;
        this.mDroneType = str2;
        this.mRemoteType = str3;
    }

    @NotNull
    public final UpgradeManger getUpgradeManger(@NotNull UpgradeClientTypeEnum upgradeClientTypeEnum) {
        Intrinsics.checkNotNullParameter(upgradeClientTypeEnum, "clientType");
        return WhenMappings.$EnumSwitchMapping$0[upgradeClientTypeEnum.ordinal()] == 1 ? this.mSkyUpgradeManger : this.mGndUpgradeManger;
    }

    public final void detectRemoteVersionInfo() {
        OtaNetApiUtil.baseURL = null;
        IAutelRemoteDevice firstRemoteDevice = DeviceManager.Companion.getDeviceManager().getFirstRemoteDevice();
        IKeyManager keyManager = firstRemoteDevice == null ? null : firstRemoteDevice.getKeyManager();
        IKeyManager iKeyManager = keyManager;
        SDKLog.i("SystemUpgrade", "detectRemoteVersionInfo remoteKeyManager....." + iKeyManager);
        if (iKeyManager == null) {
            return;
        }
        AutelKey.ActionKey actionKeyCreateKey = KeyTools.createKey((AutelActionKeyInfo) RemoteControllerKey.INSTANCE.getKeyRcDeviceInfo());
        Intrinsics.checkNotNullExpressionValue(actionKeyCreateKey, "createKey(RemoteControllerKey.KeyRcDeviceInfo)");
        IKeyManager.DefaultImpls.performAction$default(keyManager, actionKeyCreateKey, null, new CommonCallbacks.CompletionCallbackWithParam<List<? extends DroneVersionItemBean>>() { // from class: com.autel.drone.sdk.vmodelx.manager.OTAUpgradeManger.detectRemoteVersionInfo.1

            @Metadata(mv = {1, 5, 1}, k = 3, xi = 48)
            /* renamed from: com.autel.drone.sdk.vmodelx.manager.OTAUpgradeManger$detectRemoteVersionInfo$1$WhenMappings */
            /* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/vmodelx/manager/OTAUpgradeManger$detectRemoteVersionInfo$1$WhenMappings.class */
            public /* synthetic */ class WhenMappings {
                public static final /* synthetic */ int[] $EnumSwitchMapping$0;

                static {
                    int[] iArr = new int[DroneComponentEnum.values().length];
                    iArr[DroneComponentEnum.COMPONENT_SYS_MANAGER_RC.ordinal()] = 1;
                    $EnumSwitchMapping$0 = iArr;
                }
            }

            /* renamed from: onSuccess, reason: avoid collision after fix types in other method */
            public void onSuccess2(@Nullable List<DroneVersionItemBean> list) {
                if (list == null) {
                    return;
                }
                OTAUpgradeManger oTAUpgradeManger = OTAUpgradeManger.this;
                for (DroneVersionItemBean droneVersionItemBean : list) {
                    if (WhenMappings.$EnumSwitchMapping$0[droneVersionItemBean.getComponentType().ordinal()] == 1) {
                        String strValueOf = String.valueOf(droneVersionItemBean.getSoftwareVersion());
                        String strValueOf2 = String.valueOf(droneVersionItemBean.getComponentSN());
                        oTAUpgradeManger.getMRemoteVersion().set(strValueOf);
                        oTAUpgradeManger.getMRemoteSN().set(strValueOf2);
                        String strComponentModel = droneVersionItemBean.getStrComponentModel();
                        if (strComponentModel != null) {
                            oTAUpgradeManger.setMRemoteType(strComponentModel);
                        }
                        SDKLog.i("SystemUpgrade", "detectRemoteVersionInfo SYS_MANAGER_660_RC version....." + strValueOf);
                        SDKLog.i("SystemUpgrade", "detectRemoteVersionInfo mRemoteType.... " + oTAUpgradeManger.getMRemoteType());
                    }
                }
            }

            @Override // com.autel.drone.sdk.vmodelx.manager.keyvalue.callback.CommonCallbacks.CompletionCallbackWithParam
            public void onFailure(@NotNull IAutelCode iAutelCode, @Nullable String str) {
                Intrinsics.checkNotNullParameter(iAutelCode, "error");
                SDKLog.i("SystemUpgrade", "detectRemoteVersionInfo softwareVersion....." + str);
            }

            @Override // com.autel.drone.sdk.vmodelx.manager.keyvalue.callback.CommonCallbacks.CompletionCallbackWithParam
            public /* bridge */ /* synthetic */ void onSuccess(List<? extends DroneVersionItemBean> list) {
                onSuccess2((List<DroneVersionItemBean>) list);
            }
        }, 2, null);
    }

    public final void updateDroneVersion(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "version");
        this.mDroneVersion.set(str);
        this.mDroneVersionLiveData.postValue(str);
    }

    public final void detectRemoteUpdateInfo() {
        String str;
        OtaNetApiUtil.baseURL = null;
        IAutelRemoteDevice firstRemoteDevice = DeviceManager.Companion.getDeviceManager().getFirstRemoteDevice();
        IKeyManager keyManager = firstRemoteDevice == null ? null : firstRemoteDevice.getKeyManager();
        SDKLog.i("SystemUpgrade", "detectRemoteUpdateInfo remoteKeyManager....." + keyManager);
        this.mutableMap.clear();
        Companion companion = Companion;
        String str2 = companion.getInstance().mRemoteVersion.get();
        if (str2 == null || str2.length() == 0) {
            if (keyManager == null) {
                return;
            }
            AutelKey.ActionKey actionKeyCreateKey = KeyTools.createKey((AutelActionKeyInfo) RemoteControllerKey.INSTANCE.getKeyRcDeviceInfo());
            Intrinsics.checkNotNullExpressionValue(actionKeyCreateKey, "createKey(RemoteControllerKey.KeyRcDeviceInfo)");
            IKeyManager.DefaultImpls.performAction$default(keyManager, actionKeyCreateKey, null, new CommonCallbacks.CompletionCallbackWithParam<List<? extends DroneVersionItemBean>>() { // from class: com.autel.drone.sdk.vmodelx.manager.OTAUpgradeManger.detectRemoteUpdateInfo.1

                @Metadata(mv = {1, 5, 1}, k = 3, xi = 48)
                /* renamed from: com.autel.drone.sdk.vmodelx.manager.OTAUpgradeManger$detectRemoteUpdateInfo$1$WhenMappings */
                /* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/vmodelx/manager/OTAUpgradeManger$detectRemoteUpdateInfo$1$WhenMappings.class */
                public /* synthetic */ class WhenMappings {
                    public static final /* synthetic */ int[] $EnumSwitchMapping$0;

                    static {
                        int[] iArr = new int[DroneComponentEnum.values().length];
                        iArr[DroneComponentEnum.COMPONENT_SYS_MANAGER_RC.ordinal()] = 1;
                        $EnumSwitchMapping$0 = iArr;
                    }
                }

                /* renamed from: onSuccess, reason: avoid collision after fix types in other method */
                public void onSuccess2(@Nullable List<DroneVersionItemBean> list) {
                    SDKLog.i("SystemUpgrade", "droneVersionItemList is " + list);
                    if (list == null || list.isEmpty()) {
                        OTAUpgradeManger.this.notifyUpdateNotAvailable();
                        return;
                    }
                    boolean z = false;
                    OTAUpgradeManger oTAUpgradeManger = OTAUpgradeManger.this;
                    for (DroneVersionItemBean droneVersionItemBean : list) {
                        if (WhenMappings.$EnumSwitchMapping$0[droneVersionItemBean.getComponentType().ordinal()] == 1) {
                            String strValueOf = String.valueOf(droneVersionItemBean.getSoftwareVersion());
                            String strValueOf2 = String.valueOf(droneVersionItemBean.getComponentSN());
                            oTAUpgradeManger.getMRemoteVersion().set(strValueOf);
                            oTAUpgradeManger.getMRemoteSN().set(strValueOf2);
                            String strComponentModel = droneVersionItemBean.getStrComponentModel();
                            if (strComponentModel != null) {
                                oTAUpgradeManger.setMRemoteType(strComponentModel);
                            }
                            SDKLog.i("SystemUpgrade", "SYS_MANAGER_660_RC version....." + strValueOf);
                            SDKLog.i("SystemUpgrade", "componentSN....." + strValueOf2);
                            SDKLog.i("SystemUpgrade", "detectRemoteUpdateInfo mRemoteType.... " + oTAUpgradeManger.getMRemoteType());
                            if (TextUtils.isEmpty(strValueOf2)) {
                                oTAUpgradeManger.registerProducts(strValueOf, oTAUpgradeManger.getMRemoteType(), "46464646");
                            } else {
                                oTAUpgradeManger.registerProducts(strValueOf, oTAUpgradeManger.getMRemoteType(), strValueOf2);
                            }
                            z = true;
                        }
                    }
                    if (z) {
                        return;
                    }
                    OTAUpgradeManger.this.notifyUpdateNotAvailable();
                }

                @Override // com.autel.drone.sdk.vmodelx.manager.keyvalue.callback.CommonCallbacks.CompletionCallbackWithParam
                public void onFailure(@NotNull IAutelCode iAutelCode, @Nullable String str3) {
                    Intrinsics.checkNotNullParameter(iAutelCode, "error");
                    SDKLog.i("SystemUpgrade", "softwareVersion....." + str3);
                    OTAUpgradeManger.this.notifyUpdateNotAvailable();
                }

                @Override // com.autel.drone.sdk.vmodelx.manager.keyvalue.callback.CommonCallbacks.CompletionCallbackWithParam
                public /* bridge */ /* synthetic */ void onSuccess(List<? extends DroneVersionItemBean> list) {
                    onSuccess2((List<DroneVersionItemBean>) list);
                }
            }, 2, null);
            return;
        }
        if (TextUtils.isEmpty(companion.getInstance().mRemoteSN.get())) {
            String str3 = companion.getInstance().mRemoteVersion.get();
            if (str3 == null) {
                return;
            }
            registerProducts(str3, getMRemoteType(), "46464646");
            return;
        }
        String str4 = companion.getInstance().mRemoteVersion.get();
        if (str4 == null || (str = companion.getInstance().getMRemoteSN().get()) == null) {
            return;
        }
        registerProducts(str4, getMRemoteType(), str);
    }

    /* JADX WARN: Removed duplicated region for block: B:4:0x001e  */
    /* JADX WARN: Type inference failed for: r3v2, types: [androidx.lifecycle.Observer, com.autel.drone.sdk.vmodelx.manager.OTAUpgradeManger$waitDroneVersion$2$observer$1] */
    @org.jetbrains.annotations.Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object waitDroneVersion(@org.jetbrains.annotations.NotNull kotlin.coroutines.Continuation<? super java.lang.String> r9) {
        /*
            r8 = this;
            r0 = r8
            r1 = r0
            java.util.concurrent.atomic.AtomicReference r1 = r1.getMDroneVersion()
            java.lang.String r1 = "waitDroneVersion mDroneVersion....." + r1
            java.lang.String r2 = "SystemUpgrade"
            r3 = r1; r1 = r2; r2 = r3; 
            com.autel.drone.sdk.log.SDKLog.i(r1, r2)
            java.util.concurrent.atomic.AtomicReference r0 = r0.getMDroneVersion()
            java.lang.Object r0 = r0.get()
            java.lang.String r0 = (java.lang.String) r0
            r1 = r0
            r10 = r1
            if (r0 != 0) goto L22
        L1e:
            r0 = 0
            goto L35
        L22:
            r0 = r10
            int r0 = r0.length()
            if (r0 <= 0) goto L2f
            r0 = 1
            goto L30
        L2f:
            r0 = 0
        L30:
            r1 = 1
            if (r0 != r1) goto L1e
            r0 = 1
        L35:
            if (r0 == 0) goto L40
            r0 = r8
            java.util.concurrent.atomic.AtomicReference r0 = r0.getMDroneVersion()
            java.lang.Object r0 = r0.get()
            return r0
        L40:
            kotlinx.coroutines.CancellableContinuationImpl r0 = new kotlinx.coroutines.CancellableContinuationImpl
            r1 = r0
            r2 = r1
            r10 = r2
            r2 = r8
            r3 = r10
            r4 = r3
            r5 = r9
            kotlin.coroutines.Continuation r5 = kotlin.coroutines.intrinsics.IntrinsicsKt.intercepted(r5)
            r6 = 1
            r4.<init>(r5, r6)
            r3.initCancellability()
            com.autel.drone.sdk.vmodelx.manager.OTAUpgradeManger$waitDroneVersion$2$observer$1 r3 = new com.autel.drone.sdk.vmodelx.manager.OTAUpgradeManger$waitDroneVersion$2$observer$1
            r4 = r3
            r5 = r4
            r11 = r5
            r5 = r10
            r6 = r8
            r4.<init>()
            access$observeDroneVersion(r2, r3)
            com.autel.drone.sdk.vmodelx.manager.OTAUpgradeManger$waitDroneVersion$2$1 r2 = new com.autel.drone.sdk.vmodelx.manager.OTAUpgradeManger$waitDroneVersion$2$1
            r3 = r2
            r4 = r8
            r5 = r11
            r3.<init>()
            r1.invokeOnCancellation(r2)
            java.lang.Object r0 = r0.getResult()
            r1 = r0
            r8 = r1
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            if (r0 != r1) goto L7f
            r0 = r9
            kotlin.coroutines.jvm.internal.DebugProbesKt.probeCoroutineSuspended(r0)
        L7f:
            r0 = r8
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.autel.drone.sdk.vmodelx.manager.OTAUpgradeManger.waitDroneVersion(kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final void detectAppUpdateInfo() {
        this.mutableAppMap.clear();
        this.mutableNewAppVersion.setValue(Boolean.FALSE);
        checkApp(new CommonCallbacks.CompletionCallbackWithParam<CheckResponseBean>() { // from class: com.autel.drone.sdk.vmodelx.manager.OTAUpgradeManger.detectAppUpdateInfo.1
            @Override // com.autel.drone.sdk.vmodelx.manager.keyvalue.callback.CommonCallbacks.CompletionCallbackWithParam
            public void onFailure(@NotNull IAutelCode iAutelCode, @Nullable String str) {
                Intrinsics.checkNotNullParameter(iAutelCode, "error");
                SDKLog.e("SystemUpgrade", "[detectAppUpdateInfo][checkApp][code]" + iAutelCode.getCode() + "[errorMsg]" + str);
                OTAUpgradeManger.this.detectRemoteUpdateInfo();
            }

            @Override // com.autel.drone.sdk.vmodelx.manager.keyvalue.callback.CommonCallbacks.CompletionCallbackWithParam
            public void onSuccess(@Nullable CheckResponseBean checkResponseBean) {
                CheckResponseBean.Data data;
                SDKLog.i("SystemUpgrade", "[detectAppUpdateInfo][checkApp][data]" + ((checkResponseBean == null || (data = checkResponseBean.getData()) == null) ? null : Boolean.valueOf(data.isNeed_upgrade())));
                BuildersKt.launch$default(GlobalScope.INSTANCE, Dispatchers.getMain(), (CoroutineStart) null, new OTAUpgradeManger$detectAppUpdateInfo$1$onSuccess$1(checkResponseBean, OTAUpgradeManger.this, null), 2, (Object) null);
            }
        });
    }

    @Override // com.autel.drone.sdk.vmodelx.interfaces.IOTAUpgradeManager
    public void registerProduct(@NotNull final String str, @NotNull final String str2, @NotNull final String str3, final boolean z) {
        Intrinsics.checkNotNullParameter(str, "pkg_ver");
        Intrinsics.checkNotNullParameter(str2, "product_model");
        Intrinsics.checkNotNullParameter(str3, "product_sn");
        Context sContext = SDKManager.Companion.get().getSContext();
        if (!OtaNetApiUtil.getInstance().isNetworkConnected(sContext)) {
            SDKLog.e("SystemUpgrade", "[OTAUpgradeManger][registerProduct][isNetworkConnected] false ");
            notifyUpdateNotAvailable();
        } else if (sContext != null) {
            final Ref.ObjectRef objectRef = new Ref.ObjectRef();
            RegisterProductBean registerProductBean = new RegisterProductBean(OtaNetApiUtil.getInstance().getIMEIDeviceId(sContext), OtaNetApiUtil.getInstance().packageName(sContext), str, str2, str3, OtaNetApiUtil.getInstance().packageCode(sContext));
            objectRef.element = registerProductBean;
            this.productInfoMap.put(str2, registerProductBean);
            OtaNetApiUtil.getInstance().registerProduct((RegisterProductBean) objectRef.element, new CommonCallbacks.CompletionCallbackWithParam<ResultBean>() { // from class: com.autel.drone.sdk.vmodelx.manager.OTAUpgradeManger.registerProduct.1
                @Override // com.autel.drone.sdk.vmodelx.manager.keyvalue.callback.CommonCallbacks.CompletionCallbackWithParam
                public void onSuccess(@Nullable ResultBean resultBean) {
                    SDKLog.i("SystemUpgrade", "[OTAUpgradeManger][registerProduct][data]  " + ((RegisterProductBean) objectRef.element).getProduct_model() + (resultBean == null ? null : resultBean.getMsg()));
                    SDKLog.i("SystemUpgrade", "[OTAUpgradeManger][registerProduct][code]   " + ((RegisterProductBean) objectRef.element).getProduct_model() + (resultBean == null ? null : Integer.valueOf(resultBean.getCode())));
                    if (Intrinsics.areEqual(str2, this.getMDroneType())) {
                        SDKStorage.INSTANCE.setStringValue(MmkvConstants.DRONE_SN_REGISTERED, str3);
                    } else {
                        SDKStorage.INSTANCE.setStringValue(MmkvConstants.REMOTE_SN_REGISTERED, str3);
                    }
                    if (z) {
                        this.checkProduct(str, str2, str3);
                    }
                }

                @Override // com.autel.drone.sdk.vmodelx.manager.keyvalue.callback.CommonCallbacks.CompletionCallbackWithParam
                public void onFailure(@NotNull IAutelCode iAutelCode, @Nullable String str4) {
                    Intrinsics.checkNotNullParameter(iAutelCode, "error");
                    SDKLog.e("SystemUpgrade", "[OTAUpgradeManger][registerProduct][code]   " + ((RegisterProductBean) objectRef.element).getProduct_model() + "  code" + iAutelCode.getCode() + "[errorMsg]" + str4);
                    if (z) {
                        this.notifyUpdateNotAvailable();
                    }
                }
            }, this.RETRY_MAX_COUNTS);
        }
    }

    @Override // com.autel.drone.sdk.vmodelx.interfaces.IOTAUpgradeManager
    public void registerProducts(@NotNull final String str, @NotNull final String str2, @NotNull final String str3) {
        Intrinsics.checkNotNullParameter(str, "pkg_ver");
        Intrinsics.checkNotNullParameter(str2, "product_model");
        Intrinsics.checkNotNullParameter(str3, "product_sn");
        Context sContext = SDKManager.Companion.get().getSContext();
        if (!OtaNetApiUtil.getInstance().isNetworkConnected(sContext)) {
            SDKLog.e("SystemUpgrade", "[OTAUpgradeManger][registerProduct][isNetworkConnected] false ");
            notifyUpdateNotAvailable();
            return;
        }
        if (sContext != null) {
            final Ref.ObjectRef objectRef = new Ref.ObjectRef();
            RegisterProductBean registerProductBean = new RegisterProductBean(OtaNetApiUtil.getInstance().getIMEIDeviceId(sContext), OtaNetApiUtil.getInstance().packageName(sContext), str, str2, str3, OtaNetApiUtil.getInstance().packageCode(sContext));
            objectRef.element = registerProductBean;
            this.productInfoMap.put(str2, registerProductBean);
            SDKStorage sDKStorage = SDKStorage.INSTANCE;
            String stringValue = sDKStorage.getStringValue(MmkvConstants.REMOTE_SN_REGISTERED, "");
            if ((stringValue == null || stringValue.length() == 0) || !Intrinsics.areEqual(sDKStorage.getStringValue(MmkvConstants.REMOTE_SN_REGISTERED, ""), str3)) {
                OtaNetApiUtil.getInstance().registerProduct((RegisterProductBean) objectRef.element, new CommonCallbacks.CompletionCallbackWithParam<ResultBean>() { // from class: com.autel.drone.sdk.vmodelx.manager.OTAUpgradeManger.registerProducts.1
                    @Override // com.autel.drone.sdk.vmodelx.manager.keyvalue.callback.CommonCallbacks.CompletionCallbackWithParam
                    public void onSuccess(@Nullable ResultBean resultBean) {
                        SDKLog.i("SystemUpgrade", "[OTAUpgradeManger][registerProduct][data]  " + ((RegisterProductBean) objectRef.element).getProduct_model() + (resultBean == null ? null : resultBean.getMsg()));
                        SDKLog.i("SystemUpgrade", "[OTAUpgradeManger][registerProduct][code]   " + ((RegisterProductBean) objectRef.element).getProduct_model() + (resultBean == null ? null : Integer.valueOf(resultBean.getCode())));
                        SDKStorage.INSTANCE.setStringValue(MmkvConstants.REMOTE_SN_REGISTERED, str3);
                        this.checkProducts(str, str2, str3);
                    }

                    @Override // com.autel.drone.sdk.vmodelx.manager.keyvalue.callback.CommonCallbacks.CompletionCallbackWithParam
                    public void onFailure(@NotNull IAutelCode iAutelCode, @Nullable String str4) {
                        Intrinsics.checkNotNullParameter(iAutelCode, "error");
                        SDKLog.e("SystemUpgrade", "[OTAUpgradeManger][registerProduct][code]   " + ((RegisterProductBean) objectRef.element).getProduct_model() + "  code" + iAutelCode.getCode() + "[errorMsg]" + str4);
                        this.notifyUpdateNotAvailable();
                    }
                }, this.RETRY_MAX_COUNTS);
            } else {
                checkProducts(str, str2, str3);
            }
        }
    }

    @Override // com.autel.drone.sdk.vmodelx.interfaces.IOTAUpgradeManager
    public void checkProduct(@NotNull String str, @NotNull final String str2, @NotNull String str3) {
        Intrinsics.checkNotNullParameter(str, "pkg_ver");
        Intrinsics.checkNotNullParameter(str2, "product_model");
        Intrinsics.checkNotNullParameter(str3, "product_sn");
        OtaNetApiUtil.getInstance().checkProduct(new CheckProductRequestBean(str, str2, str3), new CommonCallbacks.CompletionCallbackWithParam<CheckResponseBean>() { // from class: com.autel.drone.sdk.vmodelx.manager.OTAUpgradeManger.checkProduct.1
            @Override // com.autel.drone.sdk.vmodelx.manager.keyvalue.callback.CommonCallbacks.CompletionCallbackWithParam
            public void onFailure(@NotNull IAutelCode iAutelCode, @Nullable String str4) {
                Intrinsics.checkNotNullParameter(iAutelCode, "error");
                SDKLog.e("SystemUpgrade", "[OTAUpgradeManger][checkProduct] " + str2 + iAutelCode.getCode() + "[errorMsg]" + str4);
                this.notifyUpdateNotAvailable();
            }

            @Override // com.autel.drone.sdk.vmodelx.manager.keyvalue.callback.CommonCallbacks.CompletionCallbackWithParam
            public void onSuccess(@Nullable CheckResponseBean checkResponseBean) {
                CheckResponseBean.Data data;
                CheckResponseBean.Data data2;
                SDKLog.i("SystemUpgrade", "[OTAUpgradeManger][[checkProduct]  " + str2 + URLDecoder.decode((checkResponseBean == null || (data = checkResponseBean.getData()) == null) ? null : data.getPkg_url()));
                if (checkResponseBean != null && (data2 = checkResponseBean.getData()) != null) {
                    String str4 = str2;
                    OTAUpgradeManger oTAUpgradeManger = this;
                    SDKLog.i("SystemUpgrade", "[OTAUpgradeManger][[checkProduct]  " + str4 + " isNeed_upgrade " + data2.isNeed_upgrade());
                    if (data2.isNeed_upgrade()) {
                        BuildersKt.launch$default(GlobalScope.INSTANCE, Dispatchers.getMain(), (CoroutineStart) null, new OTAUpgradeManger$checkProduct$1$onSuccess$1$1(oTAUpgradeManger, str4, data2, null), 2, (Object) null);
                    } else {
                        BuildersKt.launch$default(GlobalScope.INSTANCE, Dispatchers.getMain(), (CoroutineStart) null, new OTAUpgradeManger$checkProduct$1$onSuccess$1$2(oTAUpgradeManger, str4, null), 2, (Object) null);
                    }
                }
                if ((checkResponseBean == null || checkResponseBean.getData() == null) && this.getMutableMap().containsKey(str2)) {
                    this.getMutableMap().remove(str2);
                }
                BuildersKt.launch$default(GlobalScope.INSTANCE, Dispatchers.getMain(), (CoroutineStart) null, new OTAUpgradeManger$checkProduct$1$onSuccess$2(this, null), 2, (Object) null);
            }
        }, this.RETRY_MAX_COUNTS);
    }

    public final void checkProducts(@NotNull final CheckProsRequestBean checkProsRequestBean) {
        Intrinsics.checkNotNullParameter(checkProsRequestBean, "checkProsRequestBean");
        OtaNetApiUtil.getInstance().checkProducts(checkProsRequestBean, new CommonCallbacks.CompletionCallbackWithParam<CheckProResponsesBean>() { // from class: com.autel.drone.sdk.vmodelx.manager.OTAUpgradeManger.checkProducts.2
            @Override // com.autel.drone.sdk.vmodelx.manager.keyvalue.callback.CommonCallbacks.CompletionCallbackWithParam
            public void onFailure(@NotNull IAutelCode iAutelCode, @Nullable String str) {
                Intrinsics.checkNotNullParameter(iAutelCode, "error");
                SDKLog.e("SystemUpgrade", "[OTAUpgradeManger][checkProducts]" + iAutelCode.getCode() + "[errorMsg]" + str);
                OTAUpgradeManger.this.notifyUpdateNotAvailable();
            }

            /* JADX WARN: Removed duplicated region for block: B:34:0x010f  */
            @Override // com.autel.drone.sdk.vmodelx.manager.keyvalue.callback.CommonCallbacks.CompletionCallbackWithParam
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct code enable 'Show inconsistent code' option in preferences
            */
            public void onSuccess(@org.jetbrains.annotations.Nullable com.autel.drone.sdk.vmodelx.module.upgrade.bean.ota.CheckProResponsesBean r10) {
                /*
                    Method dump skipped, instructions count: 348
                    To view this dump change 'Code comments level' option to 'DEBUG'
                */
                throw new UnsupportedOperationException("Method not decompiled: com.autel.drone.sdk.vmodelx.manager.OTAUpgradeManger.AnonymousClass2.onSuccess(com.autel.drone.sdk.vmodelx.module.upgrade.bean.ota.CheckProResponsesBean):void");
            }
        }, this.RETRY_MAX_COUNTS);
    }

    @Override // com.autel.drone.sdk.vmodelx.interfaces.IOTAUpgradeManager
    public void checkApp(@NotNull CommonCallbacks.CompletionCallbackWithParam<CheckResponseBean> completionCallbackWithParam) {
        Intrinsics.checkNotNullParameter(completionCallbackWithParam, "callback");
        Context sContext = SDKManager.Companion.get().getSContext();
        OtaNetApiUtil.getInstance().checkApp(new CheckAppRequestBean(OtaNetApiUtil.getInstance().getIMEIDeviceId(sContext), OtaNetApiUtil.getInstance().packageName(sContext), OtaNetApiUtil.getInstance().packageCode(sContext)), completionCallbackWithParam, this.RETRY_MAX_COUNTS);
    }

    public final void notifyUpdateNotAvailable() {
        BuildersKt.launch$default(GlobalScope.INSTANCE, Dispatchers.getMain(), (CoroutineStart) null, new C00391(null), 2, (Object) null);
    }

    public final void notifyUpdateAvailable() {
        BuildersKt.launch$default(GlobalScope.INSTANCE, Dispatchers.getMain(), (CoroutineStart) null, new C00381(null), 2, (Object) null);
    }

    @NotNull
    public final S3DownloadInterceptor downloadFile(@NotNull String str, @NotNull String str2, @NotNull FileTransmitListener<File> fileTransmitListener) {
        Intrinsics.checkNotNullParameter(str, "url");
        Intrinsics.checkNotNullParameter(str2, "fileName");
        Intrinsics.checkNotNullParameter(fileTransmitListener, "downloadCallback");
        SDKLog.i("SystemUpgrade", "downloadFile  url" + str);
        SDKLog.i("SystemUpgrade", "downloadFile  fileName" + str2);
        SDKManager.Companion companion = SDKManager.Companion;
        SDKLog.i("SystemUpgrade", "downloadFile  MicroFtpUtil.getDroneFilePath " + MicroFtpUtil.getDroneFilePath(companion.get().getSContext(), str2));
        S3DownloadInterceptor s3DownloadInterceptorDownloadAutFileResumable = MicroFtpUtil.downloadAutFileResumable(str, MicroFtpUtil.getDroneFilePath(companion.get().getSContext(), str2), fileTransmitListener);
        Intrinsics.checkNotNullExpressionValue(s3DownloadInterceptorDownloadAutFileResumable, "downloadAutFileResumable…eName), downloadCallback)");
        return s3DownloadInterceptorDownloadAutFileResumable;
    }

    @NotNull
    public final S3DownloadInterceptor downloadAppFile(@NotNull String str, @NotNull String str2, @NotNull FileTransmitListener<File> fileTransmitListener) {
        Intrinsics.checkNotNullParameter(str, "url");
        Intrinsics.checkNotNullParameter(str2, "fileName");
        Intrinsics.checkNotNullParameter(fileTransmitListener, "downloadCallback");
        SDKLog.i("SystemUpgrade", "downloadAppFile  url" + str);
        SDKLog.i("SystemUpgrade", "downloadAppFile  fileName" + str2);
        SDKLog.i("SystemUpgrade", "downloadFile  MicroFtpUtil.getAppFilePath " + MicroFtpUtil.getAppFilePath(str2));
        S3DownloadInterceptor s3DownloadInterceptorDownloadAutFileResumable = MicroFtpUtil.downloadAutFileResumable(str, MicroFtpUtil.getAppFilePath(str2), fileTransmitListener);
        Intrinsics.checkNotNullExpressionValue(s3DownloadInterceptorDownloadAutFileResumable, "downloadAutFileResumable…eName), downloadCallback)");
        return s3DownloadInterceptorDownloadAutFileResumable;
    }
}
