package com.autel.drone.sdk.http;

/* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/http/ProgressCallBack.class */
public abstract class ProgressCallBack<T> extends ResponseCallBack<T> {
    public abstract void Progress(long j, long j2);
}
