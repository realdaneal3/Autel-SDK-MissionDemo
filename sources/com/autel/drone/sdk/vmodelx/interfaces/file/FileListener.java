package com.autel.drone.sdk.vmodelx.interfaces.file;

/* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/vmodelx/interfaces/file/FileListener.class */
public interface FileListener<T> {
    void onSuccess(T t);

    void onProgress(long j, long j2);

    void onFailed(String str);
}
