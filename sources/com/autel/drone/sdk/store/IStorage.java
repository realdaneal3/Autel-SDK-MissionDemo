package com.autel.drone.sdk.store;

import io.netty.handler.ssl.SslContext;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv = {1, 5, 1}, k = 1, xi = 48, d1 = {"��8\n\u0002\u0018\u0002\n\u0002\u0010��\n��\n\u0002\u0010\u000b\n��\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0007\bf\u0018��2\u00020\u0001J!\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003H&¢\u0006\u0002\u0010\u0007J!\u0010\b\u001a\u00020\t2\u0006\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\tH&¢\u0006\u0002\u0010\nJ!\u0010\u000b\u001a\u00020\f2\u0006\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\fH&¢\u0006\u0002\u0010\rJ!\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u000fH&¢\u0006\u0002\u0010\u0010J\u001e\u0010\u0011\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005H&J\u0010\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0004\u001a\u00020\u0005H&J\u0018\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0015\u001a\u00020\u0003H&J\u0018\u0010\u0016\u001a\u00020\u00132\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0015\u001a\u00020\tH&J\u0018\u0010\u0017\u001a\u00020\u00132\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0015\u001a\u00020\fH&J\u0018\u0010\u0018\u001a\u00020\u00132\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0015\u001a\u00020\u000fH&J\u001a\u0010\u0019\u001a\u00020\u00132\u0006\u0010\u0004\u001a\u00020\u00052\b\u0010\u0015\u001a\u0004\u0018\u00010\u0005H&¨\u0006\u001a"}, d2 = {"Lcom/autel/drone/sdk/store/IStorage;", "", "getBooleanValue", "", SslContext.ALIAS, "", "defaultValue", "(Ljava/lang/String;Ljava/lang/Boolean;)Z", "getFloatValue", "", "(Ljava/lang/String;Ljava/lang/Float;)F", "getIntValue", "", "(Ljava/lang/String;Ljava/lang/Integer;)I", "getLongValue", "", "(Ljava/lang/String;Ljava/lang/Long;)J", "getStringValue", "removeValueForKey", "", "setBooleanValue", "value", "setFloatValue", "setIntValue", "setLongValue", "setStringValue", "libbase_release"})
/* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/store/IStorage.class */
public interface IStorage {

    @Metadata(mv = {1, 5, 1}, k = 3, xi = 48)
    /* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/store/IStorage$DefaultImpls.class */
    public static final class DefaultImpls {
        public static /* synthetic */ boolean getBooleanValue$default(IStorage iStorage, String str, Boolean bool, int i, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getBooleanValue");
            }
            if ((i & 2) != 0) {
                bool = Boolean.FALSE;
            }
            return iStorage.getBooleanValue(str, bool);
        }

        public static /* synthetic */ int getIntValue$default(IStorage iStorage, String str, Integer num, int i, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getIntValue");
            }
            if ((i & 2) != 0) {
                num = 0;
            }
            return iStorage.getIntValue(str, num);
        }

        public static /* synthetic */ long getLongValue$default(IStorage iStorage, String str, Long l, int i, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getLongValue");
            }
            if ((i & 2) != 0) {
                l = 0L;
            }
            return iStorage.getLongValue(str, l);
        }

        public static /* synthetic */ float getFloatValue$default(IStorage iStorage, String str, Float f, int i, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getFloatValue");
            }
            if ((i & 2) != 0) {
                f = Float.valueOf(0.0f);
            }
            return iStorage.getFloatValue(str, f);
        }

        public static /* synthetic */ String getStringValue$default(IStorage iStorage, String str, String str2, int i, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getStringValue");
            }
            if ((i & 2) != 0) {
                str2 = "";
            }
            return iStorage.getStringValue(str, str2);
        }
    }

    void setBooleanValue(@NotNull String str, boolean z);

    boolean getBooleanValue(@NotNull String str, @Nullable Boolean bool);

    void setIntValue(@NotNull String str, int i);

    int getIntValue(@NotNull String str, @Nullable Integer num);

    void setLongValue(@NotNull String str, long j);

    long getLongValue(@NotNull String str, @Nullable Long l);

    void setFloatValue(@NotNull String str, float f);

    float getFloatValue(@NotNull String str, @Nullable Float f);

    void setStringValue(@NotNull String str, @Nullable String str2);

    @Nullable
    String getStringValue(@NotNull String str, @Nullable String str2);

    void removeValueForKey(@NotNull String str);
}
