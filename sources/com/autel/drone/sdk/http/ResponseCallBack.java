package com.autel.drone.sdk.http;

/* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/http/ResponseCallBack.class */
public abstract class ResponseCallBack<T> {
    public void onStart() {
    }

    public abstract void onSuccess(T t);

    public abstract void onFailure(int i, Throwable th);

    public T convert(ResponseInterface responseInterface) {
        return (T) responseInterface.getString();
    }

    public boolean onInterrupt(ResponseInterface responseInterface) {
        return false;
    }
}
