package com.autel.drone.sdk.vmodelx.module.fileservice;

import com.autel.drone.sdk.libbase.error.AutelStatusCode;
import com.autel.drone.sdk.vmodelx.interfaces.file.FileListener;
import com.autel.drone.sdk.vmodelx.interfaces.file.FileQueryListener;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.callback.CommonCallbacks;
import com.autel.drone.sdk.vmodelx.utils.MicroFtpUtil;
import com.google.gson.Gson;
import java.io.File;

/* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/vmodelx/module/fileservice/AutelFileUtil.class */
public class AutelFileUtil {
    public static void uploadFile(File file, String str, final FileListener fileListener) {
        MicroFtpUtil.uploadFile(file, str, FileTypeEnum.MISSION, new FileTransmissionListener() { // from class: com.autel.drone.sdk.vmodelx.module.fileservice.AutelFileUtil.1
            @Override // com.autel.drone.sdk.vmodelx.module.fileservice.FileTransmissionListener
            public void onFailed(AutelStatusCode autelStatusCode) {
                fileListener.onFailed(autelStatusCode.getCode() + autelStatusCode.getMsg());
            }

            @Override // com.autel.drone.sdk.vmodelx.module.fileservice.FileTransmissionListener
            public void onSuccess(Object obj) {
                fileListener.onSuccess(obj);
            }

            @Override // com.autel.drone.sdk.vmodelx.module.fileservice.FileTransmissionListener
            public void onProgress(long j, long j2) {
                fileListener.onProgress(j, j2);
            }
        });
    }

    public static void download(String str, String str2, final FileListener fileListener) {
        MicroFtpUtil.downloadFile(str, str2, new FileTransmissionListener<File>() { // from class: com.autel.drone.sdk.vmodelx.module.fileservice.AutelFileUtil.2
            @Override // com.autel.drone.sdk.vmodelx.module.fileservice.FileTransmissionListener
            public void onSuccess(File file) {
                fileListener.onSuccess(file);
            }

            @Override // com.autel.drone.sdk.vmodelx.module.fileservice.FileTransmissionListener
            public void onProgress(long j, long j2) {
                fileListener.onProgress(j, j2);
            }

            @Override // com.autel.drone.sdk.vmodelx.module.fileservice.FileTransmissionListener
            public void onFailed(AutelStatusCode autelStatusCode) {
                fileListener.onFailed(autelStatusCode.getCode() + autelStatusCode.getMsg());
            }
        });
    }

    public static void queryFile(String str, final FileQueryListener fileQueryListener) {
        MicroFtpUtil.queryFolder(str, new FolderQueryListener() { // from class: com.autel.drone.sdk.vmodelx.module.fileservice.AutelFileUtil.3
            @Override // com.autel.drone.sdk.vmodelx.module.fileservice.FolderQueryListener
            public void onResponse(int i, String str2) {
                FileQueryListener fileQueryListener2 = fileQueryListener;
                if (fileQueryListener2 != null) {
                    fileQueryListener2.onResponse(i, str2);
                }
            }

            @Override // com.autel.drone.sdk.vmodelx.module.fileservice.FolderQueryListener
            public void onFail(int i) {
                FileQueryListener fileQueryListener2 = fileQueryListener;
                if (fileQueryListener2 != null) {
                    fileQueryListener2.onFail(i);
                }
            }
        });
    }

    public static void deleteFile(String str, final CommonCallbacks.CompletionCallbackWithParam<AutelDroneFile> completionCallbackWithParam) {
        MicroFtpUtil.deleteFile(str, new DeleteFileListener() { // from class: com.autel.drone.sdk.vmodelx.module.fileservice.AutelFileUtil.4
            @Override // com.autel.drone.sdk.vmodelx.module.fileservice.DeleteFileListener
            public void onResponse(int i, String str2) {
                CommonCallbacks.CompletionCallbackWithParam completionCallbackWithParam2 = completionCallbackWithParam;
                if (completionCallbackWithParam2 != null) {
                    if (i != 0) {
                        completionCallbackWithParam2.onFailure(MicroFtpUtil.getAutelStatusCodeByResult(i), str2);
                    } else {
                        completionCallbackWithParam.onSuccess((AutelDroneFile) new Gson().fromJson(str2, AutelDroneFile.class));
                    }
                }
            }
        });
    }
}
