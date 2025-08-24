package com.autel.AutelNet2.aircraft.flycontroller.interfaces;

/* loaded from: expose-release.aar:classes.jar:com/autel/AutelNet2/aircraft/flycontroller/interfaces/AutelProductType.class */
public enum AutelProductType {
    UNKNOWN("unknown", -1),
    PREMIUM("X-Star Premium", 0),
    X_STAR("X-Star", 0),
    EVO("EVO", 1),
    PAD_79("EVO_2_79pad", 2),
    EVO_2("EVO_2", 3),
    LIVE_DECK("LiveDeck", 4),
    EVO_2_ARTOSYN("EVO_2_Artosyn", 5),
    EVO_2_ARTOSYN_79PAD("EVO_2_Artosyn_79pad", 6),
    ADVANCE_64("EVO2_V3_64pad", 7),
    ADVANCE_79("EVO2_V3_79pad", 8),
    PAD_64("EVO2_V3", 9);

    private int value;
    private String desValue;

    AutelProductType(String str, int i) {
        this.desValue = str;
        this.value = i;
    }

    public static AutelProductType find(int i) {
        AutelProductType autelProductType = PREMIUM;
        if (autelProductType.getValue() == i) {
            return autelProductType;
        }
        AutelProductType autelProductType2 = X_STAR;
        if (autelProductType2.getValue() == i) {
            return autelProductType2;
        }
        AutelProductType autelProductType3 = EVO;
        if (autelProductType3.getValue() == i) {
            return autelProductType3;
        }
        AutelProductType autelProductType4 = EVO_2;
        if (autelProductType4.getValue() == i) {
            return autelProductType4;
        }
        AutelProductType autelProductType5 = LIVE_DECK;
        if (autelProductType5.getValue() == i) {
            return autelProductType5;
        }
        AutelProductType autelProductType6 = EVO_2_ARTOSYN;
        if (autelProductType6.getValue() == i) {
            return autelProductType6;
        }
        AutelProductType autelProductType7 = EVO_2_ARTOSYN_79PAD;
        if (autelProductType7.getValue() == i) {
            return autelProductType7;
        }
        AutelProductType autelProductType8 = PAD_64;
        return autelProductType8.getValue() == i ? autelProductType8 : UNKNOWN;
    }

    public int getValue() {
        return this.value;
    }

    public String getDescription() {
        return this.desValue;
    }
}
