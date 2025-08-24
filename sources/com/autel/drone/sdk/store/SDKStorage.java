package com.autel.drone.sdk.store;

import android.content.Context;
import io.netty.handler.ssl.SslContext;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv = {1, 5, 1}, k = 1, xi = 48, d1 = {"��@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n��\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u0002\n��\n\u0002\u0018\u0002\n\u0002\b\t\bÆ\u0002\u0018��2\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u001f\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\tH\u0016¢\u0006\u0002\u0010\rJ\u001f\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\u000fH\u0016¢\u0006\u0002\u0010\u0010J\u001f\u0010\u0011\u001a\u00020\u00122\u0006\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\u0012H\u0016¢\u0006\u0002\u0010\u0013J\u001f\u0010\u0014\u001a\u00020\u00152\u0006\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\u0015H\u0016¢\u0006\u0002\u0010\u0016J\u001c\u0010\u0017\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0016J\u001a\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u001b2\n\b\u0002\u0010\u001c\u001a\u0004\u0018\u00010\u0001J\u0010\u0010\u001d\u001a\u00020\u00192\u0006\u0010\n\u001a\u00020\u000bH\u0016J\u0018\u0010\u001e\u001a\u00020\u00192\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\u001f\u001a\u00020\tH\u0016J\u0018\u0010 \u001a\u00020\u00192\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\u001f\u001a\u00020\u000fH\u0016J\u0018\u0010!\u001a\u00020\u00192\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\u001f\u001a\u00020\u0012H\u0016J\u0018\u0010\"\u001a\u00020\u00192\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\u001f\u001a\u00020\u0015H\u0016J\u001a\u0010#\u001a\u00020\u00192\u0006\u0010\n\u001a\u00020\u000b2\b\u0010\u001f\u001a\u0004\u0018\u00010\u000bH\u0016R\u001a\u0010\u0003\u001a\u00020\u0001X\u0086.¢\u0006\u000e\n��\u001a\u0004\b\u0004\u0010\u0005\"\u0004\b\u0006\u0010\u0007¨\u0006$"}, d2 = {"Lcom/autel/drone/sdk/store/SDKStorage;", "Lcom/autel/drone/sdk/store/IStorage;", "()V", "mStorage", "getMStorage", "()Lcom/autel/drone/sdk/store/IStorage;", "setMStorage", "(Lcom/autel/drone/sdk/store/IStorage;)V", "getBooleanValue", "", SslContext.ALIAS, "", "defaultValue", "(Ljava/lang/String;Ljava/lang/Boolean;)Z", "getFloatValue", "", "(Ljava/lang/String;Ljava/lang/Float;)F", "getIntValue", "", "(Ljava/lang/String;Ljava/lang/Integer;)I", "getLongValue", "", "(Ljava/lang/String;Ljava/lang/Long;)J", "getStringValue", "init", "", "context", "Landroid/content/Context;", "storage", "removeValueForKey", "setBooleanValue", "value", "setFloatValue", "setIntValue", "setLongValue", "setStringValue", "libbase_release"})
/* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/store/SDKStorage.class */
public final class SDKStorage implements IStorage {

    @NotNull
    public static final SDKStorage INSTANCE = new SDKStorage();
    public static IStorage mStorage;

    private SDKStorage() {
    }

    public static /* synthetic */ void init$default(SDKStorage sDKStorage, Context context, IStorage iStorage, int i, Object obj) {
        if ((i & 2) != 0) {
            iStorage = null;
        }
        sDKStorage.init(context, iStorage);
    }

    @NotNull
    public final IStorage getMStorage() {
        IStorage iStorage = mStorage;
        if (iStorage != null) {
            return iStorage;
        }
        Intrinsics.throwUninitializedPropertyAccessException("mStorage");
        return null;
    }

    public final void setMStorage(@NotNull IStorage iStorage) {
        Intrinsics.checkNotNullParameter(iStorage, "<set-?>");
        mStorage = iStorage;
    }

    public final void init(@NotNull Context context, @Nullable IStorage iStorage) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (iStorage == null) {
            iStorage = defaultStorageUtil;
            DefaultStorageUtil defaultStorageUtil = new DefaultStorageUtil(context);
        }
        setMStorage(iStorage);
    }

    @Override // com.autel.drone.sdk.store.IStorage
    public void setBooleanValue(@NotNull String str, boolean z) {
        Intrinsics.checkNotNullParameter(str, SslContext.ALIAS);
        getMStorage().setBooleanValue(str, z);
    }

    @Override // com.autel.drone.sdk.store.IStorage
    public boolean getBooleanValue(@NotNull String str, @Nullable Boolean bool) {
        Intrinsics.checkNotNullParameter(str, SslContext.ALIAS);
        return getMStorage().getBooleanValue(str, bool);
    }

    @Override // com.autel.drone.sdk.store.IStorage
    public void setIntValue(@NotNull String str, int i) {
        Intrinsics.checkNotNullParameter(str, SslContext.ALIAS);
        getMStorage().setIntValue(str, i);
    }

    @Override // com.autel.drone.sdk.store.IStorage
    public int getIntValue(@NotNull String str, @Nullable Integer num) {
        Intrinsics.checkNotNullParameter(str, SslContext.ALIAS);
        return getMStorage().getIntValue(str, num);
    }

    @Override // com.autel.drone.sdk.store.IStorage
    public void setLongValue(@NotNull String str, long j) {
        Intrinsics.checkNotNullParameter(str, SslContext.ALIAS);
        getMStorage().setLongValue(str, j);
    }

    @Override // com.autel.drone.sdk.store.IStorage
    public long getLongValue(@NotNull String str, @Nullable Long l) {
        Intrinsics.checkNotNullParameter(str, SslContext.ALIAS);
        return getMStorage().getLongValue(str, l);
    }

    @Override // com.autel.drone.sdk.store.IStorage
    public void setFloatValue(@NotNull String str, float f) {
        Intrinsics.checkNotNullParameter(str, SslContext.ALIAS);
        getMStorage().setFloatValue(str, f);
    }

    @Override // com.autel.drone.sdk.store.IStorage
    public float getFloatValue(@NotNull String str, @Nullable Float f) {
        Intrinsics.checkNotNullParameter(str, SslContext.ALIAS);
        return getMStorage().getFloatValue(str, f);
    }

    @Override // com.autel.drone.sdk.store.IStorage
    public void setStringValue(@NotNull String str, @Nullable String str2) {
        Intrinsics.checkNotNullParameter(str, SslContext.ALIAS);
        getMStorage().setStringValue(str, str2);
    }

    @Override // com.autel.drone.sdk.store.IStorage
    @Nullable
    public String getStringValue(@NotNull String str, @Nullable String str2) {
        Intrinsics.checkNotNullParameter(str, SslContext.ALIAS);
        return getMStorage().getStringValue(str, str2);
    }

    @Override // com.autel.drone.sdk.store.IStorage
    public void removeValueForKey(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, SslContext.ALIAS);
        getMStorage().removeValueForKey(str);
    }
}
