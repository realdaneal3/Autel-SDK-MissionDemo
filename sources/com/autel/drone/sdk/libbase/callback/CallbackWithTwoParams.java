package com.autel.drone.sdk.libbase.callback;

/* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/libbase/callback/CallbackWithTwoParams.class */
public interface CallbackWithTwoParams<T, D> extends FailedCallback {
    void onSuccess(T t, D d);
}
