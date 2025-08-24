package com.autel.drone.sdk.vmodelx.utils;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.widget.Toast;
import com.autel.drone.sdk.vmodelx.SDKManager;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv = {1, 5, 1}, k = 1, xi = 48, d1 = {"��$\n\u0002\u0018\u0002\n\u0002\u0010��\n\u0002\b\u0002\n\u0002\u0018\u0002\n��\n\u0002\u0010\u0002\n��\n\u0002\u0018\u0002\n��\n\u0002\u0010\u000e\n��\bÆ\u0002\u0018��2\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0018\u0010\u0005\u001a\u00020\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\b2\u0006\u0010\t\u001a\u00020\nJ\u000e\u0010\u0005\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\nR\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n��¨\u0006\u000b"}, d2 = {"Lcom/autel/drone/sdk/vmodelx/utils/ToastUtils;", "", "()V", "handler", "Landroid/os/Handler;", "showToast", "", "context", "Landroid/content/Context;", "msg", "", "expose_release"})
/* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/vmodelx/utils/ToastUtils.class */
public final class ToastUtils {

    @NotNull
    public static final ToastUtils INSTANCE = new ToastUtils();

    @NotNull
    private static final Handler handler = new Handler(Looper.getMainLooper());

    private ToastUtils() {
    }

    /* renamed from: showToast$lambda-2$lambda-1$lambda-0, reason: not valid java name */
    private static final void m11460showToast$lambda2$lambda1$lambda0(Context context, String str) {
        Intrinsics.checkNotNullParameter(str, "$msg");
        Toast.makeText(context, str, 0).show();
    }

    public final void showToast(@Nullable Context context, @NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "msg");
        if (context == null) {
            return;
        }
        Context applicationContext = context.getApplicationContext();
        handler.post(() -> {
            m11460showToast$lambda2$lambda1$lambda0(r1, r2);
        });
    }

    public final void showToast(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "msg");
        showToast(SDKManager.Companion.get().getSContext(), str);
    }
}
