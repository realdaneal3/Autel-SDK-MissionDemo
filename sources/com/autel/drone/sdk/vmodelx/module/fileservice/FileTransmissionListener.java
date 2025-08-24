package com.autel.drone.sdk.vmodelx.module.fileservice;

import com.autel.drone.sdk.libbase.error.AutelStatusCode;

/* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/vmodelx/module/fileservice/FileTransmissionListener.class */
public interface FileTransmissionListener<T> {
    void onSuccess(T t);

    void onProgress(long j, long j2);

    void onFailed(AutelStatusCode autelStatusCode);
}
