package com.autel.drone.sdk.vmodelx.manager;

import com.autel.drone.sdk.vmodelx.interfaces.IKeyManager;
import com.autel.drone.sdk.vmodelx.interfaces.ITrackMissionManager;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.callback.CommonCallbacks;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.key.AITrackingKey;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.key.base.AutelActionKeyInfo;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.key.base.AutelKey;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.key.base.KeyTools;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.aitrack.TrackTargetRectBean;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(mv = {1, 5, 1}, k = 1, xi = 48, d1 = {"��2\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n��\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n��\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n��\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018�� \u00182\u00020\u0001:\u0001\u0018B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u001e\u0010\b\u001a\u00020\t2\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000b2\u0006\u0010\r\u001a\u00020\u000eH\u0016J\u001e\u0010\u000f\u001a\u00020\t2\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000b2\u0006\u0010\r\u001a\u00020\u000eH\u0016J\u001e\u0010\u0010\u001a\u00020\t2\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000b2\u0006\u0010\r\u001a\u00020\u000eH\u0016J\u001e\u0010\u0011\u001a\u00020\t2\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000b2\u0006\u0010\r\u001a\u00020\u000eH\u0016J\u001e\u0010\u0012\u001a\u00020\t2\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000b2\u0006\u0010\r\u001a\u00020\u000eH\u0016J\u001e\u0010\u0013\u001a\u00020\t2\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000b2\u0006\u0010\r\u001a\u00020\u000eH\u0016J&\u0010\u0014\u001a\u00020\t2\u0006\u0010\u0015\u001a\u00020\u00162\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000b2\u0006\u0010\r\u001a\u00020\u000eH\u0016J\u001e\u0010\u0017\u001a\u00020\t2\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000b2\u0006\u0010\r\u001a\u00020\u000eH\u0016R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\u0004¨\u0006\u0019"}, d2 = {"Lcom/autel/drone/sdk/vmodelx/manager/TrackMissionManager;", "Lcom/autel/drone/sdk/vmodelx/interfaces/ITrackMissionManager;", "keyManager", "Lcom/autel/drone/sdk/vmodelx/interfaces/IKeyManager;", "(Lcom/autel/drone/sdk/vmodelx/interfaces/IKeyManager;)V", "getKeyManager", "()Lcom/autel/drone/sdk/vmodelx/interfaces/IKeyManager;", "setKeyManager", "dynamicFollowMission", "", "callback", "Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/callback/CommonCallbacks$CompletionCallbackWithParam;", "Ljava/lang/Void;", "type", "", "enterTrackingMission", "exitTrackingMission", "freeFollowMission", "hoverFollowMission", "parallelFollowMission", "selectTargetRect", "rect", "Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/aitrack/TrackTargetRectBean;", "stopTrackingMission", "Companion", "expose_release"})
/* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/vmodelx/manager/TrackMissionManager.class */
public final class TrackMissionManager implements ITrackMissionManager {

    @NotNull
    public static final Companion Companion = new Companion(null);
    public static final int INFRARED_TRACK = 1;

    @NotNull
    private IKeyManager keyManager;

