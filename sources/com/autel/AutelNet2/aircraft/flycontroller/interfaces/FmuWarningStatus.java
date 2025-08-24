package com.autel.AutelNet2.aircraft.flycontroller.interfaces;

import com.autel.base.proguard.o;

/* loaded from: expose-release.aar:classes.jar:com/autel/AutelNet2/aircraft/flycontroller/interfaces/FmuWarningStatus.class */
public interface FmuWarningStatus {
    o getBatteryWarning();

    ARMWarning getArmErrorCode();

    MagnetometerState getMagState();

    int getAirportWarning();

    boolean isReachMaxHeight();

    boolean isReachMaxRange();

    boolean isGpsValid();

    boolean isHomePointValid();

    boolean isCompassValid();

    boolean isRcDisconnection();

    boolean isBatteryHot();

    boolean isFCHot();

    boolean isOneClickTakeOffValid();

    boolean isTakeOffValid();

    boolean isWarmingUp();

    CalibrateCompassStatus getCompassStatus();

    VirtualJoyStickMode getVirtualJoyStickMode();

    LedPilotLamp getLedPilotLampStatus();

    MainFlyState getMainFlyState();
}
