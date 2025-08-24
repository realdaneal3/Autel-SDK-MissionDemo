package com.autel.drone.sdk.vmodelx.manager.keyvalue.callback;

import com.autel.drone.sdk.libbase.error.IAutelCode;
import java.io.File;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv = {1, 5, 1}, k = 1, xi = 48, d1 = {"��\f\n\u0002\u0018\u0002\n\u0002\u0010��\n\u0002\b\b\u0018��2\u00020\u0001:\u0006\u0003\u0004\u0005\u0006\u0007\bB\u0005¢\u0006\u0002\u0010\u0002¨\u0006\t"}, d2 = {"Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/callback/CommonCallbacks;", "", "()V", "CompletionCallback", "CompletionCallbackWithParam", "CompletionCallbackWithProgress", "CompletionCallbackWithProgressAndParam", "DownLoadCallbackWithProgress", "KeyListener", "expose_release"})
/* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/vmodelx/manager/keyvalue/callback/CommonCallbacks.class */
public final class CommonCallbacks {

    @Metadata(mv = {1, 5, 1}, k = 1, xi = 48, d1 = {"��\u001e\n\u0002\u0018\u0002\n\u0002\u0010��\n��\n\u0002\u0010\u0002\n��\n\u0002\u0018\u0002\n��\n\u0002\u0010\u000e\n\u0002\b\u0002\bf\u0018��2\u00020\u0001J\u001c\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007H&J\b\u0010\b\u001a\u00020\u0003H&¨\u0006\t"}, d2 = {"Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/callback/CommonCallbacks$CompletionCallback;", "", "onFailure", "", "code", "Lcom/autel/drone/sdk/libbase/error/IAutelCode;", "msg", "", "onSuccess", "expose_release"})
    /* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/vmodelx/manager/keyvalue/callback/CommonCallbacks$CompletionCallback.class */
    public interface CompletionCallback {

        @Metadata(mv = {1, 5, 1}, k = 3, xi = 48)
        /* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/vmodelx/manager/keyvalue/callback/CommonCallbacks$CompletionCallback$DefaultImpls.class */
        public static final class DefaultImpls {
            public static /* synthetic */ void onFailure$default(CompletionCallback completionCallback, IAutelCode iAutelCode, String str, int i, Object obj) {
                if (obj != null) {
                    throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: onFailure");
                }
                if ((i & 2) != 0) {
                    str = null;
                }
                completionCallback.onFailure(iAutelCode, str);
            }
        }

        void onSuccess();

        void onFailure(@NotNull IAutelCode iAutelCode, @Nullable String str);
    }

    @Metadata(mv = {1, 5, 1}, k = 1, xi = 48, d1 = {"�� \n\u0002\u0018\u0002\n��\n\u0002\u0010��\n��\n\u0002\u0010\u0002\n��\n\u0002\u0018\u0002\n��\n\u0002\u0010\u000e\n\u0002\b\u0004\bf\u0018��*\u0004\b��\u0010\u00012\u00020\u0002J\u001c\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\bH&J\u0017\u0010\t\u001a\u00020\u00042\b\u0010\n\u001a\u0004\u0018\u00018��H&¢\u0006\u0002\u0010\u000b¨\u0006\f"}, d2 = {"Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/callback/CommonCallbacks$CompletionCallbackWithParam;", "T", "", "onFailure", "", "error", "Lcom/autel/drone/sdk/libbase/error/IAutelCode;", "msg", "", "onSuccess", "t", "(Ljava/lang/Object;)V", "expose_release"})
    /* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/vmodelx/manager/keyvalue/callback/CommonCallbacks$CompletionCallbackWithParam.class */
    public interface CompletionCallbackWithParam<T> {

        @Metadata(mv = {1, 5, 1}, k = 3, xi = 48)
        /* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/vmodelx/manager/keyvalue/callback/CommonCallbacks$CompletionCallbackWithParam$DefaultImpls.class */
        public static final class DefaultImpls {
            public static /* synthetic */ void onFailure$default(CompletionCallbackWithParam completionCallbackWithParam, IAutelCode iAutelCode, String str, int i, Object obj) {
                if (obj != null) {
                    throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: onFailure");
                }
                if ((i & 2) != 0) {
                    str = null;
                }
                completionCallbackWithParam.onFailure(iAutelCode, str);
            }
        }

        void onSuccess(@Nullable T t);

        void onFailure(@NotNull IAutelCode iAutelCode, @Nullable String str);
    }

