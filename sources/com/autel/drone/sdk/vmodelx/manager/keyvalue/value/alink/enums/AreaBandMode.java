package com.autel.drone.sdk.vmodelx.manager.keyvalue.value.alink.enums;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(mv = {1, 5, 1}, k = 1, xi = 48, d1 = {"��\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n��\n\u0002\u0010\u000e\n��\n\u0002\u0010\b\n\u0002\b\u0016\b\u0086\u0001\u0018�� \u001a2\b\u0012\u0004\u0012\u00020��0\u0001:\u0001\u001aB\u0017\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n��\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n��\u001a\u0004\b\t\u0010\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013j\u0002\b\u0014j\u0002\b\u0015j\u0002\b\u0016j\u0002\b\u0017j\u0002\b\u0018j\u0002\b\u0019¨\u0006\u001b"}, d2 = {"Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/alink/enums/AreaBandMode;", "", "value", "", "mode", "", "(Ljava/lang/String;ILjava/lang/String;I)V", "getMode", "()I", "getValue", "()Ljava/lang/String;", "Other", "China", "Thailand", "Pakistan", "India", "Australian", "EuropeanUnion", "Korea", "Philippines", "TaiWan", "HongKong", "NorthAmerica", "Guam", "Russia", "Japan", "Companion", "expose_release"})
/* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/vmodelx/manager/keyvalue/value/alink/enums/AreaBandMode.class */
public enum AreaBandMode {
    Other("DEFAULT", 5),
    China("CN", 7),
    Thailand("TH", 5),
    Pakistan("PK", 5),
    India("IN", 5),
    Australian("AU", 5),
    EuropeanUnion("", 5),
    Korea("KR", 5),
    Philippines("PH", 7),
    TaiWan("TW", 7),
    HongKong("HK", 7),
    NorthAmerica("US", 7),
    Guam("GU", 7),
    Russia("RU", 7),
    Japan("JP", 1);


    @NotNull
    public static final Companion Companion = new Companion(null);

    @NotNull
    private final String value;
    private final int mode;

    @Metadata(mv = {1, 5, 1}, k = 1, xi = 48, d1 = {"��\u0018\n\u0002\u0018\u0002\n\u0002\u0010��\n\u0002\b\u0002\n\u0002\u0018\u0002\n��\n\u0002\u0010\u000e\n��\b\u0086\u0003\u0018��2\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u000e\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006¨\u0006\u0007"}, d2 = {"Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/alink/enums/AreaBandMode$Companion;", "", "()V", "getAreaMode", "Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/alink/enums/AreaBandMode;", "value", "", "expose_release"})
    /* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/vmodelx/manager/keyvalue/value/alink/enums/AreaBandMode$Companion.class */
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final AreaBandMode getAreaMode(@NotNull String str) {
            Intrinsics.checkNotNullParameter(str, "value");
            AreaBandMode areaBandMode = AreaBandMode.Japan;
            AreaBandMode areaBandMode2 = areaBandMode;
            if (!Intrinsics.areEqual(str, areaBandMode.getValue())) {
                areaBandMode2 = Intrinsics.areEqual(str, AreaBandMode.Philippines.getValue()) ? true : Intrinsics.areEqual(str, AreaBandMode.TaiWan.getValue()) ? true : Intrinsics.areEqual(str, AreaBandMode.HongKong.getValue()) ? true : Intrinsics.areEqual(str, AreaBandMode.NorthAmerica.getValue()) ? true : Intrinsics.areEqual(str, AreaBandMode.Guam.getValue()) ? true : Intrinsics.areEqual(str, AreaBandMode.Russia.getValue()) ? true : Intrinsics.areEqual(str, AreaBandMode.China.getValue()) ? AreaBandMode.HongKong : AreaBandMode.Other;
            }
            return areaBandMode2;
        }
    }

    AreaBandMode(String str, int i) {
        this.value = str;
        this.mode = i;
    }

    @NotNull
    public final String getValue() {
        return this.value;
    }

    public final int getMode() {
        return this.mode;
    }
}
