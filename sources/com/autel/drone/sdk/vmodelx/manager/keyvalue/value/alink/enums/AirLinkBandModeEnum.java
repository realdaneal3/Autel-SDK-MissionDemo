package com.autel.drone.sdk.vmodelx.manager.keyvalue.value.alink.enums;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(mv = {1, 5, 1}, k = 1, xi = 48, d1 = {"��\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n��\n\u0002\u0010\b\n\u0002\b\r\b\u0086\u0001\u0018�� \u000f2\b\u0012\u0004\u0012\u00020��0\u0001:\u0001\u000fB\u000f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n��\u001a\u0004\b\u0005\u0010\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000e¨\u0006\u0010"}, d2 = {"Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/alink/enums/AirLinkBandModeEnum;", "", "value", "", "(Ljava/lang/String;II)V", "getValue", "()I", "BAND_MODE_UNKNOWN", "BAND_MODE_24G", "BAND_MODE_52G", "BAND_MODE_24_52G", "BAND_MODE_58G", "BAND_MODE_24_58G", "BAND_MODE_52_58G", "BAND_MODE_24_52_58G", "Companion", "expose_release"})
/* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/vmodelx/manager/keyvalue/value/alink/enums/AirLinkBandModeEnum.class */
public enum AirLinkBandModeEnum {
    BAND_MODE_UNKNOWN(0),
    BAND_MODE_24G(1),
    BAND_MODE_52G(2),
    BAND_MODE_24_52G(3),
    BAND_MODE_58G(4),
    BAND_MODE_24_58G(5),
    BAND_MODE_52_58G(6),
    BAND_MODE_24_52_58G(7);


    @NotNull
    public static final Companion Companion = new Companion(null);
    private final int value;

    @Metadata(mv = {1, 5, 1}, k = 1, xi = 48, d1 = {"��\u001a\n\u0002\u0018\u0002\n\u0002\u0010��\n\u0002\b\u0002\n\u0002\u0018\u0002\n��\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\u0003\u0018��2\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u000e\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006J\u000e\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u0004¨\u0006\t"}, d2 = {"Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/alink/enums/AirLinkBandModeEnum$Companion;", "", "()V", "findEnum", "Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/alink/enums/AirLinkBandModeEnum;", "value", "", "findMode", "enum", "expose_release"})
    /* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/vmodelx/manager/keyvalue/value/alink/enums/AirLinkBandModeEnum$Companion.class */
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final AirLinkBandModeEnum findEnum(int i) {
            AirLinkBandModeEnum[] airLinkBandModeEnumArrValues = AirLinkBandModeEnum.values();
            int i2 = 0;
            int length = airLinkBandModeEnumArrValues.length;
            while (i2 < length) {
                AirLinkBandModeEnum airLinkBandModeEnum = airLinkBandModeEnumArrValues[i2];
                i2++;
                if (airLinkBandModeEnum.getValue() == i) {
                    return airLinkBandModeEnum;
                }
            }
            return AirLinkBandModeEnum.BAND_MODE_UNKNOWN;
        }

        public final int findMode(@NotNull AirLinkBandModeEnum airLinkBandModeEnum) {
            Intrinsics.checkNotNullParameter(airLinkBandModeEnum, "enum");
            return airLinkBandModeEnum.getValue();
        }
    }

    AirLinkBandModeEnum(int i) {
        this.value = i;
    }

    public final int getValue() {
        return this.value;
    }
}
