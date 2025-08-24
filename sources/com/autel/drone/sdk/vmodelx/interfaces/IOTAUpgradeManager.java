package com.autel.drone.sdk.vmodelx.interfaces;

import com.autel.drone.sdk.vmodelx.manager.keyvalue.callback.CommonCallbacks;
import com.autel.drone.sdk.vmodelx.module.upgrade.bean.ota.CheckResponseBean;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

@Metadata(mv = {1, 5, 1}, k = 1, xi = 48, d1 = {"��,\n\u0002\u0018\u0002\n\u0002\u0010��\n��\n\u0002\u0010\u0002\n��\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002\bf\u0018��2\u00020\u0001J\u0016\u0010\u0002\u001a\u00020\u00032\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005H&J \u0010\u0007\u001a\u00020\u00032\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\tH&J*\u0010\f\u001a\u00020\u00032\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\t2\b\b\u0002\u0010\r\u001a\u00020\u000eH&J \u0010\u000f\u001a\u00020\u00032\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\tH&¨\u0006\u0010"}, d2 = {"Lcom/autel/drone/sdk/vmodelx/interfaces/IOTAUpgradeManager;", "", "checkApp", "", "callback", "Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/callback/CommonCallbacks$CompletionCallbackWithParam;", "Lcom/autel/drone/sdk/vmodelx/module/upgrade/bean/ota/CheckResponseBean;", "checkProduct", "pkg_ver", "", "product_model", "product_sn", "registerProduct", "needCheck", "", "registerProducts", "expose_release"})
/* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/vmodelx/interfaces/IOTAUpgradeManager.class */
public interface IOTAUpgradeManager {

    @Metadata(mv = {1, 5, 1}, k = 3, xi = 48)
    /* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/vmodelx/interfaces/IOTAUpgradeManager$DefaultImpls.class */
    public static final class DefaultImpls {
        public static /* synthetic */ void registerProduct$default(IOTAUpgradeManager iOTAUpgradeManager, String str, String str2, String str3, boolean z, int i, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: registerProduct");
            }
            if ((i & 8) != 0) {
                z = true;
            }
            iOTAUpgradeManager.registerProduct(str, str2, str3, z);
        }
    }

    void registerProduct(@NotNull String str, @NotNull String str2, @NotNull String str3, boolean z);

    void registerProducts(@NotNull String str, @NotNull String str2, @NotNull String str3);

    void checkProduct(@NotNull String str, @NotNull String str2, @NotNull String str3);

    void checkApp(@NotNull CommonCallbacks.CompletionCallbackWithParam<CheckResponseBean> completionCallbackWithParam);
}
