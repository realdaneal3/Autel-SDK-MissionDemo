package com.autel.drone.sdk.vmodelx.interfaces;

import com.autel.drone.sdk.vmodelx.manager.keyvalue.callback.CommonCallbacks;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.mission.bean.MissionWaypointBreakRspBean;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.mission.bean.MissionWaypointGUIDBean;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.mission.bean.MissionWaypointStatusReportNtfyBean;
import com.autel.internal.mission.MissionInfoJNI;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

@Metadata(mv = {1, 5, 1}, k = 1, xi = 48, d1 = {"��X\n\u0002\u0018\u0002\n\u0002\u0010��\n��\n\u0002\u0010\u0002\n��\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\u0003\bf\u0018��2\u00020\u0001J\u0016\u0010\u0002\u001a\u00020\u00032\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005H&J&\u0010\u0007\u001a\u00020\u00032\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\t2\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\r0\fH&J&\u0010\u000e\u001a\u00020\u00032\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\t2\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\r0\fH&J\u0016\u0010\u000f\u001a\u00020\u00032\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00110\u0010H&J\u0016\u0010\u0012\u001a\u00020\u00032\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00110\u0010H&J\u001e\u0010\u0013\u001a\u00020\u00032\u0006\u0010\u0014\u001a\u00020\u00152\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00160\u0010H&J\u0016\u0010\u0017\u001a\u00020\u00032\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005H&J\u001e\u0010\u0018\u001a\u00020\u00032\u0006\u0010\u0014\u001a\u00020\u00152\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00110\u0010H&J\u001e\u0010\u0019\u001a\u00020\u00032\u0006\u0010\u001a\u001a\u00020\u00152\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00110\u0010H&J\u0016\u0010\u001b\u001a\u00020\u00032\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00110\u0010H&J\u001e\u0010\u001c\u001a\u00020\u00032\u0006\u0010\u001d\u001a\u00020\u001e2\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020 0\u001fH&J\u001e\u0010!\u001a\u00020\u00032\u0006\u0010\"\u001a\u00020\t2\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\r0\fH&¨\u0006#"}, d2 = {"Lcom/autel/drone/sdk/vmodelx/interfaces/IMissionManager;", "", "addWaypointMissionExecuteStateListener", "", "listener", "Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/callback/CommonCallbacks$KeyListener;", "Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/mission/bean/MissionWaypointStatusReportNtfyBean;", "downloadMissionAutFile", "sourcePath", "", "desPath", "callback", "Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/callback/CommonCallbacks$CompletionCallbackWithProgress;", "", "downloadMissionFile", "exitMission", "Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/callback/CommonCallbacks$CompletionCallbackWithParam;", "Ljava/lang/Void;", "pauseMission", "queryMissionBreakpointInfo", "param", "Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/mission/bean/MissionWaypointGUIDBean;", "Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/mission/bean/MissionWaypointBreakRspBean;", "removeWaypointMissionExecuteStateListener", "resumeMission", "startMission", "guid", "stopMission", "uploadMissionFile", "missionInfo", "Lcom/autel/internal/mission/MissionInfoJNI;", "Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/callback/CommonCallbacks$CompletionCallbackWithProgressAndParam;", "", "uploadNestMission", "filePath", "expose_release"})
/* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/vmodelx/interfaces/IMissionManager.class */
public interface IMissionManager {
    void uploadMissionFile(@NotNull MissionInfoJNI missionInfoJNI, @NotNull CommonCallbacks.CompletionCallbackWithProgressAndParam<Long> completionCallbackWithProgressAndParam);

    void startMission(@NotNull MissionWaypointGUIDBean missionWaypointGUIDBean, @NotNull CommonCallbacks.CompletionCallbackWithParam<Void> completionCallbackWithParam);

    void pauseMission(@NotNull CommonCallbacks.CompletionCallbackWithParam<Void> completionCallbackWithParam);

    void resumeMission(@NotNull MissionWaypointGUIDBean missionWaypointGUIDBean, @NotNull CommonCallbacks.CompletionCallbackWithParam<Void> completionCallbackWithParam);

    void stopMission(@NotNull CommonCallbacks.CompletionCallbackWithParam<Void> completionCallbackWithParam);

    void exitMission(@NotNull CommonCallbacks.CompletionCallbackWithParam<Void> completionCallbackWithParam);

    void addWaypointMissionExecuteStateListener(@NotNull CommonCallbacks.KeyListener<MissionWaypointStatusReportNtfyBean> keyListener);

    void removeWaypointMissionExecuteStateListener(@NotNull CommonCallbacks.KeyListener<MissionWaypointStatusReportNtfyBean> keyListener);

    void queryMissionBreakpointInfo(@NotNull MissionWaypointGUIDBean missionWaypointGUIDBean, @NotNull CommonCallbacks.CompletionCallbackWithParam<MissionWaypointBreakRspBean> completionCallbackWithParam);

    void downloadMissionFile(@NotNull String str, @NotNull String str2, @NotNull CommonCallbacks.CompletionCallbackWithProgress<Double> completionCallbackWithProgress);

    void downloadMissionAutFile(@NotNull String str, @NotNull String str2, @NotNull CommonCallbacks.CompletionCallbackWithProgress<Double> completionCallbackWithProgress);

    void uploadNestMission(@NotNull String str, @NotNull CommonCallbacks.CompletionCallbackWithProgress<Double> completionCallbackWithProgress);
}
