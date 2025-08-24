package com.autel.drone.sdk.vmodelx.interfaces;

import com.autel.drone.sdk.vmodelx.manager.keyvalue.callback.CommonCallbacks;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.aitrack.TrackTargetRectBean;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

@Metadata(mv = {1, 5, 1}, k = 1, xi = 48, d1 = {"��*\n\u0002\u0018\u0002\n\u0002\u0010��\n��\n\u0002\u0010\u0002\n��\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n��\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018��2\u00020\u0001J \u0010\u0002\u001a\u00020\u00032\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\b\b\u0002\u0010\u0007\u001a\u00020\bH&J \u0010\t\u001a\u00020\u00032\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\b\b\u0002\u0010\u0007\u001a\u00020\bH&J \u0010\n\u001a\u00020\u00032\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\b\b\u0002\u0010\u0007\u001a\u00020\bH&J \u0010\u000b\u001a\u00020\u00032\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\b\b\u0002\u0010\u0007\u001a\u00020\bH&J \u0010\f\u001a\u00020\u00032\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\b\b\u0002\u0010\u0007\u001a\u00020\bH&J \u0010\r\u001a\u00020\u00032\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\b\b\u0002\u0010\u0007\u001a\u00020\bH&J(\u0010\u000e\u001a\u00020\u00032\u0006\u0010\u000f\u001a\u00020\u00102\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\b\b\u0002\u0010\u0007\u001a\u00020\bH&J \u0010\u0011\u001a\u00020\u00032\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\b\b\u0002\u0010\u0007\u001a\u00020\bH&¨\u0006\u0012"}, d2 = {"Lcom/autel/drone/sdk/vmodelx/interfaces/ITrackMissionManager;", "", "dynamicFollowMission", "", "callback", "Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/callback/CommonCallbacks$CompletionCallbackWithParam;", "Ljava/lang/Void;", "type", "", "enterTrackingMission", "exitTrackingMission", "freeFollowMission", "hoverFollowMission", "parallelFollowMission", "selectTargetRect", "rect", "Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/aitrack/TrackTargetRectBean;", "stopTrackingMission", "expose_release"})
/* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/vmodelx/interfaces/ITrackMissionManager.class */
public interface ITrackMissionManager {

    @Metadata(mv = {1, 5, 1}, k = 3, xi = 48)
    /* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/vmodelx/interfaces/ITrackMissionManager$DefaultImpls.class */
    public static final class DefaultImpls {
        public static /* synthetic */ void enterTrackingMission$default(ITrackMissionManager iTrackMissionManager, CommonCallbacks.CompletionCallbackWithParam completionCallbackWithParam, int i, int i2, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: enterTrackingMission");
            }
            if ((i2 & 2) != 0) {
                i = 0;
            }
            iTrackMissionManager.enterTrackingMission(completionCallbackWithParam, i);
        }

        public static /* synthetic */ void exitTrackingMission$default(ITrackMissionManager iTrackMissionManager, CommonCallbacks.CompletionCallbackWithParam completionCallbackWithParam, int i, int i2, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: exitTrackingMission");
            }
            if ((i2 & 2) != 0) {
                i = 0;
            }
            iTrackMissionManager.exitTrackingMission(completionCallbackWithParam, i);
        }

        public static /* synthetic */ void selectTargetRect$default(ITrackMissionManager iTrackMissionManager, TrackTargetRectBean trackTargetRectBean, CommonCallbacks.CompletionCallbackWithParam completionCallbackWithParam, int i, int i2, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: selectTargetRect");
            }
            if ((i2 & 4) != 0) {
                i = 0;
            }
            iTrackMissionManager.selectTargetRect(trackTargetRectBean, completionCallbackWithParam, i);
        }

        public static /* synthetic */ void freeFollowMission$default(ITrackMissionManager iTrackMissionManager, CommonCallbacks.CompletionCallbackWithParam completionCallbackWithParam, int i, int i2, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: freeFollowMission");
            }
            if ((i2 & 2) != 0) {
                i = 0;
            }
            iTrackMissionManager.freeFollowMission(completionCallbackWithParam, i);
        }

        public static /* synthetic */ void hoverFollowMission$default(ITrackMissionManager iTrackMissionManager, CommonCallbacks.CompletionCallbackWithParam completionCallbackWithParam, int i, int i2, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: hoverFollowMission");
            }
            if ((i2 & 2) != 0) {
                i = 0;
            }
            iTrackMissionManager.hoverFollowMission(completionCallbackWithParam, i);
        }

        public static /* synthetic */ void dynamicFollowMission$default(ITrackMissionManager iTrackMissionManager, CommonCallbacks.CompletionCallbackWithParam completionCallbackWithParam, int i, int i2, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: dynamicFollowMission");
            }
            if ((i2 & 2) != 0) {
                i = 0;
            }
            iTrackMissionManager.dynamicFollowMission(completionCallbackWithParam, i);
        }

        public static /* synthetic */ void parallelFollowMission$default(ITrackMissionManager iTrackMissionManager, CommonCallbacks.CompletionCallbackWithParam completionCallbackWithParam, int i, int i2, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: parallelFollowMission");
            }
            if ((i2 & 2) != 0) {
                i = 0;
            }
            iTrackMissionManager.parallelFollowMission(completionCallbackWithParam, i);
        }

        public static /* synthetic */ void stopTrackingMission$default(ITrackMissionManager iTrackMissionManager, CommonCallbacks.CompletionCallbackWithParam completionCallbackWithParam, int i, int i2, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: stopTrackingMission");
            }
            if ((i2 & 2) != 0) {
                i = 0;
            }
            iTrackMissionManager.stopTrackingMission(completionCallbackWithParam, i);
        }
    }

    void enterTrackingMission(@NotNull CommonCallbacks.CompletionCallbackWithParam<Void> completionCallbackWithParam, int i);

    void exitTrackingMission(@NotNull CommonCallbacks.CompletionCallbackWithParam<Void> completionCallbackWithParam, int i);

    void selectTargetRect(@NotNull TrackTargetRectBean trackTargetRectBean, @NotNull CommonCallbacks.CompletionCallbackWithParam<Void> completionCallbackWithParam, int i);

    void freeFollowMission(@NotNull CommonCallbacks.CompletionCallbackWithParam<Void> completionCallbackWithParam, int i);

    void hoverFollowMission(@NotNull CommonCallbacks.CompletionCallbackWithParam<Void> completionCallbackWithParam, int i);

    void dynamicFollowMission(@NotNull CommonCallbacks.CompletionCallbackWithParam<Void> completionCallbackWithParam, int i);

    void parallelFollowMission(@NotNull CommonCallbacks.CompletionCallbackWithParam<Void> completionCallbackWithParam, int i);

    void stopTrackingMission(@NotNull CommonCallbacks.CompletionCallbackWithParam<Void> completionCallbackWithParam, int i);
}
