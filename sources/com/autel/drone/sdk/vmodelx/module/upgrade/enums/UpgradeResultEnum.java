package com.autel.drone.sdk.vmodelx.module.upgrade.enums;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(mv = {1, 5, 1}, k = 1, xi = 48, d1 = {"��\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n��\n\u0002\u0010\u000e\n\u0002\b\t\b\u0086\u0001\u0018�� \u000b2\b\u0012\u0004\u0012\u00020��0\u0001:\u0001\u000bB\u000f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bj\u0002\b\tj\u0002\b\n¨\u0006\f"}, d2 = {"Lcom/autel/drone/sdk/vmodelx/module/upgrade/enums/UpgradeResultEnum;", "", "value", "", "(Ljava/lang/String;ILjava/lang/String;)V", "getValue", "()Ljava/lang/String;", "setValue", "(Ljava/lang/String;)V", "FAIL", "SUCCESS", "Companion", "expose_release"})
/* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/vmodelx/module/upgrade/enums/UpgradeResultEnum.class */
public enum UpgradeResultEnum {
    FAIL("fail"),
    SUCCESS("succ");


    @NotNull
    public static final Companion Companion = new Companion(null);

    @NotNull
    private String value;

    @Metadata(mv = {1, 5, 1}, k = 1, xi = 48, d1 = {"��\u0018\n\u0002\u0018\u0002\n\u0002\u0010��\n\u0002\b\u0002\n\u0002\u0018\u0002\n��\n\u0002\u0010\u000e\n��\b\u0086\u0003\u0018��2\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u000e\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006¨\u0006\u0007"}, d2 = {"Lcom/autel/drone/sdk/vmodelx/module/upgrade/enums/UpgradeResultEnum$Companion;", "", "()V", "findEnum", "Lcom/autel/drone/sdk/vmodelx/module/upgrade/enums/UpgradeResultEnum;", "value", "", "expose_release"})
    /* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/vmodelx/module/upgrade/enums/UpgradeResultEnum$Companion.class */
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final UpgradeResultEnum findEnum(@NotNull String str) {
            Intrinsics.checkNotNullParameter(str, "value");
            UpgradeResultEnum[] upgradeResultEnumArrValues = UpgradeResultEnum.values();
            int i = 0;
            int length = upgradeResultEnumArrValues.length;
            while (i < length) {
                UpgradeResultEnum upgradeResultEnum = upgradeResultEnumArrValues[i];
                i++;
                if (Intrinsics.areEqual(upgradeResultEnum.getValue(), str)) {
                    return upgradeResultEnum;
                }
            }
            return UpgradeResultEnum.FAIL;
        }
    }

    UpgradeResultEnum(String str) {
        this.value = str;
    }

    @NotNull
    public final String getValue() {
        return this.value;
    }

    public final void setValue(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.value = str;
    }
}
