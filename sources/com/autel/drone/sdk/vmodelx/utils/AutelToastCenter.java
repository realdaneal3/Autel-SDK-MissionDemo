package com.autel.drone.sdk.vmodelx.utils;

import android.content.Context;
import android.widget.Toast;
import androidx.lifecycle.Observer;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv = {1, 5, 1}, k = 1, xi = 48, d1 = {"��*\n\u0002\u0018\u0002\n\u0002\u0010��\n\u0002\b\u0002\n\u0002\u0018\u0002\n��\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n��\n\u0002\u0018\u0002\n��\n\u0002\u0010\u0002\n\u0002\b\u0006\u0018�� \u000e2\u00020\u0001:\u0003\u000e\u000f\u0010B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u001a\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u00042\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\tJ\b\u0010\r\u001a\u00020\u000bH\u0002R\u0010\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u0082\u000e¢\u0006\u0002\n��R\u0014\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006X\u0082\u0004¢\u0006\u0002\n��R\u0010\u0010\b\u001a\u0004\u0018\u00010\tX\u0082\u000e¢\u0006\u0002\n��¨\u0006\u0011"}, d2 = {"Lcom/autel/drone/sdk/vmodelx/utils/AutelToastCenter;", "", "()V", "mContext", "Landroid/content/Context;", "stringObserver", "Landroidx/lifecycle/Observer;", "", "toast", "Lcom/autel/drone/sdk/vmodelx/utils/AutelToastCenter$IToast;", "init", "", "context", "initToastObserver", "Companion", "IToast", "InstanceHolder", "expose_release"})
/* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/vmodelx/utils/AutelToastCenter.class */
public final class AutelToastCenter {

    @NotNull
    public static final Companion Companion = new Companion(null);

    @Nullable
    private IToast toast;

    @Nullable
    private Context mContext;

    @NotNull
    private final Observer<String> stringObserver;

    @Metadata(mv = {1, 5, 1}, k = 1, xi = 48, d1 = {"��\u0012\n\u0002\u0018\u0002\n\u0002\u0010��\n\u0002\b\u0002\n\u0002\u0018\u0002\n��\b\u0086\u0003\u0018��2\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0006\u0010\u0003\u001a\u00020\u0004¨\u0006\u0005"}, d2 = {"Lcom/autel/drone/sdk/vmodelx/utils/AutelToastCenter$Companion;", "", "()V", "getInstance", "Lcom/autel/drone/sdk/vmodelx/utils/AutelToastCenter;", "expose_release"})
    /* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/vmodelx/utils/AutelToastCenter$Companion.class */
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final AutelToastCenter getInstance() {
            return InstanceHolder.INSTANCE.getSSingle();
        }
    }

    @Metadata(mv = {1, 5, 1}, k = 1, xi = 48, d1 = {"��\u0018\n\u0002\u0018\u0002\n\u0002\u0010��\n��\n\u0002\u0010\u0002\n��\n\u0002\u0010\u000e\n\u0002\b\u0002\bf\u0018��2\u00020\u0001J\u0012\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H&J\u0012\u0010\u0006\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H&¨\u0006\u0007"}, d2 = {"Lcom/autel/drone/sdk/vmodelx/utils/AutelToastCenter$IToast;", "", "longToast", "", "msg", "", "shortToast", "expose_release"})
    /* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/vmodelx/utils/AutelToastCenter$IToast.class */
    public interface IToast {
        void shortToast(@Nullable String str);

        void longToast(@Nullable String str);
    }

    @Metadata(mv = {1, 5, 1}, k = 1, xi = 48, d1 = {"��\u0014\n\u0002\u0018\u0002\n\u0002\u0010��\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018��2\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n��\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lcom/autel/drone/sdk/vmodelx/utils/AutelToastCenter$InstanceHolder;", "", "()V", "sSingle", "Lcom/autel/drone/sdk/vmodelx/utils/AutelToastCenter;", "getSSingle", "()Lcom/autel/drone/sdk/vmodelx/utils/AutelToastCenter;", "expose_release"})
    /* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/vmodelx/utils/AutelToastCenter$InstanceHolder.class */
    public static final class InstanceHolder {

        @NotNull
        public static final InstanceHolder INSTANCE = new InstanceHolder();

        @NotNull
        private static final AutelToastCenter sSingle = new AutelToastCenter(null);

        private InstanceHolder() {
        }

        @NotNull
        public final AutelToastCenter getSSingle() {
            return sSingle;
        }
    }

    private AutelToastCenter() {
        this.stringObserver = (v1) -> {
            m11450stringObserver$lambda0(r1, v1);
        };
    }

    public static /* synthetic */ void init$default(AutelToastCenter autelToastCenter, Context context, IToast iToast, int i, Object obj) {
        if ((i & 2) != 0) {
            iToast = null;
        }
        autelToastCenter.init(context, iToast);
    }

    private final void initToastObserver() {
    }

    /* renamed from: stringObserver$lambda-0, reason: not valid java name */
    private static final void m11450stringObserver$lambda0(AutelToastCenter autelToastCenter, String str) {
        Intrinsics.checkNotNullParameter(autelToastCenter, "this$0");
        IToast iToast = autelToastCenter.toast;
        if (iToast == null) {
            return;
        }
        iToast.shortToast(str);
    }

    public /* synthetic */ AutelToastCenter(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    public final void init(@NotNull final Context context, @Nullable IToast iToast) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.mContext = context;
        if (iToast != null) {
            this.toast = iToast;
        } else {
            this.toast = new IToast() { // from class: com.autel.drone.sdk.vmodelx.utils.AutelToastCenter.init.1
                @Override // com.autel.drone.sdk.vmodelx.utils.AutelToastCenter.IToast
                public void shortToast(@Nullable String str) {
                    Toast.makeText(context, str, 0).show();
                }

                @Override // com.autel.drone.sdk.vmodelx.utils.AutelToastCenter.IToast
                public void longToast(@Nullable String str) {
                    Toast.makeText(context, str, 1).show();
                }
            };
        }
        initToastObserver();
    }
}
