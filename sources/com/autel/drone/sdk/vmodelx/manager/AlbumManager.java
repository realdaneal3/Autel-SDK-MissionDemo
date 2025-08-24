package com.autel.drone.sdk.vmodelx.manager;

import com.autel.base.proguard.e;
import com.autel.drone.sdk.http.BaseRequest;
import com.autel.drone.sdk.http.GetRequest;
import com.autel.drone.sdk.libbase.error.AutelStatusCode;
import com.autel.drone.sdk.libbase.error.IAutelCode;
import com.autel.drone.sdk.log.SDKLog;
import com.autel.drone.sdk.vmodelx.interfaces.IAlbumManager;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.callback.CommonCallbacks;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.camera.bean.AlbumFolderResultBean;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.camera.bean.AlbumResultBean;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.camera.enums.MediaTypeEnum;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.camera.enums.OrderTypeEnum;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.camera.enums.StorageTypeEnum;
import com.autel.drone.sdk.vmodelx.module.fileservice.FileTransmissionListener;
import com.autel.drone.sdk.vmodelx.utils.MicroFtpUtil;
import java.io.File;
import kotlin.Metadata;
import kotlin.NotImplementedError;
import kotlin.Unit;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv = {1, 5, 1}, k = 1, xi = 48, d1 = {"��`\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n��\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n��\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n��\n\u0002\u0018\u0002\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0018\u0002\n��\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018�� #2\u00020\u0001:\u0001#B\u0005¢\u0006\u0002\u0010\u0002J\u0010\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0016J\u0018\u0010\u0007\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH\u0016J&\u0010\f\u001a\u00020\u00062\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u000e2\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00110\u0010H\u0016JH\u0010\u0012\u001a\u00020\u00042\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\u0018\u001a\u00020\t2\u0006\u0010\u0019\u001a\u00020\t2\u0006\u0010\u001a\u001a\u00020\u001b2\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u001d0\u001cH\u0016J&\u0010\u001e\u001a\u00020\u00042\u0006\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u001f\u001a\u00020\u001b2\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020 0\u001cH\u0016J\u0016\u0010!\u001a\u00020\u00042\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00160\u001cH\u0016J\u0018\u0010\"\u001a\u00020\u00042\u0006\u0010\u0013\u001a\u00020\u00162\u0006\u0010\n\u001a\u00020\u000bH\u0016¨\u0006$"}, d2 = {"Lcom/autel/drone/sdk/vmodelx/manager/AlbumManager;", "Lcom/autel/drone/sdk/vmodelx/interfaces/IAlbumManager;", "()V", "cancelDownload", "", "request", "Lcom/autel/drone/sdk/http/BaseRequest;", "deleteMediaFile", "indexId", "", "callback", "Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/callback/CommonCallbacks$CompletionCallback;", "downloadMediaFile", "sourcePath", "", "desPath", "Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/callback/CommonCallbacks$DownLoadCallbackWithProgress;", "", "getMediaFileList", "type", "Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/camera/enums/MediaTypeEnum;", "storageType", "Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/camera/enums/StorageTypeEnum;", "albumName", "offset", "count", "order", "Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/camera/enums/OrderTypeEnum;", "Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/callback/CommonCallbacks$CompletionCallbackWithParam;", "Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/camera/bean/AlbumResultBean;", "getMediaFolderList", "sortType", "Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/camera/bean/AlbumFolderResultBean;", "getStorageLocation", "setStorageLocation", "Companion", "expose_release"})
/* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/vmodelx/manager/AlbumManager.class */
public final class AlbumManager implements IAlbumManager {

    @NotNull
    public static final Companion Companion = new Companion(null);

    @NotNull
    private static AlbumManager albumManager = new AlbumManager();