    @Metadata(mv = {1, 5, 1}, k = 1, xi = 48, d1 = {"��\u001a\n\u0002\u0018\u0002\n��\n\u0002\u0010��\n��\n\u0002\u0010\u0002\n��\n\u0002\u0018\u0002\n\u0002\b\u0005\bf\u0018��*\u0004\b��\u0010\u00012\u00020\u0002J\u0010\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H&J\u0015\u0010\u0007\u001a\u00020\u00042\u0006\u0010\b\u001a\u00028��H&¢\u0006\u0002\u0010\tJ\b\u0010\n\u001a\u00020\u0004H&¨\u0006\u000b"}, d2 = {"Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/callback/CommonCallbacks$CompletionCallbackWithProgress;", "T", "", "onFailure", "", "error", "Lcom/autel/drone/sdk/libbase/error/IAutelCode;", "onProgressUpdate", "progress", "(Ljava/lang/Object;)V", "onSuccess", "expose_release"})
    /* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/vmodelx/manager/keyvalue/callback/CommonCallbacks$CompletionCallbackWithProgress.class */
    public interface CompletionCallbackWithProgress<T> {
        void onProgressUpdate(T t);

        void onSuccess();

        void onFailure(@NotNull IAutelCode iAutelCode);
    }

    @Metadata(mv = {1, 5, 1}, k = 1, xi = 48, d1 = {"��\u0018\n\u0002\u0018\u0002\n��\n\u0002\u0018\u0002\n��\n\u0002\u0010\u0002\n��\n\u0002\u0010\u0006\n��\bf\u0018��*\u0004\b��\u0010\u00012\b\u0012\u0004\u0012\u0002H\u00010\u0002J\u0010\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H&¨\u0006\u0007"}, d2 = {"Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/callback/CommonCallbacks$CompletionCallbackWithProgressAndParam;", "T", "Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/callback/CommonCallbacks$CompletionCallbackWithParam;", "onProgressUpdate", "", "progress", "", "expose_release"})
    /* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/vmodelx/manager/keyvalue/callback/CommonCallbacks$CompletionCallbackWithProgressAndParam.class */
    public interface CompletionCallbackWithProgressAndParam<T> extends CompletionCallbackWithParam<T> {
        void onProgressUpdate(double d);
    }

    @Metadata(mv = {1, 5, 1}, k = 1, xi = 48, d1 = {"��(\n\u0002\u0018\u0002\n��\n\u0002\u0010��\n��\n\u0002\u0010\u0002\n��\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0006\n\u0002\b\u0003\n\u0002\u0018\u0002\n��\bf\u0018��*\u0004\b��\u0010\u00012\u00020\u0002J\u0010\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H&J\u001d\u0010\u0007\u001a\u00020\u00042\u0006\u0010\b\u001a\u00028��2\u0006\u0010\t\u001a\u00020\nH&¢\u0006\u0002\u0010\u000bJ\u0012\u0010\f\u001a\u00020\u00042\b\u0010\r\u001a\u0004\u0018\u00010\u000eH&¨\u0006\u000f"}, d2 = {"Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/callback/CommonCallbacks$DownLoadCallbackWithProgress;", "T", "", "onFailure", "", "error", "Lcom/autel/drone/sdk/libbase/error/IAutelCode;", "onProgressUpdate", "progress", "speed", "", "(Ljava/lang/Object;D)V", "onSuccess", "file", "Ljava/io/File;", "expose_release"})
    /* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/vmodelx/manager/keyvalue/callback/CommonCallbacks$DownLoadCallbackWithProgress.class */
    public interface DownLoadCallbackWithProgress<T> {
        void onProgressUpdate(T t, double d);

        void onSuccess(@Nullable File file);

        void onFailure(@NotNull IAutelCode iAutelCode);
    }

    @Metadata(mv = {1, 5, 1}, k = 1, xi = 48, d1 = {"��\u0014\n\u0002\u0018\u0002\n��\n\u0002\u0010��\n��\n\u0002\u0010\u0002\n\u0002\b\u0004\bf\u0018��*\u0004\b��\u0010\u00012\u00020\u0002J\u001f\u0010\u0003\u001a\u00020\u00042\b\u0010\u0005\u001a\u0004\u0018\u00018��2\u0006\u0010\u0006\u001a\u00028��H&¢\u0006\u0002\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/callback/CommonCallbacks$KeyListener;", "T", "", "onValueChange", "", "oldValue", "newValue", "(Ljava/lang/Object;Ljava/lang/Object;)V", "expose_release"})
    /* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/vmodelx/manager/keyvalue/callback/CommonCallbacks$KeyListener.class */
    public interface KeyListener<T> {
        void onValueChange(@Nullable T t, T t2);
    }
}
