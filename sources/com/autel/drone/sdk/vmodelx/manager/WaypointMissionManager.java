package com.autel.drone.sdk.vmodelx.manager;

import com.autel.base.proguard.q0;
import com.autel.base.proguard.w0;
import com.autel.drone.sdk.algor.AlgorithmManager;
import com.autel.drone.sdk.libbase.callback.CallbackWithParam;
import com.autel.drone.sdk.libbase.error.AutelStatusCode;
import com.autel.drone.sdk.libbase.error.IAutelCode;
import com.autel.drone.sdk.log.SDKLog;
import com.autel.drone.sdk.vmodelx.interfaces.IKeyManager;
import com.autel.drone.sdk.vmodelx.interfaces.IMissionManager;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.callback.CommonCallbacks;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.key.AirLinkKey;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.key.FlightMissionKey;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.key.base.AutelActionKeyInfo;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.key.base.AutelKey;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.key.base.KeyTools;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.alink.enums.HighSpeedEnum;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.mission.bean.MissionWaypointBreakRspBean;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.mission.bean.MissionWaypointGUIDBean;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.mission.bean.MissionWaypointStatusReportNtfyBean;
import com.autel.drone.sdk.vmodelx.module.fileservice.FileTransmissionListener;
import com.autel.drone.sdk.vmodelx.utils.MicroFtpUtil;
import com.autel.internal.mission.MissionInfoJNI;
import java.io.File;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv = {1, 5, 1}, k = 1, xi = 48, d1 = {"��h\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n��\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n��\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0006\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\u0005\u0018�� 02\u00020\u0001:\u00010B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0016\u0010\b\u001a\u00020\t2\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000bH\u0016J&\u0010\r\u001a\u00020\t2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u000f2\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00130\u0012H\u0016J&\u0010\u0014\u001a\u00020\t2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u000f2\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00130\u0012H\u0016J\b\u0010\u0015\u001a\u00020\tH\u0002J\u0016\u0010\u0016\u001a\u00020\t2\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00180\u0017H\u0016J\u0016\u0010\u0019\u001a\u00020\t2\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00180\u0017H\u0016J\u001e\u0010\u001a\u001a\u00020\t2\u0006\u0010\u001b\u001a\u00020\u001c2\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u001d0\u0017H\u0016J\u0016\u0010\u001e\u001a\u00020\t2\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000bH\u0016J\u001e\u0010\u001f\u001a\u00020\t2\u0006\u0010\u001b\u001a\u00020\u001c2\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00180\u0017H\u0016J\u0010\u0010 \u001a\u00020\t2\u0006\u0010!\u001a\u00020\"H\u0002J\u001e\u0010#\u001a\u00020\t2\u0006\u0010$\u001a\u00020\u001c2\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00180\u0017H\u0016J\u0016\u0010%\u001a\u00020\t2\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00180\u0017H\u0016J\u001e\u0010&\u001a\u00020\t2\u0006\u0010'\u001a\u00020\u000f2\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00130\u0012H\u0002J\u001e\u0010(\u001a\u00020\t2\u0006\u0010)\u001a\u00020*2\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020,0+H\u0016J\u001e\u0010-\u001a\u00020\t2\u0006\u0010.\u001a\u00020\u000f2\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00130\u0012H\u0016J\u001e\u0010/\u001a\u00020\t2\u0006\u0010)\u001a\u00020*2\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020,0+H\u0002R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\u0004¨\u00061"}, d2 = {"Lcom/autel/drone/sdk/vmodelx/manager/WaypointMissionManager;", "Lcom/autel/drone/sdk/vmodelx/interfaces/IMissionManager;", "keyManager", "Lcom/autel/drone/sdk/vmodelx/interfaces/IKeyManager;", "(Lcom/autel/drone/sdk/vmodelx/interfaces/IKeyManager;)V", "getKeyManager", "()Lcom/autel/drone/sdk/vmodelx/interfaces/IKeyManager;", "setKeyManager", "addWaypointMissionExecuteStateListener", "", "listener", "Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/callback/CommonCallbacks$KeyListener;", "Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/mission/bean/MissionWaypointStatusReportNtfyBean;", "downloadMissionAutFile", "sourcePath", "", "desPath", "callback", "Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/callback/CommonCallbacks$CompletionCallbackWithProgress;", "", "downloadMissionFile", "enterMission", "exitMission", "Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/callback/CommonCallbacks$CompletionCallbackWithParam;", "Ljava/lang/Void;", "pauseMission", "queryMissionBreakpointInfo", "param", "Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/mission/bean/MissionWaypointGUIDBean;", "Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/mission/bean/MissionWaypointBreakRspBean;", "removeWaypointMissionExecuteStateListener", "resumeMission", "setUploadSpeedMode", "highSpeed", "Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/alink/enums/HighSpeedEnum;", "startMission", "guid", "stopMission", "toUploadMissionFile", "missionFilePath", "uploadMissionFile", "missionInfo", "Lcom/autel/internal/mission/MissionInfoJNI;", "Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/callback/CommonCallbacks$CompletionCallbackWithProgressAndParam;", "", "uploadNestMission", "filePath", "writeToUploadMission", "Companion", "expose_release"})
/* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/vmodelx/manager/WaypointMissionManager.class */
public final class WaypointMissionManager implements IMissionManager {

