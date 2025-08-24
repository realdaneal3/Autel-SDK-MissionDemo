package com.autel.drone.sdk.vmodelx.interfaces;

import com.autel.drone.sdk.vmodelx.manager.keyvalue.callback.CommonCallbacks;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.key.base.AutelKey;
import io.netty.handler.ssl.SslContext;
import java.util.List;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv = {1, 5, 1}, k = 1, xi = 48, d1 = {"��F\n\u0002\u0018\u0002\n\u0002\u0010��\n��\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n��\n\u0002\u0018\u0002\n��\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\bf\u0018��2\u00020\u0001J,\u0010\u0002\u001a\u00020\u0003\"\u0004\b��\u0010\u00042\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u0002H\u00040\u00062\u000e\u0010\u0007\u001a\n\u0012\u0004\u0012\u0002H\u0004\u0018\u00010\bH&J*\u0010\t\u001a\u00020\u0003\"\u0004\b��\u0010\u00042\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u0002H\u00040\u00062\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u0002H\u00040\nH&J,\u0010\u000b\u001a\u00020\u00032\u0010\u0010\f\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00060\r2\u0010\u0010\u0007\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\r0\nH&J*\u0010\u000e\u001a\u00020\u0003\"\u0004\b��\u0010\u00042\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u0002H\u00040\u00062\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u0002H\u00040\bH&JI\u0010\u000f\u001a\u00020\u0003\"\u0004\b��\u0010\u0010\"\u0004\b\u0001\u0010\u00042\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u0002H\u0010\u0012\u0004\u0012\u0002H\u00040\u00112\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u0001H\u00102\u000e\u0010\u0007\u001a\n\u0012\u0004\u0012\u0002H\u0004\u0018\u00010\nH&¢\u0006\u0002\u0010\u0013JC\u0010\u0014\u001a\u00020\u0003\"\u0004\b��\u0010\u00102\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u0002H\u0010\u0012\u0004\u0012\u00020\u00150\u00112\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u0001H\u00102\u000e\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0015\u0018\u00010\nH&¢\u0006\u0002\u0010\u0013J\b\u0010\u0016\u001a\u00020\u0003H&J\b\u0010\u0017\u001a\u00020\u0003H&J)\u0010\u0018\u001a\u00020\u0003\"\u0004\b��\u0010\u00102\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u0002H\u00100\u00062\u0006\u0010\u0012\u001a\u0002H\u0010H&¢\u0006\u0002\u0010\u0019J3\u0010\u001a\u001a\u00020\u0003\"\u0004\b��\u0010\u00102\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u0002H\u00100\u00062\u0006\u0010\u0012\u001a\u0002H\u00102\b\u0010\u0007\u001a\u0004\u0018\u00010\u001bH&¢\u0006\u0002\u0010\u001cJ>\u0010\u001d\u001a\u00020\u00032\u0012\u0010\f\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00010\u00060\r2\f\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u00010\r2\u0012\u0010\u0007\u001a\u000e\u0012\b\u0012\u0006\u0012\u0002\b\u00030\r\u0018\u00010\nH&¨\u0006\u001f"}, d2 = {"Lcom/autel/drone/sdk/vmodelx/interfaces/IKeyManager;", "", "cancelListen", "", "Result", SslContext.ALIAS, "Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/key/base/AutelKey;", "callback", "Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/callback/CommonCallbacks$KeyListener;", "getValue", "Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/callback/CommonCallbacks$CompletionCallbackWithParam;", "getValueList", "keyList", "", "listen", "performAction", "Param", "Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/key/base/AutelKey$ActionKey;", "param", "(Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/key/base/AutelKey$ActionKey;Ljava/lang/Object;Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/callback/CommonCallbacks$CompletionCallbackWithParam;)V", "performAction2", "", "removeAllListen", "resetAllKeyStatesMap", "setFrequencyReport", "(Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/key/base/AutelKey;Ljava/lang/Object;)V", "setValue", "Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/callback/CommonCallbacks$CompletionCallback;", "(Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/key/base/AutelKey;Ljava/lang/Object;Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/callback/CommonCallbacks$CompletionCallback;)V", "setValueList", "paramList", "expose_release"})
/* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/vmodelx/interfaces/IKeyManager.class */
public interface IKeyManager {

    @Metadata(mv = {1, 5, 1}, k = 3, xi = 48)
    /* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/vmodelx/interfaces/IKeyManager$DefaultImpls.class */
    public static final class DefaultImpls {
        public static /* synthetic */ void performAction$default(IKeyManager iKeyManager, AutelKey.ActionKey actionKey, Object obj, CommonCallbacks.CompletionCallbackWithParam completionCallbackWithParam, int i, Object obj2) {
            if (obj2 != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: performAction");
            }
            if ((i & 2) != 0) {
                obj = null;
            }
            iKeyManager.performAction(actionKey, obj, completionCallbackWithParam);
        }

        public static /* synthetic */ void performAction2$default(IKeyManager iKeyManager, AutelKey.ActionKey actionKey, Object obj, CommonCallbacks.CompletionCallbackWithParam completionCallbackWithParam, int i, Object obj2) {
            if (obj2 != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: performAction2");
            }
            if ((i & 2) != 0) {
                obj = null;
            }
            iKeyManager.performAction2(actionKey, obj, completionCallbackWithParam);
        }
    }

    <Result> void getValue(@NotNull AutelKey<Result> autelKey, @NotNull CommonCallbacks.CompletionCallbackWithParam<Result> completionCallbackWithParam);

    void getValueList(@NotNull List<? extends AutelKey<?>> list, @NotNull CommonCallbacks.CompletionCallbackWithParam<List<?>> completionCallbackWithParam);

    <Param> void setValue(@NotNull AutelKey<Param> autelKey, Param param, @Nullable CommonCallbacks.CompletionCallback completionCallback);

    <Param> void setFrequencyReport(@NotNull AutelKey<Param> autelKey, Param param);

    void setValueList(@NotNull List<? extends AutelKey<Object>> list, @NotNull List<? extends Object> list2, @Nullable CommonCallbacks.CompletionCallbackWithParam<List<?>> completionCallbackWithParam);

    <Param, Result> void performAction(@NotNull AutelKey.ActionKey<Param, Result> actionKey, @Nullable Param param, @Nullable CommonCallbacks.CompletionCallbackWithParam<Result> completionCallbackWithParam);

    <Param> void performAction2(@NotNull AutelKey.ActionKey<Param, Integer> actionKey, @Nullable Param param, @Nullable CommonCallbacks.CompletionCallbackWithParam<Integer> completionCallbackWithParam);

    <Result> void listen(@NotNull AutelKey<Result> autelKey, @NotNull CommonCallbacks.KeyListener<Result> keyListener);

    <Result> void cancelListen(@NotNull AutelKey<Result> autelKey, @Nullable CommonCallbacks.KeyListener<Result> keyListener);

    void removeAllListen();

    void resetAllKeyStatesMap();
}
