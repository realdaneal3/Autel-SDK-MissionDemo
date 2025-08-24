package com.autel.drone.sdk.vmodelx.interfaces;

import com.autel.drone.sdk.libbase.error.IAutelCode;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.callback.CommonCallbacks;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.nest.bean.rtk.NestRtkStatusNotifyBean;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.rtk.bean.RtkReportBean;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.rtk.enums.RTKSignalEnum;
import io.netty.handler.ssl.SslContext;
import java.util.ArrayList;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv = {1, 5, 1}, k = 1, xi = 48, d1 = {"��J\n\u0002\u0018\u0002\n\u0002\u0010��\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n��\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\b\b&\u0018��2\u00020\u0001:\u0002,-B\u0005¢\u0006\u0002\u0010\u0002J*\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u00112\b\u0010\u0013\u001a\u0004\u0018\u00010\u00112\u0006\u0010\u0014\u001a\u00020\u0015H&J0\u0010\u0016\u001a\u00020\u000f2\u0006\u0010\u0017\u001a\u00020\u00112\u0006\u0010\u0018\u001a\u00020\u00112\u0006\u0010\u0019\u001a\u00020\u00112\u0006\u0010\u001a\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\u0015H&J\u0018\u0010\u001b\u001a\u00020\u000f2\u0006\u0010\u001c\u001a\u00020\u00042\u0006\u0010\u0014\u001a\u00020\u001dH&J\r\u0010\u001e\u001a\u00020\u000fH ¢\u0006\u0002\b\u001fJ\b\u0010 \u001a\u00020\u0004H&J\u0010\u0010!\u001a\u00020\u000f2\u0006\u0010\"\u001a\u00020#H&J \u0010$\u001a\u00020\u000f2\u0006\u0010%\u001a\u00020&2\u0006\u0010'\u001a\u00020&2\u0006\u0010(\u001a\u00020&H&J\u0018\u0010)\u001a\u00020\u000f2\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\u0014\u001a\u00020\u001dH&J\u0010\u0010*\u001a\u00020\u000f2\u0006\u0010\"\u001a\u00020#H&J\u0018\u0010+\u001a\u00020\u000f2\u0006\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0014\u001a\u00020\u001dH&R\u001a\u0010\u0003\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\b\u0003\u0010\u0005\"\u0004\b\u0006\u0010\u0007R\u001c\u0010\b\u001a\u0004\u0018\u00010\tX\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\r¨\u0006."}, d2 = {"Lcom/autel/drone/sdk/vmodelx/interfaces/IRTKManager;", "", "()V", "isQianxun", "", "()Z", "setQianxun", "(Z)V", "rtkSignalEnum", "Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/rtk/enums/RTKSignalEnum;", "getRtkSignalEnum", "()Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/rtk/enums/RTKSignalEnum;", "setRtkSignalEnum", "(Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/rtk/enums/RTKSignalEnum;)V", "autherNetRtk", "", "userName", "", "password", "mountPoint", "callback", "Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/callback/CommonCallbacks$CompletionCallback;", "autherQianxunRtk", SslContext.ALIAS, "secret", "deviceType", "deviceId", "enableRTKLocation", "isEnabled", "Lcom/autel/drone/sdk/vmodelx/interfaces/IRTKManager$ChangeRTKConfigCallback;", "initRtk", "initRtk$expose_release", "isenableRTKLocation", "registerRtkInfoCallBack", "mRtkCallBackReportInfo", "Lcom/autel/drone/sdk/vmodelx/interfaces/IRTKManager$RTKReportInfoCallback;", "switchNestRtkMode", "rtkLat", "", "rtkLng", "altitude", "switchRTKSignalEnum", "unRegisterRtkInfoCallBack", "updateNetRtkType", "ChangeRTKConfigCallback", "RTKReportInfoCallback", "expose_release"})
/* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/vmodelx/interfaces/IRTKManager.class */
public abstract class IRTKManager {
    private boolean isQianxun;

    @Nullable
    private RTKSignalEnum rtkSignalEnum = RTKSignalEnum.UNKNOWN;

