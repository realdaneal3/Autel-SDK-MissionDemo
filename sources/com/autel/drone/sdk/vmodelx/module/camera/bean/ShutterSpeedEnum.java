package com.autel.drone.sdk.vmodelx.module.camera.bean;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(mv = {1, 5, 1}, k = 1, xi = 48, d1 = {"��\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n��\n\u0002\u0010\u000e\n\u0002\bO\b\u0086\u0001\u0018�� Q2\b\u0012\u0004\u0012\u00020��0\u0001:\u0001QB\u000f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n��\u001a\u0004\b\u0005\u0010\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013j\u0002\b\u0014j\u0002\b\u0015j\u0002\b\u0016j\u0002\b\u0017j\u0002\b\u0018j\u0002\b\u0019j\u0002\b\u001aj\u0002\b\u001bj\u0002\b\u001cj\u0002\b\u001dj\u0002\b\u001ej\u0002\b\u001fj\u0002\b j\u0002\b!j\u0002\b\"j\u0002\b#j\u0002\b$j\u0002\b%j\u0002\b&j\u0002\b'j\u0002\b(j\u0002\b)j\u0002\b*j\u0002\b+j\u0002\b,j\u0002\b-j\u0002\b.j\u0002\b/j\u0002\b0j\u0002\b1j\u0002\b2j\u0002\b3j\u0002\b4j\u0002\b5j\u0002\b6j\u0002\b7j\u0002\b8j\u0002\b9j\u0002\b:j\u0002\b;j\u0002\b<j\u0002\b=j\u0002\b>j\u0002\b?j\u0002\b@j\u0002\bAj\u0002\bBj\u0002\bCj\u0002\bDj\u0002\bEj\u0002\bFj\u0002\bGj\u0002\bHj\u0002\bIj\u0002\bJj\u0002\bKj\u0002\bLj\u0002\bMj\u0002\bNj\u0002\bOj\u0002\bP¨\u0006R"}, d2 = {"Lcom/autel/drone/sdk/vmodelx/module/camera/bean/ShutterSpeedEnum;", "", "value", "", "(Ljava/lang/String;ILjava/lang/String;)V", "getValue", "()Ljava/lang/String;", "SP_30S", "SP_25S", "SP_20S", "SP_15S", "SP_13S", "SP_10S", "SP_9S", "SP_8S", "SP_6S", "SP_5S", "SP_4S", "SP_3_2S", "SP_3S", "SP_2_5S", "SP_2S", "SP_1_6S", "SP_1_3S", "SP_1S", "SP_1_25", "SP_4_3S", "SP_5_3", "SP_7_2", "SP_1_67", "SP_2", "SP_5_2", "SP_2_5", "SP_2_3", "SP_1_2", "SP_3", "SP_4", "SP_5", "SP_6_25", "SP_4_25", "SP_8", "SP_3_4", "SP_10", "SP_12_5", "SP_15", "SP_20", "SP_24", "SP_25_2", "SP_25", "SP_30", "SP_40", "SP_48", "SP_50", "SP_60", "SP_80", "SP_100", "SP_120", "SP_125", "SP_160", "SP_200", "SP_240", "SP_250", "SP_320", "SP_400", "SP_500", "SP_640", "SP_800", "SP_1000", "SP_1200", "SP_1250", "SP_1600", "SP_2000", "SP_2400", "SP_2500", "SP_3200", "SP_4000", "SP_5000", "SP_6000", "SP_8000", "SP_10000", "SP_UNKNOWN", "Companion", "expose_release"})
/* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/vmodelx/module/camera/bean/ShutterSpeedEnum.class */
public enum ShutterSpeedEnum {
    SP_30S("30"),
    SP_25S("25"),
    SP_20S("20"),
    SP_15S("15"),
    SP_13S("13"),
    SP_10S("10"),
    SP_9S("9"),
    SP_8S("8"),
    SP_6S("6"),
    SP_5S("5"),
    SP_4S("4"),
    SP_3_2S("3.2"),
    SP_3S("3"),
    SP_2_5S("2.5"),
    SP_2S("2"),
    SP_1_6S("1.6"),
    SP_1_3S("1.3"),
    SP_1S("1"),
    SP_1_25("1.25"),
    SP_4_3S("4/3"),
    SP_5_3("5/3"),
    SP_7_2("7/2"),
    SP_1_67("1.67"),
    SP_2("2"),
    SP_5_2("5/2"),
    SP_2_5("2/5"),
    SP_2_3("2/3"),
    SP_1_2("1/2"),
    SP_3("1/3"),
    SP_4("1/4"),
    SP_5("1/5"),
    SP_6_25("1/6.25"),
    SP_4_25("4/25"),
    SP_8("1/8"),
    SP_3_4("3/4"),
    SP_10("1/10"),
    SP_12_5("1/12.5"),
    SP_15("1/15"),
    SP_20("1/20"),
    SP_24("1/24"),
    SP_25_2("2/25"),
    SP_25("1/25"),
    SP_30("1/30"),
    SP_40("1/40"),
    SP_48("1/48"),
    SP_50("1/50"),
    SP_60("1/60"),
    SP_80("1/80"),
    SP_100("1/100"),
    SP_120("1/120"),
    SP_125("1/125"),
    SP_160("1/160"),
    SP_200("1/200"),
    SP_240("1/240"),
    SP_250("1/250"),
    SP_320("1/320"),
    SP_400("1/400"),
    SP_500("1/500"),
    SP_640("1/640"),
    SP_800("1/800"),
    SP_1000("1/1000"),
    SP_1200("1/1200"),
    SP_1250("1/1250"),
    SP_1600("1/1600"),
    SP_2000("1/2000"),
    SP_2400("1/2400"),
    SP_2500("1/2500"),
    SP_3200("1/3200"),
    SP_4000("1/4000"),
    SP_5000("1/5000"),
    SP_6000("1/6000"),
    SP_8000("1/8000"),
    SP_10000("1/10000"),
    SP_UNKNOWN("unknown");


    @NotNull
    public static final Companion Companion = new Companion(null);

    @NotNull
    private final String value;

    @Metadata(mv = {1, 5, 1}, k = 1, xi = 48, d1 = {"��\u0018\n\u0002\u0018\u0002\n\u0002\u0010��\n\u0002\b\u0002\n\u0002\u0018\u0002\n��\n\u0002\u0010\u000e\n��\b\u0086\u0003\u0018��2\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u000e\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006¨\u0006\u0007"}, d2 = {"Lcom/autel/drone/sdk/vmodelx/module/camera/bean/ShutterSpeedEnum$Companion;", "", "()V", "find", "Lcom/autel/drone/sdk/vmodelx/module/camera/bean/ShutterSpeedEnum;", "value", "", "expose_release"})
    /* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/vmodelx/module/camera/bean/ShutterSpeedEnum$Companion.class */
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final ShutterSpeedEnum find(@NotNull String str) {
            Intrinsics.checkNotNullParameter(str, "value");
            ShutterSpeedEnum[] shutterSpeedEnumArrValues = ShutterSpeedEnum.values();
            int i = 0;
            int length = shutterSpeedEnumArrValues.length;
            while (i < length) {
                ShutterSpeedEnum shutterSpeedEnum = shutterSpeedEnumArrValues[i];
                i++;
                if (Intrinsics.areEqual(shutterSpeedEnum.getValue(), str)) {
                    return shutterSpeedEnum;
                }
            }
            return ShutterSpeedEnum.SP_UNKNOWN;
        }
    }

    ShutterSpeedEnum(String str) {
        this.value = str;
    }

    @NotNull
    public final String getValue() {
        return this.value;
    }
}
