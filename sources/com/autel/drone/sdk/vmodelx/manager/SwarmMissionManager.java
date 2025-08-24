package com.autel.drone.sdk.vmodelx.manager;

import com.autel.drone.sdk.algor.AlgorithmManager;
import com.autel.drone.sdk.libbase.callback.CallbackWithParam;
import com.autel.drone.sdk.libbase.error.AutelStatusCode;
import com.autel.drone.sdk.libbase.error.IAutelCode;
import com.autel.drone.sdk.log.SDKLog;
import com.autel.drone.sdk.vmodelx.interfaces.IKeyManager;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.callback.CommonCallbacks;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.key.FlightMissionKey;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.key.base.AutelActionKeyInfo;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.key.base.AutelKey;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.key.base.KeyTools;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.mission.bean.MissionSwarmInfoBean;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.mission.bean.MissionSwarmStatusNtfyBean;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.mission.bean.MissionSwarmUploadFileNtfyBean;
import com.autel.drone.sdk.vmodelx.module.fileservice.FileTransmissionListener;
import com.autel.drone.sdk.vmodelx.utils.MicroFtpUtil;
import com.autel.internal.mission.MissionInfoJNI;
import java.io.File;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv = {1, 5, 1}, k = 1, xi = 48, d1 = {"��Z\n\u0002\u0018\u0002\n\u0002\u0010��\n��\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n��\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n��\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0010\u0006\n\u0002\b\u0002\u0018�� %2\u00020\u0001:\u0001%B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0014\u0010\b\u001a\u00020\t2\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000bJ\u0014\u0010\r\u001a\u00020\t2\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u000e0\u000bJ\u0014\u0010\u000f\u001a\u00020\t2\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00120\u0011J\u0014\u0010\u0013\u001a\u00020\t2\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00120\u0011J\u0014\u0010\u0014\u001a\u00020\t2\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00120\u0011J\u0014\u0010\u0015\u001a\u00020\t2\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000bJ\u0014\u0010\u0016\u001a\u00020\t2\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u000e0\u000bJ\u001c\u0010\u0017\u001a\u00020\t2\u0006\u0010\u0018\u001a\u00020\u00192\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00120\u0011J\u001c\u0010\u001a\u001a\u00020\t2\u0006\u0010\u001b\u001a\u00020\u00192\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00120\u0011J\u001c\u0010\u001a\u001a\u00020\t2\u0006\u0010\u001c\u001a\u00020\u001d2\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00120\u001eJ\u0014\u0010\u001f\u001a\u00020\t2\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00120\u0011J\u001c\u0010 \u001a\u00020\t2\u0006\u0010!\u001a\u00020\"2\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020$0#R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\u0004¨\u0006&"}, d2 = {"Lcom/autel/drone/sdk/vmodelx/manager/SwarmMissionManager;", "", "keyManager", "Lcom/autel/drone/sdk/vmodelx/interfaces/IKeyManager;", "(Lcom/autel/drone/sdk/vmodelx/interfaces/IKeyManager;)V", "getKeyManager", "()Lcom/autel/drone/sdk/vmodelx/interfaces/IKeyManager;", "setKeyManager", "addSwarmMissionStateListener", "", "listener", "Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/callback/CommonCallbacks$KeyListener;", "Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/mission/bean/MissionSwarmStatusNtfyBean;", "addSwarmUploadStateListener", "Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/mission/bean/MissionSwarmUploadFileNtfyBean;", "enterMission", "callback", "Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/callback/CommonCallbacks$CompletionCallbackWithParam;", "Ljava/lang/Void;", "exitMission", "pauseMission", "removeSwarmMissionExecuteStateListener", "removeSwarmUploadStateListener", "resumeMission", "param", "Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/mission/bean/MissionSwarmInfoBean;", "startMission", "swarmInfo", "missionInfo", "Lcom/autel/internal/mission/MissionInfoJNI;", "Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/callback/CommonCallbacks$CompletionCallbackWithProgressAndParam;", "stopMission", "uploadMissionFile", "missionFilePath", "", "Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/callback/CommonCallbacks$CompletionCallbackWithProgress;", "", "Companion", "expose_release"})
/* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/vmodelx/manager/SwarmMissionManager.class */
public final class SwarmMissionManager {

    @NotNull
    public static final Companion Companion = new Companion(null);

