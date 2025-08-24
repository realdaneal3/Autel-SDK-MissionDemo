package com.autel.AutelNet2.aircraft.flycontroller.interfaces;

/* loaded from: expose-release.aar:classes.jar:com/autel/AutelNet2/aircraft/flycontroller/interfaces/FlyControllerStatus.class */
public interface FlyControllerStatus {
    MainFlyState getMainFlyState();

    ARMWarning getArmErrorCode();

    FlyMode getFlyMode();

    boolean isReachMaxHeight();

    boolean isReachMaxRange();

    boolean isGpsValid();

    boolean isHomePointValid();

    boolean isCompassValid();

    boolean isFlightControllerLostRemoteControllerSignal();

    boolean isFlightControllerOverHeated();

    boolean isOneClickTakeOffValid();

    boolean isTakeOffValid();

    boolean isWarmingUp();

    boolean isHomePointLocationAccurate();

    boolean isGoHomePending();

    FlyLimitAreaWarning getFlyLimitAreaWarning();

    boolean isStickLimited();

    boolean isNearRangeLimit();

    boolean isWindTooHigh();

    boolean isSupportRtk();
}
