package com.autel.drone.sdk.vmodelx.manager.keyvalue.key.base;

import androidx.annotation.NonNull;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.key.base.AutelKey;
import com.autel.drone.sdk.vmodelx.module.camera.bean.LensTypeEnum;

/* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/vmodelx/manager/keyvalue/key/base/KeyTools.class */
public class KeyTools {
    @NonNull
    public static <T> AutelKey<T> createKey(AutelKeyInfo<T> autelKeyInfo) {
        return AutelKey.create(autelKeyInfo);
    }

    @NonNull
    public static <T> AutelKey<T> createKey(AutelKeyInfo<T> autelKeyInfo, int i, int i2) {
        return AutelKey.create(autelKeyInfo, i, i2);
    }

    @NonNull
    public static <T> AutelKey<T> createKey(AutelKeyInfo<T> autelKeyInfo, int i) {
        return AutelKey.create(autelKeyInfo, i);
    }

    @NonNull
    public static <T> AutelKey<T> createLensKey(AutelKeyInfo<T> autelKeyInfo, int i, int i2) {
        return AutelKey.create(autelKeyInfo, i, i2);
    }

    @NonNull
    public static <T> AutelKey<T> createLensKey(AutelKeyInfo<T> autelKeyInfo, LensTypeEnum lensTypeEnum) {
        return AutelKey.create(autelKeyInfo, lensTypeEnum);
    }

    @NonNull
    public static <T, R> AutelKey.ActionKey<T, R> createKey(AutelActionKeyInfo<T, R> autelActionKeyInfo) {
        return AutelKey.create((AutelActionKeyInfo) autelActionKeyInfo);
    }

    @NonNull
    public static <T, R> AutelKey.ActionKey<T, R> createKey(AutelActionKeyInfo<T, R> autelActionKeyInfo, int i, int i2) {
        return AutelKey.create((AutelActionKeyInfo) autelActionKeyInfo, i, i2);
    }

    @NonNull
    public static <T, R> AutelKey.ActionKey<T, R> createKey(AutelActionKeyInfo<T, R> autelActionKeyInfo, int i) {
        return AutelKey.create((AutelActionKeyInfo) autelActionKeyInfo, i);
    }

    @NonNull
    public static <T, R> AutelKey.ActionKey<T, R> createKey(AutelActionKeyInfo<T, R> autelActionKeyInfo, LensTypeEnum lensTypeEnum) {
        return AutelKey.create((AutelActionKeyInfo) autelActionKeyInfo, lensTypeEnum);
    }
}
