package com.autel.drone.sdk.linkage;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import kotlin.Metadata;
import org.jetbrains.annotations.Nullable;

@Metadata(mv = {1, 5, 1}, bv = {}, k = 1, d1 = {"��\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018��2\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/autel/drone/sdk/linkage/UsbStartActivity;", "Landroid/app/Activity;", "<init>", "()V", "linkage_release"})
/* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/linkage/UsbStartActivity.class */
public final class UsbStartActivity extends Activity {
    @Override // android.app.Activity
    public final void onCreate(@Nullable Bundle bundle) {
        super.onCreate(bundle);
        Intent intent = new Intent();
        intent.setClassName(getPackageName(), "com.autel.enterprise.SplashActivity");
        intent.addFlags(268435456);
        startActivity(intent);
        finish();
    }
}
