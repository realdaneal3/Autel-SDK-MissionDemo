package com.autel.drone.sdk.vmodelx.manager;

import android.os.Build;
import com.autel.drone.sdk.libbase.error.IAutelCode;
import com.autel.drone.sdk.log.SDKLog;
import com.autel.drone.sdk.pbprotocol.ProtoProtocol;
import com.autel.drone.sdk.pbprotocol.constants.Constants;
import com.autel.drone.sdk.vmodelx.SDKManager;
import com.autel.drone.sdk.vmodelx.interfaces.IAutelDroneDevice;
import com.autel.drone.sdk.vmodelx.interfaces.IBaseDevice;
import com.autel.drone.sdk.vmodelx.interfaces.IKeyManager;
import com.autel.drone.sdk.vmodelx.interfaces.IUpgradeManager;
import com.autel.drone.sdk.vmodelx.manager.DeviceManager;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.callback.CommonCallbacks;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.key.AirLinkKey;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.key.UpgradeServiceKey;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.key.base.AutelActionKeyInfo;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.key.base.AutelKey;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.key.base.KeyTools;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.alink.enums.HighSpeedEnum;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.common.bean.DroneVersionItemBean;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.upgrade.bean.UpgradeCheckBean;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.upgrade.bean.UpgradeExecuteReqBean;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.upgrade.bean.UpgradeQueryBean;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.upgrade.bean.UpgradeResultBean;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.upgrade.enums.UpgradeClientTypeEnum;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.upgrade.enums.UpgradeStateEnum;
import com.autel.drone.sdk.vmodelx.module.fileservice.FileConstants;
import com.autel.drone.sdk.vmodelx.module.fileservice.FileTransmitListener;
import com.autel.drone.sdk.vmodelx.module.fileservice.FileTypeEnum;
import com.autel.drone.sdk.vmodelx.module.fileservice.FileUtils;
import com.autel.drone.sdk.vmodelx.utils.MicroFtpUtil;
import com.autel.drone.sdk.vmodelx.utils.ToastUtils;
import com.autel.drone.sdk.vmodelx.utils.UDiskCheckUtils;
import java.io.File;
import java.io.IOException;
import java.security.NoSuchAlgorithmException;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv = {1, 5, 1}, k = 1, xi = 48, d1 = {"��p\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0010\b\n��\n\u0002\u0018\u0002\n��\n\u0002\u0010\u000e\n��\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n��\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\n\u0018�� ;2\u00020\u0001:\u0001;B\u0005¢\u0006\u0002\u0010\u0002J\u0006\u0010\u0010\u001a\u00020\u0011J\u0006\u0010\u0012\u001a\u00020\u0011J\u0014\u0010\u0013\u001a\u00020\u00112\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00160\u0015J\n\u0010\u0017\u001a\u0004\u0018\u00010\u0018H\u0002J\u0010\u0010\u0019\u001a\u00020��2\u0006\u0010\u0003\u001a\u00020\u0004H\u0016J\u0006\u0010\u001a\u001a\u00020\u001bJ\u0010\u0010\u001c\u001a\u00020\u00112\u0006\u0010\u001d\u001a\u00020\u001eH\u0002J\u0018\u0010\u001f\u001a\u00020\u00112\u0006\u0010 \u001a\u00020\u001b2\u0006\u0010!\u001a\u00020\u000fH\u0002J\u001c\u0010\u001f\u001a\u00020\u00112\u0006\u0010!\u001a\u00020\u000f2\f\u0010\"\u001a\b\u0012\u0004\u0012\u00020\u000b0\u0015J\u0010\u0010#\u001a\u00020\u00112\u0006\u0010\u001d\u001a\u00020\u001eH\u0016J\u0018\u0010$\u001a\u00020\u00112\u0006\u0010%\u001a\u00020\u000f2\u0006\u0010!\u001a\u00020\u000fH\u0002J$\u0010$\u001a\u00020\u00112\u0006\u0010%\u001a\u00020\u000f2\u0006\u0010!\u001a\u00020\u000f2\f\u0010&\u001a\b\u0012\u0004\u0012\u00020'0\u0015J\u001a\u0010(\u001a\u00020\u00112\u0012\u0010)\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020+0*0\nJ\u0006\u0010,\u001a\u00020\u0011J\u0014\u0010,\u001a\u00020\u00112\f\u0010)\u001a\b\u0012\u0004\u0012\u00020'0\u0015J\u0014\u0010-\u001a\u00020\u00112\f\u0010.\u001a\b\u0012\u0004\u0012\u00020'0\u0015J\u0014\u0010/\u001a\u00020\u00112\f\u00100\u001a\b\u0012\u0004\u0012\u00020'0\u0015J\u0014\u00101\u001a\u00020\u00112\f\u0010)\u001a\b\u0012\u0004\u0012\u0002020\u0015J\u001c\u00103\u001a\u00020\u00112\u0006\u00104\u001a\u00020\u000b2\f\u0010&\u001a\b\u0012\u0004\u0012\u00020'0\u0015J\u0018\u00103\u001a\u00020\u00112\u0006\u00104\u001a\u00020\u000b2\u0006\u0010\u001d\u001a\u00020\u001eH\u0002J\u0016\u00105\u001a\u00020\u00112\f\u0010)\u001a\b\u0012\u0004\u0012\u00020\u000b0\nH\u0016J\u0016\u00106\u001a\u00020\u00112\f\u0010)\u001a\b\u0012\u0004\u0012\u00020\r0\nH\u0016J\u001c\u00107\u001a\u00020\u00112\u0006\u00108\u001a\u00020\u00162\f\u00109\u001a\b\u0012\u0004\u0012\u00020'0\u0015J\b\u0010:\u001a\u00020\u0011H\u0016R\u001a\u0010\u0003\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\u0016\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\nX\u0082\u000e¢\u0006\u0002\n��R\u0016\u0010\f\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\nX\u0082\u000e¢\u0006\u0002\n��R\u0010\u0010\u000e\u001a\u0004\u0018\u00010\u000fX\u0082\u000e¢\u0006\u0002\n��¨\u0006<"}, d2 = {"Lcom/autel/drone/sdk/vmodelx/manager/UpgradeManger;", "Lcom/autel/drone/sdk/vmodelx/interfaces/IUpgradeManager;", "()V", "clientType", "Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/upgrade/enums/UpgradeClientTypeEnum;", "getClientType", "()Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/upgrade/enums/UpgradeClientTypeEnum;", "setClientType", "(Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/upgrade/enums/UpgradeClientTypeEnum;)V", "mProgressCallback", "Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/callback/CommonCallbacks$KeyListener;", "", "mResultCallback", "Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/upgrade/bean/UpgradeResultBean;", "sdPath", "", "cancelUpgradeComponentCheck", "", "exitHighSeedMode", "getHighSeedMode", "getHighSpeedModeCallback", "Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/callback/CommonCallbacks$CompletionCallbackWithParam;", "Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/alink/enums/HighSpeedEnum;", "getKeyManager", "Lcom/autel/drone/sdk/vmodelx/interfaces/IKeyManager;", "init", "isForceUpgrade", "", "performEnter", "file", "Ljava/io/File;", "performKeyUpgradeExecute", "force", "fileName", "upgradeExecuteCallback", "performSystemUpgrade", "performUpgradeCheck", "MD5", "upgradeTransferCallback", "Ljava/lang/Void;", "performUpgradeComponentCheck", "callback", "", "Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/common/bean/DroneVersionItemBean;", "performUpgradeComponentRecover", "performUpgradeEnter", "upgradeEnterCallback", "performUpgradeQuery", "queryCallback", "performUpgradeStateQuery", "Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/upgrade/enums/UpgradeStateEnum;", "performUpgradeTransfer", "progress", "registerUpgradeProgress", "registerUpgradeResult", "setHighSeedMode", "highSpeed", "setHighSpeedModeCallback", "unInit", "Companion", "expose_release"})
/* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/vmodelx/manager/UpgradeManger.class */
public final class UpgradeManger implements IUpgradeManager {