    @NotNull
    private static final String TAG = "SwarmMissionManager-missionExe";

    @NotNull
    private IKeyManager keyManager;

    @Metadata(mv = {1, 5, 1}, k = 1, xi = 48, d1 = {"��\u0012\n\u0002\u0018\u0002\n\u0002\u0010��\n\u0002\b\u0002\n\u0002\u0010\u000e\n��\b\u0086\u0003\u0018��2\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n��¨\u0006\u0005"}, d2 = {"Lcom/autel/drone/sdk/vmodelx/manager/SwarmMissionManager$Companion;", "", "()V", "TAG", "", "expose_release"})
    /* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/vmodelx/manager/SwarmMissionManager$Companion.class */
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public SwarmMissionManager(@NotNull IKeyManager iKeyManager) {
        Intrinsics.checkNotNullParameter(iKeyManager, "keyManager");
        this.keyManager = iKeyManager;
    }

    @NotNull
    public final IKeyManager getKeyManager() {
        return this.keyManager;
    }

    public final void setKeyManager(@NotNull IKeyManager iKeyManager) {
        Intrinsics.checkNotNullParameter(iKeyManager, "<set-?>");
        this.keyManager = iKeyManager;
    }

    public final void enterMission(@NotNull CommonCallbacks.CompletionCallbackWithParam<Void> completionCallbackWithParam) {
        Intrinsics.checkNotNullParameter(completionCallbackWithParam, "callback");
        AutelKey.ActionKey actionKeyCreateKey = KeyTools.createKey((AutelActionKeyInfo) FlightMissionKey.INSTANCE.getKeySwarmEnter());
        Intrinsics.checkNotNullExpressionValue(actionKeyCreateKey, "createKey(FlightMissionKey.KeySwarmEnter)");
        this.keyManager.performAction(actionKeyCreateKey, null, completionCallbackWithParam);
    }

    public final void startMission(@NotNull MissionSwarmInfoBean missionSwarmInfoBean, @NotNull CommonCallbacks.CompletionCallbackWithParam<Void> completionCallbackWithParam) {
        Intrinsics.checkNotNullParameter(missionSwarmInfoBean, "swarmInfo");
        Intrinsics.checkNotNullParameter(completionCallbackWithParam, "callback");
        AutelKey.ActionKey actionKeyCreateKey = KeyTools.createKey((AutelActionKeyInfo) FlightMissionKey.INSTANCE.getKeySwarmStart());
        Intrinsics.checkNotNullExpressionValue(actionKeyCreateKey, "createKey(FlightMissionKey.KeySwarmStart)");
        this.keyManager.performAction(actionKeyCreateKey, missionSwarmInfoBean, completionCallbackWithParam);
    }

