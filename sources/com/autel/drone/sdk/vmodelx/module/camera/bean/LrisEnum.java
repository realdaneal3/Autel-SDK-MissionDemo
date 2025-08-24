package com.autel.drone.sdk.vmodelx.module.camera.bean;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

@Metadata(mv = {1, 5, 1}, k = 1, xi = 48, d1 = {"��\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n��\n\u0002\u0010\b\n\u0002\b\u0016\b\u0086\u0001\u0018�� \u00182\b\u0012\u0004\u0012\u00020��0\u0001:\u0001\u0018B\u000f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n��\u001a\u0004\b\u0005\u0010\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013j\u0002\b\u0014j\u0002\b\u0015j\u0002\b\u0016j\u0002\b\u0017¨\u0006\u0019"}, d2 = {"Lcom/autel/drone/sdk/vmodelx/module/camera/bean/LrisEnum;", "", "value", "", "(Ljava/lang/String;II)V", "getValue", "()I", "LRIS_1_8", "LRIS_2_0", "LRIS_2_2", "LRIS_2_5", "LRIS_2_8", "LRIS_3_2", "LRIS_3_5", "LRIS_4_0", "LRIS_4_5", "LRIS_5_0", "LRIS_5_6", "LRIS_6_3", "LRIS_7_1", "LRIS_8_0", "LRIS_9_0", "LRIS_10", "LRIS_11", "Companion", "expose_release"})
/* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/vmodelx/module/camera/bean/LrisEnum.class */
public enum LrisEnum {
    LRIS_1_8(0),
    LRIS_2_0(1),
    LRIS_2_2(2),
    LRIS_2_5(3),
    LRIS_2_8(4),
    LRIS_3_2(5),
    LRIS_3_5(6),
    LRIS_4_0(7),
    LRIS_4_5(8),
    LRIS_5_0(9),
    LRIS_5_6(10),
    LRIS_6_3(11),
    LRIS_7_1(12),
    LRIS_8_0(13),
    LRIS_9_0(14),
    LRIS_10(15),
    LRIS_11(16);


    @NotNull
    public static final Companion Companion = new Companion(null);
    private final int value;

    @Metadata(mv = {1, 5, 1}, k = 1, xi = 48, d1 = {"��\u0018\n\u0002\u0018\u0002\n\u0002\u0010��\n\u0002\b\u0002\n\u0002\u0018\u0002\n��\n\u0002\u0010\b\n��\b\u0086\u0003\u0018��2\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u000e\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006¨\u0006\u0007"}, d2 = {"Lcom/autel/drone/sdk/vmodelx/module/camera/bean/LrisEnum$Companion;", "", "()V", "find", "Lcom/autel/drone/sdk/vmodelx/module/camera/bean/LrisEnum;", "value", "", "expose_release"})
    /* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/vmodelx/module/camera/bean/LrisEnum$Companion.class */
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final LrisEnum find(int i) {
            LrisEnum[] lrisEnumArrValues = LrisEnum.values();
            int i2 = 0;
            int length = lrisEnumArrValues.length;
            while (i2 < length) {
                LrisEnum lrisEnum = lrisEnumArrValues[i2];
                i2++;
                if (lrisEnum.getValue() == i) {
                    return lrisEnum;
                }
            }
            return LrisEnum.LRIS_2_8;
        }
    }

    LrisEnum(int i) {
        this.value = i;
    }

    public final int getValue() {
        return this.value;
    }
}