    @NotNull
    public static final Companion Companion = new Companion(null);

    @NotNull
    private static final String TAG = "MSDK_PROTO";

    @Nullable
    private String sdPath;

    @Nullable
    private CommonCallbacks.KeyListener<Integer> mProgressCallback;

    @Nullable
    private CommonCallbacks.KeyListener<UpgradeResultBean> mResultCallback;

    @NotNull
    private UpgradeClientTypeEnum clientType = UpgradeClientTypeEnum.CLIENT_TYPE_GND;

    @Metadata(mv = {1, 5, 1}, k = 1, xi = 48, d1 = {"��\u0012\n\u0002\u0018\u0002\n\u0002\u0010��\n\u0002\b\u0002\n\u0002\u0010\u000e\n��\b\u0086\u0003\u0018��2\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n��¨\u0006\u0005"}, d2 = {"Lcom/autel/drone/sdk/vmodelx/manager/UpgradeManger$Companion;", "", "()V", "TAG", "", "expose_release"})
    /* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/vmodelx/manager/UpgradeManger$Companion.class */
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    private final IKeyManager getKeyManager() {
        IBaseDevice firstDroneUpgradeDevice;
        IBaseDevice firstRemoteUpgradeDevice;
        UpgradeClientTypeEnum upgradeClientTypeEnum = this.clientType;
        if (upgradeClientTypeEnum == UpgradeClientTypeEnum.CLIENT_TYPE_GND) {
            DeviceManager.Companion companion = DeviceManager.Companion;
            if (companion.getDeviceManager().getFirstRemoteUpgradeDevice() == null || (firstRemoteUpgradeDevice = companion.getDeviceManager().getFirstRemoteUpgradeDevice()) == null) {
                return null;
            }
            return firstRemoteUpgradeDevice.getKeyManager();
        }
        if (upgradeClientTypeEnum != UpgradeClientTypeEnum.CLIENT_TYPE_SKY) {
            return null;
        }
        DeviceManager.Companion companion2 = DeviceManager.Companion;
        if (companion2.getDeviceManager().getFirstDroneUpgradeDevice() == null || (firstDroneUpgradeDevice = companion2.getDeviceManager().getFirstDroneUpgradeDevice()) == null) {
            return null;
        }
        return firstDroneUpgradeDevice.getKeyManager();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void performEnter(final File file) {
        AutelKey.ActionKey actionKeyCreateKey = KeyTools.createKey((AutelActionKeyInfo) UpgradeServiceKey.INSTANCE.getKeyUpgradeEnter());
        Intrinsics.checkNotNullExpressionValue(actionKeyCreateKey, "createKey(KeyUpgradeEnter)");
        UpgradeQueryBean upgradeQueryBean = new UpgradeQueryBean(null, 1, null);
        upgradeQueryBean.setClientType(this.clientType);
        IKeyManager keyManager = getKeyManager();
        if (keyManager == null) {
            return;
        }
        keyManager.performAction(actionKeyCreateKey, upgradeQueryBean, new CommonCallbacks.CompletionCallbackWithParam<Void>() { // from class: com.autel.drone.sdk.vmodelx.manager.UpgradeManger.performEnter.1
            @Override // com.autel.drone.sdk.vmodelx.manager.keyvalue.callback.CommonCallbacks.CompletionCallbackWithParam
            public void onFailure(@NotNull IAutelCode iAutelCode, @Nullable String str) {
                Intrinsics.checkNotNullParameter(iAutelCode, "error");
                ToastUtils.INSTANCE.showToast("performEnter error is " + iAutelCode.getCode() + " msg is " + str);
                SDKLog.i("SystemUpgrade", "performEnter error is " + iAutelCode.getCode() + " msg is " + str);
            }

            @Override // com.autel.drone.sdk.vmodelx.manager.keyvalue.callback.CommonCallbacks.CompletionCallbackWithParam
            public void onSuccess(@Nullable Void r7) {
                if (UpgradeManger.this.getClientType() == UpgradeClientTypeEnum.CLIENT_TYPE_GND) {
                    UpgradeManger.this.performUpgradeTransfer(100, file);
                    return;
                }
                SDKLog.i("SystemUpgrade", "performEnter success uploadOTAFile is ");
                final File file2 = file;
                FileTypeEnum fileTypeEnum = FileTypeEnum.OTA;
                final UpgradeManger upgradeManger = UpgradeManger.this;
                MicroFtpUtil.uploadOTAFile(file2, FileConstants.OTA_PATH, fileTypeEnum, new FileTransmitListener<String>() { // from class: com.autel.drone.sdk.vmodelx.manager.UpgradeManger$performEnter$1$onSuccess$1
                    @Override // com.autel.drone.sdk.vmodelx.module.fileservice.FileTransmitListener
                    public void onSuccess(@NotNull String str) throws NoSuchAlgorithmException, IOException {
                        Intrinsics.checkNotNullParameter(str, "result");
                        upgradeManger.performUpgradeTransfer(100, file2);
                        SDKLog.i("SystemUpgrade", "performEnter MicroFtpUtil.uploadOTAFile onSuccess");
                        UpgradeManger upgradeManger2 = upgradeManger;
                        String strMd5sum = FileUtils.md5sum(file2);
                        Intrinsics.checkNotNullExpressionValue(strMd5sum, "md5sum(file)");
                        upgradeManger2.performUpgradeCheck(strMd5sum, "/mnt/update/package/" + file2.getName());
                    }

                    public void onProgress(long j, long j2, long j3) {
                        int i = (int) ((j * 100) / j2);
                        upgradeManger.performUpgradeTransfer(i, file2);
                        SDKLog.i("SystemUpgrade", "performEnter onProgress " + i);
                    }

                    @Override // com.autel.drone.sdk.vmodelx.module.fileservice.FileTransmitListener
                    public void onFailed(@NotNull String str) {
                        Intrinsics.checkNotNullParameter(str, "statusCodeNew");
                        ToastUtils.INSTANCE.showToast("uploadOTAFile error is " + str);
                    }

                    @Override // com.autel.drone.sdk.vmodelx.module.fileservice.FileTransmitListener
                    public /* bridge */ /* synthetic */ void onProgress(long j, long j2, Long l) {
                        onProgress(j, j2, l.longValue());
                    }
                });
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void performUpgradeTransfer(final int i, final File file) {
        AutelKey.ActionKey actionKeyCreateKey = KeyTools.createKey((AutelActionKeyInfo) UpgradeServiceKey.INSTANCE.getKeyUpgradeTransfer());
        Intrinsics.checkNotNullExpressionValue(actionKeyCreateKey, "createKey(KeyUpgradeTransfer)");
        IKeyManager keyManager = getKeyManager();
        if (keyManager == null) {
            return;
        }
        keyManager.performAction(actionKeyCreateKey, Integer.valueOf(i), new CommonCallbacks.CompletionCallbackWithParam<Void>() { // from class: com.autel.drone.sdk.vmodelx.manager.UpgradeManger.performUpgradeTransfer.1
            @Override // com.autel.drone.sdk.vmodelx.manager.keyvalue.callback.CommonCallbacks.CompletionCallbackWithParam
            public void onFailure(@NotNull IAutelCode iAutelCode, @Nullable String str) {
                Intrinsics.checkNotNullParameter(iAutelCode, "error");
                ToastUtils.INSTANCE.showToast("performUpgradeTransfer error is " + iAutelCode.getCode() + " msg is " + str);
                SDKLog.i("SystemUpgrade", "performUpgradeTransfer error is " + iAutelCode.getCode() + " msg is " + str);
            }

            @Override // com.autel.drone.sdk.vmodelx.manager.keyvalue.callback.CommonCallbacks.CompletionCallbackWithParam
            public void onSuccess(@Nullable Void r7) throws NoSuchAlgorithmException, IOException {
                if (UpgradeManger.this.getClientType() != UpgradeClientTypeEnum.CLIENT_TYPE_GND) {
                    if (i == 100) {
                        ToastUtils.INSTANCE.showToast("performUpgradeTransfer 100% finish");
                        return;
                    }
                    return;
                }
                ToastUtils.INSTANCE.showToast("performUpgradeTransfer 100% finish");
                UpgradeManger upgradeManger = UpgradeManger.this;
                String strMd5sum = FileUtils.md5sum(file);
                Intrinsics.checkNotNullExpressionValue(strMd5sum, "md5sum(file)");
                String absolutePath = file.getAbsolutePath();
                Intrinsics.checkNotNullExpressionValue(absolutePath, "file.absolutePath");
                upgradeManger.performUpgradeCheck(strMd5sum, absolutePath);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void performUpgradeCheck(String str, final String str2) {
        AutelKey.ActionKey actionKeyCreateKey = KeyTools.createKey((AutelActionKeyInfo) UpgradeServiceKey.INSTANCE.getKeyUpgradeCheck());
        Intrinsics.checkNotNullExpressionValue(actionKeyCreateKey, "createKey(KeyUpgradeCheck)");
        UpgradeCheckBean upgradeCheckBean = new UpgradeCheckBean(null, null, 3, null);
        SDKLog.i("SystemUpgrade", "MD5 is " + str);
        upgradeCheckBean.setMD5(str);
        upgradeCheckBean.setFilename(str2);
        SDKLog.i("SystemUpgrade", "param.filename is " + upgradeCheckBean + ".filename");
        IKeyManager keyManager = getKeyManager();
        if (keyManager == null) {
            return;
        }
        keyManager.performAction(actionKeyCreateKey, upgradeCheckBean, new CommonCallbacks.CompletionCallbackWithParam<Void>() { // from class: com.autel.drone.sdk.vmodelx.manager.UpgradeManger.performUpgradeCheck.1
            @Override // com.autel.drone.sdk.vmodelx.manager.keyvalue.callback.CommonCallbacks.CompletionCallbackWithParam
            public void onFailure(@NotNull IAutelCode iAutelCode, @Nullable String str3) {
                Intrinsics.checkNotNullParameter(iAutelCode, "error");
                ToastUtils.INSTANCE.showToast("performUpgradeCheck error is " + iAutelCode.getCode() + " msg is " + str3);
                SDKLog.i("SystemUpgrade", "performUpgradeCheck error is " + iAutelCode.getCode() + " msg is " + str3);
            }

            @Override // com.autel.drone.sdk.vmodelx.manager.keyvalue.callback.CommonCallbacks.CompletionCallbackWithParam
            public void onSuccess(@Nullable Void r5) {
                SDKLog.i("SystemUpgrade", "performKeyUpgradeExecute onSuccess " + str2);
                UpgradeManger upgradeManger = this;
                upgradeManger.performKeyUpgradeExecute(upgradeManger.isForceUpgrade(), str2);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void performKeyUpgradeExecute(boolean z, String str) {
        AutelKey.ActionKey actionKeyCreateKey = KeyTools.createKey((AutelActionKeyInfo) UpgradeServiceKey.INSTANCE.getKeyUpgradeExecute());
        Intrinsics.checkNotNullExpressionValue(actionKeyCreateKey, "createKey(KeyUpgradeExecute)");
        UpgradeExecuteReqBean upgradeExecuteReqBean = new UpgradeExecuteReqBean(false, null, 3, null);
        upgradeExecuteReqBean.setForce(z);
        upgradeExecuteReqBean.setFilename(str);
        IKeyManager keyManager = getKeyManager();
        if (keyManager == null) {
            return;
        }
        keyManager.performAction(actionKeyCreateKey, upgradeExecuteReqBean, new CommonCallbacks.CompletionCallbackWithParam<Integer>() { // from class: com.autel.drone.sdk.vmodelx.manager.UpgradeManger.performKeyUpgradeExecute.1
            @Override // com.autel.drone.sdk.vmodelx.manager.keyvalue.callback.CommonCallbacks.CompletionCallbackWithParam
            public void onFailure(@NotNull IAutelCode iAutelCode, @Nullable String str2) {
                Intrinsics.checkNotNullParameter(iAutelCode, "error");
                ToastUtils.INSTANCE.showToast("performKeyUpgradeExecute error is " + iAutelCode.getCode() + " msg is " + str2);
            }

            @Override // com.autel.drone.sdk.vmodelx.manager.keyvalue.callback.CommonCallbacks.CompletionCallbackWithParam
            public void onSuccess(@Nullable Integer num) {
                ToastUtils.INSTANCE.showToast("performKeyUpgradeExecute successful ");
            }
        });
    }

    @NotNull
    public final UpgradeClientTypeEnum getClientType() {
        return this.clientType;
    }

    public final void setClientType(@NotNull UpgradeClientTypeEnum upgradeClientTypeEnum) {
        Intrinsics.checkNotNullParameter(upgradeClientTypeEnum, "<set-?>");
        this.clientType = upgradeClientTypeEnum;
    }

    @Override // com.autel.drone.sdk.vmodelx.interfaces.IUpgradeManager
    @NotNull
    public UpgradeManger init(@NotNull UpgradeClientTypeEnum upgradeClientTypeEnum) {
        Intrinsics.checkNotNullParameter(upgradeClientTypeEnum, "clientType");
        this.clientType = upgradeClientTypeEnum;
        if (Build.VERSION.SDK_INT >= 24) {
            this.sdPath = UDiskCheckUtils.uDiskName(SDKManager.Companion.get().getSContext());
        }
        if (upgradeClientTypeEnum == UpgradeClientTypeEnum.CLIENT_TYPE_GND) {
            DeviceManager.Companion.getDeviceManager().createRemoterUpgradeDevice();
            SDKLog.i("SystemUpgrade", "createRemoterUpgradeDevice");
        } else if (upgradeClientTypeEnum == UpgradeClientTypeEnum.CLIENT_TYPE_SKY) {
            DeviceManager.Companion.getDeviceManager().createDroneUpgradeDevice();
            SDKLog.i("SystemUpgrade", "createDroneUpgradeDevice");
        }
        return this;
    }

    @Override // com.autel.drone.sdk.vmodelx.interfaces.IUpgradeManager
    public void registerUpgradeProgress(@NotNull CommonCallbacks.KeyListener<Integer> keyListener) {
        IKeyManager keyManager;
        Intrinsics.checkNotNullParameter(keyListener, "callback");
        AutelKey autelKeyCreateKey = KeyTools.createKey(UpgradeServiceKey.INSTANCE.getKeyUpgradeProgress());
        Intrinsics.checkNotNullExpressionValue(autelKeyCreateKey, "createKey(KeyUpgradeProgress)");
        this.mProgressCallback = keyListener;
        if (keyListener == null || (keyManager = getKeyManager()) == null) {
            return;
        }
        keyManager.listen(autelKeyCreateKey, keyListener);
    }

    @Override // com.autel.drone.sdk.vmodelx.interfaces.IUpgradeManager
    public void registerUpgradeResult(@NotNull CommonCallbacks.KeyListener<UpgradeResultBean> keyListener) {
        IKeyManager keyManager;
        Intrinsics.checkNotNullParameter(keyListener, "callback");
        AutelKey autelKeyCreateKey = KeyTools.createKey(UpgradeServiceKey.INSTANCE.getKeyUpgradeResult());
        Intrinsics.checkNotNullExpressionValue(autelKeyCreateKey, "createKey(KeyUpgradeResult)");
        this.mResultCallback = keyListener;
        if (keyListener == null || (keyManager = getKeyManager()) == null) {
            return;
        }
        keyManager.listen(autelKeyCreateKey, keyListener);
    }

    @Override // com.autel.drone.sdk.vmodelx.interfaces.IUpgradeManager
    public void unInit() {
        ProtoProtocol protoProtocol;
        ProtoProtocol protoProtocol2;
        IKeyManager keyManager;
        IKeyManager keyManager2;
        UpgradeServiceKey upgradeServiceKey = UpgradeServiceKey.INSTANCE;
        AutelKey autelKeyCreateKey = KeyTools.createKey(upgradeServiceKey.getKeyUpgradeProgress());
        Intrinsics.checkNotNullExpressionValue(autelKeyCreateKey, "createKey(KeyUpgradeProgress)");
        if (this.mProgressCallback != null && (keyManager2 = getKeyManager()) != null) {
            keyManager2.cancelListen(autelKeyCreateKey, this.mProgressCallback);
        }
        AutelKey autelKeyCreateKey2 = KeyTools.createKey(upgradeServiceKey.getKeyUpgradeResult());
        Intrinsics.checkNotNullExpressionValue(autelKeyCreateKey2, "createKey(KeyUpgradeResult)");
        if (this.mResultCallback != null && (keyManager = getKeyManager()) != null) {
            keyManager.cancelListen(autelKeyCreateKey2, this.mResultCallback);
        }
        UpgradeClientTypeEnum upgradeClientTypeEnum = this.clientType;
        UpgradeClientTypeEnum upgradeClientTypeEnum2 = UpgradeClientTypeEnum.CLIENT_TYPE_GND;
        if (upgradeClientTypeEnum == upgradeClientTypeEnum2) {
            DeviceManager.Companion companion = DeviceManager.Companion;
            IBaseDevice firstRemoteUpgradeDevice = companion.getDeviceManager().getFirstRemoteUpgradeDevice();
            if (firstRemoteUpgradeDevice != null && (protoProtocol2 = firstRemoteUpgradeDevice.getProtoProtocol()) != null) {
                protoProtocol2.release();
            }
            if (companion.getDeviceManager().getRemoteUpgradeDevices().size() > 0) {
                companion.getDeviceManager().getRemoteUpgradeDevices().remove(0);
                return;
            }
            return;
        }
        if (upgradeClientTypeEnum == upgradeClientTypeEnum2) {
            DeviceManager.Companion companion2 = DeviceManager.Companion;
            IBaseDevice firstDroneUpgradeDevice = companion2.getDeviceManager().getFirstDroneUpgradeDevice();
            if (firstDroneUpgradeDevice != null && (protoProtocol = firstDroneUpgradeDevice.getProtoProtocol()) != null) {
                protoProtocol.release();
            }
            if (companion2.getDeviceManager().getDroneUpgradeDevices().size() > 0) {
                companion2.getDeviceManager().getDroneUpgradeDevices().remove(0);
            }
        }
    }

    @Override // com.autel.drone.sdk.vmodelx.interfaces.IUpgradeManager
    public void performSystemUpgrade(@NotNull final File file) {
        Intrinsics.checkNotNullParameter(file, "file");
        AutelKey.ActionKey actionKeyCreateKey = KeyTools.createKey((AutelActionKeyInfo) UpgradeServiceKey.INSTANCE.getKeyUpgradeQuery());
        Intrinsics.checkNotNullExpressionValue(actionKeyCreateKey, "createKey(KeyUpgradeQuery)");
        if (getKeyManager() == null) {
            ToastUtils.INSTANCE.showToast("KeyManger is null");
            SDKLog.i("SystemUpgrade", "KeyManger is null");
            return;
        }
        UpgradeQueryBean upgradeQueryBean = new UpgradeQueryBean(null, 1, null);
        upgradeQueryBean.setClientType(this.clientType);
        IKeyManager keyManager = getKeyManager();
        if (keyManager == null) {
            return;
        }
        keyManager.performAction(actionKeyCreateKey, upgradeQueryBean, new CommonCallbacks.CompletionCallbackWithParam<Void>() { // from class: com.autel.drone.sdk.vmodelx.manager.UpgradeManger.performSystemUpgrade.1
            @Override // com.autel.drone.sdk.vmodelx.manager.keyvalue.callback.CommonCallbacks.CompletionCallbackWithParam
            public void onSuccess(@Nullable Void r4) {
                UpgradeManger.this.performEnter(file);
                SDKLog.i("SystemUpgrade", "performSystemUpgrade performEnter");
            }

            @Override // com.autel.drone.sdk.vmodelx.manager.keyvalue.callback.CommonCallbacks.CompletionCallbackWithParam
            public void onFailure(@NotNull IAutelCode iAutelCode, @Nullable String str) {
                Intrinsics.checkNotNullParameter(iAutelCode, "error");
                ToastUtils.INSTANCE.showToast("KeyUpgradeQuery error is " + iAutelCode.getCode() + " msg is " + str);
                SDKLog.i("SystemUpgrade", "KeyUpgradeQuery error is " + iAutelCode.getCode() + " msg is " + str);
            }
        });
    }

    public final void performUpgradeQuery(@NotNull CommonCallbacks.CompletionCallbackWithParam<Void> completionCallbackWithParam) {
        Intrinsics.checkNotNullParameter(completionCallbackWithParam, "queryCallback");
        AutelKey.ActionKey actionKeyCreateKey = KeyTools.createKey((AutelActionKeyInfo) UpgradeServiceKey.INSTANCE.getKeyUpgradeQuery());
        Intrinsics.checkNotNullExpressionValue(actionKeyCreateKey, "createKey(KeyUpgradeQuery)");
        if (getKeyManager() == null) {
            ToastUtils.INSTANCE.showToast("KeyManger is null");
            SDKLog.i("SystemUpgrade", "KeyManger is null");
            return;
        }
        UpgradeQueryBean upgradeQueryBean = new UpgradeQueryBean(null, 1, null);
        upgradeQueryBean.setClientType(this.clientType);
        IKeyManager keyManager = getKeyManager();
        if (keyManager == null) {
            return;
        }
        keyManager.performAction(actionKeyCreateKey, upgradeQueryBean, completionCallbackWithParam);
    }

    public final void performUpgradeStateQuery(@NotNull CommonCallbacks.CompletionCallbackWithParam<UpgradeStateEnum> completionCallbackWithParam) {
        Intrinsics.checkNotNullParameter(completionCallbackWithParam, "callback");
        AutelKey.ActionKey actionKeyCreateKey = KeyTools.createKey((AutelActionKeyInfo) UpgradeServiceKey.INSTANCE.getKeyUpgradeStateQuery());
        Intrinsics.checkNotNullExpressionValue(actionKeyCreateKey, "createKey(UpgradeServiceKey.KeyUpgradeStateQuery)");
        IKeyManager keyManager = getKeyManager();
        if (keyManager == null) {
            return;
        }
        keyManager.performAction(actionKeyCreateKey, null, completionCallbackWithParam);
    }

    public final void performUpgradeEnter(@NotNull CommonCallbacks.CompletionCallbackWithParam<Void> completionCallbackWithParam) {
        Intrinsics.checkNotNullParameter(completionCallbackWithParam, "upgradeEnterCallback");
        AutelKey.ActionKey actionKeyCreateKey = KeyTools.createKey((AutelActionKeyInfo) UpgradeServiceKey.INSTANCE.getKeyUpgradeEnter());
        Intrinsics.checkNotNullExpressionValue(actionKeyCreateKey, "createKey(KeyUpgradeEnter)");
        UpgradeQueryBean upgradeQueryBean = new UpgradeQueryBean(null, 1, null);
        upgradeQueryBean.setClientType(this.clientType);
        IKeyManager keyManager = getKeyManager();
        if (keyManager == null) {
            return;
        }
        keyManager.performAction(actionKeyCreateKey, upgradeQueryBean, completionCallbackWithParam);
    }

    public final void performUpgradeTransfer(int i, @NotNull CommonCallbacks.CompletionCallbackWithParam<Void> completionCallbackWithParam) {
        Intrinsics.checkNotNullParameter(completionCallbackWithParam, "upgradeTransferCallback");
        AutelKey.ActionKey actionKeyCreateKey = KeyTools.createKey((AutelActionKeyInfo) UpgradeServiceKey.INSTANCE.getKeyUpgradeTransfer());
        Intrinsics.checkNotNullExpressionValue(actionKeyCreateKey, "createKey(KeyUpgradeTransfer)");
        IKeyManager keyManager = getKeyManager();
        if (keyManager == null) {
            return;
        }
        keyManager.performAction(actionKeyCreateKey, Integer.valueOf(i), completionCallbackWithParam);
    }

    public final void performUpgradeCheck(@NotNull String str, @NotNull String str2, @NotNull CommonCallbacks.CompletionCallbackWithParam<Void> completionCallbackWithParam) {
        Intrinsics.checkNotNullParameter(str, "MD5");
        Intrinsics.checkNotNullParameter(str2, "fileName");
        Intrinsics.checkNotNullParameter(completionCallbackWithParam, "upgradeTransferCallback");
        AutelKey.ActionKey actionKeyCreateKey = KeyTools.createKey((AutelActionKeyInfo) UpgradeServiceKey.INSTANCE.getKeyUpgradeCheck());
        Intrinsics.checkNotNullExpressionValue(actionKeyCreateKey, "createKey(KeyUpgradeCheck)");
        UpgradeCheckBean upgradeCheckBean = new UpgradeCheckBean(null, null, 3, null);
        SDKLog.i("SystemUpgrade", "MD5 is " + str);
        upgradeCheckBean.setMD5(str);
        upgradeCheckBean.setFilename(str2);
        SDKLog.i("SystemUpgrade", "param.filename is " + upgradeCheckBean + ".filename");
        IKeyManager keyManager = getKeyManager();
        if (keyManager == null) {
            return;
        }
        keyManager.performAction(actionKeyCreateKey, upgradeCheckBean, completionCallbackWithParam);
    }

    public final void performUpgradeComponentCheck(@NotNull CommonCallbacks.KeyListener<List<DroneVersionItemBean>> keyListener) {
        Intrinsics.checkNotNullParameter(keyListener, "callback");
        AutelKey autelKeyCreateKey = KeyTools.createKey(UpgradeServiceKey.INSTANCE.getKeyUpgradeComponentCheck());
        Intrinsics.checkNotNullExpressionValue(autelKeyCreateKey, "createKey(KeyUpgradeComponentCheck)");
        IKeyManager keyManager = getKeyManager();
        if (keyManager == null) {
            return;
        }
        keyManager.listen(autelKeyCreateKey, keyListener);
    }

    public final void cancelUpgradeComponentCheck() {
        AutelKey autelKeyCreateKey = KeyTools.createKey(UpgradeServiceKey.INSTANCE.getKeyUpgradeComponentCheck());
        Intrinsics.checkNotNullExpressionValue(autelKeyCreateKey, "createKey(KeyUpgradeComponentCheck)");
        IKeyManager keyManager = getKeyManager();
        if (keyManager == null) {
            return;
        }
        keyManager.cancelListen(autelKeyCreateKey, new CommonCallbacks.KeyListener<List<? extends DroneVersionItemBean>>() { // from class: com.autel.drone.sdk.vmodelx.manager.UpgradeManger.cancelUpgradeComponentCheck.1
            /* renamed from: onValueChange, reason: avoid collision after fix types in other method */
            public void onValueChange2(@Nullable List<DroneVersionItemBean> list, @NotNull List<DroneVersionItemBean> list2) {
                Intrinsics.checkNotNullParameter(list2, "newValue");
                SDKLog.i("SystemUpgrade", "cancelUpgradeComponentCheck ==========");
            }

            @Override // com.autel.drone.sdk.vmodelx.manager.keyvalue.callback.CommonCallbacks.KeyListener
            public /* bridge */ /* synthetic */ void onValueChange(List<? extends DroneVersionItemBean> list, List<? extends DroneVersionItemBean> list2) {
                onValueChange2((List<DroneVersionItemBean>) list, (List<DroneVersionItemBean>) list2);
            }
        });
    }

    public final void performUpgradeComponentRecover() {
        AutelKey.ActionKey actionKeyCreateKey = KeyTools.createKey((AutelActionKeyInfo) UpgradeServiceKey.INSTANCE.getKeyUpgradeComponentRecover());
        Intrinsics.checkNotNullExpressionValue(actionKeyCreateKey, "createKey(KeyUpgradeComponentRecover)");
        IKeyManager keyManager = getKeyManager();
        if (keyManager == null) {
            return;
        }
        keyManager.performAction(actionKeyCreateKey, null, new CommonCallbacks.CompletionCallbackWithParam<Void>() { // from class: com.autel.drone.sdk.vmodelx.manager.UpgradeManger.performUpgradeComponentRecover.1
            @Override // com.autel.drone.sdk.vmodelx.manager.keyvalue.callback.CommonCallbacks.CompletionCallbackWithParam
            public void onFailure(@NotNull IAutelCode iAutelCode, @Nullable String str) {
                Intrinsics.checkNotNullParameter(iAutelCode, "error");
                ToastUtils.INSTANCE.showToast("performUpgradeComponentRecover error is " + iAutelCode.getCode() + " msg is " + str);
            }

            @Override // com.autel.drone.sdk.vmodelx.manager.keyvalue.callback.CommonCallbacks.CompletionCallbackWithParam
            public void onSuccess(@Nullable Void r4) {
                ToastUtils.INSTANCE.showToast("performUpgradeComponentRecover successful ");
            }
        });
    }

    public final void performUpgradeComponentRecover(@NotNull CommonCallbacks.CompletionCallbackWithParam<Void> completionCallbackWithParam) {
        Intrinsics.checkNotNullParameter(completionCallbackWithParam, "callback");
        AutelKey.ActionKey actionKeyCreateKey = KeyTools.createKey((AutelActionKeyInfo) UpgradeServiceKey.INSTANCE.getKeyUpgradeComponentRecover());
        Intrinsics.checkNotNullExpressionValue(actionKeyCreateKey, "createKey(KeyUpgradeComponentRecover)");
        IKeyManager keyManager = getKeyManager();
        if (keyManager == null) {
            return;
        }
        keyManager.performAction(actionKeyCreateKey, null, completionCallbackWithParam);
    }

    public final void setHighSeedMode(@NotNull HighSpeedEnum highSpeedEnum, @NotNull CommonCallbacks.CompletionCallbackWithParam<Void> completionCallbackWithParam) {
        IAutelDroneDevice firstDroneDevice;
        IKeyManager keyManager;
        Intrinsics.checkNotNullParameter(highSpeedEnum, "highSpeed");
        Intrinsics.checkNotNullParameter(completionCallbackWithParam, "setHighSpeedModeCallback");
        SDKLog.i("SystemUpgrade", "UpgradeManger setHighSeedMode highSpeed " + highSpeedEnum.getValue());
        AutelKey.ActionKey actionKeyCreateKey = KeyTools.createKey((AutelActionKeyInfo) AirLinkKey.INSTANCE.getKeyAirlinkControlHighSpeed());
        Intrinsics.checkNotNullExpressionValue(actionKeyCreateKey, "createKey(AirLinkKey.KeyAirlinkControlHighSpeed)");
        DeviceManager.Companion companion = DeviceManager.Companion;
        if (companion.getDeviceManager().getFirstDroneDevice() == null || (firstDroneDevice = companion.getDeviceManager().getFirstDroneDevice()) == null || (keyManager = firstDroneDevice.getKeyManager()) == null) {
            return;
        }
        keyManager.performAction(actionKeyCreateKey, highSpeedEnum, completionCallbackWithParam);
    }

    public final void getHighSeedMode(@NotNull CommonCallbacks.CompletionCallbackWithParam<HighSpeedEnum> completionCallbackWithParam) {
        IAutelDroneDevice firstDroneDevice;
        IKeyManager keyManager;
        Intrinsics.checkNotNullParameter(completionCallbackWithParam, "getHighSpeedModeCallback");
        AutelKey.ActionKey actionKeyCreateKey = KeyTools.createKey((AutelActionKeyInfo) AirLinkKey.INSTANCE.getKeyAirlinkGetHighSpeed());
        Intrinsics.checkNotNullExpressionValue(actionKeyCreateKey, "createKey(AirLinkKey.KeyAirlinkGetHighSpeed)");
        DeviceManager.Companion companion = DeviceManager.Companion;
        if (companion.getDeviceManager().getFirstDroneDevice() == null || (firstDroneDevice = companion.getDeviceManager().getFirstDroneDevice()) == null || (keyManager = firstDroneDevice.getKeyManager()) == null) {
            return;
        }
        keyManager.performAction(actionKeyCreateKey, null, completionCallbackWithParam);
    }

    public final void exitHighSeedMode() {
        getHighSeedMode(new CommonCallbacks.CompletionCallbackWithParam<HighSpeedEnum>() { // from class: com.autel.drone.sdk.vmodelx.manager.UpgradeManger$exitHighSeedMode$getHighSpeedCallback$1
            @Override // com.autel.drone.sdk.vmodelx.manager.keyvalue.callback.CommonCallbacks.CompletionCallbackWithParam
            public void onSuccess(@Nullable HighSpeedEnum highSpeedEnum) {
                SDKLog.i(Constants.MSDK_PROTO_TAG, "exitHighSeedMode getHighSpeedCallback success " + (highSpeedEnum == null ? null : Integer.valueOf(highSpeedEnum.getValue())));
                if (highSpeedEnum != null) {
                    if (highSpeedEnum == HighSpeedEnum.EXCLUSIVE) {
                        this.this$0.setHighSeedMode(HighSpeedEnum.NORMAL, new CommonCallbacks.CompletionCallbackWithParam<Void>() { // from class: com.autel.drone.sdk.vmodelx.manager.UpgradeManger$exitHighSeedMode$getHighSpeedCallback$1$onSuccess$1
                            @Override // com.autel.drone.sdk.vmodelx.manager.keyvalue.callback.CommonCallbacks.CompletionCallbackWithParam
                            public void onSuccess(@Nullable Void r4) {
                                SDKLog.i(Constants.MSDK_PROTO_TAG, "exitHighSeedMode HighSpeedEnum.EXCLUSIVE success");
                            }

                            @Override // com.autel.drone.sdk.vmodelx.manager.keyvalue.callback.CommonCallbacks.CompletionCallbackWithParam
                            public void onFailure(@NotNull IAutelCode iAutelCode, @Nullable String str) {
                                Intrinsics.checkNotNullParameter(iAutelCode, "error");
                                SDKLog.i(Constants.MSDK_PROTO_TAG, "exitHighSeedMode HighSpeedEnum.EXCLUSIVE failure msg is " + str);
                            }
                        });
                        return;
                    }
                    HighSpeedEnum highSpeedEnum2 = HighSpeedEnum.NORMAL;
                    if (highSpeedEnum != highSpeedEnum2) {
                        this.this$0.setHighSeedMode(highSpeedEnum2, new CommonCallbacks.CompletionCallbackWithParam<Void>() { // from class: com.autel.drone.sdk.vmodelx.manager.UpgradeManger$exitHighSeedMode$getHighSpeedCallback$1$onSuccess$2
                            @Override // com.autel.drone.sdk.vmodelx.manager.keyvalue.callback.CommonCallbacks.CompletionCallbackWithParam
                            public void onSuccess(@Nullable Void r4) {
                                SDKLog.i(Constants.MSDK_PROTO_TAG, "exitHighSeedMode HighSpeedEnum.NORMAL success");
                            }

                            @Override // com.autel.drone.sdk.vmodelx.manager.keyvalue.callback.CommonCallbacks.CompletionCallbackWithParam
                            public void onFailure(@NotNull IAutelCode iAutelCode, @Nullable String str) {
                                Intrinsics.checkNotNullParameter(iAutelCode, "error");
                                SDKLog.i(Constants.MSDK_PROTO_TAG, "exitHighSeedMode HighSpeedEnum.NORMAL failure msg is " + str);
                            }
                        });
                    }
                }
            }

            @Override // com.autel.drone.sdk.vmodelx.manager.keyvalue.callback.CommonCallbacks.CompletionCallbackWithParam
            public void onFailure(@NotNull IAutelCode iAutelCode, @Nullable String str) {
                Intrinsics.checkNotNullParameter(iAutelCode, "error");
                SDKLog.i(Constants.MSDK_PROTO_TAG, "exitHighSeedMode getHighSpeedCallback failure msg is " + str);
            }
        });
    }

    public final void performKeyUpgradeExecute(@NotNull String str, @NotNull CommonCallbacks.CompletionCallbackWithParam<Integer> completionCallbackWithParam) {
        Intrinsics.checkNotNullParameter(str, "fileName");
        Intrinsics.checkNotNullParameter(completionCallbackWithParam, "upgradeExecuteCallback");
        AutelKey.ActionKey actionKeyCreateKey = KeyTools.createKey((AutelActionKeyInfo) UpgradeServiceKey.INSTANCE.getKeyUpgradeExecute());
        Intrinsics.checkNotNullExpressionValue(actionKeyCreateKey, "createKey(KeyUpgradeExecute)");
        UpgradeExecuteReqBean upgradeExecuteReqBean = new UpgradeExecuteReqBean(false, null, 3, null);
        upgradeExecuteReqBean.setForce(isForceUpgrade());
        upgradeExecuteReqBean.setFilename(str);
        IKeyManager keyManager = getKeyManager();
        if (keyManager == null) {
            return;
        }
        keyManager.performAction(actionKeyCreateKey, upgradeExecuteReqBean, completionCallbackWithParam);
    }

    public final boolean isForceUpgrade() {
        return true;
    }
}