    @Metadata(mv = {1, 5, 1}, k = 1, xi = 48, d1 = {"��\u0018\n\u0002\u0018\u0002\n\u0002\u0010��\n\u0002\b\u0002\n\u0002\u0018\u0002\n��\n\u0002\u0018\u0002\n��\b\u0086\u0003\u0018��2\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0006\u0010\u0005\u001a\u00020\u0006R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u000e¢\u0006\u0002\n��¨\u0006\u0007"}, d2 = {"Lcom/autel/drone/sdk/vmodelx/manager/AlbumManager$Companion;", "", "()V", "albumManager", "Lcom/autel/drone/sdk/vmodelx/manager/AlbumManager;", "getAlbumManager", "Lcom/autel/drone/sdk/vmodelx/interfaces/IAlbumManager;", "expose_release"})
    /* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/vmodelx/manager/AlbumManager$Companion.class */
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final IAlbumManager getAlbumManager() {
            return AlbumManager.albumManager;
        }
    }

    /* renamed from: deleteMediaFile$lambda-0, reason: not valid java name */
    private static final void m11172deleteMediaFile$lambda0(CommonCallbacks.CompletionCallback completionCallback, int i, String str) {
        Intrinsics.checkNotNullParameter(completionCallback, "$callback");
        if (i == 0) {
            completionCallback.onSuccess();
            return;
        }
        AutelStatusCode autelStatusCodeByResult = MicroFtpUtil.getAutelStatusCodeByResult(i);
        Intrinsics.checkNotNullExpressionValue(autelStatusCodeByResult, "getAutelStatusCodeByResult(resultCode)");
        completionCallback.onFailure(autelStatusCodeByResult, str);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NotImplementedError */
    @Override // com.autel.drone.sdk.vmodelx.interfaces.IAlbumManager
    public void getStorageLocation(@NotNull CommonCallbacks.CompletionCallbackWithParam<StorageTypeEnum> completionCallbackWithParam) throws NotImplementedError {
        Intrinsics.checkNotNullParameter(completionCallbackWithParam, "callback");
        throw new NotImplementedError(e.a("An operation is not implemented: ", "Not yet implemented"));
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NotImplementedError */
    @Override // com.autel.drone.sdk.vmodelx.interfaces.IAlbumManager
    public void setStorageLocation(@NotNull StorageTypeEnum storageTypeEnum, @NotNull CommonCallbacks.CompletionCallback completionCallback) throws NotImplementedError {
        Intrinsics.checkNotNullParameter(storageTypeEnum, "type");
        Intrinsics.checkNotNullParameter(completionCallback, "callback");
        throw new NotImplementedError(e.a("An operation is not implemented: ", "Not yet implemented"));
    }

    @Override // com.autel.drone.sdk.vmodelx.interfaces.IAlbumManager
    public void getMediaFileList(@NotNull MediaTypeEnum mediaTypeEnum, @NotNull StorageTypeEnum storageTypeEnum, @Nullable String str, int i, int i2, @NotNull OrderTypeEnum orderTypeEnum, @NotNull final CommonCallbacks.CompletionCallbackWithParam<AlbumResultBean> completionCallbackWithParam) {
        Intrinsics.checkNotNullParameter(mediaTypeEnum, "type");
        Intrinsics.checkNotNullParameter(storageTypeEnum, "storageType");
        Intrinsics.checkNotNullParameter(orderTypeEnum, "order");
        Intrinsics.checkNotNullParameter(completionCallbackWithParam, "callback");
        MicroFtpUtil.getMediaFileList(mediaTypeEnum, storageTypeEnum, str, i, i2, orderTypeEnum, new CommonCallbacks.CompletionCallbackWithParam<AlbumResultBean>() { // from class: com.autel.drone.sdk.vmodelx.manager.AlbumManager.getMediaFileList.1
            @Override // com.autel.drone.sdk.vmodelx.manager.keyvalue.callback.CommonCallbacks.CompletionCallbackWithParam
            public void onSuccess(@Nullable AlbumResultBean albumResultBean) {
                Unit unit;
                if (albumResultBean == null) {
                    unit = null;
                } else {
                    completionCallbackWithParam.onSuccess(albumResultBean);
                    unit = Unit.INSTANCE;
                }
                if (unit == null) {
                    CommonCallbacks.CompletionCallbackWithParam.DefaultImpls.onFailure$default(completionCallbackWithParam, AutelStatusCode.PROTO_RESPONSE_EMPTY_DATA, null, 2, null);
                }
            }

            @Override // com.autel.drone.sdk.vmodelx.manager.keyvalue.callback.CommonCallbacks.CompletionCallbackWithParam
            public void onFailure(@NotNull IAutelCode iAutelCode, @Nullable String str2) {
                Intrinsics.checkNotNullParameter(iAutelCode, "error");
                completionCallbackWithParam.onFailure(iAutelCode, str2);
            }
        });
    }

    @Override // com.autel.drone.sdk.vmodelx.interfaces.IAlbumManager
    public void getMediaFolderList(@NotNull StorageTypeEnum storageTypeEnum, @NotNull OrderTypeEnum orderTypeEnum, @NotNull final CommonCallbacks.CompletionCallbackWithParam<AlbumFolderResultBean> completionCallbackWithParam) {
        Intrinsics.checkNotNullParameter(storageTypeEnum, "storageType");
        Intrinsics.checkNotNullParameter(orderTypeEnum, "sortType");
        Intrinsics.checkNotNullParameter(completionCallbackWithParam, "callback");
        MicroFtpUtil.getMediaFolderList(storageTypeEnum, orderTypeEnum, new CommonCallbacks.CompletionCallbackWithParam<AlbumFolderResultBean>() { // from class: com.autel.drone.sdk.vmodelx.manager.AlbumManager.getMediaFolderList.1
            @Override // com.autel.drone.sdk.vmodelx.manager.keyvalue.callback.CommonCallbacks.CompletionCallbackWithParam
            public void onSuccess(@Nullable AlbumFolderResultBean albumFolderResultBean) {
                Unit unit;
                if (albumFolderResultBean == null) {
                    unit = null;
                } else {
                    completionCallbackWithParam.onSuccess(albumFolderResultBean);
                    unit = Unit.INSTANCE;
                }
                if (unit == null) {
                    CommonCallbacks.CompletionCallbackWithParam.DefaultImpls.onFailure$default(completionCallbackWithParam, AutelStatusCode.PROTO_RESPONSE_EMPTY_DATA, null, 2, null);
                }
            }

            @Override // com.autel.drone.sdk.vmodelx.manager.keyvalue.callback.CommonCallbacks.CompletionCallbackWithParam
            public void onFailure(@NotNull IAutelCode iAutelCode, @Nullable String str) {
                Intrinsics.checkNotNullParameter(iAutelCode, "error");
                completionCallbackWithParam.onFailure(iAutelCode, str);
            }
        });
    }

    @Override // com.autel.drone.sdk.vmodelx.interfaces.IAlbumManager
    public void deleteMediaFile(int i, @NotNull CommonCallbacks.CompletionCallback completionCallback) {
        Intrinsics.checkNotNullParameter(completionCallback, "callback");
        MicroFtpUtil.deleteMediaFile(i, (v1, v2) -> {
            m11172deleteMediaFile$lambda0(r1, v1, v2);
        });
    }

    @Override // com.autel.drone.sdk.vmodelx.interfaces.IAlbumManager
    @NotNull
    public BaseRequest downloadMediaFile(@NotNull String str, @NotNull String str2, @NotNull final CommonCallbacks.DownLoadCallbackWithProgress<Double> downLoadCallbackWithProgress) {
        Intrinsics.checkNotNullParameter(str, "sourcePath");
        Intrinsics.checkNotNullParameter(str2, "desPath");
        Intrinsics.checkNotNullParameter(downLoadCallbackWithProgress, "callback");
        final Ref.BooleanRef booleanRef = new Ref.BooleanRef();
        booleanRef.element = true;
        final Ref.LongRef longRef = new Ref.LongRef();
        final Ref.LongRef longRef2 = new Ref.LongRef();
        longRef2.element = System.currentTimeMillis();
        final Ref.DoubleRef doubleRef = new Ref.DoubleRef();
        BaseRequest baseRequestDownloadMediaFile = MicroFtpUtil.downloadMediaFile(str, str2, new FileTransmissionListener<File>() { // from class: com.autel.drone.sdk.vmodelx.manager.AlbumManager.downloadMediaFile.1
            @Override // com.autel.drone.sdk.vmodelx.module.fileservice.FileTransmissionListener
            public void onProgress(long j, long j2) {
                double d = 0.0d;
                if (j2 > 0) {
                    d = j / j2;
                }
                long jCurrentTimeMillis = System.currentTimeMillis();
                Ref.LongRef longRef3 = longRef2;
                long j3 = jCurrentTimeMillis - longRef3.element;
                if (j3 >= 300 || (booleanRef.element && d * 100 >= 100.0d)) {
                    booleanRef.element = false;
                    longRef3.element = System.currentTimeMillis();
                    Ref.LongRef longRef4 = longRef;
                    Ref.DoubleRef doubleRef2 = doubleRef;
                    doubleRef2.element = (((j - longRef4.element) / 1024.0d) / j3) * 1000;
                    longRef4.element = j;
                    CommonCallbacks.DownLoadCallbackWithProgress<Double> downLoadCallbackWithProgress2 = downLoadCallbackWithProgress;
                    if (downLoadCallbackWithProgress2 != null) {
                        downLoadCallbackWithProgress2.onProgressUpdate(Double.valueOf(d), doubleRef2.element);
                    }
                    double d2 = doubleRef.element;
                    SDKLog.d("AlbumManager", "Download speed =" + d2 + " kb/s， progress=" + d2 + ")");
                }
            }

            @Override // com.autel.drone.sdk.vmodelx.module.fileservice.FileTransmissionListener
            public void onFailed(@NotNull AutelStatusCode autelStatusCode) {
                Intrinsics.checkNotNullParameter(autelStatusCode, "codeNew");
                SDKLog.d("AlbumManager", "Download codeNew =" + autelStatusCode);
                CommonCallbacks.DownLoadCallbackWithProgress<Double> downLoadCallbackWithProgress2 = downLoadCallbackWithProgress;
                if (downLoadCallbackWithProgress2 == null) {
                    return;
                }
                downLoadCallbackWithProgress2.onFailure(autelStatusCode);
            }

            @Override // com.autel.drone.sdk.vmodelx.module.fileservice.FileTransmissionListener
            public void onSuccess(@Nullable File file) {
                CommonCallbacks.DownLoadCallbackWithProgress<Double> downLoadCallbackWithProgress2 = downLoadCallbackWithProgress;
                if (downLoadCallbackWithProgress2 == null) {
                    return;
                }
                downLoadCallbackWithProgress2.onSuccess(file);
            }
        });
        Intrinsics.checkNotNullExpressionValue(baseRequestDownloadMediaFile, "callback: CommonCallback…         }\n            })");
        return baseRequestDownloadMediaFile;
    }

    @Override // com.autel.drone.sdk.vmodelx.interfaces.IAlbumManager
    public void cancelDownload(@NotNull BaseRequest baseRequest) {
        Intrinsics.checkNotNullParameter(baseRequest, "request");
        GetRequest getRequest = (GetRequest) baseRequest;
        SDKLog.d("AlbumManager", "cancel Download task. ");
        getRequest.setCancelable(true);
        getRequest.cancel();
    }
}
