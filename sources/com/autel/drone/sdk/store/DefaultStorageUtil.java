package com.autel.drone.sdk.store;

import android.content.Context;
import android.content.SharedPreferences;
import io.netty.handler.ssl.SslContext;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv = {1, 5, 1}, k = 1, xi = 48, d1 = {"��L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n��\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n��\n\u0002\u0018\u0002\n��\n\u0002\u0010\u000b\n��\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0007\u0018��2\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u001f\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\fH\u0016¢\u0006\u0002\u0010\u0010J\u001f\u0010\u0011\u001a\u00020\u00122\u0006\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0012H\u0016¢\u0006\u0002\u0010\u0013J\u001f\u0010\u0014\u001a\u00020\u00152\u0006\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0015H\u0016¢\u0006\u0002\u0010\u0016J\u001f\u0010\u0017\u001a\u00020\u00182\u0006\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0018H\u0016¢\u0006\u0002\u0010\u0019J\u001c\u0010\u001a\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eH\u0016J\u0010\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\r\u001a\u00020\u000eH\u0016J\u0018\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u001e\u001a\u00020\fH\u0016J\u0018\u0010\u001f\u001a\u00020\u001c2\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u001e\u001a\u00020\u0012H\u0016J\u0018\u0010 \u001a\u00020\u001c2\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u001e\u001a\u00020\u0015H\u0016J\u0018\u0010!\u001a\u00020\u001c2\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u001e\u001a\u00020\u0018H\u0016J\u001a\u0010\"\u001a\u00020\u001c2\u0006\u0010\r\u001a\u00020\u000e2\b\u0010\u001e\u001a\u0004\u0018\u00010\u000eH\u0016R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n��\u001a\u0004\b\u0005\u0010\u0006R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n��R\u000e\u0010\t\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n��¨\u0006#"}, d2 = {"Lcom/autel/drone/sdk/store/DefaultStorageUtil;", "Lcom/autel/drone/sdk/store/IStorage;", "context", "Landroid/content/Context;", "(Landroid/content/Context;)V", "getContext", "()Landroid/content/Context;", "editor", "Landroid/content/SharedPreferences$Editor;", "sp", "Landroid/content/SharedPreferences;", "getBooleanValue", "", SslContext.ALIAS, "", "defaultValue", "(Ljava/lang/String;Ljava/lang/Boolean;)Z", "getFloatValue", "", "(Ljava/lang/String;Ljava/lang/Float;)F", "getIntValue", "", "(Ljava/lang/String;Ljava/lang/Integer;)I", "getLongValue", "", "(Ljava/lang/String;Ljava/lang/Long;)J", "getStringValue", "removeValueForKey", "", "setBooleanValue", "value", "setFloatValue", "setIntValue", "setLongValue", "setStringValue", "libbase_release"})
/* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/store/DefaultStorageUtil.class */
public final class DefaultStorageUtil implements IStorage {

    @NotNull
    private final Context context;

    @NotNull
    private final SharedPreferences sp;

    @NotNull
    private final SharedPreferences.Editor editor;

    public DefaultStorageUtil(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.context = context;
        SharedPreferences sharedPreferences = context.getSharedPreferences("autel_sp", 0);
        Intrinsics.checkNotNullExpressionValue(sharedPreferences, "context.getSharedPrefere…p\", Context.MODE_PRIVATE)");
        this.sp = sharedPreferences;
        SharedPreferences.Editor editorEdit = sharedPreferences.edit();
        Intrinsics.checkNotNullExpressionValue(editorEdit, "sp.edit()");
        this.editor = editorEdit;
    }

    @NotNull
    public final Context getContext() {
        return this.context;
    }

    @Override // com.autel.drone.sdk.store.IStorage
    public void setBooleanValue(@NotNull String str, boolean z) {
        Intrinsics.checkNotNullParameter(str, SslContext.ALIAS);
        this.editor.putBoolean(str, z);
        this.editor.apply();
    }

    @Override // com.autel.drone.sdk.store.IStorage
    public boolean getBooleanValue(@NotNull String str, @Nullable Boolean bool) {
        Intrinsics.checkNotNullParameter(str, SslContext.ALIAS);
        return this.sp.getBoolean(str, bool == null ? false : bool.booleanValue());
    }

    @Override // com.autel.drone.sdk.store.IStorage
    public void setIntValue(@NotNull String str, int i) {
        Intrinsics.checkNotNullParameter(str, SslContext.ALIAS);
        this.editor.putInt(str, i);
        this.editor.apply();
    }

    @Override // com.autel.drone.sdk.store.IStorage
    public int getIntValue(@NotNull String str, @Nullable Integer num) {
        Intrinsics.checkNotNullParameter(str, SslContext.ALIAS);
        return this.sp.getInt(str, num == null ? 0 : num.intValue());
    }

    @Override // com.autel.drone.sdk.store.IStorage
    public void setLongValue(@NotNull String str, long j) {
        Intrinsics.checkNotNullParameter(str, SslContext.ALIAS);
        this.editor.putLong(str, j);
        this.editor.apply();
    }

    @Override // com.autel.drone.sdk.store.IStorage
    public long getLongValue(@NotNull String str, @Nullable Long l) {
        Intrinsics.checkNotNullParameter(str, SslContext.ALIAS);
        return this.sp.getLong(str, l == null ? 0L : l.longValue());
    }

    @Override // com.autel.drone.sdk.store.IStorage
    public void setFloatValue(@NotNull String str, float f) {
        Intrinsics.checkNotNullParameter(str, SslContext.ALIAS);
        this.editor.putFloat(str, f);
        this.editor.apply();
    }

    @Override // com.autel.drone.sdk.store.IStorage
    public float getFloatValue(@NotNull String str, @Nullable Float f) {
        Intrinsics.checkNotNullParameter(str, SslContext.ALIAS);
        return this.sp.getFloat(str, f == null ? 0.0f : f.floatValue());
    }

    @Override // com.autel.drone.sdk.store.IStorage
    public void setStringValue(@NotNull String str, @Nullable String str2) {
        Intrinsics.checkNotNullParameter(str, SslContext.ALIAS);
        this.editor.putString(str, str2);
        this.editor.apply();
    }

    @Override // com.autel.drone.sdk.store.IStorage
    @Nullable
    public String getStringValue(@NotNull String str, @Nullable String str2) {
        Intrinsics.checkNotNullParameter(str, SslContext.ALIAS);
        return this.sp.getString(str, str2);
    }

    @Override // com.autel.drone.sdk.store.IStorage
    public void removeValueForKey(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, SslContext.ALIAS);
        this.editor.remove(str);
        this.editor.commit();
    }
}