    @Metadata(mv = {1, 5, 1}, k = 1, xi = 48, d1 = {"��,\n\u0002\u0018\u0002\n\u0002\u0010��\n��\n\u0002\u0010\u0002\n��\n\u0002\u0018\u0002\n��\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n��\n\u0002\u0010\u000e\n\u0002\b\u0002\bf\u0018��2\u00020\u0001J\u0018\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H&J\u001a\u0010\b\u001a\u00020\u00032\u0006\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\fH&J\b\u0010\r\u001a\u00020\u0003H&¨\u0006\u000e"}, d2 = {"Lcom/autel/drone/sdk/vmodelx/interfaces/IRTKManager$ChangeRTKConfigCallback;", "", "onNeedAuterInfo", "", "singnalEnum", "Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/rtk/enums/RTKSignalEnum;", "isQianxun", "", "onUpdateConfigFailure", "error", "Lcom/autel/drone/sdk/libbase/error/IAutelCode;", "msg", "", "onUpdateConfigSuccess", "expose_release"})
    /* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/vmodelx/interfaces/IRTKManager$ChangeRTKConfigCallback.class */
    public interface ChangeRTKConfigCallback {
        void onNeedAuterInfo(@NotNull RTKSignalEnum rTKSignalEnum, boolean z);

        void onUpdateConfigSuccess();

        void onUpdateConfigFailure(@NotNull IAutelCode iAutelCode, @Nullable String str);
    }

    @Metadata(mv = {1, 5, 1}, k = 1, xi = 48, d1 = {"��,\n\u0002\u0018\u0002\n\u0002\u0010��\n��\n\u0002\u0010\u0002\n��\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018��2\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\u0018\u0010\u0006\u001a\u00020\u00032\u000e\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\bH&J\u0010\u0010\n\u001a\u00020\u00032\u0006\u0010\u000b\u001a\u00020\fH&J\b\u0010\r\u001a\u00020\u0003H&¨\u0006\u000e"}, d2 = {"Lcom/autel/drone/sdk/vmodelx/interfaces/IRTKManager$RTKReportInfoCallback;", "", "onNestRtkReportInfo", "", "nestRtkReportInfo", "Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/nest/bean/rtk/NestRtkStatusNotifyBean;", "onRtkMountPointList", "list", "Ljava/util/ArrayList;", "", "onRtkReportInfo", "reportInfo", "Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/rtk/bean/RtkReportBean;", "onRtkUnConnected", "expose_release"})
    /* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/vmodelx/interfaces/IRTKManager$RTKReportInfoCallback.class */
    public interface RTKReportInfoCallback {
        void onRtkUnConnected();

        void onRtkMountPointList(@Nullable ArrayList<String> arrayList);

        void onRtkReportInfo(@NotNull RtkReportBean rtkReportBean);

        void onNestRtkReportInfo(@NotNull NestRtkStatusNotifyBean nestRtkStatusNotifyBean);
    }

    public final boolean isQianxun() {
        return this.isQianxun;
    }

    public final void setQianxun(boolean z) {
        this.isQianxun = z;
    }

    @Nullable
    public final RTKSignalEnum getRtkSignalEnum() {
        return this.rtkSignalEnum;
    }

    public final void setRtkSignalEnum(@Nullable RTKSignalEnum rTKSignalEnum) {
        this.rtkSignalEnum = rTKSignalEnum;
    }

    public abstract void initRtk$expose_release();

    public abstract void updateNetRtkType(boolean z, @NotNull ChangeRTKConfigCallback changeRTKConfigCallback);

    public abstract void enableRTKLocation(boolean z, @NotNull ChangeRTKConfigCallback changeRTKConfigCallback);

    public abstract boolean isenableRTKLocation();

    public abstract void switchRTKSignalEnum(@NotNull RTKSignalEnum rTKSignalEnum, @NotNull ChangeRTKConfigCallback changeRTKConfigCallback);

    public abstract void switchNestRtkMode(double d, double d2, double d3);

    public abstract void autherNetRtk(@NotNull String str, @NotNull String str2, @Nullable String str3, @NotNull CommonCallbacks.CompletionCallback completionCallback);

    public abstract void autherQianxunRtk(@NotNull String str, @NotNull String str2, @NotNull String str3, @NotNull String str4, @NotNull CommonCallbacks.CompletionCallback completionCallback);

    public abstract void registerRtkInfoCallBack(@NotNull RTKReportInfoCallback rTKReportInfoCallback);

    public abstract void unRegisterRtkInfoCallBack(@NotNull RTKReportInfoCallback rTKReportInfoCallback);
}
