package com.autel.drone.sdk.vmodelx.interfaces;

import com.autel.drone.sdk.http.BaseRequest;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.callback.CommonCallbacks;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.camera.bean.AlbumFolderResultBean;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.camera.bean.AlbumResultBean;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.camera.enums.MediaTypeEnum;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.camera.enums.OrderTypeEnum;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.camera.enums.StorageTypeEnum;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv = {1, 5, 1}, k = 1, xi = 48, d1 = {"��\\\n\u0002\u0018\u0002\n\u0002\u0010��\n��\n\u0002\u0010\u0002\n��\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n��\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n��\n\u0002\u0018\u0002\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0018\u0002\n��\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n��\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018��2\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\u0018\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nH&J&\u0010\u000b\u001a\u00020\u00052\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\r2\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00100\u000fH&JN\u0010\u0011\u001a\u00020\u00032\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u00152\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\r2\b\b\u0002\u0010\u0017\u001a\u00020\b2\u0006\u0010\u0018\u001a\u00020\b2\b\b\u0002\u0010\u0019\u001a\u00020\u001a2\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u001c0\u001bH&J&\u0010\u001d\u001a\u00020\u00032\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0019\u001a\u00020\u001a2\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u001e0\u001bH&J\u0016\u0010\u001f\u001a\u00020\u00032\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00150\u001bH&J\u0018\u0010 \u001a\u00020\u00032\u0006\u0010\u0012\u001a\u00020\u00152\u0006\u0010\t\u001a\u00020\nH&¨\u0006!"}, d2 = {"Lcom/autel/drone/sdk/vmodelx/interfaces/IAlbumManager;", "", "cancelDownload", "", "request", "Lcom/autel/drone/sdk/http/BaseRequest;", "deleteMediaFile", "indexId", "", "callback", "Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/callback/CommonCallbacks$CompletionCallback;", "downloadMediaFile", "sourcePath", "", "destPath", "Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/callback/CommonCallbacks$DownLoadCallbackWithProgress;", "", "getMediaFileList", "type", "Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/camera/enums/MediaTypeEnum;", "storageType", "Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/camera/enums/StorageTypeEnum;", "albumName", "offset", "count", "order", "Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/camera/enums/OrderTypeEnum;", "Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/callback/CommonCallbacks$CompletionCallbackWithParam;", "Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/camera/bean/AlbumResultBean;", "getMediaFolderList", "Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/camera/bean/AlbumFolderResultBean;", "getStorageLocation", "setStorageLocation", "expose_release"})
/* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/vmodelx/interfaces/IAlbumManager.class */
public interface IAlbumManager {

    @Metadata(mv = {1, 5, 1}, k = 3, xi = 48)
    /* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/vmodelx/interfaces/IAlbumManager$DefaultImpls.class */
    public static final class DefaultImpls {
        public static /* synthetic */ void getMediaFileList$default(IAlbumManager iAlbumManager, MediaTypeEnum mediaTypeEnum, StorageTypeEnum storageTypeEnum, String str, int i, int i2, OrderTypeEnum orderTypeEnum, CommonCallbacks.CompletionCallbackWithParam completionCallbackWithParam, int i3, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getMediaFileList");
            }
            if ((i3 & 4) != 0) {
                str = null;
            }
            if ((i3 & 8) != 0) {
                i = 0;
            }
            if ((i3 & 32) != 0) {
                orderTypeEnum = OrderTypeEnum.NORMAL;
            }
            iAlbumManager.getMediaFileList(mediaTypeEnum, storageTypeEnum, str, i, i2, orderTypeEnum, completionCallbackWithParam);
        }
    }

    void getStorageLocation(@NotNull CommonCallbacks.CompletionCallbackWithParam<StorageTypeEnum> completionCallbackWithParam);

    void setStorageLocation(@NotNull StorageTypeEnum storageTypeEnum, @NotNull CommonCallbacks.CompletionCallback completionCallback);

    void getMediaFileList(@NotNull MediaTypeEnum mediaTypeEnum, @NotNull StorageTypeEnum storageTypeEnum, @Nullable String str, int i, int i2, @NotNull OrderTypeEnum orderTypeEnum, @NotNull CommonCallbacks.CompletionCallbackWithParam<AlbumResultBean> completionCallbackWithParam);

    void getMediaFolderList(@NotNull StorageTypeEnum storageTypeEnum, @NotNull OrderTypeEnum orderTypeEnum, @NotNull CommonCallbacks.CompletionCallbackWithParam<AlbumFolderResultBean> completionCallbackWithParam);

    void deleteMediaFile(int i, @NotNull CommonCallbacks.CompletionCallback completionCallback);

    @NotNull
    BaseRequest downloadMediaFile(@NotNull String str, @NotNull String str2, @NotNull CommonCallbacks.DownLoadCallbackWithProgress<Double> downLoadCallbackWithProgress);

    void cancelDownload(@NotNull BaseRequest baseRequest);
}
