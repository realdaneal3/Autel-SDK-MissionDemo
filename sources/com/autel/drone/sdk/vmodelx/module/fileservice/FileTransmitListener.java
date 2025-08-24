package com.autel.drone.sdk.vmodelx.module.fileservice;

/* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/vmodelx/module/fileservice/FileTransmitListener.class */
public interface FileTransmitListener<T> {
    void onSuccess(T t);

    void onProgress(long j, long j2, Long l);

    void onFailed(String str);
}
