package com.autel.drone.sdk.vmodelx.interfaces.file;

import kotlin.Metadata;
import org.jetbrains.annotations.Nullable;

@Metadata(mv = {1, 5, 1}, k = 1, xi = 48, d1 = {"��\u001e\n\u0002\u0018\u0002\n\u0002\u0010��\n��\n\u0002\u0010\u0002\n��\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n��\bf\u0018��2\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\u001a\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\u00052\b\u0010\b\u001a\u0004\u0018\u00010\tH&¨\u0006\n"}, d2 = {"Lcom/autel/drone/sdk/vmodelx/interfaces/file/FileQueryListener;", "", "onFail", "", "code", "", "onResponse", "resultCode", "files", "", "expose_release"})
/* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/vmodelx/interfaces/file/FileQueryListener.class */
public interface FileQueryListener {
    void onResponse(int i, @Nullable String str);

    void onFail(int i);
}
