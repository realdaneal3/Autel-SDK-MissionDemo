package com.autel.drone.sdk.vmodelx.manager.keyvalue.value.camera.enums;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(mv = {1, 5, 1}, k = 1, xi = 48, d1 = {"��\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n��\n\u0002\u0010\b\n\u0002\b\u0013\b\u0086\u0001\u0018�� \u00152\b\u0012\u0004\u0012\u00020��0\u0001:\u0001\u0015B\u000f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013j\u0002\b\u0014¨\u0006\u0016"}, d2 = {"Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/camera/enums/CardStatusEnum;", "", "value", "", "(Ljava/lang/String;II)V", "getValue", "()I", "setValue", "(I)V", "READY", "ERROR", "LOW_SPEED", "PROTECTED", "FULL", "NO_CARD", "UNKNOWN_FILESYSTEM", "LOOP_RECORD_LACK_OF_SPACE", "FORMATTING", "FORMAT_FAIL", "FORMAT_SUCCESS", "UNKNOWN", "Companion", "expose_release"})
/* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/vmodelx/manager/keyvalue/value/camera/enums/CardStatusEnum.class */
public enum CardStatusEnum {
    READY(0),
    ERROR(1),
    LOW_SPEED(2),
    PROTECTED(3),
    FULL(4),
    NO_CARD(5),
    UNKNOWN_FILESYSTEM(6),
    LOOP_RECORD_LACK_OF_SPACE(7),
    FORMATTING(8),
    FORMAT_FAIL(9),
    FORMAT_SUCCESS(10),
    UNKNOWN(255);


    @NotNull
    public static final Companion Companion = new Companion(null);
    private int value;

    @Metadata(mv = {1, 5, 1}, k = 1, xi = 48, d1 = {"�� \n\u0002\u0018\u0002\n\u0002\u0010��\n\u0002\b\u0002\n\u0002\u0018\u0002\n��\n\u0002\u0010\b\n��\n\u0002\u0010\u000b\n\u0002\b\u0003\b\u0086\u0003\u0018��2\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u000e\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006J\u000e\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\u0004J\u000e\u0010\n\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\u0004¨\u0006\u000b"}, d2 = {"Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/camera/enums/CardStatusEnum$Companion;", "", "()V", "findEnum", "Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/camera/enums/CardStatusEnum;", "value", "", "isEnable", "", "status", "isUnAvailable", "expose_release"})
    /* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/vmodelx/manager/keyvalue/value/camera/enums/CardStatusEnum$Companion.class */
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final CardStatusEnum findEnum(int i) {
            CardStatusEnum[] cardStatusEnumArrValues = CardStatusEnum.values();
            int i2 = 0;
            int length = cardStatusEnumArrValues.length;
            while (i2 < length) {
                CardStatusEnum cardStatusEnum = cardStatusEnumArrValues[i2];
                i2++;
                if (cardStatusEnum.getValue() == i) {
                    return cardStatusEnum;
                }
            }
            return CardStatusEnum.UNKNOWN;
        }

        public final boolean isEnable(@NotNull CardStatusEnum cardStatusEnum) {
            Intrinsics.checkNotNullParameter(cardStatusEnum, "status");
            return (cardStatusEnum == CardStatusEnum.NO_CARD || cardStatusEnum == CardStatusEnum.UNKNOWN) ? false : true;
        }

        public final boolean isUnAvailable(@NotNull CardStatusEnum cardStatusEnum) {
            Intrinsics.checkNotNullParameter(cardStatusEnum, "status");
            return cardStatusEnum == CardStatusEnum.NO_CARD || cardStatusEnum == CardStatusEnum.UNKNOWN || cardStatusEnum == CardStatusEnum.ERROR;
        }
    }

    CardStatusEnum(int i) {
        this.value = i;
    }

    public final int getValue() {
        return this.value;
    }

    public final void setValue(int i) {
        this.value = i;
    }
}
