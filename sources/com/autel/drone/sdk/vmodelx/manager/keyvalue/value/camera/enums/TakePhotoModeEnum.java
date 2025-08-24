package com.autel.drone.sdk.vmodelx.manager.keyvalue.value.camera.enums;

import com.autel.drone.sdk.pbprotocol.constants.CameraKeyConstants;
import com.autel.drone.sdk.vmodelx.module.camera.bean.CameraModeEnum;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(mv = {1, 5, 1}, k = 1, xi = 48, d1 = {"��\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n��\n\u0002\u0010\b\n\u0002\b\u0012\b\u0086\u0001\u0018�� \u00142\b\u0012\u0004\u0012\u00020��0\u0001:\u0001\u0014B\u000f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013¨\u0006\u0015"}, d2 = {"Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/camera/enums/TakePhotoModeEnum;", "", "value", "", "(Ljava/lang/String;II)V", "getValue", "()I", "setValue", "(I)V", "UNKNOWN", "SINGLE", "BUST", "INTERVAL", "AEB", "HYPERSEN", "PANORAMA", "MATRIX", CameraKeyConstants.HDR, "LinkedZoom", "NightShot", "Companion", "expose_release"})
/* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/vmodelx/manager/keyvalue/value/camera/enums/TakePhotoModeEnum.class */
public enum TakePhotoModeEnum {
    UNKNOWN(255),
    SINGLE(0),
    BUST(1),
    INTERVAL(2),
    AEB(3),
    HYPERSEN(4),
    PANORAMA(5),
    MATRIX(6),
    HDR(7),
    LinkedZoom(8),
    NightShot(9);


    @NotNull
    public static final Companion Companion = new Companion(null);
    private int value;

    @Metadata(mv = {1, 5, 1}, k = 1, xi = 48, d1 = {"��(\n\u0002\u0018\u0002\n\u0002\u0010��\n\u0002\b\u0002\n\u0002\u0018\u0002\n��\n\u0002\u0010\b\n��\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\b\u0086\u0003\u0018��2\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u000e\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006J\u000e\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\u0004J\u000e\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u0004¨\u0006\r"}, d2 = {"Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/camera/enums/TakePhotoModeEnum$Companion;", "", "()V", "findEnum", "Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/camera/enums/TakePhotoModeEnum;", "value", "", "getCameraMode", "Lcom/autel/drone/sdk/vmodelx/module/camera/bean/CameraModeEnum;", "takePhotoMode", "isSupportProfessional", "", "mode", "expose_release"})
    /* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/vmodelx/manager/keyvalue/value/camera/enums/TakePhotoModeEnum$Companion.class */
    public static final class Companion {

        @Metadata(mv = {1, 5, 1}, k = 3, xi = 48)
        /* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/vmodelx/manager/keyvalue/value/camera/enums/TakePhotoModeEnum$Companion$WhenMappings.class */
        public /* synthetic */ class WhenMappings {
            public static final /* synthetic */ int[] $EnumSwitchMapping$0;

            static {
                int[] iArr = new int[TakePhotoModeEnum.values().length];
                iArr[TakePhotoModeEnum.SINGLE.ordinal()] = 1;
                iArr[TakePhotoModeEnum.BUST.ordinal()] = 2;
                iArr[TakePhotoModeEnum.INTERVAL.ordinal()] = 3;
                iArr[TakePhotoModeEnum.AEB.ordinal()] = 4;
                iArr[TakePhotoModeEnum.HYPERSEN.ordinal()] = 5;
                iArr[TakePhotoModeEnum.PANORAMA.ordinal()] = 6;
                iArr[TakePhotoModeEnum.MATRIX.ordinal()] = 7;
                $EnumSwitchMapping$0 = iArr;
            }
        }

        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final TakePhotoModeEnum findEnum(int i) {
            TakePhotoModeEnum[] takePhotoModeEnumArrValues = TakePhotoModeEnum.values();
            int i2 = 0;
            int length = takePhotoModeEnumArrValues.length;
            while (i2 < length) {
                TakePhotoModeEnum takePhotoModeEnum = takePhotoModeEnumArrValues[i2];
                i2++;
                if (takePhotoModeEnum.getValue() == i) {
                    return takePhotoModeEnum;
                }
            }
            return TakePhotoModeEnum.UNKNOWN;
        }

        @NotNull
        public final CameraModeEnum getCameraMode(@NotNull TakePhotoModeEnum takePhotoModeEnum) {
            Intrinsics.checkNotNullParameter(takePhotoModeEnum, "takePhotoMode");
            switch (WhenMappings.$EnumSwitchMapping$0[takePhotoModeEnum.ordinal()]) {
                case 1:
                    return CameraModeEnum.SINGLE;
                case 2:
                    return CameraModeEnum.BURST;
                case 3:
                    return CameraModeEnum.TIMELAPSE;
                case 4:
                    return CameraModeEnum.AEB;
                case 5:
                    return CameraModeEnum.MFNR;
                case 6:
                    return CameraModeEnum.PANORAMA;
                case 7:
                    return CameraModeEnum.ECAPTUREMATRIX;
                default:
                    return CameraModeEnum.UNKNOW;
            }
        }

        public final boolean isSupportProfessional(@NotNull TakePhotoModeEnum takePhotoModeEnum) {
            Intrinsics.checkNotNullParameter(takePhotoModeEnum, "mode");
            return takePhotoModeEnum == TakePhotoModeEnum.SINGLE || takePhotoModeEnum == TakePhotoModeEnum.BUST || takePhotoModeEnum == TakePhotoModeEnum.INTERVAL;
        }
    }

    TakePhotoModeEnum(int i) {
        this.value = i;
    }

    public final int getValue() {
        return this.value;
    }

    public final void setValue(int i) {
        this.value = i;
    }
}
