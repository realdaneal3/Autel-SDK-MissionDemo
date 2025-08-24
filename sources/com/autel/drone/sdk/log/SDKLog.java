package com.autel.drone.sdk.log;

import android.util.Log;
import com.autel.drone.sdk.log.ILog;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv = {1, 5, 1}, k = 1, xi = 48, d1 = {"��2\n\u0002\u0018\u0002\n\u0002\u0010��\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n��\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0003\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0003\bÆ\u0002\u0018��2\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0018\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\fH\u0007J\"\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000fH\u0007J\u0018\u0010\u0010\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\fH\u0007J\"\u0010\u0010\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000fH\u0007J\u0018\u0010\u0011\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\fH\u0007J\"\u0010\u0011\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000fH\u0007J\u001c\u0010\u0012\u001a\u00020\n2\b\b\u0002\u0010\u0013\u001a\u00020\u00142\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u0004J\u0018\u0010\u0016\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\fH\u0007J\"\u0010\u0016\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000fH\u0007R\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\b¨\u0006\u0017"}, d2 = {"Lcom/autel/drone/sdk/log/SDKLog;", "", "()V", "mLogger", "Lcom/autel/drone/sdk/log/ILog;", "getMLogger", "()Lcom/autel/drone/sdk/log/ILog;", "setMLogger", "(Lcom/autel/drone/sdk/log/ILog;)V", "d", "", "tag", "", "msg", "throwable", "", "e", "i", "init", "debug", "", "log", "w", "libbase_release"})
/* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/log/SDKLog.class */
public final class SDKLog {

    @NotNull
    public static final SDKLog INSTANCE = new SDKLog();

    @Nullable
    private static ILog mLogger;

    private SDKLog() {
    }

    public static /* synthetic */ void init$default(SDKLog sDKLog, boolean z, ILog iLog, int i, Object obj) {
        if ((i & 1) != 0) {
            z = false;
        }
        if ((i & 2) != 0) {
            iLog = null;
        }
        sDKLog.init(z, iLog);
    }

    @JvmStatic
    public static final void d(@NotNull String str, @NotNull String str2) {
        Intrinsics.checkNotNullParameter(str, "tag");
        Intrinsics.checkNotNullParameter(str2, "msg");
        ILog iLog = mLogger;
        if (iLog == null) {
            return;
        }
        ILog.DefaultImpls.d$default(iLog, str, str2, null, 4, null);
    }

    @JvmStatic
    public static final void d(@NotNull String str, @NotNull String str2, @Nullable Throwable th) {
        Intrinsics.checkNotNullParameter(str, "tag");
        Intrinsics.checkNotNullParameter(str2, "msg");
        ILog iLog = mLogger;
        if (iLog == null) {
            return;
        }
        iLog.d(str, str2, th);
    }

    @JvmStatic
    public static final void i(@NotNull String str, @NotNull String str2) {
        Intrinsics.checkNotNullParameter(str, "tag");
        Intrinsics.checkNotNullParameter(str2, "msg");
        ILog iLog = mLogger;
        if (iLog == null) {
            return;
        }
        ILog.DefaultImpls.i$default(iLog, str, str2, null, 4, null);
    }

    @JvmStatic
    public static final void i(@NotNull String str, @NotNull String str2, @Nullable Throwable th) {
        Intrinsics.checkNotNullParameter(str, "tag");
        Intrinsics.checkNotNullParameter(str2, "msg");
        ILog iLog = mLogger;
        if (iLog == null) {
            return;
        }
        iLog.i(str, str2, th);
    }

    @JvmStatic
    public static final void w(@NotNull String str, @NotNull String str2) {
        Intrinsics.checkNotNullParameter(str, "tag");
        Intrinsics.checkNotNullParameter(str2, "msg");
        ILog iLog = mLogger;
        if (iLog == null) {
            return;
        }
        ILog.DefaultImpls.w$default(iLog, str, str2, null, 4, null);
    }

    @JvmStatic
    public static final void w(@NotNull String str, @NotNull String str2, @Nullable Throwable th) {
        Intrinsics.checkNotNullParameter(str, "tag");
        Intrinsics.checkNotNullParameter(str2, "msg");
        ILog iLog = mLogger;
        if (iLog == null) {
            return;
        }
        iLog.w(str, str2, th);
    }

    @JvmStatic
    public static final void e(@NotNull String str, @NotNull String str2) {
        Intrinsics.checkNotNullParameter(str, "tag");
        Intrinsics.checkNotNullParameter(str2, "msg");
        ILog iLog = mLogger;
        if (iLog == null) {
            return;
        }
        ILog.DefaultImpls.e$default(iLog, str, str2, null, 4, null);
    }

    @JvmStatic
    public static final void e(@NotNull String str, @NotNull String str2, @Nullable Throwable th) {
        Intrinsics.checkNotNullParameter(str, "tag");
        Intrinsics.checkNotNullParameter(str2, "msg");
        ILog iLog = mLogger;
        if (iLog == null) {
            return;
        }
        iLog.e(str, str2, th);
    }

    @Nullable
    public final ILog getMLogger() {
        return mLogger;
    }

    public final void setMLogger(@Nullable ILog iLog) {
        mLogger = iLog;
    }

    public final void init(boolean z, @Nullable ILog iLog) {
        if (iLog == null) {
            iLog = z ? new ILog() { // from class: com.autel.drone.sdk.log.SDKLog.init.1
                @Override // com.autel.drone.sdk.log.ILog
                public void d(@NotNull String str, @NotNull String str2, @Nullable Throwable th) {
                    Intrinsics.checkNotNullParameter(str, "tag");
                    Intrinsics.checkNotNullParameter(str2, "msg");
                    Log.d(str, str2, th);
                }

                @Override // com.autel.drone.sdk.log.ILog
                public void i(@NotNull String str, @NotNull String str2, @Nullable Throwable th) {
                    Intrinsics.checkNotNullParameter(str, "tag");
                    Intrinsics.checkNotNullParameter(str2, "msg");
                    Log.i(str, str2, th);
                }

                @Override // com.autel.drone.sdk.log.ILog
                public void w(@NotNull String str, @NotNull String str2, @Nullable Throwable th) {
                    Intrinsics.checkNotNullParameter(str, "tag");
                    Intrinsics.checkNotNullParameter(str2, "msg");
                    Log.w(str, str2, th);
                }

                @Override // com.autel.drone.sdk.log.ILog
                public void e(@NotNull String str, @NotNull String str2, @Nullable Throwable th) {
                    Intrinsics.checkNotNullParameter(str, "tag");
                    Intrinsics.checkNotNullParameter(str2, "msg");
                    Log.e(str, str2, th);
                }
            } : null;
        }
        mLogger = iLog;
    }
}
