package com.autel.base.proguard;

import android.media.MediaCodec;
import androidx.annotation.RequiresApi;

@RequiresApi(api = 21)
/* loaded from: expose-release.aar:classes.jar:com/autel/base/proguard/a0.class */
public abstract class a0<T> extends MediaCodec.Callback {
    public int a = 0;
    public long b;

    public abstract void a();
}
