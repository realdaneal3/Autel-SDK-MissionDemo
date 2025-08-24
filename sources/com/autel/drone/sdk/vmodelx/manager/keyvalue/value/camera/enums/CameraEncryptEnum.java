package com.autel.drone.sdk.vmodelx.manager.keyvalue.value.camera.enums;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

@Metadata(mv = {1, 5, 1}, k = 1, xi = 48, d1 = {"��\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n��\n\u0002\u0010\b\n\u0002\b\b\b\u0086\u0001\u0018�� \n2\b\u0012\u0004\u0012\u00020��0\u0001:\u0001\nB\u000f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n��\u001a\u0004\b\u0005\u0010\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\t¨\u0006\u000b"}, d2 = {"Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/camera/enums/CameraEncryptEnum;", "", "value", "", "(Ljava/lang/String;II)V", "getValue", "()I", "CLOSE", "OPEN", "ALL", "Companion", "expose_release"})
/* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/vmodelx/manager/keyvalue/value/camera/enums/CameraEncryptEnum.class */
public enum CameraEncryptEnum {
    CLOSE(0),
    OPEN(1),
    ALL(2);


    @NotNull
    public static final Companion Companion = new Companion(null);
    private final int value;

    @Metadata(mv = {1, 5, 1}, k = 1, xi = 48, d1 = {"��\u0018\n\u0002\u0018\u0002\n\u0002\u0010��\n\u0002\b\u0002\n\u0002\u0018\u0002\n��\n\u0002\u0010\b\n��\b\u0086\u0003\u0018��2\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u000e\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006¨\u0006\u0007"}, d2 = {"Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/camera/enums/CameraEncryptEnum$Companion;", "", "()V", "findEnum", "Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/camera/enums/CameraEncryptEnum;", "value", "", "expose_release"})
    /* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/vmodelx/manager/keyvalue/value/camera/enums/CameraEncryptEnum$Companion.class */
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final CameraEncryptEnum findEnum(int i) {
            CameraEncryptEnum[] cameraEncryptEnumArrValues = CameraEncryptEnum.values();
            int i2 = 0;
            int length = cameraEncryptEnumArrValues.length;
            while (i2 < length) {
                CameraEncryptEnum cameraEncryptEnum = cameraEncryptEnumArrValues[i2];
                i2++;
                if (cameraEncryptEnum.getValue() == i) {
                    return cameraEncryptEnum;
                }
            }
            return CameraEncryptEnum.CLOSE;
        }
    }

    CameraEncryptEnum(int i) {
        this.value = i;
    }

    public final int getValue() {
        return this.value;
    }
}
