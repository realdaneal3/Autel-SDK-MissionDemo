package com.autel.drone.sdk.vmodelx.interfaces;

import android.content.Context;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv = {1, 5, 1}, k = 1, xi = 48, d1 = {"��8\n\u0002\u0018\u0002\n\u0002\u0010��\n��\n\u0002\u0010\u0002\n��\n\u0002\u0018\u0002\n��\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n��\n\u0002\u0010\u000b\n��\n\u0002\u0018\u0002\n��\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018��2\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&J\b\u0010\u0004\u001a\u00020\u0005H&J\b\u0010\u0006\u001a\u00020\u0007H&J2\u0010\b\u001a\u00020\u00032\u0006\u0010\t\u001a\u00020\n2\b\b\u0002\u0010\u000b\u001a\u00020\f2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u000e2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0010H&J\b\u0010\u0011\u001a\u00020\fH&J\b\u0010\u0012\u001a\u00020\u0003H&¨\u0006\u0013"}, d2 = {"Lcom/autel/drone/sdk/vmodelx/interfaces/ISDKManager;", "", "destroy", "", "getDeviceManager", "Lcom/autel/drone/sdk/vmodelx/interfaces/IDeviceManager;", "getSDKVersion", "", "init", "ctx", "Landroid/content/Context;", "debug", "", "storage", "Lcom/autel/drone/sdk/vmodelx/interfaces/IAutelStorage;", "log", "Lcom/autel/drone/sdk/vmodelx/interfaces/IAutelLog;", "isRegistered", "registerApp", "expose_release"})
/* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/vmodelx/interfaces/ISDKManager.class */
public interface ISDKManager {

    @Metadata(mv = {1, 5, 1}, k = 3, xi = 48)
    /* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/vmodelx/interfaces/ISDKManager$DefaultImpls.class */
    public static final class DefaultImpls {
        public static /* synthetic */ void init$default(ISDKManager iSDKManager, Context context, boolean z, IAutelStorage iAutelStorage, IAutelLog iAutelLog, int i, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: init");
            }
            if ((i & 2) != 0) {
                z = false;
            }
            if ((i & 4) != 0) {
                iAutelStorage = null;
            }
            if ((i & 8) != 0) {
                iAutelLog = null;
            }
            iSDKManager.init(context, z, iAutelStorage, iAutelLog);
        }
    }

    void init(@NotNull Context context, boolean z, @Nullable IAutelStorage iAutelStorage, @Nullable IAutelLog iAutelLog);

    void registerApp();

    boolean isRegistered();

    void destroy();

    @NotNull
    String getSDKVersion();

    @NotNull
    IDeviceManager getDeviceManager();
}
