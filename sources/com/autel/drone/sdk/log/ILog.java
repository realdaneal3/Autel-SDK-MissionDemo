package com.autel.drone.sdk.log;

import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv = {1, 5, 1}, k = 1, xi = 48, d1 = {"�� \n\u0002\u0018\u0002\n\u0002\u0010��\n��\n\u0002\u0010\u0002\n��\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0003\n\u0002\b\u0004\bf\u0018��2\u00020\u0001J$\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\bH&J$\u0010\t\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\bH&J$\u0010\n\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\bH&J$\u0010\u000b\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\bH&¨\u0006\f"}, d2 = {"Lcom/autel/drone/sdk/log/ILog;", "", "d", "", "tag", "", "msg", "throwable", "", "e", "i", "w", "libbase_release"})
/* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/log/ILog.class */
public interface ILog {

    @Metadata(mv = {1, 5, 1}, k = 3, xi = 48)
    /* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/log/ILog$DefaultImpls.class */
    public static final class DefaultImpls {
        public static /* synthetic */ void d$default(ILog iLog, String str, String str2, Throwable th, int i, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: d");
            }
            if ((i & 4) != 0) {
                th = null;
            }
            iLog.d(str, str2, th);
        }

        public static /* synthetic */ void i$default(ILog iLog, String str, String str2, Throwable th, int i, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: i");
            }
            if ((i & 4) != 0) {
                th = null;
            }
            iLog.i(str, str2, th);
        }

        public static /* synthetic */ void w$default(ILog iLog, String str, String str2, Throwable th, int i, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: w");
            }
            if ((i & 4) != 0) {
                th = null;
            }
            iLog.w(str, str2, th);
        }

        public static /* synthetic */ void e$default(ILog iLog, String str, String str2, Throwable th, int i, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: e");
            }
            if ((i & 4) != 0) {
                th = null;
            }
            iLog.e(str, str2, th);
        }
    }

    void d(@NotNull String str, @NotNull String str2, @Nullable Throwable th);

    void i(@NotNull String str, @NotNull String str2, @Nullable Throwable th);

    void w(@NotNull String str, @NotNull String str2, @Nullable Throwable th);

    void e(@NotNull String str, @NotNull String str2, @Nullable Throwable th);
}