    @Metadata(mv = {1, 5, 1}, k = 1, xi = 48, d1 = {"��\u0012\n\u0002\u0018\u0002\n\u0002\u0010��\n\u0002\b\u0002\n\u0002\u0010\b\n��\b\u0086\u0003\u0018��2\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n��¨\u0006\u0005"}, d2 = {"Lcom/autel/drone/sdk/vmodelx/manager/TrackMissionManager$Companion;", "", "()V", "INFRARED_TRACK", "", "expose_release"})
    /* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/vmodelx/manager/TrackMissionManager$Companion.class */
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public TrackMissionManager(@NotNull IKeyManager iKeyManager) {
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

    @Override // com.autel.drone.sdk.vmodelx.interfaces.ITrackMissionManager
    public void enterTrackingMission(@NotNull CommonCallbacks.CompletionCallbackWithParam<Void> completionCallbackWithParam, int i) {
        Intrinsics.checkNotNullParameter(completionCallbackWithParam, "callback");
        AITrackingKey aITrackingKey = AITrackingKey.INSTANCE;
        AutelKey.ActionKey actionKeyCreateKey = KeyTools.createKey((AutelActionKeyInfo) aITrackingKey.getKeyTrackingEnter());
        AutelKey.ActionKey actionKey = actionKeyCreateKey;
        Intrinsics.checkNotNullExpressionValue(actionKeyCreateKey, "createKey(AITrackingKey.KeyTrackingEnter)");
        if (i == 1) {
            AutelKey.ActionKey actionKeyCreateKey2 = KeyTools.createKey((AutelActionKeyInfo) aITrackingKey.getKeyInfraredTrackingEnter());
            actionKey = actionKeyCreateKey2;
            Intrinsics.checkNotNullExpressionValue(actionKeyCreateKey2, "createKey(AITrackingKey.KeyInfraredTrackingEnter)");
        }
        IKeyManager.DefaultImpls.performAction$default(this.keyManager, actionKey, null, completionCallbackWithParam, 2, null);
    }

    @Override // com.autel.drone.sdk.vmodelx.interfaces.ITrackMissionManager
    public void exitTrackingMission(@NotNull CommonCallbacks.CompletionCallbackWithParam<Void> completionCallbackWithParam, int i) {
        Intrinsics.checkNotNullParameter(completionCallbackWithParam, "callback");
        AITrackingKey aITrackingKey = AITrackingKey.INSTANCE;
        AutelKey.ActionKey actionKeyCreateKey = KeyTools.createKey((AutelActionKeyInfo) aITrackingKey.getKeyTrackingExit());
        AutelKey.ActionKey actionKey = actionKeyCreateKey;
        Intrinsics.checkNotNullExpressionValue(actionKeyCreateKey, "createKey(AITrackingKey.KeyTrackingExit)");
        if (i == 1) {
            AutelKey.ActionKey actionKeyCreateKey2 = KeyTools.createKey((AutelActionKeyInfo) aITrackingKey.getKeyInfraredTrackingExit());
            actionKey = actionKeyCreateKey2;
            Intrinsics.checkNotNullExpressionValue(actionKeyCreateKey2, "createKey(AITrackingKey.KeyInfraredTrackingExit)");
        }
        IKeyManager.DefaultImpls.performAction$default(this.keyManager, actionKey, null, completionCallbackWithParam, 2, null);
    }

    @Override // com.autel.drone.sdk.vmodelx.interfaces.ITrackMissionManager
    public void selectTargetRect(@NotNull TrackTargetRectBean trackTargetRectBean, @NotNull CommonCallbacks.CompletionCallbackWithParam<Void> completionCallbackWithParam, int i) {
        Intrinsics.checkNotNullParameter(trackTargetRectBean, "rect");
        Intrinsics.checkNotNullParameter(completionCallbackWithParam, "callback");
        AITrackingKey aITrackingKey = AITrackingKey.INSTANCE;
        AutelKey.ActionKey actionKeyCreateKey = KeyTools.createKey((AutelActionKeyInfo) aITrackingKey.getKeyTrackingTargetRect());
        AutelKey.ActionKey actionKey = actionKeyCreateKey;
        Intrinsics.checkNotNullExpressionValue(actionKeyCreateKey, "createKey(AITrackingKey.KeyTrackingTargetRect)");
        if (i == 1) {
            AutelKey.ActionKey actionKeyCreateKey2 = KeyTools.createKey((AutelActionKeyInfo) aITrackingKey.getKeyInfraredTrackingTargetRect());
            actionKey = actionKeyCreateKey2;
            Intrinsics.checkNotNullExpressionValue(actionKeyCreateKey2, "createKey(AITrackingKey.…fraredTrackingTargetRect)");
        }
        this.keyManager.performAction(actionKey, trackTargetRectBean, completionCallbackWithParam);
    }

    @Override // com.autel.drone.sdk.vmodelx.interfaces.ITrackMissionManager
    public void freeFollowMission(@NotNull CommonCallbacks.CompletionCallbackWithParam<Void> completionCallbackWithParam, int i) {
        Intrinsics.checkNotNullParameter(completionCallbackWithParam, "callback");
        AITrackingKey aITrackingKey = AITrackingKey.INSTANCE;
        AutelKey.ActionKey actionKeyCreateKey = KeyTools.createKey((AutelActionKeyInfo) aITrackingKey.getKeyTrackingFreeFollow());
        AutelKey.ActionKey actionKey = actionKeyCreateKey;
        Intrinsics.checkNotNullExpressionValue(actionKeyCreateKey, "createKey(AITrackingKey.KeyTrackingFreeFollow)");
        if (i == 1) {
            AutelKey.ActionKey actionKeyCreateKey2 = KeyTools.createKey((AutelActionKeyInfo) aITrackingKey.getKeyInfraredTrackingFreeFollow());
            actionKey = actionKeyCreateKey2;
            Intrinsics.checkNotNullExpressionValue(actionKeyCreateKey2, "createKey(AITrackingKey.…fraredTrackingFreeFollow)");
        }
        IKeyManager.DefaultImpls.performAction$default(this.keyManager, actionKey, null, completionCallbackWithParam, 2, null);
    }

    @Override // com.autel.drone.sdk.vmodelx.interfaces.ITrackMissionManager
    public void hoverFollowMission(@NotNull CommonCallbacks.CompletionCallbackWithParam<Void> completionCallbackWithParam, int i) {
        Intrinsics.checkNotNullParameter(completionCallbackWithParam, "callback");
        AITrackingKey aITrackingKey = AITrackingKey.INSTANCE;
        AutelKey.ActionKey actionKeyCreateKey = KeyTools.createKey((AutelActionKeyInfo) aITrackingKey.getKeyTrackingTripod());
        AutelKey.ActionKey actionKey = actionKeyCreateKey;
        Intrinsics.checkNotNullExpressionValue(actionKeyCreateKey, "createKey(AITrackingKey.KeyTrackingTripod)");
        if (i == 1) {
            AutelKey.ActionKey actionKeyCreateKey2 = KeyTools.createKey((AutelActionKeyInfo) aITrackingKey.getKeyInfraredTrackingTripod());
            actionKey = actionKeyCreateKey2;
            Intrinsics.checkNotNullExpressionValue(actionKeyCreateKey2, "createKey(AITrackingKey.KeyInfraredTrackingTripod)");
        }
        IKeyManager.DefaultImpls.performAction$default(this.keyManager, actionKey, null, completionCallbackWithParam, 2, null);
    }

    @Override // com.autel.drone.sdk.vmodelx.interfaces.ITrackMissionManager
    public void dynamicFollowMission(@NotNull CommonCallbacks.CompletionCallbackWithParam<Void> completionCallbackWithParam, int i) {
        Intrinsics.checkNotNullParameter(completionCallbackWithParam, "callback");
        AITrackingKey aITrackingKey = AITrackingKey.INSTANCE;
        AutelKey.ActionKey actionKeyCreateKey = KeyTools.createKey((AutelActionKeyInfo) aITrackingKey.getKeyTrackingDynamicFollow());
        AutelKey.ActionKey actionKey = actionKeyCreateKey;
        Intrinsics.checkNotNullExpressionValue(actionKeyCreateKey, "createKey(AITrackingKey.KeyTrackingDynamicFollow)");
        if (i == 1) {
            AutelKey.ActionKey actionKeyCreateKey2 = KeyTools.createKey((AutelActionKeyInfo) aITrackingKey.getKeyInfraredTrackingDynamicFollow());
            actionKey = actionKeyCreateKey2;
            Intrinsics.checkNotNullExpressionValue(actionKeyCreateKey2, "createKey(AITrackingKey.…redTrackingDynamicFollow)");
        }
        IKeyManager.DefaultImpls.performAction$default(this.keyManager, actionKey, null, completionCallbackWithParam, 2, null);
    }

    @Override // com.autel.drone.sdk.vmodelx.interfaces.ITrackMissionManager
    public void parallelFollowMission(@NotNull CommonCallbacks.CompletionCallbackWithParam<Void> completionCallbackWithParam, int i) {
        Intrinsics.checkNotNullParameter(completionCallbackWithParam, "callback");
        AITrackingKey aITrackingKey = AITrackingKey.INSTANCE;
        AutelKey.ActionKey actionKeyCreateKey = KeyTools.createKey((AutelActionKeyInfo) aITrackingKey.getKeyTrackingParallel());
        AutelKey.ActionKey actionKey = actionKeyCreateKey;
        Intrinsics.checkNotNullExpressionValue(actionKeyCreateKey, "createKey(AITrackingKey.KeyTrackingParallel)");
        if (i == 1) {
            AutelKey.ActionKey actionKeyCreateKey2 = KeyTools.createKey((AutelActionKeyInfo) aITrackingKey.getKeyInfraredTrackingParallel());
            actionKey = actionKeyCreateKey2;
            Intrinsics.checkNotNullExpressionValue(actionKeyCreateKey2, "createKey(AITrackingKey.…InfraredTrackingParallel)");
        }
        IKeyManager.DefaultImpls.performAction$default(this.keyManager, actionKey, null, completionCallbackWithParam, 2, null);
    }

    @Override // com.autel.drone.sdk.vmodelx.interfaces.ITrackMissionManager
    public void stopTrackingMission(@NotNull CommonCallbacks.CompletionCallbackWithParam<Void> completionCallbackWithParam, int i) {
        Intrinsics.checkNotNullParameter(completionCallbackWithParam, "callback");
        AITrackingKey aITrackingKey = AITrackingKey.INSTANCE;
        AutelKey.ActionKey actionKeyCreateKey = KeyTools.createKey((AutelActionKeyInfo) aITrackingKey.getKeyTrackingStop());
        AutelKey.ActionKey actionKey = actionKeyCreateKey;
        Intrinsics.checkNotNullExpressionValue(actionKeyCreateKey, "createKey(AITrackingKey.KeyTrackingStop)");
        if (i == 1) {
            AutelKey.ActionKey actionKeyCreateKey2 = KeyTools.createKey((AutelActionKeyInfo) aITrackingKey.getKeyInfraredTrackingStop());
            actionKey = actionKeyCreateKey2;
            Intrinsics.checkNotNullExpressionValue(actionKeyCreateKey2, "createKey(AITrackingKey.KeyInfraredTrackingStop)");
        }
        IKeyManager.DefaultImpls.performAction$default(this.keyManager, actionKey, null, completionCallbackWithParam, 2, null);
    }
}