    public final void uploadMissionFile(@NotNull String str, @NotNull final CommonCallbacks.CompletionCallbackWithProgress<Double> completionCallbackWithProgress) {
        Intrinsics.checkNotNullParameter(str, "missionFilePath");
        Intrinsics.checkNotNullParameter(completionCallbackWithProgress, "callback");
        MicroFtpUtil.uploadMissionFile(new File(str), new FileTransmissionListener<String>() { // from class: com.autel.drone.sdk.vmodelx.manager.SwarmMissionManager.uploadMissionFile.1
            @Override // com.autel.drone.sdk.vmodelx.module.fileservice.FileTransmissionListener
            public void onSuccess(@Nullable String str2) {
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

    public final void startMission(@NotNull MissionInfoJNI missionInfoJNI, @NotNull final CommonCallbacks.CompletionCallbackWithProgressAndParam<Void> completionCallbackWithProgressAndParam) {
        Intrinsics.checkNotNullParameter(missionInfoJNI, "missionInfo");
        Intrinsics.checkNotNullParameter(completionCallbackWithProgressAndParam, "callback");
        completionCallbackWithProgressAndParam.onProgressUpdate(0.2d);
        AlgorithmManager.getInstance().writeMissionFile(missionInfoJNI, new CallbackWithParam<String>() { // from class: com.autel.drone.sdk.vmodelx.manager.SwarmMissionManager.startMission.1

            @Metadata(mv = {1, 5, 1}, k = 3, xi = 48)
            /* renamed from: com.autel.drone.sdk.vmodelx.manager.SwarmMissionManager$startMission$1$WhenMappings */
            /* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/vmodelx/manager/SwarmMissionManager$startMission$1$WhenMappings.class */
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
                SDKLog.d(SwarmMissionManager.TAG, "startMission-writeMissionFile result = " + iAutelCode + ", " + str);
                AutelStatusCode autelStatusCode = (AutelStatusCode) iAutelCode;
                if (WhenMappings.$EnumSwitchMapping$0[autelStatusCode.ordinal()] != 1) {
                    CommonCallbacks.CompletionCallbackWithParam.DefaultImpls.onFailure$default(completionCallbackWithProgressAndParam, autelStatusCode, null, 2, null);
                    return;
                }
                if (str == null) {
                    return;
                }
                final CommonCallbacks.CompletionCallbackWithProgressAndParam<Void> completionCallbackWithProgressAndParam2 = completionCallbackWithProgressAndParam;
                final SwarmMissionManager swarmMissionManager = this;
                completionCallbackWithProgressAndParam2.onProgressUpdate(0.25d);
                SDKLog.d(SwarmMissionManager.TAG, "startMission-writeMissionFile success, call to start upload");
                swarmMissionManager.uploadMissionFile(str, new CommonCallbacks.CompletionCallbackWithProgress<Double>() { // from class: com.autel.drone.sdk.vmodelx.manager.SwarmMissionManager$startMission$1$onResult$1$1
                    public void onProgressUpdate(double d) {
                        if (d > 0.3d) {
                            completionCallbackWithProgressAndParam2.onProgressUpdate(d);
                        }
                    }

                    @Override // com.autel.drone.sdk.vmodelx.manager.keyvalue.callback.CommonCallbacks.CompletionCallbackWithProgress
                    public void onSuccess() {
                        SDKLog.d("SwarmMissionManager-missionExe", "startMission-writeMissionFile upload success, call to execute mission.");
                        AutelKey.ActionKey actionKeyCreateKey = KeyTools.createKey((AutelActionKeyInfo) FlightMissionKey.INSTANCE.getKeySwarmEnter());
                        Intrinsics.checkNotNullExpressionValue(actionKeyCreateKey, "createKey(FlightMissionKey.KeySwarmEnter)");
                        swarmMissionManager.getKeyManager().performAction(actionKeyCreateKey, null, completionCallbackWithProgressAndParam2);
                        completionCallbackWithProgressAndParam2.onProgressUpdate(1.0d);
                    }

                    @Override // com.autel.drone.sdk.vmodelx.manager.keyvalue.callback.CommonCallbacks.CompletionCallbackWithProgress
                    public void onFailure(@NotNull IAutelCode iAutelCode2) {
                        Intrinsics.checkNotNullParameter(iAutelCode2, "error");
                        SDKLog.d("SwarmMissionManager-missionExe", "startMission-writeMissionFile upload failed=" + iAutelCode2);
                        CommonCallbacks.CompletionCallbackWithParam.DefaultImpls.onFailure$default(completionCallbackWithProgressAndParam2, iAutelCode2, null, 2, null);
                    }

                    @Override // com.autel.drone.sdk.vmodelx.manager.keyvalue.callback.CommonCallbacks.CompletionCallbackWithProgress
                    public /* bridge */ /* synthetic */ void onProgressUpdate(Double d) {
                        onProgressUpdate(d.doubleValue());
                    }
                });
                completionCallbackWithProgressAndParam2.onProgressUpdate(0.3d);
            }
        });
    }

    public final void pauseMission(@NotNull CommonCallbacks.CompletionCallbackWithParam<Void> completionCallbackWithParam) {
        Intrinsics.checkNotNullParameter(completionCallbackWithParam, "callback");
        AutelKey.ActionKey actionKeyCreateKey = KeyTools.createKey((AutelActionKeyInfo) FlightMissionKey.INSTANCE.getKeySwarmPause());
        Intrinsics.checkNotNullExpressionValue(actionKeyCreateKey, "createKey(FlightMissionKey.KeySwarmPause)");
        this.keyManager.performAction(actionKeyCreateKey, null, completionCallbackWithParam);
    }

    public final void resumeMission(@NotNull MissionSwarmInfoBean missionSwarmInfoBean, @NotNull CommonCallbacks.CompletionCallbackWithParam<Void> completionCallbackWithParam) {
        Intrinsics.checkNotNullParameter(missionSwarmInfoBean, "param");
        Intrinsics.checkNotNullParameter(completionCallbackWithParam, "callback");
        AutelKey.ActionKey actionKeyCreateKey = KeyTools.createKey((AutelActionKeyInfo) FlightMissionKey.INSTANCE.getKeySwarmResume());
        Intrinsics.checkNotNullExpressionValue(actionKeyCreateKey, "createKey(FlightMissionKey.KeySwarmResume)");
        this.keyManager.performAction(actionKeyCreateKey, missionSwarmInfoBean, completionCallbackWithParam);
    }

    public final void stopMission(@NotNull CommonCallbacks.CompletionCallbackWithParam<Void> completionCallbackWithParam) {
        Intrinsics.checkNotNullParameter(completionCallbackWithParam, "callback");
        AutelKey.ActionKey actionKeyCreateKey = KeyTools.createKey((AutelActionKeyInfo) FlightMissionKey.INSTANCE.getKeySwarmStop());
        Intrinsics.checkNotNullExpressionValue(actionKeyCreateKey, "createKey(FlightMissionKey.KeySwarmStop)");
        this.keyManager.performAction(actionKeyCreateKey, null, completionCallbackWithParam);
    }

    public final void exitMission(@NotNull CommonCallbacks.CompletionCallbackWithParam<Void> completionCallbackWithParam) {
        Intrinsics.checkNotNullParameter(completionCallbackWithParam, "callback");
        AutelKey.ActionKey actionKeyCreateKey = KeyTools.createKey((AutelActionKeyInfo) FlightMissionKey.INSTANCE.getKeySwarmExit());
        Intrinsics.checkNotNullExpressionValue(actionKeyCreateKey, "createKey(FlightMissionKey.KeySwarmExit)");
        this.keyManager.performAction(actionKeyCreateKey, null, completionCallbackWithParam);
    }

    public final void addSwarmMissionStateListener(@NotNull CommonCallbacks.KeyListener<MissionSwarmStatusNtfyBean> keyListener) {
        Intrinsics.checkNotNullParameter(keyListener, "listener");
        AutelKey autelKeyCreateKey = KeyTools.createKey(FlightMissionKey.INSTANCE.getKeySwarmStatusNtfy());
        Intrinsics.checkNotNullExpressionValue(autelKeyCreateKey, "createKey(\n            F…SwarmStatusNtfy\n        )");
        this.keyManager.listen(autelKeyCreateKey, keyListener);
    }

    public final void removeSwarmMissionExecuteStateListener(@NotNull CommonCallbacks.KeyListener<MissionSwarmStatusNtfyBean> keyListener) {
        Intrinsics.checkNotNullParameter(keyListener, "listener");
        AutelKey autelKeyCreateKey = KeyTools.createKey(FlightMissionKey.INSTANCE.getKeySwarmStatusNtfy());
        Intrinsics.checkNotNullExpressionValue(autelKeyCreateKey, "createKey(\n            F…SwarmStatusNtfy\n        )");
        this.keyManager.cancelListen(autelKeyCreateKey, keyListener);
    }

    public final void addSwarmUploadStateListener(@NotNull CommonCallbacks.KeyListener<MissionSwarmUploadFileNtfyBean> keyListener) {
        Intrinsics.checkNotNullParameter(keyListener, "listener");
        AutelKey autelKeyCreateKey = KeyTools.createKey(FlightMissionKey.INSTANCE.getKeySwarmUploadNtfy());
        Intrinsics.checkNotNullExpressionValue(autelKeyCreateKey, "createKey(\n            F…SwarmUploadNtfy\n        )");
        this.keyManager.listen(autelKeyCreateKey, keyListener);
    }

    public final void removeSwarmUploadStateListener(@NotNull CommonCallbacks.KeyListener<MissionSwarmUploadFileNtfyBean> keyListener) {
        Intrinsics.checkNotNullParameter(keyListener, "listener");
        AutelKey autelKeyCreateKey = KeyTools.createKey(FlightMissionKey.INSTANCE.getKeySwarmUploadNtfy());
        Intrinsics.checkNotNullExpressionValue(autelKeyCreateKey, "createKey(\n            F…SwarmUploadNtfy\n        )");
        this.keyManager.cancelListen(autelKeyCreateKey, keyListener);
    }
}
