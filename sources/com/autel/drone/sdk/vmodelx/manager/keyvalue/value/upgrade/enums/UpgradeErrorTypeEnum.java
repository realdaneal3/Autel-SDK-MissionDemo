package com.autel.drone.sdk.vmodelx.manager.keyvalue.value.upgrade.enums;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

@Metadata(mv = {1, 5, 1}, k = 1, xi = 48, d1 = {"��\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n��\n\u0002\u0010\b\n\u0002\b\u001e\b\u0086\u0001\u0018��  2\b\u0012\u0004\u0012\u00020��0\u0001:\u0001 B\u000f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013j\u0002\b\u0014j\u0002\b\u0015j\u0002\b\u0016j\u0002\b\u0017j\u0002\b\u0018j\u0002\b\u0019j\u0002\b\u001aj\u0002\b\u001bj\u0002\b\u001cj\u0002\b\u001dj\u0002\b\u001ej\u0002\b\u001f¨\u0006!"}, d2 = {"Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/upgrade/enums/UpgradeErrorTypeEnum;", "", "value", "", "(Ljava/lang/String;II)V", "getValue", "()I", "setValue", "(I)V", "CODE_UNKNOWN", "PROTO_RESPONSE_PARSE_ERROR", "PROTO_RESPONSE_EMPTY_DATA", "PROTO_RESPONSE_TIMEOUT", "RESPONSE_CODE_ERROR", "DEVICE_DISCONNECTED", "REPEAT_REQUEST", "UPGRADE_ERR_NONE", "UPGRADE_ERR_FLY", "UPGRADE_ERR_BUSY", "UPGRADE_ERR_MD5", "UPGRADE_ERR_EXIST", "UPGRADE_ERR_LOBAT", "UPGRADE_ERR_MODEL", "UPGRADE_ERR_SPACE", "UPGRADE_ERR_HEAD", "UPGRADE_ERR_SIGN", "UPGRADE_ERR_SIZE", "UPGRADE_ERR_PACKAGE", "UPGRADE_ERR_VERSION", "UPGRADE_ERR_LVERSION", "UPGRADE_ERR_REFUSE", "UPGRADE_ERR_SPECIAL", "Companion", "expose_release"})
/* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/vmodelx/manager/keyvalue/value/upgrade/enums/UpgradeErrorTypeEnum.class */
public enum UpgradeErrorTypeEnum {
    CODE_UNKNOWN(-100),
    PROTO_RESPONSE_PARSE_ERROR(-1),
    PROTO_RESPONSE_EMPTY_DATA(-2),
    PROTO_RESPONSE_TIMEOUT(-3),
    RESPONSE_CODE_ERROR(-4),
    DEVICE_DISCONNECTED(-5),
    REPEAT_REQUEST(-6),
    UPGRADE_ERR_NONE(0),
    UPGRADE_ERR_FLY(1),
    UPGRADE_ERR_BUSY(2),
    UPGRADE_ERR_MD5(3),
    UPGRADE_ERR_EXIST(4),
    UPGRADE_ERR_LOBAT(5),
    UPGRADE_ERR_MODEL(6),
    UPGRADE_ERR_SPACE(7),
    UPGRADE_ERR_HEAD(8),
    UPGRADE_ERR_SIGN(9),
    UPGRADE_ERR_SIZE(10),
    UPGRADE_ERR_PACKAGE(11),
    UPGRADE_ERR_VERSION(12),
    UPGRADE_ERR_LVERSION(13),
    UPGRADE_ERR_REFUSE(14),
    UPGRADE_ERR_SPECIAL(15);


    @NotNull
    public static final Companion Companion = new Companion(null);
    private int value;

    @Metadata(mv = {1, 5, 1}, k = 1, xi = 48, d1 = {"��\u0018\n\u0002\u0018\u0002\n\u0002\u0010��\n\u0002\b\u0002\n\u0002\u0018\u0002\n��\n\u0002\u0010\b\n��\b\u0086\u0003\u0018��2\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u000e\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006¨\u0006\u0007"}, d2 = {"Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/upgrade/enums/UpgradeErrorTypeEnum$Companion;", "", "()V", "findEnum", "Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/upgrade/enums/UpgradeErrorTypeEnum;", "value", "", "expose_release"})
    /* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/vmodelx/manager/keyvalue/value/upgrade/enums/UpgradeErrorTypeEnum$Companion.class */
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final UpgradeErrorTypeEnum findEnum(int i) {
            UpgradeErrorTypeEnum[] upgradeErrorTypeEnumArrValues = UpgradeErrorTypeEnum.values();
            int i2 = 0;
            int length = upgradeErrorTypeEnumArrValues.length;
            while (i2 < length) {
                UpgradeErrorTypeEnum upgradeErrorTypeEnum = upgradeErrorTypeEnumArrValues[i2];
                i2++;
                if (upgradeErrorTypeEnum.getValue() == i) {
                    return upgradeErrorTypeEnum;
                }
            }
            return UpgradeErrorTypeEnum.UPGRADE_ERR_NONE;
        }
    }

    UpgradeErrorTypeEnum(int i) {
        this.value = i;
    }

    public final int getValue() {
        return this.value;
    }

    public final void setValue(int i) {
        this.value = i;
    }
}