    @NotNull
    public static final Companion Companion = new Companion(null);

    @NotNull
    private static final String TAG = "WaypointMissionManager-missionExe";

    @NotNull
    private IKeyManager keyManager;

    @Metadata(mv = {1, 5, 1}, k = 1, xi = 48, d1 = {"��\u0012\n\u0002\u0018\u0002\n\u0002\u0010��\n\u0002\b\u0002\n\u0002\u0010\u000e\n��\b\u0086\u0003\u0018��2\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n��¨\u0006\u0005"}, d2 = {"Lcom/autel/drone/sdk/vmodelx/manager/WaypointMissionManager$Companion;", "", "()V", "TAG", "", "expose_release"})
    /* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/vmodelx/manager/WaypointMissionManager$Companion.class */
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public WaypointMissionManager(@NotNull IKeyManager iKeyManager) {
        Intrinsics.checkNotNullParameter(iKeyManager, "keyManager");
        this.keyManager = iKeyManager;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void writeToUploadMission(final MissionInfoJNI missionInfoJNI, final CommonCallbacks.CompletionCallbackWithProgressAndParam<Long> completionCallbackWithProgressAndParam) {
        AlgorithmManager.getInstance().writeMissionFile(missionInfoJNI, new CallbackWithParam<String>() { // from class: com.autel.drone.sdk.vmodelx.manager.WaypointMissionManager.writeToUploadMission.1

            @Metadata(mv = {1, 5, 1}, k = 3, xi = 48)
            /* renamed from: com.autel.drone.sdk.vmodelx.manager.WaypointMissionManager$writeToUploadMission$1$WhenMappings */
            /* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/vmodelx/manager/WaypointMissionManager$writeToUploadMission$1$WhenMappings.class */
            public /* synthetic */ class WhenMappings {
                public static final /* synthetic */ int[] $EnumSwitchMapping$0;

                static {
                    int[] iArr = new int[AutelStatusCode.values().length];
                    iArr[AutelStatusCode.FILE_GEN_SUCCESS.ordinal()] = 1;
                    $EnumSwitchMapping$0 = iArr;
                }
            }

            @Override // com.autel.drone.sdk.libbase.callback.CallbackWithParam
            public void onResult(@NotNull IAutelCode iAutelCode, @Nullable String str) {
                Intrinsics.checkNotNullParameter(iAutelCode, "code");
                SDKLog.d(WaypointMissionManager.TAG, "uploadMissionFile-writeFile result = " + iAutelCode + ", " + str);
                AutelStatusCode autelStatusCode = (AutelStatusCode) iAutelCode;
                if (WhenMappings.$EnumSwitchMapping$0[autelStatusCode.ordinal()] != 1) {
                    WaypointMissionManager.this.setUploadSpeedMode(HighSpeedEnum.NORMAL);
                    CommonCallbacks.CompletionCallbackWithParam.DefaultImpls.onFailure$default(completionCallbackWithProgressAndParam, autelStatusCode, null, 2, null);
                    SDKLog.i(WaypointMissionManager.TAG, "uploadMissionFile-writeFile error: statusCode");
                    return;
                }
                if (str == null) {
                    WaypointMissionManager.this.setUploadSpeedMode(HighSpeedEnum.NORMAL);
                }
                if (str == null) {
                    return;
                }
                final CommonCallbacks.CompletionCallbackWithProgressAndParam<Long> completionCallbackWithProgressAndParam2 = completionCallbackWithProgressAndParam;
                final WaypointMissionManager waypointMissionManager = WaypointMissionManager.this;
                final MissionInfoJNI missionInfoJNI2 = missionInfoJNI;
                SDKLog.i(WaypointMissionManager.TAG, "uploadMissionFile-writeFile success, call to start upload");
                completionCallbackWithProgressAndParam2.onProgressUpdate(0.4d);
                waypointMissionManager.toUploadMissionFile(str, new CommonCallbacks.CompletionCallbackWithProgress<Double>() { // from class: com.autel.drone.sdk.vmodelx.manager.WaypointMissionManager$writeToUploadMission$1$onResult$1$1
                    public void onProgressUpdate(double d) {
                        CommonCallbacks.CompletionCallbackWithProgressAndParam<Long> completionCallbackWithProgressAndParam3;
                        if (d <= 0.4d || (completionCallbackWithProgressAndParam3 = completionCallbackWithProgressAndParam2) == null) {
                            return;
                        }
                        completionCallbackWithProgressAndParam3.onProgressUpdate(d);
                    }

                    @Override // com.autel.drone.sdk.vmodelx.manager.keyvalue.callback.CommonCallbacks.CompletionCallbackWithProgress
                    public void onSuccess() {
                        SDKLog.i("WaypointMissionManager-missionExe", "uploadMissionFile- uploadFile success.");
                        waypointMissionManager.setUploadSpeedMode(HighSpeedEnum.NORMAL);
                        CommonCallbacks.CompletionCallbackWithProgressAndParam<Long> completionCallbackWithProgressAndParam3 = completionCallbackWithProgressAndParam2;
                        if (completionCallbackWithProgressAndParam3 != null) {
                            completionCallbackWithProgressAndParam3.onProgressUpdate(1.0d);
                        }
                        completionCallbackWithProgressAndParam2.onSuccess(Long.valueOf(missionInfoJNI2.GUID));
                    }

                    @Override // com.autel.drone.sdk.vmodelx.manager.keyvalue.callback.CommonCallbacks.CompletionCallbackWithProgress
                    public void onFailure(@NotNull IAutelCode iAutelCode2) {
                        Intrinsics.checkNotNullParameter(iAutelCode2, "error");
                        SDKLog.e("WaypointMissionManager-missionExe", "uploadMissionFile-writeFile failed=" + iAutelCode2);
                        waypointMissionManager.setUploadSpeedMode(HighSpeedEnum.NORMAL);
                        CommonCallbacks.CompletionCallbackWithProgressAndParam<Long> completionCallbackWithProgressAndParam3 = completionCallbackWithProgressAndParam2;
                        if (completionCallbackWithProgressAndParam3 == null) {
                            return;
                        }
                        CommonCallbacks.CompletionCallbackWithParam.DefaultImpls.onFailure$default(completionCallbackWithProgressAndParam3, iAutelCode2, null, 2, null);
                    }

                    @Override // com.autel.drone.sdk.vmodelx.manager.keyvalue.callback.CommonCallbacks.CompletionCallbackWithProgress
                    public /* bridge */ /* synthetic */ void onProgressUpdate(Double d) {
                        onProgressUpdate(d.doubleValue());
                    }
                });
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setUploadSpeedMode(final HighSpeedEnum highSpeedEnum) {
        SDKLog.d(TAG, "setUploadSeedMode " + highSpeedEnum);
        AutelKey.ActionKey actionKeyCreateKey = KeyTools.createKey((AutelActionKeyInfo) AirLinkKey.INSTANCE.getKeyAirlinkControlHighSpeed());
        Intrinsics.checkNotNullExpressionValue(actionKeyCreateKey, "createKey(AirLinkKey.KeyAirlinkControlHighSpeed)");
        this.keyManager.performAction(actionKeyCreateKey, highSpeedEnum, new CommonCallbacks.CompletionCallbackWithParam<Void>() { // from class: com.autel.drone.sdk.vmodelx.manager.WaypointMissionManager.setUploadSpeedMode.1
            @Override // com.autel.drone.sdk.vmodelx.manager.keyvalue.callback.CommonCallbacks.CompletionCallbackWithParam
            public void onFailure(@NotNull IAutelCode iAutelCode, @Nullable String str) {
                Intrinsics.checkNotNullParameter(iAutelCode, "code");
                SDKLog.e(WaypointMissionManager.TAG, "setUploadSeedMode onFailure, " + str + ", " + iAutelCode + " highSpeed =" + highSpeedEnum);
            }

            @Override // com.autel.drone.sdk.vmodelx.manager.keyvalue.callback.CommonCallbacks.CompletionCallbackWithParam
            public void onSuccess(@Nullable Void r4) {
                SDKLog.i(WaypointMissionManager.TAG, "setUploadSeedMode success, highSpeed =" + highSpeedEnum);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void toUploadMissionFile(String str, final CommonCallbacks.CompletionCallbackWithProgress<Double> completionCallbackWithProgress) {
        setUploadSpeedMode(HighSpeedEnum.HIGH_UPLOAD);
        MicroFtpUtil.uploadMissionFile(new File(str), new FileTransmissionListener<String>() { // from class: com.autel.drone.sdk.vmodelx.manager.WaypointMissionManager.toUploadMissionFile.1
            @Override // com.autel.drone.sdk.vmodelx.module.fileservice.FileTransmissionListener
            public void onSuccess(@Nullable String str2) {
                completionCallbackWithProgress.onSuccess();
                q0.a aVar = q0.a.a;
                q0 q0Var = q0.a.b;
                w0 w0Var = w0.MISSION_PREPARING_UPLOAD_SUC;
                q0Var.getClass();
                Intrinsics.checkNotNullParameter(w0Var, "<set-?>");
                this.setUploadSpeedMode(HighSpeedEnum.NORMAL);
            }

            @Override // com.autel.drone.sdk.vmodelx.module.fileservice.FileTransmissionListener
            public void onProgress(long j, long j2) {
                completionCallbackWithProgress.onProgressUpdate(Double.valueOf(j / j2));
            }

            @Override // com.autel.drone.sdk.vmodelx.module.fileservice.FileTransmissionListener
            public void onFailed(@NotNull AutelStatusCode autelStatusCode) {
                Intrinsics.checkNotNullParameter(autelStatusCode, "code");
                this.setUploadSpeedMode(HighSpeedEnum.NORMAL);
                q0.a aVar = q0.a.a;
                q0 q0Var = q0.a.b;
                w0 w0Var = w0.MISSION_PREPARING_UPLOAD_FAILED;
                q0Var.getClass();
                Intrinsics.checkNotNullParameter(w0Var, "<set-?>");
                completionCallbackWithProgress.onFailure(autelStatusCode);
            }
        });
    }

    private final void enterMission() {
        SDKLog.i(TAG, "call enterMission.");
        AutelKey.ActionKey actionKeyCreateKey = KeyTools.createKey((AutelActionKeyInfo) FlightMissionKey.INSTANCE.getKeyEnter());
        Intrinsics.checkNotNullExpressionValue(actionKeyCreateKey, "createKey(FlightMissionKey.KeyEnter)");
        this.keyManager.performAction(actionKeyCreateKey, null, new CommonCallbacks.CompletionCallbackWithParam<Void>() { // from class: com.autel.drone.sdk.vmodelx.manager.WaypointMissionManager.enterMission.1
            @Override // com.autel.drone.sdk.vmodelx.manager.keyvalue.callback.CommonCallbacks.CompletionCallbackWithParam
            public void onSuccess(@Nullable Void r4) {
                SDKLog.i(WaypointMissionManager.TAG, "enterMission onSuccess.");
                q0.a aVar = q0.a.a;
                q0 q0Var = q0.a.b;
                w0 w0Var = w0.NEST_ENTER_MISSION_SUCCESS;
                q0Var.getClass();
                Intrinsics.checkNotNullParameter(w0Var, "<set-?>");
            }

            @Override // com.autel.drone.sdk.vmodelx.manager.keyvalue.callback.CommonCallbacks.CompletionCallbackWithParam
            public void onFailure(@NotNull IAutelCode iAutelCode, @Nullable String str) {
                Intrinsics.checkNotNullParameter(iAutelCode, "error");
                SDKLog.e(WaypointMissionManager.TAG, "enterMission onFailure. " + iAutelCode + ", " + str);
                q0.a aVar = q0.a.a;
                q0 q0Var = q0.a.b;
                w0 w0Var = w0.NEST_ENTER_MISSION_FAILED;
                q0Var.getClass();
                Intrinsics.checkNotNullParameter(w0Var, "<set-?>");
            }
        });
    }

    @NotNull
    public final IKeyManager getKeyManager() {
        return this.keyManager;
    }

    public final void setKeyManager(@NotNull IKeyManager iKeyManager) {
        Intrinsics.checkNotNullParameter(iKeyManager, "<set-?>");
        this.keyManager = iKeyManager;
    }

    @Override // com.autel.drone.sdk.vmodelx.interfaces.IMissionManager
    public void startMission(@NotNull MissionWaypointGUIDBean missionWaypointGUIDBean, @NotNull CommonCallbacks.CompletionCallbackWithParam<Void> completionCallbackWithParam) {
        Intrinsics.checkNotNullParameter(missionWaypointGUIDBean, "guid");
        Intrinsics.checkNotNullParameter(completionCallbackWithParam, "callback");
        AutelKey.ActionKey actionKeyCreateKey = KeyTools.createKey((AutelActionKeyInfo) FlightMissionKey.INSTANCE.getKeyStart());
        Intrinsics.checkNotNullExpressionValue(actionKeyCreateKey, "createKey(FlightMissionKey.KeyStart)");
        this.keyManager.performAction(actionKeyCreateKey, missionWaypointGUIDBean, completionCallbackWithParam);
    }

    @Override // com.autel.drone.sdk.vmodelx.interfaces.IMissionManager
    public void uploadMissionFile(@NotNull final MissionInfoJNI missionInfoJNI, @NotNull final CommonCallbacks.CompletionCallbackWithProgressAndParam<Long> completionCallbackWithProgressAndParam) {
        Intrinsics.checkNotNullParameter(missionInfoJNI, "missionInfo");
        Intrinsics.checkNotNullParameter(completionCallbackWithProgressAndParam, "callback");
        setUploadSpeedMode(HighSpeedEnum.HIGH_UPLOAD);
        completionCallbackWithProgressAndParam.onProgressUpdate(0.2d);
        enterMission();
        completionCallbackWithProgressAndParam.onProgressUpdate(0.3d);
        MicroFtpUtil.healthCheck(new CommonCallbacks.CompletionCallbackWithParam<String>() { // from class: com.autel.drone.sdk.vmodelx.manager.WaypointMissionManager.uploadMissionFile.1
            @Override // com.autel.drone.sdk.vmodelx.manager.keyvalue.callback.CommonCallbacks.CompletionCallbackWithParam
            public void onSuccess(@Nullable String str) {
                SDKLog.i(WaypointMissionManager.TAG, "Network check success");
                WaypointMissionManager.this.writeToUploadMission(missionInfoJNI, completionCallbackWithProgressAndParam);
            }

            @Override // com.autel.drone.sdk.vmodelx.manager.keyvalue.callback.CommonCallbacks.CompletionCallbackWithParam
            public void onFailure(@NotNull IAutelCode iAutelCode, @Nullable String str) {
                Intrinsics.checkNotNullParameter(iAutelCode, "error");
                SDKLog.e(WaypointMissionManager.TAG, "Network check error:" + iAutelCode + ", " + str);
                WaypointMissionManager.this.setUploadSpeedMode(HighSpeedEnum.NORMAL);
                CommonCallbacks.CompletionCallbackWithProgressAndParam<Long> completionCallbackWithProgressAndParam2 = completionCallbackWithProgressAndParam;
                if (completionCallbackWithProgressAndParam2 == null) {
                    return;
                }
                completionCallbackWithProgressAndParam2.onFailure(iAutelCode, str);
            }
        });
    }

    @Override // com.autel.drone.sdk.vmodelx.interfaces.IMissionManager
    public void uploadNestMission(@NotNull final String str, @NotNull final CommonCallbacks.CompletionCallbackWithProgress<Double> completionCallbackWithProgress) {
        Intrinsics.checkNotNullParameter(str, "filePath");
        Intrinsics.checkNotNullParameter(completionCallbackWithProgress, "callback");
        q0.a aVar = q0.a.a;
        q0 q0Var = q0.a.b;
        w0 w0Var = w0.MISSION_PREPARING_UPLOAD;
        q0Var.getClass();
        Intrinsics.checkNotNullParameter(w0Var, "<set-?>");
        completionCallbackWithProgress.onProgressUpdate(Double.valueOf(0.1d));
        enterMission();
        completionCallbackWithProgress.onProgressUpdate(Double.valueOf(0.2d));
        w0 w0Var2 = w0.UAV_AUTO_CHECKING;
        q0Var.getClass();
        Intrinsics.checkNotNullParameter(w0Var2, "<set-?>");
        MicroFtpUtil.healthCheck(new CommonCallbacks.CompletionCallbackWithParam<String>() { // from class: com.autel.drone.sdk.vmodelx.manager.WaypointMissionManager.uploadNestMission.1
            @Override // com.autel.drone.sdk.vmodelx.manager.keyvalue.callback.CommonCallbacks.CompletionCallbackWithParam
            public void onSuccess(@Nullable String str2) {
                SDKLog.i(WaypointMissionManager.TAG, "Network check success");
                WaypointMissionManager.this.toUploadMissionFile(str, completionCallbackWithProgress);
            }

            @Override // com.autel.drone.sdk.vmodelx.manager.keyvalue.callback.CommonCallbacks.CompletionCallbackWithParam
            public void onFailure(@NotNull IAutelCode iAutelCode, @Nullable String str2) {
                Intrinsics.checkNotNullParameter(iAutelCode, "error");
                SDKLog.e(WaypointMissionManager.TAG, "Network check error:" + iAutelCode + ", " + str2);
                q0.a aVar2 = q0.a.a;
                q0 q0Var2 = q0.a.b;
                w0 w0Var3 = w0.UAV_AUTO_CHECK_FAILED;
                q0Var2.getClass();
                Intrinsics.checkNotNullParameter(w0Var3, "<set-?>");
                CommonCallbacks.CompletionCallbackWithProgress<Double> completionCallbackWithProgress2 = completionCallbackWithProgress;
                if (completionCallbackWithProgress2 == null) {
                    return;
                }
                completionCallbackWithProgress2.onFailure(iAutelCode);
            }
        });
    }

    @Override // com.autel.drone.sdk.vmodelx.interfaces.IMissionManager
    public void pauseMission(@NotNull CommonCallbacks.CompletionCallbackWithParam<Void> completionCallbackWithParam) {
        Intrinsics.checkNotNullParameter(completionCallbackWithParam, "callback");
        AutelKey.ActionKey actionKeyCreateKey = KeyTools.createKey((AutelActionKeyInfo) FlightMissionKey.INSTANCE.getKeyPause());
        Intrinsics.checkNotNullExpressionValue(actionKeyCreateKey, "createKey(FlightMissionKey.KeyPause)");
        this.keyManager.performAction(actionKeyCreateKey, null, completionCallbackWithParam);
    }

    @Override // com.autel.drone.sdk.vmodelx.interfaces.IMissionManager
    public void resumeMission(@NotNull MissionWaypointGUIDBean missionWaypointGUIDBean, @NotNull CommonCallbacks.CompletionCallbackWithParam<Void> completionCallbackWithParam) {
        Intrinsics.checkNotNullParameter(missionWaypointGUIDBean, "param");
        Intrinsics.checkNotNullParameter(completionCallbackWithParam, "callback");
        AutelKey.ActionKey actionKeyCreateKey = KeyTools.createKey((AutelActionKeyInfo) FlightMissionKey.INSTANCE.getKeyResume());
        Intrinsics.checkNotNullExpressionValue(actionKeyCreateKey, "createKey(FlightMissionKey.KeyResume)");
        this.keyManager.performAction(actionKeyCreateKey, missionWaypointGUIDBean, completionCallbackWithParam);
    }

    @Override // com.autel.drone.sdk.vmodelx.interfaces.IMissionManager
    public void stopMission(@NotNull CommonCallbacks.CompletionCallbackWithParam<Void> completionCallbackWithParam) {
        Intrinsics.checkNotNullParameter(completionCallbackWithParam, "callback");
        AutelKey.ActionKey actionKeyCreateKey = KeyTools.createKey((AutelActionKeyInfo) FlightMissionKey.INSTANCE.getKeyStop());
        Intrinsics.checkNotNullExpressionValue(actionKeyCreateKey, "createKey(FlightMissionKey.KeyStop)");
        this.keyManager.performAction(actionKeyCreateKey, null, completionCallbackWithParam);
    }

    @Override // com.autel.drone.sdk.vmodelx.interfaces.IMissionManager
    public void exitMission(@NotNull CommonCallbacks.CompletionCallbackWithParam<Void> completionCallbackWithParam) {
        Intrinsics.checkNotNullParameter(completionCallbackWithParam, "callback");
        AutelKey.ActionKey actionKeyCreateKey = KeyTools.createKey((AutelActionKeyInfo) FlightMissionKey.INSTANCE.getKeyExit());
        Intrinsics.checkNotNullExpressionValue(actionKeyCreateKey, "createKey(FlightMissionKey.KeyExit)");
        this.keyManager.performAction(actionKeyCreateKey, null, completionCallbackWithParam);
    }

    @Override // com.autel.drone.sdk.vmodelx.interfaces.IMissionManager
    public void addWaypointMissionExecuteStateListener(@NotNull CommonCallbacks.KeyListener<MissionWaypointStatusReportNtfyBean> keyListener) {
        Intrinsics.checkNotNullParameter(keyListener, "listener");
        AutelKey autelKeyCreateKey = KeyTools.createKey(FlightMissionKey.INSTANCE.getKeyStatusReportNtfy());
        Intrinsics.checkNotNullExpressionValue(autelKeyCreateKey, "createKey(FlightMissionKey.KeyStatusReportNtfy)");
        this.keyManager.listen(autelKeyCreateKey, keyListener);
    }

    @Override // com.autel.drone.sdk.vmodelx.interfaces.IMissionManager
    public void removeWaypointMissionExecuteStateListener(@NotNull CommonCallbacks.KeyListener<MissionWaypointStatusReportNtfyBean> keyListener) {
        Intrinsics.checkNotNullParameter(keyListener, "listener");
        AutelKey autelKeyCreateKey = KeyTools.createKey(FlightMissionKey.INSTANCE.getKeyStatusReportNtfy());
        Intrinsics.checkNotNullExpressionValue(autelKeyCreateKey, "createKey(FlightMissionKey.KeyStatusReportNtfy)");
        this.keyManager.cancelListen(autelKeyCreateKey, keyListener);
    }

    @Override // com.autel.drone.sdk.vmodelx.interfaces.IMissionManager
    public void queryMissionBreakpointInfo(@NotNull MissionWaypointGUIDBean missionWaypointGUIDBean, @NotNull CommonCallbacks.CompletionCallbackWithParam<MissionWaypointBreakRspBean> completionCallbackWithParam) {
        Intrinsics.checkNotNullParameter(missionWaypointGUIDBean, "param");
        Intrinsics.checkNotNullParameter(completionCallbackWithParam, "callback");
        AutelKey.ActionKey actionKeyCreateKey = KeyTools.createKey((AutelActionKeyInfo) FlightMissionKey.INSTANCE.getKeyBreakRequest());
        Intrinsics.checkNotNullExpressionValue(actionKeyCreateKey, "createKey(FlightMissionKey.KeyBreakRequest)");
        this.keyManager.performAction(actionKeyCreateKey, missionWaypointGUIDBean, completionCallbackWithParam);
    }

    @Override // com.autel.drone.sdk.vmodelx.interfaces.IMissionManager
    public void downloadMissionFile(@NotNull String str, @NotNull String str2, @NotNull final CommonCallbacks.CompletionCallbackWithProgress<Double> completionCallbackWithProgress) {
        Intrinsics.checkNotNullParameter(str, "sourcePath");
        Intrinsics.checkNotNullParameter(str2, "desPath");
        Intrinsics.checkNotNullParameter(completionCallbackWithProgress, "callback");
        MicroFtpUtil.downloadFile(str, str2, new FileTransmissionListener<File>() { // from class: com.autel.drone.sdk.vmodelx.manager.WaypointMissionManager.downloadMissionFile.1
            @Override // com.autel.drone.sdk.vmodelx.module.fileservice.FileTransmissionListener
            public void onSuccess(@Nullable File file) {
                completionCallbackWithProgress.onSuccess();
            }

            @Override // com.autel.drone.sdk.vmodelx.module.fileservice.FileTransmissionListener
            public void onProgress(long j, long j2) {
                completionCallbackWithProgress.onProgressUpdate(Double.valueOf(j / j2));
            }

            @Override // com.autel.drone.sdk.vmodelx.module.fileservice.FileTransmissionListener
            public void onFailed(@NotNull AutelStatusCode autelStatusCode) {
                Intrinsics.checkNotNullParameter(autelStatusCode, "code");
                completionCallbackWithProgress.onFailure(autelStatusCode);
            }
        });
    }

    @Override // com.autel.drone.sdk.vmodelx.interfaces.IMissionManager
    public void downloadMissionAutFile(@NotNull String str, @NotNull String str2, @NotNull final CommonCallbacks.CompletionCallbackWithProgress<Double> completionCallbackWithProgress) {
        Intrinsics.checkNotNullParameter(str, "sourcePath");
        Intrinsics.checkNotNullParameter(str2, "desPath");
        Intrinsics.checkNotNullParameter(completionCallbackWithProgress, "callback");
        MicroFtpUtil.downloadAutFile(str, str2, new FileTransmissionListener<File>() { // from class: com.autel.drone.sdk.vmodelx.manager.WaypointMissionManager.downloadMissionAutFile.1
            @Override // com.autel.drone.sdk.vmodelx.module.fileservice.FileTransmissionListener
            public void onSuccess(@Nullable File file) {
                completionCallbackWithProgress.onSuccess();
            }

            @Override // com.autel.drone.sdk.vmodelx.module.fileservice.FileTransmissionListener
            public void onProgress(long j, long j2) {
                completionCallbackWithProgress.onProgressUpdate(Double.valueOf(j / j2));
            }

            @Override // com.autel.drone.sdk.vmodelx.module.fileservice.FileTransmissionListener
            public void onFailed(@NotNull AutelStatusCode autelStatusCode) {
                Intrinsics.checkNotNullParameter(autelStatusCode, "code");
                completionCallbackWithProgress.onFailure(autelStatusCode);
            }
        });
    }
}
