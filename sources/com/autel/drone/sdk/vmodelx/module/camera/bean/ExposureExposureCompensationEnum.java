package com.autel.drone.sdk.vmodelx.module.camera.bean;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

@Metadata(mv = {1, 5, 1}, k = 1, xi = 48, d1 = {"��\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n��\n\u0002\u0010\u0006\n\u0002\b\u0018\b\u0086\u0001\u0018�� \u001a2\b\u0012\u0004\u0012\u00020��0\u0001:\u0001\u001aB\u000f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n��\u001a\u0004\b\u0005\u0010\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013j\u0002\b\u0014j\u0002\b\u0015j\u0002\b\u0016j\u0002\b\u0017j\u0002\b\u0018j\u0002\b\u0019¨\u0006\u001b"}, d2 = {"Lcom/autel/drone/sdk/vmodelx/module/camera/bean/ExposureExposureCompensationEnum;", "", "value", "", "(Ljava/lang/String;ID)V", "getValue", "()D", "N30", "N27", "N23", "N20", "N17", "N13", "N10", "N07", "N03", "N00", "P03", "P07", "P10", "P13", "P17", "P20", "P23", "P27", "P30", "Companion", "expose_release"})
/* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/vmodelx/module/camera/bean/ExposureExposureCompensationEnum.class */
public enum ExposureExposureCompensationEnum {
    N30(-3.0d),
    N27(-2.7d),
    N23(-2.3d),
    N20(-2.0d),
    N17(-1.7d),
    N13(-1.3d),
    N10(-1.0d),
    N07(-0.7d),
    N03(-0.3d),
    N00(0.0d),
    P03(0.3d),
    P07(0.7d),
    P10(1.0d),
    P13(1.3d),
    P17(1.7d),
    P20(2.0d),
    P23(2.3d),
    P27(2.7d),
    P30(3.0d);


    @NotNull
    public static final Companion Companion = new Companion(null);
    private final double value;

    @Metadata(mv = {1, 5, 1}, k = 1, xi = 48, d1 = {"��\u0018\n\u0002\u0018\u0002\n\u0002\u0010��\n\u0002\b\u0002\n\u0002\u0018\u0002\n��\n\u0002\u0010\u0007\n��\b\u0086\u0003\u0018��2\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u000e\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006¨\u0006\u0007"}, d2 = {"Lcom/autel/drone/sdk/vmodelx/module/camera/bean/ExposureExposureCompensationEnum$Companion;", "", "()V", "find", "Lcom/autel/drone/sdk/vmodelx/module/camera/bean/ExposureExposureCompensationEnum;", "value", "", "expose_release"})
    /* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/vmodelx/module/camera/bean/ExposureExposureCompensationEnum$Companion.class */
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final ExposureExposureCompensationEnum find(float f) {
            ExposureExposureCompensationEnum[] exposureExposureCompensationEnumArrValues = ExposureExposureCompensationEnum.values();
            int i = 0;
            int length = exposureExposureCompensationEnumArrValues.length;
            while (i < length) {
                ExposureExposureCompensationEnum exposureExposureCompensationEnum = exposureExposureCompensationEnumArrValues[i];
                i++;
                if (exposureExposureCompensationEnum.getValue() == ((double) f)) {
                    return exposureExposureCompensationEnum;
                }
            }
            return ExposureExposureCompensationEnum.N30;
        }
    }

    ExposureExposureCompensationEnum(double d) {
        this.value = d;
    }

    public final double getValue() {
        return this.value;
    }
}
