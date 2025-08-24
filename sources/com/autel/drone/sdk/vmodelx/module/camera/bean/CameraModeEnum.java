package com.autel.drone.sdk.vmodelx.module.camera.bean;

import com.autel.drone.sdk.pbprotocol.constants.CameraKeyConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(mv = {1, 5, 1}, k = 1, xi = 48, d1 = {"��\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n��\n\u0002\u0010\b\n\u0002\b\u0013\b\u0086\u0001\u0018�� \u00152\b\u0012\u0004\u0012\u00020��0\u0001:\u0001\u0015B\u000f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n��\u001a\u0004\b\u0005\u0010\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013j\u0002\b\u0014¨\u0006\u0016"}, d2 = {"Lcom/autel/drone/sdk/vmodelx/module/camera/bean/CameraModeEnum;", "", "value", "", "(Ljava/lang/String;II)V", "getValue", "()I", "SINGLE", "RECORD", "BURST", "TIMELAPSE", "AEB", "PANORAMA", "SLOW_MOTION_RECORD", "Record_Video_Looping", "MOTION_DELAY_SHOT", CameraKeyConstants.HDR, "MFNR", "ECAPTUREMATRIX", "RECORDMFNR", "UNKNOW", "Companion", "expose_release"})
/* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/vmodelx/module/camera/bean/CameraModeEnum.class */
public enum CameraModeEnum {
    SINGLE(0),
    RECORD(1),
    BURST(2),
    TIMELAPSE(3),
    AEB(4),
    PANORAMA(5),
    SLOW_MOTION_RECORD(6),
    Record_Video_Looping(7),
    MOTION_DELAY_SHOT(8),
    HDR(9),
    MFNR(10),
    ECAPTUREMATRIX(11),
    RECORDMFNR(12),
    UNKNOW(255);


    @NotNull
    public static final Companion Companion = new Companion(null);
    private final int value;

    @Metadata(mv = {1, 5, 1}, k = 1, xi = 48, d1 = {"�� \n\u0002\u0018\u0002\n\u0002\u0010��\n\u0002\b\u0002\n\u0002\u0018\u0002\n��\n\u0002\u0010\b\n��\n\u0002\u0010\u000b\n\u0002\b\u0002\b\u0086\u0003\u0018��2\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u000e\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006J\u000e\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\u0004¨\u0006\n"}, d2 = {"Lcom/autel/drone/sdk/vmodelx/module/camera/bean/CameraModeEnum$Companion;", "", "()V", "find", "Lcom/autel/drone/sdk/vmodelx/module/camera/bean/CameraModeEnum;", "value", "", "isTakePhotoMode", "", "mode", "expose_release"})
    /* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/vmodelx/module/camera/bean/CameraModeEnum$Companion.class */
    public static final class Companion {

        @Metadata(mv = {1, 5, 1}, k = 3, xi = 48)
        /* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/vmodelx/module/camera/bean/CameraModeEnum$Companion$WhenMappings.class */
        public /* synthetic */ class WhenMappings {
            public static final /* synthetic */ int[] $EnumSwitchMapping$0;

            static {
                int[] iArr = new int[CameraModeEnum.values().length];
                iArr[CameraModeEnum.SINGLE.ordinal()] = 1;
                iArr[CameraModeEnum.BURST.ordinal()] = 2;
                iArr[CameraModeEnum.TIMELAPSE.ordinal()] = 3;
                iArr[CameraModeEnum.AEB.ordinal()] = 4;
                iArr[CameraModeEnum.MFNR.ordinal()] = 5;
                $EnumSwitchMapping$0 = iArr;
            }
        }

        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final CameraModeEnum find(int i) {
            CameraModeEnum[] cameraModeEnumArrValues = CameraModeEnum.values();
            int i2 = 0;
            int length = cameraModeEnumArrValues.length;
            while (i2 < length) {
                CameraModeEnum cameraModeEnum = cameraModeEnumArrValues[i2];
                i2++;
                if (cameraModeEnum.getValue() == i) {
                    return cameraModeEnum;
                }
            }
            return CameraModeEnum.UNKNOW;
        }

        public final boolean isTakePhotoMode(@NotNull CameraModeEnum cameraModeEnum) {
            Intrinsics.checkNotNullParameter(cameraModeEnum, "mode");
            switch (WhenMappings.$EnumSwitchMapping$0[cameraModeEnum.ordinal()]) {
                case 1:
                case 2:
                case 3:
                case 4:
                case 5:
                    return true;
                default:
                    return false;
            }
        }
    }

    CameraModeEnum(int i) {
        this.value = i;
    }

    public final int getValue() {
        return this.value;
    }
}
